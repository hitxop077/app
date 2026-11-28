package net.one97.paytm.nativesdk.common.model.unifiedOffers.unifiedGratificationDetails;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0002!\"B'\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0014R&\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR&\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\r¨\u0006#"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "Landroid/os/Parcelable;", SDKConstants.KEY_BANK_OFFER_DETAILS, "", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications$UnifiedGratificationBankOfferDetail;", SDKConstants.KEY_EMI_OFFER_DETAILS, "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications$UnifiedGratificationEmiOfferDetail;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getBankOfferDetails", "()Ljava/util/List;", "setBankOfferDetails", "(Ljava/util/List;)V", "getEmiOfferDetails", "setEmiOfferDetails", "component1", "component2", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "UnifiedGratificationBankOfferDetail", "UnifiedGratificationEmiOfferDetail", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UnifiedGratifications extends BaseDataModel implements Parcelable {

    @SerializedName(SDKConstants.KEY_BANK_OFFER_DETAILS)
    private List<UnifiedGratificationBankOfferDetail> bankOfferDetails;

    @SerializedName(SDKConstants.KEY_EMI_OFFER_DETAILS)
    private List<UnifiedGratificationEmiOfferDetail> emiOfferDetails;
    public static final Parcelable.Creator<UnifiedGratifications> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<UnifiedGratifications> {
        @Override // android.os.Parcelable.Creator
        public final UnifiedGratifications createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i10 = parcel.readInt();
                arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(UnifiedGratificationBankOfferDetail.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                int i12 = parcel.readInt();
                arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(UnifiedGratificationEmiOfferDetail.CREATOR.createFromParcel(parcel));
                }
            }
            return new UnifiedGratifications(arrayList, arrayList2);
        }

        @Override // android.os.Parcelable.Creator
        public final UnifiedGratifications[] newArray(int i10) {
            return new UnifiedGratifications[i10];
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ&\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006#"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications$UnifiedGratificationBankOfferDetail;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "Landroid/os/Parcelable;", "offerType", "", "value", "", "<init>", "(Ljava/lang/String;Ljava/lang/Double;)V", "getOfferType", "()Ljava/lang/String;", "setOfferType", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/Double;", "setValue", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Double;)Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications$UnifiedGratificationBankOfferDetail;", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UnifiedGratificationBankOfferDetail extends BaseDataModel implements Parcelable {

        @SerializedName("offerType")
        private String offerType;

        @SerializedName("value")
        private Double value;
        public static final Parcelable.Creator<UnifiedGratificationBankOfferDetail> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UnifiedGratificationBankOfferDetail> {
            @Override // android.os.Parcelable.Creator
            public final UnifiedGratificationBankOfferDetail createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new UnifiedGratificationBankOfferDetail(parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()));
            }

            @Override // android.os.Parcelable.Creator
            public final UnifiedGratificationBankOfferDetail[] newArray(int i10) {
                return new UnifiedGratificationBankOfferDetail[i10];
            }
        }

        public UnifiedGratificationBankOfferDetail(String str, Double d10) {
            this.offerType = str;
            this.value = d10;
        }

        public static /* synthetic */ UnifiedGratificationBankOfferDetail copy$default(UnifiedGratificationBankOfferDetail unifiedGratificationBankOfferDetail, String str, Double d10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = unifiedGratificationBankOfferDetail.offerType;
            }
            if ((i10 & 2) != 0) {
                d10 = unifiedGratificationBankOfferDetail.value;
            }
            return unifiedGratificationBankOfferDetail.copy(str, d10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOfferType() {
            return this.offerType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Double getValue() {
            return this.value;
        }

        public final UnifiedGratificationBankOfferDetail copy(String offerType, Double value) {
            return new UnifiedGratificationBankOfferDetail(offerType, value);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnifiedGratificationBankOfferDetail)) {
                return false;
            }
            UnifiedGratificationBankOfferDetail unifiedGratificationBankOfferDetail = (UnifiedGratificationBankOfferDetail) other;
            return Intrinsics.areEqual(this.offerType, unifiedGratificationBankOfferDetail.offerType) && Intrinsics.areEqual((Object) this.value, (Object) unifiedGratificationBankOfferDetail.value);
        }

        public final String getOfferType() {
            return this.offerType;
        }

        public final Double getValue() {
            return this.value;
        }

        public int hashCode() {
            String str = this.offerType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Double d10 = this.value;
            return iHashCode + (d10 != null ? d10.hashCode() : 0);
        }

        public final void setOfferType(String str) {
            this.offerType = str;
        }

        public final void setValue(Double d10) {
            this.value = d10;
        }

        public String toString() {
            return "UnifiedGratificationBankOfferDetail(offerType=" + this.offerType + ", value=" + this.value + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.offerType);
            Double d10 = this.value;
            if (d10 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeDouble(d10.doubleValue());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J2\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001bHÖ\u0001J\t\u0010!\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001bR \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications$UnifiedGratificationEmiOfferDetail;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "Landroid/os/Parcelable;", "offerType", "", "subventionType", "value", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getOfferType", "()Ljava/lang/String;", "setOfferType", "(Ljava/lang/String;)V", "getSubventionType", "setSubventionType", "getValue", "()Ljava/lang/Double;", "setValue", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications$UnifiedGratificationEmiOfferDetail;", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UnifiedGratificationEmiOfferDetail extends BaseDataModel implements Parcelable {

        @SerializedName("offerType")
        private String offerType;

        @SerializedName("subventionType")
        private String subventionType;

        @SerializedName("value")
        private Double value;
        public static final Parcelable.Creator<UnifiedGratificationEmiOfferDetail> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UnifiedGratificationEmiOfferDetail> {
            @Override // android.os.Parcelable.Creator
            public final UnifiedGratificationEmiOfferDetail createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new UnifiedGratificationEmiOfferDetail(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()));
            }

            @Override // android.os.Parcelable.Creator
            public final UnifiedGratificationEmiOfferDetail[] newArray(int i10) {
                return new UnifiedGratificationEmiOfferDetail[i10];
            }
        }

        public UnifiedGratificationEmiOfferDetail(String str, String str2, Double d10) {
            this.offerType = str;
            this.subventionType = str2;
            this.value = d10;
        }

        public static /* synthetic */ UnifiedGratificationEmiOfferDetail copy$default(UnifiedGratificationEmiOfferDetail unifiedGratificationEmiOfferDetail, String str, String str2, Double d10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = unifiedGratificationEmiOfferDetail.offerType;
            }
            if ((i10 & 2) != 0) {
                str2 = unifiedGratificationEmiOfferDetail.subventionType;
            }
            if ((i10 & 4) != 0) {
                d10 = unifiedGratificationEmiOfferDetail.value;
            }
            return unifiedGratificationEmiOfferDetail.copy(str, str2, d10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOfferType() {
            return this.offerType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubventionType() {
            return this.subventionType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Double getValue() {
            return this.value;
        }

        public final UnifiedGratificationEmiOfferDetail copy(String offerType, String subventionType, Double value) {
            return new UnifiedGratificationEmiOfferDetail(offerType, subventionType, value);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnifiedGratificationEmiOfferDetail)) {
                return false;
            }
            UnifiedGratificationEmiOfferDetail unifiedGratificationEmiOfferDetail = (UnifiedGratificationEmiOfferDetail) other;
            return Intrinsics.areEqual(this.offerType, unifiedGratificationEmiOfferDetail.offerType) && Intrinsics.areEqual(this.subventionType, unifiedGratificationEmiOfferDetail.subventionType) && Intrinsics.areEqual((Object) this.value, (Object) unifiedGratificationEmiOfferDetail.value);
        }

        public final String getOfferType() {
            return this.offerType;
        }

        public final String getSubventionType() {
            return this.subventionType;
        }

        public final Double getValue() {
            return this.value;
        }

        public int hashCode() {
            String str = this.offerType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.subventionType;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Double d10 = this.value;
            return iHashCode2 + (d10 != null ? d10.hashCode() : 0);
        }

        public final void setOfferType(String str) {
            this.offerType = str;
        }

        public final void setSubventionType(String str) {
            this.subventionType = str;
        }

        public final void setValue(Double d10) {
            this.value = d10;
        }

        public String toString() {
            return "UnifiedGratificationEmiOfferDetail(offerType=" + this.offerType + ", subventionType=" + this.subventionType + ", value=" + this.value + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.offerType);
            dest.writeString(this.subventionType);
            Double d10 = this.value;
            if (d10 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeDouble(d10.doubleValue());
            }
        }
    }

    public UnifiedGratifications(List<UnifiedGratificationBankOfferDetail> list, List<UnifiedGratificationEmiOfferDetail> list2) {
        this.bankOfferDetails = list;
        this.emiOfferDetails = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UnifiedGratifications copy$default(UnifiedGratifications unifiedGratifications, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = unifiedGratifications.bankOfferDetails;
        }
        if ((i10 & 2) != 0) {
            list2 = unifiedGratifications.emiOfferDetails;
        }
        return unifiedGratifications.copy(list, list2);
    }

    public final List<UnifiedGratificationBankOfferDetail> component1() {
        return this.bankOfferDetails;
    }

    public final List<UnifiedGratificationEmiOfferDetail> component2() {
        return this.emiOfferDetails;
    }

    public final UnifiedGratifications copy(List<UnifiedGratificationBankOfferDetail> bankOfferDetails, List<UnifiedGratificationEmiOfferDetail> emiOfferDetails) {
        return new UnifiedGratifications(bankOfferDetails, emiOfferDetails);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnifiedGratifications)) {
            return false;
        }
        UnifiedGratifications unifiedGratifications = (UnifiedGratifications) other;
        return Intrinsics.areEqual(this.bankOfferDetails, unifiedGratifications.bankOfferDetails) && Intrinsics.areEqual(this.emiOfferDetails, unifiedGratifications.emiOfferDetails);
    }

    public final List<UnifiedGratificationBankOfferDetail> getBankOfferDetails() {
        return this.bankOfferDetails;
    }

    public final List<UnifiedGratificationEmiOfferDetail> getEmiOfferDetails() {
        return this.emiOfferDetails;
    }

    public int hashCode() {
        List<UnifiedGratificationBankOfferDetail> list = this.bankOfferDetails;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<UnifiedGratificationEmiOfferDetail> list2 = this.emiOfferDetails;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setBankOfferDetails(List<UnifiedGratificationBankOfferDetail> list) {
        this.bankOfferDetails = list;
    }

    public final void setEmiOfferDetails(List<UnifiedGratificationEmiOfferDetail> list) {
        this.emiOfferDetails = list;
    }

    public String toString() {
        return "UnifiedGratifications(bankOfferDetails=" + this.bankOfferDetails + ", emiOfferDetails=" + this.emiOfferDetails + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<UnifiedGratificationBankOfferDetail> list = this.bankOfferDetails;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<UnifiedGratificationBankOfferDetail> it2 = list.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        List<UnifiedGratificationEmiOfferDetail> list2 = this.emiOfferDetails;
        if (list2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        Iterator<UnifiedGratificationEmiOfferDetail> it3 = list2.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(dest, flags);
        }
    }
}
