package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class HicDZW extends IJRPaytmDataModel {

    @AAnYcst("lastRenewalStatus")
    private String lastRenewalStatus;

    @AAnYcst("lastRenewaldate")
    private String lastRenewaldate;

    @AAnYcst("totalRenewalOrders")
    private String totalRenewalOrders;

    @AAnYcst("totalSuccessfulRenewalAmount")
    private String totalSuccessfulRenewalAmount;

    @AAnYcst("totalSuccessfulRenewalOrders")
    private String totalSuccessfulRenewalOrders;

    public HicDZW() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ HicDZW copy$default(HicDZW hicDZW, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hicDZW.totalSuccessfulRenewalAmount;
        }
        if ((i10 & 2) != 0) {
            str2 = hicDZW.lastRenewalStatus;
        }
        if ((i10 & 4) != 0) {
            str3 = hicDZW.totalSuccessfulRenewalOrders;
        }
        if ((i10 & 8) != 0) {
            str4 = hicDZW.lastRenewaldate;
        }
        if ((i10 & 16) != 0) {
            str5 = hicDZW.totalRenewalOrders;
        }
        String str6 = str5;
        String str7 = str3;
        return hicDZW.copy(str, str2, str7, str4, str6);
    }

    public final String component1() {
        return this.totalSuccessfulRenewalAmount;
    }

    public final String component2() {
        return this.lastRenewalStatus;
    }

    public final String component3() {
        return this.totalSuccessfulRenewalOrders;
    }

    public final String component4() {
        return this.lastRenewaldate;
    }

    public final String component5() {
        return this.totalRenewalOrders;
    }

    public final HicDZW copy(String str, String str2, String str3, String str4, String str5) {
        return new HicDZW(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return Intrinsics.areEqual(this.totalSuccessfulRenewalAmount, hicDZW.totalSuccessfulRenewalAmount) && Intrinsics.areEqual(this.lastRenewalStatus, hicDZW.lastRenewalStatus) && Intrinsics.areEqual(this.totalSuccessfulRenewalOrders, hicDZW.totalSuccessfulRenewalOrders) && Intrinsics.areEqual(this.lastRenewaldate, hicDZW.lastRenewaldate) && Intrinsics.areEqual(this.totalRenewalOrders, hicDZW.totalRenewalOrders);
    }

    public final String getLastRenewalStatus() {
        return this.lastRenewalStatus;
    }

    public final String getLastRenewaldate() {
        return this.lastRenewaldate;
    }

    public final String getTotalRenewalOrders() {
        return this.totalRenewalOrders;
    }

    public final String getTotalSuccessfulRenewalAmount() {
        return this.totalSuccessfulRenewalAmount;
    }

    public final String getTotalSuccessfulRenewalOrders() {
        return this.totalSuccessfulRenewalOrders;
    }

    public int hashCode() {
        String str = this.totalSuccessfulRenewalAmount;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.lastRenewalStatus;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.totalSuccessfulRenewalOrders;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.lastRenewaldate;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.totalRenewalOrders;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setLastRenewalStatus(String str) {
        this.lastRenewalStatus = str;
    }

    public final void setLastRenewaldate(String str) {
        this.lastRenewaldate = str;
    }

    public final void setTotalRenewalOrders(String str) {
        this.totalRenewalOrders = str;
    }

    public final void setTotalSuccessfulRenewalAmount(String str) {
        this.totalSuccessfulRenewalAmount = str;
    }

    public final void setTotalSuccessfulRenewalOrders(String str) {
        this.totalSuccessfulRenewalOrders = str;
    }

    public String toString() {
        return "ActiveSubscriptionsHistoryDetails(totalSuccessfulRenewalAmount=" + this.totalSuccessfulRenewalAmount + ", lastRenewalStatus=" + this.lastRenewalStatus + ", totalSuccessfulRenewalOrders=" + this.totalSuccessfulRenewalOrders + ", lastRenewaldate=" + this.lastRenewaldate + ", totalRenewalOrders=" + this.totalRenewalOrders + ")";
    }

    public /* synthetic */ HicDZW(String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
    }

    public HicDZW(String str, String str2, String str3, String str4, String str5) {
        this.totalSuccessfulRenewalAmount = str;
        this.lastRenewalStatus = str2;
        this.totalSuccessfulRenewalOrders = str3;
        this.lastRenewaldate = str4;
        this.totalRenewalOrders = str5;
    }
}
