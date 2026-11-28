package net.one97.paytm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.NativeSDKHelper;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.EmiPojoCreater;
import net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.emiSubvention.models.PlanDetail;
import net.one97.paytm.nativesdk.interfaces.CommonReviewViewListener;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u0004\u0018\u00010\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJG\u0010'\u001a\u00020\r2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010#\u001a\u0004\u0018\u00010\u00012\b\u0010$\u001a\u0004\u0018\u00010\u00032\u0006\u0010%\u001a\u00020 2\b\u0010&\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b'\u0010(J#\u0010-\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00101\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J!\u00106\u001a\u00020\r2\u0006\u00103\u001a\u00020 2\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b6\u00107J#\u0010:\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020 H\u0016¢\u0006\u0004\b<\u0010=J#\u0010A\u001a\u00020\r2\b\u00103\u001a\u0004\u0018\u00010>2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bA\u0010BJ#\u0010E\u001a\u00020\r2\b\u00103\u001a\u0004\u0018\u00010C2\b\u0010D\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u00020\r2\b\u0010D\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u00020\r2\b\u00103\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bJ\u0010KJ#\u0010L\u001a\u00020\r2\b\u00103\u001a\u0004\u0018\u00010\u00072\b\u0010D\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bL\u0010\u0016J\u0019\u0010M\u001a\u00020\r2\b\u0010D\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bM\u0010HJ\u000f\u0010N\u001a\u00020\rH\u0014¢\u0006\u0004\bN\u0010\u0006J\u0019\u0010Q\u001a\u00020\r2\b\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bQ\u0010RJI\u0010\\\u001a\u00020\r2\b\u0010T\u001a\u0004\u0018\u00010S2\u001a\u0010X\u001a\u0016\u0012\u0004\u0012\u00020V\u0018\u00010Uj\n\u0012\u0004\u0012\u00020V\u0018\u0001`W2\b\u0010Y\u001a\u0004\u0018\u00010\t2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0004\b\\\u0010]J]\u0010e\u001a\u00020\r2\b\u0010^\u001a\u0004\u0018\u00010\u00072\b\u0010_\u001a\u0004\u0018\u00010\u00072\b\u0010a\u001a\u0004\u0018\u00010`2\b\u0010c\u001a\u0004\u0018\u00010b2\u001a\u0010X\u001a\u0016\u0012\u0004\u0012\u00020V\u0018\u00010Uj\n\u0012\u0004\u0012\u00020V\u0018\u0001`W2\b\u0010d\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\be\u0010fJ7\u0010k\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010g\u001a\u0004\u0018\u00010\u00072\b\u0010i\u001a\u0004\u0018\u00010h2\b\u0010j\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\rH\u0016¢\u0006\u0004\bm\u0010\u0006J\u000f\u0010n\u001a\u00020\rH\u0016¢\u0006\u0004\bn\u0010\u0006J\u0019\u0010p\u001a\u0004\u0018\u00010o2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bp\u0010qR\u0018\u0010t\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010w\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\"\u0010}\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010=\"\u0004\b{\u0010|R#\u00101\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010y\u001a\u0004\b\u007f\u0010=\"\u0005\b\u0080\u0001\u0010|R\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001a\u0010c\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R,\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001d\u0010\u009c\u0001\u001a\u00030\u0097\u00018\u0006¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R*\u0010¤\u0001\u001a\u00030\u009d\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001¨\u0006¥\u0001"}, d2 = {"Lnet/one97/paytm/DeferredCheckoutPaymentActivity;", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient;", "Lnet/one97/paytm/AJRRechargePaymentActivity;", "Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider;", "Lnet/one97/paytm/nativesdk/interfaces/CommonReviewViewListener;", "<init>", "()V", "", "bridgeName", "Lorg/json/JSONObject;", "dataObject", "Landroid/content/Context;", "context", "", "wt5kWWR", "(Ljava/lang/String;Lorg/json/JSONObject;Landroid/content/Context;)V", "jsonObject", "gN3IwJ", "(Lorg/json/JSONObject;)V", p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "step", "m8HD8Uh", "(Ljava/lang/String;Ljava/lang/String;)V", AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApiResponseError;", "yxYvjLW", "(Lorg/json/JSONObject;)Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApiResponseError;", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "v0f69u99", "(Landroid/content/Intent;)Lorg/json/JSONObject;", "ydGOtm8", "", "isRetryFlow", "errorMsg", "requestClient", "subventionProvider", CJRWalletConstants.IS_BANK_OFFER_NEW, "reviewViewListener", "te3k8", "(ZLjava/lang/String;Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient;Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider;ZLnet/one97/paytm/nativesdk/interfaces/CommonReviewViewListener;)V", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$CallbackData;", "callBackData", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$OnCheckoutResponse;", "mCheckoutListener", "doCheckout", "(Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$CallbackData;Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$OnCheckoutResponse;)V", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApplyAnotherOfferListener;", "applyAnotherOfferListener", "applyAnotherOffer", "(Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApplyAnotherOfferListener;)V", "p0", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$OtherPayOptionsListener;", "otherPayOptionsListener", "onOtherPayModeSelected", "(ZLnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$OtherPayOptionsListener;)V", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$OnVerifyResponse;", "mVerifyListener", "verifyCart", "(Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$CallbackData;Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$OnVerifyResponse;)V", "isConvFeeEnabled", "()Z", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ShowOrderInfoFragment;", "", "p1", "createOrderInfoFragment", "(Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ShowOrderInfoFragment;Ljava/lang/Object;)V", "Landroid/os/Bundle;", "orderId", "onTransactionResponse", "(Landroid/os/Bundle;Ljava/lang/String;)V", "networkError", "(Ljava/lang/String;)V", "Lnet/one97/paytm/nativesdk/common/model/CustomVolleyError;", "onSessionExpire", "(Lnet/one97/paytm/nativesdk/common/model/CustomVolleyError;)V", "onTransactionCancel", "onBackPressedCancelTransaction", "onDestroy", "Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider$IBankListener;", "iBankProvider", "getBanks", "(Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider$IBankListener;)V", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "selectedBank", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "Lkotlin/collections/ArrayList;", EMIConstants.PAYMENT_INTENT, "andFlowOffers", "Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider$IBankTenureListener;", "tenureListener", "fetchTenures", "(Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;Ljava/util/ArrayList;Lorg/json/JSONObject;Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider$IBankTenureListener;)V", "response", p497q7.SFMiYa.EMI_PLAN_ID, "Lnet/one97/paytm/nativesdk/emiSubvention/models/PlanDetail;", "selPlanDetail", "Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider$IBankValidator;", "iBankListener", EMIConstants.AND_OFFERS, "validateTenure", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/emiSubvention/models/PlanDetail;Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider$IBankValidator;Ljava/util/ArrayList;Lorg/json/JSONObject;)V", EMIConstants.TENTURE_RESPONSE, "", "planInterval", "planId", "showBottomSheet", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "onResumeCallBack", "onStopCallBack", "Landroid/view/View;", "setItineraryReviewView", "(Landroid/content/Context;)Landroid/view/View;", "qCGxj", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$OnCheckoutResponse;", "checkoutListener", "jMuFaJ", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$OnVerifyResponse;", "verifyListener", "lJbmTkk", "Z", "getSelectOtherPaymentModes", "setSelectOtherPaymentModes", "(Z)V", "selectOtherPaymentModes", "nXpFZpm", "getApplyAnotherOffer", "setApplyAnotherOffer", "yCg4C59z", "Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider$IBankTenureListener;", "iBankTenureListener", "hmKWj3", "Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider$IBankValidator;", "iBankValidateListener", "bglEEIR", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "qi41xwp", "Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider$IBankListener;", "Lcj/N1vNRFSd;", "hYBrF", "Lcj/N1vNRFSd;", "getPhoenixPgCartReviewUI", "()Lcj/N1vNRFSd;", "setPhoenixPgCartReviewUI", "(Lcj/N1vNRFSd;)V", "phoenixPgCartReviewUI", "Lcj/RFQ3AA8;", "vpxfL5", "Lcj/RFQ3AA8;", "getEventListener", "()Lcj/RFQ3AA8;", "eventListener", "Lnet/one97/paytm/phoenix/util/JQAVH$MY3jR;", "ydWkWRd", "Lnet/one97/paytm/phoenix/util/JQAVH$MY3jR;", "getDeferredCheckoutListener", "()Lnet/one97/paytm/phoenix/util/JQAVH$MY3jR;", "setDeferredCheckoutListener", "(Lnet/one97/paytm/phoenix/util/JQAVH$MY3jR;)V", "deferredCheckoutListener", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeferredCheckoutPaymentActivity extends AJRRechargePaymentActivity implements PaytmSDKRequestClient, ISubventionProvider, CommonReviewViewListener {

    /* JADX INFO: renamed from: bglEEIR, reason: from kotlin metadata */
    public Context context;

    /* JADX INFO: renamed from: hYBrF, reason: from kotlin metadata */
    public p082cj.N1vNRFSd phoenixPgCartReviewUI;

    /* JADX INFO: renamed from: hmKWj3, reason: from kotlin metadata */
    public ISubventionProvider.IBankValidator iBankValidateListener;

    /* JADX INFO: renamed from: jMuFaJ, reason: from kotlin metadata */
    public PaytmSDKRequestClient.OnVerifyResponse verifyListener;

    /* JADX INFO: renamed from: lJbmTkk, reason: from kotlin metadata */
    public boolean selectOtherPaymentModes;

    /* JADX INFO: renamed from: nXpFZpm, reason: from kotlin metadata */
    public boolean applyAnotherOffer;

    /* JADX INFO: renamed from: qCGxj, reason: from kotlin metadata */
    public PaytmSDKRequestClient.OnCheckoutResponse checkoutListener;

    /* JADX INFO: renamed from: qi41xwp, reason: from kotlin metadata */
    public ISubventionProvider.IBankListener iBankListener;

    /* JADX INFO: renamed from: yCg4C59z, reason: from kotlin metadata */
    public ISubventionProvider.IBankTenureListener iBankTenureListener;

    /* JADX INFO: renamed from: vpxfL5, reason: from kotlin metadata */
    public final p082cj.RFQ3AA8 eventListener = new AAnYcst();

    /* JADX INFO: renamed from: ydWkWRd, reason: from kotlin metadata */
    public net.one97.paytm.phoenix.util.JQAVH.MY3jR deferredCheckoutListener = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements p082cj.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // p082cj.RFQ3AA8
        public void eszJ2B0a(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            Context context = DeferredCheckoutPaymentActivity.this.getContext();
            if (context != null) {
                DeferredCheckoutPaymentActivity deferredCheckoutPaymentActivity = DeferredCheckoutPaymentActivity.this;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("step", "verticalUI_action");
                jSONObject.put("verticalUIData", jsonObject);
                deferredCheckoutPaymentActivity.wt5kWWR("paytmDeferredCheckout", jSONObject, context);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements net.one97.paytm.phoenix.util.JQAVH.MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ JSONObject $jsonObject;
            int label;
            final /* synthetic */ DeferredCheckoutPaymentActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(DeferredCheckoutPaymentActivity deferredCheckoutPaymentActivity, JSONObject jSONObject, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = deferredCheckoutPaymentActivity;
                this.$jsonObject = jSONObject;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, this.$jsonObject, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ISubventionProvider.IBankListener iBankListener = this.this$0.iBankListener;
                if (iBankListener != null) {
                    iBankListener.onBankSuccessResponse(this.$jsonObject.toString());
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg extends SuspendLambda implements Function2 {
            final /* synthetic */ JSONArray $cartItems;
            final /* synthetic */ JSONObject $emiPlan;
            final /* synthetic */ String $finalPrice;
            final /* synthetic */ JSONObject $requestBody;
            int label;
            final /* synthetic */ DeferredCheckoutPaymentActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GU39Hcg(JSONObject jSONObject, JSONArray jSONArray, DeferredCheckoutPaymentActivity deferredCheckoutPaymentActivity, JSONObject jSONObject2, String str, Continuation<? super GU39Hcg> continuation) {
                super(2, continuation);
                this.$emiPlan = jSONObject;
                this.$cartItems = jSONArray;
                this.this$0 = deferredCheckoutPaymentActivity;
                this.$requestBody = jSONObject2;
                this.$finalPrice = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new GU39Hcg(this.$emiPlan, this.$cartItems, this.this$0, this.$requestBody, this.$finalPrice, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws JSONException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.$emiPlan.length() != 0) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("emi_plan", this.$emiPlan);
                        jSONObject.put("cart_items", this.$cartItems);
                    } catch (JSONException unused) {
                    }
                    String string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ISubventionProvider.IBankValidator iBankValidator = this.this$0.iBankValidateListener;
                    if (iBankValidator != null) {
                        iBankValidator.onBankSuccessResponse(String.valueOf(this.$requestBody), string, this.$finalPrice);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("step", "validate_EMI_plan_completed");
                    jSONObject2.put("issuccess", true);
                    Context context = this.this$0.getContext();
                    if (context != null) {
                        this.this$0.wt5kWWR("paytmChooseEMIPlan", jSONObject2, context);
                    }
                } else {
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("step", "validate_EMI_plan_completed");
                    jSONObject4.put("code", 1);
                    if (this.$emiPlan.length() == 0) {
                        jSONObject4.put(p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "Not able to fetch EMI plans from cart Object.");
                        ISubventionProvider.IBankValidator iBankValidator2 = this.this$0.iBankValidateListener;
                        if (iBankValidator2 != null) {
                            iBankValidator2.onBankError("Error", this.this$0.getResources().getString(R.string.jr_h5_emiPlans));
                        }
                    } else {
                        jSONObject4.put(p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "Not able to fetch cart_items from cart Object.");
                        ISubventionProvider.IBankValidator iBankValidator3 = this.this$0.iBankValidateListener;
                        if (iBankValidator3 != null) {
                            iBankValidator3.onBankError("Error", this.this$0.getResources().getString(R.string.jr_h5_cartItems));
                        }
                    }
                    jSONObject3.put(AddMoneyConstants.THIRD_PARTY_ERROR, jSONObject4);
                    PhoenixManager.sendErrorOnSubscribeEvent$default("paytmChooseEMIPlan", jSONObject3, this.this$0, false, 8, null);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class HicDZW extends SuspendLambda implements Function2 {
            final /* synthetic */ JSONObject $errorObj;
            int label;
            final /* synthetic */ DeferredCheckoutPaymentActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public HicDZW(DeferredCheckoutPaymentActivity deferredCheckoutPaymentActivity, JSONObject jSONObject, Continuation<? super HicDZW> continuation) {
                super(2, continuation);
                this.this$0 = deferredCheckoutPaymentActivity;
                this.$errorObj = jSONObject;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new HicDZW(this.this$0, this.$errorObj, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ISubventionProvider.IBankValidator iBankValidator = this.this$0.iBankValidateListener;
                if (iBankValidator != null) {
                    iBankValidator.onBankNetworkError(this.this$0.yxYvjLW(this.$errorObj));
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends SuspendLambda implements Function2 {
            final /* synthetic */ String $cartString;
            int label;
            final /* synthetic */ DeferredCheckoutPaymentActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(DeferredCheckoutPaymentActivity deferredCheckoutPaymentActivity, String str, Continuation<? super LNd998w> continuation) {
                super(2, continuation);
                this.this$0 = deferredCheckoutPaymentActivity;
                this.$cartString = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new LNd998w(this.this$0, this.$cartString, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ISubventionProvider.IBankTenureListener iBankTenureListener = this.this$0.iBankTenureListener;
                if (iBankTenureListener != null) {
                    iBankTenureListener.onBankSuccessResponse(this.$cartString);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.DeferredCheckoutPaymentActivity$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1578MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DeferredCheckoutPaymentActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1578MY3jR(DeferredCheckoutPaymentActivity deferredCheckoutPaymentActivity, Continuation<? super C1578MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = deferredCheckoutPaymentActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1578MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ISubventionProvider.IBankListener iBankListener = this.this$0.iBankListener;
                if (iBankListener != null) {
                    iBankListener.onBankError("Error", this.this$0.getResources().getString(R.string.jr_h5_bankdetails));
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1578MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends SuspendLambda implements Function2 {
            final /* synthetic */ JSONObject $errorObj;
            int label;
            final /* synthetic */ DeferredCheckoutPaymentActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N1vNRFSd(DeferredCheckoutPaymentActivity deferredCheckoutPaymentActivity, JSONObject jSONObject, Continuation<? super N1vNRFSd> continuation) {
                super(2, continuation);
                this.this$0 = deferredCheckoutPaymentActivity;
                this.$errorObj = jSONObject;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new N1vNRFSd(this.this$0, this.$errorObj, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ISubventionProvider.IBankTenureListener iBankTenureListener = this.this$0.iBankTenureListener;
                if (iBankTenureListener != null) {
                    iBankTenureListener.onBankNetworkError(this.this$0.yxYvjLW(this.$errorObj));
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ JSONObject $errorObj;
            int label;
            final /* synthetic */ DeferredCheckoutPaymentActivity this$0;

            /* JADX INFO: renamed from: net.one97.paytm.DeferredCheckoutPaymentActivity$MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1579MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ JSONObject $errorObj;
                int label;
                final /* synthetic */ DeferredCheckoutPaymentActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1579MY3jR(DeferredCheckoutPaymentActivity deferredCheckoutPaymentActivity, JSONObject jSONObject, Continuation<? super C1579MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = deferredCheckoutPaymentActivity;
                    this.$errorObj = jSONObject;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1579MY3jR(this.this$0, this.$errorObj, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ISubventionProvider.IBankTenureListener iBankTenureListener = this.this$0.iBankTenureListener;
                    if (iBankTenureListener == null) {
                        return null;
                    }
                    iBankTenureListener.onBankNetworkError(this.this$0.yxYvjLW(this.$errorObj));
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1579MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(DeferredCheckoutPaymentActivity deferredCheckoutPaymentActivity, JSONObject jSONObject, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.this$0 = deferredCheckoutPaymentActivity;
                this.$errorObj = jSONObject;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RFQ3AA8(this.this$0, this.$errorObj, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.MNBnd mNBndELbhX59K = kotlinx.coroutines.Q5YIo.eLbhX59K();
                C1579MY3jR c1579MY3jR = new C1579MY3jR(this.this$0, this.$errorObj, null);
                this.label = 1;
                Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, c1579MY3jR, this);
                return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 extends SuspendLambda implements Function2 {
            final /* synthetic */ PaytmSDKRequestClient.ApiResponseError $apiResponseError;
            int label;
            final /* synthetic */ DeferredCheckoutPaymentActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W7Cnq5(DeferredCheckoutPaymentActivity deferredCheckoutPaymentActivity, PaytmSDKRequestClient.ApiResponseError apiResponseError, Continuation<? super W7Cnq5> continuation) {
                super(2, continuation);
                this.this$0 = deferredCheckoutPaymentActivity;
                this.$apiResponseError = apiResponseError;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new W7Cnq5(this.this$0, this.$apiResponseError, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse = this.this$0.checkoutListener;
                if (onCheckoutResponse != null) {
                    onCheckoutResponse.onCheckoutError(this.$apiResponseError);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends SuspendLambda implements Function2 {
            final /* synthetic */ PaytmSDKRequestClient.CheckoutResponseData $responseData;
            int label;
            final /* synthetic */ DeferredCheckoutPaymentActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public XbU7b(DeferredCheckoutPaymentActivity deferredCheckoutPaymentActivity, PaytmSDKRequestClient.CheckoutResponseData checkoutResponseData, Continuation<? super XbU7b> continuation) {
                super(2, continuation);
                this.this$0 = deferredCheckoutPaymentActivity;
                this.$responseData = checkoutResponseData;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new XbU7b(this.this$0, this.$responseData, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse = this.this$0.checkoutListener;
                if (onCheckoutResponse != null) {
                    onCheckoutResponse.onCheckoutSuccess(this.$responseData);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR() {
        }

        @Override // net.one97.paytm.phoenix.util.JQAVH.MY3jR
        public void aXYSYCVY(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
            JSONArray jSONArray;
            JSONObject jSONObjectOptJSONObject;
            String strOptString = null;
            if (jSONObject == null) {
                if (jSONObject2 != null) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(DeferredCheckoutPaymentActivity.this), kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new HicDZW(DeferredCheckoutPaymentActivity.this, jSONObject2, null), 2, null);
                    return;
                }
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("emi_plan");
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
            }
            JSONObject jSONObject4 = jSONObjectOptJSONObject2;
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("cart");
            if (jSONObjectOptJSONObject3 == null || (jSONArray = jSONObjectOptJSONObject3.optJSONArray("cart_items")) == null) {
                jSONArray = new JSONArray();
            }
            JSONArray jSONArray2 = jSONArray;
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("paymentInfo");
            if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject(SDKConstants.KEY_PAYABLE_AMOUNT)) != null) {
                strOptString = jSONObjectOptJSONObject.optString("value");
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(DeferredCheckoutPaymentActivity.this), kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new GU39Hcg(jSONObject4, jSONArray2, DeferredCheckoutPaymentActivity.this, jSONObject3, strOptString, null), 2, null);
        }

        @Override // net.one97.paytm.phoenix.util.JQAVH.MY3jR
        public void bankEMI(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
            if (jSONObject == null || !jSONObject.has(EmiPojoCreater.EMI_BANK_DETAILS)) {
                if (jSONObject2 != null) {
                    kotlinx.coroutines.JQAVH.aXYSYCVY(null, new RFQ3AA8(DeferredCheckoutPaymentActivity.this, jSONObject2, null), 1, null);
                    return;
                }
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(EmiPojoCreater.EMI_BANK_DETAILS);
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            if (jSONArrayOptJSONArray.length() == 0) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(DeferredCheckoutPaymentActivity.this), kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new C1578MY3jR(DeferredCheckoutPaymentActivity.this, null), 2, null);
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("step", "validate_EMI_plan_completed");
                jSONObject4.put("code", 1);
                jSONObject4.put(p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "Not able to fetch bank details from  body");
                jSONObject3.put(AddMoneyConstants.THIRD_PARTY_ERROR, jSONObject3);
                PhoenixManager.sendErrorOnSubscribeEvent$default("paytmChooseEMIPlan", jSONObject3, DeferredCheckoutPaymentActivity.this, false, 8, null);
                return;
            }
            JSONObject jSONObject5 = new JSONObject();
            try {
                jSONObject5.put(EmiPojoCreater.EMI_BANK_DETAILS, jSONArrayOptJSONArray);
            } catch (JSONException unused) {
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(DeferredCheckoutPaymentActivity.this), kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new AAnYcst(DeferredCheckoutPaymentActivity.this, jSONObject5, null), 2, null);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("step", "get_banks_completed");
            jSONObject6.put("issuccess", true);
            Context context = DeferredCheckoutPaymentActivity.this.getContext();
            if (context != null) {
                DeferredCheckoutPaymentActivity.this.wt5kWWR("paytmChooseEMIPlan", jSONObject6, context);
            }
        }

        @Override // net.one97.paytm.phoenix.util.JQAVH.MY3jR
        public void eLbhX59K(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
            JSONArray jSONArray;
            if (jSONObject == null) {
                if (jSONObject2 != null) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(DeferredCheckoutPaymentActivity.this), kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new N1vNRFSd(DeferredCheckoutPaymentActivity.this, jSONObject2, null), 2, null);
                    return;
                }
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("cart");
            if (jSONObjectOptJSONObject == null || (jSONArray = jSONObjectOptJSONObject.optJSONArray("cart_items")) == null) {
                jSONArray = new JSONArray();
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("emi_plans");
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
            }
            if (jSONObjectOptJSONObject2.length() == 0) {
                ISubventionProvider.IBankTenureListener iBankTenureListener = DeferredCheckoutPaymentActivity.this.iBankTenureListener;
                if (iBankTenureListener != null) {
                    iBankTenureListener.onBankError("EMI option is not available on this bank", "Select other bank to avail EMI");
                    return;
                }
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("emi_plans", jSONObjectOptJSONObject2);
                jSONObject3.put("cart_items", jSONArray);
            } catch (JSONException unused) {
            }
            String string = jSONObject3.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(DeferredCheckoutPaymentActivity.this), kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new LNd998w(DeferredCheckoutPaymentActivity.this, string, null), 2, null);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("step", "fetch_EMI_tenures_completed");
            jSONObject4.put("issuccess", true);
            Context context = DeferredCheckoutPaymentActivity.this.getContext();
            if (context != null) {
                DeferredCheckoutPaymentActivity.this.wt5kWWR("paytmChooseEMIPlan", jSONObject4, context);
            }
        }

        @Override // net.one97.paytm.phoenix.util.JQAVH.MY3jR
        public void eszJ2B0a(PaytmSDKRequestClient.CheckoutResponseData responseData) {
            Intrinsics.checkNotNullParameter(responseData, "responseData");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(DeferredCheckoutPaymentActivity.this), kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new XbU7b(DeferredCheckoutPaymentActivity.this, responseData, null), 2, null);
        }

        @Override // net.one97.paytm.phoenix.util.JQAVH.MY3jR
        public void onCheckoutError(PaytmSDKRequestClient.ApiResponseError apiResponseError) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(DeferredCheckoutPaymentActivity.this), kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new W7Cnq5(DeferredCheckoutPaymentActivity.this, apiResponseError, null), 2, null);
        }

        @Override // net.one97.paytm.phoenix.util.JQAVH.MY3jR
        public void resetStep() {
            if (DeferredCheckoutPaymentActivity.this.isFinishing()) {
                return;
            }
            NativeSDKHelper.Companion.closePGScreen$default(NativeSDKHelper.INSTANCE, DeferredCheckoutPaymentActivity.this, null, 2, null);
            DeferredCheckoutPaymentActivity.this.finish();
        }

        @Override // net.one97.paytm.phoenix.util.JQAVH.MY3jR
        public void zDWsfFRp(JSONObject body) {
            Intrinsics.checkNotNullParameter(body, "body");
            DeferredCheckoutPaymentActivity.this.gN3IwJ(body);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    public static final void eQJA4mG(JSONObject jSONObject, DeferredCheckoutPaymentActivity deferredCheckoutPaymentActivity) throws JSONException {
        CJRRechargeCart cJRRechargeCart;
        String string;
        try {
            cJRRechargeCart = (CJRRechargeCart) new Gson().fromJson(jSONObject.toString(), new TypeToken<CJRRechargeCart>() { // from class: net.one97.paytm.DeferredCheckoutPaymentActivity$updateConvenienceFeeUi$1$cartResponse$1
            }.getType());
        } catch (Exception unused) {
            cJRRechargeCart = null;
        }
        if (cJRRechargeCart == null) {
            deferredCheckoutPaymentActivity.m8HD8Uh("Not a valid value for parameter :body", "updateConvenienceFee");
            return;
        }
        PaytmSDKRequestClient.ConvFeeResponse convFeeResponse = new PaytmSDKRequestClient.ConvFeeResponse();
        CJRCart cart = cJRRechargeCart.getCart();
        convFeeResponse.setAggregatePGConvFee(cart != null ? cart.getAggregatePGConvFee() : null);
        CJRCart cart2 = cJRRechargeCart.getCart();
        convFeeResponse.setTotalAmtIncConvFee(cart2 != null ? cart2.getFinalPrice() : null);
        if (jSONObject.has("cart") && jSONObject.getJSONObject("cart").has("pg_conv_fee_label")) {
            string = jSONObject.getJSONObject("cart").getString("pg_conv_fee_label");
            if (TextUtils.isEmpty(string)) {
                string = "";
            }
        } else {
            string = "";
        }
        PaytmSDKRequestClient.OnVerifyResponse onVerifyResponse = deferredCheckoutPaymentActivity.verifyListener;
        if (onVerifyResponse != null) {
            PaytmSDKRequestClient.VerifyResponseData verifyResponseData = new PaytmSDKRequestClient.VerifyResponseData();
            verifyResponseData.setConvFeeResponse(convFeeResponse);
            if (!TextUtils.isEmpty(string)) {
                verifyResponseData.getConvFeeResponse().setConvFeeLabel(string);
            }
            verifyResponseData.setVerifyModel(cJRRechargeCart);
            onVerifyResponse.onVerifySuccess(verifyResponseData);
        }
    }

    public static /* synthetic */ void zrwc2M8(DeferredCheckoutPaymentActivity deferredCheckoutPaymentActivity, String str, String str2, int i10, Object obj) throws JSONException {
        if ((i10 & 2) != 0) {
            str2 = "checkout";
        }
        deferredCheckoutPaymentActivity.m8HD8Uh(str, str2);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void applyAnotherOffer(PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "applyAnotherOffer");
        if (applyAnotherOfferListener != null) {
            this.applyAnotherOffer = true;
            applyAnotherOfferListener.onSuccess();
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void createOrderInfoFragment(PaytmSDKRequestClient.ShowOrderInfoFragment p10, Object p11) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "createOrderInfoFragment");
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void doCheckout(PaytmSDKRequestClient.CallbackData callBackData, PaytmSDKRequestClient.OnCheckoutResponse mCheckoutListener) throws JSONException {
        this.checkoutListener = mCheckoutListener;
        wt5kWWR("paytmDeferredCheckout", p082cj.AAnYcst.eszJ2B0a.eszJ2B0a(callBackData), this);
        PhoenixCommonUtils.eszJ2B0a.aB0u11(PhoenixCommonUtils.MY3jR.checkout);
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "doCheckout");
    }

    @Override // net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider
    public void fetchTenures(BankData selectedBank, ArrayList paymentIntent, JSONObject andFlowOffers, ISubventionProvider.IBankTenureListener tenureListener) throws JSONException {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "fetchTenures");
        this.iBankTenureListener = tenureListener;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("step", "fetch_EMI_tenures");
        jSONObject.put("bankData", new JSONObject(new Gson().toJson(selectedBank)));
        jSONObject.put("bankInfo", new JSONObject(new Gson().toJson(selectedBank)));
        jSONObject.put(EMIConstants.PAYMENT_INTENT, new JSONArray(new Gson().toJson(paymentIntent)));
        jSONObject.put("paymentOffers", andFlowOffers);
        wt5kWWR("paytmChooseEMIPlan", jSONObject, this);
    }

    public final void gN3IwJ(final JSONObject jsonObject) {
        runOnUiThread(new Runnable() { // from class: net.one97.paytm.XaeRKn
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                DeferredCheckoutPaymentActivity.eQJA4mG(jsonObject, this);
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider
    public void getBanks(ISubventionProvider.IBankListener iBankProvider) throws JSONException {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "getBanks");
        this.iBankListener = iBankProvider;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("step", "get_banks");
        jSONObject.put("success", "true");
        wt5kWWR("paytmChooseEMIPlan", jSONObject, this);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public boolean isConvFeeEnabled() {
        boolean booleanExtra = getIntent().getBooleanExtra("supportConvenienceFee", false);
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", String.valueOf(booleanExtra));
        return booleanExtra;
    }

    @Override // net.one97.paytm.AJRRechargePaymentActivity
    public /* bridge */ /* synthetic */ void jMuFaJ(boolean z10, String str, PaytmSDKRequestClient paytmSDKRequestClient, ISubventionProvider iSubventionProvider, Boolean bool, CommonReviewViewListener commonReviewViewListener) {
        te3k8(z10, str, paytmSDKRequestClient, iSubventionProvider, bool.booleanValue(), commonReviewViewListener);
    }

    public final void m8HD8Uh(String description, String step) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("step", step);
        jSONObject2.put("code", 2);
        jSONObject2.put(p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, description);
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, jSONObject2);
        PhoenixManager.sendErrorOnSubscribeEvent$default("paytmDeferredCheckout", jSONObject, this, false, 8, null);
        finish();
    }

    @Override // net.one97.paytm.AJRRechargePaymentActivity, net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
    public void networkError(String orderId) throws JSONException {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "networkError");
        zrwc2M8(this, "This is an internal Native Error", null, 2, null);
    }

    @Override // net.one97.paytm.AJRRechargePaymentActivity, net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
    public void onBackPressedCancelTransaction(String orderId) throws JSONException {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "onBackPressedCancelTransaction");
        if (this.selectOtherPaymentModes) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("step", "change_payment_method");
            wt5kWWR("paytmDeferredCheckout", jSONObject, this);
            this.selectOtherPaymentModes = false;
            return;
        }
        if (!this.applyAnotherOffer) {
            zrwc2M8(this, "Closed Payment Screen", null, 2, null);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("step", "change_promocode_method");
        wt5kWWR("paytmDeferredCheckout", jSONObject2, this);
        this.applyAnotherOffer = false;
    }

    @Override // net.one97.paytm.AJRRechargePaymentActivity, net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        net.one97.paytm.phoenix.util.JQAVH.eszJ2B0a.aXYSYCVY(null);
        PhoenixManager.unRegisterAlwaysActiveReceiver("paytmDeferredCheckout", this);
        PhoenixManager.unRegisterAlwaysActiveReceiver("paytmChooseEMIPlan", this);
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        phoenixCommonUtils.cNOKsX(false);
        phoenixCommonUtils.aB0u11(PhoenixCommonUtils.MY3jR.verify);
        super.onDestroy();
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void onOtherPayModeSelected(boolean p10, PaytmSDKRequestClient.OtherPayOptionsListener otherPayOptionsListener) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "onOtherPayModeSelected");
        this.selectOtherPaymentModes = true;
        PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
        apiResponseError.setShouldClosePG(true);
        if (otherPayOptionsListener != null) {
            otherPayOptionsListener.onError(apiResponseError);
        }
    }

    @Override // net.one97.paytm.nativesdk.interfaces.CommonReviewViewListener
    public void onResumeCallBack() {
        p082cj.N1vNRFSd n1vNRFSd = this.phoenixPgCartReviewUI;
        if (n1vNRFSd != null) {
            n1vNRFSd.ivfTYNl();
        }
    }

    @Override // net.one97.paytm.AJRRechargePaymentActivity, net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
    public void onSessionExpire(CustomVolleyError p10) throws JSONException {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "onSessionExpire");
        zrwc2M8(this, "This is an internal Native Error", null, 2, null);
    }

    @Override // net.one97.paytm.nativesdk.interfaces.CommonReviewViewListener
    public void onStopCallBack() {
        p082cj.N1vNRFSd n1vNRFSd = this.phoenixPgCartReviewUI;
        if (n1vNRFSd != null) {
            n1vNRFSd.osx7Pl0E();
        }
    }

    @Override // net.one97.paytm.AJRRechargePaymentActivity, net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
    public void onTransactionCancel(String p10, String orderId) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "onTransactionCancel");
    }

    @Override // net.one97.paytm.AJRRechargePaymentActivity, net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
    public void onTransactionResponse(Bundle p10, String orderId) throws JSONException {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "onTransactionResponse");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("step", "payment_completed");
        jSONObject.put("orderId", orderId);
        jSONObject.put("userCancelled", false);
        wt5kWWR("paytmDeferredCheckout", jSONObject, this);
        finish();
    }

    @Override // net.one97.paytm.nativesdk.interfaces.CommonReviewViewListener
    public View setItineraryReviewView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObjectYdGOtm8 = ydGOtm8(getIntent());
        if (jSONObjectYdGOtm8 == null) {
            return null;
        }
        p082cj.N1vNRFSd n1vNRFSd = new p082cj.N1vNRFSd();
        this.phoenixPgCartReviewUI = n1vNRFSd;
        return n1vNRFSd.zDWsfFRp(context, jSONObjectYdGOtm8, this.eventListener);
    }

    @Override // net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider
    public void showBottomSheet(Context context, String tenureResponse, Double planInterval, String planId) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "showBottomSheet");
    }

    public void te3k8(boolean isRetryFlow, String errorMsg, PaytmSDKRequestClient requestClient, ISubventionProvider subventionProvider, boolean isBankOfferNew, CommonReviewViewListener reviewViewListener) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "goForNativeSdkFlow");
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        JSONObject jSONObjectV0f69u99 = v0f69u99(intent);
        Boolean boolValueOf = jSONObjectV0f69u99 != null ? Boolean.valueOf(jSONObjectV0f69u99.optBoolean(CJRWalletConstants.IS_BANK_OFFER_NEW, false)) : null;
        this.context = this;
        if (PhoenixCommonUtils.eszJ2B0a.baBvqf()) {
            super.jMuFaJ(isRetryFlow, errorMsg, this, this, boolValueOf, this);
            net.one97.paytm.phoenix.util.JQAVH.eszJ2B0a.aXYSYCVY(this.deferredCheckoutListener);
        } else {
            super.jMuFaJ(isRetryFlow, errorMsg, this, null, boolValueOf, this);
            net.one97.paytm.phoenix.util.JQAVH.eszJ2B0a.aXYSYCVY(this.deferredCheckoutListener);
        }
    }

    public final JSONObject v0f69u99(Intent intent) {
        String stringExtra = intent.getStringExtra("phoenixVerticalAdditionalInfo");
        if (stringExtra != null) {
            return new JSONObject(stringExtra);
        }
        return null;
    }

    @Override // net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider
    public void validateTenure(String response, String plan_id, PlanDetail selPlanDetail, ISubventionProvider.IBankValidator iBankListener, ArrayList paymentIntent, JSONObject andOffers) throws JSONException {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "validateTenure");
        this.iBankValidateListener = iBankListener;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("step", "validate_EMI_plan");
        jSONObject.put("tenurePlanID", plan_id);
        jSONObject.put("itemPlan", new JSONObject(new Gson().toJson(selPlanDetail)));
        jSONObject.put(EMIConstants.PAYMENT_INTENT, new JSONArray(new Gson().toJson(paymentIntent)));
        jSONObject.put("paymentOffers", andOffers);
        wt5kWWR("paytmChooseEMIPlan", jSONObject, this);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void verifyCart(PaytmSDKRequestClient.CallbackData callBackData, PaytmSDKRequestClient.OnVerifyResponse mVerifyListener) throws JSONException {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "verifyCart");
        this.verifyListener = mVerifyListener;
        wt5kWWR("paytmDeferredCheckout", p082cj.AAnYcst.eszJ2B0a.aXYSYCVY(callBackData), this);
        if (isConvFeeEnabled()) {
            PhoenixCommonUtils.eszJ2B0a.aB0u11(PhoenixCommonUtils.MY3jR.updateConvenienceFee);
        }
    }

    public final void wt5kWWR(String bridgeName, JSONObject dataObject, Context context) throws JSONException {
        PhoenixManager.sendDataOnSubscribeEvent(bridgeName, dataObject, context);
    }

    public final JSONObject ydGOtm8(Intent intent) {
        String stringExtra = intent != null ? intent.getStringExtra("verticalUIDetails") : null;
        if (stringExtra != null) {
            try {
                return new JSONObject(stringExtra);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final PaytmSDKRequestClient.ApiResponseError yxYvjLW(JSONObject error) {
        PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
        apiResponseError.setShouldClosePG(true);
        apiResponseError.setStatusCode(error != null ? error.optInt("statusCode") : 0);
        apiResponseError.setErrorTitle(error != null ? error.optString("alertTitle") : null);
        apiResponseError.setErrorMsg(error != null ? error.optString("alertMessage") : null);
        return apiResponseError;
    }
}
