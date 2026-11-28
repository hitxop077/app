package com.paytm.sprint.sdk.network;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/network/NetworkError;", "", "code", "", "message", "", "cause", "", "<init>", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "getCode", "()I", "getMessage", "()Ljava/lang/String;", "getCause", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NetworkError {
    public static final int ERROR_CANCELLED = -4;
    public static final int ERROR_INVALID_URL = -5;
    public static final int ERROR_NO_CONNECTION = -3;
    public static final int ERROR_TIMEOUT = -2;
    public static final int ERROR_UNKNOWN = -1;
    private final Throwable cause;
    private final int code;
    private final String message;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0010\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0010\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/paytm/sprint/sdk/network/NetworkError$Companion;", "", "<init>", "()V", "ERROR_UNKNOWN", "", "ERROR_TIMEOUT", "ERROR_NO_CONNECTION", "ERROR_CANCELLED", "ERROR_INVALID_URL", SDKConstants.UNKNOWN, "Lcom/paytm/sprint/sdk/network/NetworkError;", "message", "", "cause", "", "timeout", "noConnection", "cancelled", "invalidUrl", "url", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ NetworkError cancelled$default(Companion companion, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "Request was cancelled";
            }
            return companion.cancelled(str);
        }

        public static /* synthetic */ NetworkError noConnection$default(Companion companion, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "No internet connection";
            }
            return companion.noConnection(str);
        }

        public static /* synthetic */ NetworkError timeout$default(Companion companion, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "Request timed out";
            }
            return companion.timeout(str);
        }

        public static /* synthetic */ NetworkError unknown$default(Companion companion, String str, Throwable th2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                th2 = null;
            }
            return companion.unknown(str, th2);
        }

        public final NetworkError cancelled(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new NetworkError(-4, message, null, 4, null);
        }

        public final NetworkError invalidUrl(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new NetworkError(-5, "Invalid URL: " + url, null, 4, null);
        }

        public final NetworkError noConnection(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new NetworkError(-3, message, null, 4, null);
        }

        public final NetworkError timeout(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new NetworkError(-2, message, null, 4, null);
        }

        public final NetworkError unknown(String message, Throwable cause) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new NetworkError(-1, message, cause);
        }

        private Companion() {
        }
    }

    public NetworkError(int i10, String message, Throwable th2) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i10;
        this.message = message;
        this.cause = th2;
    }

    public static /* synthetic */ NetworkError copy$default(NetworkError networkError, int i10, String str, Throwable th2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = networkError.code;
        }
        if ((i11 & 2) != 0) {
            str = networkError.message;
        }
        if ((i11 & 4) != 0) {
            th2 = networkError.cause;
        }
        return networkError.copy(i10, str, th2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Throwable getCause() {
        return this.cause;
    }

    public final NetworkError copy(int code, String message, Throwable cause) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new NetworkError(code, message, cause);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkError)) {
            return false;
        }
        NetworkError networkError = (NetworkError) other;
        return this.code == networkError.code && Intrinsics.areEqual(this.message, networkError.message) && Intrinsics.areEqual(this.cause, networkError.cause);
    }

    public final Throwable getCause() {
        return this.cause;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.code) * 31) + this.message.hashCode()) * 31;
        Throwable th2 = this.cause;
        return iHashCode + (th2 == null ? 0 : th2.hashCode());
    }

    public String toString() {
        return "NetworkError(code=" + this.code + ", message=" + this.message + ", cause=" + this.cause + ")";
    }

    public /* synthetic */ NetworkError(int i10, String str, Throwable th2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, (i11 & 4) != 0 ? null : th2);
    }
}
