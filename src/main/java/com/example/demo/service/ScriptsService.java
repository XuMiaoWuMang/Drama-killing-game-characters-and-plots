package com.example.demo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.domain.Scripts;
/**
* @author lenovo
* @description 针对表【scripts】的数据库操作Service
* @createDate 2025-12-20 00:36:36
*/
public interface ScriptsService extends IService<Scripts> {

    /**
     * 分页获取剧本列表
     * @param page 分页参数
     * @param queryWrapper 查询条件
     * @return 剧本分页列表
     */
    Page<Scripts> getScriptPage(Page<Scripts> page, QueryWrapper<Scripts> queryWrapper);

    /**
     * 获取评分排行榜
     * @param page 分页参数
     * @return 剧本评分排行榜
     */
    Page<Scripts> getRatingRank(Page<Scripts> page);
}
