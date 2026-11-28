package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJB\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u001fR\"\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u001f¨\u0006("}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/N1vNRFSd;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "", "amountPayableInINR", "merchantPayableAmount", "merchantCurrency", "fX", "mkup", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/N1vNRFSd;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAmountPayableInINR", "setAmountPayableInINR", "(Ljava/lang/String;)V", "getMerchantPayableAmount", "setMerchantPayableAmount", "getMerchantCurrency", "setMerchantCurrency", "getFX", "setFX", "getMkup", "setMkup", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CurrencyConversionInfo extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable {
    public static final int $stable = 8;

    @SerializedName("amountPayableInINR")
    private String amountPayableInINR;

    @SerializedName("fx")
    private String fX;

    @SerializedName("merchantCurrency")
    private String merchantCurrency;

    @SerializedName("merchantPayableAmount")
    private String merchantPayableAmount;

    @SerializedName("mkup")
    private String mkup;

    public CurrencyConversionInfo(String amountPayableInINR, String merchantPayableAmount, String merchantCurrency, String fX, String mkup) {
        Intrinsics.checkNotNullParameter(amountPayableInINR, "amountPayableInINR");
        Intrinsics.checkNotNullParameter(merchantPayableAmount, "merchantPayableAmount");
        Intrinsics.checkNotNullParameter(merchantCurrency, "merchantCurrency");
        Intrinsics.checkNotNullParameter(fX, "fX");
        Intrinsics.checkNotNullParameter(mkup, "mkup");
        this.amountPayableInINR = amountPayableInINR;
        this.merchantPayableAmount = merchantPayableAmount;
        this.merchantCurrency = merchantCurrency;
        this.fX = fX;
        this.mkup = mkup;
    }

    public static /* synthetic */ CurrencyConversionInfo copy$default(CurrencyConversionInfo currencyConversionInfo, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = currencyConversionInfo.amountPayableInINR;
        }
        if ((i10 & 2) != 0) {
            str2 = currencyConversionInfo.merchantPayableAmount;
        }
        if ((i10 & 4) != 0) {
            str3 = currencyConversionInfo.merchantCurrency;
        }
        if ((i10 & 8) != 0) {
            str4 = currencyConversionInfo.fX;
        }
        if ((i10 & 16) != 0) {
            str5 = currencyConversionInfo.mkup;
        }
        String str6 = str5;
        String str7 = str3;
        return currencyConversionInfo.copy(str, str2, str7, str4, str6);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAmountPayableInINR() {
        return this.amountPayableInINR;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMerchantPayableAmount() {
        return this.merchantPayableAmount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMerchantCurrency() {
        return this.merchantCurrency;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFX() {
        return this.fX;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMkup() {
        return this.mkup;
    }

    public final CurrencyConversionInfo copy(String amountPayableInINR, String merchantPayableAmount, String merchantCurrency, String fX, String mkup) {
        Intrinsics.checkNotNullParameter(amountPayableInINR, "amountPayableInINR");
        Intrinsics.checkNotNullParameter(merchantPayableAmount, "merchantPayableAmount");
        Intrinsics.checkNotNullParameter(merchantCurrency, "merchantCurrency");
        Intrinsics.checkNotNullParameter(fX, "fX");
        Intrinsics.checkNotNullParameter(mkup, "mkup");
        return new CurrencyConversionInfo(amountPayableInINR, merchantPayableAmount, merchantCurrency, fX, mkup);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrencyConversionInfo)) {
            return false;
        }
        CurrencyConversionInfo currencyConversionInfo = (CurrencyConversionInfo) other;
        return Intrinsics.areEqual(this.amountPayableInINR, currencyConversionInfo.amountPayableInINR) && Intrinsics.areEqual(this.merchantPayableAmount, currencyConversionInfo.merchantPayableAmount) && Intrinsics.areEqual(this.merchantCurrency, currencyConversionInfo.merchantCurrency) && Intrinsics.areEqual(this.fX, currencyConversionInfo.fX) && Intrinsics.areEqual(this.mkup, currencyConversionInfo.mkup);
    }

    public final String getAmountPayableInINR() {
        return this.amountPayableInINR;
    }

    public final String getFX() {
        return this.fX;
    }

    public final String getMerchantCurrency() {
        return this.merchantCurrency;
    }

    public final String getMerchantPayableAmount() {
        return this.merchantPayableAmount;
    }

    public final String getMkup() {
        return this.mkup;
    }

    public int hashCode() {
        return (((((((this.amountPayableInINR.hashCode() * 31) + this.merchantPayableAmount.hashCode()) * 31) + this.merchantCurrency.hashCode()) * 31) + this.fX.hashCode()) * 31) + this.mkup.hashCode();
    }

    public final void setAmountPayableInINR(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amountPayableInINR = str;
    }

    public final void setFX(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fX = str;
    }

    public final void setMerchantCurrency(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.merchantCurrency = str;
    }

    public final void setMerchantPayableAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.merchantPayableAmount = str;
    }

    public final void setMkup(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mkup = str;
    }

    public String toString() {
        return "CurrencyConversionInfo(amountPayableInINR=" + this.amountPayableInINR + ", merchantPayableAmount=" + this.merchantPayableAmount + ", merchantCurrency=" + this.merchantCurrency + ", fX=" + this.fX + ", mkup=" + this.mkup + ")";
    }
}
