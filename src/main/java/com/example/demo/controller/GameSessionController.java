package com.example.demo.controller;

import java.util.List;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.common.BaseResponse;
import com.example.demo.common.DeleteRequest;
import com.example.demo.common.PageRequest;
import com.example.demo.common.ResultUtils;
import com.example.demo.domain.GameSessions;
import com.example.demo.domain.dto.GameCreateDTO;
import com.example.demo.execption.ThrowUtils;
import com.example.demo.service.GameSessionsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 游戏会话
 */
@RestController
@RequestMapping("/game/session")
@Api(tags = "游戏会话管理")
public class GameSessionController {

    @Resource
    private GameSessionsService gameSessionService;

    /**
     * 创建游戏
     *
     * @param gameCreateDTO 游戏创建信息
     * @return 创建结果
     */
    @PostMapping("/create")
    @ApiOperation(value = "创建游戏", notes = "创建新的游戏会话")
    public BaseResponse<GameSessions> createGame(@RequestBody GameCreateDTO gameCreateDTO) {
        ThrowUtils.throwIf(gameCreateDTO == null, com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        GameSessions gameSession = gameSessionService.createGame(gameCreateDTO);
        return ResultUtils.success(gameSession);
    }

    /**
     * 结束游戏
     *
     * @param id 游戏会话ID
     * @return 结束结果
     */
    @PostMapping("/end")
    @ApiOperation(value = "结束游戏", notes = "结束指定的游戏会话")
    public BaseResponse<GameSessions> endGame(Long id) {
        ThrowUtils.throwIf(id == null || id <= 0, com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        GameSessions gameSession = gameSessionService.endGame(id);
        return ResultUtils.success(gameSession);
    }

    /**
     * 删除游戏会话
     *
     * @param deleteRequest 删除请求
     * @return 删除结果
     */
    @PostMapping("/delete")
    @ApiOperation(value = "删除游戏会话", notes = "根据ID删除游戏会话记录")
    public BaseResponse<Boolean> deleteGameSession(@RequestBody DeleteRequest deleteRequest) {
        ThrowUtils.throwIf(deleteRequest == null || deleteRequest.getId() <= 0,
                com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        boolean result = gameSessionService.removeById(deleteRequest.getId());
        return ResultUtils.success(result);
    }

    /**
     * 更新游戏会话
     *
     * @param gameSessions 游戏会话信息
     * @return 更新结果
     */
    @PostMapping("/update")
    @ApiOperation(value = "更新游戏会话", notes = "更新游戏会话信息")
    public BaseResponse<Boolean> updateGameSession(@RequestBody GameSessions gameSessions) {
        ThrowUtils.throwIf(gameSessions == null || gameSessions.getSession_id() == null,
                com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        boolean result = gameSessionService.updateById(gameSessions);
        return ResultUtils.success(result);
    }

    /**
     * 根据ID获取游戏会话
     *
     * @param id 游戏会话ID
     * @return 游戏会话信息
     */
    @GetMapping("/get")
    @ApiOperation(value = "获取游戏会话详情", notes = "根据ID获取游戏会话详细信息")
    public BaseResponse<GameSessions> getGameSessionById(Long id) {
        ThrowUtils.throwIf(id == null || id <= 0, com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        GameSessions gameSessions = gameSessionService.getById(id);
        return ResultUtils.success(gameSessions);
    }

    /**
     * 分页获取游戏会话列表
     *
     * @param pageRequest 分页参数
     * @return 游戏会话分页列表
     */
    @PostMapping("/list/page")
    @ApiOperation(value = "分页获取游戏会话列表", notes = "分页查询所有游戏会话信息")
    public BaseResponse<Page<GameSessions>> getGameSessionListByPage(@RequestBody PageRequest pageRequest) {
        ThrowUtils.throwIf(pageRequest == null, com.example.demo.execption.ErrorCode.PARAMS_ERROR);

        Page<GameSessions> page = new Page<>(pageRequest.getCurrent(), pageRequest.getPageSize());
        QueryWrapper<GameSessions> queryWrapper = new QueryWrapper<>();
        // 可添加其他查询条件

        Page<GameSessions> gameSessionPage = gameSessionService.getGameSessionPage(page, queryWrapper);
        // 手动计算total和pages
        List<GameSessions> allGameSessions = gameSessionService.list(queryWrapper);
        if (allGameSessions != null && !allGameSessions.isEmpty()) {
            gameSessionPage.setTotal(allGameSessions.size());
            gameSessionPage.setPages((long) Math.ceil((double) allGameSessions.size() / pageRequest.getPageSize()));
        }
        return ResultUtils.success(gameSessionPage);
    }
}
