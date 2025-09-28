package com.example.thread_manager.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AsyncService {
	
    @Async
    public void doAsyncTask(int number) {
        try {
            Thread.sleep(3000);
            log.info("Finished async task in Spring {}", number);
            if(number == 3) {
            	throw new RuntimeException("Exception in async method: doAsyncTask - Simulated Exception for number " + 3);
            }
 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    @Async("threadPoolTaskExecutor")
    public void doAsyncTaskDemo(int number) {
        try {
            Thread.sleep(3000);
            log.info("Finished async task demo in Spring {}", number);
 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    
    
	public void doAsyncTaskThread() {
		new Thread(() -> {
            try {
                // xử lý giả lập lâu
                Thread.sleep(15000);
                System.out.println("Finished work in custom thread 1");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
	}

}
