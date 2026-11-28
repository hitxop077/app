package net.one97.paytm.nativesdk.common.model.unifiedOffers;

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
import net.one97.paytm.nativesdk.common.model.unifiedOffers.unifiedGratificationDetails.UnifiedGratifications;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B£\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010A\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010B\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010E\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010F\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010G\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010H\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010I\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010M\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010N\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0006HÆ\u0003JÈ\u0001\u0010P\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010QJ\u0006\u0010R\u001a\u00020SJ\u0013\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010WHÖ\u0003J\t\u0010X\u001a\u00020SHÖ\u0001J\t\u0010Y\u001a\u00020\u0006HÖ\u0001J\u0016\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020SR\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b#\u0010\u001b\"\u0004\b$\u0010%R\"\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010%R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010%R\"\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b*\u0010\u001b\"\u0004\b+\u0010%R\"\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b,\u0010\u001b\"\u0004\b-\u0010%R \u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001e\"\u0004\b/\u00100R&\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R \u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b9\u0010\u001b\"\u0004\b:\u0010%R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b;\u0010\u001b\"\u0004\b<\u0010%R \u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001e\"\u0004\b>\u00100R \u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u001e\"\u0004\b@\u00100¨\u0006_"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/TenureDetail;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "Landroid/os/Parcelable;", "apr", "", "processingFee", "", SDKConstants.KEY_TENURE, "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Tenure;", "effectiveAmount", "loanAmount", SDKConstants.KEY_ORIGINAL_AMOUNT, SDKConstants.KEY_PAYABLE_AMOUNT, "totalPayableAmount", "planId", "items", "", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Item;", "unifiedGratifications", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications;", "totalEmiAmount", "totalEmiInterest", "subventionType", "unifiedEmiType", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Tenure;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "getApr", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getProcessingFee", "()Ljava/lang/String;", "getTenure", "()Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Tenure;", "setTenure", "(Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Tenure;)V", "getEffectiveAmount", "setEffectiveAmount", "(Ljava/lang/Double;)V", "getLoanAmount", "setLoanAmount", "getOriginalAmount", "setOriginalAmount", "getPayableAmount", "setPayableAmount", "getTotalPayableAmount", "setTotalPayableAmount", "getPlanId", "setPlanId", "(Ljava/lang/String;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getUnifiedGratifications", "()Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications;", "setUnifiedGratifications", "(Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications;)V", "getTotalEmiAmount", "setTotalEmiAmount", "getTotalEmiInterest", "setTotalEmiInterest", "getSubventionType", "setSubventionType", "getUnifiedEmiType", "setUnifiedEmiType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/Double;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Tenure;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/TenureDetail;", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TenureDetail extends BaseDataModel implements Parcelable {

    @SerializedName("apr")
    private final Double apr;

    @SerializedName("effectiveAmount")
    private Double effectiveAmount;

    @SerializedName("items")
    private List<Item> items;

    @SerializedName("loanAmount")
    private Double loanAmount;

    @SerializedName(SDKConstants.KEY_ORIGINAL_AMOUNT)
    private Double originalAmount;

    @SerializedName(SDKConstants.KEY_PAYABLE_AMOUNT)
    private Double payableAmount;

    @SerializedName("planId")
    private String planId;

    @SerializedName("processingFee")
    private final String processingFee;

    @SerializedName("unifiedSubventionType")
    private String subventionType;

    @SerializedName(SDKConstants.KEY_TENURE)
    private Tenure tenure;

    @SerializedName("totalEmiAmount")
    private Double totalEmiAmount;

    @SerializedName("totalEmiInterest")
    private Double totalEmiInterest;

    @SerializedName("totalPayableAmount")
    private Double totalPayableAmount;

    @SerializedName("unifiedEmiType")
    private String unifiedEmiType;

    @SerializedName("unifiedGratifications")
    private UnifiedGratifications unifiedGratifications;
    public static final Parcelable.Creator<TenureDetail> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TenureDetail> {
        @Override // android.os.Parcelable.Creator
        public final TenureDetail createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string = parcel.readString();
            Tenure tenure = (Tenure) parcel.readSerializable();
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf3 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf4 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf5 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf6 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i10 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList2.add(parcel.readSerializable());
                }
                arrayList = arrayList2;
            }
            return new TenureDetail(dValueOf, string, tenure, dValueOf2, dValueOf3, dValueOf4, dValueOf5, dValueOf6, string2, arrayList, parcel.readInt() == 0 ? null : UnifiedGratifications.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null, parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final TenureDetail[] newArray(int i10) {
            return new TenureDetail[i10];
        }
    }

    public TenureDetail(Double d10, String str, Tenure tenure, Double d11, Double d12, Double d13, Double d14, Double d15, String str2, List<Item> list, UnifiedGratifications unifiedGratifications, Double d16, Double d17, String str3, String str4) {
        this.apr = d10;
        this.processingFee = str;
        this.tenure = tenure;
        this.effectiveAmount = d11;
        this.loanAmount = d12;
        this.originalAmount = d13;
        this.payableAmount = d14;
        this.totalPayableAmount = d15;
        this.planId = str2;
        this.items = list;
        this.unifiedGratifications = unifiedGratifications;
        this.totalEmiAmount = d16;
        this.totalEmiInterest = d17;
        this.subventionType = str3;
        this.unifiedEmiType = str4;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getApr() {
        return this.apr;
    }

    public final List<Item> component10() {
        return this.items;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final UnifiedGratifications getUnifiedGratifications() {
        return this.unifiedGratifications;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Double getTotalEmiAmount() {
        return this.totalEmiAmount;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getTotalEmiInterest() {
        return this.totalEmiInterest;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSubventionType() {
        return this.subventionType;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getUnifiedEmiType() {
        return this.unifiedEmiType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProcessingFee() {
        return this.processingFee;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Tenure getTenure() {
        return this.tenure;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getEffectiveAmount() {
        return this.effectiveAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getLoanAmount() {
        return this.loanAmount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getOriginalAmount() {
        return this.originalAmount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getPayableAmount() {
        return this.payableAmount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getTotalPayableAmount() {
        return this.totalPayableAmount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    public final TenureDetail copy(Double apr, String processingFee, Tenure tenure, Double effectiveAmount, Double loanAmount, Double originalAmount, Double payableAmount, Double totalPayableAmount, String planId, List<Item> items, UnifiedGratifications unifiedGratifications, Double totalEmiAmount, Double totalEmiInterest, String subventionType, String unifiedEmiType) {
        return new TenureDetail(apr, processingFee, tenure, effectiveAmount, loanAmount, originalAmount, payableAmount, totalPayableAmount, planId, items, unifiedGratifications, totalEmiAmount, totalEmiInterest, subventionType, unifiedEmiType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenureDetail)) {
            return false;
        }
        TenureDetail tenureDetail = (TenureDetail) other;
        return Intrinsics.areEqual((Object) this.apr, (Object) tenureDetail.apr) && Intrinsics.areEqual(this.processingFee, tenureDetail.processingFee) && Intrinsics.areEqual(this.tenure, tenureDetail.tenure) && Intrinsics.areEqual((Object) this.effectiveAmount, (Object) tenureDetail.effectiveAmount) && Intrinsics.areEqual((Object) this.loanAmount, (Object) tenureDetail.loanAmount) && Intrinsics.areEqual((Object) this.originalAmount, (Object) tenureDetail.originalAmount) && Intrinsics.areEqual((Object) this.payableAmount, (Object) tenureDetail.payableAmount) && Intrinsics.areEqual((Object) this.totalPayableAmount, (Object) tenureDetail.totalPayableAmount) && Intrinsics.areEqual(this.planId, tenureDetail.planId) && Intrinsics.areEqual(this.items, tenureDetail.items) && Intrinsics.areEqual(this.unifiedGratifications, tenureDetail.unifiedGratifications) && Intrinsics.areEqual((Object) this.totalEmiAmount, (Object) tenureDetail.totalEmiAmount) && Intrinsics.areEqual((Object) this.totalEmiInterest, (Object) tenureDetail.totalEmiInterest) && Intrinsics.areEqual(this.subventionType, tenureDetail.subventionType) && Intrinsics.areEqual(this.unifiedEmiType, tenureDetail.unifiedEmiType);
    }

    public final Double getApr() {
        return this.apr;
    }

    public final Double getEffectiveAmount() {
        return this.effectiveAmount;
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final Double getLoanAmount() {
        return this.loanAmount;
    }

    public final Double getOriginalAmount() {
        return this.originalAmount;
    }

    public final Double getPayableAmount() {
        return this.payableAmount;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final String getProcessingFee() {
        return this.processingFee;
    }

    public final String getSubventionType() {
        return this.subventionType;
    }

    public final Tenure getTenure() {
        return this.tenure;
    }

    public final Double getTotalEmiAmount() {
        return this.totalEmiAmount;
    }

    public final Double getTotalEmiInterest() {
        return this.totalEmiInterest;
    }

    public final Double getTotalPayableAmount() {
        return this.totalPayableAmount;
    }

    public final String getUnifiedEmiType() {
        return this.unifiedEmiType;
    }

    public final UnifiedGratifications getUnifiedGratifications() {
        return this.unifiedGratifications;
    }

    public int hashCode() {
        Double d10 = this.apr;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        String str = this.processingFee;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Tenure tenure = this.tenure;
        int iHashCode3 = (iHashCode2 + (tenure == null ? 0 : tenure.hashCode())) * 31;
        Double d11 = this.effectiveAmount;
        int iHashCode4 = (iHashCode3 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.loanAmount;
        int iHashCode5 = (iHashCode4 + (d12 == null ? 0 : d12.hashCode())) * 31;
        Double d13 = this.originalAmount;
        int iHashCode6 = (iHashCode5 + (d13 == null ? 0 : d13.hashCode())) * 31;
        Double d14 = this.payableAmount;
        int iHashCode7 = (iHashCode6 + (d14 == null ? 0 : d14.hashCode())) * 31;
        Double d15 = this.totalPayableAmount;
        int iHashCode8 = (iHashCode7 + (d15 == null ? 0 : d15.hashCode())) * 31;
        String str2 = this.planId;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Item> list = this.items;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        UnifiedGratifications unifiedGratifications = this.unifiedGratifications;
        int iHashCode11 = (iHashCode10 + (unifiedGratifications == null ? 0 : unifiedGratifications.hashCode())) * 31;
        Double d16 = this.totalEmiAmount;
        int iHashCode12 = (iHashCode11 + (d16 == null ? 0 : d16.hashCode())) * 31;
        Double d17 = this.totalEmiInterest;
        int iHashCode13 = (iHashCode12 + (d17 == null ? 0 : d17.hashCode())) * 31;
        String str3 = this.subventionType;
        int iHashCode14 = (iHashCode13 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.unifiedEmiType;
        return iHashCode14 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setEffectiveAmount(Double d10) {
        this.effectiveAmount = d10;
    }

    public final void setItems(List<Item> list) {
        this.items = list;
    }

    public final void setLoanAmount(Double d10) {
        this.loanAmount = d10;
    }

    public final void setOriginalAmount(Double d10) {
        this.originalAmount = d10;
    }

    public final void setPayableAmount(Double d10) {
        this.payableAmount = d10;
    }

    public final void setPlanId(String str) {
        this.planId = str;
    }

    public final void setSubventionType(String str) {
        this.subventionType = str;
    }

    public final void setTenure(Tenure tenure) {
        this.tenure = tenure;
    }

    public final void setTotalEmiAmount(Double d10) {
        this.totalEmiAmount = d10;
    }

    public final void setTotalEmiInterest(Double d10) {
        this.totalEmiInterest = d10;
    }

    public final void setTotalPayableAmount(Double d10) {
        this.totalPayableAmount = d10;
    }

    public final void setUnifiedEmiType(String str) {
        this.unifiedEmiType = str;
    }

    public final void setUnifiedGratifications(UnifiedGratifications unifiedGratifications) {
        this.unifiedGratifications = unifiedGratifications;
    }

    public String toString() {
        return "TenureDetail(apr=" + this.apr + ", processingFee=" + this.processingFee + ", tenure=" + this.tenure + ", effectiveAmount=" + this.effectiveAmount + ", loanAmount=" + this.loanAmount + ", originalAmount=" + this.originalAmount + ", payableAmount=" + this.payableAmount + ", totalPayableAmount=" + this.totalPayableAmount + ", planId=" + this.planId + ", items=" + this.items + ", unifiedGratifications=" + this.unifiedGratifications + ", totalEmiAmount=" + this.totalEmiAmount + ", totalEmiInterest=" + this.totalEmiInterest + ", subventionType=" + this.subventionType + ", unifiedEmiType=" + this.unifiedEmiType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Double d10 = this.apr;
        if (d10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d10.doubleValue());
        }
        dest.writeString(this.processingFee);
        dest.writeSerializable(this.tenure);
        Double d11 = this.effectiveAmount;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        Double d12 = this.loanAmount;
        if (d12 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d12.doubleValue());
        }
        Double d13 = this.originalAmount;
        if (d13 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d13.doubleValue());
        }
        Double d14 = this.payableAmount;
        if (d14 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d14.doubleValue());
        }
        Double d15 = this.totalPayableAmount;
        if (d15 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d15.doubleValue());
        }
        dest.writeString(this.planId);
        List<Item> list = this.items;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Item> it2 = list.iterator();
            while (it2.hasNext()) {
                dest.writeSerializable(it2.next());
            }
        }
        UnifiedGratifications unifiedGratifications = this.unifiedGratifications;
        if (unifiedGratifications == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            unifiedGratifications.writeToParcel(dest, flags);
        }
        Double d16 = this.totalEmiAmount;
        if (d16 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d16.doubleValue());
        }
        Double d17 = this.totalEmiInterest;
        if (d17 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d17.doubleValue());
        }
        dest.writeString(this.subventionType);
        dest.writeString(this.unifiedEmiType);
    }
}
