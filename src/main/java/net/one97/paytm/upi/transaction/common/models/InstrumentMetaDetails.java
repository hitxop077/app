package net.one97.paytm.upi.transaction.common.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b>\b\u0007\u0018\u0000 _2\u00020\u00012\u00020\u0002:\u0001`Bë\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001c\u0010\u001dB\u0013\b\u0016\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001c\u0010 J\u001d\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00020#2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020\u000e¢\u0006\u0004\b'\u0010(R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010)\u001a\u0004\b\u0007\u0010+\"\u0004\b3\u0010-R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010.\u001a\u0004\b6\u00100\"\u0004\b7\u00102R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010.\u001a\u0004\b8\u00100\"\u0004\b9\u00102R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010.\u001a\u0004\b:\u00100\"\u0004\b;\u00102R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010.\u001a\u0004\b<\u00100\"\u0004\b=\u00102R$\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010)\u001a\u0004\b\r\u0010+\"\u0004\b>\u0010-R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010D\u001a\u0004\bI\u0010F\"\u0004\bJ\u0010HR$\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010.\u001a\u0004\bK\u00100\"\u0004\bL\u00102R$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010.\u001a\u0004\bM\u00100\"\u0004\bN\u00102R$\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010.\u001a\u0004\bO\u00100\"\u0004\bP\u00102R$\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010.\u001a\u0004\bQ\u00100\"\u0004\bR\u00102R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010.\u001a\u0004\b]\u00100\"\u0004\b^\u00102¨\u0006a"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/InstrumentMetaDetails;", "Landroid/os/Parcelable;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "walletTwoFAEnabled", "", "walletTwoFAMinAmount", SDKConstants.AUTH_PASS_CODE_EXIST, "conFee", SDKConstants.PG_BIO_AUTH_REF, "bioAuthInviteVpa", "bioAuthInviteAccRefID", "bankRefUrl", "isPostpaidUser", "", "circleLimit", "", "limitResetOn", "coolOffExpiryTime", "purposeCode", "umn", "postpaidAccountStatus", "postpaidApiMessage", "Lnet/one97/paytm/upi/transaction/common/models/SFMiYa;", "postpaidEligibilityUiPhase", "", "postpaidUsableLimit", "bin", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/upi/transaction/common/models/SFMiYa;Ljava/lang/Double;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "dest", "flags", "", "writeToParcels", "(Landroid/os/Parcel;I)V", "writeToParcel", "describeContents", "()I", "Ljava/lang/Boolean;", "getWalletTwoFAEnabled", "()Ljava/lang/Boolean;", "setWalletTwoFAEnabled", "(Ljava/lang/Boolean;)V", "Ljava/lang/String;", "getWalletTwoFAMinAmount", "()Ljava/lang/String;", "setWalletTwoFAMinAmount", "(Ljava/lang/String;)V", "setPasscodeExist", "getConFee", "setConFee", "getBioAuthRef", "setBioAuthRef", "getBioAuthInviteVpa", "setBioAuthInviteVpa", "getBioAuthInviteAccRefID", "setBioAuthInviteAccRefID", "getBankRefUrl", "setBankRefUrl", "setPostpaidUser", "Ljava/lang/Integer;", "getCircleLimit", "()Ljava/lang/Integer;", "setCircleLimit", "(Ljava/lang/Integer;)V", "Ljava/lang/Long;", "getLimitResetOn", "()Ljava/lang/Long;", "setLimitResetOn", "(Ljava/lang/Long;)V", "getCoolOffExpiryTime", "setCoolOffExpiryTime", "getPurposeCode", "setPurposeCode", "getUmn", "setUmn", "getPostpaidAccountStatus", "setPostpaidAccountStatus", "getPostpaidApiMessage", "setPostpaidApiMessage", "Lnet/one97/paytm/upi/transaction/common/models/SFMiYa;", "getPostpaidEligibilityUiPhase", "()Lnet/one97/paytm/upi/transaction/common/models/SFMiYa;", "setPostpaidEligibilityUiPhase", "(Lnet/one97/paytm/upi/transaction/common/models/SFMiYa;)V", "Ljava/lang/Double;", "getPostpaidUsableLimit", "()Ljava/lang/Double;", "setPostpaidUsableLimit", "(Ljava/lang/Double;)V", "getBin", "setBin", "Companion", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InstrumentMetaDetails implements Parcelable, IJRDataModel {
    private String bankRefUrl;
    private String bin;
    private String bioAuthInviteAccRefID;
    private String bioAuthInviteVpa;
    private String bioAuthRef;
    private Integer circleLimit;
    private String conFee;
    private Long coolOffExpiryTime;
    private Boolean isPasscodeExist;
    private Boolean isPostpaidUser;
    private Long limitResetOn;
    private String postpaidAccountStatus;
    private String postpaidApiMessage;
    private SFMiYa postpaidEligibilityUiPhase;
    private Double postpaidUsableLimit;
    private String purposeCode;
    private String umn;
    private Boolean walletTwoFAEnabled;
    private String walletTwoFAMinAmount;
    private static final MY3jR Companion = new MY3jR(null);
    public static final Parcelable.Creator<InstrumentMetaDetails> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final InstrumentMetaDetails[] newArray(int i10) {
            return new InstrumentMetaDetails[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final InstrumentMetaDetails createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return InstrumentMetaDetails.Companion.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(InstrumentMetaDetails instrumentMetaDetails, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(instrumentMetaDetails, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            instrumentMetaDetails.writeToParcels(parcel, i10);
        }

        public InstrumentMetaDetails eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InstrumentMetaDetails(parcel);
        }

        public MY3jR() {
        }
    }

    public InstrumentMetaDetails() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getBankRefUrl() {
        return this.bankRefUrl;
    }

    public final String getBin() {
        return this.bin;
    }

    public final String getBioAuthInviteAccRefID() {
        return this.bioAuthInviteAccRefID;
    }

    public final String getBioAuthInviteVpa() {
        return this.bioAuthInviteVpa;
    }

    public final String getBioAuthRef() {
        return this.bioAuthRef;
    }

    public final Integer getCircleLimit() {
        return this.circleLimit;
    }

    public final String getConFee() {
        return this.conFee;
    }

    public final Long getCoolOffExpiryTime() {
        return this.coolOffExpiryTime;
    }

    public final Long getLimitResetOn() {
        return this.limitResetOn;
    }

    public final String getPostpaidAccountStatus() {
        return this.postpaidAccountStatus;
    }

    public final String getPostpaidApiMessage() {
        return this.postpaidApiMessage;
    }

    public final SFMiYa getPostpaidEligibilityUiPhase() {
        return this.postpaidEligibilityUiPhase;
    }

    public final Double getPostpaidUsableLimit() {
        return this.postpaidUsableLimit;
    }

    public final String getPurposeCode() {
        return this.purposeCode;
    }

    public final String getUmn() {
        return this.umn;
    }

    public final Boolean getWalletTwoFAEnabled() {
        return this.walletTwoFAEnabled;
    }

    public final String getWalletTwoFAMinAmount() {
        return this.walletTwoFAMinAmount;
    }

    /* JADX INFO: renamed from: isPasscodeExist, reason: from getter */
    public final Boolean getIsPasscodeExist() {
        return this.isPasscodeExist;
    }

    /* JADX INFO: renamed from: isPostpaidUser, reason: from getter */
    public final Boolean getIsPostpaidUser() {
        return this.isPostpaidUser;
    }

    public final void setBankRefUrl(String str) {
        this.bankRefUrl = str;
    }

    public final void setBin(String str) {
        this.bin = str;
    }

    public final void setBioAuthInviteAccRefID(String str) {
        this.bioAuthInviteAccRefID = str;
    }

    public final void setBioAuthInviteVpa(String str) {
        this.bioAuthInviteVpa = str;
    }

    public final void setBioAuthRef(String str) {
        this.bioAuthRef = str;
    }

    public final void setCircleLimit(Integer num) {
        this.circleLimit = num;
    }

    public final void setConFee(String str) {
        this.conFee = str;
    }

    public final void setCoolOffExpiryTime(Long l10) {
        this.coolOffExpiryTime = l10;
    }

    public final void setLimitResetOn(Long l10) {
        this.limitResetOn = l10;
    }

    public final void setPasscodeExist(Boolean bool) {
        this.isPasscodeExist = bool;
    }

    public final void setPostpaidAccountStatus(String str) {
        this.postpaidAccountStatus = str;
    }

    public final void setPostpaidApiMessage(String str) {
        this.postpaidApiMessage = str;
    }

    public final void setPostpaidEligibilityUiPhase(SFMiYa sFMiYa) {
        this.postpaidEligibilityUiPhase = sFMiYa;
    }

    public final void setPostpaidUsableLimit(Double d10) {
        this.postpaidUsableLimit = d10;
    }

    public final void setPostpaidUser(Boolean bool) {
        this.isPostpaidUser = bool;
    }

    public final void setPurposeCode(String str) {
        this.purposeCode = str;
    }

    public final void setUmn(String str) {
        this.umn = str;
    }

    public final void setWalletTwoFAEnabled(Boolean bool) {
        this.walletTwoFAEnabled = bool;
    }

    public final void setWalletTwoFAMinAmount(String str) {
        this.walletTwoFAMinAmount = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Companion.aXYSYCVY(this, dest, flags);
    }

    public final void writeToParcels(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.walletTwoFAEnabled;
        Boolean bool2 = Boolean.TRUE;
        dest.writeByte(Intrinsics.areEqual(bool, bool2) ? (byte) 1 : (byte) 0);
        dest.writeString(this.walletTwoFAMinAmount);
        dest.writeByte(Intrinsics.areEqual(this.isPasscodeExist, bool2) ? (byte) 1 : (byte) 0);
        dest.writeString(this.conFee);
        dest.writeString(this.bioAuthRef);
        dest.writeValue(this.isPostpaidUser);
        dest.writeString(this.bioAuthInviteVpa);
        dest.writeString(this.bioAuthInviteAccRefID);
        dest.writeString(this.bankRefUrl);
        dest.writeValue(this.circleLimit);
        dest.writeValue(this.limitResetOn);
        dest.writeString(this.purposeCode);
        dest.writeString(this.umn);
        dest.writeValue(this.coolOffExpiryTime);
        dest.writeString(this.postpaidAccountStatus);
        dest.writeString(this.postpaidApiMessage);
        SFMiYa sFMiYa = this.postpaidEligibilityUiPhase;
        dest.writeString(sFMiYa != null ? sFMiYa.name() : null);
        dest.writeValue(this.postpaidUsableLimit);
        dest.writeString(this.bin);
    }

    public InstrumentMetaDetails(Boolean bool, String str, Boolean bool2, String str2, String str3, String str4, String str5, String str6, Boolean bool3, Integer num, Long l10, Long l11, String str7, String str8, String str9, String str10, SFMiYa sFMiYa, Double d10, String str11) {
        this.walletTwoFAEnabled = bool;
        this.walletTwoFAMinAmount = str;
        this.isPasscodeExist = bool2;
        this.conFee = str2;
        this.bioAuthRef = str3;
        this.bioAuthInviteVpa = str4;
        this.bioAuthInviteAccRefID = str5;
        this.bankRefUrl = str6;
        this.isPostpaidUser = bool3;
        this.circleLimit = num;
        this.limitResetOn = l10;
        this.coolOffExpiryTime = l11;
        this.purposeCode = str7;
        this.umn = str8;
        this.postpaidAccountStatus = str9;
        this.postpaidApiMessage = str10;
        this.postpaidEligibilityUiPhase = sFMiYa;
        this.postpaidUsableLimit = d10;
        this.bin = str11;
    }

    public /* synthetic */ InstrumentMetaDetails(Boolean bool, String str, Boolean bool2, String str2, String str3, String str4, String str5, String str6, Boolean bool3, Integer num, Long l10, Long l11, String str7, String str8, String str9, String str10, SFMiYa sFMiYa, Double d10, String str11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : bool2, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : bool3, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : num, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : l10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : l11, (i10 & 4096) != 0 ? null : str7, (i10 & 8192) != 0 ? null : str8, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str10, (i10 & 65536) != 0 ? null : sFMiYa, (i10 & 131072) != 0 ? null : d10, (i10 & 262144) != 0 ? null : str11);
    }

    public InstrumentMetaDetails(Parcel parcel) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        SFMiYa sFMiYa;
        String string;
        Object objM429constructorimpl;
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
        if (parcel != null) {
            boolValueOf = Boolean.valueOf(parcel.readByte() > 0);
        } else {
            boolValueOf = null;
        }
        this.walletTwoFAEnabled = boolValueOf;
        this.walletTwoFAMinAmount = parcel != null ? parcel.readString() : null;
        if (parcel != null) {
            boolValueOf2 = Boolean.valueOf(parcel.readByte() > 0);
        } else {
            boolValueOf2 = null;
        }
        this.isPasscodeExist = boolValueOf2;
        this.conFee = parcel != null ? parcel.readString() : null;
        this.bioAuthRef = parcel != null ? parcel.readString() : null;
        Object value = parcel != null ? parcel.readValue(Boolean.TYPE.getClassLoader()) : null;
        this.isPostpaidUser = value instanceof Boolean ? (Boolean) value : null;
        this.bioAuthInviteVpa = parcel != null ? parcel.readString() : null;
        this.bioAuthInviteAccRefID = parcel != null ? parcel.readString() : null;
        this.bankRefUrl = parcel != null ? parcel.readString() : null;
        Object value2 = parcel != null ? parcel.readValue(Integer.TYPE.getClassLoader()) : null;
        this.circleLimit = value2 instanceof Integer ? (Integer) value2 : null;
        Class cls = Long.TYPE;
        Object value3 = parcel != null ? parcel.readValue(cls.getClassLoader()) : null;
        this.limitResetOn = value3 instanceof Long ? (Long) value3 : null;
        this.purposeCode = parcel != null ? parcel.readString() : null;
        this.umn = parcel != null ? parcel.readString() : null;
        Object value4 = parcel != null ? parcel.readValue(cls.getClassLoader()) : null;
        this.coolOffExpiryTime = value4 instanceof Long ? (Long) value4 : null;
        this.postpaidAccountStatus = parcel != null ? parcel.readString() : null;
        this.postpaidApiMessage = parcel != null ? parcel.readString() : null;
        if (parcel == null || (string = parcel.readString()) == null) {
            sFMiYa = null;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(SFMiYa.valueOf(string));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            sFMiYa = (SFMiYa) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        }
        this.postpaidEligibilityUiPhase = sFMiYa;
        Object value5 = parcel != null ? parcel.readValue(Double.TYPE.getClassLoader()) : null;
        this.postpaidUsableLimit = value5 instanceof Double ? (Double) value5 : null;
        this.bin = parcel != null ? parcel.readString() : null;
    }
}
