// 文件路径: src/main/java/com/example/demo/service/impl/ClueServiceImpl.java
package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.domain.Clues;
import com.example.demo.domain.dto.ClueUnlockDTO;
import com.example.demo.mapper.CluesMapper;
import com.example.demo.execption.BusinessException;
import com.example.demo.execption.ErrorCode;
import com.example.demo.service.CluesService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CluesServiceImpl extends ServiceImpl<CluesMapper, Clues> implements CluesService {

    @Override
    @Transactional
    public Clues unlockClue(ClueUnlockDTO clueUnlockDTO) {
        Clues clue = this.getById(clueUnlockDTO.getClueId());
        if (clue == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND_ERROR, "线索不存在");
        }

        if (clue.getIs_unlocked()>0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "线索已被解锁");
        }

        clue.setIs_unlocked(1);

        boolean updated = this.updateById(clue);
        if (!updated) {
            throw new BusinessException(ErrorCode.OPERATION_ERROR, "解锁线索失败");
        }

        return clue;
    }

    @Override
    public Page<Clues> getCluePage(Page<Clues> page, QueryWrapper<Clues> queryWrapper) {
        // 使用MyBatis-Plus的page方法自动处理分页
        return this.page(page, queryWrapper);
    }
}
