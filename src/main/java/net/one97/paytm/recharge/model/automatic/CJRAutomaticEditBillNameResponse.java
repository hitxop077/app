package net.one97.paytm.recharge.model.automatic;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u000fJ0\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticEditBillNameResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "status", "", "message", "", "code", "<init>", "(ILjava/lang/String;Ljava/lang/Integer;)V", "getStatus", "()I", "getMessage", "()Ljava/lang/String;", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(ILjava/lang/String;Ljava/lang/Integer;)Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticEditBillNameResponse;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRAutomaticEditBillNameResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("code")
    private final Integer code;

    @SerializedName("message")
    private final String message;

    @SerializedName("status")
    private final int status;

    public CJRAutomaticEditBillNameResponse() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ CJRAutomaticEditBillNameResponse copy$default(CJRAutomaticEditBillNameResponse cJRAutomaticEditBillNameResponse, int i10, String str, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = cJRAutomaticEditBillNameResponse.status;
        }
        if ((i11 & 2) != 0) {
            str = cJRAutomaticEditBillNameResponse.message;
        }
        if ((i11 & 4) != 0) {
            num = cJRAutomaticEditBillNameResponse.code;
        }
        return cJRAutomaticEditBillNameResponse.copy(i10, str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getCode() {
        return this.code;
    }

    public final CJRAutomaticEditBillNameResponse copy(int status, String message, Integer code) {
        return new CJRAutomaticEditBillNameResponse(status, message, code);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRAutomaticEditBillNameResponse)) {
            return false;
        }
        CJRAutomaticEditBillNameResponse cJRAutomaticEditBillNameResponse = (CJRAutomaticEditBillNameResponse) other;
        return this.status == cJRAutomaticEditBillNameResponse.status && Intrinsics.areEqual(this.message, cJRAutomaticEditBillNameResponse.message) && Intrinsics.areEqual(this.code, cJRAutomaticEditBillNameResponse.code);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.status) * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.code;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "CJRAutomaticEditBillNameResponse(status=" + this.status + ", message=" + this.message + ", code=" + this.code + ")";
    }

    public /* synthetic */ CJRAutomaticEditBillNameResponse(int i10, String str, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? 0 : num);
    }

    public CJRAutomaticEditBillNameResponse(int i10, String str, Integer num) {
        this.status = i10;
        this.message = str;
        this.code = num;
    }
}
