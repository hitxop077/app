package com.paytmbank.ppssdk.model;

import M8.EY5bX;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\rHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008b\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u00104\u001a\u000205J\u0013\u00106\u001a\u00020\r2\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u000205HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001J\u0016\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u000205R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010%R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0012\"\u0004\b'\u0010\u0014¨\u0006@"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSShareReceipt;", "Landroid/os/Parcelable;", "senderName", "", "senderMobile", "senderLogoURL", "senderInstrumentDesc", "senderBankName", "senderBankAcc", "senderIfsc", "senderVpa", "receiverInstrumentDesc", "isSelfTransfer", "", "receiverMobile", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getSenderName", "()Ljava/lang/String;", "setSenderName", "(Ljava/lang/String;)V", "getSenderMobile", "setSenderMobile", "getSenderLogoURL", "setSenderLogoURL", "getSenderInstrumentDesc", "setSenderInstrumentDesc", "getSenderBankName", "setSenderBankName", "getSenderBankAcc", "setSenderBankAcc", "getSenderIfsc", "setSenderIfsc", "getSenderVpa", "setSenderVpa", "getReceiverInstrumentDesc", "setReceiverInstrumentDesc", "()Z", "getReceiverMobile", "setReceiverMobile", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankPPSShareReceipt implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BankPPSShareReceipt> CREATOR = new EY5bX();
    private final boolean isSelfTransfer;
    private String receiverInstrumentDesc;
    private String receiverMobile;
    private String senderBankAcc;
    private String senderBankName;
    private String senderIfsc;
    private String senderInstrumentDesc;
    private String senderLogoURL;
    private String senderMobile;
    private String senderName;
    private String senderVpa;

    public BankPPSShareReceipt(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, String str10) {
        this.senderName = str;
        this.senderMobile = str2;
        this.senderLogoURL = str3;
        this.senderInstrumentDesc = str4;
        this.senderBankName = str5;
        this.senderBankAcc = str6;
        this.senderIfsc = str7;
        this.senderVpa = str8;
        this.receiverInstrumentDesc = str9;
        this.isSelfTransfer = z10;
        this.receiverMobile = str10;
    }

    public static /* synthetic */ BankPPSShareReceipt copy$default(BankPPSShareReceipt bankPPSShareReceipt, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, String str10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankPPSShareReceipt.senderName;
        }
        if ((i10 & 2) != 0) {
            str2 = bankPPSShareReceipt.senderMobile;
        }
        if ((i10 & 4) != 0) {
            str3 = bankPPSShareReceipt.senderLogoURL;
        }
        if ((i10 & 8) != 0) {
            str4 = bankPPSShareReceipt.senderInstrumentDesc;
        }
        if ((i10 & 16) != 0) {
            str5 = bankPPSShareReceipt.senderBankName;
        }
        if ((i10 & 32) != 0) {
            str6 = bankPPSShareReceipt.senderBankAcc;
        }
        if ((i10 & 64) != 0) {
            str7 = bankPPSShareReceipt.senderIfsc;
        }
        if ((i10 & 128) != 0) {
            str8 = bankPPSShareReceipt.senderVpa;
        }
        if ((i10 & 256) != 0) {
            str9 = bankPPSShareReceipt.receiverInstrumentDesc;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            z10 = bankPPSShareReceipt.isSelfTransfer;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str10 = bankPPSShareReceipt.receiverMobile;
        }
        boolean z11 = z10;
        String str11 = str10;
        String str12 = str8;
        String str13 = str9;
        String str14 = str6;
        String str15 = str7;
        String str16 = str5;
        String str17 = str3;
        return bankPPSShareReceipt.copy(str, str2, str17, str4, str16, str14, str15, str12, str13, z11, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSenderName() {
        return this.senderName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsSelfTransfer() {
        return this.isSelfTransfer;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getReceiverMobile() {
        return this.receiverMobile;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSenderMobile() {
        return this.senderMobile;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSenderLogoURL() {
        return this.senderLogoURL;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSenderInstrumentDesc() {
        return this.senderInstrumentDesc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSenderBankName() {
        return this.senderBankName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSenderBankAcc() {
        return this.senderBankAcc;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSenderIfsc() {
        return this.senderIfsc;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSenderVpa() {
        return this.senderVpa;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getReceiverInstrumentDesc() {
        return this.receiverInstrumentDesc;
    }

    public final BankPPSShareReceipt copy(String senderName, String senderMobile, String senderLogoURL, String senderInstrumentDesc, String senderBankName, String senderBankAcc, String senderIfsc, String senderVpa, String receiverInstrumentDesc, boolean isSelfTransfer, String receiverMobile) {
        return new BankPPSShareReceipt(senderName, senderMobile, senderLogoURL, senderInstrumentDesc, senderBankName, senderBankAcc, senderIfsc, senderVpa, receiverInstrumentDesc, isSelfTransfer, receiverMobile);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankPPSShareReceipt)) {
            return false;
        }
        BankPPSShareReceipt bankPPSShareReceipt = (BankPPSShareReceipt) other;
        return Intrinsics.areEqual(this.senderName, bankPPSShareReceipt.senderName) && Intrinsics.areEqual(this.senderMobile, bankPPSShareReceipt.senderMobile) && Intrinsics.areEqual(this.senderLogoURL, bankPPSShareReceipt.senderLogoURL) && Intrinsics.areEqual(this.senderInstrumentDesc, bankPPSShareReceipt.senderInstrumentDesc) && Intrinsics.areEqual(this.senderBankName, bankPPSShareReceipt.senderBankName) && Intrinsics.areEqual(this.senderBankAcc, bankPPSShareReceipt.senderBankAcc) && Intrinsics.areEqual(this.senderIfsc, bankPPSShareReceipt.senderIfsc) && Intrinsics.areEqual(this.senderVpa, bankPPSShareReceipt.senderVpa) && Intrinsics.areEqual(this.receiverInstrumentDesc, bankPPSShareReceipt.receiverInstrumentDesc) && this.isSelfTransfer == bankPPSShareReceipt.isSelfTransfer && Intrinsics.areEqual(this.receiverMobile, bankPPSShareReceipt.receiverMobile);
    }

    public final String getReceiverInstrumentDesc() {
        return this.receiverInstrumentDesc;
    }

    public final String getReceiverMobile() {
        return this.receiverMobile;
    }

    public final String getSenderBankAcc() {
        return this.senderBankAcc;
    }

    public final String getSenderBankName() {
        return this.senderBankName;
    }

    public final String getSenderIfsc() {
        return this.senderIfsc;
    }

    public final String getSenderInstrumentDesc() {
        return this.senderInstrumentDesc;
    }

    public final String getSenderLogoURL() {
        return this.senderLogoURL;
    }

    public final String getSenderMobile() {
        return this.senderMobile;
    }

    public final String getSenderName() {
        return this.senderName;
    }

    public final String getSenderVpa() {
        return this.senderVpa;
    }

    public int hashCode() {
        String str = this.senderName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.senderMobile;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.senderLogoURL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.senderInstrumentDesc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.senderBankName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.senderBankAcc;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.senderIfsc;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.senderVpa;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.receiverInstrumentDesc;
        int iHashCode9 = (Boolean.hashCode(this.isSelfTransfer) + ((iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31)) * 31;
        String str10 = this.receiverMobile;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public final boolean isSelfTransfer() {
        return this.isSelfTransfer;
    }

    public final void setReceiverInstrumentDesc(String str) {
        this.receiverInstrumentDesc = str;
    }

    public final void setReceiverMobile(String str) {
        this.receiverMobile = str;
    }

    public final void setSenderBankAcc(String str) {
        this.senderBankAcc = str;
    }

    public final void setSenderBankName(String str) {
        this.senderBankName = str;
    }

    public final void setSenderIfsc(String str) {
        this.senderIfsc = str;
    }

    public final void setSenderInstrumentDesc(String str) {
        this.senderInstrumentDesc = str;
    }

    public final void setSenderLogoURL(String str) {
        this.senderLogoURL = str;
    }

    public final void setSenderMobile(String str) {
        this.senderMobile = str;
    }

    public final void setSenderName(String str) {
        this.senderName = str;
    }

    public final void setSenderVpa(String str) {
        this.senderVpa = str;
    }

    public String toString() {
        return "BankPPSShareReceipt(senderName=" + this.senderName + ", senderMobile=" + this.senderMobile + ", senderLogoURL=" + this.senderLogoURL + ", senderInstrumentDesc=" + this.senderInstrumentDesc + ", senderBankName=" + this.senderBankName + ", senderBankAcc=" + this.senderBankAcc + ", senderIfsc=" + this.senderIfsc + ", senderVpa=" + this.senderVpa + ", receiverInstrumentDesc=" + this.receiverInstrumentDesc + ", isSelfTransfer=" + this.isSelfTransfer + ", receiverMobile=" + this.receiverMobile + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.senderName);
        dest.writeString(this.senderMobile);
        dest.writeString(this.senderLogoURL);
        dest.writeString(this.senderInstrumentDesc);
        dest.writeString(this.senderBankName);
        dest.writeString(this.senderBankAcc);
        dest.writeString(this.senderIfsc);
        dest.writeString(this.senderVpa);
        dest.writeString(this.receiverInstrumentDesc);
        dest.writeInt(this.isSelfTransfer ? 1 : 0);
        dest.writeString(this.receiverMobile);
    }

    public /* synthetic */ BankPPSShareReceipt(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, String str10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z10, str10);
    }
}
