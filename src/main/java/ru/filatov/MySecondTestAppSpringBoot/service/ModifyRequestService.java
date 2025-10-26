package ru.filatov.MySecondTestAppSpringBoot.service;

import org.springframework.stereotype.Service;
import ru.filatov.MySecondTestAppSpringBoot.model.Request;

@Service
public interface ModifyRequestService {
    void modify(Request request);
}
