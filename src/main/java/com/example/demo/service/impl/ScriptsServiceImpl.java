package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.domain.Scripts;
import com.example.demo.mapper.ScriptsMapper;
import com.example.demo.service.ScriptsService;
import org.springframework.stereotype.Service;

/**
* @author lenovo
* @description 针对表【scripts】的数据库操作Service实现
* @createDate 2025-12-20 00:36:36
*/
@Service
public class ScriptsServiceImpl extends ServiceImpl<ScriptsMapper, Scripts>
    implements ScriptsService {

    @Override
    public Page<Scripts> getScriptPage(Page<Scripts> page, QueryWrapper<Scripts> queryWrapper) {
        return this.page(page, queryWrapper);
    }

    @Override
    public Page<Scripts> getRatingRank(Page<Scripts> page) {
        QueryWrapper<Scripts> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("rating");
        return this.page(page, queryWrapper);
    }


}




