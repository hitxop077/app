package net.one97.paytm.nativesdk.common.model.unifiedOffers;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import easypay.manager.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\b\u0017\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R&\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\"\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R \u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0015\"\u0004\b2\u0010\u0017¨\u00063"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/UnifiedOfferCommon;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "bankLogo", "", Constants.EVENTS_BANK_NAME, "issuingBank", SDKConstants.PAY_METHOD, "tenureDetails", "", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/TenureDetail;", "cardType", "benefitText", "showKFSLink", "", SDKConstants.KEY_SHOW_LENDING_CONSENT, AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Error;", SDKConstants.KEY_UNIFIED_OFFERS_TOKEN, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Error;Ljava/lang/String;)V", "getBankLogo", "()Ljava/lang/String;", "setBankLogo", "(Ljava/lang/String;)V", "getBankName", "setBankName", "getIssuingBank", "setIssuingBank", "getPayMethod", "setPayMethod", "getTenureDetails", "()Ljava/util/List;", "setTenureDetails", "(Ljava/util/List;)V", "getCardType", "setCardType", "getBenefitText", "setBenefitText", "getShowKFSLink", "()Ljava/lang/Boolean;", "setShowKFSLink", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getShowLendingConsent", "setShowLendingConsent", "getError", "()Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Error;", "setError", "(Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Error;)V", "getUnifiedOffersToken", "setUnifiedOffersToken", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UnifiedOfferCommon extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("bankLogo")
    private String bankLogo;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("benefitText")
    private String benefitText;

    @SerializedName("cardType")
    private String cardType;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private Error error;

    @SerializedName("issuingBank")
    private String issuingBank;

    @SerializedName(SDKConstants.PAY_METHOD)
    private String payMethod;

    @SerializedName("showKFSLink")
    private Boolean showKFSLink;

    @SerializedName(SDKConstants.KEY_SHOW_LENDING_CONSENT)
    private Boolean showLendingConsent;

    @SerializedName("tenureDetails")
    private List<TenureDetail> tenureDetails;

    @SerializedName(SDKConstants.KEY_UNIFIED_OFFERS_TOKEN)
    private String unifiedOffersToken;

    public UnifiedOfferCommon() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public final String getBankLogo() {
        return this.bankLogo;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getBenefitText() {
        return this.benefitText;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final Error getError() {
        return this.error;
    }

    public final String getIssuingBank() {
        return this.issuingBank;
    }

    public final String getPayMethod() {
        return this.payMethod;
    }

    public final Boolean getShowKFSLink() {
        return this.showKFSLink;
    }

    public final Boolean getShowLendingConsent() {
        return this.showLendingConsent;
    }

    public final List<TenureDetail> getTenureDetails() {
        return this.tenureDetails;
    }

    public final String getUnifiedOffersToken() {
        return this.unifiedOffersToken;
    }

    public final void setBankLogo(String str) {
        this.bankLogo = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setBenefitText(String str) {
        this.benefitText = str;
    }

    public final void setCardType(String str) {
        this.cardType = str;
    }

    public final void setError(Error error) {
        this.error = error;
    }

    public final void setIssuingBank(String str) {
        this.issuingBank = str;
    }

    public final void setPayMethod(String str) {
        this.payMethod = str;
    }

    public final void setShowKFSLink(Boolean bool) {
        this.showKFSLink = bool;
    }

    public final void setShowLendingConsent(Boolean bool) {
        this.showLendingConsent = bool;
    }

    public final void setTenureDetails(List<TenureDetail> list) {
        this.tenureDetails = list;
    }

    public final void setUnifiedOffersToken(String str) {
        this.unifiedOffersToken = str;
    }

    public /* synthetic */ UnifiedOfferCommon(String str, String str2, String str3, String str4, List list, String str5, String str6, Boolean bool, Boolean bool2, Error error, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : list, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : bool, (i10 & 256) != 0 ? null : bool2, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : error, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str7);
    }

    public UnifiedOfferCommon(String str, String str2, String str3, String str4, List<TenureDetail> list, String str5, String str6, Boolean bool, Boolean bool2, Error error, String str7) {
        this.bankLogo = str;
        this.bankName = str2;
        this.issuingBank = str3;
        this.payMethod = str4;
        this.tenureDetails = list;
        this.cardType = str5;
        this.benefitText = str6;
        this.showKFSLink = bool;
        this.showLendingConsent = bool2;
        this.error = error;
        this.unifiedOffersToken = str7;
    }
}
