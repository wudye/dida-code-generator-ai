TODO deploy kubernetes cluster with kubeadm
Kubernetes 并非仅适用于微服务架构，它同样可以用于部署和管理单体应用（Monolithic Application）。以下是详细说明：

为什么 Kubernetes 也适合单体应用？
自动化运维

即使单体应用只有一个服务，Kubernetes 也能提供自动重启、健康检查、滚动更新等功能，减少人工干预。
环境一致性

通过容器化部署，确保开发、测试、生产环境完全一致，避免“在我机器上能跑”的问题。
资源利用率优化

Kubernetes 可以根据资源使用情况动态调整实例数量（如通过 HPA 扩展副本），即使单体应用也能受益。
高可用性

通过多副本部署，即使某个节点故障，Kubernetes 会自动将应用调度到其他节点运行。
简化依赖管理

单体应用可能依赖数据库、缓存等中间件，Kubernetes 可以统一管理这些依赖（如通过 StatefulSet 部署 MySQL）。
单体应用在 Kubernetes 中的部署方式
1. 简单部署（单副本）
   Yaml
   应用代码
   apiVersion: apps/v1
   kind: Deployment
   metadata:
   name: monolithic-app
   spec:
   replicas: 1  # 单副本
   selector:
   matchLabels:
   app: monolithic
   template:
   metadata:
   labels:
   app: monolithic
   spec:
   containers:
    - name: app
      image: your-monolithic-image:latest
      ports:
        - containerPort: 8080
2. 多副本部署（提高可用性）
   Yaml
   应用代码
   apiVersion: apps/v1
   kind: Deployment
   metadata:
   name: monolithic-app
   spec:
   replicas: 3  # 多副本
   selector:
   matchLabels:
   app: monolithic
   template:
   spec:
   containers:
    - name: app
      image: your-monolithic-image
      resources:
      limits:
      cpu: "1"
      memory: "1Gi"
3. 暴露服务
   Yaml
   应用代码
   apiVersion: v1
   kind: Service
   metadata:
   name: monolithic-service
   spec:
   selector:
   app: monolithic
   ports:
    - protocol: TCP
      port: 80
      targetPort: 8080
      type: LoadBalancer  # 外部访问
      单体应用 vs 微服务在 Kubernetes 中的差异
      特性	单体应用	微服务
      部署单元	单个容器（一个 Pod）	多个容器（多个 Pod）
      资源分配	整体资源分配（如 4CPU+8GB）	分服务分配（如 0.5CPU+1GB 每服务）
      扩展性	垂直扩展（增加单个实例资源）	水平扩展（增加实例数量）
      复杂度	配置简单	需要服务网格（如 Istio）
      适用场景	中小型项目、快速迭代	大型分布式系统
      何时不建议用 Kubernetes 部署单体应用？
      极简项目

如果应用非常简单（如纯静态网站），直接使用传统虚拟机或 Serverless（如 AWS Lambda）更经济。
资源受限

Kubernetes 本身需要一定的资源开销（Master 节点 + Worker 节点），小团队可能维护成本过高。
无状态性

如果应用是无状态的，且不需要高可用，直接使用 Docker Compose 可能更轻量。
最佳实践
容器化优先

即使不立即迁移到 Kubernetes，也应将单体应用容器化（Docker 化），为未来做准备。
逐步拆分

如果未来可能转向微服务，可以先在 Kubernetes 中运行单体应用，再逐步拆分为微服务。
监控与日志

使用 Prometheus + Grafana 监控资源使用， EFK （Elasticsearch+Fluentd+Kibana）收集日志。
总结
Kubernetes 完全支持单体应用，并能提供运维自动化、高可用等优势。是否使用取决于项目规模、团队能力和未来规划。
如果需要具体配置示例或迁移指导，请告诉我！



#      spring.data.redis.ttl 不是 Spring Boot 官方支持的标准配置项，不能直接在 application.yml 里全局设置所有缓存的过期时间。
      ttl: 3600 # 1小时，单位是秒 缓存过期时间（秒）
      timeout: 2000 # 2秒，单位是毫秒 连接超时时间
@Bean
public RedisCacheManager cacheManager(RedisConnectionFactory factory) {
RedisCacheConfiguration config = RedisCacheConfiguration.defaultCacheConfig()
.entryTtl(Duration.ofHours(1)); // 设置全局缓存过期时间
return RedisCacheManager.builder(factory)
.cacheDefaults(config)
.build();
}





在美国，Unsplash 和 Pixabay 都非常流行且免费。
其中，Unsplash 在设计师和开发者中更受欢迎，图片质量高、授权宽松，API 免费但有访问频率限制。
Pixabay 也很受欢迎，图片、插画、视频资源丰富，API 免费注册即可用。
两者都适合免费商用，Unsplash 在美国更主流一些。

# cors 跨域配置
 if no spring security use webmvcfonfigurer to config cors
 if use spring security use spring security to config cors

# ObjectManager class:
 to keep the long data precision in json during serialization and deserialization
 假设你有如下实体类 Order，其中 orderId 是 Long 类型：
    public class Order {
    private Long orderId;
    private String product;
    // getter 和 setter
    }
 如果你用自定义的 ObjectMapper 序列化一个 Order 对象：
    Order order = new Order();
    order.setOrderId(987654321012345678L);
    order.setProduct("Laptop");
   
   String json = objectMapper.writeValueAsString(order);
   System.out.println(json);
   输出结果会是：
   {
   "orderId": "987654321012345678",
   "product": "Laptop"
   }
   这样可以保证前端接收到的 Long 类型 ID 不会因为 JavaScript 精度问题而丢失。

# langchain4j redis memomry save 
   RedisChatMemoryStore：专注于聊天记忆存储，API 更业务化，底层可能还是用 RedisTemplate 或原生 Redis 客户端实现。
   RedisTemplate：通用 Redis 操作工具，适合所有 Redis 数据结构和命令，灵活性更高。

# redis cache config with redission 
   Redisson 是一个高性能的 Redis 客户端，常用于分布式锁、集合等高级功能。Spring Boot 中 Redisson 的基本配置如下
   在 application.yml 配置 Redis 连接：
   配置 RedissonClient Bean：
   如果不使用 Redis，你可以用 RestTemplate 调用远程服务来管理缓存，但这样效率较低且依赖网络。更常见的做法是：
   使用本地缓存（如 ConcurrentHashMap、Caffeine、Guava Cache）。
   使用 Spring Cache 抽象，结合本地缓存实现（如 @Cacheable 注解配合 Caffeine）。
   如果需要分布式缓存但不想用 Redis，可以考虑 Memcached、Hazelcast 等。
   RestTemplate 适合远程数据同步，不推荐直接做缓存管理。推荐用 Spring Cache + 本地缓存库实现高效缓存
# spring cache manage the cache
    Spring Cache 提供统一的缓存抽象，可以结合多种缓存实现（如 Redis、EhCache、Caffeine 等）。常见配置如下：
    在 application.yml 配置缓存类型和参数：
    创建 CacheManager Bean：
    使用缓存注解：
    @Cacheable：方法结果缓存
    @CachePut：更新缓存
    @CacheEvict：清除缓存
    这样可以灵活管理缓存，提升应用性能。
   Spring Cache 提供了统一的缓存抽象，可以用注解快速实现缓存。常用步骤如下：
   在主类或配置类上加 @EnableCaching 开启缓存功能。
   在方法上加 @Cacheable、@CachePut、@CacheEvict 注解实现缓存读写。
   配置缓存实现（如 Caffeine、ConcurrentHashMap）
   // 配置类
   @Configuration
   @EnableCaching
   public class CacheConfig {
   @Bean
   public CacheManager cacheManager() {
   return new ConcurrentMapCacheManager("users");
   }
   }

   // 业务类
   @Service
   public class UserService {
   // 查询时自动缓存
   @Cacheable(cacheNames = "users", key = "#userId")
   public User getUserById(Long userId) {
   // 查询数据库
   return userRepository.findById(userId).orElse(null);
   }
   
       // 更新时刷新缓存
       @CachePut(cacheNames = "users", key = "#user.id")
       public User updateUser(User user) {
           // 更新数据库
           return userRepository.save(user);
       }
   
       // 删除时清除缓存
       @CacheEvict(cacheNames = "users", key = "#userId")
       public void deleteUser(Long userId) {
           userRepository.deleteById(userId);
       }
   }
   Caffeine 和 ConcurrentHashMap 都能实现本地缓存，但有以下区别：
   Caffeine：是高性能缓存库，支持自动过期、最大容量、LRU/LFU 淘汰、统计等高级特性，适合生产环境。
   ConcurrentHashMap：只是线程安全的 Map，不支持自动过期和淘汰策略，需手动管理缓存清理，适合简单场景或临时缓存。
   总结：
   如果需要高效、自动管理的缓存，选 Caffeine；如果只需简单线程安全存储，且不关心过期和淘汰，可用 ConcurrentHashMap。


# 为了在 RedissonConfig 中添加 retryDelay 和 reconnectionDelay 的延迟策略配置，我将修改 redissonClient() 方法，支持用户自定义延迟策略。以下是具体实现步骤：

   1. 添加延迟策略配置
      在 RedissonConfig 类中，新增两个 @Value 注解字段，用于从配置文件中读取延迟策略类型和参数：
   
   Java
   应用代码
   @Value("${spring.data.redis.retryDelayStrategy:ConstantDelay}")
   private String retryDelayStrategy;
   
   @Value("${spring.data.redis.reconnectionDelayStrategy:ConstantDelay}")
   private String reconnectionDelayStrategy;
   2. 配置延迟策略
      在 redissonClient() 方法中，根据配置的延迟策略类型，动态设置 retryDelay 和 reconnectionDelay ：
   
   Java
   应用代码
   // 设置重试延迟策略
   switch (retryDelayStrategy) {
   case "FullJitterDelay":
   singleServerConfig.setRetryDelay(RetryDelay.fullJitterDelay());
   break;
   case "EqualJitterDelay":
   singleServerConfig.setRetryDelay(RetryDelay.equalJitterDelay());
   break;
   case "DecorrelatedJitterDelay":
   singleServerConfig.setRetryDelay(RetryDelay.decorrelatedJitterDelay());
   break;
   default:
   singleServerConfig.setRetryDelay(RetryDelay.constantDelay());
   }
   
   // 设置重连延迟策略
   switch (reconnectionDelayStrategy) {
   case "FullJitterDelay":
   singleServerConfig.setReconnectionDelay(RetryDelay.fullJitterDelay());
   break;
   case "EqualJitterDelay":
   singleServerConfig.setReconnectionDelay(RetryDelay.equalJitterDelay());
   break;
   case "DecorrelatedJitterDelay":
   singleServerConfig.setReconnectionDelay(RetryDelay.decorrelatedJitterDelay());
   break;
   default:
   singleServerConfig.setReconnectionDelay(RetryDelay.constantDelay());
   }
   3. 默认值
      如果未配置 retryDelayStrategy 或 reconnectionDelayStrategy ，默认使用 ConstantDelay 。
      配置文件示例（ application.yml ）：
      Yaml
      应用代码
      spring:
      data:
      redis:
      retryDelayStrategy: FullJitterDelay
      reconnectionDelayStrategy: EqualJitterDelay
      4. 延迟策略说明
         策略类型	描述
         ConstantDelay	固定延迟时间，每次重试或重连的延迟相同。
         FullJitterDelay	完全随机延迟，避免多个客户端同时重试导致的“惊群效应”。
         EqualJitterDelay	基于固定延迟的随机抖动，平衡延迟的确定性和随机性。
         DecorrelatedJitterDelay	与前一次延迟时间无关的随机抖动，适用于高并发场景。
      5. 修改后的代码
         最终的 RedissonConfig 类将支持动态配置延迟策略，同时保持原有功能不变。
   
      6. 验证方法
         启动应用后，检查 Redisson 客户端的连接日志，确认延迟策略生效。
         通过修改配置文件中的策略类型，观察重试和重连行为的变化。
         如果需要进一步调整或扩展功能，请告诉我！



# spring Cache + Redis 管理缓存时，不强制要求必须配置 RedisTemplate，只需配置 CacheManager（如你的 RedisCacheManagerConfig），即可通过注解如 @Cacheable、@CacheEvict 管理缓存。
   RedisTemplate 主要用于你需要手动操作 Redis（比如直接读写 key/value），而不是通过 Spring Cache 注解。
   核心配置：
   RedisCacheManager 用于 Spring Cache 注解自动管理缓存。
   RedisTemplate 用于手动操作 Redis。

# Redisson 管理缓存有两种方式：
   1. 直接用 Redisson API 操作缓存对象
      适合需要分布式 Map、List、Set、锁等高级功能。
      // 注入 RedissonClient
      @Autowired
      private RedissonClient redissonClient;

   // 获取分布式缓存 Map
   RMapCache<String, Object> cache = redissonClient.getMapCache("myCache");
   // 设置缓存，带过期时间
   cache.put("key", "value", 10, TimeUnit.MINUTES);
   // 获取缓存
   Object value = cache.get("key");
   2. 结合 Spring Cache 注解，使用 RedissonSpringCacheManager (no different with spring cache + redis)
      适合用 @Cacheable、@CacheEvict 等注解自动管理缓存。
      @Bean
      public RedissonClient redissonClient() {
      Config config = new Config();
      config.useSingleServer().setAddress("redis://127.0.0.1:6379");
      return Redisson.create(config);
      }
   
   @Bean
   public CacheManager cacheManager(RedissonClient redissonClient) {
   return new RedissonSpringCacheManager(redissonClient);
   }
   @Cacheable(cacheNames = "myCache", key = "#id")
   public Object getData(Long id) {
   // 查询数据库
   }

# ratelimit
   用 Redisson 做分布式限流（RateLimit）是很常见且推荐的做法，尤其适合多实例、微服务场景。Redisson 的 RRateLimiter 支持令牌桶算法，配置简单，能保证全局限流一致性。
   除了 Redisson，还有其他常用限流方案：
   本地限流
   用 Guava RateLimiter、Resilience4j、Bucket4j 等库，只能单机限流，不能分布式。
   Redis + Lua 脚本
   直接用 Redis + Lua 实现分布式限流，灵活但需要自己维护脚本。
   API 网关限流
   如 Nginx、Kong、Spring Cloud Gateway、Zuul 等网关自带限流插件，适合统一入口流量控制。
   云服务限流
   阿里云、AWS、GCP 等云厂商的 API 网关或流量控制服务。
   总结：
   Redisson 适合 Java 项目分布式限流，简单高效。如果只需单机限流或有统一网关，也可选其他方案。

# Resilience4j 是一个轻量级容错库，支持限流、熔断、重试、隔离、超时等容错模式。
   常见用法如下：
   1. 熔断（CircuitBreaker）
   自动检测故障，临时阻断调用，防止雪崩。
   2. 重试（Retry）
      失败时自动重试指定次数。
   3. 限流（RateLimiter）
      限制请求速率，防止过载。
   4. 隔离（Bulkhead）
      限制并发数，防止资源耗尽。
   5. 超时（TimeLimiter）
      限制方法执行时间，超时自动终止。
      Spring Boot 集成示例：
      // 熔断器配置
      @Bean
      public CircuitBreakerRegistry circuitBreakerRegistry() {
      return CircuitBreakerRegistry.ofDefaults();
      }
   
   // 业务方法加装饰器
   CircuitBreaker circuitBreaker = circuitBreakerRegistry.circuitBreaker("serviceA");
   Supplier<String> decoratedSupplier = CircuitBreaker
   .decorateSupplier(circuitBreaker, () -> remoteService.call());
   
   // 调用
   String result = Try.ofSupplier(decoratedSupplier)
   .recover(throwable -> "fallback")
   .get();
   @CircuitBreaker(name = "serviceA", fallbackMethod = "fallback")
   public String callRemote() {
   // 远程调用
   }
   public String fallback(Throwable t) {
   return "fallback";
   }


server:
port: 8080
servlet:
context-path: /api
session:
cookie:
max-age: 2592000
# session.cookie.max-age: 2592000 ?? Session Cookie ????????
# ????????????????? 30 ??????????
# Cookie??????????
spring:
application:
name: dida-ai-monolithic
session:
store-type: redis
timeout: 2592000 # 30??????
datasource:
driver-class-name: com.mysql.cj.jdbc.Driver
url: jdbc:mysql://localhost:3306/dida_ai
username: root
password: 123456
hikari:
maximum-pool-size: 10
minimum-idle: 5
idle-timeout: 30000
max-lifetime: 600000
connection-timeout: 30000
pool-name: HikariCP
jpa:
hibernate:
ddl-auto: update
show-sql: true
properties:
hibernate:
format_sql: true
dialect: org.hibernate.dialect.MySQLDialect


data:
redis:
host: localhost
port: 6379
database: 0
#      spring.data.redis.ttl ?? Spring Boot ???????????????? application.yml ???????????????
      ttl: 3600 # 1??????? ?????????
      timeout: 2000 # 2??????? ??????
    # spring.data.redis.ttl ? timeout ????
    # 1. spring.data.redis.ttl ???????????????????????????????????
    # 2. timeout ? spring.session.timeout ???????????Session?????????????????????????
# ttl?Time To Live????????????????????????????????????
# timeout ? spring.session.timeout ???????????Session?????????????????????????
      retryDelayStrategy: FullJitterDelay
      reconnectionDelayStrategy: EqualJitterDelay

# springdoc-openapi
springdoc:
group-configs:
- group: 'default'
paths-to-match: '/**'
packages-to-scan: com.mwu.controller

#  @Configuration
#  public class SpringDocConfig {
#
#  @Bean
#  public GroupedOpenApi defaultApi() {
#  return GroupedOpenApi.builder()
#  .group("default")
#  .pathsToMatch("/**")
#  .packagesToScan("com.mwu.controller")
#  .build();
#}
#}


management:
endpoints:
web:
exposure:
include: health,info,prometheus
endpoint:
health:
show-details: always
prometheus:
access: unrestricted
metrics:
distribution:
percentiles-histogram:
http.server.requests: true
percentiles:
http.server.requests: 0.5,0.75,0.95,0.99
logging:
level:
root: info
org.springframework.web: debug
file:
path: ./logs
pattern:
file: "%d{yyyy-MM-dd HH:mm:ss} - %msg%n"
console: "%d{yyyy-MM-dd HH:mm:ss} - %msg%n"



## AI
#langchain4j:
#  open-ai:
#    chat-model:
#      base-url: https://api.deepseek.com
#      api-key: sk-788914118a4b488299999a7cc10cdfd7
#      model-name: deepseek-chat
#      #      strict-json-schema: true
#      #      response-format: json_object
#      max-tokens: 8192
#      log-requests: true
#      log-responses: true
#      max-retries: 3
#    streaming-chat-model:
#      base-url: https://api.deepseek.com
#      api-key: sk-788914118a4b488299999a7cc10cdfd7
#      model-name: deepseek-chat
#      max-tokens: 8192
#      log-requests: true
#      log-responses: true
#    # ?? AI ???????????????
#    reasoning-streaming-chat-model:
#      base-url: https://api.deepseek.com
#      api-key: sk-788914118a4b488299999a7cc10cdfd7
#      model-name: deepseek-reasoner
#      max-tokens: 32768
#      temperature: 0.1
#      log-requests: true
#      log-responses: true
#    # ???? AI ???????????????
#    routing-chat-model:
#      base-url: https://dashscope.aliyuncs.com/compatible-mode/v1
#      api-key: sk-788914118a4b488299999a7cc10cdfd7
#      model-name: deepseek-chat
#      max-tokens: 100
#      log-requests: true
#      log-responses: true


langchain4j:
embedding-store:
redis:
host: localhost
port: 6379
ttl: 86400 # 1 day
open-ai:
chat-model:
base-url: http://localhost:11434
model-name: deepseek-r1:1.5b
max-tokens: 8192
log-requests: true
log-responses: true
streaming-chat-model:
base-url: http://localhost:11434
model-name: deepseek-r1:1.5b
max-tokens: 8192
log-requests: true
log-responses: true
# ... 其他 open-ai 配置 ...
routing-chat-model:
base-url: http://localhost:11434
model-name: qwen:0.5b
max-tokens: 8192
log-requests: true
log-responses: true

# ?? COS ????????????????
#os:
#  client:
#    host: your-custom-domain.com
#    secretId: your-secret-id
#    secretKey: your-secret-key
#    region: ap-shanghai
#    bucket: your-bucket-name
# AWS S3?MinIO ?????????????????????????????? MinIO??? S3 ????
minio:
endpoint: http://localhost:9000
access-key: minioadmin
secret-key: minioadmin123
bucket: dida-ai-bucket
secure: false


# Pexels ?????? Unsplash ? Pixabay ????????
pexels:
api-key: FDl7GbozGWR7cczwEB894oEUCnLldautZ7LGJki9HPcpfbDRPfbPcLKf


# ??? DashScope ?? only used in china
#dashscope:
#  api-key: <Your API Key>
#  image-model: wan2.2-t2i-flash



