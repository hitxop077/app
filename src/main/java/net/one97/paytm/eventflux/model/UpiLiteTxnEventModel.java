package net.one97.paytm.eventflux.model;

import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\n¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/eventflux/model/UpiLiteTxnEventModel;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "", "flow", "action", "status", SFMiYa.ORDER_SUMMARY_IS_FROM_API, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/eventflux/model/UpiLiteTxnEventModel;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFlow", "getAction", "getStatus", "getApiResponse", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UpiLiteTxnEventModel extends GU39Hcg {
    private final String action;
    private final String apiResponse;
    private final String flow;
    private final String status;

    public UpiLiteTxnEventModel(String flow, String action, String status, String str) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(status, "status");
        this.flow = flow;
        this.action = action;
        this.status = status;
        this.apiResponse = str;
    }

    public static /* synthetic */ UpiLiteTxnEventModel copy$default(UpiLiteTxnEventModel upiLiteTxnEventModel, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiLiteTxnEventModel.flow;
        }
        if ((i10 & 2) != 0) {
            str2 = upiLiteTxnEventModel.action;
        }
        if ((i10 & 4) != 0) {
            str3 = upiLiteTxnEventModel.status;
        }
        if ((i10 & 8) != 0) {
            str4 = upiLiteTxnEventModel.apiResponse;
        }
        return upiLiteTxnEventModel.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFlow() {
        return this.flow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getApiResponse() {
        return this.apiResponse;
    }

    public final UpiLiteTxnEventModel copy(String flow, String action, String status, String apiResponse) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(status, "status");
        return new UpiLiteTxnEventModel(flow, action, status, apiResponse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiLiteTxnEventModel)) {
            return false;
        }
        UpiLiteTxnEventModel upiLiteTxnEventModel = (UpiLiteTxnEventModel) other;
        return Intrinsics.areEqual(this.flow, upiLiteTxnEventModel.flow) && Intrinsics.areEqual(this.action, upiLiteTxnEventModel.action) && Intrinsics.areEqual(this.status, upiLiteTxnEventModel.status) && Intrinsics.areEqual(this.apiResponse, upiLiteTxnEventModel.apiResponse);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getApiResponse() {
        return this.apiResponse;
    }

    public final String getFlow() {
        return this.flow;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((this.flow.hashCode() * 31) + this.action.hashCode()) * 31) + this.status.hashCode()) * 31;
        String str = this.apiResponse;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "UpiLiteTxnEventModel(flow=" + this.flow + ", action=" + this.action + ", status=" + this.status + ", apiResponse=" + this.apiResponse + ")";
    }
}
