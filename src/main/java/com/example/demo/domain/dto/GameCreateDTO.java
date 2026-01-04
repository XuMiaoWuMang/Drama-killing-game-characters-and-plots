// 文件路径: src/main/java/com/example/demo/dto/GameCreateDTO.java
package com.example.demo.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class GameCreateDTO implements Serializable {
    @JsonProperty("script_id")
    private Long scriptId;
    
    @JsonProperty("host_id")
    private Long hostId;
    
    private static final long serialVersionUID = 1L;
}
