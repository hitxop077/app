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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJR\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b#\u0010\u0016J\u001a\u0010&\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010(\u001a\u0004\b\u0004\u0010\u0018\"\u0004\b)\u0010*R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u001a\"\u0004\b-\u0010.R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010+\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010.R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010+\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010.R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\u001e\"\u0004\b5\u00106R$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00103\u001a\u0004\b7\u0010\u001e\"\u0004\b8\u00106¨\u00069"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "Landroid/os/Parcelable;", "", "isUserConsentForIntlTxn", "", "pmsQRRequestId", "foreignAmount", "foreignCurrency", "", "markupFeesPercentage", "convergnRateInr", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Ljava/lang/Double;", "component6", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "setUserConsentForIntlTxn", "(Z)V", "Ljava/lang/String;", "getPmsQRRequestId", "setPmsQRRequestId", "(Ljava/lang/String;)V", "getForeignAmount", "setForeignAmount", "getForeignCurrency", "setForeignCurrency", "Ljava/lang/Double;", "getMarkupFeesPercentage", "setMarkupFeesPercentage", "(Ljava/lang/Double;)V", "getConvergnRateInr", "setConvergnRateInr", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginInternationalTxnReqDetails extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<UpiPluginInternationalTxnReqDetails> CREATOR = new MY3jR();

    @SerializedName("convergnRateInr")
    private Double convergnRateInr;

    @SerializedName("foreignAmount")
    private String foreignAmount;

    @SerializedName("foreignCurrency")
    private String foreignCurrency;

    @SerializedName("isUserConsentForIntlTxn")
    private boolean isUserConsentForIntlTxn;

    @SerializedName("markupFeesPercentage")
    private Double markupFeesPercentage;

    @SerializedName("pmsQRRequestId")
    private String pmsQRRequestId;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final UpiPluginInternationalTxnReqDetails[] newArray(int i10) {
            return new UpiPluginInternationalTxnReqDetails[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final UpiPluginInternationalTxnReqDetails createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UpiPluginInternationalTxnReqDetails(parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
        }
    }

    public /* synthetic */ UpiPluginInternationalTxnReqDetails(boolean z10, String str, String str2, String str3, Double d10, Double d11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, (i10 & 2) != 0 ? null : str, str2, str3, (i10 & 16) != 0 ? null : d10, (i10 & 32) != 0 ? null : d11);
    }

    public static /* synthetic */ UpiPluginInternationalTxnReqDetails copy$default(UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails, boolean z10, String str, String str2, String str3, Double d10, Double d11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = upiPluginInternationalTxnReqDetails.isUserConsentForIntlTxn;
        }
        if ((i10 & 2) != 0) {
            str = upiPluginInternationalTxnReqDetails.pmsQRRequestId;
        }
        if ((i10 & 4) != 0) {
            str2 = upiPluginInternationalTxnReqDetails.foreignAmount;
        }
        if ((i10 & 8) != 0) {
            str3 = upiPluginInternationalTxnReqDetails.foreignCurrency;
        }
        if ((i10 & 16) != 0) {
            d10 = upiPluginInternationalTxnReqDetails.markupFeesPercentage;
        }
        if ((i10 & 32) != 0) {
            d11 = upiPluginInternationalTxnReqDetails.convergnRateInr;
        }
        Double d12 = d10;
        Double d13 = d11;
        return upiPluginInternationalTxnReqDetails.copy(z10, str, str2, str3, d12, d13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsUserConsentForIntlTxn() {
        return this.isUserConsentForIntlTxn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPmsQRRequestId() {
        return this.pmsQRRequestId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getForeignAmount() {
        return this.foreignAmount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getForeignCurrency() {
        return this.foreignCurrency;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getMarkupFeesPercentage() {
        return this.markupFeesPercentage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getConvergnRateInr() {
        return this.convergnRateInr;
    }

    public final UpiPluginInternationalTxnReqDetails copy(boolean isUserConsentForIntlTxn, String pmsQRRequestId, String foreignAmount, String foreignCurrency, Double markupFeesPercentage, Double convergnRateInr) {
        Intrinsics.checkNotNullParameter(foreignAmount, "foreignAmount");
        Intrinsics.checkNotNullParameter(foreignCurrency, "foreignCurrency");
        return new UpiPluginInternationalTxnReqDetails(isUserConsentForIntlTxn, pmsQRRequestId, foreignAmount, foreignCurrency, markupFeesPercentage, convergnRateInr);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginInternationalTxnReqDetails)) {
            return false;
        }
        UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails = (UpiPluginInternationalTxnReqDetails) other;
        return this.isUserConsentForIntlTxn == upiPluginInternationalTxnReqDetails.isUserConsentForIntlTxn && Intrinsics.areEqual(this.pmsQRRequestId, upiPluginInternationalTxnReqDetails.pmsQRRequestId) && Intrinsics.areEqual(this.foreignAmount, upiPluginInternationalTxnReqDetails.foreignAmount) && Intrinsics.areEqual(this.foreignCurrency, upiPluginInternationalTxnReqDetails.foreignCurrency) && Intrinsics.areEqual((Object) this.markupFeesPercentage, (Object) upiPluginInternationalTxnReqDetails.markupFeesPercentage) && Intrinsics.areEqual((Object) this.convergnRateInr, (Object) upiPluginInternationalTxnReqDetails.convergnRateInr);
    }

    public final Double getConvergnRateInr() {
        return this.convergnRateInr;
    }

    public final String getForeignAmount() {
        return this.foreignAmount;
    }

    public final String getForeignCurrency() {
        return this.foreignCurrency;
    }

    public final Double getMarkupFeesPercentage() {
        return this.markupFeesPercentage;
    }

    public final String getPmsQRRequestId() {
        return this.pmsQRRequestId;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isUserConsentForIntlTxn) * 31;
        String str = this.pmsQRRequestId;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.foreignAmount.hashCode()) * 31) + this.foreignCurrency.hashCode()) * 31;
        Double d10 = this.markupFeesPercentage;
        int iHashCode3 = (iHashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.convergnRateInr;
        return iHashCode3 + (d11 != null ? d11.hashCode() : 0);
    }

    public final boolean isUserConsentForIntlTxn() {
        return this.isUserConsentForIntlTxn;
    }

    public final void setConvergnRateInr(Double d10) {
        this.convergnRateInr = d10;
    }

    public final void setForeignAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.foreignAmount = str;
    }

    public final void setForeignCurrency(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.foreignCurrency = str;
    }

    public final void setMarkupFeesPercentage(Double d10) {
        this.markupFeesPercentage = d10;
    }

    public final void setPmsQRRequestId(String str) {
        this.pmsQRRequestId = str;
    }

    public final void setUserConsentForIntlTxn(boolean z10) {
        this.isUserConsentForIntlTxn = z10;
    }

    public String toString() {
        return "UpiPluginInternationalTxnReqDetails(isUserConsentForIntlTxn=" + this.isUserConsentForIntlTxn + ", pmsQRRequestId=" + this.pmsQRRequestId + ", foreignAmount=" + this.foreignAmount + ", foreignCurrency=" + this.foreignCurrency + ", markupFeesPercentage=" + this.markupFeesPercentage + ", convergnRateInr=" + this.convergnRateInr + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isUserConsentForIntlTxn ? 1 : 0);
        dest.writeString(this.pmsQRRequestId);
        dest.writeString(this.foreignAmount);
        dest.writeString(this.foreignCurrency);
        Double d10 = this.markupFeesPercentage;
        if (d10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d10.doubleValue());
        }
        Double d11 = this.convergnRateInr;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
    }

    public UpiPluginInternationalTxnReqDetails(boolean z10, String str, String foreignAmount, String foreignCurrency, Double d10, Double d11) {
        Intrinsics.checkNotNullParameter(foreignAmount, "foreignAmount");
        Intrinsics.checkNotNullParameter(foreignCurrency, "foreignCurrency");
        this.isUserConsentForIntlTxn = z10;
        this.pmsQRRequestId = str;
        this.foreignAmount = foreignAmount;
        this.foreignCurrency = foreignCurrency;
        this.markupFeesPercentage = d10;
        this.convergnRateInr = d11;
    }
}
