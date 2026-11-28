package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytmbank.walletnew.PRSqf, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/paytmbank/walletnew/PRSqf;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "", "availableForPayment", "onHold", "totalBalance", "<init>", "(DDD)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, p497q7.SFMiYa.DEBIT_BANK, "()D", "setAvailableForPayment", "(D)V", "b", "setOnHold", "c", "setTotalBalance", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BalanceBreakupModel extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("availableForPayment")
    private double availableForPayment;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("onHold")
    private double onHold;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("totalBalance")
    private double totalBalance;

    public BalanceBreakupModel(double d10, double d11, double d12) {
        this.availableForPayment = d10;
        this.onHold = d11;
        this.totalBalance = d12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getAvailableForPayment() {
        return this.availableForPayment;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final double getOnHold() {
        return this.onHold;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final double getTotalBalance() {
        return this.totalBalance;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BalanceBreakupModel)) {
            return false;
        }
        BalanceBreakupModel balanceBreakupModel = (BalanceBreakupModel) other;
        return Double.compare(this.availableForPayment, balanceBreakupModel.availableForPayment) == 0 && Double.compare(this.onHold, balanceBreakupModel.onHold) == 0 && Double.compare(this.totalBalance, balanceBreakupModel.totalBalance) == 0;
    }

    public int hashCode() {
        return (((Double.hashCode(this.availableForPayment) * 31) + Double.hashCode(this.onHold)) * 31) + Double.hashCode(this.totalBalance);
    }

    public String toString() {
        return "BalanceBreakupModel(availableForPayment=" + this.availableForPayment + ", onHold=" + this.onHold + ", totalBalance=" + this.totalBalance + ")";
    }
}
