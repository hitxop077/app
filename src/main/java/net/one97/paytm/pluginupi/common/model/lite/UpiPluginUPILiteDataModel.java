package net.one97.paytm.pluginupi.common.model.lite;

import Mj.UpiSinglePspBankAccount;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001BÓ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b#\u0010 J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\"R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b-\u0010\"R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b/\u0010\"R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b1\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010*\u001a\u0004\b3\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b5\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010*\u001a\u0004\b7\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u0010*\u001a\u0004\b9\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u0010*\u001a\u0004\b;\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u0010*\u001a\u0004\b=\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b>\u0010*\u001a\u0004\b?\u0010\"R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bD\u0010*\u001a\u0004\bE\u0010\"R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bF\u0010*\u001a\u0004\bG\u0010\"R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bH\u0010*\u001a\u0004\bI\u0010\"R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bJ\u0010*\u001a\u0004\bK\u0010\"R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O¨\u0006P"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/lite/UpiPluginUPILiteDataModel;", "Landroid/os/Parcelable;", "", HicDZW.KEY_ACC_REF_ID, "txnId", "amount", "mpin", "bioAuthCred", "arqc", "payeePayerVPA", "topUpType", PayUtility.LRN, "name", "logo", "LMj/AXWzg4r;", "defaultBank", "senderMobile", "recieverMobile", "logoUrl", "subtitle", "", "balanceBeforeARQC", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LMj/AXWzg4r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "eszJ2B0a", "vo5p9AUA", "mTWLV", "gmzPK", "aXYSYCVY", "zYD7SXW6", "rjljd6i", "xINpNt2d", "ivfTYNl", "fdmP9GD", "eLbhX59K", "vskcqLTQ", "qLLw0g", "pz7TsV", "yxejkub", "dNE3s", "oZ7qYn", "i2VlO", "zPJpxWz", "zigsCJW", "getLogo", "ca3iT", "LMj/AXWzg4r;", "osx7Pl0E", "()LMj/AXWzg4r;", "bBHqyf", "uTIfLNK0", "xnFvJEz", "q1ORKN", "cOkM2", "dUI84", "sRtu3PUY", "uYRSwDm", "ytgMq", "Ljava/lang/Double;", "zDWsfFRp", "()Ljava/lang/Double;", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginUPILiteDataModel implements Parcelable {
    public static final Parcelable.Creator<UpiPluginUPILiteDataModel> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata and from toString */
    public final String senderMobile;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata and from toString */
    public final String logoUrl;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public final UpiSinglePspBankAccount defaultBank;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public final String lrn;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public final String arqc;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final String amount;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String accRefId;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public final String topUpType;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata and from toString */
    public final String subtitle;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String txnId;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public final String payeePayerVPA;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final String bioAuthCred;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata and from toString */
    public final String recieverMobile;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata and from toString */
    public final Double balanceBeforeARQC;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final String mpin;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public final String logo;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final UpiPluginUPILiteDataModel[] newArray(int i10) {
            return new UpiPluginUPILiteDataModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final UpiPluginUPILiteDataModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UpiPluginUPILiteDataModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (UpiSinglePspBankAccount) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()));
        }
    }

    public UpiPluginUPILiteDataModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, UpiSinglePspBankAccount upiSinglePspBankAccount, String str12, String str13, String str14, String str15, Double d10) {
        this.accRefId = str;
        this.txnId = str2;
        this.amount = str3;
        this.mpin = str4;
        this.bioAuthCred = str5;
        this.arqc = str6;
        this.payeePayerVPA = str7;
        this.topUpType = str8;
        this.lrn = str9;
        this.name = str10;
        this.logo = str11;
        this.defaultBank = upiSinglePspBankAccount;
        this.senderMobile = str12;
        this.recieverMobile = str13;
        this.logoUrl = str14;
        this.subtitle = str15;
        this.balanceBeforeARQC = d10;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getArqc() {
        return this.arqc;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginUPILiteDataModel)) {
            return false;
        }
        UpiPluginUPILiteDataModel upiPluginUPILiteDataModel = (UpiPluginUPILiteDataModel) other;
        return Intrinsics.areEqual(this.accRefId, upiPluginUPILiteDataModel.accRefId) && Intrinsics.areEqual(this.txnId, upiPluginUPILiteDataModel.txnId) && Intrinsics.areEqual(this.amount, upiPluginUPILiteDataModel.amount) && Intrinsics.areEqual(this.mpin, upiPluginUPILiteDataModel.mpin) && Intrinsics.areEqual(this.bioAuthCred, upiPluginUPILiteDataModel.bioAuthCred) && Intrinsics.areEqual(this.arqc, upiPluginUPILiteDataModel.arqc) && Intrinsics.areEqual(this.payeePayerVPA, upiPluginUPILiteDataModel.payeePayerVPA) && Intrinsics.areEqual(this.topUpType, upiPluginUPILiteDataModel.topUpType) && Intrinsics.areEqual(this.lrn, upiPluginUPILiteDataModel.lrn) && Intrinsics.areEqual(this.name, upiPluginUPILiteDataModel.name) && Intrinsics.areEqual(this.logo, upiPluginUPILiteDataModel.logo) && Intrinsics.areEqual(this.defaultBank, upiPluginUPILiteDataModel.defaultBank) && Intrinsics.areEqual(this.senderMobile, upiPluginUPILiteDataModel.senderMobile) && Intrinsics.areEqual(this.recieverMobile, upiPluginUPILiteDataModel.recieverMobile) && Intrinsics.areEqual(this.logoUrl, upiPluginUPILiteDataModel.logoUrl) && Intrinsics.areEqual(this.subtitle, upiPluginUPILiteDataModel.subtitle) && Intrinsics.areEqual((Object) this.balanceBeforeARQC, (Object) upiPluginUPILiteDataModel.balanceBeforeARQC);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    public int hashCode() {
        String str = this.accRefId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.txnId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.amount;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mpin;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bioAuthCred;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.arqc;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.payeePayerVPA;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.topUpType;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.lrn;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.name;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.logo;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.defaultBank;
        int iHashCode12 = (iHashCode11 + (upiSinglePspBankAccount == null ? 0 : upiSinglePspBankAccount.hashCode())) * 31;
        String str12 = this.senderMobile;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.recieverMobile;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.logoUrl;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.subtitle;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Double d10 = this.balanceBeforeARQC;
        return iHashCode16 + (d10 != null ? d10.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getBioAuthCred() {
        return this.bioAuthCred;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getLrn() {
        return this.lrn;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final UpiSinglePspBankAccount getDefaultBank() {
        return this.defaultBank;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getRecieverMobile() {
        return this.recieverMobile;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getPayeePayerVPA() {
        return this.payeePayerVPA;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getMpin() {
        return this.mpin;
    }

    public String toString() {
        return "UpiPluginUPILiteDataModel(accRefId=" + this.accRefId + ", txnId=" + this.txnId + ", amount=" + this.amount + ", mpin=" + this.mpin + ", bioAuthCred=" + this.bioAuthCred + ", arqc=" + this.arqc + ", payeePayerVPA=" + this.payeePayerVPA + ", topUpType=" + this.topUpType + ", lrn=" + this.lrn + ", name=" + this.name + ", logo=" + this.logo + ", defaultBank=" + this.defaultBank + ", senderMobile=" + this.senderMobile + ", recieverMobile=" + this.recieverMobile + ", logoUrl=" + this.logoUrl + ", subtitle=" + this.subtitle + ", balanceBeforeARQC=" + this.balanceBeforeARQC + ")";
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getSenderMobile() {
        return this.senderMobile;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.accRefId);
        dest.writeString(this.txnId);
        dest.writeString(this.amount);
        dest.writeString(this.mpin);
        dest.writeString(this.bioAuthCred);
        dest.writeString(this.arqc);
        dest.writeString(this.payeePayerVPA);
        dest.writeString(this.topUpType);
        dest.writeString(this.lrn);
        dest.writeString(this.name);
        dest.writeString(this.logo);
        dest.writeSerializable(this.defaultBank);
        dest.writeString(this.senderMobile);
        dest.writeString(this.recieverMobile);
        dest.writeString(this.logoUrl);
        dest.writeString(this.subtitle);
        Double d10 = this.balanceBeforeARQC;
        if (d10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d10.doubleValue());
        }
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final String getTopUpType() {
        return this.topUpType;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final Double getBalanceBeforeARQC() {
        return this.balanceBeforeARQC;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public /* synthetic */ UpiPluginUPILiteDataModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, UpiSinglePspBankAccount upiSinglePspBankAccount, String str12, String str13, String str14, String str15, Double d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : upiSinglePspBankAccount, (i10 & 4096) != 0 ? null : str12, (i10 & 8192) != 0 ? null : str13, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str14, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str15, (i10 & 65536) != 0 ? null : d10);
    }
}
