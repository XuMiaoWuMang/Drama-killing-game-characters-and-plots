package com.example.demo.controller;

import java.util.List;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.common.BaseResponse;
import com.example.demo.common.DeleteRequest;
import com.example.demo.common.PageRequest;
import com.example.demo.common.ResultUtils;
import com.example.demo.domain.Roles;
import com.example.demo.execption.ThrowUtils;
import com.example.demo.service.RolesService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 角色控制器
 */
@RestController
@RequestMapping("/role")
@Api(tags = "角色管理")
public class RoleController {

    @Resource
    private RolesService roleService;

    /**
     * 创建角色
     *
     * @param roles 角色信息
     * @return 创建结果
     */
    @PostMapping("/add")
    @ApiOperation(value = "创建角色", notes = "为剧本添加新角色")
    public BaseResponse<Long> addRole(@RequestBody Roles roles) {
        ThrowUtils.throwIf(roles == null, com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        boolean result = roleService.save(roles);
        ThrowUtils.throwIf(!result, com.example.demo.execption.ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(roles.getRole_id());
    }

    /**
     * 删除角色
     *
     * @param deleteRequest 删除请求
     * @return 删除结果
     */
    @PostMapping("/delete")
    @ApiOperation(value = "删除角色", notes = "根据ID删除指定角色")
    public BaseResponse<Boolean> deleteRole(@RequestBody DeleteRequest deleteRequest) {
        ThrowUtils.throwIf(deleteRequest == null || deleteRequest.getId() <= 0,
                com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        boolean result = roleService.removeById(deleteRequest.getId());
        return ResultUtils.success(result);
    }

    /**
     * 更新角色
     *
     * @param roles 角色信息
     * @return 更新结果
     */
    @PostMapping("/update")
    @ApiOperation(value = "更新角色", notes = "更新角色详细信息")
    public BaseResponse<Boolean> updateRole(@RequestBody Roles roles) {
        ThrowUtils.throwIf(roles == null || roles.getRole_id() == null,
                com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        boolean result = roleService.updateById(roles);
        return ResultUtils.success(result);
    }

    /**
     * 根据ID获取角色
     *
     * @param id 角色ID
     * @return 角色信息
     */
    @GetMapping("/get")
    @ApiOperation(value = "获取角色详情", notes = "根据ID获取角色详细信息")
    public BaseResponse<Roles> getRoleById(Long id) {
        ThrowUtils.throwIf(id == null || id <= 0, com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        Roles roles = roleService.getById(id);
        return ResultUtils.success(roles);
    }

    /**
     * 分页获取角色列表
     *
     * @param pageRequest 分页参数
     * @return 角色分页列表
     */
    @PostMapping("/list/page")
    @ApiOperation(value = "分页获取角色列表", notes = "分页查询所有角色信息")
    public BaseResponse<Page<Roles>> getRoleListByPage(@RequestBody PageRequest pageRequest) {
        ThrowUtils.throwIf(pageRequest == null, com.example.demo.execption.ErrorCode.PARAMS_ERROR);

        Page<Roles> page = new Page<>(pageRequest.getCurrent(), pageRequest.getPageSize());
        QueryWrapper<Roles> queryWrapper = new QueryWrapper<>();
        // 可添加其他查询条件

        Page<Roles> rolePage = roleService.getRolePage(page, queryWrapper);
        // 手动计算total和pages
        List<Roles> allRoles = roleService.list(queryWrapper);
        if (allRoles != null && !allRoles.isEmpty()) {
            rolePage.setTotal(allRoles.size());
            rolePage.setPages((long) Math.ceil((double) allRoles.size() / pageRequest.getPageSize()));
        }
        return ResultUtils.success(rolePage);
    }
}
