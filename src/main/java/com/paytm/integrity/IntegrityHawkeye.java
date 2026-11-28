package com.paytm.integrity;

import kotlin.Metadata;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001JH\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005H&J~\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0012H&¨\u0006\u0016"}, d2 = {"Lcom/paytm/integrity/IntegrityHawkeye;", "", "sendHawkEyeErrorEvent", "", "flowName", "", "uri", "errorMessage", "customMessage", "customMessage1", "customValue", "", "customValue1", "verticalName", "sendHawkVerdictLog", "customMessage2", SFMiYa.KEY_RESPONSE_TYPE, "responseTime", "", "requestWaitTime", "categoryId", "roundtTripTime", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IntegrityHawkeye {
    void sendHawkEyeErrorEvent(String flowName, String uri, String errorMessage, String customMessage, String customMessage1, int customValue, int customValue1, String verticalName);

    void sendHawkVerdictLog(String flowName, String uri, String customMessage, String customMessage1, String customMessage2, String errorMessage, String responseType, String verticalName, int customValue, int customValue1, long responseTime, long requestWaitTime, String categoryId, long roundtTripTime);
}
