package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J!\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/BankMetaDataV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "bankHealth", "Lnet/one97/paytm/scanner/models/singleapi/BankHealthV2;", SDKConstants.KEY_PER_TXN_LIMIT, "", "<init>", "(Lnet/one97/paytm/scanner/models/singleapi/BankHealthV2;Ljava/lang/String;)V", "getBankHealth", "()Lnet/one97/paytm/scanner/models/singleapi/BankHealthV2;", "setBankHealth", "(Lnet/one97/paytm/scanner/models/singleapi/BankHealthV2;)V", "getPerTxnLimit", "()Ljava/lang/String;", "setPerTxnLimit", "(Ljava/lang/String;)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankMetaDataV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("bankHealth")
    private BankHealthV2 bankHealth;

    @SerializedName(SDKConstants.KEY_PER_TXN_LIMIT)
    private String perTxnLimit;

    public BankMetaDataV2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ BankMetaDataV2 copy$default(BankMetaDataV2 bankMetaDataV2, BankHealthV2 bankHealthV2, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bankHealthV2 = bankMetaDataV2.bankHealth;
        }
        if ((i10 & 2) != 0) {
            str = bankMetaDataV2.perTxnLimit;
        }
        return bankMetaDataV2.copy(bankHealthV2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BankHealthV2 getBankHealth() {
        return this.bankHealth;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPerTxnLimit() {
        return this.perTxnLimit;
    }

    public final BankMetaDataV2 copy(BankHealthV2 bankHealth, String perTxnLimit) {
        return new BankMetaDataV2(bankHealth, perTxnLimit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankMetaDataV2)) {
            return false;
        }
        BankMetaDataV2 bankMetaDataV2 = (BankMetaDataV2) other;
        return Intrinsics.areEqual(this.bankHealth, bankMetaDataV2.bankHealth) && Intrinsics.areEqual(this.perTxnLimit, bankMetaDataV2.perTxnLimit);
    }

    public final BankHealthV2 getBankHealth() {
        return this.bankHealth;
    }

    public final String getPerTxnLimit() {
        return this.perTxnLimit;
    }

    public int hashCode() {
        BankHealthV2 bankHealthV2 = this.bankHealth;
        int iHashCode = (bankHealthV2 == null ? 0 : bankHealthV2.hashCode()) * 31;
        String str = this.perTxnLimit;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final void setBankHealth(BankHealthV2 bankHealthV2) {
        this.bankHealth = bankHealthV2;
    }

    public final void setPerTxnLimit(String str) {
        this.perTxnLimit = str;
    }

    public String toString() {
        return "BankMetaDataV2(bankHealth=" + this.bankHealth + ", perTxnLimit=" + this.perTxnLimit + ")";
    }

    public /* synthetic */ BankMetaDataV2(BankHealthV2 bankHealthV2, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bankHealthV2, (i10 & 2) != 0 ? null : str);
    }

    public BankMetaDataV2(BankHealthV2 bankHealthV2, String str) {
        this.bankHealth = bankHealthV2;
        this.perTxnLimit = str;
    }
}
