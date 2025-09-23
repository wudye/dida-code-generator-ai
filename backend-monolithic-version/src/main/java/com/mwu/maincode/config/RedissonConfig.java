package com.mwu.maincode.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.redisson.config.SingleServerConfig;
import org.redisson.spring.cache.RedissonSpringCacheManager;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.CacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
// import org.redisson.connection.RetryDelay;
@Configuration
public class RedissonConfig {
    @Value("${spring.data.redis.host}")
    private String redisHost;

    @Value("${spring.data.redis.port}")
    private Integer redisPort;

    @Value("${spring.data.redis.password}")
    private String redisPassword;

    @Value("${spring.data.redis.database}")
    private Integer redisDatabase;
    @Value("${spring.data.redis.retryDelayStrategy:ConstantDelay}")
    private String retryDelayStrategy;

    @Value("${spring.data.redis.reconnectionDelayStrategy:ConstantDelay}")
    private String reconnectionDelayStrategy;



    @Bean
    public RedissonClient redissonClient() {

        Config config = new Config();




        String address = "redis://" + redisHost + ":" + redisPort;
        SingleServerConfig singleServerConfig = config.useSingleServer()
                .setAddress(address)
                .setDatabase(redisDatabase)
                .setConnectionMinimumIdleSize(1)
                .setConnectionPoolSize(10)
                .setIdleConnectionTimeout(30000)
                .setConnectTimeout(5000)
                .setTimeout(3000)
                .setRetryAttempts(3);
//        // 设置重试延迟策略
//        switch (retryDelayStrategy) {
//            case "FullJitterDelay":
//                singleServerConfig.setRetryDelay(RetryDelay.fullJitterDelay());
//                break;
//            case "EqualJitterDelay":
//                singleServerConfig.setRetryDelay(RetryDelay.equalJitterDelay());
//                break;
//            case "DecorrelatedJitterDelay":
//                singleServerConfig.setRetryDelay(RetryDelay.decorrelatedJitterDelay());
//                break;
//            default:
//                singleServerConfig.setRetryDelay(RetryDelay.constantDelay());
//        }
//
//// 设置重连延迟策略
//        switch (reconnectionDelayStrategy) {
//            case "FullJitterDelay":
//                singleServerConfig.setReconnectionDelay(RetryDelay.fullJitterDelay());
//                break;
//            case "EqualJitterDelay":
//                singleServerConfig.setReconnectionDelay(RetryDelay.equalJitterDelay());
//                break;
//            case "DecorrelatedJitterDelay":
//                singleServerConfig.setReconnectionDelay(RetryDelay.decorrelatedJitterDelay());
//                break;
//            default:
//                singleServerConfig.setReconnectionDelay(RetryDelay.constantDelay());
//        }


        // 如果有密码则设置密码
        if (redisPassword != null && !redisPassword.isEmpty()) {
            singleServerConfig.setPassword(redisPassword);
        }
        return Redisson.create(config);
    }



//    @Bean
//    public CacheManager cacheManager(RedissonClient redissonClient) {
//        return new RedissonSpringCacheManager(redissonClient);
//    }
}
