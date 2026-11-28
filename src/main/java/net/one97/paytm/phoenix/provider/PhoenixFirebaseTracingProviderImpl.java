package net.one97.paytm.phoenix.provider;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.utils.Db8eU7XV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u001c\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\u0012\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixFirebaseTracingProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixFirebaseTracingProvider;", "<init>", "()V", "putAttributeErrorCode", "", "errorCode", "", "(Ljava/lang/Integer;)V", "startPhoenixActivityToWebPageStartTrace", "aid", "", "stopPhoenixActivityToWebPageStartTrace", "url", "appType", "setV2AppDetailsApiStatus", "status", "startPhoenixActivityOnCreateTrace", "stopPhoenixActivityOnCreateTrace", "startPhoenixActivitySetContentViewTrace", "stopPhoenixActivitySetContentViewTrace", "startPhoenixLayoutInflationTrace", "stopPhoenixLayoutInflationTrace", "startOnPageStartedToOnPageFinishTrace", "stopOnPageStartedToOnPageFinishTrace", "aId", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixFirebaseTracingProviderImpl implements PhoenixFirebaseTracingProvider {
    public static final int $stable = 0;

    @Override // net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider
    public void putAttributeErrorCode(Integer errorCode) {
        Db8eU7XV.eszJ2B0a.eLbhX59K(errorCode);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider
    public void setV2AppDetailsApiStatus(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Db8eU7XV.eszJ2B0a.zDWsfFRp(status);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider
    public void startOnPageStartedToOnPageFinishTrace() {
        Db8eU7XV.eszJ2B0a.dUI84();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider
    public void startPhoenixActivityOnCreateTrace() {
        Db8eU7XV.eszJ2B0a.oZ7qYn();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider
    public void startPhoenixActivitySetContentViewTrace() {
        Db8eU7XV.eszJ2B0a.rjljd6i();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider
    public void startPhoenixActivityToWebPageStartTrace(String aid) {
        Db8eU7XV.eszJ2B0a.qLLw0g(aid);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider
    public void startPhoenixLayoutInflationTrace() {
        Db8eU7XV.eszJ2B0a.zPJpxWz();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider
    public void stopOnPageStartedToOnPageFinishTrace(String aId) {
        Db8eU7XV.eszJ2B0a.uYRSwDm(aId);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider
    public void stopPhoenixActivityOnCreateTrace() {
        Db8eU7XV.eszJ2B0a.yxejkub();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider
    public void stopPhoenixActivitySetContentViewTrace() {
        Db8eU7XV.eszJ2B0a.mTWLV();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider
    public void stopPhoenixActivityToWebPageStartTrace(String url, String appType) {
        Db8eU7XV.eszJ2B0a.jAM6dcNA(url, appType);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider
    public void stopPhoenixLayoutInflationTrace() {
        Db8eU7XV.eszJ2B0a.rJCQt16();
    }
}
