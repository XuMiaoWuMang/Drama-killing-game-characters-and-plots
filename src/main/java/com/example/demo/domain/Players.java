package com.example.demo.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName players
 */
@TableName(value ="players")
@Data
public class Players {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long player_id;

    /**
     * 
     */
    private String nickname;

    /**
     * 
     */
    private String gender;

    /**
     * 
     */
    private String password;

    /**
     * 
     */
    private Date register_time;

    /**
     * 
     */
    private Integer game_count;

    /**
     * 
     */
    private BigDecimal total_score;
}