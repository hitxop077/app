package net.one97.paytm.postpaymentsdk.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b:\b\u0087\b\u0018\u00002\u00020\u0001B·\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\"\u0010\u001fJ\u001a\u0010%\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010!\"\u0004\b*\u0010+R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010(\u001a\u0004\b-\u0010!\"\u0004\b.\u0010+R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010(\u001a\u0004\b0\u0010!\"\u0004\b1\u0010+R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010(\u001a\u0004\b3\u0010!\"\u0004\b4\u0010+R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010(\u001a\u0004\b6\u0010!\"\u0004\b7\u0010+R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010(\u001a\u0004\b9\u0010!\"\u0004\b:\u0010+R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010(\u001a\u0004\b<\u0010!\"\u0004\b=\u0010+R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010(\u001a\u0004\b?\u0010!\"\u0004\b@\u0010+R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010(\u001a\u0004\bB\u0010!\"\u0004\bC\u0010+R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010(\u001a\u0004\bI\u0010!\"\u0004\bJ\u0010+R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010(\u001a\u0004\bL\u0010!\"\u0004\bM\u0010+R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010(\u001a\u0004\bO\u0010!\"\u0004\bP\u0010+R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010(\u001a\u0004\bV\u0010!\"\u0004\bW\u0010+R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bX\u0010R\u001a\u0004\bY\u0010TR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010(\u001a\u0004\b[\u0010!\"\u0004\b\\\u0010+¨\u0006]"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/share/model/ShareReceipt;", "Landroid/os/Parcelable;", "", "senderName", "senderMobile", "senderLogoURL", "senderInstrumentDesc", "senderBankName", "senderBankAcc", "senderIfsc", "senderVpa", "receiverInstrumentDesc", "", "isSelfTransfer", "receiverMobile", "senderInstrumentDescV2", "senderBankLogoURL", "", "senderBankLogoRes", "receiverBankLogoURL", "receiverBankLogoRes", "refNoDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "qLLw0g", "setSenderName", "(Ljava/lang/String;)V", "vo5p9AUA", "zPJpxWz", "setSenderMobile", "gmzPK", "rjljd6i", "setSenderLogoURL", "zYD7SXW6", "dUI84", "setSenderInstrumentDesc", "xINpNt2d", "getSenderBankName", "setSenderBankName", "fdmP9GD", "getSenderBankAcc", "setSenderBankAcc", "vskcqLTQ", "getSenderIfsc", "setSenderIfsc", "pz7TsV", "q1ORKN", "setSenderVpa", "dNE3s", "getReceiverInstrumentDesc", "setReceiverInstrumentDesc", "i2VlO", "Z", "uTIfLNK0", "()Z", "zigsCJW", "eLbhX59K", "setReceiverMobile", "ca3iT", "oZ7qYn", "setSenderInstrumentDescV2", "bBHqyf", "osx7Pl0E", "setSenderBankLogoURL", "xnFvJEz", "Ljava/lang/Integer;", "ivfTYNl", "()Ljava/lang/Integer;", "cOkM2", "aXYSYCVY", "setReceiverBankLogoURL", "sRtu3PUY", "eszJ2B0a", "ytgMq", "zDWsfFRp", "setRefNoDescription", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShareReceipt implements Parcelable {
    public static final Parcelable.Creator<ShareReceipt> CREATOR = new MY3jR();
    public static final int lw3QOa = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata and from toString */
    public String senderBankLogoURL;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata and from toString */
    public String receiverBankLogoURL;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public String senderInstrumentDescV2;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public String receiverInstrumentDesc;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public String senderBankAcc;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String senderLogoURL;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public final boolean isSelfTransfer;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String senderName;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public String senderVpa;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata and from toString */
    public final Integer receiverBankLogoRes;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public String senderMobile;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public String senderIfsc;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public String senderBankName;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata and from toString */
    public final Integer senderBankLogoRes;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata and from toString */
    public String refNoDescription;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public String senderInstrumentDesc;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public String receiverMobile;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final ShareReceipt[] newArray(int i10) {
            return new ShareReceipt[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final ShareReceipt createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShareReceipt(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
        }
    }

    public ShareReceipt(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, String str10, String str11, String str12, Integer num, String str13, Integer num2, String str14) {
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
        this.senderInstrumentDescV2 = str11;
        this.senderBankLogoURL = str12;
        this.senderBankLogoRes = num;
        this.receiverBankLogoURL = str13;
        this.receiverBankLogoRes = num2;
        this.refNoDescription = str14;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getReceiverBankLogoURL() {
        return this.receiverBankLogoURL;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getSenderInstrumentDesc() {
        return this.senderInstrumentDesc;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getReceiverMobile() {
        return this.receiverMobile;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareReceipt)) {
            return false;
        }
        ShareReceipt shareReceipt = (ShareReceipt) other;
        return Intrinsics.areEqual(this.senderName, shareReceipt.senderName) && Intrinsics.areEqual(this.senderMobile, shareReceipt.senderMobile) && Intrinsics.areEqual(this.senderLogoURL, shareReceipt.senderLogoURL) && Intrinsics.areEqual(this.senderInstrumentDesc, shareReceipt.senderInstrumentDesc) && Intrinsics.areEqual(this.senderBankName, shareReceipt.senderBankName) && Intrinsics.areEqual(this.senderBankAcc, shareReceipt.senderBankAcc) && Intrinsics.areEqual(this.senderIfsc, shareReceipt.senderIfsc) && Intrinsics.areEqual(this.senderVpa, shareReceipt.senderVpa) && Intrinsics.areEqual(this.receiverInstrumentDesc, shareReceipt.receiverInstrumentDesc) && this.isSelfTransfer == shareReceipt.isSelfTransfer && Intrinsics.areEqual(this.receiverMobile, shareReceipt.receiverMobile) && Intrinsics.areEqual(this.senderInstrumentDescV2, shareReceipt.senderInstrumentDescV2) && Intrinsics.areEqual(this.senderBankLogoURL, shareReceipt.senderBankLogoURL) && Intrinsics.areEqual(this.senderBankLogoRes, shareReceipt.senderBankLogoRes) && Intrinsics.areEqual(this.receiverBankLogoURL, shareReceipt.receiverBankLogoURL) && Intrinsics.areEqual(this.receiverBankLogoRes, shareReceipt.receiverBankLogoRes) && Intrinsics.areEqual(this.refNoDescription, shareReceipt.refNoDescription);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final Integer getReceiverBankLogoRes() {
        return this.receiverBankLogoRes;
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
        int iHashCode9 = (((iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31) + Boolean.hashCode(this.isSelfTransfer)) * 31;
        String str10 = this.receiverMobile;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.senderInstrumentDescV2;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.senderBankLogoURL;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num = this.senderBankLogoRes;
        int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
        String str13 = this.receiverBankLogoURL;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Integer num2 = this.receiverBankLogoRes;
        int iHashCode15 = (iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str14 = this.refNoDescription;
        return iHashCode15 + (str14 != null ? str14.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final Integer getSenderBankLogoRes() {
        return this.senderBankLogoRes;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getSenderInstrumentDescV2() {
        return this.senderInstrumentDescV2;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getSenderBankLogoURL() {
        return this.senderBankLogoURL;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getSenderVpa() {
        return this.senderVpa;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getSenderName() {
        return this.senderName;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getSenderLogoURL() {
        return this.senderLogoURL;
    }

    public String toString() {
        return "ShareReceipt(senderName=" + this.senderName + ", senderMobile=" + this.senderMobile + ", senderLogoURL=" + this.senderLogoURL + ", senderInstrumentDesc=" + this.senderInstrumentDesc + ", senderBankName=" + this.senderBankName + ", senderBankAcc=" + this.senderBankAcc + ", senderIfsc=" + this.senderIfsc + ", senderVpa=" + this.senderVpa + ", receiverInstrumentDesc=" + this.receiverInstrumentDesc + ", isSelfTransfer=" + this.isSelfTransfer + ", receiverMobile=" + this.receiverMobile + ", senderInstrumentDescV2=" + this.senderInstrumentDescV2 + ", senderBankLogoURL=" + this.senderBankLogoURL + ", senderBankLogoRes=" + this.senderBankLogoRes + ", receiverBankLogoURL=" + this.receiverBankLogoURL + ", receiverBankLogoRes=" + this.receiverBankLogoRes + ", refNoDescription=" + this.refNoDescription + ")";
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final boolean getIsSelfTransfer() {
        return this.isSelfTransfer;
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
        dest.writeString(this.senderInstrumentDescV2);
        dest.writeString(this.senderBankLogoURL);
        Integer num = this.senderBankLogoRes;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.receiverBankLogoURL);
        Integer num2 = this.receiverBankLogoRes;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.refNoDescription);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getRefNoDescription() {
        return this.refNoDescription;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getSenderMobile() {
        return this.senderMobile;
    }
}
