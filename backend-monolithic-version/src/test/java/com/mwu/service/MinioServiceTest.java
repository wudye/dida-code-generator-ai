package com.mwu.service;

import com.mwu.maincode.fortest.MinoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

@SpringBootTest
public class MinioServiceTest {

    @Autowired
    private MinoService minoService;

    @Test
    public void testUploadFile() {
        InputStream inputStream = new ByteArrayInputStream("test data".getBytes());
        minoService.uploadFile("example.txt", inputStream, "text/plain");
    }

}
