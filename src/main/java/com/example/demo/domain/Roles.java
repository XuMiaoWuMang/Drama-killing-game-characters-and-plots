package com.example.demo.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 
 * @TableName roles
 */
@TableName(value ="roles")
@Data
public class Roles {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long role_id;

    /**
     * 
     */
    private Long script_id;

    /**
     * 
     */
    private String role_name;

    /**
     * 
     */
    private String gender;

    /**
     * 
     */
    private Integer age;

    /**
     * 
     */
    private String background_story;

    /**
     * 
     */
    private Boolean is_murderer;
}