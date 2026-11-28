package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.PaymentOffer;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.model.itemBasedPaymentOffers.Items;
import net.one97.paytm.nativesdk.common.model.itemBasedPaymentOffers.PaymentOffersV2;
import net.one97.paytm.nativesdk.common.model.lightWeightUnified.UnifiedOfferLightWeight;
import net.one97.paytm.nativesdk.common.model.simplifiedUnified.SimplifiedUnifiedOffers;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.BankOfferDetail;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Gratification;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Item;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.ItemOfferDetails;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.OfferDetail;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.UnifiedOffer;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J4\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00142\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`\u0014H\u0007J\b\u0010\u0016\u001a\u00020\u0007H\u0007J\u0014\u0010\u0017\u001a\u00020\u00072\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\u0018\u001a\u00020\u00072\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\"\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0007J\b\u0010\u001f\u001a\u00020\u0007H\u0007J\n\u0010 \u001a\u0004\u0018\u00010!H\u0007J\u0012\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010$\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010\u0005H\u0007J\u001c\u0010&\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010\t2\b\u0010(\u001a\u0004\u0018\u00010\u0005H\u0007J&\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00142\b\u0010'\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010*\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010\tH\u0007J(\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00142\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0007J,\u00100\u001a\u0004\u0018\u00010\u00132\b\u00101\u001a\u0004\u0018\u0001022\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0005H\u0007J@\u00100\u001a\u0004\u0018\u00010\u00132\b\u00105\u001a\u0004\u0018\u0001062\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00052\b\u00107\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00052\b\u00108\u001a\u0004\u0018\u000109H\u0007J&\u0010:\u001a\u00020\u00052\b\u0010;\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u00010\u00052\b\u00108\u001a\u0004\u0018\u000109H\u0007J\n\u0010<\u001a\u0004\u0018\u00010=H\u0007J\u001c\u0010>\u001a\u0016\u0012\u0004\u0012\u00020?\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020?\u0018\u0001`\u0014H\u0007J\n\u0010@\u001a\u0004\u0018\u00010AH\u0007J \u0010B\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010.2\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010.H\u0007J\u001a\u0010B\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010.2\b\u0010F\u001a\u0004\u0018\u00010EH\u0007J\u0018\u0010\u0006\u001a\u00020\u00072\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010.H\u0007J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010F\u001a\u0004\u0018\u00010EH\u0007J\u000f\u0010G\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010HJ\u000f\u0010I\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010HJ\b\u0010J\u001a\u00020\u0007H\u0007J\b\u0010K\u001a\u00020\u0007H\u0007J\u000f\u0010L\u001a\u0004\u0018\u00010MH\u0007¢\u0006\u0002\u0010NJ\u000f\u0010O\u001a\u0004\u0018\u00010MH\u0007¢\u0006\u0002\u0010NJ\u0014\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\"\u0010R\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00142\b\u0010S\u001a\u0004\u0018\u00010TH\u0007J\u0012\u0010U\u001a\u00020\u00072\b\u0010S\u001a\u0004\u0018\u00010TH\u0007J\u0012\u0010V\u001a\u00020\u00072\b\u0010W\u001a\u0004\u0018\u00010XH\u0007J!\u0010\b\u001a\u00020\u00132\u0017\u0010Y\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0Z¢\u0006\u0002\b[H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/OfferPromoUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "isOfferValid", "", "paymentOffer", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", "isFetchedOfferValid", "addOfferInCallBackData", "", "callbackData", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$CallbackData;", "unifiedOfferBody", "Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;", "getFilteredOffer", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentOffer;", "Lkotlin/collections/ArrayList;", "offerArrayList", "getSetBankOfferAvailable", "hasCashBackOffer", "hasDiscountOffer", "handlePromotionVisibility", SFConstants.VIEW, "Landroid/view/View;", "visibility", "", "cardHash", "shouldShowValidatePromoError", "getPromoContext", "Lcom/google/gson/JsonObject;", "isSuperCashSupportedPayMethod", SDKConstants.PAY_METHOD, "setPromoCodeFromApplyPromoResponse", "promoCode", "isOfferApplicableOnTenure", "offer", "selectedTenure", "getApplicableTenures", "isOfferApplicableOnAllTenures", "bankOffer", "getFlattenUnifiedOffer", "lightWeightOffers", "", "Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight;", "getPaymentOffer", SDKConstants.KEY_BANK_OFFER_DETAILS, "Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails$BankOfferDetail;", "bankLogo", "offerTncTitle", SDKConstants.KEY_EMI_OFFER_DETAILS, "Lnet/one97/paytm/nativesdk/common/model/lightWeightUnified/UnifiedOfferLightWeight$CategoryOfferDetail$OfferDetails$EmiOfferDetail;", "bankTitle", "context", "Landroid/content/Context;", "constructTitleOfEmiOffer", "emiOfferDetail", "getSubventionObjectFromFpoResponse", "Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$SubventionDetails;", "getItemsListFromFpo", "Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$Item;", "getSimplifiedUnifiedObject", "Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers;", "extractGratificationFromUnifiedOffers", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Gratification;", "unifiedOffers", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/UnifiedOffer;", "unifiedOffer", "isAmountBasedBankOffer", "()Ljava/lang/Boolean;", "isAmountBasedSubvention", "applyBankOffer", "applySubvention", "getSubventionAmount", "", "()Ljava/lang/Double;", "getBoEligibleAmount", "prepareOfferBodyForCart", "Lorg/json/JSONObject;", "mapPaymentOfferV2ToPaymentOffers", "paymentOffersV2", "Lnet/one97/paytm/nativesdk/common/model/itemBasedPaymentOffers/PaymentOffersV2;", "hasItemBasedPaymentOffers", "isOfferSupported", "paymentOption", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoRequest$PaymentOption;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OfferPromoUtils {
    public static final int $stable = 0;
    public static final OfferPromoUtils INSTANCE = new OfferPromoUtils();
    private static final String TAG = "OfferPromoUtils";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SDKConstants.EmiSubventionType.values().length];
            try {
                iArr[SDKConstants.EmiSubventionType.LOW_COST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SDKConstants.EmiSubventionType.ZERO_COST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private OfferPromoUtils() {
    }

    @JvmStatic
    public static final void addOfferInCallBackData(PaytmSDKRequestClient.CallbackData callbackData, ApplyPromoResponse.PaymentOffer paymentOffer) {
        UnifiedOfferBody unifiedOfferObject;
        Intrinsics.checkNotNullParameter(callbackData, "callbackData");
        try {
            if (isOfferValid(paymentOffer) && paymentOffer != null && (unifiedOfferObject = paymentOffer.getUnifiedOfferObject()) != null) {
                List<UnifiedOffer> unifiedOffer = unifiedOfferObject.getUnifiedOffer();
                List<UnifiedOffer> list = unifiedOffer;
                if (list != null && !list.isEmpty() && unifiedOfferObject.getUnifiedOffersToken() != null) {
                    Gson gson = new Gson();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("paymentDetails", new JSONObject(gson.toJson(unifiedOffer)));
                    jSONObject.put(SDKConstants.KEY_UNIFIED_OFFERS_TOKEN, unifiedOfferObject.getUnifiedOffersToken());
                    callbackData.setOfferBody(jSONObject);
                }
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    @JvmStatic
    public static final boolean applyBankOffer() {
        Body body;
        SimplifiedUnifiedOffers simplifiedUnifiedOffers;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        return ((cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (simplifiedUnifiedOffers = body.getSimplifiedUnifiedOffers()) == null) ? null : simplifiedUnifiedOffers.getPromoDetails()) != null;
    }

    @JvmStatic
    public static final boolean applySubvention() {
        Body body;
        SimplifiedUnifiedOffers simplifiedUnifiedOffers;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        return ((cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (simplifiedUnifiedOffers = body.getSimplifiedUnifiedOffers()) == null) ? null : simplifiedUnifiedOffers.getSubventionDetails()) != null;
    }

    @JvmStatic
    public static final String constructTitleOfEmiOffer(UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.EmiOfferDetail emiOfferDetail, String bankTitle, Context context) {
        SDKConstants.EmiSubventionType emiSubventionType;
        String string = "";
        if (emiOfferDetail == null || context == null) {
            return "";
        }
        if (StringsKt.equals(SDKConstants.KEY_NO_COST, emiOfferDetail.getSubventionType(), true) || StringsKt.equals("ZERO_COST", emiOfferDetail.getSubventionType(), true)) {
            emiSubventionType = SDKConstants.EmiSubventionType.ZERO_COST;
        } else {
            emiSubventionType = StringsKt.equals("LOW_COST", emiOfferDetail.getSubventionType(), true) ? SDKConstants.EmiSubventionType.LOW_COST : null;
        }
        int i10 = emiSubventionType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[emiSubventionType.ordinal()];
        if (i10 == 1) {
            string = context.getString(R.string.pg_low_cost_emi);
        } else if (i10 == 2) {
            string = context.getString(R.string.pg_zero_cost_emi);
        }
        Intrinsics.checkNotNull(string);
        String string2 = context.getString(R.string.pg_offer_on_text, string, bankTitle);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @JvmStatic
    public static final List<Gratification> extractGratificationFromUnifiedOffers(List<UnifiedOffer> unifiedOffers) {
        return extractGratificationFromUnifiedOffers(unifiedOffers != null ? (UnifiedOffer) CollectionsKt.firstOrNull((List) unifiedOffers) : null);
    }

    @JvmStatic
    public static final ArrayList<String> getApplicableTenures(ApplyPromoResponse.PaymentOffer offer) {
        ArrayList<ApplyPromoResponse.OfferBreakup> offerBreakup;
        if (!isOfferValid(offer) || offer == null || (offerBreakup = offer.getOfferBreakup()) == null || offerBreakup.isEmpty()) {
            return null;
        }
        return offerBreakup.get(0).getApplicableTenures();
    }

    @JvmStatic
    public static final Double getBoEligibleAmount() {
        Body body;
        SimplifiedUnifiedOffers simplifiedUnifiedOffers;
        SimplifiedUnifiedOffers.PromoDetails promoDetails;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (simplifiedUnifiedOffers = body.getSimplifiedUnifiedOffers()) == null || (promoDetails = simplifiedUnifiedOffers.getPromoDetails()) == null) {
            return null;
        }
        return promoDetails.getPromoAmount();
    }

    @JvmStatic
    public static final ArrayList<PaymentOffer> getFilteredOffer(ArrayList<PaymentOffer> offerArrayList) {
        if (offerArrayList == null) {
            return new ArrayList<>();
        }
        try {
            final Function1 function1 = new Function1() { // from class: net.one97.paytm.nativesdk.Utils.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(OfferPromoUtils.getFilteredOffer$lambda$0((PaymentOffer) obj));
                }
            };
            offerArrayList.removeIf(new Predicate() { // from class: net.one97.paytm.nativesdk.Utils.HicDZW
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return OfferPromoUtils.getFilteredOffer$lambda$1(function1, obj);
                }
            });
        } catch (Exception unused) {
        }
        return offerArrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getFilteredOffer$lambda$0(PaymentOffer it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.getIsPromoVisible(), SDKConstants.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getFilteredOffer$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @JvmStatic
    public static final ArrayList<PaymentOffer> getFlattenUnifiedOffer(List<UnifiedOfferLightWeight> lightWeightOffers) {
        UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails offerDetails;
        List<UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.BankOfferDetail> bankOfferDetails;
        PaymentOffer paymentOffer$default;
        String payMethod;
        ArrayList<PaymentOffer> arrayList = new ArrayList<>();
        HashMap<String, HashSet<String>> map = new HashMap<>();
        if (lightWeightOffers != null) {
            Iterator<T> it2 = lightWeightOffers.iterator();
            while (it2.hasNext()) {
                List<UnifiedOfferLightWeight.CategoryOfferDetail> categoryOfferDetails = ((UnifiedOfferLightWeight) it2.next()).getCategoryOfferDetails();
                if (categoryOfferDetails != null) {
                    for (UnifiedOfferLightWeight.CategoryOfferDetail categoryOfferDetail : categoryOfferDetails) {
                        if (categoryOfferDetail != null && (payMethod = categoryOfferDetail.getPayMethod()) != null) {
                            HashSet<String> orDefault = map.getOrDefault(payMethod, new HashSet<>());
                            Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
                            HashSet<String> hashSet = orDefault;
                            String issuingBank = categoryOfferDetail.getIssuingBank();
                            if (issuingBank != null) {
                                hashSet.add(issuingBank);
                            }
                            map.put(payMethod, hashSet);
                        }
                        if (categoryOfferDetail != null && (offerDetails = categoryOfferDetail.getOfferDetails()) != null && (bankOfferDetails = offerDetails.getBankOfferDetails()) != null) {
                            for (UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.BankOfferDetail bankOfferDetail : bankOfferDetails) {
                                if (bankOfferDetail != null && (paymentOffer$default = getPaymentOffer$default(bankOfferDetail, categoryOfferDetail.getBankLogo(), null, 4, null)) != null) {
                                    arrayList.add(paymentOffer$default);
                                }
                            }
                        }
                    }
                }
            }
        }
        DirectPaymentBL.getInstance().setOfferSupportedPayModeWithBankCode(map);
        return arrayList;
    }

    @JvmStatic
    public static final ArrayList<SimplifiedUnifiedOffers.Item> getItemsListFromFpo() {
        Body body;
        SimplifiedUnifiedOffers simplifiedUnifiedOffers;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (simplifiedUnifiedOffers = body.getSimplifiedUnifiedOffers()) == null) {
            return null;
        }
        return simplifiedUnifiedOffers.getItems();
    }

    @JvmStatic
    public static final PaymentOffer getPaymentOffer(final UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.BankOfferDetail bankOfferDetails, final String bankLogo, final String offerTncTitle) {
        if (bankOfferDetails == null) {
            return null;
        }
        return INSTANCE.paymentOffer(new Function1() { // from class: net.one97.paytm.nativesdk.Utils.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfferPromoUtils.getPaymentOffer$lambda$13(offerTncTitle, bankOfferDetails, bankLogo, (PaymentOffer) obj);
            }
        });
    }

    public static /* synthetic */ PaymentOffer getPaymentOffer$default(UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.BankOfferDetail bankOfferDetail, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        return getPaymentOffer(bankOfferDetail, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPaymentOffer$lambda$13(final String str, final UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.BankOfferDetail bankOfferDetail, final String str2, PaymentOffer paymentOffer) {
        Intrinsics.checkNotNullParameter(paymentOffer, "$this$paymentOffer");
        paymentOffer.setTermTitle((str == null || str.length() == 0) ? "Offer T&C" : str);
        paymentOffer.setTermsUrl(bankOfferDetail.getTnc());
        paymentOffer.setPromoCode(bankOfferDetail.getPromocode());
        paymentOffer.setValidFrom(bankOfferDetail.getValidFrom());
        paymentOffer.setValidUpto(bankOfferDetail.getValidUpto());
        ExtensionsKt.offer(paymentOffer, new Function1() { // from class: net.one97.paytm.nativesdk.Utils.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfferPromoUtils.getPaymentOffer$lambda$13$lambda$12(bankOfferDetail, str, str2, (PaymentOffer.Offer) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPaymentOffer$lambda$13$lambda$12(UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.BankOfferDetail bankOfferDetail, String str, String str2, PaymentOffer.Offer offer) {
        Intrinsics.checkNotNullParameter(offer, "$this$offer");
        offer.setTitle(bankOfferDetail.getOfferTitle());
        offer.setText(bankOfferDetail.getOfferText());
        offer.setOfferDescription(bankOfferDetail.getOfferDescription());
        if (str == null || str.length() == 0) {
            str = "Offer T&C";
        }
        offer.setTermsTitle(str);
        offer.setTermsUrl(bankOfferDetail.getTnc());
        if (ExtensionsKt.isNotNullNotBlank(bankOfferDetail.getBankLogo())) {
            str2 = bankOfferDetail.getBankLogo();
        }
        offer.setIcon(str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPaymentOffer$lambda$15(final String str, final Context context, final UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.EmiOfferDetail emiOfferDetail, final String str2, final String str3, PaymentOffer paymentOffer) {
        Intrinsics.checkNotNullParameter(paymentOffer, "$this$paymentOffer");
        paymentOffer.setTermTitle((str == null || str.length() == 0) ? context.getString(R.string.pg_offer_t_n_c) : str);
        paymentOffer.setTermsUrl(emiOfferDetail.getTnc());
        ExtensionsKt.offer(paymentOffer, new Function1() { // from class: net.one97.paytm.nativesdk.Utils.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfferPromoUtils.getPaymentOffer$lambda$15$lambda$14(emiOfferDetail, str2, context, str, str3, (PaymentOffer.Offer) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPaymentOffer$lambda$15$lambda$14(UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.EmiOfferDetail emiOfferDetail, String str, Context context, String str2, String str3, PaymentOffer.Offer offer) {
        Intrinsics.checkNotNullParameter(offer, "$this$offer");
        offer.setTitle(constructTitleOfEmiOffer(emiOfferDetail, str, context));
        offer.setText(emiOfferDetail.getOfferDescription());
        offer.setOfferDescription(emiOfferDetail.getOfferDescription());
        if (str2 == null || str2.length() == 0) {
            str2 = context.getString(R.string.pg_offer_t_n_c);
        }
        offer.setTermsTitle(str2);
        offer.setTermsUrl(emiOfferDetail.getTnc());
        offer.setIcon(str3);
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final JsonObject getPromoContext() {
        try {
            String promoContext = MerchantBL.getMerchantInstance().getPromoContext();
            if (ExtensionsKt.isNotNullNotBlank(promoContext)) {
                return JsonParser.parseString(promoContext).getAsJsonObject();
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @JvmStatic
    public static final boolean getSetBankOfferAvailable() {
        Body body;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null) {
            DirectPaymentBL.getInstance().setBankOffersAvailable(false);
            return false;
        }
        if (SDKUtility.isAppInvokeFlow()) {
            String token = MerchantBL.getMerchantInstance().getToken();
            SimplifiedUnifiedOffers simplifiedUnifiedOffers = body.getSimplifiedUnifiedOffers();
            SimplifiedUnifiedOffers.PromoDetails promoDetails = simplifiedUnifiedOffers != null ? simplifiedUnifiedOffers.getPromoDetails() : null;
            if (ExtensionsKt.isNotNullNotBlank(token) && promoDetails != null) {
                DirectPaymentBL.getInstance().setBankOffersAvailable(true);
                return true;
            }
        } else {
            ArrayList<UnifiedOfferLightWeight> unifiedOffers = body.getUnifiedOffers();
            if (unifiedOffers != null && !unifiedOffers.isEmpty()) {
                DirectPaymentBL.getInstance().setBankOffersAvailable(true);
                return true;
            }
        }
        DirectPaymentBL.getInstance().setBankOffersAvailable(false);
        return false;
    }

    @JvmStatic
    public static final SimplifiedUnifiedOffers getSimplifiedUnifiedObject() {
        Body body;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null) {
            return null;
        }
        return body.getSimplifiedUnifiedOffers();
    }

    @JvmStatic
    public static final Double getSubventionAmount() {
        Body body;
        SimplifiedUnifiedOffers simplifiedUnifiedOffers;
        SimplifiedUnifiedOffers.SubventionDetails subventionDetails;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (simplifiedUnifiedOffers = body.getSimplifiedUnifiedOffers()) == null || (subventionDetails = simplifiedUnifiedOffers.getSubventionDetails()) == null) {
            return null;
        }
        return subventionDetails.getSubventionAmount();
    }

    @JvmStatic
    public static final SimplifiedUnifiedOffers.SubventionDetails getSubventionObjectFromFpoResponse() {
        Body body;
        SimplifiedUnifiedOffers simplifiedUnifiedOffers;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (simplifiedUnifiedOffers = body.getSimplifiedUnifiedOffers()) == null) {
            return null;
        }
        return simplifiedUnifiedOffers.getSubventionDetails();
    }

    @JvmStatic
    public static final void handlePromotionVisibility(View view, int visibility, String cardHash) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!SDKUtility.isAddMoneyConvFeeFlow() || !DirectPaymentBL.getInstance().isAddMoneyPromotionTagEnable()) {
            view.setVisibility(8);
            return;
        }
        if (!PaymentCalcUtils.isRiskConvFeeApplicable()) {
            view.setVisibility(8);
        } else if (cardHash == null || !PaymentCalcUtils.isRiskConvFeeApplicable(cardHash)) {
            view.setVisibility(visibility);
        } else {
            view.setVisibility(8);
        }
    }

    @JvmStatic
    public static final boolean hasCashBackOffer(ApplyPromoResponse.PaymentOffer paymentOffer) {
        if (paymentOffer == null) {
            return false;
        }
        if (paymentOffer.getEffectivePromoDeduction() != null) {
            Double effectivePromoDeduction = paymentOffer.getEffectivePromoDeduction();
            Intrinsics.checkNotNull(effectivePromoDeduction);
            if (effectivePromoDeduction.doubleValue() > 0.0d) {
                return false;
            }
        }
        if (paymentOffer.getEffectivePromoSaving() != null) {
            Double effectivePromoSaving = paymentOffer.getEffectivePromoSaving();
            Intrinsics.checkNotNull(effectivePromoSaving);
            if (effectivePromoSaving.doubleValue() > 0.0d) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean hasDiscountOffer(ApplyPromoResponse.PaymentOffer paymentOffer) {
        if (paymentOffer != null && paymentOffer.getEffectivePromoDeduction() != null) {
            Double effectivePromoDeduction = paymentOffer.getEffectivePromoDeduction();
            Intrinsics.checkNotNull(effectivePromoDeduction);
            if (effectivePromoDeduction.doubleValue() > 0.0d) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean hasItemBasedPaymentOffers(PaymentOffersV2 paymentOffersV2) {
        ArrayList<Items> items;
        Items items2;
        ArrayList<PaymentOffer> data;
        if (paymentOffersV2 == null || (items = paymentOffersV2.getItems()) == null || (items2 = (Items) CollectionsKt.firstOrNull((List) items)) == null || (data = items2.getData()) == null) {
            return false;
        }
        return !data.isEmpty();
    }

    @JvmStatic
    public static final Boolean isAmountBasedBankOffer() {
        Body body;
        SimplifiedUnifiedOffers simplifiedUnifiedOffers;
        SimplifiedUnifiedOffers.PromoDetails promoDetails;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (simplifiedUnifiedOffers = body.getSimplifiedUnifiedOffers()) == null || (promoDetails = simplifiedUnifiedOffers.getPromoDetails()) == null) {
            return null;
        }
        return promoDetails.getAmountBasedBankOffer();
    }

    @JvmStatic
    public static final Boolean isAmountBasedSubvention() {
        Body body;
        SimplifiedUnifiedOffers simplifiedUnifiedOffers;
        SimplifiedUnifiedOffers.SubventionDetails subventionDetails;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (simplifiedUnifiedOffers = body.getSimplifiedUnifiedOffers()) == null || (subventionDetails = simplifiedUnifiedOffers.getSubventionDetails()) == null) {
            return null;
        }
        return subventionDetails.getAmountBasedSubvention();
    }

    @JvmStatic
    public static final boolean isFetchedOfferValid(ApplyPromoResponse.PaymentOffer paymentOffer) {
        UnifiedOfferBody unifiedOfferObject;
        String unifiedOffersToken;
        if (paymentOffer != null && (unifiedOfferObject = paymentOffer.getUnifiedOfferObject()) != null && (unifiedOffersToken = unifiedOfferObject.getUnifiedOffersToken()) != null && unifiedOffersToken.length() != 0) {
            if (paymentOffer.getEffectivePromoDeduction() != null) {
                Double effectivePromoDeduction = paymentOffer.getEffectivePromoDeduction();
                Intrinsics.checkNotNull(effectivePromoDeduction);
                if (effectivePromoDeduction.doubleValue() > 0.0d) {
                    return true;
                }
            }
            if (paymentOffer.getEffectivePromoSaving() != null) {
                Double effectivePromoSaving = paymentOffer.getEffectivePromoSaving();
                Intrinsics.checkNotNull(effectivePromoSaving);
                if (effectivePromoSaving.doubleValue() > 0.0d) {
                    return true;
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isOfferApplicableOnAllTenures(ApplyPromoResponse.PaymentOffer bankOffer) {
        ArrayList<ApplyPromoResponse.OfferBreakup> offerBreakup;
        ArrayList<String> applicableTenures;
        if (bankOffer == null || (offerBreakup = bankOffer.getOfferBreakup()) == null || offerBreakup.isEmpty() || (applicableTenures = offerBreakup.get(0).getApplicableTenures()) == null) {
            return true;
        }
        return applicableTenures.isEmpty();
    }

    @JvmStatic
    public static final boolean isOfferApplicableOnTenure(ApplyPromoResponse.PaymentOffer offer, String selectedTenure) {
        ArrayList<ApplyPromoResponse.OfferBreakup> offerBreakup;
        ArrayList<String> applicableTenures;
        return TextUtils.isEmpty(selectedTenure) || offer == null || (offerBreakup = offer.getOfferBreakup()) == null || offerBreakup.isEmpty() || (applicableTenures = offerBreakup.get(0).getApplicableTenures()) == null || applicableTenures.isEmpty() || applicableTenures.contains(selectedTenure);
    }

    @JvmStatic
    public static final boolean isOfferSupported(ApplyPromoRequest.PaymentOption paymentOption) {
        HashMap<String, HashSet<String>> offerSupportedPayModeWithBankCode;
        String payMethod;
        HashSet<String> hashSet;
        if (paymentOption != null && (offerSupportedPayModeWithBankCode = DirectPaymentBL.getInstance().getOfferSupportedPayModeWithBankCode()) != null && (payMethod = paymentOption.getPayMethod()) != null && offerSupportedPayModeWithBankCode.containsKey(payMethod) && (hashSet = offerSupportedPayModeWithBankCode.get(payMethod)) != null) {
            String bankCode = paymentOption.getBankCode();
            if (bankCode == null) {
                bankCode = "";
            }
            if (hashSet.contains(bankCode)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isOfferValid(ApplyPromoResponse.PaymentOffer paymentOffer) {
        UnifiedOfferBody unifiedOfferObject;
        String unifiedOffersToken;
        if (paymentOffer == null || paymentOffer.getStatus() == 0 || (paymentOffer.isUnifiedOffer() && ((unifiedOfferObject = paymentOffer.getUnifiedOfferObject()) == null || (unifiedOffersToken = unifiedOfferObject.getUnifiedOffersToken()) == null || unifiedOffersToken.length() == 0))) {
            return false;
        }
        if (paymentOffer.getEffectivePromoDeduction() != null) {
            Double effectivePromoDeduction = paymentOffer.getEffectivePromoDeduction();
            Intrinsics.checkNotNull(effectivePromoDeduction);
            if (effectivePromoDeduction.doubleValue() > 0.0d) {
                return true;
            }
        }
        if (paymentOffer.getEffectivePromoSaving() != null) {
            Double effectivePromoSaving = paymentOffer.getEffectivePromoSaving();
            Intrinsics.checkNotNull(effectivePromoSaving);
            if (effectivePromoSaving.doubleValue() > 0.0d) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isSuperCashSupportedPayMethod(String payMethod) {
        if (payMethod == null) {
            return false;
        }
        return PaymentModeUtils.isWalletPaymode(payMethod) || Intrinsics.areEqual("PAYTM_DIGITAL_CREDIT", payMethod);
    }

    @JvmStatic
    public static final ArrayList<PaymentOffer> mapPaymentOfferV2ToPaymentOffers(PaymentOffersV2 paymentOffersV2) {
        ArrayList<Items> items;
        ArrayList<PaymentOffer> arrayList = new ArrayList<>();
        if (paymentOffersV2 != null && (items = paymentOffersV2.getItems()) != null) {
            Iterator<T> it2 = items.iterator();
            while (it2.hasNext()) {
                ArrayList<PaymentOffer> data = ((Items) it2.next()).getData();
                if (data != null) {
                    Iterator<T> it3 = data.iterator();
                    while (it3.hasNext()) {
                        arrayList.add((PaymentOffer) it3.next());
                    }
                }
            }
        }
        return arrayList;
    }

    private final PaymentOffer paymentOffer(Function1<? super PaymentOffer, Unit> block) {
        PaymentOffer paymentOffer = new PaymentOffer();
        block.invoke(paymentOffer);
        return paymentOffer;
    }

    @JvmStatic
    public static final JSONObject prepareOfferBodyForCart(UnifiedOfferBody unifiedOfferBody) {
        List<UnifiedOffer> unifiedOffer;
        if (unifiedOfferBody != null) {
            try {
                if (isOfferValid(unifiedOfferBody.getUnifiedOffer()) && (unifiedOffer = unifiedOfferBody.getUnifiedOffer()) != null && (!unifiedOffer.isEmpty()) && unifiedOfferBody.getUnifiedOffersToken() != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("paymentDetails", new JSONArray(new Gson().toJson(unifiedOfferBody.getUnifiedOffer())));
                    jSONObject.put(SDKConstants.KEY_UNIFIED_OFFERS_TOKEN, unifiedOfferBody.getUnifiedOffersToken());
                    return jSONObject;
                }
                return null;
            } catch (Exception e10) {
                LogUtility.printStackTrace(TAG, e10);
            }
        }
        return null;
    }

    @JvmStatic
    public static final void setPromoCodeFromApplyPromoResponse(String promoCode) {
        DirectPaymentBL.getInstance().setPromoCodeBankOfferAI(promoCode);
    }

    @JvmStatic
    public static final boolean shouldShowValidatePromoError() {
        return SDKUtility.isAppInvokeFlow() && MerchantBL.getMerchantInstance().isValidatePromo();
    }

    @JvmStatic
    public static final List<Gratification> extractGratificationFromUnifiedOffers(UnifiedOffer unifiedOffer) {
        List<OfferDetail> offerDetails;
        OfferDetail offerDetail;
        List<Item> items;
        Item item;
        ItemOfferDetails itemOfferDetails;
        List<BankOfferDetail> bankOfferDetail;
        BankOfferDetail bankOfferDetail2;
        if (unifiedOffer == null || (offerDetails = unifiedOffer.getOfferDetails()) == null || (offerDetail = (OfferDetail) CollectionsKt.firstOrNull((List) offerDetails)) == null || (items = offerDetail.getItems()) == null || (item = (Item) CollectionsKt.firstOrNull((List) items)) == null || (itemOfferDetails = item.getItemOfferDetails()) == null || (bankOfferDetail = itemOfferDetails.getBankOfferDetail()) == null || (bankOfferDetail2 = (BankOfferDetail) CollectionsKt.firstOrNull((List) bankOfferDetail)) == null) {
            return null;
        }
        return bankOfferDetail2.getGratifications();
    }

    @JvmStatic
    public static final PaymentOffer getPaymentOffer(final UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.EmiOfferDetail emiOfferDetails, final String bankLogo, final String bankTitle, final String offerTncTitle, final Context context) {
        if (emiOfferDetails == null || context == null) {
            return null;
        }
        return INSTANCE.paymentOffer(new Function1() { // from class: net.one97.paytm.nativesdk.Utils.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfferPromoUtils.getPaymentOffer$lambda$15(offerTncTitle, context, emiOfferDetails, bankTitle, bankLogo, (PaymentOffer) obj);
            }
        });
    }

    public static /* synthetic */ PaymentOffer getPaymentOffer$default(UnifiedOfferLightWeight.CategoryOfferDetail.OfferDetails.EmiOfferDetail emiOfferDetail, String str, String str2, String str3, Context context, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        return getPaymentOffer(emiOfferDetail, str, str2, str3, context);
    }

    @JvmStatic
    public static final boolean isOfferValid(List<UnifiedOffer> unifiedOffers) {
        return isOfferValid(unifiedOffers != null ? (UnifiedOffer) CollectionsKt.firstOrNull((List) unifiedOffers) : null);
    }

    @JvmStatic
    public static final boolean isOfferValid(UnifiedOffer unifiedOffer) {
        return (unifiedOffer != null ? unifiedOffer.getError() : null) == null;
    }

    @JvmStatic
    public static final void addOfferInCallBackData(PaytmSDKRequestClient.CallbackData callbackData, UnifiedOfferBody unifiedOfferBody) {
        Intrinsics.checkNotNullParameter(callbackData, "callbackData");
        try {
            JSONObject jSONObjectPrepareOfferBodyForCart = prepareOfferBodyForCart(unifiedOfferBody);
            if (jSONObjectPrepareOfferBodyForCart != null) {
                callbackData.setOfferBody(jSONObjectPrepareOfferBodyForCart);
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }
}
