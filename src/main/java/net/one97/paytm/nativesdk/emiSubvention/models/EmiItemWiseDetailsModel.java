package net.one97.paytm.nativesdk.emiSubvention.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B©\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0011\u0012\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0007HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010?\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010@\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010A\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010'J\u001d\u0010B\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0011HÆ\u0003J\u001d\u0010C\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0011HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jº\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00112\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010FJ\u0006\u0010G\u001a\u00020HJ\u0013\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010LHÖ\u0003J\t\u0010M\u001a\u00020HHÖ\u0001J\t\u0010N\u001a\u00020\u0003HÖ\u0001J\u0016\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020HR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b-\u0010'\"\u0004\b.\u0010)R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b/\u0010'\"\u0004\b0\u0010)R.\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R.\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00102\"\u0004\b6\u00104R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0017\"\u0004\b8\u0010\u0019¨\u0006T"}, d2 = {"Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiItemWiseDetailsModel;", "Landroid/os/Parcelable;", "itemName", "", "price", SDKConstants.KEY_PAYABLE_AMOUNT, "emiType", "Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiType;", "subventionType", "Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;", "bankOfferDiscount", "", "bankOfferCashback", "subventionOfferDiscount", "subventionOfferCashback", "emiOfferId", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "bankOfferIds", "effectiveAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiType;Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;)V", "getItemName", "()Ljava/lang/String;", "setItemName", "(Ljava/lang/String;)V", "getPrice", "setPrice", "getPayableAmount", "setPayableAmount", "getEmiType", "()Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiType;", "setEmiType", "(Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiType;)V", "getSubventionType", "()Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;", "setSubventionType", "(Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;)V", "getBankOfferDiscount", "()Ljava/lang/Double;", "setBankOfferDiscount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getBankOfferCashback", "setBankOfferCashback", "getSubventionOfferDiscount", "setSubventionOfferDiscount", "getSubventionOfferCashback", "setSubventionOfferCashback", "getEmiOfferId", "()Ljava/util/ArrayList;", "setEmiOfferId", "(Ljava/util/ArrayList;)V", "getBankOfferIds", "setBankOfferIds", "getEffectiveAmount", "setEffectiveAmount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiType;Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiItemWiseDetailsModel;", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EmiItemWiseDetailsModel implements Parcelable {
    private Double bankOfferCashback;
    private Double bankOfferDiscount;
    private ArrayList<String> bankOfferIds;
    private String effectiveAmount;
    private ArrayList<String> emiOfferId;
    private SDKConstants.EmiType emiType;
    private String itemName;
    private String payableAmount;
    private String price;
    private Double subventionOfferCashback;
    private Double subventionOfferDiscount;
    private SDKConstants.EmiSubventionType subventionType;
    public static final Parcelable.Creator<EmiItemWiseDetailsModel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<EmiItemWiseDetailsModel> {
        @Override // android.os.Parcelable.Creator
        public final EmiItemWiseDetailsModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EmiItemWiseDetailsModel(parcel.readString(), parcel.readString(), parcel.readString(), SDKConstants.EmiType.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : SDKConstants.EmiSubventionType.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null, parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final EmiItemWiseDetailsModel[] newArray(int i10) {
            return new EmiItemWiseDetailsModel[i10];
        }
    }

    public EmiItemWiseDetailsModel(String itemName, String price, String payableAmount, SDKConstants.EmiType emiType, SDKConstants.EmiSubventionType emiSubventionType, Double d10, Double d11, Double d12, Double d13, ArrayList<String> arrayList, ArrayList<String> arrayList2, String str) {
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(payableAmount, "payableAmount");
        Intrinsics.checkNotNullParameter(emiType, "emiType");
        this.itemName = itemName;
        this.price = price;
        this.payableAmount = payableAmount;
        this.emiType = emiType;
        this.subventionType = emiSubventionType;
        this.bankOfferDiscount = d10;
        this.bankOfferCashback = d11;
        this.subventionOfferDiscount = d12;
        this.subventionOfferCashback = d13;
        this.emiOfferId = arrayList;
        this.bankOfferIds = arrayList2;
        this.effectiveAmount = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EmiItemWiseDetailsModel copy$default(EmiItemWiseDetailsModel emiItemWiseDetailsModel, String str, String str2, String str3, SDKConstants.EmiType emiType, SDKConstants.EmiSubventionType emiSubventionType, Double d10, Double d11, Double d12, Double d13, ArrayList arrayList, ArrayList arrayList2, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = emiItemWiseDetailsModel.itemName;
        }
        if ((i10 & 2) != 0) {
            str2 = emiItemWiseDetailsModel.price;
        }
        if ((i10 & 4) != 0) {
            str3 = emiItemWiseDetailsModel.payableAmount;
        }
        if ((i10 & 8) != 0) {
            emiType = emiItemWiseDetailsModel.emiType;
        }
        if ((i10 & 16) != 0) {
            emiSubventionType = emiItemWiseDetailsModel.subventionType;
        }
        if ((i10 & 32) != 0) {
            d10 = emiItemWiseDetailsModel.bankOfferDiscount;
        }
        if ((i10 & 64) != 0) {
            d11 = emiItemWiseDetailsModel.bankOfferCashback;
        }
        if ((i10 & 128) != 0) {
            d12 = emiItemWiseDetailsModel.subventionOfferDiscount;
        }
        if ((i10 & 256) != 0) {
            d13 = emiItemWiseDetailsModel.subventionOfferCashback;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            arrayList = emiItemWiseDetailsModel.emiOfferId;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            arrayList2 = emiItemWiseDetailsModel.bankOfferIds;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            str4 = emiItemWiseDetailsModel.effectiveAmount;
        }
        ArrayList arrayList3 = arrayList2;
        String str5 = str4;
        Double d14 = d13;
        ArrayList arrayList4 = arrayList;
        Double d15 = d11;
        Double d16 = d12;
        SDKConstants.EmiSubventionType emiSubventionType2 = emiSubventionType;
        Double d17 = d10;
        return emiItemWiseDetailsModel.copy(str, str2, str3, emiType, emiSubventionType2, d17, d15, d16, d14, arrayList4, arrayList3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    public final ArrayList<String> component10() {
        return this.emiOfferId;
    }

    public final ArrayList<String> component11() {
        return this.bankOfferIds;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEffectiveAmount() {
        return this.effectiveAmount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPayableAmount() {
        return this.payableAmount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SDKConstants.EmiType getEmiType() {
        return this.emiType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SDKConstants.EmiSubventionType getSubventionType() {
        return this.subventionType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getBankOfferDiscount() {
        return this.bankOfferDiscount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getBankOfferCashback() {
        return this.bankOfferCashback;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getSubventionOfferDiscount() {
        return this.subventionOfferDiscount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getSubventionOfferCashback() {
        return this.subventionOfferCashback;
    }

    public final EmiItemWiseDetailsModel copy(String itemName, String price, String payableAmount, SDKConstants.EmiType emiType, SDKConstants.EmiSubventionType subventionType, Double bankOfferDiscount, Double bankOfferCashback, Double subventionOfferDiscount, Double subventionOfferCashback, ArrayList<String> emiOfferId, ArrayList<String> bankOfferIds, String effectiveAmount) {
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(payableAmount, "payableAmount");
        Intrinsics.checkNotNullParameter(emiType, "emiType");
        return new EmiItemWiseDetailsModel(itemName, price, payableAmount, emiType, subventionType, bankOfferDiscount, bankOfferCashback, subventionOfferDiscount, subventionOfferCashback, emiOfferId, bankOfferIds, effectiveAmount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmiItemWiseDetailsModel)) {
            return false;
        }
        EmiItemWiseDetailsModel emiItemWiseDetailsModel = (EmiItemWiseDetailsModel) other;
        return Intrinsics.areEqual(this.itemName, emiItemWiseDetailsModel.itemName) && Intrinsics.areEqual(this.price, emiItemWiseDetailsModel.price) && Intrinsics.areEqual(this.payableAmount, emiItemWiseDetailsModel.payableAmount) && this.emiType == emiItemWiseDetailsModel.emiType && this.subventionType == emiItemWiseDetailsModel.subventionType && Intrinsics.areEqual((Object) this.bankOfferDiscount, (Object) emiItemWiseDetailsModel.bankOfferDiscount) && Intrinsics.areEqual((Object) this.bankOfferCashback, (Object) emiItemWiseDetailsModel.bankOfferCashback) && Intrinsics.areEqual((Object) this.subventionOfferDiscount, (Object) emiItemWiseDetailsModel.subventionOfferDiscount) && Intrinsics.areEqual((Object) this.subventionOfferCashback, (Object) emiItemWiseDetailsModel.subventionOfferCashback) && Intrinsics.areEqual(this.emiOfferId, emiItemWiseDetailsModel.emiOfferId) && Intrinsics.areEqual(this.bankOfferIds, emiItemWiseDetailsModel.bankOfferIds) && Intrinsics.areEqual(this.effectiveAmount, emiItemWiseDetailsModel.effectiveAmount);
    }

    public final Double getBankOfferCashback() {
        return this.bankOfferCashback;
    }

    public final Double getBankOfferDiscount() {
        return this.bankOfferDiscount;
    }

    public final ArrayList<String> getBankOfferIds() {
        return this.bankOfferIds;
    }

    public final String getEffectiveAmount() {
        return this.effectiveAmount;
    }

    public final ArrayList<String> getEmiOfferId() {
        return this.emiOfferId;
    }

    public final SDKConstants.EmiType getEmiType() {
        return this.emiType;
    }

    public final String getItemName() {
        return this.itemName;
    }

    public final String getPayableAmount() {
        return this.payableAmount;
    }

    public final String getPrice() {
        return this.price;
    }

    public final Double getSubventionOfferCashback() {
        return this.subventionOfferCashback;
    }

    public final Double getSubventionOfferDiscount() {
        return this.subventionOfferDiscount;
    }

    public final SDKConstants.EmiSubventionType getSubventionType() {
        return this.subventionType;
    }

    public int hashCode() {
        int iHashCode = ((((((this.itemName.hashCode() * 31) + this.price.hashCode()) * 31) + this.payableAmount.hashCode()) * 31) + this.emiType.hashCode()) * 31;
        SDKConstants.EmiSubventionType emiSubventionType = this.subventionType;
        int iHashCode2 = (iHashCode + (emiSubventionType == null ? 0 : emiSubventionType.hashCode())) * 31;
        Double d10 = this.bankOfferDiscount;
        int iHashCode3 = (iHashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.bankOfferCashback;
        int iHashCode4 = (iHashCode3 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.subventionOfferDiscount;
        int iHashCode5 = (iHashCode4 + (d12 == null ? 0 : d12.hashCode())) * 31;
        Double d13 = this.subventionOfferCashback;
        int iHashCode6 = (iHashCode5 + (d13 == null ? 0 : d13.hashCode())) * 31;
        ArrayList<String> arrayList = this.emiOfferId;
        int iHashCode7 = (iHashCode6 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.bankOfferIds;
        int iHashCode8 = (iHashCode7 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        String str = this.effectiveAmount;
        return iHashCode8 + (str != null ? str.hashCode() : 0);
    }

    public final void setBankOfferCashback(Double d10) {
        this.bankOfferCashback = d10;
    }

    public final void setBankOfferDiscount(Double d10) {
        this.bankOfferDiscount = d10;
    }

    public final void setBankOfferIds(ArrayList<String> arrayList) {
        this.bankOfferIds = arrayList;
    }

    public final void setEffectiveAmount(String str) {
        this.effectiveAmount = str;
    }

    public final void setEmiOfferId(ArrayList<String> arrayList) {
        this.emiOfferId = arrayList;
    }

    public final void setEmiType(SDKConstants.EmiType emiType) {
        Intrinsics.checkNotNullParameter(emiType, "<set-?>");
        this.emiType = emiType;
    }

    public final void setItemName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemName = str;
    }

    public final void setPayableAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payableAmount = str;
    }

    public final void setPrice(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.price = str;
    }

    public final void setSubventionOfferCashback(Double d10) {
        this.subventionOfferCashback = d10;
    }

    public final void setSubventionOfferDiscount(Double d10) {
        this.subventionOfferDiscount = d10;
    }

    public final void setSubventionType(SDKConstants.EmiSubventionType emiSubventionType) {
        this.subventionType = emiSubventionType;
    }

    public String toString() {
        return "EmiItemWiseDetailsModel(itemName=" + this.itemName + ", price=" + this.price + ", payableAmount=" + this.payableAmount + ", emiType=" + this.emiType + ", subventionType=" + this.subventionType + ", bankOfferDiscount=" + this.bankOfferDiscount + ", bankOfferCashback=" + this.bankOfferCashback + ", subventionOfferDiscount=" + this.subventionOfferDiscount + ", subventionOfferCashback=" + this.subventionOfferCashback + ", emiOfferId=" + this.emiOfferId + ", bankOfferIds=" + this.bankOfferIds + ", effectiveAmount=" + this.effectiveAmount + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.itemName);
        dest.writeString(this.price);
        dest.writeString(this.payableAmount);
        dest.writeString(this.emiType.name());
        SDKConstants.EmiSubventionType emiSubventionType = this.subventionType;
        if (emiSubventionType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(emiSubventionType.name());
        }
        Double d10 = this.bankOfferDiscount;
        if (d10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d10.doubleValue());
        }
        Double d11 = this.bankOfferCashback;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        Double d12 = this.subventionOfferDiscount;
        if (d12 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d12.doubleValue());
        }
        Double d13 = this.subventionOfferCashback;
        if (d13 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d13.doubleValue());
        }
        dest.writeStringList(this.emiOfferId);
        dest.writeStringList(this.bankOfferIds);
        dest.writeString(this.effectiveAmount);
    }

    public /* synthetic */ EmiItemWiseDetailsModel(String str, String str2, String str3, SDKConstants.EmiType emiType, SDKConstants.EmiSubventionType emiSubventionType, Double d10, Double d11, Double d12, Double d13, ArrayList arrayList, ArrayList arrayList2, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, emiType, emiSubventionType, (i10 & 32) != 0 ? null : d10, (i10 & 64) != 0 ? null : d11, (i10 & 128) != 0 ? null : d12, (i10 & 256) != 0 ? null : d13, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : arrayList, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : arrayList2, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str4);
    }
}
