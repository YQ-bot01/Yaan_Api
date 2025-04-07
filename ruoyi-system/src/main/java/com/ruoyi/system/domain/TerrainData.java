package com.ruoyi.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

import lombok.Data;

@Data
@TableName(value = "terrain_data")
public class TerrainData {
    @TableId(value = "uuid", type = IdType.NONE)
    private String uuid;
    public void generateUuidIfNotPresent() {
        if (this.uuid == null || this.uuid.trim().isEmpty()) {
            this.uuid = UUID.randomUUID().toString();
        }
    }

    @TableField(value = "\"name\"")
    private String name;

    @TableField(value = "\"path\"")
    private String path;

    @TableField(value = "create_time")
    private LocalDateTime createTime;

    @TableField(value = "shooting_time")
    private LocalDateTime shootingTime;



}

