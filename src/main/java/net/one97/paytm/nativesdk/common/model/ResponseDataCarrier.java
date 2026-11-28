package net.one97.paytm.nativesdk.common.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bB\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\n\u0010\fB\u0013\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\rB\t\b\u0016¢\u0006\u0004\b\n\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000fJ\u0006\u0010\u0004\u001a\u00020\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\r\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0012J\r\u0010\u0013\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00162\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u00020\u00162\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\u001a\u001a\u00020\u0005J\u0010\u0010\u001b\u001a\u0004\u0018\u00018\u0000HÂ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001c\u001a\u00020\u0005HÂ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÂ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÂ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001f\u001a\u00020\u0005HÂ\u0003JL\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0007HÖ\u0001R\u0012\u0010\u0003\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/ResponseDataCarrier;", "T", "", "data", "hasError", "", "errorMessage", "", "hasRetry", "errorHandled", "<init>", "(Ljava/lang/Object;ZLjava/lang/String;Ljava/lang/Boolean;Z)V", "(Ljava/lang/Object;)V", "(Ljava/lang/String;)V", "()V", "(Z)V", "Ljava/lang/Object;", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getData", "()Ljava/lang/Object;", "setData", "", "setErrorMessage", "setIfHasError", "setIfHasRetry", "isErrorHandled", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Object;ZLjava/lang/String;Ljava/lang/Boolean;Z)Lnet/one97/paytm/nativesdk/common/model/ResponseDataCarrier;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ResponseDataCarrier<T> {
    public static final int $stable = 8;
    private T data;
    private boolean errorHandled;
    private String errorMessage;
    private boolean hasError;
    private Boolean hasRetry;

    public ResponseDataCarrier(T t10, boolean z10, String str, Boolean bool, boolean z11) {
        this.data = t10;
        this.hasError = z10;
        this.errorMessage = str;
        this.hasRetry = bool;
        this.errorHandled = z11;
    }

    private final T component1() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final boolean getHasError() {
        return this.hasError;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final Boolean getHasRetry() {
        return this.hasRetry;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final boolean getErrorHandled() {
        return this.errorHandled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResponseDataCarrier copy$default(ResponseDataCarrier responseDataCarrier, Object obj, boolean z10, String str, Boolean bool, boolean z11, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = responseDataCarrier.data;
        }
        if ((i10 & 2) != 0) {
            z10 = responseDataCarrier.hasError;
        }
        if ((i10 & 4) != 0) {
            str = responseDataCarrier.errorMessage;
        }
        if ((i10 & 8) != 0) {
            bool = responseDataCarrier.hasRetry;
        }
        if ((i10 & 16) != 0) {
            z11 = responseDataCarrier.errorHandled;
        }
        boolean z12 = z11;
        String str2 = str;
        return responseDataCarrier.copy(obj, z10, str2, bool, z12);
    }

    public final ResponseDataCarrier<T> copy(T data, boolean hasError, String errorMessage, Boolean hasRetry, boolean errorHandled) {
        return new ResponseDataCarrier<>(data, hasError, errorMessage, hasRetry, errorHandled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResponseDataCarrier)) {
            return false;
        }
        ResponseDataCarrier responseDataCarrier = (ResponseDataCarrier) other;
        return Intrinsics.areEqual(this.data, responseDataCarrier.data) && this.hasError == responseDataCarrier.hasError && Intrinsics.areEqual(this.errorMessage, responseDataCarrier.errorMessage) && Intrinsics.areEqual(this.hasRetry, responseDataCarrier.hasRetry) && this.errorHandled == responseDataCarrier.errorHandled;
    }

    public final String errorMessage() {
        return this.errorMessage;
    }

    public final T getData() {
        return this.data;
    }

    public final boolean hasError() {
        return this.hasError;
    }

    public final Boolean hasRetry() {
        return this.hasRetry;
    }

    public int hashCode() {
        T t10 = this.data;
        int iHashCode = (((t10 == null ? 0 : t10.hashCode()) * 31) + Boolean.hashCode(this.hasError)) * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.hasRetry;
        return ((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31) + Boolean.hashCode(this.errorHandled);
    }

    public final boolean isErrorHandled() {
        return this.errorHandled;
    }

    public final void setData(T data) {
        if (data != null) {
            this.data = data;
            this.hasError = false;
            this.hasRetry = Boolean.FALSE;
            this.errorMessage = null;
            return;
        }
        this.data = null;
        this.hasError = true;
        this.hasRetry = Boolean.TRUE;
        this.errorMessage = null;
    }

    public final void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        this.hasError = true;
        this.hasRetry = Boolean.TRUE;
    }

    public final void setIfHasError(boolean hasError) {
        this.hasError = true;
        this.data = null;
    }

    public final void setIfHasRetry(boolean hasRetry) {
        this.hasRetry = Boolean.valueOf(hasRetry);
    }

    public String toString() {
        return "ResponseDataCarrier(data=" + this.data + ", hasError=" + this.hasError + ", errorMessage=" + this.errorMessage + ", hasRetry=" + this.hasRetry + ", errorHandled=" + this.errorHandled + ")";
    }

    public /* synthetic */ ResponseDataCarrier(Object obj, boolean z10, String str, Boolean bool, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, z10, str, bool, (i10 & 16) != 0 ? false : z11);
    }

    public ResponseDataCarrier(T t10) {
        this(t10, false, null, Boolean.FALSE, false, 16, null);
        if (t10 == null) {
            this.hasError = true;
            this.hasRetry = Boolean.TRUE;
        }
    }

    public ResponseDataCarrier(String str) {
        this(null, true, str, Boolean.TRUE, false, 16, null);
    }

    public ResponseDataCarrier() {
        this(null, true, null, Boolean.TRUE, false, 16, null);
    }

    public ResponseDataCarrier(boolean z10) {
        this(null, true, null, Boolean.TRUE, z10);
    }
}
