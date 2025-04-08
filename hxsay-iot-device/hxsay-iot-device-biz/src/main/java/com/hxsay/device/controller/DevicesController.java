package com.hxsay.device.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hxsay.device.dao.Device;
import com.hxsay.device.service.IDevicesService;
import hxsay.iot.common.domain.entity.CommonResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author hxsay
 * @since 2025-04-08
 */
@Tag(name = "设备管理-基础信息")
@RestController
@RequestMapping("/device")
public class DevicesController {
    @Autowired
    private IDevicesService devicesService;

    @PostMapping("/add")
    public void addDevice(@RequestBody Device device) {
        devicesService.save(device);
    }

    @PutMapping("/update")
    public void updateDevice(@RequestBody Device device) {
        devicesService.updateById(device);
    }

    @DeleteMapping("/delete")
    public void deleteDevice(@RequestBody Device device) {
        devicesService.removeById(device);
    }

    @GetMapping("/list")
    public CommonResult<IPage<Device>> listDevices(Integer pageSize,Integer pageNum) {
        IPage<Device> page = new Page<>(pageNum, pageSize);
        IPage<Device> deviceIPage = devicesService.listDevices(page);
        return CommonResult.success(deviceIPage);
    }

}
