// 文件路径: src/main/java/com/example/demo/service/RoleService.java
package com.example.demo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.domain.Roles;

public interface RolesService extends IService<Roles> {
    /**
     * 分页获取角色列表
     * @param page 分页参数
     * @param queryWrapper 查询条件
     * @return 角色分页列表
     */
    Page<Roles> getRolePage(Page<Roles> page, QueryWrapper<Roles> queryWrapper);
}
