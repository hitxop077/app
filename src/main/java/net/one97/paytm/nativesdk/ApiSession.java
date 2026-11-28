package net.one97.paytm.nativesdk;

import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.one97.paytm.nativesdk.common.helpers.PCFHelperAIO;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.FetchCardDetailsResponse;
import net.one97.paytm.nativesdk.common.model.applyOffer.ApplyOfferResponse;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.models.DcEmiMobileNumberEligibilityResponse;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.EmiResponse;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.NBResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ApiSession {
    private static ApiSession apiSession;
    private HashMap<String, BinResponse> binResponseHashMap;
    private HashMap<String, FetchCardDetailsResponse> cardDetailsResponseHashMap;
    private Map<String, DcEmiMobileNumberEligibilityResponse> dcEmiEligibleMobileBankCodeMap;
    private HashMap<String, EmiResponse> emiResponseHashMap;
    private NBResponse netbankingResponse;
    private HashMap<String, ApplyOfferResponse> offerDiscoveryCache;
    private HashMap<String, ApplyPromoResponse.PaymentOffer> paymentOfferResponseHashMap;
    private Map<String, String> productIdMap = new HashMap();
    private HashMap<String, String> subventionEmiResponse;
    private HashMap<String, UnifiedOfferBody> unifiedOfferCache;

    private ApiSession() {
    }

    public static ApiSession getInstance() {
        if (apiSession == null) {
            apiSession = new ApiSession();
        }
        return apiSession;
    }

    public void cacheOfferDiscoveryResponse(List<ApplyPromoRequest.PaymentOption> list, ApplyOfferResponse applyOfferResponse) {
        if (list == null || applyOfferResponse == null) {
            return;
        }
        if (this.offerDiscoveryCache == null) {
            this.offerDiscoveryCache = new HashMap<>();
        }
        this.offerDiscoveryCache.put(new Gson().toJson(list), applyOfferResponse);
    }

    public DcEmiMobileNumberEligibilityResponse checkDcEmiCachedEligibility(String str) {
        Map<String, DcEmiMobileNumberEligibilityResponse> map = this.dcEmiEligibleMobileBankCodeMap;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.dcEmiEligibleMobileBankCodeMap.get(str);
    }

    public void destroySession() {
        MerchantBL.getMerchantInstance().clearInstance();
        DirectPaymentBL.getInstance().clearInstance();
        ConvenienceFeeController.destroyInstance();
        PCFHelperAIO.destroyInstance();
        PaytmSDK.clearInstance();
        this.offerDiscoveryCache = null;
        Map<String, String> map = this.productIdMap;
        if (map != null) {
            map.clear();
        }
        this.paymentOfferResponseHashMap = null;
        this.netbankingResponse = null;
        this.emiResponseHashMap = null;
        this.binResponseHashMap = null;
        apiSession = null;
    }

    public void destroySessionRUSDK() {
        DirectPaymentBL.getInstance().resetPaymentBL();
    }

    public BinResponse getBinResposne(String str) {
        HashMap<String, BinResponse> map;
        if (TextUtils.isEmpty(str) || (map = this.binResponseHashMap) == null || !map.containsKey(str)) {
            return null;
        }
        return this.binResponseHashMap.get(str);
    }

    public FetchCardDetailsResponse getCardDetailsResponse(String str) {
        HashMap<String, FetchCardDetailsResponse> map;
        if (TextUtils.isEmpty(str) || (map = this.cardDetailsResponseHashMap) == null || !map.containsKey(str)) {
            return null;
        }
        return this.cardDetailsResponseHashMap.get(str);
    }

    public EmiResponse getEmiResposne(String str, String str2, String str3) {
        HashMap<String, EmiResponse> map;
        String str4 = str + str2 + str3;
        if (TextUtils.isEmpty(str4) || (map = this.emiResponseHashMap) == null || !map.containsKey(str4)) {
            return null;
        }
        return this.emiResponseHashMap.get(str4);
    }

    public NBResponse getNetbankingResponse() {
        return this.netbankingResponse;
    }

    public ApplyPromoResponse.PaymentOffer getPaymentOffer(ApplyPromoRequest.PaymentOption paymentOption) {
        if (paymentOption == null || this.paymentOfferResponseHashMap == null) {
            return null;
        }
        return this.paymentOfferResponseHashMap.get(new Gson().toJson(paymentOption));
    }

    public Map<String, String> getProductMap() {
        return this.productIdMap;
    }

    public String getSubventionEmiResponse(String str, String str2) {
        HashMap<String, String> map;
        if (TextUtils.isEmpty(str) || (map = this.subventionEmiResponse) == null) {
            return null;
        }
        if (!map.containsKey(str + str2)) {
            return null;
        }
        return this.subventionEmiResponse.get(str + str2);
    }

    public UnifiedOfferBody getUnifiedOffer(ApplyPromoRequest.PaymentOption paymentOption) {
        HashMap<String, UnifiedOfferBody> map;
        if (paymentOption == null || (map = this.unifiedOfferCache) == null || map.isEmpty()) {
            return null;
        }
        String json = new Gson().toJson(paymentOption);
        if (this.unifiedOfferCache.containsKey(json)) {
            return this.unifiedOfferCache.get(json);
        }
        return null;
    }

    public void insertMobileBankCodePair(String str, String str2, DcEmiMobileNumberEligibilityResponse dcEmiMobileNumberEligibilityResponse) {
        if (this.dcEmiEligibleMobileBankCodeMap == null) {
            this.dcEmiEligibleMobileBankCodeMap = new HashMap();
        }
        dcEmiMobileNumberEligibilityResponse.setEligibleMobileNumber(str);
        this.dcEmiEligibleMobileBankCodeMap.put(str2, dcEmiMobileNumberEligibilityResponse);
    }

    public void invalidateSubventionCache() {
        this.subventionEmiResponse = null;
    }

    public ApplyOfferResponse retrieveCachedDiscoveryResponse(List<ApplyPromoRequest.PaymentOption> list) {
        HashMap<String, ApplyOfferResponse> map;
        if (list == null || (map = this.offerDiscoveryCache) == null || map.isEmpty()) {
            return null;
        }
        return this.offerDiscoveryCache.getOrDefault(new Gson().toJson(list), null);
    }

    public void setBinResponse(String str, BinResponse binResponse) {
        if (this.binResponseHashMap == null) {
            this.binResponseHashMap = new HashMap<>();
        }
        this.binResponseHashMap.put(str, binResponse);
    }

    public void setCardDetailsResponse(String str, FetchCardDetailsResponse fetchCardDetailsResponse) {
        if (this.cardDetailsResponseHashMap == null) {
            this.cardDetailsResponseHashMap = new HashMap<>();
        }
        this.cardDetailsResponseHashMap.put(str, fetchCardDetailsResponse);
    }

    public void setEmiResponse(String str, String str2, String str3, EmiResponse emiResponse) {
        String str4 = str + str2 + str3;
        if (this.emiResponseHashMap == null) {
            this.emiResponseHashMap = new HashMap<>();
        }
        this.emiResponseHashMap.put(str4, emiResponse);
    }

    public void setNetbankingResponse(NBResponse nBResponse) {
        this.netbankingResponse = nBResponse;
    }

    public void setPaymentOffer(ApplyPromoRequest.PaymentOption paymentOption, ApplyPromoResponse.PaymentOffer paymentOffer) {
        if (paymentOption == null) {
            return;
        }
        if (this.paymentOfferResponseHashMap == null) {
            this.paymentOfferResponseHashMap = new HashMap<>();
        }
        this.paymentOfferResponseHashMap.put(new Gson().toJson(paymentOption), paymentOffer);
    }

    public void setSubventionEmiResponse(String str, String str2, String str3) {
        if (this.subventionEmiResponse == null) {
            this.subventionEmiResponse = new HashMap<>();
        }
        this.subventionEmiResponse.put(str + str2, str3);
    }

    public void setUnifiedOffer(ApplyPromoRequest.PaymentOption paymentOption, UnifiedOfferBody unifiedOfferBody) {
        if (paymentOption == null || unifiedOfferBody == null) {
            return;
        }
        if (this.unifiedOfferCache == null) {
            this.unifiedOfferCache = new HashMap<>();
        }
        this.unifiedOfferCache.put(new Gson().toJson(paymentOption), unifiedOfferBody);
    }
}
