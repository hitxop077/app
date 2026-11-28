package com.paytmbank.ppssdk;

import M8.C5n1dZn;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytmbank.ppssdk.g, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b¨\u0006\""}, d2 = {"Lcom/paytmbank/ppssdk/g;", "Landroid/os/Parcelable;", "Lcom/paytmbank/ppssdk/T;", "njNibPNp", "Lcom/paytmbank/ppssdk/T;", "zDWsfFRp", "()Lcom/paytmbank/ppssdk/T;", "setUpi", "(Lcom/paytmbank/ppssdk/T;)V", SDKConstants.GA_KEY_UPI, "vo5p9AUA", "ivfTYNl", "setUpiCC", "UpiCC", "gmzPK", "osx7Pl0E", "setUpiLite", "UpiLite", "zYD7SXW6", "dUI84", "setWallet", "Wallet", "xINpNt2d", "aXYSYCVY", "setImpsNeftXfer", "ImpsNeftXfer", "fdmP9GD", "eszJ2B0a", "setCardPostpayEmiNB", "CardPostpayEmiNB", "vskcqLTQ", "eLbhX59K", "setPpblNetbanking", "PpblNetbanking", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankMTPpsInstrumnetDataModel implements Parcelable {
    public static final Parcelable.Creator<BankMTPpsInstrumnetDataModel> CREATOR = new C5n1dZn();

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    @SerializedName("CardPostpayEmiNB")
    private BankPPSMTPaymentInstrumnetItem CardPostpayEmiNB;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    @SerializedName("UpiLite")
    private BankPPSMTPaymentInstrumnetItem UpiLite;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    @SerializedName(SDKConstants.GA_KEY_UPI)
    private BankPPSMTPaymentInstrumnetItem Upi;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    @SerializedName("UpiCC")
    private BankPPSMTPaymentInstrumnetItem UpiCC;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    @SerializedName("PpblNetbanking")
    private BankPPSMTPaymentInstrumnetItem PpblNetbanking;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    @SerializedName("ImpsNeftXfer")
    private BankPPSMTPaymentInstrumnetItem ImpsNeftXfer;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    @SerializedName("Wallet")
    private BankPPSMTPaymentInstrumnetItem Wallet;

    public BankMTPpsInstrumnetDataModel() {
        this(null, null, null, null, null, null, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final BankPPSMTPaymentInstrumnetItem getImpsNeftXfer() {
        return this.ImpsNeftXfer;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final BankPPSMTPaymentInstrumnetItem getWallet() {
        return this.Wallet;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final BankPPSMTPaymentInstrumnetItem getPpblNetbanking() {
        return this.PpblNetbanking;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BankMTPpsInstrumnetDataModel)) {
            return false;
        }
        BankMTPpsInstrumnetDataModel bankMTPpsInstrumnetDataModel = (BankMTPpsInstrumnetDataModel) obj;
        return Intrinsics.areEqual(this.Upi, bankMTPpsInstrumnetDataModel.Upi) && Intrinsics.areEqual(this.UpiCC, bankMTPpsInstrumnetDataModel.UpiCC) && Intrinsics.areEqual(this.UpiLite, bankMTPpsInstrumnetDataModel.UpiLite) && Intrinsics.areEqual(this.Wallet, bankMTPpsInstrumnetDataModel.Wallet) && Intrinsics.areEqual(this.ImpsNeftXfer, bankMTPpsInstrumnetDataModel.ImpsNeftXfer) && Intrinsics.areEqual(this.CardPostpayEmiNB, bankMTPpsInstrumnetDataModel.CardPostpayEmiNB) && Intrinsics.areEqual(this.PpblNetbanking, bankMTPpsInstrumnetDataModel.PpblNetbanking);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final BankPPSMTPaymentInstrumnetItem getCardPostpayEmiNB() {
        return this.CardPostpayEmiNB;
    }

    public final int hashCode() {
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem = this.Upi;
        int iHashCode = (bankPPSMTPaymentInstrumnetItem == null ? 0 : bankPPSMTPaymentInstrumnetItem.hashCode()) * 31;
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem2 = this.UpiCC;
        int iHashCode2 = (iHashCode + (bankPPSMTPaymentInstrumnetItem2 == null ? 0 : bankPPSMTPaymentInstrumnetItem2.hashCode())) * 31;
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem3 = this.UpiLite;
        int iHashCode3 = (iHashCode2 + (bankPPSMTPaymentInstrumnetItem3 == null ? 0 : bankPPSMTPaymentInstrumnetItem3.hashCode())) * 31;
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem4 = this.Wallet;
        int iHashCode4 = (iHashCode3 + (bankPPSMTPaymentInstrumnetItem4 == null ? 0 : bankPPSMTPaymentInstrumnetItem4.hashCode())) * 31;
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem5 = this.ImpsNeftXfer;
        int iHashCode5 = (iHashCode4 + (bankPPSMTPaymentInstrumnetItem5 == null ? 0 : bankPPSMTPaymentInstrumnetItem5.hashCode())) * 31;
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem6 = this.CardPostpayEmiNB;
        int iHashCode6 = (iHashCode5 + (bankPPSMTPaymentInstrumnetItem6 == null ? 0 : bankPPSMTPaymentInstrumnetItem6.hashCode())) * 31;
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem7 = this.PpblNetbanking;
        return iHashCode6 + (bankPPSMTPaymentInstrumnetItem7 != null ? bankPPSMTPaymentInstrumnetItem7.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final BankPPSMTPaymentInstrumnetItem getUpiCC() {
        return this.UpiCC;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final BankPPSMTPaymentInstrumnetItem getUpiLite() {
        return this.UpiLite;
    }

    public final String toString() {
        return "BankMTPpsInstrumnetDataModel(Upi=" + this.Upi + ", UpiCC=" + this.UpiCC + ", UpiLite=" + this.UpiLite + ", Wallet=" + this.Wallet + ", ImpsNeftXfer=" + this.ImpsNeftXfer + ", CardPostpayEmiNB=" + this.CardPostpayEmiNB + ", PpblNetbanking=" + this.PpblNetbanking + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem = this.Upi;
        if (bankPPSMTPaymentInstrumnetItem == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSMTPaymentInstrumnetItem.writeToParcel(dest, i10);
        }
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem2 = this.UpiCC;
        if (bankPPSMTPaymentInstrumnetItem2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSMTPaymentInstrumnetItem2.writeToParcel(dest, i10);
        }
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem3 = this.UpiLite;
        if (bankPPSMTPaymentInstrumnetItem3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSMTPaymentInstrumnetItem3.writeToParcel(dest, i10);
        }
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem4 = this.Wallet;
        if (bankPPSMTPaymentInstrumnetItem4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSMTPaymentInstrumnetItem4.writeToParcel(dest, i10);
        }
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem5 = this.ImpsNeftXfer;
        if (bankPPSMTPaymentInstrumnetItem5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSMTPaymentInstrumnetItem5.writeToParcel(dest, i10);
        }
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem6 = this.CardPostpayEmiNB;
        if (bankPPSMTPaymentInstrumnetItem6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSMTPaymentInstrumnetItem6.writeToParcel(dest, i10);
        }
        BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem7 = this.PpblNetbanking;
        if (bankPPSMTPaymentInstrumnetItem7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSMTPaymentInstrumnetItem7.writeToParcel(dest, i10);
        }
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final BankPPSMTPaymentInstrumnetItem getUpi() {
        return this.Upi;
    }

    public BankMTPpsInstrumnetDataModel(BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem, BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem2, BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem3, BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem4, BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem5, BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem6, BankPPSMTPaymentInstrumnetItem bankPPSMTPaymentInstrumnetItem7) {
        this.Upi = bankPPSMTPaymentInstrumnetItem;
        this.UpiCC = bankPPSMTPaymentInstrumnetItem2;
        this.UpiLite = bankPPSMTPaymentInstrumnetItem3;
        this.Wallet = bankPPSMTPaymentInstrumnetItem4;
        this.ImpsNeftXfer = bankPPSMTPaymentInstrumnetItem5;
        this.CardPostpayEmiNB = bankPPSMTPaymentInstrumnetItem6;
        this.PpblNetbanking = bankPPSMTPaymentInstrumnetItem7;
    }
}
