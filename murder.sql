-- 创建数据库
SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS murder_mystery DEFAULT CHARSET utf8mb4;

USE murder_mystery;

-- 玩家表
CREATE TABLE players (
                         player_id BIGINT PRIMARY KEY AUTO_INCREMENT,
                         nickname VARCHAR(50) NOT NULL UNIQUE,
                         gender VARCHAR(10),
                         password VARCHAR(100) NOT NULL,
                         register_time DATETIME DEFAULT CURRENT_TIMESTAMP,
                         game_count INT DEFAULT 0,
                         total_score DECIMAL(5,2) DEFAULT 0.0,
                         INDEX idx_nickname (nickname)
);

-- 剧本表
CREATE TABLE scripts (
                         script_id BIGINT PRIMARY KEY AUTO_INCREMENT,
                         name VARCHAR(100) NOT NULL,
                         author VARCHAR(50),
                         difficulty VARCHAR(20),
                         duration INT,
                         description TEXT,
                         rating DECIMAL(3,2) DEFAULT 0.0,
                         create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
                         INDEX idx_name (name),
                         INDEX idx_rating (rating DESC)
);

-- 角色表
CREATE TABLE roles (
                       role_id BIGINT PRIMARY KEY AUTO_INCREMENT,
                       script_id BIGINT NOT NULL,
                       role_name VARCHAR(50) NOT NULL,
                       gender VARCHAR(10),
                       age INT,
                       background_story TEXT,
                       is_murderer BOOLEAN DEFAULT FALSE,
                       FOREIGN KEY (script_id) REFERENCES scripts(script_id) ON DELETE CASCADE,
                       INDEX idx_script_id (script_id)
);

-- 游戏记录表
CREATE TABLE game_sessions (
                               session_id BIGINT PRIMARY KEY AUTO_INCREMENT,
                               script_id BIGINT NOT NULL,
                               host_id BIGINT NOT NULL,
                               start_time DATETIME DEFAULT CURRENT_TIMESTAMP,
                               end_time DATETIME,
                               status VARCHAR(20) DEFAULT 'IN_PROGRESS',
                               current_round INT DEFAULT 1,
                               FOREIGN KEY (script_id) REFERENCES scripts(script_id),
                               FOREIGN KEY (host_id) REFERENCES players(player_id),
                               INDEX idx_status (status),
                               INDEX idx_host (host_id)
);

-- 玩家参与记录表
CREATE TABLE player_sessions (
                                 player_session_id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                 game_session_id BIGINT NOT NULL,
                                 player_id BIGINT NOT NULL,
                                 role_id BIGINT,
                                 score INT DEFAULT 0,
                                 evaluation TEXT,
                                 FOREIGN KEY (game_session_id) REFERENCES game_sessions(session_id) ON DELETE CASCADE,
                                 FOREIGN KEY (player_id) REFERENCES players(player_id),
                                 FOREIGN KEY (role_id) REFERENCES roles(role_id),
                                 UNIQUE KEY uk_game_player (game_session_id, player_id),
                                 INDEX idx_game_session (game_session_id)
);

-- 线索卡表
CREATE TABLE clues (
                       clue_id BIGINT PRIMARY KEY AUTO_INCREMENT,
                       script_id BIGINT NOT NULL,
                       related_role_id BIGINT,
                       clue_content TEXT NOT NULL,
                       unlock_condition VARCHAR(200),
                       appear_round INT,
                       is_unlocked BOOLEAN DEFAULT FALSE,
                       game_session_id BIGINT,
                       FOREIGN KEY (script_id) REFERENCES scripts(script_id) ON DELETE CASCADE,
                       FOREIGN KEY (related_role_id) REFERENCES roles(role_id),
                       FOREIGN KEY (game_session_id) REFERENCES game_sessions(session_id),
                       INDEX idx_script (script_id),
                       INDEX idx_game_session (game_session_id)
);

-- -- 剧情分支表（可选）
-- CREATE TABLE story_branches (
--                                 branch_id BIGINT PRIMARY KEY AUTO_INCREMENT,
--                                 script_id BIGINT NOT NULL,
--                                 trigger_condition VARCHAR(200),
--                                 branch_description TEXT,
--                                 next_branch_id BIGINT,
--                                 FOREIGN KEY (script_id) REFERENCES scripts(script_id) ON DELETE CASCADE,
--                                 FOREIGN KEY (next_branch_id) REFERENCES story_branches(branch_id)
-- );


-- 2. 插入剧本数据（10条）
INSERT INTO scripts (name, author, difficulty, duration, description, rating, create_time) VALUES
                                                                                               ('血色古堡', '陈墨', '困难', 180, '一座古老城堡中发生的离奇谋杀案，充满中世纪神秘色彩', 9.2, '2024-01-01 09:00:00'),
                                                                                               ('雨夜别墅', '夏雨', '中等', 150, '暴风雨之夜，别墅内发生的神秘凶杀案', 8.7, '2024-01-02 10:00:00'),
                                                                                               ('校园迷案', '王学', '简单', 120, '大学校园内发生的连环失踪案', 7.8, '2024-01-03 11:00:00'),
                                                                                               ('午夜列车', '李铁', '困难', 210, '行驶中的列车上发生的密室杀人案', 9.0, '2024-01-04 14:00:00'),
                                                                                               ('镜中幻影', '赵明', '中等', 165, '通过镜子引发的多重人格谋杀案', 8.5, '2024-01-05 15:00:00'),
                                                                                               ('海岛迷雾', '孙海', '中等', 155, '孤岛上发生的离奇死亡事件', 8.3, '2024-01-06 16:00:00'),
                                                                                               ('双面人生', '周丽', '困难', 190, '身份交换引发的致命阴谋', 9.1, '2024-01-07 17:00:00'),
                                                                                               ('时间密码', '吴时', '简单', 135, '穿越时空的谋杀与救赎', 7.5, '2024-01-08 18:00:00'),
                                                                                               ('幽灵船', '郑航', '困难', 200, '海上幽灵船的诅咒与死亡', 8.9, '2024-01-09 19:00:00'),
                                                                                               ('致命晚宴', '钱丰', '中等', 160, '上流社会晚宴上的毒杀事件', 8.6, '2024-01-10 20:00:00');

-- 3. 插入角色数据（为前3个剧本各插入4-5个角色）
INSERT INTO roles (script_id, role_name, gender, age, background_story, is_murderer) VALUES
-- 血色古堡的角色
(1, '爱德华伯爵', '男', 45, '古堡主人，神秘富有，性格孤僻', TRUE),
(1, '玛丽夫人', '女', 38, '伯爵妻子，优雅美丽，来历不明', FALSE),
(1, '约翰管家', '男', 55, '服务家族三代，忠诚可靠', FALSE),
(1, '莉莉女仆', '女', 22, '新来的女仆，天真单纯', FALSE),
(1, '马克律师', '男', 40, '伯爵的律师，精明能干', FALSE),

-- 雨夜别墅的角色
(2, '张明远', '男', 50, '别墅主人，商业大亨', FALSE),
(2, '李晓雨', '女', 28, '张明远的秘书，年轻漂亮', TRUE),
(2, '王建国', '男', 60, '老管家，在张家工作30年', FALSE),
(2, '陈雪', '女', 25, '家庭医生，医学博士', FALSE),
(2, '刘强', '男', 35, '保安队长，退役军人', FALSE),

-- 校园迷案的角色
(3, '林晓晓', '女', 20, '失踪的学生，性格内向', FALSE),
(3, '王浩', '男', 21, '学生会主席，林晓晓的前男友', FALSE),
(3, '李娜', '女', 20, '林晓晓的室友，嫉妒心强', TRUE),
(3, '张教授', '男', 45, '心理学教授，研究异常行为', FALSE),
(3, '赵小刚', '男', 22, '学校保安，有前科', FALSE),

-- 为其他剧本也添加一些角色
(4, '列车长', '男', 52, '经验丰富的列车工作人员', FALSE),
(4, '神秘乘客', '男', 38, '身份不明，行为诡异', TRUE),
(5, '心理医生', '女', 35, '治疗多重人格障碍的专家', FALSE),
(5, '艺术家', '男', 40, '患有精神分裂的画家', TRUE),
(6, '船长', '男', 58, '经验丰富的老水手', FALSE),
(6, '游客', '女', 29, '独自旅行的年轻女子', TRUE);

-- 4. 插入玩家数据（用于外键 host_id / player_id）
INSERT INTO players (player_id, nickname, gender, password) VALUES
(1,  'player1',  '男', '123456'),
(2,  'player2',  '女', '123456'),
(3,  'player3',  '男', '123456'),
(4,  'player4',  '女', '123456'),
(5,  'player5',  '男', '123456'),
(6,  'player6',  '女', '123456'),
(7,  'player7',  '男', '123456'),
(8,  'player8',  '女', '123456'),
(9,  'player9',  '男', '123456'),
(10, 'player10', '女', '123456');

-- 5. 插入游戏记录数据（10条）
INSERT INTO game_sessions (script_id, host_id, start_time, end_time, status, current_round) VALUES
                                                                                                (1, 1, '2024-02-01 19:00:00', '2024-02-01 22:30:00', 'COMPLETED', 8),
                                                                                                (2, 2, '2024-02-02 18:00:00', NULL, 'IN_PROGRESS', 5),
                                                                                                (3, 3, '2024-02-03 14:00:00', '2024-02-03 16:30:00', 'COMPLETED', 6),
                                                                                                (4, 4, '2024-02-04 20:00:00', NULL, 'IN_PROGRESS', 3),
                                                                                                (5, 5, '2024-02-05 15:00:00', '2024-02-05 18:00:00', 'COMPLETED', 7),
                                                                                                (1, 6, '2024-02-06 19:30:00', NULL, 'IN_PROGRESS', 4),
                                                                                                (2, 7, '2024-02-07 13:00:00', '2024-02-07 16:00:00', 'COMPLETED', 6),
                                                                                                (3, 8, '2024-02-08 10:00:00', NULL, 'IN_PROGRESS', 2),
                                                                                                (4, 9, '2024-02-09 21:00:00', '2024-02-09 23:59:00', 'COMPLETED', 9),
                                                                                                (5, 10, '2024-02-10 18:30:00', NULL, 'IN_PROGRESS', 3);

-- 5. 插入玩家参与记录数据（为每个游戏会话插入3-5个玩家）
INSERT INTO player_sessions (game_session_id, player_id, role_id, score, evaluation) VALUES
-- 第一个游戏会话
(1, 1, 1, 95, '扮演伯爵很到位，推理能力强'),
(1, 2, 2, 88, '玛丽夫人演绎得很生动'),
(1, 3, 3, 90, '管家角色把握得很好'),
(1, 4, 4, 85, '女仆角色需要更投入'),

-- 第二个游戏会话
(2, 2, 6, 0, '游戏进行中'),
(2, 5, 7, 0, '游戏进行中'),
(2, 6, 8, 0, '游戏进行中'),

-- 第三个游戏会话
(3, 3, 11, 82, '角色理解有待提高'),
(3, 7, 12, 90, '演绎得很真实'),
(3, 8, 13, 78, '表现一般'),
(3, 9, 14, 85, '推理逻辑清晰'),

-- 第四个游戏会话
(4, 4, 16, 0, '游戏进行中'),
(4, 10, 17, 0, '游戏进行中'),

-- 第五个游戏会话
(5, 5, 18, 92, '心理医生角色诠释得很好'),
(5, 1, 19, 95, '艺术家角色演活了'),

-- 第六个游戏会话
(6, 6, 1, 0, '游戏进行中'),
(6, 7, 2, 0, '游戏进行中'),
(6, 8, 3, 0, '游戏进行中'),

-- 第七个游戏会话
(7, 7, 6, 88, '秘书角色把握准确'),
(7, 9, 7, 91, '表现优秀'),
(7, 10, 8, 79, '需要更多参与'),

-- 第八个游戏会话
(8, 8, 11, 0, '游戏进行中'),
(8, 1, 12, 0, '游戏进行中'),
(8, 2, 13, 0, '游戏进行中'),

-- 第九个游戏会话
(9, 9, 16, 89, '列车长角色很专业'),
(9, 3, 17, 94, '神秘乘客演得很棒'),

-- 第十个游戏会话
(10, 10, 18, 0, '游戏进行中'),
(10, 4, 19, 0, '游戏进行中');

-- 6. 插入线索卡数据（为前3个剧本插入线索）
INSERT INTO clues (script_id, related_role_id, clue_content, unlock_condition, appear_round, is_unlocked, game_session_id) VALUES
-- 血色古堡的线索
(1, 1, '伯爵书房发现一封匿名信，提到家族的秘密', '调查伯爵书房', 2, TRUE, 1),
(1, 1, '伯爵的日记，记录了对妻子的怀疑', '与伯爵对话3次以上', 3, TRUE, 1),
(1, 2, '夫人房间的珠宝盒底部发现一张旧照片', '检查夫人房间', 2, FALSE, NULL),
(1, 3, '管家房间发现大量现金，来源不明', '调查管家房间', 4, TRUE, 1),
(1, 4, '女仆的日记提到晚上听到奇怪声音', '与女仆建立信任', 3, FALSE, NULL),

-- 雨夜别墅的线索
(2, 6, '张明远的手机里有李晓雨的不雅照片', '获取张明远手机', 1, TRUE, 2),
(2, 7, '李晓雨的电脑里有商业机密文件', '破解李晓雨电脑密码', 2, FALSE, 2),
(2, 8, '王管家的药箱里有毒药成分', '检查管家房间', 3, FALSE, NULL),
(2, 9, '陈雪医生的诊断书显示张明远有心脏病', '与医生对话', 2, TRUE, 2),
(2, 10, '刘强的值班记录有空白时间段', '检查保安室', 4, FALSE, NULL),

-- 校园迷案的线索
(3, 11, '林晓晓的日记，提到被人跟踪', '找到林晓晓的日记', 1, TRUE, 3),
(3, 12, '王浩的手机里有威胁短信', '检查王浩手机', 2, TRUE, 3),
(3, 13, '李娜的衣柜里发现林晓晓的物品', '搜查李娜房间', 3, TRUE, 3),
(3, 14, '张教授的办公室有心理学实验记录', '调查教授办公室', 4, FALSE, NULL),
(3, 15, '赵小刚的值班本记录异常', '获取保安值班记录', 2, FALSE, NULL),

-- 其他线索
(4, 16, '列车监控显示可疑人物', '查看监控录像', 2, FALSE, NULL),
(4, 17, '乘客行李中发现凶器', '搜查行李', 3, FALSE, NULL),
(5, 18, '心理医生的治疗记录', '访问诊所', 1, FALSE, NULL),
(5, 19, '艺术家的画作中隐藏的信息', '解读画作', 4, FALSE, NULL),
(6, 20, '船长的航海日志异常', '查看航海日志', 2, FALSE, NULL);

-- 7. 插入剧情分支数据（为前2个剧本插入）
INSERT INTO story_branches (script_id, trigger_condition, branch_description, next_branch_id) VALUES
-- 血色古堡的分支
(1, '玩家选择相信伯爵', '伯爵透露家族诅咒的秘密，引导玩家寻找古老文献', 2),
(1, '玩家选择怀疑伯爵', '伯爵变得警惕，增加调查难度，但可获得更多线索', 3),
(1, '找到古老文献', '文献揭示诅咒真相，指向真正凶手', 4),
(1, '选择揭发管家', '管家坦白罪行，但真相并非如此简单', 5),

-- 雨夜别墅的分支
(2, '选择报警', '警察介入，所有嫌疑人被控制，但证据可能被销毁', 6),
(2, '选择私自查案', '获得更多自由调查机会，但可能面临危险', 7),
(2, '发现毒药来源', '追踪毒药来源，发现新的嫌疑人', 8),
(2, '找到密室', '别墅中隐藏的密室被发现，内有重要证据', 9),

-- 校园迷案的分支
(3, '选择调查监控', '监控录像显示关键线索，但部分被删除', 10),
(3, '选择询问同学', '从同学口中获得更多信息，但可能有谎言', 11);

