package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ4\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010!¨\u0006$"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/MY3jR;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "", SFConstants.UPI_LITE_BALANCE, "", "balanceType", "balanceNarration", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getBalance", "setBalance", "(Ljava/lang/Double;)V", "Ljava/lang/String;", "getBalanceType", "setBalanceType", "(Ljava/lang/String;)V", "getBalanceNarration", "setBalanceNarration", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BalanceDetails extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable {
    public static final int $stable = 8;

    @SerializedName(SFConstants.UPI_LITE_BALANCE)
    private Double balance;

    @SerializedName(alternate = {"text"}, value = "balanceNarration")
    private String balanceNarration;

    @SerializedName("balanceType")
    private String balanceType;

    public BalanceDetails() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ BalanceDetails copy$default(BalanceDetails balanceDetails, Double d10, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = balanceDetails.balance;
        }
        if ((i10 & 2) != 0) {
            str = balanceDetails.balanceType;
        }
        if ((i10 & 4) != 0) {
            str2 = balanceDetails.balanceNarration;
        }
        return balanceDetails.copy(d10, str, str2);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBalanceType() {
        return this.balanceType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBalanceNarration() {
        return this.balanceNarration;
    }

    public final BalanceDetails copy(Double balance, String balanceType, String balanceNarration) {
        return new BalanceDetails(balance, balanceType, balanceNarration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BalanceDetails)) {
            return false;
        }
        BalanceDetails balanceDetails = (BalanceDetails) other;
        return Intrinsics.areEqual((Object) this.balance, (Object) balanceDetails.balance) && Intrinsics.areEqual(this.balanceType, balanceDetails.balanceType) && Intrinsics.areEqual(this.balanceNarration, balanceDetails.balanceNarration);
    }

    public final Double getBalance() {
        return this.balance;
    }

    public final String getBalanceNarration() {
        return this.balanceNarration;
    }

    public final String getBalanceType() {
        return this.balanceType;
    }

    public int hashCode() {
        Double d10 = this.balance;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        String str = this.balanceType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.balanceNarration;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setBalance(Double d10) {
        this.balance = d10;
    }

    public final void setBalanceNarration(String str) {
        this.balanceNarration = str;
    }

    public final void setBalanceType(String str) {
        this.balanceType = str;
    }

    public String toString() {
        return "BalanceDetails(balance=" + this.balance + ", balanceType=" + this.balanceType + ", balanceNarration=" + this.balanceNarration + ")";
    }

    public /* synthetic */ BalanceDetails(Double d10, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2);
    }

    public BalanceDetails(Double d10, String str, String str2) {
        this.balance = d10;
        this.balanceType = str;
        this.balanceNarration = str2;
    }
}
