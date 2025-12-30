package com.example.demo.controller;

import java.util.List;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.common.BaseResponse;
import com.example.demo.common.PageRequest;
import com.example.demo.common.ResultUtils;
import com.example.demo.domain.Players;
import com.example.demo.domain.dto.PlayerLoginDTO;
import com.example.demo.domain.dto.PlayerRegisterDTO;
import com.example.demo.execption.ThrowUtils;
import com.example.demo.service.PlayersService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 玩家控制类
 */
@RestController
@RequestMapping("/player")
@Api(tags = "玩家管理")
public class PlayerController {

    @Resource
    private PlayersService playerService;

    /**
     * 用户注册
     *
     * @param playerRegisterDTO 注册信息
     * @return 注册结果
     */
    @PostMapping("/register")
    @ApiOperation(value = "用户注册", notes = "新用户注册账号")
    public BaseResponse<Players> register(@RequestBody PlayerRegisterDTO playerRegisterDTO) {
        ThrowUtils.throwIf(playerRegisterDTO == null, com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        Players player = playerService.register(playerRegisterDTO);
        return ResultUtils.success(player);
    }

    /**
     * 用户登录
     *
     * @param playerLoginDTO 登录信息
     * @return 登录结果
     */
    @PostMapping("/login")
    @ApiOperation(value = "用户登录", notes = "已注册用户登录系统")
    public BaseResponse<Players> login(@RequestBody PlayerLoginDTO playerLoginDTO) {
        ThrowUtils.throwIf(playerLoginDTO == null, com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        Players player = playerService.login(playerLoginDTO);
        return ResultUtils.success(player);
    }

    /**
     * 获取当前用户信息
     *
     * @param request 请求
     * @return 用户信息
     */
    @GetMapping("/info")
    @ApiOperation(value = "获取当前用户信息", notes = "获取当前登录用户的详细资料")
    public BaseResponse<Players> getCurrentUserInfo(HttpServletRequest request) {
        // 这里应该从session或者token中获取当前用户ID
        // 暂时使用示例ID
        Long playerId = 1L;
        Players player = playerService.getPlayerInfo(playerId);
        return ResultUtils.success(player);
    }

    /**
     * 获取用户信息
     *
     * @param id 用户ID
     * @return 用户信息
     */
    @GetMapping("/get")
    @ApiOperation(value = "获取指定用户信息", notes = "根据用户ID获取指定用户的详细资料")
    public BaseResponse<Players> getPlayerInfo(Long id) {
        ThrowUtils.throwIf(id == null || id <= 0, com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        Players player = playerService.getPlayerInfo(id);
        return ResultUtils.success(player);
    }

    /**
     * 分页获取用户列表
     *
     * @param pageRequest 分页参数
     * @return 用户分页列表
     */
    @PostMapping("/list/page")
    @ApiOperation(value = "分页获取用户列表", notes = "分页查询所有用户信息")
    public BaseResponse<Page<Players>> getPlayerListByPage(@RequestBody PageRequest pageRequest) {
        ThrowUtils.throwIf(pageRequest == null, com.example.demo.execption.ErrorCode.PARAMS_ERROR);

        Page<Players> page = new Page<>(pageRequest.getCurrent(), pageRequest.getPageSize());
        QueryWrapper<Players> queryWrapper = new QueryWrapper<>();
        // 可添加其他查询条件

        Page<Players> playerPage = playerService.getPlayerPage(page, queryWrapper);
        // 手动计算total和pages
        List<Players> allPlayers = playerService.list(queryWrapper);
        if (allPlayers != null && !allPlayers.isEmpty()) {
            playerPage.setTotal(allPlayers.size());
            playerPage.setPages((long) Math.ceil((double) allPlayers.size() / pageRequest.getPageSize()));
        }
        return ResultUtils.success(playerPage);
    }
}
