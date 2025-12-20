package com.example.demo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.domain.PlayerSessions;
import com.example.demo.service.PlayerSessionsService;
import com.example.demo.mapper.PlayerSessionsMapper;
import org.springframework.stereotype.Service;

/**
* @author lenovo
* @description 针对表【player_sessions】的数据库操作Service实现
* @createDate 2025-12-20 00:36:36
*/
@Service
public class PlayerSessionsServiceImpl extends ServiceImpl<PlayerSessionsMapper, PlayerSessions>
    implements PlayerSessionsService{

}




