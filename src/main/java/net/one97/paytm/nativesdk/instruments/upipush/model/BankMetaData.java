package net.one97.paytm.nativesdk.instruments.upipush.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upipush/model/BankMetaData;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "bankHealth", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/BankHealth;", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/BankHealth;)V", "getBankHealth", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/BankHealth;", "setBankHealth", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankMetaData extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("bankHealth")
    private BankHealth bankHealth;

    public BankMetaData(BankHealth bankHealth) {
        this.bankHealth = bankHealth;
    }

    public static /* synthetic */ BankMetaData copy$default(BankMetaData bankMetaData, BankHealth bankHealth, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bankHealth = bankMetaData.bankHealth;
        }
        return bankMetaData.copy(bankHealth);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BankHealth getBankHealth() {
        return this.bankHealth;
    }

    public final BankMetaData copy(BankHealth bankHealth) {
        return new BankMetaData(bankHealth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BankMetaData) && Intrinsics.areEqual(this.bankHealth, ((BankMetaData) other).bankHealth);
    }

    public final BankHealth getBankHealth() {
        return this.bankHealth;
    }

    public int hashCode() {
        BankHealth bankHealth = this.bankHealth;
        if (bankHealth == null) {
            return 0;
        }
        return bankHealth.hashCode();
    }

    public final void setBankHealth(BankHealth bankHealth) {
        this.bankHealth = bankHealth;
    }

    public String toString() {
        return "BankMetaData(bankHealth=" + this.bankHealth + ")";
    }
}
