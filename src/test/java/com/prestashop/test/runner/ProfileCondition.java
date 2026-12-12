package com.prestashop.test.runner;

import com.prestashop.test.base.TestConfig;
import org.junit.jupiter.api.extension.ConditionEvaluationResult;
import org.junit.jupiter.api.extension.ExecutionCondition;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.platform.commons.support.AnnotationSupport;

import java.util.Arrays;
import java.util.Optional;

public class ProfileCondition implements ExecutionCondition {

    @Override
    public ConditionEvaluationResult evaluateExecutionCondition(ExtensionContext context) {
        Optional<DisabledOnProfiles> annotation = context.getTestMethod()
                .flatMap(method -> AnnotationSupport.findAnnotation(method, DisabledOnProfiles.class));

        if (annotation.isEmpty()) {
            annotation = context.getTestClass()
                    .flatMap(testClass -> AnnotationSupport.findAnnotation(testClass, DisabledOnProfiles.class));
        }

        if (annotation.isEmpty()) {
            return ConditionEvaluationResult.enabled("No profile restrictions.");
        }

        String profile = TestConfig.getConfiguration().getString("profile", "Desktop Chrome");

        if (Arrays.asList(annotation.get().value()).contains(profile)) {
            return ConditionEvaluationResult.disabled("Test is not supported on profile: " + profile);
        }

        return ConditionEvaluationResult.enabled("Supported profile: " + profile);
    }
}
