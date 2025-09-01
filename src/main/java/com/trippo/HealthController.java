package com.trippo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * /health가 필요한 이유
 * 서버를 돌릴 때 전체를 돌려보는 것이 아닌 /health로 미리 약식으로 돌려보는 것이
 * 협업을 할 때 프론트 측이나 배포를 했을 때 확인하기 좋기 때문이다.
 *
 * 그럼 String을 쓸 수도 있는데 왜 Map을 사용할까?
 * 일단 SpringBoot로 반환할 때 Json 형식으로 반환한다 그에 알맞게 key - value로 할 수 있는 것이 Map이기 때문이다.
 * 또한, Json 형식에 맞춰 확장이 가능하기 때문에 사용한다.
 *
 * 그럼 Map.of 함수는 왜 쓰는 걸까?
 * 일단 추가 확장을 하지 않기 위해서이다. Json 형식 + 읽기 형식으로 반환하려하기 때문에 Map.of 함수를 사용한다.
 * 그래서 put, remove 함수를 쓰게 되면 오류가 날 수 있다.
 * */

// @Restcontroller와 관련된 Annotation을 사용하려면 꼭 Spring-Boot-Starter-Web Dependency를 추가해줘야 한다.
@RestController
public class HealthController {
    @GetMapping("/health")
    public Map<String,String> health(){
        return Map.of("status","UP");
    }
}
