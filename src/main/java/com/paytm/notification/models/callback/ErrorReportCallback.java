package com.paytm.notification.models.callback;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\bH&¨\u0006\u000b"}, d2 = {"Lcom/paytm/notification/models/callback/ErrorReportCallback;", "", "onError", "", "throwable", "", "onErrorLog", "logMsg", "", "onSetUserIdentifier", "userId", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ErrorReportCallback {
    void onError(Throwable throwable);

    void onErrorLog(String logMsg);

    void onSetUserIdentifier(String userId);
}
