// 文件路径: src/main/java/com/example/demo/service/impl/PlayerServiceImpl.java
package com.example.demo.service.impl;

import cn.hutool.crypto.digest.DigestUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.domain.Players;
import com.example.demo.domain.dto.PlayerLoginDTO;
import com.example.demo.domain.dto.PlayerRegisterDTO;
import com.example.demo.mapper.PlayersMapper;
import com.example.demo.execption.BusinessException;
import com.example.demo.execption.ErrorCode;
import com.example.demo.service.PlayersService;
import org.springframework.stereotype.Service;

@Service
public class PlayersServiceImpl extends ServiceImpl<PlayersMapper, Players> implements PlayersService {

    @Override
    public Players register(PlayerRegisterDTO playerRegisterDTO) {
        // 检查昵称是否已存在
        QueryWrapper<Players> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("nickname", playerRegisterDTO.getNickname());
        if (this.count(queryWrapper) > 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "昵称已存在");
        }

        // 创建新玩家
        Players player = new Players();
        player.setNickname(playerRegisterDTO.getNickname());
        player.setGender(playerRegisterDTO.getGender());
        // 密码加密存储
        player.setPassword(DigestUtil.md5Hex(playerRegisterDTO.getPassword()));
        player.setGame_count(0);
        player.setTotal_score(java.math.BigDecimal.ZERO);

        boolean saved = this.save(player);
        if (!saved) {
            throw new BusinessException(ErrorCode.OPERATION_ERROR, "注册失败");
        }

        // 清除密码信息后返回
        player.setPassword(null);
        return player;
    }

    @Override
    public Players login(PlayerLoginDTO playerLoginDTO) {
        // 根据昵称查找玩家
        QueryWrapper<Players> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("nickname", playerLoginDTO.getNickname());
        Players player = this.getOne(queryWrapper);

        if (player == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND_ERROR, "用户不存在");
        }

        // 验证密码
        String encryptedPassword = DigestUtil.md5Hex(playerLoginDTO.getPassword());
        if (!encryptedPassword.equals(player.getPassword())) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "密码错误");
        }

        // 清除密码信息后返回
        player.setPassword(null);
        return player;
    }

    @Override
    public Players getPlayerInfo(Long playerId) {
        Players player = this.getById(playerId);
        if (player == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND_ERROR, "用户不存在");
        }

        // 清除密码信息后返回
        player.setPassword(null);
        return player;
    }

    @Override
    public Page<Players> getPlayerPage(Page<Players> page, QueryWrapper<Players> queryWrapper) {
        return this.page(page, queryWrapper);
    }
}
