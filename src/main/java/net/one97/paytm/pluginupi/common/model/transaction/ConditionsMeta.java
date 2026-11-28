package net.one97.paytm.pluginupi.common.model.transaction;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B[\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0019J\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u0019Jd\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u0019J\u0010\u0010$\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b$\u0010\u0017J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b,\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b-\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b.\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b1\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b2\u0010\u0019¨\u00063"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/ConditionsMeta;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "Landroid/os/Parcelable;", "", "vpaId", "pspName", p524r4.HicDZW.KEY_ACC_REF_ID, "paymentInstrumentStatus", "Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;", "sourceDetails", SDKConstants.PG_BIO_AUTH_REF, "upiBioAuthMax", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/ConditionsMeta;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVpaId", "getPspName", "getAccRefId", "getPaymentInstrumentStatus", "Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;", "getSourceDetails", "getBioAuthRef", "getUpiBioAuthMax", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConditionsMeta extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable, Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<ConditionsMeta> CREATOR = new MY3jR();

    @SerializedName(p524r4.HicDZW.KEY_ACC_REF_ID)
    private final String accRefId;

    @SerializedName(SDKConstants.PG_BIO_AUTH_REF)
    private final String bioAuthRef;

    @SerializedName("paymentInstrumentStatus")
    private final String paymentInstrumentStatus;

    @SerializedName("pspName")
    private final String pspName;

    @SerializedName("sourceDetails")
    private final InstrumentDetailsDTO sourceDetails;

    @SerializedName("upiBioAuthMax")
    private final String upiBioAuthMax;

    @SerializedName("vpaId")
    private final String vpaId;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final ConditionsMeta[] newArray(int i10) {
            return new ConditionsMeta[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final ConditionsMeta createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ConditionsMeta(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (InstrumentDetailsDTO) parcel.readSerializable(), parcel.readString(), parcel.readString());
        }
    }

    public ConditionsMeta() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ ConditionsMeta copy$default(ConditionsMeta conditionsMeta, String str, String str2, String str3, String str4, InstrumentDetailsDTO instrumentDetailsDTO, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = conditionsMeta.vpaId;
        }
        if ((i10 & 2) != 0) {
            str2 = conditionsMeta.pspName;
        }
        if ((i10 & 4) != 0) {
            str3 = conditionsMeta.accRefId;
        }
        if ((i10 & 8) != 0) {
            str4 = conditionsMeta.paymentInstrumentStatus;
        }
        if ((i10 & 16) != 0) {
            instrumentDetailsDTO = conditionsMeta.sourceDetails;
        }
        if ((i10 & 32) != 0) {
            str5 = conditionsMeta.bioAuthRef;
        }
        if ((i10 & 64) != 0) {
            str6 = conditionsMeta.upiBioAuthMax;
        }
        String str7 = str5;
        String str8 = str6;
        InstrumentDetailsDTO instrumentDetailsDTO2 = instrumentDetailsDTO;
        String str9 = str3;
        return conditionsMeta.copy(str, str2, str9, str4, instrumentDetailsDTO2, str7, str8);
    }

    public Object clone() {
        return super.clone();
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
    public final InstrumentDetailsDTO getSourceDetails() {
        return this.sourceDetails;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBioAuthRef() {
        return this.bioAuthRef;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUpiBioAuthMax() {
        return this.upiBioAuthMax;
    }

    public final ConditionsMeta copy(String vpaId, String pspName, String accRefId, String paymentInstrumentStatus, InstrumentDetailsDTO sourceDetails, String bioAuthRef, String upiBioAuthMax) {
        return new ConditionsMeta(vpaId, pspName, accRefId, paymentInstrumentStatus, sourceDetails, bioAuthRef, upiBioAuthMax);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConditionsMeta)) {
            return false;
        }
        ConditionsMeta conditionsMeta = (ConditionsMeta) other;
        return Intrinsics.areEqual(this.vpaId, conditionsMeta.vpaId) && Intrinsics.areEqual(this.pspName, conditionsMeta.pspName) && Intrinsics.areEqual(this.accRefId, conditionsMeta.accRefId) && Intrinsics.areEqual(this.paymentInstrumentStatus, conditionsMeta.paymentInstrumentStatus) && Intrinsics.areEqual(this.sourceDetails, conditionsMeta.sourceDetails) && Intrinsics.areEqual(this.bioAuthRef, conditionsMeta.bioAuthRef) && Intrinsics.areEqual(this.upiBioAuthMax, conditionsMeta.upiBioAuthMax);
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

    public final InstrumentDetailsDTO getSourceDetails() {
        return this.sourceDetails;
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
        InstrumentDetailsDTO instrumentDetailsDTO = this.sourceDetails;
        int iHashCode5 = (iHashCode4 + (instrumentDetailsDTO == null ? 0 : instrumentDetailsDTO.hashCode())) * 31;
        String str5 = this.bioAuthRef;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.upiBioAuthMax;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "ConditionsMeta(vpaId=" + this.vpaId + ", pspName=" + this.pspName + ", accRefId=" + this.accRefId + ", paymentInstrumentStatus=" + this.paymentInstrumentStatus + ", sourceDetails=" + this.sourceDetails + ", bioAuthRef=" + this.bioAuthRef + ", upiBioAuthMax=" + this.upiBioAuthMax + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.vpaId);
        dest.writeString(this.pspName);
        dest.writeString(this.accRefId);
        dest.writeString(this.paymentInstrumentStatus);
        dest.writeSerializable(this.sourceDetails);
        dest.writeString(this.bioAuthRef);
        dest.writeString(this.upiBioAuthMax);
    }

    public /* synthetic */ ConditionsMeta(String str, String str2, String str3, String str4, InstrumentDetailsDTO instrumentDetailsDTO, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : instrumentDetailsDTO, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6);
    }

    public ConditionsMeta(String str, String str2, String str3, String str4, InstrumentDetailsDTO instrumentDetailsDTO, String str5, String str6) {
        this.vpaId = str;
        this.pspName = str2;
        this.accRefId = str3;
        this.paymentInstrumentStatus = str4;
        this.sourceDetails = instrumentDetailsDTO;
        this.bioAuthRef = str5;
        this.upiBioAuthMax = str6;
    }
}
