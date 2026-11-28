package net.one97.paytm.pluginupi.common.model.transaction;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010 R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010 R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010 R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,¨\u00060"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/CurrencyConversionData;", "Landroid/os/Parcelable;", "", "amountInINR", "merchantPayableAmount", "merchantCurrency", "", "fX", "mkup", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DD)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "eszJ2B0a", "setAmountInINR", "(Ljava/lang/String;)V", "vo5p9AUA", "getMerchantPayableAmount", "setMerchantPayableAmount", "gmzPK", "eLbhX59K", "setMerchantCurrency", "zYD7SXW6", p497q7.SFMiYa.DEBIT_BANK, "aXYSYCVY", "()D", "setFX", "(D)V", "xINpNt2d", "zDWsfFRp", "setMkup", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CurrencyConversionData implements Parcelable {
    public static final Parcelable.Creator<CurrencyConversionData> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String merchantCurrency;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String amountInINR;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public String merchantPayableAmount;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public double mkup;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public double fX;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final CurrencyConversionData[] newArray(int i10) {
            return new CurrencyConversionData[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final CurrencyConversionData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CurrencyConversionData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readDouble());
        }
    }

    public CurrencyConversionData(String str, String str2, String merchantCurrency, double d10, double d11) {
        Intrinsics.checkNotNullParameter(merchantCurrency, "merchantCurrency");
        this.amountInINR = str;
        this.merchantPayableAmount = str2;
        this.merchantCurrency = merchantCurrency;
        this.fX = d10;
        this.mkup = d11;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final double getFX() {
        return this.fX;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getMerchantCurrency() {
        return this.merchantCurrency;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrencyConversionData)) {
            return false;
        }
        CurrencyConversionData currencyConversionData = (CurrencyConversionData) other;
        return Intrinsics.areEqual(this.amountInINR, currencyConversionData.amountInINR) && Intrinsics.areEqual(this.merchantPayableAmount, currencyConversionData.merchantPayableAmount) && Intrinsics.areEqual(this.merchantCurrency, currencyConversionData.merchantCurrency) && Double.compare(this.fX, currencyConversionData.fX) == 0 && Double.compare(this.mkup, currencyConversionData.mkup) == 0;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAmountInINR() {
        return this.amountInINR;
    }

    public int hashCode() {
        String str = this.amountInINR;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.merchantPayableAmount;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.merchantCurrency.hashCode()) * 31) + Double.hashCode(this.fX)) * 31) + Double.hashCode(this.mkup);
    }

    public String toString() {
        return "CurrencyConversionData(amountInINR=" + this.amountInINR + ", merchantPayableAmount=" + this.merchantPayableAmount + ", merchantCurrency=" + this.merchantCurrency + ", fX=" + this.fX + ", mkup=" + this.mkup + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.amountInINR);
        dest.writeString(this.merchantPayableAmount);
        dest.writeString(this.merchantCurrency);
        dest.writeDouble(this.fX);
        dest.writeDouble(this.mkup);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final double getMkup() {
        return this.mkup;
    }
}
