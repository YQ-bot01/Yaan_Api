package com.ruoyi.web.controller.system;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.domain.TerrainData;
import com.ruoyi.system.domain.entity.RemotesensingImage;
import com.ruoyi.system.service.RemotesensingImageService;
import com.ruoyi.system.service.TerrainDataService;
import com.ruoyi.system.service.impl.TerrainDataServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
* (terrain_data)表控制层
*
* @author xxxxx
*/
@RestController
@RequestMapping("/terrain_data")
public class TerrainDataController {
/**
* 服务对象
*/

    @Resource
    private TerrainDataService terrainDataService;

    //遥感影像---搜索
    @GetMapping("/queryTD")
    public AjaxResult queryRI(@RequestParam(value = "inputData", required = false) String inputData) {
        LambdaQueryWrapper<TerrainData> wrapper = new LambdaQueryWrapper<>();
        if (inputData != null && !inputData.trim().isEmpty()) {
            wrapper
                    .like(TerrainData::getName, inputData)
                    .or()
                    .like(TerrainData::getPath, inputData)
                    .or()
                    .apply("TO_CHAR(create_time, 'YYYY-MM-DD HH24:MI:SS') LIKE {0}", "%" + inputData + "%")
                    .or()
                    .apply("TO_CHAR(shooting_time, 'YYYY-MM-DD HH24:MI:SS') LIKE {0}", "%" + inputData + "%");
        }
        List<TerrainData> resultList = terrainDataService.list(wrapper);
        return AjaxResult.success(resultList);
    }

    //遥感影像---增
    @PostMapping("/addTD")
    public AjaxResult addTD(@RequestBody TerrainData terrainData){  //使 JSON 数据自动映射到 RemotesensingImage 对象的字段中
        System.out.println("从前端传过来的数据:"+terrainData);
        try {
            terrainData.generateUuidIfNotPresent();
            return AjaxResult.success(terrainDataService.save(terrainData));
        } catch (Exception e) {
            e.printStackTrace(); // 打印异常信息
            return AjaxResult.error("保存失败: " + e.getMessage());
        }

    }

    //遥感影像---删
    @DeleteMapping("/removeTD")
    public AjaxResult removeTD(@RequestParam(value = "uuid") String uuid) {
        return AjaxResult.success(terrainDataService.removeById(uuid));
    }

    //遥感影像---改
    @PostMapping("/updaTD")
    public AjaxResult updaTD(@RequestBody TerrainData terrainData) {
        return AjaxResult.success(terrainDataService.updateById(terrainData));
    }

    //遥感影像---查
    @PostMapping("/searchTD")
    public AjaxResult searchTD(){

        LambdaQueryWrapper<TerrainData> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(TerrainData::getName);
        return AjaxResult.success(terrainDataService.list(wrapper));

    }

    // 遥感影像---筛选
    @PostMapping("/filterTD")
    public AjaxResult filterTD(@RequestBody TerrainData terrainData) {
        LambdaQueryWrapper<TerrainData> wrapper = new LambdaQueryWrapper<>();
        // 名称字段筛选
        if (terrainData.getName() != null && !terrainData.getName().trim().isEmpty()) {
            wrapper.like(TerrainData::getName, terrainData.getName());
        }

        // 路径字段筛选
        if (terrainData.getPath() != null && !terrainData.getPath().trim().isEmpty()) {
            wrapper.like(TerrainData::getPath, terrainData.getPath());
        }
        // 处理时间字段
        if (terrainData.getCreateTime() != null) {
            // 将 LocalDateTime 视为 UTC 时间并转换为本地时区
            ZonedDateTime utcTime = terrainData.getCreateTime().atZone(ZoneId.of("UTC"));
            ZonedDateTime localTime = utcTime.withZoneSameInstant(ZoneId.systemDefault());

            // 格式化为数据库中匹配的格式字符串
            String formattedTime = localTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            // 将格式化后的时间应用到查询中
            wrapper.apply("TO_CHAR(create_time, 'YYYY-MM-DD HH24:MI:SS') LIKE {0}", "%" + formattedTime + "%");
        }

        // 处理 `shootingTime` 字段  ge 表示大于或等于，用于范围查询，特别是处理日期或数值字段。
        if (terrainData.getShootingTime() != null) {
            // 将 LocalDateTime 视为 UTC 时间并转换为本地时区
            ZonedDateTime utcTime = terrainData.getShootingTime().atZone(ZoneId.of("UTC"));
            ZonedDateTime localTime = utcTime.withZoneSameInstant(ZoneId.systemDefault());

            // 格式化为数据库中匹配的格式字符串
            String formattedTime = localTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            // 将格式化后的时间应用到查询中
            wrapper.apply("TO_CHAR(shooting_time, 'YYYY-MM-DD HH24:MI:SS') LIKE {0}", "%" + formattedTime + "%");
        }

        List<TerrainData> resultList = terrainDataService.list(wrapper);
        return AjaxResult.success(resultList);
    }

}

