package com.example.demo.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 
 * @TableName clues
 */
@TableName(value ="clues")
@Data
public class Clues {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long clue_id;

    /**
     * 
     */
    private Long script_id;

    /**
     * 
     */
    private Long related_role_id;

    /**
     * 
     */
    private String clue_content;

    /**
     * 
     */
    private String unlock_condition;

    /**
     * 
     */
    private Integer appear_round;

    /**
     * 
     */
    private Integer is_unlocked;

    /**
     * 
     */
    private Long game_session_id;
}