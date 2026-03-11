package com.reactive;

import org.junit.jupiter.api.Test;
import org.reactivestreams.Subscriber;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple2;

import java.time.Duration;
import java.util.function.Consumer;

@SpringBootTest
class ReactiveProjectApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void workingWithMonu() throws InterruptedException {

		//mono--> publisher that have 0...1 items
		//created mono

//		Mono<String> errorMono=Mono.error(new RuntimeException("Error !!"));
//		Mono<String> m1= Mono
//				.just("Tejaswini")
//				.log()
//				.then(errorMono);
//
//		//consumed the mono by subscribing
//		m1.subscribe( data -> {
//			System.out.println("Data is "+ data);
//		});
//		errorMono.subscribe(System.out::println);


		Mono<String> m1 = Mono.just("Tejaswini Kolluru  ");
		Mono<String> m2 = Mono.just("Kolluru Tejaswini");

//		Mono<Tuple2<String,String>> combinedMono=Mono.zip(m1,m2);
//
//		combinedMono.subscribe(System.out::println);
//
//		combinedMono.subscribe(data->{
//			System.out.println(data.getT1());
//			System.out.println(data.getT2());
//		});
//		Mono<String> resultMapMono=m1.map(data->data.toUpperCase());
//		resultMapMono.subscribe(System.out::println);

//		Mono<String[]> resultFlatExample=m1.flatMap(data-> Mono.just(data.split("")));
//
//		resultFlatExample.subscribe(data->{
//			for(String s:data){
//				System.out.println(s);
//			}
//		});
//		System.out.println("---------------------------------------");
//		Flux<String> stringFlux=m1.flatMapMany(data-> Flux.just(data.split(""))).log();
//		stringFlux.subscribe(data->{
//			System.out.println(data);
//		});
		System.out.println(Thread.currentThread().getName());
		Flux<String> concatWithFlux=m1.concatWith(m2)
				.delayElements(Duration.ofMillis(2000))
				.log();
		concatWithFlux.subscribe(data->{
			System.out.println(Thread.currentThread().getName());
			System.out.println(data);
		});
		Thread.sleep(6000);
		System.out.println("main thread terminated");

	}
}
