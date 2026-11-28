package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JQAVH extends IJRPaytmDataModel {

    @AAnYcst("lastBilledAmount")
    private String lastBilledAmount;

    @AAnYcst("lastSuccessOrderId")
    private String lastSuccessOrderId;

    @AAnYcst("lastSuccessTxnDate")
    private String lastSuccessTxnDate;

    public JQAVH() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ JQAVH copy$default(JQAVH jqavh, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jqavh.lastSuccessOrderId;
        }
        if ((i10 & 2) != 0) {
            str2 = jqavh.lastBilledAmount;
        }
        if ((i10 & 4) != 0) {
            str3 = jqavh.lastSuccessTxnDate;
        }
        return jqavh.copy(str, str2, str3);
    }

    public final String component1() {
        return this.lastSuccessOrderId;
    }

    public final String component2() {
        return this.lastBilledAmount;
    }

    public final String component3() {
        return this.lastSuccessTxnDate;
    }

    public final JQAVH copy(String str, String str2, String str3) {
        return new JQAVH(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        return Intrinsics.areEqual(this.lastSuccessOrderId, jqavh.lastSuccessOrderId) && Intrinsics.areEqual(this.lastBilledAmount, jqavh.lastBilledAmount) && Intrinsics.areEqual(this.lastSuccessTxnDate, jqavh.lastSuccessTxnDate);
    }

    public final String getLastBilledAmount() {
        return this.lastBilledAmount;
    }

    public final String getLastSuccessOrderId() {
        return this.lastSuccessOrderId;
    }

    public final String getLastSuccessTxnDate() {
        return this.lastSuccessTxnDate;
    }

    public int hashCode() {
        String str = this.lastSuccessOrderId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.lastBilledAmount;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.lastSuccessTxnDate;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setLastBilledAmount(String str) {
        this.lastBilledAmount = str;
    }

    public final void setLastSuccessOrderId(String str) {
        this.lastSuccessOrderId = str;
    }

    public final void setLastSuccessTxnDate(String str) {
        this.lastSuccessTxnDate = str;
    }

    public String toString() {
        return "ActiveSubscriptionsPaymentDetails(lastSuccessOrderId=" + this.lastSuccessOrderId + ", lastBilledAmount=" + this.lastBilledAmount + ", lastSuccessTxnDate=" + this.lastSuccessTxnDate + ")";
    }

    public /* synthetic */ JQAVH(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public JQAVH(String str, String str2, String str3) {
        this.lastSuccessOrderId = str;
        this.lastBilledAmount = str2;
        this.lastSuccessTxnDate = str3;
    }
}
