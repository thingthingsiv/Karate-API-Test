package com.example;

import com.intuit.karate.junit5.Karate;

public class ExamplesTest {

 
    @Karate.Test
    Karate testAll() {
        return Karate.run("classpath:examples/hello.feature");
    }

}
