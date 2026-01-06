package com.example.demo.controller;

import java.util.List;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.common.BaseResponse;
import com.example.demo.common.DeleteRequest;
import com.example.demo.common.PageRequest;
import com.example.demo.common.ResultUtils;
import com.example.demo.domain.Scripts;
import com.example.demo.execption.ThrowUtils;
import com.example.demo.service.ScriptsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import com.example.demo.service.CluesService;
import com.example.demo.service.GameSessionsService;
import com.example.demo.service.PlayerSessionsService;
import com.example.demo.service.RolesService;

import javax.annotation.Resource;

/**
 * 剧本控制器
 */
@RestController
@RequestMapping("/script")
@Api(tags = "剧本管理")
public class ScriptController {

    @Resource
    private ScriptsService scriptService;

    @Resource
    private RolesService roleService;

    @Resource
    private GameSessionsService gameSessionsService;

    @Resource
    private CluesService cluesService;

    @Resource
    private PlayerSessionsService playerSessionsService;



    



    /**
     * 创建剧本
     *
     * @param scripts 剧本信息
     * @return 创建结果
     */
    @PostMapping("/add")
    @ApiOperation(value = "创建剧本", notes = "添加新的剧本信息")
    public BaseResponse<Long> addScript(@RequestBody Scripts scripts) {
        ThrowUtils.throwIf(scripts == null, com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        boolean result = scriptService.save(scripts);
        ThrowUtils.throwIf(!result, com.example.demo.execption.ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(scripts.getScript_id());
    }

    /**
     * 删除剧本
     *
     * @param deleteRequest 删除请求
     * @return 删除结果
     */
    @PostMapping("/delete")
    @ApiOperation(value = "删除剧本", notes = "根据ID删除指定剧本及关联数据")
    public BaseResponse<Boolean> deleteScript(@RequestBody DeleteRequest deleteRequest) {
        ThrowUtils.throwIf(deleteRequest == null || deleteRequest.getId() <= 0,
                com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        
        // 1. 先获取该剧本的所有游戏会话
        List<com.example.demo.domain.GameSessions> gameSessions = gameSessionsService.list(
                new QueryWrapper<com.example.demo.domain.GameSessions>().eq("script_id", deleteRequest.getId()));
        
        // 2. 删除相关的玩家参与记录
        if (!gameSessions.isEmpty()) {
            List<Long> sessionIds = gameSessions.stream()
                    .map(com.example.demo.domain.GameSessions::getSession_id)
                    .collect(java.util.stream.Collectors.toList());
            
            // 删除玩家参与记录
            playerSessionsService.remove(
                    new QueryWrapper<com.example.demo.domain.PlayerSessions>().in("game_session_id", sessionIds));
        }
        
        // 3. 删除相关的线索（先删除与游戏会话关联的线索）
        if (!gameSessions.isEmpty()) {
            List<Long> sessionIds = gameSessions.stream()
                    .map(com.example.demo.domain.GameSessions::getSession_id)
                    .collect(java.util.stream.Collectors.toList());
            
            // 删除与游戏会话关联的线索
            cluesService.remove(
                    new QueryWrapper<com.example.demo.domain.Clues>().in("game_session_id", sessionIds));
        }
        
        // 4. 删除与剧本直接关联的线索
        cluesService.remove(new QueryWrapper<com.example.demo.domain.Clues>().eq("script_id", deleteRequest.getId()));
        
        // 5. 删除相关的游戏会话
        gameSessionsService.remove(new QueryWrapper<com.example.demo.domain.GameSessions>().eq("script_id", deleteRequest.getId()));
        
        // 6. 删除相关的角色
        roleService.remove(new QueryWrapper<com.example.demo.domain.Roles>().eq("script_id", deleteRequest.getId()));
        
        // 7. 最后删除剧本本身
        boolean result = scriptService.removeById(deleteRequest.getId());
        
        return ResultUtils.success(result);
    }

    /**
     * 更新剧本
     *
     * @param scripts 剧本信息
     * @return 更新结果
     */
    @PostMapping("/update")
    @ApiOperation(value = "更新剧本", notes = "更新剧本详细信息")
    public BaseResponse<Boolean> updateScript(@RequestBody Scripts scripts) {
        ThrowUtils.throwIf(scripts == null || scripts.getScript_id() == null,
                com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        boolean result = scriptService.updateById(scripts);
        return ResultUtils.success(result);
    }

    /**
     * 根据ID获取剧本
     *
     * @param id 剧本ID
     * @return 剧本信息
     */
    @GetMapping("/get")
    @ApiOperation(value = "获取剧本详情", notes = "根据ID获取剧本详细信息")
    public BaseResponse<Scripts> getScriptById(Long id) {
        ThrowUtils.throwIf(id == null || id <= 0, com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        Scripts scripts = scriptService.getById(id);
        return ResultUtils.success(scripts);
    }

    /**
     * 分页获取剧本列表
     *
     * @param pageRequest 分页参数
     * @return 剧本分页列表
     */
    @PostMapping("/list/page")
    @ApiOperation(value = "分页获取剧本列表", notes = "分页查询所有剧本信息")
    public BaseResponse<Page<Scripts>> getScriptListByPage(@RequestBody PageRequest pageRequest) {
        ThrowUtils.throwIf(pageRequest == null, com.example.demo.execption.ErrorCode.PARAMS_ERROR);

        Page<Scripts> page = new Page<>(pageRequest.getCurrent(), pageRequest.getPageSize());
        QueryWrapper<Scripts> queryWrapper = new QueryWrapper<>();
        // 可添加其他查询条件

        Page<Scripts> scriptPage = scriptService.getScriptPage(page, queryWrapper);
        // 手动计算total和pages
        List<Scripts> allScripts = scriptService.list(queryWrapper);
        if (allScripts != null && !allScripts.isEmpty()) {
            scriptPage.setTotal(allScripts.size());
            scriptPage.setPages((long) Math.ceil((double) allScripts.size() / pageRequest.getPageSize()));
        }
        return ResultUtils.success(scriptPage);
    }

    /**
     * 获取剧本评分排行榜
     *
     * @param pageRequest 分页参数
     * @return 剧本评分排行榜
     */
    @PostMapping("/rating/rank")
    @ApiOperation(value = "剧本评分排行榜", notes = "获取按评分排序的剧本排行榜")
    public BaseResponse<Page<Scripts>> getRatingRank(@RequestBody PageRequest pageRequest) {
        ThrowUtils.throwIf(pageRequest == null, com.example.demo.execption.ErrorCode.PARAMS_ERROR);

        Page<Scripts> page = new Page<>(pageRequest.getCurrent(), pageRequest.getPageSize());
        Page<Scripts> scriptPage = scriptService.getRatingRank(page);
        // 手动计算total和pages
        List<Scripts> allScripts = scriptService.list(new QueryWrapper<>());
        if (allScripts != null && !allScripts.isEmpty()) {
            scriptPage.setTotal(allScripts.size());
            scriptPage.setPages((long) Math.ceil((double) allScripts.size() / pageRequest.getPageSize()));
        }
        return ResultUtils.success(scriptPage);
    }
}
