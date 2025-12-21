// 文件路径: src/main/java/com/example/demo/service/ClueService.java
package com.example.demo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.domain.Clues;
import com.example.demo.domain.dto.ClueUnlockDTO;


public interface CluesService extends IService<Clues> {
    /**
     * 解锁线索
     * @param clueUnlockDTO 线索解锁信息
     * @return 更新后的线索
     */
    Clues unlockClue(ClueUnlockDTO clueUnlockDTO);

    /**
     * 分页获取线索列表
     * @param page 分页参数
     * @param queryWrapper 查询条件
     * @return 线索分页列表
     */
    Page<Clues> getCluePage(Page<Clues> page, QueryWrapper<Clues> queryWrapper);
}
