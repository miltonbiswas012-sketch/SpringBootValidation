package org.validationdemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.validationdemo.future.PriceAggregator;

import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
public class AsyncController {

    @Autowired
    private PriceAggregator priceAggregator;
    @GetMapping("/gettask")
    public ResponseEntity<List<Integer>> getTask() throws ExecutionException, InterruptedException {
        return new ResponseEntity<>(priceAggregator.getTask(), HttpStatus.OK);
    }
}
