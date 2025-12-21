// 文件路径: src/main/java/com/example/demo/service/GameSessionService.java
package com.example.demo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.domain.GameSessions;
import com.example.demo.domain.dto.GameCreateDTO;


public interface GameSessionsService extends IService<GameSessions> {
    /**
     * 创建游戏
     * @param gameCreateDTO 游戏创建信息
     * @return 创建的游戏会话
     */
    GameSessions createGame(GameCreateDTO gameCreateDTO);

    /**
     * 结束游戏
     * @param sessionId 会话ID
     * @return 更新后的游戏会话
     */
    GameSessions endGame(Long sessionId);

    /**
     * 分页获取游戏会话列表
     * @param page 分页参数
     * @param queryWrapper 查询条件
     * @return 游戏会话分页列表
     */
    Page<GameSessions> getGameSessionPage(Page<GameSessions> page, QueryWrapper<GameSessions> queryWrapper);
}
