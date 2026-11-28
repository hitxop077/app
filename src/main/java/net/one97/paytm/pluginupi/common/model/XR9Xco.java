package net.one97.paytm.pluginupi.common.model;

import java.io.Serializable;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XR9Xco implements Serializable {
    public static final int $stable = 8;
    private final String accRefId;
    private String amount;
    private String comment;
    private String credBlock;
    private String mcc;
    private String payeeAddress;
    private String payeeName;
    private String payerAddress;
    private String txnId;
    private boolean verifiedMerchant;

    public XR9Xco(String accRefId, String amount, String payeeAddress, String payerAddress, String str, String str2, String str3, String credBlock, boolean z10, String str4) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payeeAddress, "payeeAddress");
        Intrinsics.checkNotNullParameter(payerAddress, "payerAddress");
        Intrinsics.checkNotNullParameter(credBlock, "credBlock");
        this.accRefId = accRefId;
        this.amount = amount;
        this.payeeAddress = payeeAddress;
        this.payerAddress = payerAddress;
        this.payeeName = str;
        this.comment = str2;
        this.mcc = str3;
        this.credBlock = credBlock;
        this.verifiedMerchant = z10;
        this.txnId = str4;
    }

    public static /* synthetic */ XR9Xco copy$default(XR9Xco xR9Xco, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z10, String str9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = xR9Xco.accRefId;
        }
        if ((i10 & 2) != 0) {
            str2 = xR9Xco.amount;
        }
        if ((i10 & 4) != 0) {
            str3 = xR9Xco.payeeAddress;
        }
        if ((i10 & 8) != 0) {
            str4 = xR9Xco.payerAddress;
        }
        if ((i10 & 16) != 0) {
            str5 = xR9Xco.payeeName;
        }
        if ((i10 & 32) != 0) {
            str6 = xR9Xco.comment;
        }
        if ((i10 & 64) != 0) {
            str7 = xR9Xco.mcc;
        }
        if ((i10 & 128) != 0) {
            str8 = xR9Xco.credBlock;
        }
        if ((i10 & 256) != 0) {
            z10 = xR9Xco.verifiedMerchant;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str9 = xR9Xco.txnId;
        }
        boolean z11 = z10;
        String str10 = str9;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        return xR9Xco.copy(str, str2, str3, str4, str13, str14, str11, str12, z11, str10);
    }

    public final String component1() {
        return this.accRefId;
    }

    public final String component10() {
        return this.txnId;
    }

    public final String component2() {
        return this.amount;
    }

    public final String component3() {
        return this.payeeAddress;
    }

    public final String component4() {
        return this.payerAddress;
    }

    public final String component5() {
        return this.payeeName;
    }

    public final String component6() {
        return this.comment;
    }

    public final String component7() {
        return this.mcc;
    }

    public final String component8() {
        return this.credBlock;
    }

    public final boolean component9() {
        return this.verifiedMerchant;
    }

    public final XR9Xco copy(String accRefId, String amount, String payeeAddress, String payerAddress, String str, String str2, String str3, String credBlock, boolean z10, String str4) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payeeAddress, "payeeAddress");
        Intrinsics.checkNotNullParameter(payerAddress, "payerAddress");
        Intrinsics.checkNotNullParameter(credBlock, "credBlock");
        return new XR9Xco(accRefId, amount, payeeAddress, payerAddress, str, str2, str3, credBlock, z10, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XR9Xco)) {
            return false;
        }
        XR9Xco xR9Xco = (XR9Xco) obj;
        return Intrinsics.areEqual(this.accRefId, xR9Xco.accRefId) && Intrinsics.areEqual(this.amount, xR9Xco.amount) && Intrinsics.areEqual(this.payeeAddress, xR9Xco.payeeAddress) && Intrinsics.areEqual(this.payerAddress, xR9Xco.payerAddress) && Intrinsics.areEqual(this.payeeName, xR9Xco.payeeName) && Intrinsics.areEqual(this.comment, xR9Xco.comment) && Intrinsics.areEqual(this.mcc, xR9Xco.mcc) && Intrinsics.areEqual(this.credBlock, xR9Xco.credBlock) && this.verifiedMerchant == xR9Xco.verifiedMerchant && Intrinsics.areEqual(this.txnId, xR9Xco.txnId);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getComment() {
        return this.comment;
    }

    public final String getCredBlock() {
        return this.credBlock;
    }

    public final String getMcc() {
        return this.mcc;
    }

    public final String getPayeeAddress() {
        return this.payeeAddress;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    public final String getPayerAddress() {
        return this.payerAddress;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final boolean getVerifiedMerchant() {
        return this.verifiedMerchant;
    }

    public int hashCode() {
        int iHashCode = ((((((this.accRefId.hashCode() * 31) + this.amount.hashCode()) * 31) + this.payeeAddress.hashCode()) * 31) + this.payerAddress.hashCode()) * 31;
        String str = this.payeeName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.comment;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mcc;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.credBlock.hashCode()) * 31) + Boolean.hashCode(this.verifiedMerchant)) * 31;
        String str4 = this.txnId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amount = str;
    }

    public final void setComment(String str) {
        this.comment = str;
    }

    public final void setCredBlock(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.credBlock = str;
    }

    public final void setMcc(String str) {
        this.mcc = str;
    }

    public final void setPayeeAddress(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payeeAddress = str;
    }

    public final void setPayeeName(String str) {
        this.payeeName = str;
    }

    public final void setPayerAddress(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payerAddress = str;
    }

    public final void setTxnId(String str) {
        this.txnId = str;
    }

    public final void setVerifiedMerchant(boolean z10) {
        this.verifiedMerchant = z10;
    }

    public String toString() {
        return "UpiPluginOpenMpinMetadata(accRefId=" + this.accRefId + ", amount=" + this.amount + ", payeeAddress=" + this.payeeAddress + ", payerAddress=" + this.payerAddress + ", payeeName=" + this.payeeName + ", comment=" + this.comment + ", mcc=" + this.mcc + ", credBlock=" + this.credBlock + ", verifiedMerchant=" + this.verifiedMerchant + ", txnId=" + this.txnId + ")";
    }

    public /* synthetic */ XR9Xco(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z10, String str9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, (i10 & 256) != 0 ? false : z10, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9);
    }
}
