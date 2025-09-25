package com.mwu.maincode.fortest.langchan4jDemo.tools;

import cn.hutool.core.util.StrUtil;

import com.mwu.maincode.fortest.langchan4jDemo.model.ImageCategoryEnum;
import com.mwu.maincode.fortest.langchan4jDemo.model.ImageResource;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONObject; // For JSON parsing

@Slf4j
@Component
public class LogoGeneratorTool {

    @Value("${ollama.base-url:http://localhost:11434}")
    private String ollamaBaseUrl;

    @Value("${ollama.model-name:qwen:0.5b}")
    private String ollamaModelName;

    @Tool("根据描述生成 Logo 设计图片，用于网站品牌标识")
    public List<ImageResource> generateLogos(@P("Logo 设计描述，如名称、行业、风格等，尽量详细") String description) {
        List<ImageResource> logoList = new ArrayList<>();
        try {
            String prompt = String.format("生成 Logo，Logo 中禁止包含任何文字！Logo 介绍：%s", description);

            // Build Ollama request JSON
            String requestBody = String.format(
                    "{\"model\": \"%s\", \"prompt\": \"%s\", \"format\": \"image\"}",
                    ollamaModelName, prompt
            );

            // Send HTTP POST to Ollama
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(ollamaBaseUrl + "/api/generate"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                // Parse response (assuming Ollama returns base64 image data)
                String base64Image = extractBase64Image(response.body());
                if (StrUtil.isNotBlank(base64Image)) {
                    // You may want to save the image to a file or serve as a data URL
                    logoList.add(ImageResource.builder()
                            .category(ImageCategoryEnum.LOGO)
                            .description(description)
                            // 新版本：返回的是嵌入在 data URI 中的 base64 图像数据，适用于内联展示。
                            .url("data:image/png;base64," + base64Image)
                            .build());
                }
            } else {
                log.error("Ollama 生成 Logo 失败: HTTP {}", response.statusCode());
            }
        } catch (Exception e) {
            log.error("Ollama 生成 Logo 失败: {}", e.getMessage(), e);
        }
        return logoList;
    }

    // Helper to extract base64 image from Ollama response (adjust as needed)
    private String extractBase64Image(String responseBody) {
        // Example: parse JSON and get "image" field
        try {
            JSONObject json = new JSONObject(responseBody);
            return json.optString("image");
        } catch (Exception e) {
            log.error("解析 Ollama 响应失败: {}", e.getMessage(), e);
            return null;
        }
    }
}


//
//import cn.hutool.core.util.StrUtil;
//import com.mwu.maincode.fortest.langchan4jDemo.model.ImageCategoryEnum;
//import com.mwu.maincode.fortest.langchan4jDemo.model.ImageResource;
//import dev.langchain4j.agent.tool.P;
//import dev.langchain4j.agent.tool.Tool;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//import org.springframework.http.*;
//        import org.springframework.web.client.RestTemplate;
//import java.util.*;
//
//        import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//
///**
// * Logo 图片生成工具
// */
//@Slf4j
//@Component
//public class LogoGeneratorTool {
//
//    @Value("${ollama.base-url:http://localhost:11434}")
//    private String ollamaBaseUrl;
//
//    @Value("${ollama.model-name:qwen:0.5b}")
//    private String ollamaModelName;
//
//    @Tool("根据描述生成 Logo 设计图片，用于网站品牌标识")
//    public List<ImageResource> generateLogos(@P("Logo 设计描述，如名称、行业、风格等，尽量详细") String description) {
//        List<ImageResource> logoList = new ArrayList<>();
//        try {
//            // 构建 Logo 设计提示词
//            String logoPrompt = String.format("生成 Logo，Logo 中禁止包含任何文字！Logo 介绍：%s", description);
//
//            // 调用 Ollama API
//            RestTemplate restTemplate = new RestTemplate();
//            HttpHeaders headers = new HttpHeaders();
//            headers.setContentType(MediaType.APPLICATION_JSON);
//
//            Map<String, Object> requestBody = new HashMap<>();
//            requestBody.put("model", ollamaModelName);
//            requestBody.put("prompt", logoPrompt);
//            requestBody.put("max_tokens", 8192);
//
//            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
//            ResponseEntity<Map> response = restTemplate.postForEntity(ollamaBaseUrl + "/api/generate", request, Map.class);
//
//            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
//                Map<String, Object> responseBody = response.getBody();
//                String imageUrl = (String) responseBody.get("url");
//                if (StrUtil.isNotBlank(imageUrl)) {
//                    logoList.add(ImageResource.builder()
//                            .category(ImageCategoryEnum.LOGO)
//                            .description(description)
//                            .url(imageUrl)
//                            .build());
//                }
//            }
//        } catch (Exception e) {
//            log.error("生成 Logo 失败: {}", e.getMessage(), e);
//        }
//        return logoList;
//    }
