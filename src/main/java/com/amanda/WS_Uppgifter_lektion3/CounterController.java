package com.amanda.WS_Uppgifter_lektion3;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;

@RestController
public class CounterController {

    private int currentId= 0;
    private int currentValue=0;

    @GetMapping("/counter")
    public Counter getCounter(@RequestParam (value= "value")int value){
        currentId += 1;
        currentValue += value;
        return new Counter(currentId, currentValue);
    }

    /*Valde att ha id som visar antal anrop till endpointen, och att man får skicka in valfritt
    * värde på value, som läggs på tidigare value till en totalsumma. /counter?value=X*/

}
