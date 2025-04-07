package com.ruoyi.web.controller.system;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.ruoyi.system.domain.UnitContact;
import com.ruoyi.system.domain.entity.DisasterReliefSupplies;
import com.ruoyi.system.domain.entity.EmergencyShelters;
import com.ruoyi.system.domain.entity.RescueTeamsInfo;
import com.ruoyi.system.service.UnitContactService;
import com.ruoyi.system.service.impl.UnitContactServiceImpl;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
* (unit_contact)表控制层
*
* @author xxxxx
*/
@RestController
@RequestMapping("/unitContact")
public class UnitContactController {
/**
* 服务对象
*/
@Resource
private UnitContactService unitContactService;

    @GetMapping("/unitContactList")
    public List<UnitContact> reservesList() {
        return unitContactService.list();
    }

    @PostMapping("/searchUnitContact")
    public List<UnitContact> searchUnitContact(@RequestParam("inputData") String inputData) {
        // 如果 inputData 为空，直接返回所有数据
        if (inputData == null || inputData.trim().isEmpty()) {
            return unitContactService.list();
        }

        // 构建模糊查询条件
        LambdaQueryWrapper<UnitContact> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(UnitContact::getUnitName, inputData)
                .or().like(UnitContact::getUnitLeader, inputData)
                .or().like(UnitContact::getName, inputData)
                .or().like(UnitContact::getPosition, inputData)
                .or().like(UnitContact::getPhone, inputData)
                .or().like(UnitContact::getDataSource, inputData)
                .or().like(UnitContact::getNotes, inputData);

        // 查询并返回匹配结果
        return unitContactService.list(queryWrapper);
    }

    @DeleteMapping("/deleteUnitContact/{uuid}")
    public boolean deleteUnitContact(@PathVariable String uuid) {
        return unitContactService.removeById(uuid);
    }

    @PutMapping("/updateUnitContact")
    public boolean updateUnitContact(@RequestBody UnitContact unitContact) {
        return unitContactService.updateById(unitContact);

    }

    @PostMapping("/addUnitContact")
    public boolean addUnitContact(@RequestBody UnitContact unitContact) {
        return unitContactService.save(unitContact);
    }





}
