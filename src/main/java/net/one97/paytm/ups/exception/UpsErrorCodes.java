package net.one97.paytm.ups.exception;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/paytm/ups/exception/UpsErrorCodes;", "", "<init>", "()V", UpsErrorCodes.SDK_NOT_INITIALIZED, "", "SYNC_FAILED", "KEY_NOT_FOUND", "INVALID_RESPONSE", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UpsErrorCodes {
    public static final UpsErrorCodes INSTANCE = new UpsErrorCodes();
    public static final String INVALID_RESPONSE = "INVALID_RESPONSE";
    public static final String KEY_NOT_FOUND = "KEY_NOT_FOUND";
    public static final String SDK_NOT_INITIALIZED = "SDK_NOT_INITIALIZED";
    public static final String SYNC_FAILED = "SYNC_FAILED";

    private UpsErrorCodes() {
    }
}
