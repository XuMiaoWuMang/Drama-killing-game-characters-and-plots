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
 * @TableName scripts
 */
@TableName(value ="scripts")
@Data
public class Scripts {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long script_id;

    /**
     * 
     */
    private String name;

    /**
     * 
     */
    private String author;

    /**
     * 
     */
    private String difficulty;

    /**
     * 
     */
    private Integer duration;

    /**
     * 
     */
    private String description;

    /**
     * 
     */
    private BigDecimal rating;

    /**
     * 
     */
    private Date create_time;
}