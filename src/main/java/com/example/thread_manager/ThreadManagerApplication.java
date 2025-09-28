package com.example.thread_manager;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.thread_manager.service.AsyncService;

import lombok.RequiredArgsConstructor;

@SpringBootApplication
@RequiredArgsConstructor
public class ThreadManagerApplication implements CommandLineRunner{
	
	private final AsyncService asyncService;

	public static void main(String[] args) {
		SpringApplication.run(ThreadManagerApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Thread Manager Application Started ");
		asyncService.doAsyncTask(1);
		asyncService.doAsyncTask(2);
		asyncService.doAsyncTask(3);
		asyncService.doAsyncTask(4);
		asyncService.doAsyncTask(5);
		asyncService.doAsyncTask(6);
		asyncService.doAsyncTaskDemo(1);
		asyncService.doAsyncTaskDemo(2);
		asyncService.doAsyncTaskDemo(3);
		asyncService.doAsyncTaskDemo(4);
		//asyncService.doAsyncTaskThread();
		
	}
	
	

}
