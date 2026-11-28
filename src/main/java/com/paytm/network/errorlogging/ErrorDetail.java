package com.paytm.network.errorlogging;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\nJ\b\u0010\u0013\u001a\u00020\tH\u0016J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/paytm/network/errorlogging/ErrorDetail;", "", "uriDetail", "Lcom/paytm/network/errorlogging/UriDetail;", "appErrorDetail", "Lcom/paytm/network/errorlogging/AppErrorDetail;", "<init>", "(Lcom/paytm/network/errorlogging/UriDetail;Lcom/paytm/network/errorlogging/AppErrorDetail;)V", "type", "", "(Ljava/lang/String;Lcom/paytm/network/errorlogging/UriDetail;Lcom/paytm/network/errorlogging/AppErrorDetail;)V", "getUriDetail", "()Lcom/paytm/network/errorlogging/UriDetail;", "setUriDetail", "(Lcom/paytm/network/errorlogging/UriDetail;)V", "getAppErrorDetail", "()Lcom/paytm/network/errorlogging/AppErrorDetail;", "setAppErrorDetail", "(Lcom/paytm/network/errorlogging/AppErrorDetail;)V", "toString", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ErrorDetail {
    private AppErrorDetail appErrorDetail;
    private UriDetail uriDetail;

    public ErrorDetail(UriDetail uriDetail, AppErrorDetail appErrorDetail) {
        this.uriDetail = uriDetail;
        this.appErrorDetail = appErrorDetail;
    }

    public static /* synthetic */ ErrorDetail copy$default(ErrorDetail errorDetail, UriDetail uriDetail, AppErrorDetail appErrorDetail, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            uriDetail = errorDetail.uriDetail;
        }
        if ((i10 & 2) != 0) {
            appErrorDetail = errorDetail.appErrorDetail;
        }
        return errorDetail.copy(uriDetail, appErrorDetail);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UriDetail getUriDetail() {
        return this.uriDetail;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AppErrorDetail getAppErrorDetail() {
        return this.appErrorDetail;
    }

    public final ErrorDetail copy(UriDetail uriDetail, AppErrorDetail appErrorDetail) {
        return new ErrorDetail(uriDetail, appErrorDetail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorDetail)) {
            return false;
        }
        ErrorDetail errorDetail = (ErrorDetail) other;
        return Intrinsics.areEqual(this.uriDetail, errorDetail.uriDetail) && Intrinsics.areEqual(this.appErrorDetail, errorDetail.appErrorDetail);
    }

    public final AppErrorDetail getAppErrorDetail() {
        return this.appErrorDetail;
    }

    public final UriDetail getUriDetail() {
        return this.uriDetail;
    }

    public int hashCode() {
        UriDetail uriDetail = this.uriDetail;
        int iHashCode = (uriDetail == null ? 0 : uriDetail.hashCode()) * 31;
        AppErrorDetail appErrorDetail = this.appErrorDetail;
        return iHashCode + (appErrorDetail != null ? appErrorDetail.hashCode() : 0);
    }

    public final void setAppErrorDetail(AppErrorDetail appErrorDetail) {
        this.appErrorDetail = appErrorDetail;
    }

    public final void setUriDetail(UriDetail uriDetail) {
        this.uriDetail = uriDetail;
    }

    public String toString() {
        return "uriDetail=" + this.uriDetail + ", appErrorDetail=" + this.appErrorDetail;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ErrorDetail(String type, UriDetail uriDetail, AppErrorDetail appErrorDetail) {
        this(uriDetail, appErrorDetail);
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
