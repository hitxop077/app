package net.one97.paytm.upi.transaction.common.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Be\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003Js\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0006\u0010&\u001a\u00020'J\u0013\u0010(\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020'HÖ\u0001J\t\u0010,\u001a\u00020\u0004HÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020'R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u00062"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/InstrumentConditionsMeta;", "Landroid/os/Parcelable;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "vpaId", "", "pspName", p524r4.HicDZW.KEY_ACC_REF_ID, "paymentInstrumentStatus", "subHeaderText", "subHeaderType", "isConditionApplied", "", SDKConstants.PG_BIO_AUTH_REF, "upiBioAuthMax", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getVpaId", "()Ljava/lang/String;", "getPspName", "getAccRefId", "getPaymentInstrumentStatus", "getSubHeaderText", "getSubHeaderType", "()Z", "setConditionApplied", "(Z)V", "getBioAuthRef", "getUpiBioAuthMax", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InstrumentConditionsMeta implements Parcelable, IJRDataModel {
    public static final Parcelable.Creator<InstrumentConditionsMeta> CREATOR = new MY3jR();
    private final String accRefId;
    private final String bioAuthRef;
    private boolean isConditionApplied;
    private final String paymentInstrumentStatus;
    private final String pspName;
    private final String subHeaderText;
    private final String subHeaderType;
    private final String upiBioAuthMax;
    private final String vpaId;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final InstrumentConditionsMeta[] newArray(int i10) {
            return new InstrumentConditionsMeta[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final InstrumentConditionsMeta createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InstrumentConditionsMeta(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString());
        }
    }

    public InstrumentConditionsMeta(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, String str7, String str8) {
        this.vpaId = str;
        this.pspName = str2;
        this.accRefId = str3;
        this.paymentInstrumentStatus = str4;
        this.subHeaderText = str5;
        this.subHeaderType = str6;
        this.isConditionApplied = z10;
        this.bioAuthRef = str7;
        this.upiBioAuthMax = str8;
    }

    public static /* synthetic */ InstrumentConditionsMeta copy$default(InstrumentConditionsMeta instrumentConditionsMeta, String str, String str2, String str3, String str4, String str5, String str6, boolean z10, String str7, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = instrumentConditionsMeta.vpaId;
        }
        if ((i10 & 2) != 0) {
            str2 = instrumentConditionsMeta.pspName;
        }
        if ((i10 & 4) != 0) {
            str3 = instrumentConditionsMeta.accRefId;
        }
        if ((i10 & 8) != 0) {
            str4 = instrumentConditionsMeta.paymentInstrumentStatus;
        }
        if ((i10 & 16) != 0) {
            str5 = instrumentConditionsMeta.subHeaderText;
        }
        if ((i10 & 32) != 0) {
            str6 = instrumentConditionsMeta.subHeaderType;
        }
        if ((i10 & 64) != 0) {
            z10 = instrumentConditionsMeta.isConditionApplied;
        }
        if ((i10 & 128) != 0) {
            str7 = instrumentConditionsMeta.bioAuthRef;
        }
        if ((i10 & 256) != 0) {
            str8 = instrumentConditionsMeta.upiBioAuthMax;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str6;
        boolean z11 = z10;
        String str12 = str5;
        String str13 = str3;
        return instrumentConditionsMeta.copy(str, str2, str13, str4, str12, str11, z11, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVpaId() {
        return this.vpaId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaymentInstrumentStatus() {
        return this.paymentInstrumentStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubHeaderText() {
        return this.subHeaderText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubHeaderType() {
        return this.subHeaderType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsConditionApplied() {
        return this.isConditionApplied;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBioAuthRef() {
        return this.bioAuthRef;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUpiBioAuthMax() {
        return this.upiBioAuthMax;
    }

    public final InstrumentConditionsMeta copy(String vpaId, String pspName, String accRefId, String paymentInstrumentStatus, String subHeaderText, String subHeaderType, boolean isConditionApplied, String bioAuthRef, String upiBioAuthMax) {
        return new InstrumentConditionsMeta(vpaId, pspName, accRefId, paymentInstrumentStatus, subHeaderText, subHeaderType, isConditionApplied, bioAuthRef, upiBioAuthMax);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentConditionsMeta)) {
            return false;
        }
        InstrumentConditionsMeta instrumentConditionsMeta = (InstrumentConditionsMeta) other;
        return Intrinsics.areEqual(this.vpaId, instrumentConditionsMeta.vpaId) && Intrinsics.areEqual(this.pspName, instrumentConditionsMeta.pspName) && Intrinsics.areEqual(this.accRefId, instrumentConditionsMeta.accRefId) && Intrinsics.areEqual(this.paymentInstrumentStatus, instrumentConditionsMeta.paymentInstrumentStatus) && Intrinsics.areEqual(this.subHeaderText, instrumentConditionsMeta.subHeaderText) && Intrinsics.areEqual(this.subHeaderType, instrumentConditionsMeta.subHeaderType) && this.isConditionApplied == instrumentConditionsMeta.isConditionApplied && Intrinsics.areEqual(this.bioAuthRef, instrumentConditionsMeta.bioAuthRef) && Intrinsics.areEqual(this.upiBioAuthMax, instrumentConditionsMeta.upiBioAuthMax);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getBioAuthRef() {
        return this.bioAuthRef;
    }

    public final String getPaymentInstrumentStatus() {
        return this.paymentInstrumentStatus;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final String getSubHeaderText() {
        return this.subHeaderText;
    }

    public final String getSubHeaderType() {
        return this.subHeaderType;
    }

    public final String getUpiBioAuthMax() {
        return this.upiBioAuthMax;
    }

    public final String getVpaId() {
        return this.vpaId;
    }

    public int hashCode() {
        String str = this.vpaId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pspName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accRefId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paymentInstrumentStatus;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subHeaderText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.subHeaderType;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.isConditionApplied)) * 31;
        String str7 = this.bioAuthRef;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.upiBioAuthMax;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final boolean isConditionApplied() {
        return this.isConditionApplied;
    }

    public final void setConditionApplied(boolean z10) {
        this.isConditionApplied = z10;
    }

    public String toString() {
        return "InstrumentConditionsMeta(vpaId=" + this.vpaId + ", pspName=" + this.pspName + ", accRefId=" + this.accRefId + ", paymentInstrumentStatus=" + this.paymentInstrumentStatus + ", subHeaderText=" + this.subHeaderText + ", subHeaderType=" + this.subHeaderType + ", isConditionApplied=" + this.isConditionApplied + ", bioAuthRef=" + this.bioAuthRef + ", upiBioAuthMax=" + this.upiBioAuthMax + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.vpaId);
        dest.writeString(this.pspName);
        dest.writeString(this.accRefId);
        dest.writeString(this.paymentInstrumentStatus);
        dest.writeString(this.subHeaderText);
        dest.writeString(this.subHeaderType);
        dest.writeInt(this.isConditionApplied ? 1 : 0);
        dest.writeString(this.bioAuthRef);
        dest.writeString(this.upiBioAuthMax);
    }

    public /* synthetic */ InstrumentConditionsMeta(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8);
    }
}
