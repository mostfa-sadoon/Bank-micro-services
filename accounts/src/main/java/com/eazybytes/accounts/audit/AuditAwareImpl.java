package com.eazybytes.accounts.audit;

import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component("auditAwareImpl")
public class AuditAwareImpl implements AuditorAware<String> {

    /**
     * Return the current auditor of application
     * @return the curent auditor
     */
    public Optional<String> getCurrentAuditor(){
        return Optional.of("mostafa saadoun");
    }
}
