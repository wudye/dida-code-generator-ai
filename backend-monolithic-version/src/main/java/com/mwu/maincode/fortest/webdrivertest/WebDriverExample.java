package com.mwu.maincode.fortest.webdrivertest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverExample {
    public static void main(String[] args) {
            // 设置 ChromeDriver 路径（或用 WebDriverManager 管理）
            System.setProperty("webdriver.chrome.driver", "D://chromedriver//chromedriver.exe");
            // 创建 WebDriver 实例
            WebDriver driver = new ChromeDriver();
            // 打开网页
            driver.get("https://www.163.com");
            // 获取网页标题
            String title = driver.getTitle();
            System.out.println("网页标题: " + title);
            // 关闭浏览器
            driver.quit();
    }
}
