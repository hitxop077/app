package com.paytmbank.ppssdk;

import M8.Kb9URZ;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.paytmbank.ppssdk.T, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR$\u0010!\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014¨\u0006\""}, d2 = {"Lcom/paytmbank/ppssdk/T;", "Landroid/os/Parcelable;", "", "njNibPNp", "Ljava/lang/String;", "eszJ2B0a", "()Ljava/lang/String;", "setCardLogoUrl", "(Ljava/lang/String;)V", "cardLogoUrl", "vo5p9AUA", "getCardLogoUrlUltra", "setCardLogoUrlUltra", "cardLogoUrlUltra", "", "gmzPK", "Ljava/lang/Boolean;", "aXYSYCVY", "()Ljava/lang/Boolean;", "setCardVisibility", "(Ljava/lang/Boolean;)V", "cardVisibility", "zYD7SXW6", "eLbhX59K", "setHeaderLogoUrl", "headerLogoUrl", "xINpNt2d", "getHeaderLogoUrlUltra", "setHeaderLogoUrlUltra", "headerLogoUrlUltra", "fdmP9GD", "zDWsfFRp", "setHeaderVisibility", "headerVisibility", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankPPSMTPaymentInstrumnetItem implements Parcelable {
    public static final Parcelable.Creator<BankPPSMTPaymentInstrumnetItem> CREATOR = new Kb9URZ();

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    @SerializedName("headerVisibility")
    private Boolean headerVisibility;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    @SerializedName("cardVisibility")
    private Boolean cardVisibility;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    @SerializedName("cardLogoUrl")
    private String cardLogoUrl;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    @SerializedName("cardLogoUrlUltra")
    private String cardLogoUrlUltra;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    @SerializedName("headerLogoUrlUltra")
    private String headerLogoUrlUltra;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    @SerializedName("headerLogoUrl")
    private String headerLogoUrl;

    public BankPPSMTPaymentInstrumnetItem() {
        this(null, null, null, null, null, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final Boolean getCardVisibility() {
        return this.cardVisibility;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getHeaderLogoUrl() {
        return this.headerLogoUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BankPPSMTPaymentInstrumnetItem)) {
            return false;
        }
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem = (BankPPSMTPaymentInstrumnetItem) obj;
        return Intrinsics.areEqual(this.cardLogoUrl, bankPPSMTPaymentInstrumnetItem.cardLogoUrl) && Intrinsics.areEqual(this.cardLogoUrlUltra, bankPPSMTPaymentInstrumnetItem.cardLogoUrlUltra) && Intrinsics.areEqual(this.cardVisibility, bankPPSMTPaymentInstrumnetItem.cardVisibility) && Intrinsics.areEqual(this.headerLogoUrl, bankPPSMTPaymentInstrumnetItem.headerLogoUrl) && Intrinsics.areEqual(this.headerLogoUrlUltra, bankPPSMTPaymentInstrumnetItem.headerLogoUrlUltra) && Intrinsics.areEqual(this.headerVisibility, bankPPSMTPaymentInstrumnetItem.headerVisibility);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getCardLogoUrl() {
        return this.cardLogoUrl;
    }

    public final int hashCode() {
        String str = this.cardLogoUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cardLogoUrlUltra;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.cardVisibility;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.headerLogoUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.headerLogoUrlUltra;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool2 = this.headerVisibility;
        return iHashCode5 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        return "BankPPSMTPaymentInstrumnetItem(cardLogoUrl=" + this.cardLogoUrl + ", cardLogoUrlUltra=" + this.cardLogoUrlUltra + ", cardVisibility=" + this.cardVisibility + ", headerLogoUrl=" + this.headerLogoUrl + ", headerLogoUrlUltra=" + this.headerLogoUrlUltra + ", headerVisibility=" + this.headerVisibility + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.cardLogoUrl);
        dest.writeString(this.cardLogoUrlUltra);
        Boolean bool = this.cardVisibility;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.headerLogoUrl);
        dest.writeString(this.headerLogoUrlUltra);
        Boolean bool2 = this.headerVisibility;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final Boolean getHeaderVisibility() {
        return this.headerVisibility;
    }

    public BankPPSMTPaymentInstrumnetItem(String str, String str2, Boolean bool, String str3, String str4, Boolean bool2) {
        this.cardLogoUrl = str;
        this.cardLogoUrlUltra = str2;
        this.cardVisibility = bool;
        this.headerLogoUrl = str3;
        this.headerLogoUrlUltra = str4;
        this.headerVisibility = bool2;
    }
}
