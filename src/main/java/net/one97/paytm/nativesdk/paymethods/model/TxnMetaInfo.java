package net.one97.paytm.nativesdk.paymethods.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ2\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0005\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/TxnMetaInfo;", "Ljava/io/Serializable;", "category", "", "txnType", "isSelfTransfer", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "getTxnType", "setTxnType", "()Ljava/lang/Boolean;", "setSelfTransfer", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lnet/one97/paytm/nativesdk/paymethods/model/TxnMetaInfo;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TxnMetaInfo implements Serializable {
    public static final int $stable = 8;

    @SerializedName("category")
    private String category;

    @SerializedName("isSelfTransfer")
    private Boolean isSelfTransfer;

    @SerializedName("txnType")
    private String txnType;

    public TxnMetaInfo(String str, String str2, Boolean bool) {
        this.category = str;
        this.txnType = str2;
        this.isSelfTransfer = bool;
    }

    public static /* synthetic */ TxnMetaInfo copy$default(TxnMetaInfo txnMetaInfo, String str, String str2, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = txnMetaInfo.category;
        }
        if ((i10 & 2) != 0) {
            str2 = txnMetaInfo.txnType;
        }
        if ((i10 & 4) != 0) {
            bool = txnMetaInfo.isSelfTransfer;
        }
        return txnMetaInfo.copy(str, str2, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTxnType() {
        return this.txnType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsSelfTransfer() {
        return this.isSelfTransfer;
    }

    public final TxnMetaInfo copy(String category, String txnType, Boolean isSelfTransfer) {
        return new TxnMetaInfo(category, txnType, isSelfTransfer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TxnMetaInfo)) {
            return false;
        }
        TxnMetaInfo txnMetaInfo = (TxnMetaInfo) other;
        return Intrinsics.areEqual(this.category, txnMetaInfo.category) && Intrinsics.areEqual(this.txnType, txnMetaInfo.txnType) && Intrinsics.areEqual(this.isSelfTransfer, txnMetaInfo.isSelfTransfer);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getTxnType() {
        return this.txnType;
    }

    public int hashCode() {
        String str = this.category;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.txnType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isSelfTransfer;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isSelfTransfer() {
        return this.isSelfTransfer;
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setSelfTransfer(Boolean bool) {
        this.isSelfTransfer = bool;
    }

    public final void setTxnType(String str) {
        this.txnType = str;
    }

    public String toString() {
        return "TxnMetaInfo(category=" + this.category + ", txnType=" + this.txnType + ", isSelfTransfer=" + this.isSelfTransfer + ")";
    }
}
