package com.paytmbank.commontools.appmanager.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/paytmbank/commontools/appmanager/model/RawKeyManagerModel;", "", "status", "", "message", "response", "Lcom/paytmbank/commontools/appmanager/model/RawKeyResponse;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/commontools/appmanager/model/RawKeyResponse;)V", "getStatus", "()Ljava/lang/String;", "getMessage", "getResponse", "()Lcom/paytmbank/commontools/appmanager/model/RawKeyResponse;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RawKeyManagerModel {

    @SerializedName("message")
    private final String message;

    @SerializedName("response")
    private final RawKeyResponse response;

    @SerializedName("status")
    private final String status;

    public RawKeyManagerModel(String status, String message, RawKeyResponse response) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(response, "response");
        this.status = status;
        this.message = message;
        this.response = response;
    }

    public static /* synthetic */ RawKeyManagerModel copy$default(RawKeyManagerModel rawKeyManagerModel, String str, String str2, RawKeyResponse rawKeyResponse, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = rawKeyManagerModel.status;
        }
        if ((i10 & 2) != 0) {
            str2 = rawKeyManagerModel.message;
        }
        if ((i10 & 4) != 0) {
            rawKeyResponse = rawKeyManagerModel.response;
        }
        return rawKeyManagerModel.copy(str, str2, rawKeyResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RawKeyResponse getResponse() {
        return this.response;
    }

    public final RawKeyManagerModel copy(String status, String message, RawKeyResponse response) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(response, "response");
        return new RawKeyManagerModel(status, message, response);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RawKeyManagerModel)) {
            return false;
        }
        RawKeyManagerModel rawKeyManagerModel = (RawKeyManagerModel) other;
        return Intrinsics.areEqual(this.status, rawKeyManagerModel.status) && Intrinsics.areEqual(this.message, rawKeyManagerModel.message) && Intrinsics.areEqual(this.response, rawKeyManagerModel.response);
    }

    public final String getMessage() {
        return this.message;
    }

    public final RawKeyResponse getResponse() {
        return this.response;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.response.hashCode() + ((this.message.hashCode() + (this.status.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "RawKeyManagerModel(status=" + this.status + ", message=" + this.message + ", response=" + this.response + ")";
    }
}
