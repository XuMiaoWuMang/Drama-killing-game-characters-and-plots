// 文件路径: src/main/java/com/example/demo/dto/ClueUnlockDTO.java
package com.example.demo.domain.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class ClueUnlockDTO implements Serializable {
    private Long clueId;
    private Long playerId;
    
    private static final long serialVersionUID = 1L;
}
