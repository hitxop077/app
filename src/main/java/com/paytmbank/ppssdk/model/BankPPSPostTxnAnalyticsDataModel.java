package com.paytmbank.ppssdk.model;

import M8.ArqY6z;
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
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b5\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0099\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u00108\u001a\u000209J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=HÖ\u0003J\t\u0010>\u001a\u000209HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001J\u0016\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u000209R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0014R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010\u0014¨\u0006E"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSPostTxnAnalyticsDataModel;", "Landroid/os/Parcelable;", "labelPaymentMode", "", "labelTxnCategory", "labelTxnStatus", "labelTxnType", "labelErrorCode", TxnTagBottomSheetV3.EVENT_CATEGORY, "label4AsPassed", "label5AsPassed", "label6AsPassed", "label7AsPassed", "ppblOrNonPpbl", "labelSourcePosition", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabelPaymentMode", "()Ljava/lang/String;", "setLabelPaymentMode", "(Ljava/lang/String;)V", "getLabelTxnCategory", "setLabelTxnCategory", "getLabelTxnStatus", "setLabelTxnStatus", "getLabelTxnType", "setLabelTxnType", "getLabelErrorCode", "setLabelErrorCode", "getEventCategory", "setEventCategory", "getLabel4AsPassed", "setLabel4AsPassed", "getLabel5AsPassed", "setLabel5AsPassed", "getLabel6AsPassed", "setLabel6AsPassed", "getLabel7AsPassed", "setLabel7AsPassed", "getPpblOrNonPpbl", "setPpblOrNonPpbl", "getLabelSourcePosition", "setLabelSourcePosition", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankPPSPostTxnAnalyticsDataModel implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BankPPSPostTxnAnalyticsDataModel> CREATOR = new ArqY6z();
    private String eventCategory;
    private String label4AsPassed;
    private String label5AsPassed;
    private String label6AsPassed;
    private String label7AsPassed;
    private String labelErrorCode;
    private String labelPaymentMode;
    private String labelSourcePosition;
    private String labelTxnCategory;
    private String labelTxnStatus;
    private String labelTxnType;
    private String ppblOrNonPpbl;

    public BankPPSPostTxnAnalyticsDataModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ BankPPSPostTxnAnalyticsDataModel copy$default(BankPPSPostTxnAnalyticsDataModel bankPPSPostTxnAnalyticsDataModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankPPSPostTxnAnalyticsDataModel.labelPaymentMode;
        }
        if ((i10 & 2) != 0) {
            str2 = bankPPSPostTxnAnalyticsDataModel.labelTxnCategory;
        }
        if ((i10 & 4) != 0) {
            str3 = bankPPSPostTxnAnalyticsDataModel.labelTxnStatus;
        }
        if ((i10 & 8) != 0) {
            str4 = bankPPSPostTxnAnalyticsDataModel.labelTxnType;
        }
        if ((i10 & 16) != 0) {
            str5 = bankPPSPostTxnAnalyticsDataModel.labelErrorCode;
        }
        if ((i10 & 32) != 0) {
            str6 = bankPPSPostTxnAnalyticsDataModel.eventCategory;
        }
        if ((i10 & 64) != 0) {
            str7 = bankPPSPostTxnAnalyticsDataModel.label4AsPassed;
        }
        if ((i10 & 128) != 0) {
            str8 = bankPPSPostTxnAnalyticsDataModel.label5AsPassed;
        }
        if ((i10 & 256) != 0) {
            str9 = bankPPSPostTxnAnalyticsDataModel.label6AsPassed;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str10 = bankPPSPostTxnAnalyticsDataModel.label7AsPassed;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str11 = bankPPSPostTxnAnalyticsDataModel.ppblOrNonPpbl;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            str12 = bankPPSPostTxnAnalyticsDataModel.labelSourcePosition;
        }
        String str13 = str11;
        String str14 = str12;
        String str15 = str9;
        String str16 = str10;
        String str17 = str7;
        String str18 = str8;
        String str19 = str5;
        String str20 = str6;
        return bankPPSPostTxnAnalyticsDataModel.copy(str, str2, str3, str4, str19, str20, str17, str18, str15, str16, str13, str14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabelPaymentMode() {
        return this.labelPaymentMode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLabel7AsPassed() {
        return this.label7AsPassed;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPpblOrNonPpbl() {
        return this.ppblOrNonPpbl;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLabelSourcePosition() {
        return this.labelSourcePosition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabelTxnCategory() {
        return this.labelTxnCategory;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabelTxnStatus() {
        return this.labelTxnStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLabelTxnType() {
        return this.labelTxnType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLabelErrorCode() {
        return this.labelErrorCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEventCategory() {
        return this.eventCategory;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLabel4AsPassed() {
        return this.label4AsPassed;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLabel5AsPassed() {
        return this.label5AsPassed;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLabel6AsPassed() {
        return this.label6AsPassed;
    }

    public final BankPPSPostTxnAnalyticsDataModel copy(String labelPaymentMode, String labelTxnCategory, String labelTxnStatus, String labelTxnType, String labelErrorCode, String eventCategory, String label4AsPassed, String label5AsPassed, String label6AsPassed, String label7AsPassed, String ppblOrNonPpbl, String labelSourcePosition) {
        return new BankPPSPostTxnAnalyticsDataModel(labelPaymentMode, labelTxnCategory, labelTxnStatus, labelTxnType, labelErrorCode, eventCategory, label4AsPassed, label5AsPassed, label6AsPassed, label7AsPassed, ppblOrNonPpbl, labelSourcePosition);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankPPSPostTxnAnalyticsDataModel)) {
            return false;
        }
        BankPPSPostTxnAnalyticsDataModel bankPPSPostTxnAnalyticsDataModel = (BankPPSPostTxnAnalyticsDataModel) other;
        return Intrinsics.areEqual(this.labelPaymentMode, bankPPSPostTxnAnalyticsDataModel.labelPaymentMode) && Intrinsics.areEqual(this.labelTxnCategory, bankPPSPostTxnAnalyticsDataModel.labelTxnCategory) && Intrinsics.areEqual(this.labelTxnStatus, bankPPSPostTxnAnalyticsDataModel.labelTxnStatus) && Intrinsics.areEqual(this.labelTxnType, bankPPSPostTxnAnalyticsDataModel.labelTxnType) && Intrinsics.areEqual(this.labelErrorCode, bankPPSPostTxnAnalyticsDataModel.labelErrorCode) && Intrinsics.areEqual(this.eventCategory, bankPPSPostTxnAnalyticsDataModel.eventCategory) && Intrinsics.areEqual(this.label4AsPassed, bankPPSPostTxnAnalyticsDataModel.label4AsPassed) && Intrinsics.areEqual(this.label5AsPassed, bankPPSPostTxnAnalyticsDataModel.label5AsPassed) && Intrinsics.areEqual(this.label6AsPassed, bankPPSPostTxnAnalyticsDataModel.label6AsPassed) && Intrinsics.areEqual(this.label7AsPassed, bankPPSPostTxnAnalyticsDataModel.label7AsPassed) && Intrinsics.areEqual(this.ppblOrNonPpbl, bankPPSPostTxnAnalyticsDataModel.ppblOrNonPpbl) && Intrinsics.areEqual(this.labelSourcePosition, bankPPSPostTxnAnalyticsDataModel.labelSourcePosition);
    }

    public final String getEventCategory() {
        return this.eventCategory;
    }

    public final String getLabel4AsPassed() {
        return this.label4AsPassed;
    }

    public final String getLabel5AsPassed() {
        return this.label5AsPassed;
    }

    public final String getLabel6AsPassed() {
        return this.label6AsPassed;
    }

    public final String getLabel7AsPassed() {
        return this.label7AsPassed;
    }

    public final String getLabelErrorCode() {
        return this.labelErrorCode;
    }

    public final String getLabelPaymentMode() {
        return this.labelPaymentMode;
    }

    public final String getLabelSourcePosition() {
        return this.labelSourcePosition;
    }

    public final String getLabelTxnCategory() {
        return this.labelTxnCategory;
    }

    public final String getLabelTxnStatus() {
        return this.labelTxnStatus;
    }

    public final String getLabelTxnType() {
        return this.labelTxnType;
    }

    public final String getPpblOrNonPpbl() {
        return this.ppblOrNonPpbl;
    }

    public int hashCode() {
        String str = this.labelPaymentMode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.labelTxnCategory;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.labelTxnStatus;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.labelTxnType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.labelErrorCode;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.eventCategory;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.label4AsPassed;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.label5AsPassed;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.label6AsPassed;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.label7AsPassed;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.ppblOrNonPpbl;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.labelSourcePosition;
        return iHashCode11 + (str12 != null ? str12.hashCode() : 0);
    }

    public final void setEventCategory(String str) {
        this.eventCategory = str;
    }

    public final void setLabel4AsPassed(String str) {
        this.label4AsPassed = str;
    }

    public final void setLabel5AsPassed(String str) {
        this.label5AsPassed = str;
    }

    public final void setLabel6AsPassed(String str) {
        this.label6AsPassed = str;
    }

    public final void setLabel7AsPassed(String str) {
        this.label7AsPassed = str;
    }

    public final void setLabelErrorCode(String str) {
        this.labelErrorCode = str;
    }

    public final void setLabelPaymentMode(String str) {
        this.labelPaymentMode = str;
    }

    public final void setLabelSourcePosition(String str) {
        this.labelSourcePosition = str;
    }

    public final void setLabelTxnCategory(String str) {
        this.labelTxnCategory = str;
    }

    public final void setLabelTxnStatus(String str) {
        this.labelTxnStatus = str;
    }

    public final void setLabelTxnType(String str) {
        this.labelTxnType = str;
    }

    public final void setPpblOrNonPpbl(String str) {
        this.ppblOrNonPpbl = str;
    }

    public String toString() {
        return "BankPPSPostTxnAnalyticsDataModel(labelPaymentMode=" + this.labelPaymentMode + ", labelTxnCategory=" + this.labelTxnCategory + ", labelTxnStatus=" + this.labelTxnStatus + ", labelTxnType=" + this.labelTxnType + ", labelErrorCode=" + this.labelErrorCode + ", eventCategory=" + this.eventCategory + ", label4AsPassed=" + this.label4AsPassed + ", label5AsPassed=" + this.label5AsPassed + ", label6AsPassed=" + this.label6AsPassed + ", label7AsPassed=" + this.label7AsPassed + ", ppblOrNonPpbl=" + this.ppblOrNonPpbl + ", labelSourcePosition=" + this.labelSourcePosition + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.labelPaymentMode);
        dest.writeString(this.labelTxnCategory);
        dest.writeString(this.labelTxnStatus);
        dest.writeString(this.labelTxnType);
        dest.writeString(this.labelErrorCode);
        dest.writeString(this.eventCategory);
        dest.writeString(this.label4AsPassed);
        dest.writeString(this.label5AsPassed);
        dest.writeString(this.label6AsPassed);
        dest.writeString(this.label7AsPassed);
        dest.writeString(this.ppblOrNonPpbl);
        dest.writeString(this.labelSourcePosition);
    }

    public BankPPSPostTxnAnalyticsDataModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.labelPaymentMode = str;
        this.labelTxnCategory = str2;
        this.labelTxnStatus = str3;
        this.labelTxnType = str4;
        this.labelErrorCode = str5;
        this.eventCategory = str6;
        this.label4AsPassed = str7;
        this.label5AsPassed = str8;
        this.label6AsPassed = str9;
        this.label7AsPassed = str10;
        this.ppblOrNonPpbl = str11;
        this.labelSourcePosition = str12;
    }

    public /* synthetic */ BankPPSPostTxnAnalyticsDataModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12);
    }
}
