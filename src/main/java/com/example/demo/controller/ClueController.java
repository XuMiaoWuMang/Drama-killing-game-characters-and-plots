package com.example.demo.controller;

import java.util.List;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.common.BaseResponse;
import com.example.demo.common.DeleteRequest;
import com.example.demo.common.PageRequest;
import com.example.demo.common.ResultUtils;
import com.example.demo.domain.Clues;
import com.example.demo.domain.dto.ClueUnlockDTO;
import com.example.demo.execption.ThrowUtils;
import com.example.demo.service.CluesService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/*
 * 线索控制类
 */
@RestController
@RequestMapping("/clue")
@Api(tags = "线索管理")
public class ClueController {

    @Resource
    private CluesService clueService;

    /**
     * 解锁线索
     *
     * @param clueUnlockDTO 线索解锁信息
     * @return 解锁结果
     */
    @PostMapping("/unlock")
    @ApiOperation(value = "解锁线索", notes = "玩家解锁指定线索")
    public BaseResponse<Clues> unlockClue(@RequestBody ClueUnlockDTO clueUnlockDTO) {
        ThrowUtils.throwIf(clueUnlockDTO == null, com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        Clues clue = clueService.unlockClue(clueUnlockDTO);
        return ResultUtils.success(clue);
    }

    /**
     * 创建线索
     *
     * @param clues 线索信息
     * @return 创建结果
     */
    @PostMapping("/add")
    @ApiOperation(value = "创建线索", notes = "为剧本添加新线索")
    public BaseResponse<Long> addClue(@RequestBody Clues clues) {
        ThrowUtils.throwIf(clues == null, com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        boolean result = clueService.save(clues);
        ThrowUtils.throwIf(!result, com.example.demo.execption.ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(clues.getClue_id());
    }

    /**
     * 删除线索
     *
     * @param deleteRequest 删除请求
     * @return 删除结果
     */
    @PostMapping("/delete")
    @ApiOperation(value = "删除线索", notes = "根据ID删除指定线索")
    public BaseResponse<Boolean> deleteClue(@RequestBody DeleteRequest deleteRequest) {
        ThrowUtils.throwIf(deleteRequest == null || deleteRequest.getId() <= 0,
                com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        boolean result = clueService.removeById(deleteRequest.getId());
        return ResultUtils.success(result);
    }

    /**
     * 更新线索
     *
     * @param clues 线索信息
     * @return 更新结果
     */
    @PostMapping("/update")
    @ApiOperation(value = "更新线索", notes = "更新线索详细信息")
    public BaseResponse<Boolean> updateClue(@RequestBody Clues clues) {
        ThrowUtils.throwIf(clues == null || clues.getClue_id() == null,
                com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        boolean result = clueService.updateById(clues);
        return ResultUtils.success(result);
    }

    /**
     * 根据ID获取线索
     *
     * @param id 线索ID
     * @return 线索信息
     */
    @GetMapping("/get")
    @ApiOperation(value = "获取线索详情", notes = "根据ID获取线索详细信息")
    public BaseResponse<Clues> getClueById(Long id) {
        ThrowUtils.throwIf(id == null || id <= 0, com.example.demo.execption.ErrorCode.PARAMS_ERROR);
        Clues clues = clueService.getById(id);
        return ResultUtils.success(clues);
    }

    /**
     * 分页获取线索列表
     *
     * @param pageRequest 分页参数
     * @return 线索分页列表
     */
    @PostMapping("/list/page")
    @ApiOperation(value = "分页获取线索列表", notes = "分页查询所有线索信息")
    public BaseResponse<Page<Clues>> getClueListByPage(@RequestBody PageRequest pageRequest) {
        ThrowUtils.throwIf(pageRequest == null, com.example.demo.execption.ErrorCode.PARAMS_ERROR);

        Page<Clues> page = new Page<>(pageRequest.getCurrent(), pageRequest.getPageSize());
        QueryWrapper<Clues> queryWrapper = new QueryWrapper<>();
        // 可添加其他查询条件

        Page<Clues> cluePage = clueService.getCluePage(page, queryWrapper);
        
        // 手动计算total和pages，如果MyBatis-Plus的自动分页不起作用
        List<Clues> allClues = clueService.list(queryWrapper);
        if (allClues != null && !allClues.isEmpty()) {
            cluePage.setTotal(allClues.size());
            cluePage.setPages((long) Math.ceil((double) allClues.size() / pageRequest.getPageSize()));
        }
        
        return ResultUtils.success(cluePage);
    }
}
