package com.paytm.network.errorlogging;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0016\u001a\u00020\u0003H\u0016J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/paytm/network/errorlogging/Error;", "", "dt", "", "errorDetail", "Lcom/paytm/network/errorlogging/ErrorDetail;", "userStack", "", "<init>", "(Ljava/lang/String;Lcom/paytm/network/errorlogging/ErrorDetail;Ljava/util/List;)V", "getDt", "()Ljava/lang/String;", "setDt", "(Ljava/lang/String;)V", "getErrorDetail", "()Lcom/paytm/network/errorlogging/ErrorDetail;", "setErrorDetail", "(Lcom/paytm/network/errorlogging/ErrorDetail;)V", "getUserStack", "()Ljava/util/List;", "setUserStack", "(Ljava/util/List;)V", "toString", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Error {
    private String dt;

    /* JADX INFO: renamed from: errorDetail, reason: from kotlin metadata and from toString */
    private ErrorDetail errorDetailObject;
    private List<Object> userStack;

    public Error(String str, ErrorDetail errorDetail, List<Object> userStack) {
        Intrinsics.checkNotNullParameter(userStack, "userStack");
        this.dt = str;
        this.errorDetailObject = errorDetail;
        this.userStack = userStack;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Error copy$default(Error error, String str, ErrorDetail errorDetail, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = error.dt;
        }
        if ((i10 & 2) != 0) {
            errorDetail = error.errorDetailObject;
        }
        if ((i10 & 4) != 0) {
            list = error.userStack;
        }
        return error.copy(str, errorDetail, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDt() {
        return this.dt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ErrorDetail getErrorDetailObject() {
        return this.errorDetailObject;
    }

    public final List<Object> component3() {
        return this.userStack;
    }

    public final Error copy(String dt2, ErrorDetail errorDetail, List<Object> userStack) {
        Intrinsics.checkNotNullParameter(userStack, "userStack");
        return new Error(dt2, errorDetail, userStack);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Error)) {
            return false;
        }
        Error error = (Error) other;
        return Intrinsics.areEqual(this.dt, error.dt) && Intrinsics.areEqual(this.errorDetailObject, error.errorDetailObject) && Intrinsics.areEqual(this.userStack, error.userStack);
    }

    public final String getDt() {
        return this.dt;
    }

    public final ErrorDetail getErrorDetail() {
        return this.errorDetailObject;
    }

    public final List<Object> getUserStack() {
        return this.userStack;
    }

    public int hashCode() {
        String str = this.dt;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ErrorDetail errorDetail = this.errorDetailObject;
        return this.userStack.hashCode() + ((iHashCode + (errorDetail != null ? errorDetail.hashCode() : 0)) * 31);
    }

    public final void setDt(String str) {
        this.dt = str;
    }

    public final void setErrorDetail(ErrorDetail errorDetail) {
        this.errorDetailObject = errorDetail;
    }

    public final void setUserStack(List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.userStack = list;
    }

    public String toString() {
        return "error{timestamp='" + this.dt + "', errorDetailObject=" + this.errorDetailObject + ", userStack=" + this.userStack + "}";
    }
}
