package com.mwu.maincode.fortest.langchan4jDemo.tools;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.mwu.maincode.fortest.langchan4jDemo.model.ImageCategoryEnum;
import com.mwu.maincode.fortest.langchan4jDemo.model.ImageResource;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 图片搜索工具（根据关键词搜索内容图片）
 */
@Slf4j
@Component
public class ImageSearchTool {

    private static final String PEXELS_API_URL = "https://api.pexels.com/v1/search";

    @Value("${pexels.api-key}")
    private String pexelsApiKey;

   // 该方法 searchContentImages 是一个工具方法，用于根据给定的搜索关键词从 Pexels API 中获取与内容相关的图片列表。它被注解为
   // @Tool，表明这是一个工具方法，描述信息为“搜索内容相关的图片，用于网站内容展示”。这表明该方法可能会被某种工具框架调用或暴露为可用的功能。
   // 方法的参数是一个字符串 query，通过注解 @P("search keyword") 标记，表示这是搜索关键词。注解中的描述信息为“search keyword”，进一步明确了参数的用途。

    @Tool("搜索内容相关的图片，用于网站内容展示")
    public List<ImageResource> searchContentImages(@P("search keyword") String query) {
        List<ImageResource> imageList = new ArrayList<>();
        int searchCount = 12;
        // 调用 API，注意释放资源
      //  query 表示搜索关键词，per_page 指定每页返回的图片数量
       // page 指定页码。这些参数会被编码为 URL 查询字符串，附加到请求中。
        try (HttpResponse response = HttpRequest.get(PEXELS_API_URL)
                .header("Authorization", pexelsApiKey)
                .form("query", query)
                .form("per_page", searchCount)
                .form("page", 1)
                .execute()) {
            if (response.isOk()) {
         //       SONUtil.parseObj(response.body()) 将 HTTP
         //       响应体（response.body()）解析为一个 JSONObject 对象
         //   。response.body() 是一个 JSON 格式的字符串，
         //       JSONUtil.parseObj 方法将其转换为便于操作的 JSON 对象。
                JSONObject result = JSONUtil.parseObj(response.body());
                JSONArray photos = result.getJSONArray("photos");
                for (int i = 0; i < photos.size(); i++) {
                    JSONObject photo = photos.getJSONObject(i);
                    JSONObject src = photo.getJSONObject("src");
                    imageList.add(ImageResource.builder()
                            .category(ImageCategoryEnum.CONTENT)
                            .description(photo.getStr("alt", query))
                            .url(src.getStr("medium"))
                            .build());
                }
            }
        } catch (Exception e) {
            log.error("Pexels API 调用失败: {}", e.getMessage(), e);
        }
        return imageList;
    }
}