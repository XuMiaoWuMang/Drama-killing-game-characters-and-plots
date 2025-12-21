package com.example.demo.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 
 * @TableName story_branches
 */
@TableName(value ="story_branches")
@Data
public class StoryBranches {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long branch_id;

    /**
     * 
     */
    private Long script_id;

    /**
     * 
     */
    private String trigger_condition;

    /**
     * 
     */
    private String branch_description;

    /**
     * 
     */
    private Long next_branch_id;
}