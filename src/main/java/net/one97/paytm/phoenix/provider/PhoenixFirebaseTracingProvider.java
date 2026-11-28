package net.one97.paytm.phoenix.provider;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H&J\u0017\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH&¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixFirebaseTracingProvider;", "", "startPhoenixActivityToWebPageStartTrace", "", "aid", "", "stopPhoenixActivityToWebPageStartTrace", "url", "appType", "setV2AppDetailsApiStatus", "status", "putAttributeErrorCode", "errorCode", "", "(Ljava/lang/Integer;)V", "startPhoenixActivityOnCreateTrace", "stopPhoenixActivityOnCreateTrace", "startPhoenixActivitySetContentViewTrace", "stopPhoenixActivitySetContentViewTrace", "startPhoenixLayoutInflationTrace", "stopPhoenixLayoutInflationTrace", "startOnPageStartedToOnPageFinishTrace", "stopOnPageStartedToOnPageFinishTrace", "aId", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixFirebaseTracingProvider {
    void putAttributeErrorCode(Integer errorCode);

    void setV2AppDetailsApiStatus(String status);

    void startOnPageStartedToOnPageFinishTrace();

    void startPhoenixActivityOnCreateTrace();

    void startPhoenixActivitySetContentViewTrace();

    void startPhoenixActivityToWebPageStartTrace(String aid);

    void startPhoenixLayoutInflationTrace();

    void stopOnPageStartedToOnPageFinishTrace(String aId);

    void stopPhoenixActivityOnCreateTrace();

    void stopPhoenixActivitySetContentViewTrace();

    void stopPhoenixActivityToWebPageStartTrace(String url, String appType);

    void stopPhoenixLayoutInflationTrace();
}
