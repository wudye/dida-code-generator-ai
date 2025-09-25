package com.mwu.maincode.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class RedissonConfig {
    @Value("${spring.data.redis.host}")
    private String redisHost;

    @Value("${spring.data.redis.port}")
    private Integer redisPort;

//    @Value("${spring.data.redis.password}")
//    private String redisPassword;

    @Value("${spring.data.redis.database}")
    private Integer redisDatabase;

    @Value("${spring.data.redis.retryDelayStrategy:ConstantDelay}")
    private String retryDelayStrategy;

    @Value("${spring.data.redis.reconnectionDelayStrategy:ConstantDelay}")
    private String reconnectionDelayStrategy;

//    private static final String STRATEGY_FULL_JITTER = "FullJitterDelay";
//    private static final String STRATEGY_EQUAL_JITTER = "EqualJitterDelay";
//    private static final String STRATEGY_DECORRELATED_JITTER = "DecorrelatedJitterDelay";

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


//        RedissonConfig.java
//        retryDelay and reconnectionDelay settings added, allowing to define a delay strategy.
//
//                Available implementations:
//
//        FullJitterDelay,
//                EqualJitterDelay,
//                DecorrelatedJitterDelay
//        ConstantDelay.
        // 设置重试延迟策略
//        singleServerConfig.setRetryDelay(resolveDelayStrategy(retryDelayStrategy));
//        // 设置重连延迟策略
//        singleServerConfig.setReconnectionDelay(resolveDelayStrategy(reconnectionDelayStrategy));

        // 如果有密码则设置密码
//        if (redisPassword != null && !redisPassword.isEmpty()) {
//            singleServerConfig.setPassword(redisPassword);
//        }
        return Redisson.create(config);
    }

//    private DelayStrategy resolveDelayStrategy(String strategy) {
//        switch (strategy) {
//            case STRATEGY_FULL_JITTER:
//                return new FullJitterDelay(Duration.ofSeconds(1), Duration.ofSeconds(2));
//            case STRATEGY_EQUAL_JITTER:
//                return new EqualJitterDelay(Duration.ofSeconds(1), Duration.ofSeconds(2));
//            case STRATEGY_DECORRELATED_JITTER:
//                return new DecorrelatedJitterDelay(Duration.ofSeconds(1), Duration.ofSeconds(2));
//            default:
//                return new ConstantDelay(Duration.ofSeconds(1));
//        }
//    }

}
