package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixRetryModel;", "", "errorCode", "", "errorMessage", "", "phoenixErrorType", "failingUrl", "isErrorCallback", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getErrorCode", "()I", "getErrorMessage", "()Ljava/lang/String;", "getPhoenixErrorType", "getFailingUrl", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhoenixRetryModel {
    public static final int $stable = 0;
    private final int errorCode;
    private final String errorMessage;
    private final String failingUrl;
    private final boolean isErrorCallback;
    private final String phoenixErrorType;

    public PhoenixRetryModel(int i10, String errorMessage, String phoenixErrorType, String failingUrl, boolean z10) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(phoenixErrorType, "phoenixErrorType");
        Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
        this.errorCode = i10;
        this.errorMessage = errorMessage;
        this.phoenixErrorType = phoenixErrorType;
        this.failingUrl = failingUrl;
        this.isErrorCallback = z10;
    }

    public static /* synthetic */ PhoenixRetryModel copy$default(PhoenixRetryModel phoenixRetryModel, int i10, String str, String str2, String str3, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = phoenixRetryModel.errorCode;
        }
        if ((i11 & 2) != 0) {
            str = phoenixRetryModel.errorMessage;
        }
        if ((i11 & 4) != 0) {
            str2 = phoenixRetryModel.phoenixErrorType;
        }
        if ((i11 & 8) != 0) {
            str3 = phoenixRetryModel.failingUrl;
        }
        if ((i11 & 16) != 0) {
            z10 = phoenixRetryModel.isErrorCallback;
        }
        boolean z11 = z10;
        String str4 = str2;
        return phoenixRetryModel.copy(i10, str, str4, str3, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhoenixErrorType() {
        return this.phoenixErrorType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFailingUrl() {
        return this.failingUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsErrorCallback() {
        return this.isErrorCallback;
    }

    public final PhoenixRetryModel copy(int errorCode, String errorMessage, String phoenixErrorType, String failingUrl, boolean isErrorCallback) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(phoenixErrorType, "phoenixErrorType");
        Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
        return new PhoenixRetryModel(errorCode, errorMessage, phoenixErrorType, failingUrl, isErrorCallback);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoenixRetryModel)) {
            return false;
        }
        PhoenixRetryModel phoenixRetryModel = (PhoenixRetryModel) other;
        return this.errorCode == phoenixRetryModel.errorCode && Intrinsics.areEqual(this.errorMessage, phoenixRetryModel.errorMessage) && Intrinsics.areEqual(this.phoenixErrorType, phoenixRetryModel.phoenixErrorType) && Intrinsics.areEqual(this.failingUrl, phoenixRetryModel.failingUrl) && this.isErrorCallback == phoenixRetryModel.isErrorCallback;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getFailingUrl() {
        return this.failingUrl;
    }

    public final String getPhoenixErrorType() {
        return this.phoenixErrorType;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.errorCode) * 31) + this.errorMessage.hashCode()) * 31) + this.phoenixErrorType.hashCode()) * 31) + this.failingUrl.hashCode()) * 31) + Boolean.hashCode(this.isErrorCallback);
    }

    public final boolean isErrorCallback() {
        return this.isErrorCallback;
    }

    public String toString() {
        return "PhoenixRetryModel(errorCode=" + this.errorCode + ", errorMessage=" + this.errorMessage + ", phoenixErrorType=" + this.phoenixErrorType + ", failingUrl=" + this.failingUrl + ", isErrorCallback=" + this.isErrorCallback + ")";
    }

    public /* synthetic */ PhoenixRetryModel(int i10, String str, String str2, String str3, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, str2, str3, (i11 & 16) != 0 ? false : z10);
    }
}
