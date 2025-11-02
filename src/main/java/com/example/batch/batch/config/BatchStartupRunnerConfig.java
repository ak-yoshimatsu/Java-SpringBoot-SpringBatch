package com.example.batch.batch.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.support.ListItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.Arrays;
import java.util.List;

@Configuration
public class BatchStartupRunnerConfig {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager platformTransactionManager;

    // Spring Batch v5 では JobRepository と PlatformTransactionManager はコンストラクタインジェクションが必要
    public BatchStartupRunnerConfig(JobRepository jobRepository, PlatformTransactionManager platformTransactionManager) {
        this.jobRepository = jobRepository;
        this.platformTransactionManager = platformTransactionManager;
    }

    // データ読込
    @Bean
    public ItemReader<String> itemReader() {
        List<String> data = Arrays.asList("apple", "banana", "cherry");
        // メモリ上のリストを読み込むシンプルなリーダー
        return new ListItemReader<>(data);
    }

    // データの処理
    @Bean
    public ItemProcessor<String, String> itemProcessor() {
        // 受け取った文字列を大文字ん変換
        return item -> {
            System.out.println("データ処理中... " + item);
            return item.toUpperCase();
        };
    }

    // データの書き込み
    @Bean
    public ItemWriter<String> itemWriter() {
        // 処理結果をコンソールに出力する
        return items -> {
            System.out.println("--- Writing Chunk ---");
            items.forEach(System.out::println);
            System.out.println("---------------------");
        };
    }

    // ステップの定義
    @Bean
    Step simpleStep() {
        return new StepBuilder("simpleStep", jobRepository)
                .<String, String>chunk(1, platformTransactionManager)
                .reader(itemReader())
                .processor(itemProcessor())
                .writer(itemWriter())
                .build();
    }

    // jobの定義
    @Bean
    Job simpleJob(Step simpleStep) {
        return new JobBuilder("simpleJob", jobRepository)
                .start(simpleStep)
                .build();
    }

}
