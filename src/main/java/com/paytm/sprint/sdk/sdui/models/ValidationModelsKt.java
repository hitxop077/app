package com.paytm.sprint.sdk.sdui.models;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¨\u0006\b"}, d2 = {"validateField", "Lcom/paytm/sprint/sdk/sdui/models/ValidationResult;", "fieldId", "", "value", "validationRules", "", "Lcom/paytm/sprint/sdk/sdui/models/ValidationRule;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ValidationModelsKt {
    public static final ValidationResult validateField(String fieldId, String value, Map<String, ValidationRule> validationRules) {
        Intrinsics.checkNotNullParameter(fieldId, "fieldId");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(validationRules, "validationRules");
        ValidationRule validationRule = validationRules.get(fieldId);
        if (validationRule == null) {
            return new ValidationResult(true, null, 2, null);
        }
        try {
            return new Regex(validationRule.getRegex()).matches(value) ? new ValidationResult(true, null, 2, null) : new ValidationResult(false, validationRule.getErrorMessage());
        } catch (Exception unused) {
            return new ValidationResult(false, "Invalid validation pattern");
        }
    }
}
