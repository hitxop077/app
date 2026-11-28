package Ej;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: renamed from: Ej.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"LEj/LNd998w;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "totalBal", PayUtility.AVAILABLE_BALANCE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)LEj/LNd998w;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTotalBal", "setTotalBal", "(Ljava/lang/String;)V", "getAvailableBalance", "setAvailableBalance", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginCheckBalanceModel extends SFMiYa {
    public static final int $stable = 8;

    @SerializedName(PayUtility.AVAILABLE_BALANCE)
    private String availableBalance;

    @SerializedName("totalBalance")
    private String totalBal;

    public UpiPluginCheckBalanceModel(String str, String str2) {
        this.totalBal = str;
        this.availableBalance = str2;
    }

    public static /* synthetic */ UpiPluginCheckBalanceModel copy$default(UpiPluginCheckBalanceModel upiPluginCheckBalanceModel, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginCheckBalanceModel.totalBal;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPluginCheckBalanceModel.availableBalance;
        }
        return upiPluginCheckBalanceModel.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTotalBal() {
        return this.totalBal;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAvailableBalance() {
        return this.availableBalance;
    }

    public final UpiPluginCheckBalanceModel copy(String totalBal, String availableBalance) {
        return new UpiPluginCheckBalanceModel(totalBal, availableBalance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginCheckBalanceModel)) {
            return false;
        }
        UpiPluginCheckBalanceModel upiPluginCheckBalanceModel = (UpiPluginCheckBalanceModel) other;
        return Intrinsics.areEqual(this.totalBal, upiPluginCheckBalanceModel.totalBal) && Intrinsics.areEqual(this.availableBalance, upiPluginCheckBalanceModel.availableBalance);
    }

    public final String getAvailableBalance() {
        return this.availableBalance;
    }

    public final String getTotalBal() {
        return this.totalBal;
    }

    public int hashCode() {
        String str = this.totalBal;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.availableBalance;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setAvailableBalance(String str) {
        this.availableBalance = str;
    }

    public final void setTotalBal(String str) {
        this.totalBal = str;
    }

    public String toString() {
        return "UpiPluginCheckBalanceModel(totalBal=" + this.totalBal + ", availableBalance=" + this.availableBalance + ")";
    }
}
