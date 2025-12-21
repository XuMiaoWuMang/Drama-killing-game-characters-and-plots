// 文件路径: src/main/java/com/example/demo/service/impl/RoleServiceImpl.java
package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.domain.Roles;
import com.example.demo.mapper.RolesMapper;
import com.example.demo.service.RolesService;
import org.springframework.stereotype.Service;

@Service
public class RolesServiceImpl extends ServiceImpl<RolesMapper, Roles> implements RolesService {

    @Override
    public Page<Roles> getRolePage(Page<Roles> page, QueryWrapper<Roles> queryWrapper) {
        return this.page(page, queryWrapper);
    }
}
