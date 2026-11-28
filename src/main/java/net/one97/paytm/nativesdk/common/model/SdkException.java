package net.one97.paytm.nativesdk.common.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\n\b\u0017\u0018\u0000 \u00102\u00060\u0001j\u0002`\u0002:\u0001\u0010B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000f\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/SdkException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorCode", "", "message", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getErrorCode", "()Ljava/lang/String;", "getMessage", "getCause", "()Ljava/lang/Throwable;", "toString", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SdkException extends Exception {
    public static final String CARD_ERROR = "CARD_ERROR";
    public static final String ENCRYPTION_FAILED = "ENCRYPTION_FAILED";
    public static final String INVALID_CONFIG = "INVALID_CONFIG";
    public static final String INVALID_RESPONSE = "INVALID_RESPONSE";
    public static final String KEY_NOT_FOUND = "KEY_NOT_FOUND";
    public static final String MERCHANT_ERROR = "MERCHANT_ERROR";
    public static final String NETWORK_ERROR = "NETWORK_ERROR";
    public static final String NETWORK_TIMEOUT = "NETWORK_TIMEOUT";
    public static final String PAYMENT_FAILED = "PAYMENT_FAILED";
    public static final String SESSION_EXPIRED = "SESSION_EXPIRED";
    public static final String SYNC_FAILED = "SYNC_FAILED";
    public static final String UPI_ERROR = "UPI_ERROR";
    public static final String WALLET_INSUFFICIENT_BALANCE = "WALLET_INSUFFICIENT_BALANCE";
    private final Throwable cause;

    /* JADX INFO: renamed from: errorCode, reason: from kotlin metadata and from toString */
    private final String code;
    private final String message;
    public static final int $stable = 8;

    public /* synthetic */ SdkException(String str, String str2, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : th2);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    /* JADX INFO: renamed from: getErrorCode, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "SdkException(code=" + this.code + ", message=" + getMessage() + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SdkException(String errorCode, String message, Throwable th2) {
        super(message, th2);
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = errorCode;
        this.message = message;
        this.cause = th2;
    }
}
