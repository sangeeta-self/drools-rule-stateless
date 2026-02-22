package com.insurance.pricing.service;

import com.insurance.pricing.model.Policy;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.StatelessKieSession;
import org.springframework.stereotype.Service;


@Service
public class PricingService {

    private final StatelessKieSession statelessKieSession;

    public PricingService(StatelessKieSession statelessKieSession) {
        this.statelessKieSession = statelessKieSession;
    }

    public Policy calculate(Policy policy) {

        statelessKieSession.execute(policy);

        return policy;
    }

}
