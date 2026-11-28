package net.one97.paytm.nativesdk.common.helpers;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.EmiSubventionInfo;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.ItemOfferDetail;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.ResponseDataCarrier;
import net.one97.paytm.nativesdk.common.model.ResultInfo;
import net.one97.paytm.nativesdk.common.model.applyOffer.ApplyOfferResponse;
import net.one97.paytm.nativesdk.common.model.applyOffer.Body;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Tenure;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.TenureDetail;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.UnifiedOffer;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emi.adapter.EmiCardListData;
import net.one97.paytm.nativesdk.emi.listeners.SavedCardPlanSelectionLister;
import net.one97.paytm.nativesdk.emi.mapper.Mapper;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.PayWithOtherInstrumentListener;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.SetOnEmiClickListener;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheetParent;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0015\u001a\u00020\u0016J\"\u0010\u0017\u001a\u00020\u00162\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\rJ\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0019\u001a\u0004\u0018\u00010\tJ\b\u0010\u001a\u001a\u0004\u0018\u00010\u0013J\u001a\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\rJ\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ2\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010%\u001a\u00020&J\u0010\u0010'\u001a\u00020\u00162\b\u0010(\u001a\u0004\u0018\u00010\tJ\u0016\u0010)\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010%\u001a\u00020+JH\u0010,\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020 2\u0016\u0010-\u001a\u0012\u0012\u0004\u0012\u00020.0\u000bj\b\u0012\u0004\u0012\u00020.`\r2\u0006\u0010!\u001a\u00020\"2\b\u0010/\u001a\u0004\u0018\u00010\t2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203JJ\u00104\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020 2\u0016\u0010-\u001a\u0012\u0012\u0004\u0012\u00020.0\u000bj\b\u0012\u0004\u0012\u00020.`\r2\u0006\u00105\u001a\u00020\u00052\u0006\u00102\u001a\u0002032\u0012\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050807J>\u00109\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010:\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"2\b\u0010;\u001a\u0004\u0018\u00010\t2\b\u0010/\u001a\u0004\u0018\u00010\t2\b\u00100\u001a\u0004\u0018\u000101H\u0002J.\u0010<\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u000bj\b\u0012\u0004\u0012\u00020\u0011`\r2\u0016\u0010=\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u000bj\b\u0012\u0004\u0012\u00020\u0011`\rR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/EmiHelper;", "", "<init>", "()V", "mEmiDetailsModel", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "currentEmiPosition", "", "currentEmiPlanId", "", "emiOfferDetailsList", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/aio/emi_subvention/models/ItemOfferDetail;", "Lkotlin/collections/ArrayList;", "emiFinalPrice", "emiPlanData", "emiPaymentIntent", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "savedUnifiedOfferBody", "Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;", "unifiedOfferBodyResponse", "resetEmiData", "", "setEmiPaymentIntent", "getSelectedPlanModel", "getEmiPlanData", "getUnifiedOfferBody", "getEmiPaymentIntent", "getEmiSubventionInfo", "Lnet/one97/paytm/nativesdk/aio/emi_subvention/models/EmiSubventionInfo;", "startEmiActivity", "context", "Landroid/content/Context;", "bankData", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "paymentMode", "cardHash", "listener", "Lnet/one97/paytm/nativesdk/common/helpers/EmiHelper$EmiBankHelperListener;", "sendEmiGAEvent", "subventionType", "isEMIOfferApplicableAndNotValid", "", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/listeners/PayWithOtherInstrumentListener;", "fetchAndShowEmiPlans", "paymentOption", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoRequest$PaymentOption;", "buttonText", "planSelectionLister", "Lnet/one97/paytm/nativesdk/emi/listeners/SavedCardPlanSelectionLister;", "stateListener", "Lnet/one97/paytm/nativesdk/common/helpers/OrFlowEmiApiStateListener;", "applyOfferWithSelectedTenure", "emiDetails", "responseCarrier", "Ljava/util/function/Consumer;", "Lnet/one97/paytm/nativesdk/common/model/ResponseDataCarrier;", "handleUnifiedResponse", "unifiedOfferBody", "planListHeaderText", "updatePaymentIntentWithTenureDetails", EMIConstants.PAYMENT_INTENT, "EmiBankHelperListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmiHelper {
    public static final int $stable = 8;
    private String currentEmiPlanId;
    private int currentEmiPosition;
    private String emiFinalPrice;
    private ArrayList<ItemOfferDetail> emiOfferDetailsList;
    private ArrayList<PaymentIntent> emiPaymentIntent;
    private String emiPlanData;
    private EmiDetailsModel mEmiDetailsModel;
    private UnifiedOfferBody savedUnifiedOfferBody;
    private UnifiedOfferBody unifiedOfferBodyResponse;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001c\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\b\u0010\u000b\u001a\u00020\u0003H&JF\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/EmiHelper$EmiBankHelperListener;", "", "onBankSuccess", "", "onBankError", "errorTitle", "", "errorMessage", "onBankNetworkError", "apiResponseError", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApiResponseError;", "onOAuth429ErrorHandle", "onEmiSelect", "emiFinalPrice", EMIConstants.TOTAL_PRICE, "offerMsg", EMIConstants.EFFECTIVE_PRICE, "emiCashback", "", "showKfs", "", SDKConstants.KEY_SHOW_LENDING_CONSENT, "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface EmiBankHelperListener {
        void onBankError(String errorTitle, String errorMessage);

        void onBankNetworkError(PaytmSDKRequestClient.ApiResponseError apiResponseError);

        void onBankSuccess();

        void onEmiSelect(String emiFinalPrice, String totalPrice, String offerMsg, String effectivePrice, double emiCashback, boolean showKfs, boolean showLendingConsent);

        void onOAuth429ErrorHandle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleUnifiedResponse(Context context, UnifiedOfferBody unifiedOfferBody, BankData bankData, String planListHeaderText, String buttonText, final SavedCardPlanSelectionLister planSelectionLister) {
        EmiDetailsBottomSheetParent emiDetailsBottomSheetParent = EmiDetailsBottomSheetParent.getInstance(planListHeaderText, buttonText, new EmiCardListData(bankData, Mapper.INSTANCE.mapOrFlow(unifiedOfferBody, false, PromoHelper.INSTANCE.getInstance().getPaytmCashBack()), false, false, null, false, false, 0, null, null, false, false, 4092, null), new SavedCardPlanSelectionLister() { // from class: net.one97.paytm.nativesdk.common.helpers.EmiHelper$handleUnifiedResponse$emiDetailsBottomSheet$1
            @Override // net.one97.paytm.nativesdk.emi.listeners.SavedCardPlanSelectionLister
            public void onPlanSelected(Object card, EmiDetailsModel emiPlanDetails) {
                Intrinsics.checkNotNullParameter(card, "card");
                Intrinsics.checkNotNullParameter(emiPlanDetails, "emiPlanDetails");
                this.this$0.mEmiDetailsModel = emiPlanDetails;
                SavedCardPlanSelectionLister savedCardPlanSelectionLister = planSelectionLister;
                if (savedCardPlanSelectionLister != null) {
                    savedCardPlanSelectionLister.onPlanSelected(card, emiPlanDetails);
                }
            }
        });
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        emiDetailsBottomSheetParent.show(((AppCompatActivity) context).getSupportFragmentManager(), Reflection.getOrCreateKotlinClass(EmiDetailsBottomSheetParent.class).getSimpleName());
    }

    public final void applyOfferWithSelectedTenure(final Context context, ArrayList<ApplyPromoRequest.PaymentOption> paymentOption, final EmiDetailsModel emiDetails, final OrFlowEmiApiStateListener stateListener, final Consumer<ResponseDataCarrier<EmiDetailsModel>> responseCarrier) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentOption, "paymentOption");
        Intrinsics.checkNotNullParameter(emiDetails, "emiDetails");
        Intrinsics.checkNotNullParameter(stateListener, "stateListener");
        Intrinsics.checkNotNullParameter(responseCarrier, "responseCarrier");
        TenureDetail tenureDetails = emiDetails.getTenureDetails();
        Tenure tenure = tenureDetails != null ? tenureDetails.getTenure() : null;
        if (tenure == null) {
            responseCarrier.accept(new ResponseDataCarrier<>("Something went wrong"));
            return;
        }
        Iterator<T> it2 = paymentOption.iterator();
        while (it2.hasNext()) {
            ((ApplyPromoRequest.PaymentOption) it2.next()).setTenure(tenure);
        }
        stateListener.onStartProgress();
        NativeSDKRepository.INSTANCE.getInstance().applyOffer(true, paymentOption, null, null, new NativeSDKRepository.Callback<ApplyOfferResponse>() { // from class: net.one97.paytm.nativesdk.common.helpers.EmiHelper.applyOfferWithSelectedTenure.2
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, ApplyOfferResponse errorInfo) {
                Body body;
                ResultInfo resultInfo;
                Body body2;
                stateListener.onStopProgress();
                if ((errorInfo == null || (body2 = errorInfo.getBody()) == null) ? false : Intrinsics.areEqual(body2.getShowErrorMessage(), Boolean.FALSE)) {
                    return;
                }
                if (errorInfo != null && (body = errorInfo.getBody()) != null && (resultInfo = body.getResultInfo()) != null) {
                    OrFlowEmiApiStateListener orFlowEmiApiStateListener = stateListener;
                    if (ExtensionsKt.isNotNullNotBlank(resultInfo.getResultMsgRegional())) {
                        orFlowEmiApiStateListener.onError(resultInfo.getResultMsgRegional());
                        return;
                    }
                }
                stateListener.onError(context.getString(R.string.pg_promo_something_went_wrong));
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(ApplyOfferResponse response) {
                Body body;
                ResultInfo resultInfo;
                Body body2;
                List<UnifiedOffer> paymentDetails;
                String unifiedOffersToken;
                stateListener.onStopProgress();
                if (response != null && (body2 = response.getBody()) != null && (paymentDetails = body2.getPaymentDetails()) != null) {
                    EmiHelper emiHelper = this;
                    Consumer<ResponseDataCarrier<EmiDetailsModel>> consumer = responseCarrier;
                    EmiDetailsModel emiDetailsModel = emiDetails;
                    if (!paymentDetails.isEmpty()) {
                        Body body3 = response.getBody();
                        if (body3 == null || (unifiedOffersToken = body3.getUnifiedOffersToken()) == null) {
                            unifiedOffersToken = "";
                        }
                        emiHelper.savedUnifiedOfferBody = new UnifiedOfferBody(unifiedOffersToken, paymentDetails);
                        consumer.accept(new ResponseDataCarrier<>(emiDetailsModel));
                        return;
                    }
                }
                if (response != null && (body = response.getBody()) != null && (resultInfo = body.getResultInfo()) != null) {
                    OrFlowEmiApiStateListener orFlowEmiApiStateListener = stateListener;
                    if (ExtensionsKt.isNotNullNotBlank(resultInfo.getResultMsgRegional())) {
                        orFlowEmiApiStateListener.onError(resultInfo.getResultMsgRegional());
                        return;
                    }
                }
                stateListener.onError(context.getString(R.string.pg_promo_something_went_wrong));
            }
        });
    }

    public final void fetchAndShowEmiPlans(final Context context, ArrayList<ApplyPromoRequest.PaymentOption> paymentOption, final BankData bankData, final String buttonText, final SavedCardPlanSelectionLister planSelectionLister, final OrFlowEmiApiStateListener stateListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentOption, "paymentOption");
        Intrinsics.checkNotNullParameter(bankData, "bankData");
        Intrinsics.checkNotNullParameter(planSelectionLister, "planSelectionLister");
        Intrinsics.checkNotNullParameter(stateListener, "stateListener");
        final String string = context.getString(R.string.pg_plan_screen_bank_name, bankData.getBankNameToShow());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        UnifiedOfferBody unifiedOfferBody = this.unifiedOfferBodyResponse;
        if (unifiedOfferBody != null) {
            Intrinsics.checkNotNull(unifiedOfferBody);
            handleUnifiedResponse(context, unifiedOfferBody, bankData, string, buttonText, planSelectionLister);
        } else {
            stateListener.onStartProgress();
            NativeSDKRepository.INSTANCE.getInstance().applyOffer(true, paymentOption, null, null, new NativeSDKRepository.Callback<ApplyOfferResponse>() { // from class: net.one97.paytm.nativesdk.common.helpers.EmiHelper.fetchAndShowEmiPlans.1
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError error, ApplyOfferResponse errorInfo) {
                    Body body;
                    ResultInfo resultInfo;
                    Body body2;
                    stateListener.onStopProgress();
                    if ((errorInfo == null || (body2 = errorInfo.getBody()) == null) ? false : Intrinsics.areEqual(body2.getShowErrorMessage(), Boolean.FALSE)) {
                        return;
                    }
                    if (errorInfo != null && (body = errorInfo.getBody()) != null && (resultInfo = body.getResultInfo()) != null) {
                        OrFlowEmiApiStateListener orFlowEmiApiStateListener = stateListener;
                        if (ExtensionsKt.isNotNullNotBlank(resultInfo.getResultMsgRegional())) {
                            orFlowEmiApiStateListener.onError(resultInfo.getResultMsgRegional());
                            return;
                        }
                    }
                    stateListener.onError(context.getString(R.string.pg_promo_something_went_wrong));
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(ApplyOfferResponse response) {
                    Body body;
                    ResultInfo resultInfo;
                    Body body2;
                    List<UnifiedOffer> paymentDetails;
                    String unifiedOffersToken;
                    stateListener.onStopProgress();
                    if (response != null && (body2 = response.getBody()) != null && (paymentDetails = body2.getPaymentDetails()) != null) {
                        EmiHelper emiHelper = this;
                        Context context2 = context;
                        BankData bankData2 = bankData;
                        String str = string;
                        String str2 = buttonText;
                        SavedCardPlanSelectionLister savedCardPlanSelectionLister = planSelectionLister;
                        if (!paymentDetails.isEmpty()) {
                            Body body3 = response.getBody();
                            if (body3 == null || (unifiedOffersToken = body3.getUnifiedOffersToken()) == null) {
                                unifiedOffersToken = "";
                            }
                            UnifiedOfferBody unifiedOfferBody2 = new UnifiedOfferBody(unifiedOffersToken, paymentDetails);
                            emiHelper.unifiedOfferBodyResponse = unifiedOfferBody2;
                            emiHelper.handleUnifiedResponse(context2, unifiedOfferBody2, bankData2, str, str2, savedCardPlanSelectionLister);
                            return;
                        }
                    }
                    if (response != null && (body = response.getBody()) != null && (resultInfo = body.getResultInfo()) != null) {
                        OrFlowEmiApiStateListener orFlowEmiApiStateListener = stateListener;
                        if (ExtensionsKt.isNotNullNotBlank(resultInfo.getResultMsgRegional())) {
                            orFlowEmiApiStateListener.onError(resultInfo.getResultMsgRegional());
                            return;
                        }
                    }
                    stateListener.onError(context.getString(R.string.pg_promo_something_went_wrong));
                }
            });
        }
    }

    public final ArrayList<PaymentIntent> getEmiPaymentIntent() {
        return this.emiPaymentIntent;
    }

    public final String getEmiPlanData() {
        return this.emiPlanData;
    }

    public final EmiSubventionInfo getEmiSubventionInfo() {
        if (TextUtils.isEmpty(this.currentEmiPlanId) || TextUtils.isEmpty(this.emiFinalPrice) || this.emiOfferDetailsList == null) {
            return null;
        }
        return EmiUtil.createEmiSubventionInfoObject(this.currentEmiPlanId, AmountFormatUtils.parseDouble(this.emiFinalPrice), this.emiOfferDetailsList);
    }

    /* JADX INFO: renamed from: getSelectedPlanModel, reason: from getter */
    public final EmiDetailsModel getMEmiDetailsModel() {
        return this.mEmiDetailsModel;
    }

    public final UnifiedOfferBody getUnifiedOfferBody() {
        String planId;
        TenureDetail next;
        List<UnifiedOffer> unifiedOffer;
        UnifiedOfferBody unifiedOfferBody = this.savedUnifiedOfferBody;
        if (unifiedOfferBody == null) {
            return null;
        }
        if ((unifiedOfferBody != null ? unifiedOfferBody.getUnifiedOffer() : null) == null) {
            return null;
        }
        UnifiedOfferBody unifiedOfferBody2 = this.savedUnifiedOfferBody;
        String unifiedOffersToken = unifiedOfferBody2 != null ? unifiedOfferBody2.getUnifiedOffersToken() : null;
        if (unifiedOffersToken == null || unifiedOffersToken.length() == 0) {
            return null;
        }
        UnifiedOfferBody unifiedOfferBody3 = this.savedUnifiedOfferBody;
        if (unifiedOfferBody3 != null && (unifiedOffer = unifiedOfferBody3.getUnifiedOffer()) != null && unifiedOffer.isEmpty()) {
            return null;
        }
        EmiDetailsModel emiDetailsModel = this.mEmiDetailsModel;
        if (emiDetailsModel != null) {
            Intrinsics.checkNotNull(emiDetailsModel);
            planId = emiDetailsModel.getPlanId();
        } else {
            planId = null;
        }
        if (planId == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        UnifiedOfferBody unifiedOfferBody4 = this.savedUnifiedOfferBody;
        Intrinsics.checkNotNull(unifiedOfferBody4);
        List<UnifiedOffer> unifiedOffer2 = unifiedOfferBody4.getUnifiedOffer();
        Intrinsics.checkNotNull(unifiedOffer2);
        arrayList.addAll(unifiedOffer2);
        Object obj = arrayList.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        List<TenureDetail> tenureDetails = ((UnifiedOffer) obj).getTenureDetails();
        List<TenureDetail> list = tenureDetails;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Iterator<TenureDetail> it2 = tenureDetails.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!ExtensionsKt.equalsIgnoringCase(planId, next.getPlanId()));
        if (next == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(next);
        ((UnifiedOffer) arrayList.get(0)).setTenureDetails(arrayList2);
        return new UnifiedOfferBody(unifiedOffersToken, arrayList);
    }

    public final boolean isEMIOfferApplicableAndNotValid(Context context, final PayWithOtherInstrumentListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        if (!companion.getInstance().getIsPromoApplied() || !companion.getInstance().isPromoOnlyApplicableOnlyOnEMI() || this.mEmiDetailsModel != null) {
            return false;
        }
        DialogUtility.showTwoButtonDialogNew(context, context.getString(R.string.pg_emi_offer_remove_warning_title), context.getString(R.string.pg_emi_offer_remove_warning_message, !TextUtils.isEmpty(companion.getInstance().getSelectedPromoCode()) ? companion.getInstance().getSelectedPromoCode() : "The Offer"), "OK", "Cancel", new SetOnAlertButtonListeners() { // from class: net.one97.paytm.nativesdk.common.helpers.EmiHelper.isEMIOfferApplicableAndNotValid.1
            @Override // net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners
            public void onPositiveClicked() {
                listener.payWithOtherInstrument();
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners
            public void onNegativeClicked() {
            }
        });
        return true;
    }

    public final void resetEmiData() {
        this.mEmiDetailsModel = null;
        this.emiOfferDetailsList = null;
        this.currentEmiPlanId = null;
        this.currentEmiPosition = 0;
    }

    public final void sendEmiGAEvent(String subventionType) {
        String str;
        if (DirectPaymentBL.getInstance().isMultiItemEmiFlow()) {
            if (StringsKt.equals("ZERO_COST", subventionType, true)) {
                str = "zero cost emi";
            } else {
                str = StringsKt.equals("LOW_COST", subventionType, true) ? "low cost emi" : "emi available";
            }
            AnalyticsEventUtils.sendGaEvents(MapsKt.hashMapOf(TuplesKt.to("event_category", ScanNPayPaymentsConstants.EMI), TuplesKt.to("event_action", "emi_available_clicked"), TuplesKt.to("event_label", str), TuplesKt.to("event_label2", "bank offer express checkout"), TuplesKt.to("vertical_name", DirectPaymentBL.getInstance().getVerticalName())));
        }
    }

    public final void setEmiPaymentIntent(ArrayList<PaymentIntent> emiPaymentIntent) {
        this.emiPaymentIntent = emiPaymentIntent;
    }

    public final void startEmiActivity(Context context, BankData bankData, String paymentMode, String cardHash, final EmiBankHelperListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bankData, "bankData");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList<PaymentIntent> arrayList = this.emiPaymentIntent;
        int i10 = this.currentEmiPosition;
        EmiDetailsModel emiDetailsModel = this.mEmiDetailsModel;
        EmiUtil.startEmiPlanActivity(context, bankData, paymentMode, SDKConstants.OR_FLOW_SAVED_CARD, arrayList, null, i10, true, cardHash, emiDetailsModel != null ? emiDetailsModel.getPlanId() : null, new SetOnEmiClickListener() { // from class: net.one97.paytm.nativesdk.common.helpers.EmiHelper.startEmiActivity.1
            @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.SetOnEmiClickListener
            public void onClick(Object card, EmiDetailsModel emiDetailsModel2, int selectedPosition) {
                if (emiDetailsModel2 == null) {
                    return;
                }
                double emiGratificationCashbackAmount = emiDetailsModel2.getEmiGratificationCashbackAmount();
                EmiHelper.this.emiFinalPrice = ExtensionsKt.priceWithDecimal(Double.valueOf(emiDetailsModel2.getPayableAmount()));
                EmiHelper.this.mEmiDetailsModel = emiDetailsModel2;
                EmiHelper.this.emiPlanData = new Gson().toJson(emiDetailsModel2.getTenureDetails());
                EmiHelper.this.currentEmiPlanId = emiDetailsModel2.getPlanId();
                EmiHelper.this.currentEmiPosition = selectedPosition;
                String strPriceWithDecimal = ExtensionsKt.priceWithDecimal(Double.valueOf(emiDetailsModel2.getTotalAmountWithInterest()));
                String strPriceWithDecimal2 = ExtensionsKt.priceWithDecimal(emiDetailsModel2.getEffectiveAmount());
                EmiBankHelperListener emiBankHelperListener = listener;
                String str = EmiHelper.this.emiFinalPrice;
                if (str == null) {
                    str = "0";
                }
                emiBankHelperListener.onEmiSelect(str, strPriceWithDecimal, "", strPriceWithDecimal2, emiGratificationCashbackAmount, false, false);
            }
        });
    }

    public final ArrayList<PaymentIntent> updatePaymentIntentWithTenureDetails(ArrayList<PaymentIntent> paymentIntent) {
        TenureDetail tenureDetails;
        Tenure tenure;
        Intrinsics.checkNotNullParameter(paymentIntent, "paymentIntent");
        EmiDetailsModel emiDetailsModel = this.mEmiDetailsModel;
        if (emiDetailsModel != null && (tenureDetails = emiDetailsModel.getTenureDetails()) != null && (tenure = tenureDetails.getTenure()) != null) {
            Iterator<T> it2 = paymentIntent.iterator();
            while (it2.hasNext()) {
                ((PaymentIntent) it2.next()).setTenure(String.valueOf(tenure.getValue()));
            }
        }
        return paymentIntent;
    }
}
