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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRMyBillDataError;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "errorTitle", "", AddMoneyConstants.THIRD_PARTY_ERROR, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorTitle", "()Ljava/lang/String;", "getError", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRMyBillDataError extends IJRPaytmDataModel {

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private final String error;

    @SerializedName("error_title")
    private final String errorTitle;

    public CJRMyBillDataError() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CJRMyBillDataError copy$default(CJRMyBillDataError cJRMyBillDataError, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRMyBillDataError.errorTitle;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRMyBillDataError.error;
        }
        return cJRMyBillDataError.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final CJRMyBillDataError copy(String errorTitle, String error) {
        return new CJRMyBillDataError(errorTitle, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRMyBillDataError)) {
            return false;
        }
        CJRMyBillDataError cJRMyBillDataError = (CJRMyBillDataError) other;
        return Intrinsics.areEqual(this.errorTitle, cJRMyBillDataError.errorTitle) && Intrinsics.areEqual(this.error, cJRMyBillDataError.error);
    }

    public final String getError() {
        return this.error;
    }

    public final String getErrorTitle() {
        return this.errorTitle;
    }

    public int hashCode() {
        String str = this.errorTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.error;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CJRMyBillDataError(errorTitle=" + this.errorTitle + ", error=" + this.error + ")";
    }

    public /* synthetic */ CJRMyBillDataError(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public CJRMyBillDataError(String str, String str2) {
        this.errorTitle = str;
        this.error = str2;
    }
}
