package com.mwu.maincode.fortest.langchan4jDemo.node;


import com.mwu.maincode.fortest.langchan4jDemo.aiConfig.ImageCollectionPlanService;
import com.mwu.maincode.fortest.langchan4jDemo.model.ImageCollectionPlan;
import com.mwu.maincode.fortest.langchan4jDemo.model.ImageResource;
import com.mwu.maincode.fortest.langchan4jDemo.state.WorkflowContext;
import com.mwu.maincode.fortest.langchan4jDemo.tools.ImageSearchTool;
import com.mwu.maincode.fortest.langchan4jDemo.tools.LogoGeneratorTool;
import com.mwu.maincode.fortest.langchan4jDemo.tools.MermaidDiagramTool;
import com.mwu.maincode.fortest.langchan4jDemo.tools.UndrawIllustrationTool;
import com.mwu.maincode.utils.SpringContextUtil;
import lombok.extern.slf4j.Slf4j;
import org.bsc.langgraph4j.action.AsyncNodeAction;
import org.bsc.langgraph4j.prebuilt.MessagesState;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import static org.bsc.langgraph4j.action.AsyncNodeAction.node_async;
//
//AsyncNodeAction 来自 org.bsc.langgraph4j.action 包，是 langgraph4j 库中的类。
//node_async 也是该库提供的工厂方法，用于创建异步节点操作。
//AsyncNodeAction 是一个用于定义异步节点操作的接口或类，通常用于工作流或异步任务编排场景。它允许你将某个处理逻辑包装为异步执行的节点，便于并发处理和任务调度。
//node_async 是一个工厂方法或工具方法，用于快速创建 AsyncNodeAction 实例。你只需传入一个 Lambda 表达式（如 state -> { ... }），它会自动将你的处理逻辑包装为异步节点。
//详细说明：
//AsyncNodeAction 让你可以把节点的处理逻辑（如图片收集、数据处理等）异步执行，返回 CompletableFuture，这样多个任务可以并发进行，提高效率。
//node_async 简化了异步节点的创建过程。你只需关注业务逻辑，底层的异步封装和接口实现由它自动处理。


/**
 * 图片收集节点（并发）
 */
@Slf4j
public class ImageCollectorNode {

    public static AsyncNodeAction<MessagesState<String>> create() {
        return node_async(state -> {
            WorkflowContext context = WorkflowContext.getContext(state);
            String originalPrompt = context.getOriginalPrompt();
            List<ImageResource> collectedImages = new ArrayList<>();

            try {
                // 第一步：获取图片收集计划
                //            在这里使用 ImageCollectionPlanService 接口，是通过 Spring 的依赖注入机制实现的。
//            SpringContextUtil.getBean(ImageCollectionPlanService.class); 会从 Spring 容器中获取实现了该接口的 Bean 实例。
//            你只需要保证有一个实现了 ImageCollectionPlanService 接口的类，并且用如 @Service 注解注册到 Spring 容器即可。
//            这样就可以通过接口类型获取到实际的实现对象并调用其方法，无需关心具体实现类的名字。
                ImageCollectionPlanService planService = SpringContextUtil.getBean(ImageCollectionPlanService.class);
                ImageCollectionPlan plan = planService.planImageCollection(originalPrompt);
                log.info("获取到图片收集计划，开始并发执行");

                // 第二步：并发执行各种图片收集任务
                List<CompletableFuture<List<ImageResource>>> futures = new ArrayList<>();
                // 并发执行内容图片搜索
                if (plan.getContentImageTasks() != null) {
                    ImageSearchTool imageSearchTool = SpringContextUtil.getBean(ImageSearchTool.class);
                    for (ImageCollectionPlan.ImageSearchTask task : plan.getContentImageTasks()) {
                        futures.add(CompletableFuture.supplyAsync(() ->
                                imageSearchTool.searchContentImages(task.query())));
                    }
                }
                // 并发执行插画图片搜索
                if (plan.getIllustrationTasks() != null) {
                    UndrawIllustrationTool illustrationTool = SpringContextUtil.getBean(UndrawIllustrationTool.class);
                    for (ImageCollectionPlan.IllustrationTask task : plan.getIllustrationTasks()) {
                        futures.add(CompletableFuture.supplyAsync(() ->
                                illustrationTool.searchIllustrations(task.query())));
                    }
                }
                // 并发执行架构图生成
                if (plan.getDiagramTasks() != null) {
                    MermaidDiagramTool diagramTool = SpringContextUtil.getBean(MermaidDiagramTool.class);
                    for (ImageCollectionPlan.DiagramTask task : plan.getDiagramTasks()) {
                        futures.add(CompletableFuture.supplyAsync(() ->
                                diagramTool.generateMermaidDiagram(task.mermaidCode(), task.description())));
                    }
                }
                // 并发执行Logo生成
                if (plan.getLogoTasks() != null) {
                    LogoGeneratorTool logoTool = SpringContextUtil.getBean(LogoGeneratorTool.class);
                    for (ImageCollectionPlan.LogoTask task : plan.getLogoTasks()) {
                        futures.add(CompletableFuture.supplyAsync(() ->
                                logoTool.generateLogos(task.description())));
                    }
                }

                // 等待所有任务完成并收集结果
                CompletableFuture<Void> allTasks = CompletableFuture.allOf(
                        futures.toArray(new CompletableFuture[0]));
                allTasks.join();
                // 收集所有结果
                for (CompletableFuture<List<ImageResource>> future : futures) {
                    List<ImageResource> images = future.get();
                    if (images != null) {
                        collectedImages.addAll(images);
                    }
                }
                log.info("并发图片收集完成，共收集到 {} 张图片", collectedImages.size());
            } catch (Exception e) {
                log.error("图片收集失败: {}", e.getMessage(), e);
            }
            // 更新状态
            context.setCurrentStep("图片收集");
            context.setImageList(collectedImages);
            return WorkflowContext.saveContext(context);
        });
    }
}

