package com.hxsay.device.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hxsay.device.dao.pojo.Device;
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

    @PostMapping("/addRootDevice")
    public CommonResult<String> addRootDevice(@RequestBody Device device) {
        devicesService.addRootDevice(device);
        return CommonResult.success("添加成功");
    }

    @PutMapping("/update")
    public CommonResult<String> updateDevice(@RequestBody Device device) {
        devicesService.updateById(device);
        return CommonResult.success("修改成功");
    }

    @DeleteMapping("/delete")
    public CommonResult<String> deleteDevice(@RequestBody Device device) {
        devicesService.removeById(device);
        return CommonResult.success("删除成功");
    }

    @GetMapping("/list")
    public CommonResult<IPage<Device>> listDevices( @RequestParam("pageSize")  Integer pageSize,
                                                    @RequestParam("pageNum") Integer pageNum) {
        IPage<Device> page = new Page<>(pageNum, pageSize);
        IPage<Device> deviceIPage = devicesService.listDevices(page);
        return CommonResult.success(deviceIPage);
    }

    @PostMapping("/addChildDevice")
    public CommonResult<String> addChildDevice(@RequestBody Device device) {
        devicesService.addChildDevice(device);
        return CommonResult.success("添加成功");
    }

}
