// 文件路径: src/main/java/com/example/demo/dto/PlayerRegisterDTO.java
package com.example.demo.domain.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class PlayerRegisterDTO implements Serializable {
    private String nickname;
    private String password;
    private String gender;
    
    private static final long serialVersionUID = 1L;
}
