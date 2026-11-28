package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Hg.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJp\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010$R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010!\u001a\u0004\b%\u0010\u000e\"\u0004\b&\u0010$R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010$R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010!\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b+\u0010\u000e\"\u0004\b,\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b-\u0010\u000e\"\u0004\b.\u0010$R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b/\u0010\u000e\"\u0004\b0\u0010$R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010!\u001a\u0004\b1\u0010\u000e\"\u0004\b2\u0010$R\u0011\u00103\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00065"}, d2 = {"LHg/XbU7b;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "merchantCurrency", "merchantCurrencyValue", "userCurrencyValue", "convertedAmount", "conversionRate", "conversionFee", "conversionFeePercentage", "totalAmountPaid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LHg/XbU7b;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMerchantCurrency", "setMerchantCurrency", "(Ljava/lang/String;)V", "getMerchantCurrencyValue", "setMerchantCurrencyValue", "getUserCurrencyValue", "setUserCurrencyValue", "getConvertedAmount", "setConvertedAmount", "getConversionRate", "setConversionRate", "getConversionFee", "setConversionFee", "getConversionFeePercentage", "setConversionFeePercentage", "getTotalAmountPaid", "setTotalAmountPaid", "isEmptyContainer", "()Z", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CurrencyConversionDetailsDto extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("conversionFee")
    private String conversionFee;

    @SerializedName("conversionFeePercentage")
    private String conversionFeePercentage;

    @SerializedName("conversionRate")
    private String conversionRate;

    @SerializedName("convertedAmount")
    private String convertedAmount;

    @SerializedName("merchantCurrency")
    private String merchantCurrency;

    @SerializedName("merchantCurrencyValue")
    private String merchantCurrencyValue;

    @SerializedName("totalAmountPaid")
    private String totalAmountPaid;

    @SerializedName("userCurrencyValue")
    private String userCurrencyValue;

    public CurrencyConversionDetailsDto() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ CurrencyConversionDetailsDto copy$default(CurrencyConversionDetailsDto currencyConversionDetailsDto, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = currencyConversionDetailsDto.merchantCurrency;
        }
        if ((i10 & 2) != 0) {
            str2 = currencyConversionDetailsDto.merchantCurrencyValue;
        }
        if ((i10 & 4) != 0) {
            str3 = currencyConversionDetailsDto.userCurrencyValue;
        }
        if ((i10 & 8) != 0) {
            str4 = currencyConversionDetailsDto.convertedAmount;
        }
        if ((i10 & 16) != 0) {
            str5 = currencyConversionDetailsDto.conversionRate;
        }
        if ((i10 & 32) != 0) {
            str6 = currencyConversionDetailsDto.conversionFee;
        }
        if ((i10 & 64) != 0) {
            str7 = currencyConversionDetailsDto.conversionFeePercentage;
        }
        if ((i10 & 128) != 0) {
            str8 = currencyConversionDetailsDto.totalAmountPaid;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return currencyConversionDetailsDto.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMerchantCurrency() {
        return this.merchantCurrency;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMerchantCurrencyValue() {
        return this.merchantCurrencyValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserCurrencyValue() {
        return this.userCurrencyValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConvertedAmount() {
        return this.convertedAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConversionRate() {
        return this.conversionRate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getConversionFee() {
        return this.conversionFee;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getConversionFeePercentage() {
        return this.conversionFeePercentage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTotalAmountPaid() {
        return this.totalAmountPaid;
    }

    public final CurrencyConversionDetailsDto copy(String merchantCurrency, String merchantCurrencyValue, String userCurrencyValue, String convertedAmount, String conversionRate, String conversionFee, String conversionFeePercentage, String totalAmountPaid) {
        return new CurrencyConversionDetailsDto(merchantCurrency, merchantCurrencyValue, userCurrencyValue, convertedAmount, conversionRate, conversionFee, conversionFeePercentage, totalAmountPaid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrencyConversionDetailsDto)) {
            return false;
        }
        CurrencyConversionDetailsDto currencyConversionDetailsDto = (CurrencyConversionDetailsDto) other;
        return Intrinsics.areEqual(this.merchantCurrency, currencyConversionDetailsDto.merchantCurrency) && Intrinsics.areEqual(this.merchantCurrencyValue, currencyConversionDetailsDto.merchantCurrencyValue) && Intrinsics.areEqual(this.userCurrencyValue, currencyConversionDetailsDto.userCurrencyValue) && Intrinsics.areEqual(this.convertedAmount, currencyConversionDetailsDto.convertedAmount) && Intrinsics.areEqual(this.conversionRate, currencyConversionDetailsDto.conversionRate) && Intrinsics.areEqual(this.conversionFee, currencyConversionDetailsDto.conversionFee) && Intrinsics.areEqual(this.conversionFeePercentage, currencyConversionDetailsDto.conversionFeePercentage) && Intrinsics.areEqual(this.totalAmountPaid, currencyConversionDetailsDto.totalAmountPaid);
    }

    public final String getConversionFee() {
        return this.conversionFee;
    }

    public final String getConversionFeePercentage() {
        return this.conversionFeePercentage;
    }

    public final String getConversionRate() {
        return this.conversionRate;
    }

    public final String getConvertedAmount() {
        return this.convertedAmount;
    }

    public final String getMerchantCurrency() {
        return this.merchantCurrency;
    }

    public final String getMerchantCurrencyValue() {
        return this.merchantCurrencyValue;
    }

    public final String getTotalAmountPaid() {
        return this.totalAmountPaid;
    }

    public final String getUserCurrencyValue() {
        return this.userCurrencyValue;
    }

    public int hashCode() {
        String str = this.merchantCurrency;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.merchantCurrencyValue;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.userCurrencyValue;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.convertedAmount;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.conversionRate;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.conversionFee;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.conversionFeePercentage;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.totalAmountPaid;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final boolean isEmptyContainer() {
        return this.merchantCurrency == null && this.merchantCurrencyValue == null && this.userCurrencyValue == null && this.convertedAmount == null && this.conversionRate == null && this.conversionFee == null && this.conversionFeePercentage == null && this.totalAmountPaid == null;
    }

    public final void setConversionFee(String str) {
        this.conversionFee = str;
    }

    public final void setConversionFeePercentage(String str) {
        this.conversionFeePercentage = str;
    }

    public final void setConversionRate(String str) {
        this.conversionRate = str;
    }

    public final void setConvertedAmount(String str) {
        this.convertedAmount = str;
    }

    public final void setMerchantCurrency(String str) {
        this.merchantCurrency = str;
    }

    public final void setMerchantCurrencyValue(String str) {
        this.merchantCurrencyValue = str;
    }

    public final void setTotalAmountPaid(String str) {
        this.totalAmountPaid = str;
    }

    public final void setUserCurrencyValue(String str) {
        this.userCurrencyValue = str;
    }

    public String toString() {
        return "CurrencyConversionDetailsDto(merchantCurrency=" + this.merchantCurrency + ", merchantCurrencyValue=" + this.merchantCurrencyValue + ", userCurrencyValue=" + this.userCurrencyValue + ", convertedAmount=" + this.convertedAmount + ", conversionRate=" + this.conversionRate + ", conversionFee=" + this.conversionFee + ", conversionFeePercentage=" + this.conversionFeePercentage + ", totalAmountPaid=" + this.totalAmountPaid + ")";
    }

    public /* synthetic */ CurrencyConversionDetailsDto(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8);
    }

    public CurrencyConversionDetailsDto(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.merchantCurrency = str;
        this.merchantCurrencyValue = str2;
        this.userCurrencyValue = str3;
        this.convertedAmount = str4;
        this.conversionRate = str5;
        this.conversionFee = str6;
        this.conversionFeePercentage = str7;
        this.totalAmountPaid = str8;
    }
}
