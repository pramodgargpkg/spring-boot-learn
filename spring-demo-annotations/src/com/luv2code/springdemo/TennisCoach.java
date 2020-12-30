package com.luv2code.springdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Component
public class TennisCoach implements Coach {

    @Autowired
    @Qualifier("randomFortuneService")
    private FortuneService fortuneService;

    public TennisCoach(){
        System.out.println(">> Tennis Coach: inside default constructor");
    }

    //define my init method
    @PostConstruct
    public void doMyStartupStuff() {
        System.out.println(">> Tennis Coach: inside of doMyStartupstuff");
    }

    //define my destroy method
    @PreDestroy
    public void doMyCleanupStuff() {
        System.out.println(">> Tennis Coach: inside of doMyCleanupStuff");
    }

    /*@Autowired
    public TennisCoach(FortuneService fortuneService) {
        this.fortuneService = fortuneService;
    }
*/
    /*@Autowired
    public void setFortuneService(FortuneService fortuneService) {
        System.out.println(">> Tennis Coach: inside setFortuneService() method");
        this.fortuneService = fortuneService;
    }*/

   /* @Autowired
    public void doSomeCrazzyStuff(FortuneService fortuneService) {
        System.out.println(">> Tennis Coach: inside doSomeCrazzyStuff() method");
        this.fortuneService = fortuneService;
    }
*/
    @Override
    public String getDailyWorkout() {
        return "practice ur backhand volley";
    }

    @Override
    public String getDailyFortune() {
        return fortuneService.getFortune();
    }
}
