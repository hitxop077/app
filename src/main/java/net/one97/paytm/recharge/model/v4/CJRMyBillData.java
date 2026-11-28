package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRMyBillData;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "statusCode", "", "billDetails", "Lnet/one97/paytm/recharge/model/v4/CJRMyBillDetails;", AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/paytm/recharge/model/v4/CJRMyBillDataError;", "<init>", "(Ljava/lang/Integer;Lnet/one97/paytm/recharge/model/v4/CJRMyBillDetails;Lnet/one97/paytm/recharge/model/v4/CJRMyBillDataError;)V", "getStatusCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBillDetails", "()Lnet/one97/paytm/recharge/model/v4/CJRMyBillDetails;", "getError", "()Lnet/one97/paytm/recharge/model/v4/CJRMyBillDataError;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Lnet/one97/paytm/recharge/model/v4/CJRMyBillDetails;Lnet/one97/paytm/recharge/model/v4/CJRMyBillDataError;)Lnet/one97/paytm/recharge/model/v4/CJRMyBillData;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRMyBillData extends IJRPaytmDataModel {

    @SerializedName("billDetails")
    private final CJRMyBillDetails billDetails;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private final CJRMyBillDataError error;

    @SerializedName("statusCode")
    private final Integer statusCode;

    public CJRMyBillData() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CJRMyBillData copy$default(CJRMyBillData cJRMyBillData, Integer num, CJRMyBillDetails cJRMyBillDetails, CJRMyBillDataError cJRMyBillDataError, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = cJRMyBillData.statusCode;
        }
        if ((i10 & 2) != 0) {
            cJRMyBillDetails = cJRMyBillData.billDetails;
        }
        if ((i10 & 4) != 0) {
            cJRMyBillDataError = cJRMyBillData.error;
        }
        return cJRMyBillData.copy(num, cJRMyBillDetails, cJRMyBillDataError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CJRMyBillDetails getBillDetails() {
        return this.billDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CJRMyBillDataError getError() {
        return this.error;
    }

    public final CJRMyBillData copy(Integer statusCode, CJRMyBillDetails billDetails, CJRMyBillDataError error) {
        return new CJRMyBillData(statusCode, billDetails, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRMyBillData)) {
            return false;
        }
        CJRMyBillData cJRMyBillData = (CJRMyBillData) other;
        return Intrinsics.areEqual(this.statusCode, cJRMyBillData.statusCode) && Intrinsics.areEqual(this.billDetails, cJRMyBillData.billDetails) && Intrinsics.areEqual(this.error, cJRMyBillData.error);
    }

    public final CJRMyBillDetails getBillDetails() {
        return this.billDetails;
    }

    public final CJRMyBillDataError getError() {
        return this.error;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        CJRMyBillDetails cJRMyBillDetails = this.billDetails;
        int iHashCode2 = (iHashCode + (cJRMyBillDetails == null ? 0 : cJRMyBillDetails.hashCode())) * 31;
        CJRMyBillDataError cJRMyBillDataError = this.error;
        return iHashCode2 + (cJRMyBillDataError != null ? cJRMyBillDataError.hashCode() : 0);
    }

    public String toString() {
        return "CJRMyBillData(statusCode=" + this.statusCode + ", billDetails=" + this.billDetails + ", error=" + this.error + ")";
    }

    public /* synthetic */ CJRMyBillData(Integer num, CJRMyBillDetails cJRMyBillDetails, CJRMyBillDataError cJRMyBillDataError, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : cJRMyBillDetails, (i10 & 4) != 0 ? null : cJRMyBillDataError);
    }

    public CJRMyBillData(Integer num, CJRMyBillDetails cJRMyBillDetails, CJRMyBillDataError cJRMyBillDataError) {
        this.statusCode = num;
        this.billDetails = cJRMyBillDetails;
        this.error = cJRMyBillDataError;
    }
}
