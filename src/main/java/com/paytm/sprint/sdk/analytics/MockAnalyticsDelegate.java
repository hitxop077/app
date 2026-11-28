package com.paytm.sprint.sdk.analytics;

import com.paytm.sprint.sdk.debug.SprintLogger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/MockAnalyticsDelegate;", "Lcom/paytm/sprint/sdk/analytics/SprintAnalyticsDelegate;", "<init>", "()V", "trackEvent", "", "payload", "Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload;", "(Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MockAnalyticsDelegate implements SprintAnalyticsDelegate {
    public static final int $stable = 0;

    @Override // com.paytm.sprint.sdk.analytics.SprintAnalyticsDelegate
    public Object trackEvent(AnalyticsPayload analyticsPayload, Continuation<? super Unit> continuation) {
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        SprintLogger.Level level = SprintLogger.Level.DEBUG;
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "MockAnalytics", "Tracking event '" + analyticsPayload.getEventName() + "'");
        }
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "MockAnalytics", "  Event Type: " + analyticsPayload.getEventType());
        }
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "MockAnalytics", "  Component: " + analyticsPayload.getComponent().getType() + " (id: " + analyticsPayload.getComponent().getId() + ")");
        }
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "MockAnalytics", "  Path: " + analyticsPayload.getComponent().getPath());
        }
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "MockAnalytics", "  Properties: " + analyticsPayload.getProperties());
        }
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "MockAnalytics", "  Timestamp: " + analyticsPayload.getTimestamp());
        }
        return Unit.INSTANCE;
    }
}
