// 文件路径: src/main/java/com/example/demo/dto/GameCreateDTO.java
package com.example.demo.domain.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class GameCreateDTO implements Serializable {
    private Long scriptId;
    private Long hostId;
    
    private static final long serialVersionUID = 1L;
}
