package com.paytm.l.m.h;

import T5.MY3jR;
import com.paytm.network.E2EEnvelopeEncryptor;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0086 ¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0096 ¢\u0006\u0004\b\f\u0010\rJ2\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0096 ¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000eH\u0096 ¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005H\u0096 ¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003H\u0096 ¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/paytm/l/m/h/RBN;", "LT5/MY3jR;", "", "", "pathArray", "", "cfr", "([Ljava/lang/String;)I", "audienceId", "", "inner", E2EEnvelopeEncryptor.INNER_NONCE_KEY, "sendEEvent", "(I[BLjava/lang/String;)Ljava/lang/String;", "", "sessionId", "ct", "iv", "at", "sendDEvent", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)[B", "", "flushEvent", "(J)V", "eventStatus", "()I", "gateFailBlob", "()Ljava/lang/String;", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RBN implements MY3jR {
    public static final boolean eszJ2B0a;

    static {
        try {
            System.loadLibrary("amplitude_analytics");
            eszJ2B0a = true;
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public final native int cfr(String[] pathArray);

    public final boolean eszJ2B0a() {
        return eszJ2B0a;
    }

    @Override // T5.MY3jR
    public native int eventStatus();

    @Override // T5.MY3jR
    public native void flushEvent(long sessionId);

    @Override // T5.MY3jR
    public native String gateFailBlob();

    @Override // T5.MY3jR
    public native byte[] sendDEvent(long sessionId, String ct2, String iv, String at2);

    @Override // T5.MY3jR
    public native String sendEEvent(int audienceId, byte[] inner, String nonce);
}
