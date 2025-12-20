package com.example.demo.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 
 * @TableName player_sessions
 */
@TableName(value ="player_sessions")
@Data
public class PlayerSessions {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long player_session_id;

    /**
     * 
     */
    private Long game_session_id;

    /**
     * 
     */
    private Long player_id;

    /**
     * 
     */
    private Long role_id;

    /**
     * 
     */
    private Integer score;

    /**
     * 
     */
    private String evaluation;
}