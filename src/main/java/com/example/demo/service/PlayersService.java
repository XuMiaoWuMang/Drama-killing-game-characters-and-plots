// 文件路径: src/main/java/com/example/demo/service/PlayerService.java
package com.example.demo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.domain.Players;
import com.example.demo.domain.dto.PlayerLoginDTO;
import com.example.demo.domain.dto.PlayerRegisterDTO;

public interface PlayersService extends IService<Players> {
    /**
     * 玩家注册
     * @param playerRegisterDTO 注册信息
     * @return 注册成功的玩家信息
     */
    Players register(PlayerRegisterDTO playerRegisterDTO);

    /**
     * 玩家登录
     * @param playerLoginDTO 登录信息
     * @return 登录成功的玩家信息
     */
    Players login(PlayerLoginDTO playerLoginDTO);

    /**
     * 获取玩家信息
     * @param playerId 玩家ID
     * @return 玩家信息
     */
    Players getPlayerInfo(Long playerId);

    /**
     * 分页获取玩家列表
     * @param page 分页参数
     * @param queryWrapper 查询条件
     * @return 玩家分页列表
     */
    Page<Players> getPlayerPage(Page<Players> page, QueryWrapper<Players> queryWrapper);
}
