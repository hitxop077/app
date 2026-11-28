package net.one97.paytm.pluginupi.setmpin.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b'\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0001CB]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u001a\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u001b\"\u0004\b(\u0010)R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010)R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\"\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u0010)R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\"\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u0010)R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00104\u001a\u0004\b:\u00106\"\u0004\b;\u00108R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010\"\u001a\u0004\b=\u0010\u001b\"\u0004\b>\u0010)R\"\u0010\r\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00104\u001a\u0004\b@\u00106\"\u0004\bA\u00108¨\u0006D"}, d2 = {"Lnet/one97/paytm/pluginupi/setmpin/model/UpiPluginAOTPSupportDataModel;", "Landroid/os/Parcelable;", "", "format", "aadhaarDigits", "subType", "aadhaarTimeStamp", "aotpRequestId", "setPinRequestId", "", "isResendBankOTP", "isResendAadhaarOTP", "vpa", "isRememberOldPinFlow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Z)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "zDWsfFRp", "vo5p9AUA", "eszJ2B0a", "gmzPK", "osx7Pl0E", "mTWLV", "(Ljava/lang/String;)V", "zYD7SXW6", "aXYSYCVY", "qLLw0g", "xINpNt2d", "eLbhX59K", "q1ORKN", "fdmP9GD", "ivfTYNl", "yxejkub", "vskcqLTQ", "Z", "zPJpxWz", "()Z", "uYRSwDm", "(Z)V", "pz7TsV", "rjljd6i", "uTIfLNK0", "dNE3s", "dUI84", "setVpa", "i2VlO", "oZ7qYn", "setRememberOldPinFlow", "CREATOR", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginAOTPSupportDataModel implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zigsCJW = 8;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public String vpa;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public String setPinRequestId;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String subType;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public boolean isRememberOldPinFlow;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String format;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public boolean isResendAadhaarOTP;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String aadhaarDigits;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public boolean isResendBankOTP;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public String aotpRequestId;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public String aadhaarTimeStamp;

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.setmpin.model.UpiPluginAOTPSupportDataModel$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public UpiPluginAOTPSupportDataModel[] newArray(int i10) {
            return new UpiPluginAOTPSupportDataModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public UpiPluginAOTPSupportDataModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UpiPluginAOTPSupportDataModel(parcel);
        }

        public Companion() {
        }
    }

    public UpiPluginAOTPSupportDataModel(String format, String aadhaarDigits, String subType, String aadhaarTimeStamp, String aotpRequestId, String setPinRequestId, boolean z10, boolean z11, String vpa, boolean z12) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(aadhaarDigits, "aadhaarDigits");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(aadhaarTimeStamp, "aadhaarTimeStamp");
        Intrinsics.checkNotNullParameter(aotpRequestId, "aotpRequestId");
        Intrinsics.checkNotNullParameter(setPinRequestId, "setPinRequestId");
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        this.format = format;
        this.aadhaarDigits = aadhaarDigits;
        this.subType = subType;
        this.aadhaarTimeStamp = aadhaarTimeStamp;
        this.aotpRequestId = aotpRequestId;
        this.setPinRequestId = setPinRequestId;
        this.isResendBankOTP = z10;
        this.isResendAadhaarOTP = z11;
        this.vpa = vpa;
        this.isRememberOldPinFlow = z12;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getAadhaarTimeStamp() {
        return this.aadhaarTimeStamp;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getAotpRequestId() {
        return this.aotpRequestId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginAOTPSupportDataModel)) {
            return false;
        }
        UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel = (UpiPluginAOTPSupportDataModel) other;
        return Intrinsics.areEqual(this.format, upiPluginAOTPSupportDataModel.format) && Intrinsics.areEqual(this.aadhaarDigits, upiPluginAOTPSupportDataModel.aadhaarDigits) && Intrinsics.areEqual(this.subType, upiPluginAOTPSupportDataModel.subType) && Intrinsics.areEqual(this.aadhaarTimeStamp, upiPluginAOTPSupportDataModel.aadhaarTimeStamp) && Intrinsics.areEqual(this.aotpRequestId, upiPluginAOTPSupportDataModel.aotpRequestId) && Intrinsics.areEqual(this.setPinRequestId, upiPluginAOTPSupportDataModel.setPinRequestId) && this.isResendBankOTP == upiPluginAOTPSupportDataModel.isResendBankOTP && this.isResendAadhaarOTP == upiPluginAOTPSupportDataModel.isResendAadhaarOTP && Intrinsics.areEqual(this.vpa, upiPluginAOTPSupportDataModel.vpa) && this.isRememberOldPinFlow == upiPluginAOTPSupportDataModel.isRememberOldPinFlow;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAadhaarDigits() {
        return this.aadhaarDigits;
    }

    public int hashCode() {
        return (((((((((((((((((this.format.hashCode() * 31) + this.aadhaarDigits.hashCode()) * 31) + this.subType.hashCode()) * 31) + this.aadhaarTimeStamp.hashCode()) * 31) + this.aotpRequestId.hashCode()) * 31) + this.setPinRequestId.hashCode()) * 31) + Boolean.hashCode(this.isResendBankOTP)) * 31) + Boolean.hashCode(this.isResendAadhaarOTP)) * 31) + this.vpa.hashCode()) * 31) + Boolean.hashCode(this.isRememberOldPinFlow);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getSetPinRequestId() {
        return this.setPinRequestId;
    }

    public final void mTWLV(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subType = str;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final boolean getIsRememberOldPinFlow() {
        return this.isRememberOldPinFlow;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getSubType() {
        return this.subType;
    }

    public final void q1ORKN(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aotpRequestId = str;
    }

    public final void qLLw0g(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aadhaarTimeStamp = str;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final boolean getIsResendAadhaarOTP() {
        return this.isResendAadhaarOTP;
    }

    public String toString() {
        return "UpiPluginAOTPSupportDataModel(format=" + this.format + ", aadhaarDigits=" + this.aadhaarDigits + ", subType=" + this.subType + ", aadhaarTimeStamp=" + this.aadhaarTimeStamp + ", aotpRequestId=" + this.aotpRequestId + ", setPinRequestId=" + this.setPinRequestId + ", isResendBankOTP=" + this.isResendBankOTP + ", isResendAadhaarOTP=" + this.isResendAadhaarOTP + ", vpa=" + this.vpa + ", isRememberOldPinFlow=" + this.isRememberOldPinFlow + ")";
    }

    public final void uTIfLNK0(boolean z10) {
        this.isResendAadhaarOTP = z10;
    }

    public final void uYRSwDm(boolean z10) {
        this.isResendBankOTP = z10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.format);
        parcel.writeString(this.aadhaarDigits);
        parcel.writeString(this.subType);
        parcel.writeString(this.aadhaarTimeStamp);
        parcel.writeString(this.aotpRequestId);
        parcel.writeString(this.setPinRequestId);
        parcel.writeByte(this.isResendBankOTP ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isResendAadhaarOTP ? (byte) 1 : (byte) 0);
        parcel.writeString(this.vpa);
    }

    public final void yxejkub(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.setPinRequestId = str;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getFormat() {
        return this.format;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final boolean getIsResendBankOTP() {
        return this.isResendBankOTP;
    }

    public /* synthetic */ UpiPluginAOTPSupportDataModel(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, boolean z11, String str7, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? false : z11, str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UpiPluginAOTPSupportDataModel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, lkIInf.eaYmWyULbLg);
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        String str3 = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        String str4 = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        String str5 = string5 == null ? "" : string5;
        String string6 = parcel.readString();
        String str6 = string6 == null ? "" : string6;
        boolean z10 = true;
        if (parcel.readByte() == 0) {
            z10 = false;
        }
        boolean z11 = parcel.readByte() != 0;
        String string7 = parcel.readString();
        this(str, str2, str3, str4, str5, str6, z10, z11, string7 == null ? "" : string7, false, ConstantsKt.MINIMUM_BLOCK_SIZE, null);
    }
}
