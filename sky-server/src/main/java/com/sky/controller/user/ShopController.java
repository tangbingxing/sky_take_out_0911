package com.sky.controller.user;

import com.sky.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(tags = "店铺相关接口")
@Slf4j
@RequestMapping("/user/shop")
@RestController("userShopController")
public class ShopController {
    public static final String SHOP_STATUS = "SHOP_STATUS";

    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * 获取营业状态
     * @return
     */
    @ApiOperation("获取营业状态")
    @GetMapping("/status")
    public Result getStatus(){
        //1.调用redisTemplate，获取valueOpreations对象
        ValueOperations valueOperations = redisTemplate.opsForValue();

        //2.通过valueOpreations对象，取出状态key对应的值
        Object status = valueOperations.get(SHOP_STATUS);
        log.info("获取营业状态...{}", status);
        return Result.success(status);
    }
}
