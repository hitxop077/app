package net.one97.paytm.pluginupi.common.model.transaction;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BS\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003Jj\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010%J\u0006\u0010&\u001a\u00020'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020'HÖ\u0001J\t\u0010-\u001a\u00020\u0006HÖ\u0001J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020'R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0015\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012¨\u00063"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/PromoOfferInfo;", "Landroid/os/Parcelable;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "id", "", "displayText", "type", "percentage", "", p497q7.SFMiYa.WX_MAX_LIMIT, "dynamicText", "mov", "tnc", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDisplayText", "getType", "getPercentage", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMaxLimit", "getDynamicText", "getMov", "getTnc", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/PromoOfferInfo;", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PromoOfferInfo extends IJRPaytmDataModel implements Parcelable, IJRDataModel, Cloneable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<PromoOfferInfo> CREATOR = new MY3jR();
    private final String displayText;
    private final String dynamicText;
    private final String id;
    private final Double maxLimit;
    private final Double mov;
    private final Double percentage;
    private final String tnc;
    private final String type;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PromoOfferInfo[] newArray(int i10) {
            return new PromoOfferInfo[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PromoOfferInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PromoOfferInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null, parcel.readString());
        }
    }

    public PromoOfferInfo(String id2, String displayText, String str, Double d10, Double d11, String str2, Double d12, String str3) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        this.id = id2;
        this.displayText = displayText;
        this.type = str;
        this.percentage = d10;
        this.maxLimit = d11;
        this.dynamicText = str2;
        this.mov = d12;
        this.tnc = str3;
    }

    public static /* synthetic */ PromoOfferInfo copy$default(PromoOfferInfo promoOfferInfo, String str, String str2, String str3, Double d10, Double d11, String str4, Double d12, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = promoOfferInfo.id;
        }
        if ((i10 & 2) != 0) {
            str2 = promoOfferInfo.displayText;
        }
        if ((i10 & 4) != 0) {
            str3 = promoOfferInfo.type;
        }
        if ((i10 & 8) != 0) {
            d10 = promoOfferInfo.percentage;
        }
        if ((i10 & 16) != 0) {
            d11 = promoOfferInfo.maxLimit;
        }
        if ((i10 & 32) != 0) {
            str4 = promoOfferInfo.dynamicText;
        }
        if ((i10 & 64) != 0) {
            d12 = promoOfferInfo.mov;
        }
        if ((i10 & 128) != 0) {
            str5 = promoOfferInfo.tnc;
        }
        Double d13 = d12;
        String str6 = str5;
        Double d14 = d11;
        String str7 = str4;
        return promoOfferInfo.copy(str, str2, str3, d10, d14, str7, d13, str6);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayText() {
        return this.displayText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getPercentage() {
        return this.percentage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getMaxLimit() {
        return this.maxLimit;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDynamicText() {
        return this.dynamicText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getMov() {
        return this.mov;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTnc() {
        return this.tnc;
    }

    public final PromoOfferInfo copy(String id2, String displayText, String type, Double percentage, Double maxLimit, String dynamicText, Double mov, String tnc) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        return new PromoOfferInfo(id2, displayText, type, percentage, maxLimit, dynamicText, mov, tnc);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromoOfferInfo)) {
            return false;
        }
        PromoOfferInfo promoOfferInfo = (PromoOfferInfo) other;
        return Intrinsics.areEqual(this.id, promoOfferInfo.id) && Intrinsics.areEqual(this.displayText, promoOfferInfo.displayText) && Intrinsics.areEqual(this.type, promoOfferInfo.type) && Intrinsics.areEqual((Object) this.percentage, (Object) promoOfferInfo.percentage) && Intrinsics.areEqual((Object) this.maxLimit, (Object) promoOfferInfo.maxLimit) && Intrinsics.areEqual(this.dynamicText, promoOfferInfo.dynamicText) && Intrinsics.areEqual((Object) this.mov, (Object) promoOfferInfo.mov) && Intrinsics.areEqual(this.tnc, promoOfferInfo.tnc);
    }

    public final String getDisplayText() {
        return this.displayText;
    }

    public final String getDynamicText() {
        return this.dynamicText;
    }

    public final String getId() {
        return this.id;
    }

    public final Double getMaxLimit() {
        return this.maxLimit;
    }

    public final Double getMov() {
        return this.mov;
    }

    public final Double getPercentage() {
        return this.percentage;
    }

    public final String getTnc() {
        return this.tnc;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.displayText.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d10 = this.percentage;
        int iHashCode3 = (iHashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.maxLimit;
        int iHashCode4 = (iHashCode3 + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str2 = this.dynamicText;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d12 = this.mov;
        int iHashCode6 = (iHashCode5 + (d12 == null ? 0 : d12.hashCode())) * 31;
        String str3 = this.tnc;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "PromoOfferInfo(id=" + this.id + ", displayText=" + this.displayText + ", type=" + this.type + ", percentage=" + this.percentage + ", maxLimit=" + this.maxLimit + ", dynamicText=" + this.dynamicText + ", mov=" + this.mov + ", tnc=" + this.tnc + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.displayText);
        dest.writeString(this.type);
        Double d10 = this.percentage;
        if (d10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d10.doubleValue());
        }
        Double d11 = this.maxLimit;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        dest.writeString(this.dynamicText);
        Double d12 = this.mov;
        if (d12 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d12.doubleValue());
        }
        dest.writeString(this.tnc);
    }
}
