package com.ruoyi.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName(value = "unit_contact")
public class UnitContact {
    @TableId(value = "uuid", type = IdType.NONE)
    private Object uuid;

    @TableField(value = "unit_name")
    private String unitName;

    @TableField(value = "unit_leader")
    private String unitLeader;

    @TableField(value = "name")
    private String name;

    @TableField(value = "position")
    private String position;

    @TableField(value = "phone")
    private String phone;

    @TableField(value = "notes")
    private String notes;

    @TableField(value = "update_time")
    private LocalDateTime updateTime;

    @TableField(value = "data_source")
    private String dataSource;
}
