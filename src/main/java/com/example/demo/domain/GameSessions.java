package com.example.demo.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName game_sessions
 */
@TableName(value ="game_sessions")
@Data
public class GameSessions {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long session_id;

    /**
     * 
     */
    private Long script_id;

    /**
     * 
     */
    private Long host_id;

    /**
     * 
     */
    private Date start_time;

    /**
     * 
     */
    private Date end_time;

    /**
     * 
     */
    private String status;

    /**
     * 
     */
    private Integer current_round;
}