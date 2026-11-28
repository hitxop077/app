package net.one97.paytm.dynamic.module.paytm_money;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/dynamic/module/paytm_money/BankMetaData;", "", SDKConstants.KEY_PER_TXN_LIMIT, "", "bankHealth", "Lnet/one97/paytm/dynamic/module/paytm_money/BankHealth;", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/dynamic/module/paytm_money/BankHealth;)V", "getPerTxnLimit", "()Ljava/lang/String;", "getBankHealth", "()Lnet/one97/paytm/dynamic/module/paytm_money/BankHealth;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankMetaData {
    public static final int $stable = 0;

    @SerializedName("bankHealth")
    private final BankHealth bankHealth;

    @SerializedName(SDKConstants.KEY_PER_TXN_LIMIT)
    private final String perTxnLimit;

    public BankMetaData(String perTxnLimit, BankHealth bankHealth) {
        Intrinsics.checkNotNullParameter(perTxnLimit, "perTxnLimit");
        Intrinsics.checkNotNullParameter(bankHealth, "bankHealth");
        this.perTxnLimit = perTxnLimit;
        this.bankHealth = bankHealth;
    }

    public static /* synthetic */ BankMetaData copy$default(BankMetaData bankMetaData, String str, BankHealth bankHealth, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankMetaData.perTxnLimit;
        }
        if ((i10 & 2) != 0) {
            bankHealth = bankMetaData.bankHealth;
        }
        return bankMetaData.copy(str, bankHealth);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPerTxnLimit() {
        return this.perTxnLimit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BankHealth getBankHealth() {
        return this.bankHealth;
    }

    public final BankMetaData copy(String perTxnLimit, BankHealth bankHealth) {
        Intrinsics.checkNotNullParameter(perTxnLimit, "perTxnLimit");
        Intrinsics.checkNotNullParameter(bankHealth, "bankHealth");
        return new BankMetaData(perTxnLimit, bankHealth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankMetaData)) {
            return false;
        }
        BankMetaData bankMetaData = (BankMetaData) other;
        return Intrinsics.areEqual(this.perTxnLimit, bankMetaData.perTxnLimit) && Intrinsics.areEqual(this.bankHealth, bankMetaData.bankHealth);
    }

    public final BankHealth getBankHealth() {
        return this.bankHealth;
    }

    public final String getPerTxnLimit() {
        return this.perTxnLimit;
    }

    public int hashCode() {
        return (this.perTxnLimit.hashCode() * 31) + this.bankHealth.hashCode();
    }

    public String toString() {
        return "BankMetaData(perTxnLimit=" + this.perTxnLimit + ", bankHealth=" + this.bankHealth + ")";
    }
}
