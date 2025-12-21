// 文件路径: src/main/java/com/example/demo/service/impl/GameSessionServiceImpl.java
package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.domain.GameSessions;
import com.example.demo.domain.dto.GameCreateDTO;
import com.example.demo.mapper.GameSessionsMapper;
import com.example.demo.execption.BusinessException;
import com.example.demo.execption.ErrorCode;
import com.example.demo.service.GameSessionsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
public class GameSessionsServiceImpl extends ServiceImpl<GameSessionsMapper, GameSessions> implements GameSessionsService {

    @Override
    @Transactional
    public GameSessions createGame(GameCreateDTO gameCreateDTO) {
        // 检查剧本是否存在
        // 这里应该注入ScriptService并验证剧本存在性

        // 创建游戏会话
        GameSessions gameSession = new GameSessions();
        gameSession.setScript_id(gameCreateDTO.getScriptId());
        gameSession.setHost_id(gameCreateDTO.getHostId());
        gameSession.setStatus("IN_PROGRESS");
        gameSession.setCurrent_round(1);
        gameSession.setStart_time(new Date());

        boolean saved = this.save(gameSession);
        if (!saved) {
            throw new BusinessException(ErrorCode.OPERATION_ERROR, "创建游戏失败");
        }

        return gameSession;
    }

    @Override
    @Transactional
    public GameSessions endGame(Long sessionId) {
        GameSessions gameSession = this.getById(sessionId);
        if (gameSession == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND_ERROR, "游戏会话不存在");
        }

        gameSession.setStatus("ENDED");
        gameSession.setEnd_time(new Date());

        boolean updated = this.updateById(gameSession);
        if (!updated) {
            throw new BusinessException(ErrorCode.OPERATION_ERROR, "结束游戏失败");
        }

        return gameSession;
    }

    @Override
    public Page<GameSessions> getGameSessionPage(Page<GameSessions> page, QueryWrapper<GameSessions> queryWrapper) {
        return this.page(page, queryWrapper);
    }
}
