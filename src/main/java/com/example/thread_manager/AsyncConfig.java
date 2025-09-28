package com.example.thread_manager;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.concurrent.Executor;

import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import lombok.extern.slf4j.Slf4j;

@Configuration
@EnableAsync
@Slf4j
public class AsyncConfig implements AsyncConfigurer{
	//SimpleAsyncTaskExecutor: Sẽ sử dụng thằng này, Nếu ko override thì sẽ dùng thằng SimpleAsyncTaskExecutor
	// Mỗi schedule tạo ra nếu ko chỉ định Executor nào thì sẽ dùng mặc định, mà nếu mặc định ko overidre sẽ là SimpleAsyncTaskExecutor
	
	@Override //overide SimpleAsyncTaskExecutor
    @Bean(name = "asyncExecutor")
    public Executor getAsyncExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(2);       // số thread tối thiểu
        executor.setMaxPoolSize(2);       // số thread tối đa
        executor.setQueueCapacity(25);     // hàng đợi task
        executor.setThreadNamePrefix("MyAsync-");
        executor.initialize();
        return executor;
    }
	
	@Override
	public AsyncUncaughtExceptionHandler getAsyncUncaughtExceptionHandler() {
		return (throwable, method, obj) -> {
			log.error("Exception in async method: {} - {}", method.getName(), throwable.getMessage());
			
			 // Ví dụ: gửi alert tới monitoring system
	        // monitoringService.notifyAsyncError(method.getName(), throwable);

	        // Nếu muốn retry:
	        // retryService.retry(method, params);
		};
	}

  @Bean("threadPoolTaskExecutor")
  public TaskExecutor getAsyncTaskExecutor() throws UnknownHostException {
    return buildPoolTaskExecutor("Demo-Async-");
  }

  @Bean("threadPoolTaskExecutor2")
  public TaskExecutor getAsyncTaskExecutor2() throws UnknownHostException {
    return buildPoolTaskExecutor("Demo-Async2-");
  }

  /**
   * Create a pool with 5 threads.
   * When queue is full with 200 pending tasks => JVM creates new thread up to maxPoolSize.
   * Once all threads (maxPoolSize) are running and if new task is arriving then that new task will be rejected
   */
  public TaskExecutor buildPoolTaskExecutor(String prefix) throws UnknownHostException {
    ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

    InetAddress localhost = InetAddress.getLocalHost();
    int maxPoolSize = Runtime.getRuntime().availableProcessors() * 8;
    executor.setCorePoolSize(10);
    executor.setQueueCapacity(200);
    executor.setMaxPoolSize(maxPoolSize);
    executor.setWaitForTasksToCompleteOnShutdown(true);
    executor.setAllowCoreThreadTimeOut(false);
    executor.setThreadNamePrefix(prefix + localhost.getHostName() + "-");
    return executor;
  }

}
