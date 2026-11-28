package net.one97.paytm.nativesdk.aio.emi_subvention;

import android.content.Context;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.Body;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.EmiSubventionBanksResponse;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.EmiTypes;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.TenuresBody;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.TenuresResponse;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.ValidateTenureResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.EmiPojoCreater;
import net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiPlan;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiValidatePlan;
import net.one97.paytm.nativesdk.emiSubvention.models.PlanDetail;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J6\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016JJ\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fH\u0016J5\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\"¨\u0006$"}, d2 = {"Lnet/one97/paytm/nativesdk/aio/emi_subvention/IAIOSubventionProvider;", "Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider;", "<init>", "()V", "getBanks", "", "iBankProvider", "Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider$IBankListener;", "fetchTenures", "selectedBank", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", EMIConstants.PAYMENT_INTENT, "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "andFlowOffers", "Lorg/json/JSONObject;", "iBankValidator", "Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider$IBankTenureListener;", "validateTenure", "response", "", SFMiYa.EMI_PLAN_ID, "selctedPlanDetail", "Lnet/one97/paytm/nativesdk/emiSubvention/models/PlanDetail;", "bankValidator", "Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider$IBankValidator;", EMIConstants.AND_OFFERS, "showBottomSheet", "context", "Landroid/content/Context;", EMIConstants.TENTURE_RESPONSE, "planInterval", "", "planId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IAIOSubventionProvider implements ISubventionProvider {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static IAIOSubventionProvider INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/aio/emi_subvention/IAIOSubventionProvider$Companion;", "", "<init>", "()V", "INSTANCE", "Lnet/one97/paytm/nativesdk/aio/emi_subvention/IAIOSubventionProvider;", "getInstance", "destroyInstance", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void destroyInstance() {
            IAIOSubventionProvider.INSTANCE = null;
        }

        @JvmStatic
        public final IAIOSubventionProvider getInstance() {
            if (IAIOSubventionProvider.INSTANCE == null) {
                IAIOSubventionProvider.INSTANCE = new IAIOSubventionProvider();
            }
            IAIOSubventionProvider iAIOSubventionProvider = IAIOSubventionProvider.INSTANCE;
            Intrinsics.checkNotNull(iAIOSubventionProvider);
            return iAIOSubventionProvider;
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final void destroyInstance() {
        INSTANCE.destroyInstance();
    }

    @JvmStatic
    public static final IAIOSubventionProvider getInstance() {
        return INSTANCE.getInstance();
    }

    @Override // net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider
    public void fetchTenures(BankData selectedBank, ArrayList<PaymentIntent> paymentIntent, JSONObject andFlowOffers, final ISubventionProvider.IBankTenureListener iBankValidator) {
        NativeSDKRepository.INSTANCE.getInstance().fetchEmiSubventionTenures(selectedBank, andFlowOffers, new NativeSDKRepository.Callback<TenuresResponse>() { // from class: net.one97.paytm.nativesdk.aio.emi_subvention.IAIOSubventionProvider.fetchTenures.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, TenuresResponse errorInfo) {
                if (errorInfo != null) {
                    ISubventionProvider.IBankTenureListener iBankTenureListener = iBankValidator;
                    if (iBankTenureListener != null) {
                        iBankTenureListener.onBankError(null, errorInfo.getEmiPlan().getResultInfo().getResultMsg());
                        return;
                    }
                    return;
                }
                ISubventionProvider.IBankTenureListener iBankTenureListener2 = iBankValidator;
                if (iBankTenureListener2 != null) {
                    iBankTenureListener2.onOAuth429ErrorHandle();
                }
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(TenuresResponse response) throws JSONException {
                if ((response != null ? response.getEmiPlan() : null) != null) {
                    TenuresBody emiPlan = response.getEmiPlan();
                    Intrinsics.checkNotNullExpressionValue(emiPlan, "getEmiPlan(...)");
                    JSONObject jSONObject = new JSONObject();
                    EmiPlan emiPlan2 = new EmiPlan();
                    emiPlan2.setBankCode(emiPlan.getBankCode());
                    emiPlan2.setBankName(emiPlan.getBankName());
                    emiPlan2.setBankLogoUrl(emiPlan.getBankLogoUrl());
                    emiPlan2.setCardType(emiPlan.getCardType());
                    emiPlan2.setDetails(emiPlan.getPlanDetails());
                    jSONObject.put("cart_items", (Object) null);
                    String json = new Gson().toJson(emiPlan2, new TypeToken<EmiPlan>() { // from class: net.one97.paytm.nativesdk.aio.emi_subvention.IAIOSubventionProvider$fetchTenures$1$onResponse$element$1
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    jSONObject.put("emi_plans", new JSONObject(json));
                    jSONObject.put("emi_plan", (Object) null);
                    ISubventionProvider.IBankTenureListener iBankTenureListener = iBankValidator;
                    if (iBankTenureListener != null) {
                        iBankTenureListener.onBankSuccessResponse(jSONObject.toString());
                    }
                }
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider
    public void getBanks(final ISubventionProvider.IBankListener iBankProvider) {
        NativeSDKRepository companion = NativeSDKRepository.INSTANCE.getInstance();
        if (companion != null) {
            companion.fetchEmiSubventionBanks(new NativeSDKRepository.Callback<EmiSubventionBanksResponse>() { // from class: net.one97.paytm.nativesdk.aio.emi_subvention.IAIOSubventionProvider.getBanks.1
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError error, EmiSubventionBanksResponse errorInfo) {
                    if (errorInfo != null) {
                        ISubventionProvider.IBankListener iBankListener = iBankProvider;
                        if (iBankListener != null) {
                            iBankListener.onBankError(null, errorInfo.getBody().getResultInfo().getResultMsg());
                            return;
                        }
                        return;
                    }
                    ISubventionProvider.IBankListener iBankListener2 = iBankProvider;
                    if (iBankListener2 != null) {
                        iBankListener2.onOAuth429ErrorHandle();
                    }
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(EmiSubventionBanksResponse response) throws JSONException {
                    Body body;
                    Body body2;
                    List<EmiTypes> emiTypes = null;
                    if (((response == null || (body2 = response.getBody()) == null) ? null : body2.getEmiTypes()) != null) {
                        JSONObject jSONObject = new JSONObject();
                        Gson gson = new Gson();
                        if (response != null && (body = response.getBody()) != null) {
                            emiTypes = body.getEmiTypes();
                        }
                        String json = gson.toJson(emiTypes, new TypeToken<ArrayList<EmiTypes>>() { // from class: net.one97.paytm.nativesdk.aio.emi_subvention.IAIOSubventionProvider$getBanks$1$onResponse$element$1
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        jSONObject.put(EmiPojoCreater.EMI_BANK_DETAILS, new JSONArray(json));
                        ISubventionProvider.IBankListener iBankListener = iBankProvider;
                        if (iBankListener != null) {
                            iBankListener.onBankSuccessResponse(jSONObject.toString());
                        }
                    }
                }
            });
        }
    }

    @Override // net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider
    public void validateTenure(String response, final String plan_id, PlanDetail selctedPlanDetail, final ISubventionProvider.IBankValidator bankValidator, ArrayList<PaymentIntent> paymentIntent, JSONObject andOffers) {
        if (paymentIntent == null || paymentIntent.size() <= 0) {
            return;
        }
        NativeSDKRepository.INSTANCE.getInstance().validateEmiSubventionTenure(plan_id, selctedPlanDetail, paymentIntent.get(0).getTxnAmount(), paymentIntent.get(0).getBin9(), paymentIntent.get(0).getSavedInstrumentId(), andOffers, new NativeSDKRepository.Callback<ValidateTenureResponse>() { // from class: net.one97.paytm.nativesdk.aio.emi_subvention.IAIOSubventionProvider.validateTenure.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, ValidateTenureResponse errorInfo) {
                if (errorInfo != null) {
                    ISubventionProvider.IBankValidator iBankValidator = bankValidator;
                    if (iBankValidator != null) {
                        iBankValidator.onBankError(null, errorInfo.getEmiValidatePlan().getResultInfo().getResultMsg());
                        return;
                    }
                    return;
                }
                ISubventionProvider.IBankValidator iBankValidator2 = bankValidator;
                if (iBankValidator2 != null) {
                    iBankValidator2.onOAuth429ErrorHandle();
                }
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(ValidateTenureResponse response2) throws JSONException {
                if ((response2 != null ? response2.getEmiValidatePlan() : null) != null) {
                    EmiValidatePlan emiValidatePlan = response2.getEmiValidatePlan();
                    Intrinsics.checkNotNullExpressionValue(emiValidatePlan, "getEmiValidatePlan(...)");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cart_items", (Object) null);
                    jSONObject.put("emi_plans", (Object) null);
                    String json = new Gson().toJson(emiValidatePlan, new TypeToken<EmiValidatePlan>() { // from class: net.one97.paytm.nativesdk.aio.emi_subvention.IAIOSubventionProvider$validateTenure$1$onResponse$element$1
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    jSONObject.put("emi_plan", new JSONObject(json));
                    ISubventionProvider.IBankValidator iBankValidator = bankValidator;
                    if (iBankValidator != null) {
                        iBankValidator.onBankSuccessResponse(plan_id, jSONObject.toString(), emiValidatePlan.getFinalTransactionAmount());
                    }
                }
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider
    public void showBottomSheet(Context context, String tenureResponse, Double planInterval, String planId) {
    }
}
