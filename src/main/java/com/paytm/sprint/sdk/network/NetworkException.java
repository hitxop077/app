package com.paytm.sprint.sdk.network;

import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \r2\u00060\u0001j\u0002`\u0002:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/paytm/sprint/sdk/network/NetworkException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/paytm/sprint/sdk/network/NetworkError;", "<init>", "(Lcom/paytm/sprint/sdk/network/NetworkError;)V", "getError", "()Lcom/paytm/sprint/sdk/network/NetworkError;", "code", "", "getCode", "()I", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkException extends Exception {
    private final NetworkError error;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/network/NetworkException$Companion;", "", "<init>", "()V", "fromError", "Lcom/paytm/sprint/sdk/network/NetworkException;", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/paytm/sprint/sdk/network/NetworkError;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NetworkException fromError(NetworkError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new NetworkException(error);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkException(NetworkError error) {
        super(error.getMessage(), error.getCause());
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
    }

    public final int getCode() {
        return this.error.getCode();
    }

    public final NetworkError getError() {
        return this.error;
    }
}
