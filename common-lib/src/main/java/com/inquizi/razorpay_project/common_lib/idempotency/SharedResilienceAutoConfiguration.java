package com.inquizi.razorpay_project.common_lib.idempotency;

import com.inquizi.razorpay_project.common_lib.context.MerchantContext;
import com.inquizi.razorpay_project.common_lib.ratelimit.FixedWindowRateLimiter;
import com.inquizi.razorpay_project.common_lib.ratelimit.RateLimiter;
import com.inquizi.razorpay_project.common_lib.ratelimit.SlidingWindowLuaLimiter;
import com.inquizi.razorpay_project.common_lib.ratelimit.TokenBucketRateLimiter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.servlet.HandlerExceptionResolver;

@AutoConfiguration
public class SharedResilienceAutoConfiguration {

    @Bean
    public StringRedisTemplate stringRedisTemplate(RedisConnectionFactory connectionFactory){
        return new StringRedisTemplate(connectionFactory);
    }

    @Bean
    public IdempotencyStore idempotencyStore(StringRedisTemplate stringRedisTemplate){
        return new RedisIdempotencyStore(stringRedisTemplate);
    }

    @Bean
    public IdempotencyFilter idempotencyFilter(MerchantContext merchantContext,
                                               IdempotencyStore idempotencyStore,
                                               @Qualifier("handlerExceptionResolver")HandlerExceptionResolver handlerExceptionResolver){
        return new IdempotencyFilter(merchantContext,idempotencyStore, handlerExceptionResolver);
    }

    @Bean
    @ConditionalOnProperty(name = "app.rate-limit.method", havingValue = "fixed")
    public RateLimiter fixedWindowRateLimiter(StringRedisTemplate stringRedisTemplate){
        return new FixedWindowRateLimiter(stringRedisTemplate);
    }

    @Bean
    @ConditionalOnProperty(name = "app.rate-limit.method", havingValue = "sliding-lua")
    public RateLimiter slidingWindowLuaLimiter(StringRedisTemplate stringRedisTemplate){
        return new SlidingWindowLuaLimiter(stringRedisTemplate);
    }

    @Bean
    @ConditionalOnProperty(name = "app.rate-limit.method", havingValue = "bucket")
    public RateLimiter tokenBucketRteLimiter(StringRedisTemplate stringRedisTemplate){
        return new TokenBucketRateLimiter(stringRedisTemplate);
    }
}
