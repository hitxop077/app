package net.one97.paytm.nativesdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.widget.Toast;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener;
import net.one97.paytm.nativesdk.app.OnOrderCreatedListener;
import net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.app.UpiWalletCallbackListener;
import net.one97.paytm.nativesdk.common.listeners.NativeSDKListener;
import net.one97.paytm.nativesdk.common.listeners.UpiLiteTransactionListener;
import net.one97.paytm.nativesdk.common.model.CreateOrderModel;
import net.one97.paytm.nativesdk.common.model.CreateOrderResponse;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.model.VerticalAdditionalInfoModel;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.BankAccountDetails;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.UpiProfileDefaultBank;
import net.one97.paytm.nativesdk.instruments.upipush.upiUtility.LastUpiTxnHelper;
import net.one97.paytm.nativesdk.interfaces.CommonReviewViewListener;
import net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener;
import net.one97.paytm.nativesdk.trace.NativeSdkPrefTraceHelper;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.UvR31Td;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 y2\u00020\u00012\u00020\u0002:\u0001yB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J_\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00132\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020 2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u001d\u0010.\u001a\u00020 2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J%\u00102\u001a\u00020 2\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J#\u00106\u001a\u00020 2\b\u00104\u001a\u0004\u0018\u00010\u00072\b\u00105\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u00020 2\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020 H\u0016¢\u0006\u0004\b<\u0010=J-\u0010@\u001a\u00020 2\b\u00104\u001a\u0004\u0018\u00010\u00072\b\u00105\u001a\u0004\u0018\u00010\u00072\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u00020 2\b\u0010B\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bC\u0010DJ\u0019\u0010F\u001a\u00020#2\b\u0010E\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\bF\u0010GJ#\u0010H\u001a\u00020 2\b\u0010E\u001a\u0004\u0018\u00010#2\b\u00104\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bH\u0010IJ\u0019\u0010L\u001a\u00020 2\b\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020 H\u0016¢\u0006\u0004\bN\u0010=J]\u0010V\u001a\u00020 2\b\u0010O\u001a\u0004\u0018\u00010\u00072\b\u0010P\u001a\u0004\u0018\u00010\u00072\b\u0010Q\u001a\u0004\u0018\u00010\u00072\u0006\u0010S\u001a\u00020R2\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010T\u001a\u0004\u0018\u00010\u00072\b\u0010U\u001a\u0004\u0018\u00010\u00072\b\u0010E\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020 H\u0016¢\u0006\u0004\bX\u0010=R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010Y\u001a\u0004\bZ\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010`\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010_R\u0016\u0010a\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010_R\u0016\u0010b\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010]R$\u0010d\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR$\u0010j\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010]\u001a\u0004\bk\u0010\u0012\"\u0004\bl\u0010DR$\u0010n\u001a\u0004\u0018\u00010m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010tR\"\u0010u\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010_\u001a\u0004\bu\u0010v\"\u0004\bw\u0010x¨\u0006z"}, d2 = {"Lnet/one97/paytm/nativesdk/NativeSDKHelper;", "Landroidx/lifecycle/LksRT6;", "Lnet/one97/paytm/nativesdk/app/PaytmSDKCallbackListener;", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "", EMIConstants.TOTAL_PRICE, "mid", "Lnet/one97/paytm/nativesdk/PaytmSDK;", "getPaytmSDKForDeferredCheckout", "(Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/PaytmSDK;", "Ljava/util/HashMap;", "", "getGTMHashMap", "()Ljava/util/HashMap;", "getAuthorizationValue", "()Ljava/lang/String;", "", "isRetryFlow", "errorMsg", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient;", "requestClient", "upiResultIntent", "Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider;", "subventionProvider", CJRWalletConstants.IS_BANK_OFFER_NEW, "Lnet/one97/paytm/nativesdk/interfaces/CommonReviewViewListener;", "reviewViewListener", "", "initializeSDK", "(ZLjava/lang/String;Landroid/content/Intent;Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient;Landroid/content/Intent;Lnet/one97/paytm/nativesdk/emiSubvention/ISubventionProvider;ZLnet/one97/paytm/nativesdk/interfaces/CommonReviewViewListener;)V", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "Lnet/one97/paytm/nativesdk/common/listeners/NativeSDKListener;", "listener", "setSDKListener", "(Lnet/one97/paytm/nativesdk/common/listeners/NativeSDKListener;)V", "Lorg/json/JSONObject;", "pVerifyJson", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "pRechargeCart", "updateConvFeeHelper", "(Lorg/json/JSONObject;Lnet/one97/paytm/common/entity/CJRRechargeCart;)V", "", "eventMap", "performGAOperation", "(Ljava/util/Map;)V", "s", p497q7.SFMiYa.SELLAR_S1, "logCrashAnalytics", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "onTransactionResponse", "(Landroid/os/Bundle;)V", "networkError", "()V", "", "throwable", "logException", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "message", "onTransactionCancel", "(Ljava/lang/String;)V", "context", "getBaseContext", "(Landroid/content/Context;)Landroid/content/Context;", "openScreenViaDeeplink", "(Landroid/content/Context;Ljava/lang/String;)V", "Lnet/one97/paytm/nativesdk/common/model/CustomVolleyError;", AddMoneyConstants.THIRD_PARTY_ERROR, "onSessionExpire", "(Lnet/one97/paytm/nativesdk/common/model/CustomVolleyError;)V", "onBackPressedCancelTransaction", "flowName", "uri", "responseTime", "", "responseCode", "customMessage", "eventType", "logHawkEyeEvents", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "onBackPressedFinish", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "orderId", "Ljava/lang/String;", "isNewAppInvoke", "Z", SDKConstants.IS_BANK_OFFER, "isMWebAppInvoke", "isUpiPushExpressSdkFlow", "mLangCode", "paytmSDK", "Lnet/one97/paytm/nativesdk/PaytmSDK;", "getPaytmSDK", "()Lnet/one97/paytm/nativesdk/PaytmSDK;", "setPaytmSDK", "(Lnet/one97/paytm/nativesdk/PaytmSDK;)V", "mVerticalName", "getMVerticalName", "setMVerticalName", "Lnet/one97/paytm/recharge/common/utils/LksRT6;", "client", "Lnet/one97/paytm/recharge/common/utils/LksRT6;", "getClient", "()Lnet/one97/paytm/recharge/common/utils/LksRT6;", "setClient", "(Lnet/one97/paytm/recharge/common/utils/LksRT6;)V", "Lnet/one97/paytm/nativesdk/common/listeners/NativeSDKListener;", "isOffUsAndNotDeepLink", "()Z", "setOffUsAndNotDeepLink", "(Z)V", "Companion", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeSDKHelper implements androidx.lifecycle.LksRT6, PaytmSDKCallbackListener {
    public static final String SINGLE_INSTRUMENT_FLOW = "single_instrument_flow";
    public static final String TAG = "NativeSDKHelper";
    private final Activity activity;
    private net.one97.paytm.recharge.common.utils.LksRT6 client;
    private boolean isBankOffer;
    private boolean isMWebAppInvoke;
    private boolean isNewAppInvoke;
    private boolean isOffUsAndNotDeepLink;
    private boolean isUpiPushExpressSdkFlow;
    private NativeSDKListener listener;
    private String mLangCode;
    private String mVerticalName;
    private String orderId;
    private PaytmSDK paytmSDK;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u0003R\u0014\u0010\u001b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/NativeSDKHelper$Companion;", "", "<init>", "()V", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "", "arqcFetchError", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)Ljava/lang/String;", "errorMessage", "onTransactionError", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "saveActivityName", "", "closePGScreen", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/app/Activity;", "activity", "data", "Lnet/one97/paytm/nativesdk/common/listeners/UpiLiteTransactionListener;", "listener", "getARQCStatus", "(Landroid/app/Activity;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/listeners/UpiLiteTransactionListener;)V", "goForUpiLitePayment", "onDestroy", RkpDetection.RKP_TAG, "Ljava/lang/String;", "SINGLE_INSTRUMENT_FLOW", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String arqcFetchError(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) throws JSONException {
            String message;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", false);
            if (error == null || (message = error.getMessage()) == null) {
                message = "UPI Lite not supported";
            }
            jSONObject.put("errorMessage", message);
            jSONObject.put("errorCode", error != null ? Integer.valueOf(error.getStatusCode()) : null);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public static /* synthetic */ String arqcFetchError$default(Companion companion, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                n1vNRFSd = null;
            }
            return companion.arqcFetchError(n1vNRFSd);
        }

        public static /* synthetic */ void closePGScreen$default(Companion companion, Context context, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = "none";
            }
            companion.closePGScreen(context, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String onTransactionError(String errorMessage) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", false);
            if (errorMessage == null) {
                errorMessage = "Error Processing Transaction";
            }
            jSONObject.put("errorMessage", errorMessage);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final void closePGScreen(Context context, String saveActivityName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(saveActivityName, "saveActivityName");
            Intent intent = new Intent("kill");
            intent.putExtra(SDKConstants.SAVE_ACTIVITY, saveActivityName);
            aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(intent);
        }

        public final void getARQCStatus(Activity activity, String data, UpiLiteTransactionListener listener) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(listener, "listener");
            listener.responseData(arqcFetchError$default(this, null, 1, null));
        }

        public final void goForUpiLitePayment(Activity activity, String data, final UpiLiteTransactionListener listener) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(listener, "listener");
            try {
                JSONObject jSONObject = new JSONObject(data);
                String string = jSONObject.getString(SDKConstants.SESSION_ID);
                String string2 = jSONObject.getString(SDKConstants.MID);
                String string3 = jSONObject.getString("amount");
                String string4 = jSONObject.getString("orderId");
                String string5 = jSONObject.getString("txnToken");
                String strOptString = jSONObject.optString(SDKConstants.KEY_SDK_NAME);
                String strOptString2 = jSONObject.optString("sdkVersion");
                CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
                Context applicationContext = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
                C6.N1vNRFSd n1vNRFSd = C6.N1vNRFSd.eszJ2B0a;
                String strSMxPLer = C6.AAnYcst.sMxPLer(aAnYcstAXYSYCVY, SDKConstants.UPI_LITE_PAYMENT_DATA, "", false, 4, null);
                if (strSMxPLer == null) {
                    strSMxPLer = "";
                }
                String strZDWsfFRp = n1vNRFSd.zDWsfFRp(strSMxPLer, SDKConstants.UPI_LITE_PAYMENT_DATA);
                if (TextUtils.isEmpty(strZDWsfFRp)) {
                    listener.responseData(onTransactionError("ARQC not found"));
                    return;
                }
                if (strZDWsfFRp == null) {
                    strZDWsfFRp = "";
                }
                JSONObject jSONObject2 = new JSONObject(strZDWsfFRp);
                if (!jSONObject2.getString(SDKConstants.SESSION_ID).equals(string)) {
                    listener.responseData(onTransactionError("Session id mismatched"));
                    return;
                }
                NativeSDKHelper nativeSDKHelper = new NativeSDKHelper(activity);
                nativeSDKHelper.setSDKListener(new NativeSDKListener() { // from class: net.one97.paytm.nativesdk.NativeSDKHelper$Companion$goForUpiLitePayment$1
                    @Override // net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
                    public void networkError(String orderId) {
                        listener.responseData(NativeSDKHelper.INSTANCE.onTransactionError("network error"));
                    }

                    @Override // net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
                    public void onTransactionCancel(String p10, String orderId) {
                        listener.responseData(NativeSDKHelper.INSTANCE.onTransactionError("On transaction cancel"));
                    }

                    @Override // net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
                    public void onTransactionResponse(Bundle p10, String orderId) throws JSONException {
                        String string6;
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("success", true);
                        if (p10 == null || (string6 = p10.getString(SDKConstants.RESPONSE)) == null) {
                            string6 = "";
                        }
                        jSONObject3.put("data", string6);
                        UpiLiteTransactionListener upiLiteTransactionListener = listener;
                        String string7 = jSONObject3.toString();
                        Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
                        upiLiteTransactionListener.responseData(string7);
                    }

                    @Override // net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
                    public void onBackPressedFinish() {
                    }

                    @Override // net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
                    public void onBackPressedCancelTransaction(String orderId) {
                    }

                    @Override // net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
                    public void onSessionExpire(CustomVolleyError p10) {
                    }

                    @Override // net.one97.paytm.nativesdk.common.listeners.NativeSDKListener
                    public void openScreenViaDeeplink(Context context, String s10) {
                    }
                });
                DirectPaymentBL.getInstance().setNativePlusEnabled(true);
                nativeSDKHelper.setPaytmSDK(new PaytmSDK((Context) activity, string5, true, AmountFormatUtils.parseDouble(string3), string2, string4, (PaytmSDKCallbackListener) nativeSDKHelper));
                PaytmSDK paytmSDK = nativeSDKHelper.getPaytmSDK();
                if (paytmSDK != null) {
                    paytmSDK.startTransactionUpiPluginFlow(activity, jSONObject, jSONObject2, ZTkvew3.c1pvtY(activity), strOptString, strOptString2, new NativeSDKInteractor().getUpiWalletCallback());
                }
                aAnYcstAXYSYCVY.wtGiK9b(SDKConstants.UPI_LITE_PAYMENT_DATA, "", true);
            } catch (Exception e10) {
                listener.responseData(onTransactionError(e10.getMessage()));
            }
        }

        public final void onDestroy() {
            DirectPaymentBL.getInstance().setFetchPayCallRequired(true);
        }

        private Companion() {
        }
    }

    public NativeSDKHelper(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    private final String getAuthorizationValue() {
        return "Basic bWFya2V0LWFwcDo5YTA3MTc2Mi1hNDk5LTRiZDktOTE0YS00MzYxZTdjM2Y0YmM=";
    }

    private final PaytmSDK getPaytmSDKForDeferredCheckout(String totalPrice, String mid) throws JSONException {
        Double doubleOrNull;
        PaytmSDK paytmSDK = new PaytmSDK(this.activity, (totalPrice == null || (doubleOrNull = StringsKt.toDoubleOrNull(totalPrice)) == null) ? 0.0d : doubleOrNull.doubleValue(), mid, p497q7.LNd998w.d3penA(this.activity), this.mVerticalName, this, this.mLangCode);
        this.paytmSDK = paytmSDK;
        paytmSDK.setShowLogin(false);
        PaytmSDK paytmSDK2 = this.paytmSDK;
        if (paytmSDK2 != null) {
            paytmSDK2.setOrderCreatedListener(new OnOrderCreatedListener() { // from class: net.one97.paytm.nativesdk.NativeSDKHelper.getPaytmSDKForDeferredCheckout.1
                @Override // net.one97.paytm.nativesdk.app.OnOrderCreatedListener
                public void onOrderCreated(CreateOrderResponse createOrderResponse) {
                    if (createOrderResponse != null) {
                        NativeSDKHelper.this.orderId = createOrderResponse.getORDER_ID();
                    }
                }

                @Override // net.one97.paytm.nativesdk.app.OnOrderCreatedListener
                public void onOrderCreationError(CustomVolleyError customVolleyError, CreateOrderModel createOrderModel) {
                    if (customVolleyError != null) {
                        String errorMsg = customVolleyError.getErrorMsg();
                        Intent intent = new Intent();
                        intent.putExtra("error_msg", errorMsg);
                        NativeSDKHelper.this.getActivity().setResult(-1, intent);
                        NativeSDKHelper.this.getActivity().finish();
                    }
                }
            });
        }
        return this.paytmSDK;
    }

    public static /* synthetic */ void initializeSDK$default(NativeSDKHelper nativeSDKHelper, boolean z10, String str, Intent intent, PaytmSDKRequestClient paytmSDKRequestClient, Intent intent2, ISubventionProvider iSubventionProvider, boolean z11, CommonReviewViewListener commonReviewViewListener, int i10, Object obj) throws Exception {
        if ((i10 & 32) != 0) {
            iSubventionProvider = null;
        }
        if ((i10 & 64) != 0) {
            z11 = false;
        }
        if ((i10 & 128) != 0) {
            commonReviewViewListener = null;
        }
        nativeSDKHelper.initializeSDK(z10, str, intent, paytmSDKRequestClient, intent2, iSubventionProvider, z11, commonReviewViewListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeSDK$lambda$3(NativeSDKHelper nativeSDKHelper) {
        nativeSDKHelper.activity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeSDK$lambda$4(NativeSDKHelper nativeSDKHelper) {
        nativeSDKHelper.activity.finish();
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final Context getApplicationContext() {
        Context applicationContext = this.activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public Context getBaseContext(Context context) {
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = p563se.W7Cnq5.osx7Pl0E(context);
        Intrinsics.checkNotNullExpressionValue(contextThemeWrapperOsx7Pl0E, "wrapContext(...)");
        return contextThemeWrapperOsx7Pl0E;
    }

    public final net.one97.paytm.recharge.common.utils.LksRT6 getClient() {
        return this.client;
    }

    public final String getMVerticalName() {
        return this.mVerticalName;
    }

    public final PaytmSDK getPaytmSDK() {
        return this.paytmSDK;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0338  */
    /* JADX WARN: Code duplicated, block: B:103:0x0341  */
    /* JADX WARN: Code duplicated, block: B:106:0x0347  */
    /* JADX WARN: Code duplicated, block: B:107:0x0354  */
    /* JADX WARN: Code duplicated, block: B:109:0x035d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x035f  */
    /* JADX WARN: Code duplicated, block: B:113:0x036b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0375  */
    /* JADX WARN: Code duplicated, block: B:122:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:125:0x03d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x03d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:137:0x0441  */
    /* JADX WARN: Code duplicated, block: B:139:0x0445  */
    /* JADX WARN: Code duplicated, block: B:141:0x0453  */
    /* JADX WARN: Code duplicated, block: B:144:0x047a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0483 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:147:0x048c  */
    /* JADX WARN: Code duplicated, block: B:152:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:153:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:156:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:158:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:160:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:164:0x0511  */
    /* JADX WARN: Code duplicated, block: B:166:0x0519  */
    /* JADX WARN: Code duplicated, block: B:168:0x0521  */
    /* JADX WARN: Code duplicated, block: B:170:0x052a  */
    /* JADX WARN: Code duplicated, block: B:172:0x052e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0581  */
    /* JADX WARN: Code duplicated, block: B:176:0x059f  */
    /* JADX WARN: Code duplicated, block: B:177:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:179:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:181:0x0603  */
    /* JADX WARN: Code duplicated, block: B:184:0x0626  */
    /* JADX WARN: Code duplicated, block: B:189:0x0639  */
    /* JADX WARN: Code duplicated, block: B:192:0x0642  */
    /* JADX WARN: Code duplicated, block: B:195:0x064d  */
    /* JADX WARN: Code duplicated, block: B:200:0x065a  */
    /* JADX WARN: Code duplicated, block: B:203:0x0665  */
    /* JADX WARN: Code duplicated, block: B:206:0x0670  */
    /* JADX WARN: Code duplicated, block: B:209:0x068f  */
    /* JADX WARN: Code duplicated, block: B:210:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:213:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:216:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:221:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:224:0x0700  */
    /* JADX WARN: Code duplicated, block: B:227:0x070d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0728  */
    /* JADX WARN: Code duplicated, block: B:233:0x0735  */
    /* JADX WARN: Code duplicated, block: B:236:0x0764  */
    /* JADX WARN: Code duplicated, block: B:239:0x0788  */
    /* JADX WARN: Code duplicated, block: B:244:0x0799  */
    /* JADX WARN: Code duplicated, block: B:252:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:258:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:263:0x07d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:266:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:269:0x0847  */
    /* JADX WARN: Code duplicated, block: B:272:0x0858  */
    /* JADX WARN: Code duplicated, block: B:275:0x088b  */
    /* JADX WARN: Code duplicated, block: B:277:0x0894  */
    /* JADX WARN: Code duplicated, block: B:279:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:282:0x08d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:283:0x08d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:288:0x08df  */
    /* JADX WARN: Code duplicated, block: B:291:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:292:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:295:0x08f6  */
    /* JADX WARN: Code duplicated, block: B:298:0x0901  */
    /* JADX WARN: Code duplicated, block: B:299:0x091a  */
    /* JADX WARN: Code duplicated, block: B:301:0x091e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:302:0x0920  */
    /* JADX WARN: Code duplicated, block: B:303:0x0929  */
    /* JADX WARN: Code duplicated, block: B:305:0x092f  */
    /* JADX WARN: Code duplicated, block: B:306:0x0936  */
    /* JADX WARN: Code duplicated, block: B:308:0x093a  */
    /* JADX WARN: Code duplicated, block: B:309:0x0941  */
    /* JADX WARN: Code duplicated, block: B:311:0x0987  */
    /* JADX WARN: Code duplicated, block: B:313:0x098b  */
    /* JADX WARN: Code duplicated, block: B:316:0x09b4  */
    /* JADX WARN: Code duplicated, block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0322 A[ADDED_TO_REGION] */
    /* JADX WARN: Instruction removed from duplicated block: B:158:0x04c3, please report this as an issue */
    public final void initializeSDK(boolean isRetryFlow, String errorMsg, Intent intent, PaytmSDKRequestClient requestClient, Intent upiResultIntent, ISubventionProvider subventionProvider, boolean isBankOfferNew, CommonReviewViewListener reviewViewListener) throws Exception {
        CJRRechargeCart cJRRechargeCart;
        String stringExtra;
        String stringExtra2;
        String str;
        String str2;
        String str3;
        CJRRechargeCart cJRRechargeCart2;
        VerticalAdditionalInfoModel verticalAdditionalInfoModel;
        String str4;
        boolean booleanExtra;
        boolean booleanExtra2;
        boolean z10;
        String str5;
        boolean z11;
        int i10;
        String str6;
        boolean z12;
        String str7;
        String str8;
        boolean booleanExtra3;
        String str9;
        String str10;
        boolean z13;
        String str11;
        String str12;
        boolean z14;
        String str13;
        boolean z15;
        Server server;
        String str14;
        PaytmSDK paytmSDKForDeferredCheckout;
        String stringExtra3;
        Activity activity;
        CJRRechargeCart cJRRechargeCart3;
        String stringExtra4;
        PaytmSDK paytmSDK;
        PaytmSDK paytmSDK2;
        PaytmSDK paytmSDK3;
        PaytmSDK paytmSDK4;
        PaytmSDK paytmSDK5;
        PaytmSDK paytmSDK6;
        boolean z16;
        PaytmSDK paytmSDK7;
        String str15;
        NativeSDKInteractor nativeSDKInteractor;
        boolean z17;
        UpiPushCallbackListener upiPushCallbackListener;
        UpiWalletCallbackListener upiWalletCallback;
        PaytmSDK paytmSDK8;
        PaytmSDK paytmSDK9;
        PaytmSDK paytmSDK10;
        PaytmSDK paytmSDK11;
        Serializable serializableExtra;
        String strFk0tr;
        boolean z18;
        String str16;
        String str17;
        String str18;
        PaytmSDK paytmSDK12;
        PaytmSDK paytmSDK13;
        boolean z19;
        PaytmSDK paytmSDK14;
        Server server2;
        PaytmSDK paytmSDK15;
        PaytmSDK paytmSDK16;
        Intent intent2;
        String stringExtra5;
        String stringExtra6;
        String stringExtra7;
        SDKUtils sDKUtils;
        PaytmSDK paytmSDK17;
        Activity activity2;
        int i11;
        String str19;
        PaytmSDK paytmSDK18;
        PaytmSDK paytmSDK19;
        PaytmSDK paytmSDK20;
        final NativeSDKHelper nativeSDKHelper = this;
        Intrinsics.checkNotNullParameter(intent, "intent");
        JSONObject jSONObject = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        nativeSDKHelper.mLangCode = p503qe.Bv3FS.zDWsfFRp(nativeSDKHelper.getApplicationContext()) + "-IN";
        nativeSDKHelper.isBankOffer = intent.getBooleanExtra(SDKConstants.IS_BANK_OFFER, false);
        boolean booleanExtra4 = intent.getBooleanExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, false);
        nativeSDKHelper.isNewAppInvoke = intent.getBooleanExtra(p497q7.SFMiYa.ENABLE_PAYTM_TRANSPARENT_INVOKE, false);
        nativeSDKHelper.isMWebAppInvoke = intent.getBooleanExtra("mWebInvoke", false);
        nativeSDKHelper.mVerticalName = intent.getStringExtra("vertical_name");
        nativeSDKHelper.isUpiPushExpressSdkFlow = intent.getBooleanExtra("upi_push_native_token", false);
        String stringExtra8 = intent.getStringExtra("custSdkVersion");
        String stringExtra9 = intent.getStringExtra("checkout_product");
        String stringExtra10 = intent.getStringExtra("app_invoke_url");
        String stringExtra11 = intent.getStringExtra("aio_sdk_version");
        String stringExtra12 = intent.getStringExtra("cui_sdk_version");
        String str20 = "promo_context";
        boolean booleanExtra5 = intent.getBooleanExtra("pg_static_qr_flow", false);
        boolean booleanExtra6 = intent.getBooleanExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_FROM_THIRD_PARTY_APP, false);
        String strValueOf = intent.hasExtra(SDKConstants.KEY_MERCHANT_TYPE) ? String.valueOf(intent.getStringExtra(SDKConstants.KEY_MERCHANT_TYPE)) : "P";
        if (intent.hasExtra("verify")) {
            try {
                String stringExtra13 = intent.getStringExtra("verify");
                Intrinsics.checkNotNull(stringExtra13);
                jSONObject = new JSONObject(stringExtra13);
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
        if (intent.hasExtra(p497q7.SFMiYa.INTENT_CART)) {
            Serializable serializableExtra2 = intent.getSerializableExtra(p497q7.SFMiYa.INTENT_CART);
            Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type net.one97.paytm.common.entity.CJRRechargeCart");
            CJRRechargeCart cJRRechargeCart4 = (CJRRechargeCart) serializableExtra2;
            stringExtra = cJRRechargeCart4.getCart().getOrderTotal();
            cJRRechargeCart = cJRRechargeCart4;
        } else if (intent.hasExtra("price")) {
            stringExtra = intent.getStringExtra("price");
            cJRRechargeCart = null;
        } else {
            cJRRechargeCart = null;
            stringExtra = null;
        }
        boolean booleanExtra7 = booleanExtra4;
        boolean booleanExtra8 = intent.hasExtra("isLinkPayment") ? intent.getBooleanExtra("isLinkPayment", false) : false;
        if (TextUtils.isEmpty(stringExtra) && !booleanExtra8) {
            Activity activity3 = nativeSDKHelper.activity;
            Toast.makeText(activity3, activity3.getString(net.one97.paytm.R.string.error_in_payment), 0).show();
            throw new Exception(nativeSDKHelper.activity.getString(net.one97.paytm.R.string.error_in_payment));
        }
        if (intent.hasExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE)) {
            booleanExtra7 = intent.getBooleanExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, false);
        }
        if (intent.hasExtra("merchant_id")) {
            stringExtra2 = intent.getStringExtra("merchant_id");
            if (TextUtils.isEmpty(stringExtra2)) {
                stringExtra2 = intent.getStringExtra(p497q7.SFMiYa.OFFLINE_PG_MID);
            }
        } else {
            stringExtra2 = null;
        }
        if (TextUtils.isEmpty(stringExtra2) && !booleanExtra8) {
            stringExtra2 = intent.getStringExtra("mid");
        }
        String str21 = stringExtra2;
        nativeSDKHelper.orderId = intent.getStringExtra("orderid");
        String str22 = stringExtra9;
        if (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getMid()) && TextUtils.isEmpty(MerchantBL.getMerchantInstance().getOrderId())) {
            str = stringExtra10;
            str2 = stringExtra11;
        } else {
            str = stringExtra10;
            str2 = stringExtra11;
            if (!StringsKt.equals$default(str21, MerchantBL.getMerchantInstance().getMid(), false, 2, null) || (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getOrderId()) && !MerchantBL.getMerchantInstance().getOrderId().equals(nativeSDKHelper.orderId))) {
                PaytmSDK.clearInstance();
                PaytmSDK.setCheckoutCallbackListener(null);
                MerchantBL.getMerchantInstance().clearInstance();
                if ((booleanExtra7 || booleanExtra8 || nativeSDKHelper.isNewAppInvoke) && !DirectPaymentBL.getInstance().isStaticQrFlow()) {
                    INSTANCE.onDestroy();
                }
                nativeSDKHelper.paytmSDK = null;
            }
        }
        String stringExtra14 = intent.getStringExtra("txnToken");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("txnToken", intent.getStringExtra("txnToken"));
        jSONObject2.put(p497q7.SFMiYa.WX_AUTHENTICATE_KEY, true);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(ScanNPayPaymentsConstants.BODY, jSONObject2);
        jSONObject3.put(ScanNPayPaymentsConstants.HEAD, new JSONObject());
        String stringExtra15 = intent.getStringExtra("From");
        boolean zYgu2r = GTMLoader.pGHyP().ygu2r();
        StringBuilder sb2 = new StringBuilder();
        String str23 = stringExtra12;
        sb2.append("vertical-: ");
        sb2.append(stringExtra15);
        sb2.append(" AddMoney GTM: ");
        sb2.append(zYgu2r);
        String string = sb2.toString();
        String str24 = jGfEYZZVjlBl.wislv;
        UvR31Td.rjljd6i(str24, string);
        System.currentTimeMillis();
        NativeSdkPrefTraceHelper.INSTANCE.nativeSDK_GTM_Init();
        HashMap<String, Object> gTMHashMap = nativeSDKHelper.getGTMHashMap();
        boolean booleanExtra9 = intent.getBooleanExtra("isAOAMerchant", false);
        String stringExtra16 = intent.getStringExtra("verticalAdditionalInfo");
        if (!TextUtils.isEmpty(stringExtra16)) {
            try {
                str3 = "From";
                try {
                    VerticalAdditionalInfoModel verticalAdditionalInfoModel2 = (VerticalAdditionalInfoModel) new Gson().fromJson(stringExtra16, VerticalAdditionalInfoModel.class);
                    if (verticalAdditionalInfoModel2.getPgHost() != null) {
                        String routerBaseUrl = SDKUtility.getRouterBaseUrl();
                        verticalAdditionalInfoModel = verticalAdditionalInfoModel2;
                        Intrinsics.checkNotNullExpressionValue(routerBaseUrl, "getRouterBaseUrl(...)");
                        String pgHost = verticalAdditionalInfoModel.getPgHost();
                        Intrinsics.checkNotNull(pgHost);
                        stringExtra16 = stringExtra16;
                        stringExtra15 = stringExtra15;
                        cJRRechargeCart2 = cJRRechargeCart;
                        try {
                            if (StringsKt.contains$default((CharSequence) routerBaseUrl, (CharSequence) pgHost, false, 2, (Object) null)) {
                                Object obj = gTMHashMap.get(SDKConstants.PG_KEY_ROUTER_BASEURL);
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Any");
                                gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, obj);
                                booleanExtra9 = true;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            e.getMessage();
                        }
                    } else {
                        verticalAdditionalInfoModel = verticalAdditionalInfoModel2;
                        stringExtra16 = stringExtra16;
                        stringExtra15 = stringExtra15;
                        cJRRechargeCart2 = cJRRechargeCart;
                    }
                    if (verticalAdditionalInfoModel.getOm() != null) {
                        String om2 = verticalAdditionalInfoModel.getOm();
                        Intrinsics.checkNotNull(om2);
                        str4 = om2;
                    }
                } catch (Exception e12) {
                    e = e12;
                    cJRRechargeCart2 = cJRRechargeCart;
                    e.getMessage();
                    str4 = strValueOf;
                    DirectPaymentBL.getInstance().setGTMStringValues(gTMHashMap);
                    booleanExtra = intent.getBooleanExtra(p497q7.SFMiYa.EXTRA_INTENT_STARTED_FROM_RECHARGE, false);
                    booleanExtra2 = intent.getBooleanExtra(SDKConstants.IS_FROM_AIO, false);
                    String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_ROUTER_CHECK_REGEX, "^[0-9]*$");
                    if (!GTMLoader.pGHyP().mK94T(SDKConstants.PG_KEY_ROUTER_CHECK_REGEX_ENABLED, false)) {
                        z10 = true;
                        if (StringsKt.equals(str4, PaymentBankConstants.EXTRA_ALL_SLFD, z10)) {
                        }
                        if (booleanExtra9) {
                            Object obj2 = gTMHashMap.get(SDKConstants.PG_KEY_ROUTER_BASEURL);
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Any");
                            gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, obj2);
                            str5 = null;
                            z11 = false;
                        } else {
                            if (StringsKt.equals(str4, "O", true)) {
                                str5 = null;
                                z11 = false;
                            } else {
                                if (booleanExtra8) {
                                    str5 = null;
                                    i10 = 2;
                                    z11 = false;
                                    if (!StringsKt.equals$default(str4, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, false, 2, null)) {
                                    }
                                } else {
                                    str5 = null;
                                    i10 = 2;
                                    z11 = false;
                                }
                                if (StringsKt.equals$default(str4, "", z11, i10, str5)) {
                                }
                            }
                            gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_SECUREGW_BASE_URL));
                        }
                        boolean booleanExtra10 = intent.getBooleanExtra("isOffusAppInvokeFlow", z11);
                        NativeSdkPrefTraceHelper nativeSdkPrefTraceHelper = NativeSdkPrefTraceHelper.INSTANCE;
                        nativeSdkPrefTraceHelper.putNativeSDK_GTM_Atrributes("isNewAppInvoke", String.valueOf(nativeSDKHelper.isNewAppInvoke));
                        nativeSdkPrefTraceHelper.putNativeSDK_GTM_Atrributes("isFromAllInOne", String.valueOf(booleanExtra2));
                        nativeSdkPrefTraceHelper.putNativeSDK_GTM_Atrributes("isAOAMerchant", String.valueOf(booleanExtra9));
                        nativeSdkPrefTraceHelper.putNativeSDK_GTM_Atrributes("isOffusAppInvoke", String.valueOf(booleanExtra10));
                        nativeSdkPrefTraceHelper.putNativeSDK_GTM_Atrributes("isLinkPayment", String.valueOf(booleanExtra8));
                        nativeSdkPrefTraceHelper.stopSDK_GTM_Init_Trace(true);
                        String strRjljd6i = ZQB7k.eszJ2B0a.rjljd6i(jSONObject);
                        str6 = TextUtils.isEmpty(strRjljd6i) ? "" : strRjljd6i;
                        if (booleanExtra7) {
                        }
                        DirectPaymentBL.getInstance().setStaticQrFlow(booleanExtra5);
                        str7 = stringExtra15;
                        if (StringsKt.equals("Shopping_cart", str7, true)) {
                            str8 = stringExtra;
                            if (booleanExtra) {
                                activity = nativeSDKHelper.activity;
                                Intrinsics.checkNotNull(str6);
                                cJRRechargeCart3 = cJRRechargeCart2;
                                if (!ZQB7k.yxejkub(activity, str6, cJRRechargeCart3, true)) {
                                    if (StringsKt.equals("channel", str7, true)) {
                                        nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                        Unit unit = Unit.INSTANCE;
                                    } else {
                                        if (intent.hasExtra("isDeferredCheckoutEnable")) {
                                            booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                                        } else {
                                            booleanExtra3 = false;
                                        }
                                        if (GTMLoader.pGHyP().ygu2r()) {
                                            str10 = str3;
                                            stringExtra3 = intent.getStringExtra(str10);
                                            str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                            z13 = true;
                                            if (StringsKt.equals(str9, stringExtra3, true)) {
                                                nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                                UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                                if (requestClient != null) {
                                                    PaytmSDK paytmSDK21 = nativeSDKHelper.paytmSDK;
                                                    Intrinsics.checkNotNull(paytmSDK21);
                                                    paytmSDK21.setRequestClient(requestClient);
                                                    UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                                }
                                                Unit unit2 = Unit.INSTANCE;
                                            }
                                            str11 = str10;
                                            str14 = str9;
                                            z14 = booleanExtra2;
                                            str13 = stringExtra16;
                                        } else {
                                            str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                            str10 = str3;
                                            z13 = true;
                                        }
                                        if (booleanExtra3) {
                                            paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                            nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                                            if (requestClient != null) {
                                                Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                                paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                                            }
                                            Unit unit3 = Unit.INSTANCE;
                                            str11 = str10;
                                            str14 = str9;
                                            z14 = booleanExtra2;
                                            str13 = stringExtra16;
                                        } else {
                                            if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                                Activity activity4 = nativeSDKHelper.activity;
                                                Intrinsics.checkNotNull(str8);
                                                Double dValueOf = Double.valueOf(str8);
                                                Intrinsics.checkNotNullExpressionValue(dValueOf, "valueOf(...)");
                                                str12 = str9;
                                                str22 = str22;
                                                str = str;
                                                str2 = str2;
                                                str23 = str23;
                                                booleanExtra9 = booleanExtra9;
                                                str11 = str10;
                                                z14 = booleanExtra2;
                                                str13 = stringExtra16;
                                                str5 = str5;
                                                booleanExtra5 = booleanExtra5;
                                                PaytmSDK paytmSDK22 = new PaytmSDK(activity4, stringExtra14, true, dValueOf.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                                nativeSDKHelper.paytmSDK = paytmSDK22;
                                                paytmSDK22.setIsAppInvoke(z13);
                                                Unit unit4 = Unit.INSTANCE;
                                            } else {
                                                str5 = str5;
                                                str11 = str10;
                                                str12 = str9;
                                                booleanExtra5 = booleanExtra5;
                                                str22 = str22;
                                                str = str;
                                                str2 = str2;
                                                str23 = str23;
                                                booleanExtra9 = booleanExtra9;
                                                z14 = booleanExtra2;
                                                str13 = stringExtra16;
                                                z15 = z13;
                                                if (booleanExtra8) {
                                                    PaytmSDK paytmSDK23 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                                    nativeSDKHelper = nativeSDKHelper;
                                                    nativeSDKHelper.paytmSDK = paytmSDK23;
                                                    paytmSDK23.setIsAppInvoke(z15);
                                                    Unit unit5 = Unit.INSTANCE;
                                                } else {
                                                    Activity activity5 = nativeSDKHelper.activity;
                                                    String string2 = jSONObject3.toString();
                                                    Intrinsics.checkNotNull(str8);
                                                    Double dValueOf2 = Double.valueOf(str8);
                                                    Intrinsics.checkNotNullExpressionValue(dValueOf2, "valueOf(...)");
                                                    double dDoubleValue = dValueOf2.doubleValue();
                                                    String stringExtra17 = intent.getStringExtra("mid");
                                                    String str25 = nativeSDKHelper.orderId;
                                                    String str26 = nativeSDKHelper.mVerticalName;
                                                    if (p480pl.MY3jR.mTWLV()) {
                                                        server = Server.STAGING;
                                                    } else {
                                                        server = Server.PRODUCTION;
                                                    }
                                                    Server server3 = server;
                                                    str4 = str4;
                                                    z12 = z12;
                                                    str20 = str20;
                                                    booleanExtra7 = booleanExtra7;
                                                    str14 = str12;
                                                    PaytmSDK paytmSDK24 = new PaytmSDK(booleanExtra7, activity5, string2, this, dDoubleValue, stringExtra17, str25, "Paytm", str26, 0, server3, nativeSDKHelper.mLangCode);
                                                    nativeSDKHelper = this;
                                                    nativeSDKHelper.paytmSDK = paytmSDK24;
                                                    Unit unit6 = Unit.INSTANCE;
                                                }
                                            }
                                            str4 = str4;
                                            z12 = z12;
                                            str20 = str20;
                                            booleanExtra7 = booleanExtra7;
                                            str14 = str12;
                                        }
                                    }
                                } else if (StringsKt.equals("channel", str7, true)) {
                                    nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                    Unit unit7 = Unit.INSTANCE;
                                } else {
                                    if (intent.hasExtra("isDeferredCheckoutEnable")) {
                                        booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                                    } else {
                                        booleanExtra3 = false;
                                    }
                                    if (GTMLoader.pGHyP().ygu2r()) {
                                        str10 = str3;
                                        stringExtra3 = intent.getStringExtra(str10);
                                        str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                        z13 = true;
                                        if (StringsKt.equals(str9, stringExtra3, true)) {
                                            nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                            UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                            if (requestClient != null) {
                                                PaytmSDK paytmSDK25 = nativeSDKHelper.paytmSDK;
                                                Intrinsics.checkNotNull(paytmSDK25);
                                                paytmSDK25.setRequestClient(requestClient);
                                                UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                            }
                                            Unit unit8 = Unit.INSTANCE;
                                        }
                                        str11 = str10;
                                        str14 = str9;
                                        z14 = booleanExtra2;
                                        str13 = stringExtra16;
                                    } else {
                                        str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                        str10 = str3;
                                        z13 = true;
                                    }
                                    if (booleanExtra3) {
                                        paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                        nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                                        if (requestClient != null) {
                                            Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                            paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                                        }
                                        Unit unit9 = Unit.INSTANCE;
                                        str11 = str10;
                                        str14 = str9;
                                        z14 = booleanExtra2;
                                        str13 = stringExtra16;
                                    } else {
                                        if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                            Activity activity6 = nativeSDKHelper.activity;
                                            Intrinsics.checkNotNull(str8);
                                            Double dValueOf3 = Double.valueOf(str8);
                                            Intrinsics.checkNotNullExpressionValue(dValueOf3, "valueOf(...)");
                                            str12 = str9;
                                            str22 = str22;
                                            str = str;
                                            str2 = str2;
                                            str23 = str23;
                                            booleanExtra9 = booleanExtra9;
                                            str11 = str10;
                                            z14 = booleanExtra2;
                                            str13 = stringExtra16;
                                            str5 = str5;
                                            booleanExtra5 = booleanExtra5;
                                            PaytmSDK paytmSDK26 = new PaytmSDK(activity6, stringExtra14, true, dValueOf3.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                            nativeSDKHelper.paytmSDK = paytmSDK26;
                                            paytmSDK26.setIsAppInvoke(z13);
                                            Unit unit10 = Unit.INSTANCE;
                                        } else {
                                            str5 = str5;
                                            str11 = str10;
                                            str12 = str9;
                                            booleanExtra5 = booleanExtra5;
                                            str22 = str22;
                                            str = str;
                                            str2 = str2;
                                            str23 = str23;
                                            booleanExtra9 = booleanExtra9;
                                            z14 = booleanExtra2;
                                            str13 = stringExtra16;
                                            z15 = z13;
                                            if (booleanExtra8) {
                                                PaytmSDK paytmSDK27 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                                nativeSDKHelper = nativeSDKHelper;
                                                nativeSDKHelper.paytmSDK = paytmSDK27;
                                                paytmSDK27.setIsAppInvoke(z15);
                                                Unit unit11 = Unit.INSTANCE;
                                            } else {
                                                Activity activity7 = nativeSDKHelper.activity;
                                                String string3 = jSONObject3.toString();
                                                Intrinsics.checkNotNull(str8);
                                                Double dValueOf4 = Double.valueOf(str8);
                                                Intrinsics.checkNotNullExpressionValue(dValueOf4, "valueOf(...)");
                                                double dDoubleValue2 = dValueOf4.doubleValue();
                                                String stringExtra18 = intent.getStringExtra("mid");
                                                String str27 = nativeSDKHelper.orderId;
                                                String str28 = nativeSDKHelper.mVerticalName;
                                                if (p480pl.MY3jR.mTWLV()) {
                                                    server = Server.STAGING;
                                                } else {
                                                    server = Server.PRODUCTION;
                                                }
                                                Server server4 = server;
                                                str4 = str4;
                                                z12 = z12;
                                                str20 = str20;
                                                booleanExtra7 = booleanExtra7;
                                                str14 = str12;
                                                PaytmSDK paytmSDK28 = new PaytmSDK(booleanExtra7, activity7, string3, this, dDoubleValue2, stringExtra18, str27, "Paytm", str28, 0, server4, nativeSDKHelper.mLangCode);
                                                nativeSDKHelper = this;
                                                nativeSDKHelper.paytmSDK = paytmSDK28;
                                                Unit unit12 = Unit.INSTANCE;
                                            }
                                        }
                                        str4 = str4;
                                        z12 = z12;
                                        str20 = str20;
                                        booleanExtra7 = booleanExtra7;
                                        str14 = str12;
                                    }
                                }
                            } else if (StringsKt.equals("channel", str7, true)) {
                                nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                Unit unit13 = Unit.INSTANCE;
                            } else {
                                if (intent.hasExtra("isDeferredCheckoutEnable")) {
                                    booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                                } else {
                                    booleanExtra3 = false;
                                }
                                if (GTMLoader.pGHyP().ygu2r()) {
                                    str10 = str3;
                                    stringExtra3 = intent.getStringExtra(str10);
                                    str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                    z13 = true;
                                    if (StringsKt.equals(str9, stringExtra3, true)) {
                                        nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                        UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                        if (requestClient != null) {
                                            PaytmSDK paytmSDK29 = nativeSDKHelper.paytmSDK;
                                            Intrinsics.checkNotNull(paytmSDK29);
                                            paytmSDK29.setRequestClient(requestClient);
                                            UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                        }
                                        Unit unit14 = Unit.INSTANCE;
                                    }
                                    str11 = str10;
                                    str14 = str9;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                } else {
                                    str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                    str10 = str3;
                                    z13 = true;
                                }
                                if (booleanExtra3) {
                                    paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                    nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                                    if (requestClient != null) {
                                        Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                        paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                                    }
                                    Unit unit15 = Unit.INSTANCE;
                                    str11 = str10;
                                    str14 = str9;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                } else {
                                    if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                        Activity activity8 = nativeSDKHelper.activity;
                                        Intrinsics.checkNotNull(str8);
                                        Double dValueOf5 = Double.valueOf(str8);
                                        Intrinsics.checkNotNullExpressionValue(dValueOf5, "valueOf(...)");
                                        str12 = str9;
                                        str22 = str22;
                                        str = str;
                                        str2 = str2;
                                        str23 = str23;
                                        booleanExtra9 = booleanExtra9;
                                        str11 = str10;
                                        z14 = booleanExtra2;
                                        str13 = stringExtra16;
                                        str5 = str5;
                                        booleanExtra5 = booleanExtra5;
                                        PaytmSDK paytmSDK210 = new PaytmSDK(activity8, stringExtra14, true, dValueOf5.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                        nativeSDKHelper.paytmSDK = paytmSDK210;
                                        paytmSDK210.setIsAppInvoke(z13);
                                        Unit unit16 = Unit.INSTANCE;
                                    } else {
                                        str5 = str5;
                                        str11 = str10;
                                        str12 = str9;
                                        booleanExtra5 = booleanExtra5;
                                        str22 = str22;
                                        str = str;
                                        str2 = str2;
                                        str23 = str23;
                                        booleanExtra9 = booleanExtra9;
                                        z14 = booleanExtra2;
                                        str13 = stringExtra16;
                                        z15 = z13;
                                        if (booleanExtra8) {
                                            PaytmSDK paytmSDK211 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                            nativeSDKHelper = nativeSDKHelper;
                                            nativeSDKHelper.paytmSDK = paytmSDK211;
                                            paytmSDK211.setIsAppInvoke(z15);
                                            Unit unit17 = Unit.INSTANCE;
                                        } else {
                                            Activity activity9 = nativeSDKHelper.activity;
                                            String string4 = jSONObject3.toString();
                                            Intrinsics.checkNotNull(str8);
                                            Double dValueOf6 = Double.valueOf(str8);
                                            Intrinsics.checkNotNullExpressionValue(dValueOf6, "valueOf(...)");
                                            double dDoubleValue3 = dValueOf6.doubleValue();
                                            String stringExtra19 = intent.getStringExtra("mid");
                                            String str29 = nativeSDKHelper.orderId;
                                            String str210 = nativeSDKHelper.mVerticalName;
                                            if (p480pl.MY3jR.mTWLV()) {
                                                server = Server.STAGING;
                                            } else {
                                                server = Server.PRODUCTION;
                                            }
                                            Server server5 = server;
                                            str4 = str4;
                                            z12 = z12;
                                            str20 = str20;
                                            booleanExtra7 = booleanExtra7;
                                            str14 = str12;
                                            PaytmSDK paytmSDK212 = new PaytmSDK(booleanExtra7, activity9, string4, this, dDoubleValue3, stringExtra19, str29, "Paytm", str210, 0, server5, nativeSDKHelper.mLangCode);
                                            nativeSDKHelper = this;
                                            nativeSDKHelper.paytmSDK = paytmSDK212;
                                            Unit unit18 = Unit.INSTANCE;
                                        }
                                    }
                                    str4 = str4;
                                    z12 = z12;
                                    str20 = str20;
                                    booleanExtra7 = booleanExtra7;
                                    str14 = str12;
                                }
                            }
                            if (subventionProvider != 0) {
                                paytmSDK20.setSubventionProvider(subventionProvider);
                                Unit unit19 = Unit.INSTANCE;
                            }
                            stringExtra4 = intent.getStringExtra("appInvokeFrom");
                            paytmSDK = nativeSDKHelper.paytmSDK;
                            if (paytmSDK != null) {
                                paytmSDK.setAppInvokeFrom(stringExtra4);
                                Unit unit20 = Unit.INSTANCE;
                            }
                            paytmSDK2 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK2 != null) {
                                paytmSDK2.setIsBankOfferNew(isBankOfferNew);
                                Unit unit21 = Unit.INSTANCE;
                            }
                            if (reviewViewListener != null) {
                                paytmSDK19.setCommonReviewViewListener(reviewViewListener);
                                Unit unit22 = Unit.INSTANCE;
                            }
                            paytmSDK3 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK3 != null) {
                                paytmSDK3.setIsAOAMerchant(booleanExtra9);
                                Unit unit23 = Unit.INSTANCE;
                            }
                            paytmSDK4 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK4 != null) {
                                paytmSDK4.setMerchantType(str4);
                                Unit unit24 = Unit.INSTANCE;
                            }
                            paytmSDK5 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK5 != null) {
                                paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
                                Unit unit25 = Unit.INSTANCE;
                            }
                            paytmSDK6 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK6 != null) {
                                z16 = false;
                                paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
                                Unit unit26 = Unit.INSTANCE;
                            } else {
                                z16 = false;
                            }
                            paytmSDK7 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK7 != null) {
                                paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
                                Unit unit27 = Unit.INSTANCE;
                            }
                            str15 = str20;
                            if (intent.hasExtra(str15)) {
                                paytmSDK18.setPromoContext(intent.getStringExtra(str15));
                                Unit unit28 = Unit.INSTANCE;
                            }
                            nativeSDKInteractor = new NativeSDKInteractor();
                            z17 = z12;
                            upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
                            upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
                            paytmSDK8 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK8 != null) {
                                paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
                                Unit unit29 = Unit.INSTANCE;
                            }
                            NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
                            LastUpiTxnHelper lastUpiTxnHelper = LastUpiTxnHelper.INSTANCE;
                            QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
                            Context applicationContext = nativeSDKHelper.activity.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            lastUpiTxnHelper.setPrefWrapperMT(mY3jR.aXYSYCVY(applicationContext));
                            paytmSDK9 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK9 != null) {
                                paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
                                Unit unit30 = Unit.INSTANCE;
                            }
                            paytmSDK10 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK10 != null) {
                                paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
                                Unit unit31 = Unit.INSTANCE;
                            }
                            PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
                            UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
                            paytmSDK11 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK11 != null) {
                                paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
                                Unit unit32 = Unit.INSTANCE;
                            }
                            serializableExtra = intent.getSerializableExtra("extraParams");
                            if (serializableExtra != null) {
                                PaytmSDK paytmSDK30 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK30);
                                paytmSDK30.setExtraParamsFromSdk((HashMap) serializableExtra);
                                Unit unit33 = Unit.INSTANCE;
                            }
                            PaytmSDK paytmSDK31 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK31);
                            paytmSDK31.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
                            PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
                            strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
                            if (TextUtils.isEmpty(strFk0tr)) {
                                strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
                            }
                            String str30 = strFk0tr;
                            boolean booleanExtra11 = intent.getBooleanExtra("native_plus_enabled", false);
                            PaytmSDK paytmSDK32 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK32);
                            paytmSDK32.setNativePlusEnabled(booleanExtra11);
                            PaytmSDK paytmSDK33 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK33);
                            z18 = z14;
                            paytmSDK33.setIsFromAllInOneSDK(z18);
                            str16 = str22;
                            if (str16 != null) {
                                PaytmSDK paytmSDK34 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK34);
                                paytmSDK34.setCheckoutProduct(str16);
                            }
                            if (z18) {
                                PaytmSDK paytmSDK35 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK35);
                                paytmSDK35.setAioSDKVersion(str19);
                            }
                            str17 = str23;
                            if (str17 != null) {
                                PaytmSDK paytmSDK36 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK36);
                                paytmSDK36.setCustomUISDKVersion(str17);
                            }
                            str18 = str;
                            if (str18 != null) {
                                PaytmSDK paytmSDK37 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK37);
                                paytmSDK37.setAppInvokeUrl(str18);
                            }
                            if (booleanExtra8) {
                                PaytmSDK paytmSDK38 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK38);
                                paytmSDK38.setTransparentAppInvoke(false);
                            } else {
                                PaytmSDK paytmSDK39 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK39);
                                paytmSDK39.setTransparentAppInvoke(false);
                            }
                            PaytmSDK paytmSDK40 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK40);
                            paytmSDK40.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
                            PaytmSDK paytmSDK41 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK41);
                            paytmSDK41.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
                            PaytmSDK paytmSDK42 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK42);
                            paytmSDK42.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str30, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
                            PaytmSDK paytmSDK43 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK43);
                            paytmSDK43.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str30);
                            PaytmSDK paytmSDK44 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK44);
                            paytmSDK44.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
                            paytmSDK12 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK12 != null) {
                                paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
                                Unit unit34 = Unit.INSTANCE;
                            }
                            paytmSDK13 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK13 != null) {
                                paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
                                Unit unit35 = Unit.INSTANCE;
                            }
                            C6.AAnYcst aAnYcstAXYSYCVY = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
                            PaytmSDK paytmSDK45 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK45);
                            paytmSDK45.setEnablePaytmAssist(aAnYcstAXYSYCVY.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
                            if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
                                if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                                    paytmSDK17 = nativeSDKHelper.paytmSDK;
                                    Intrinsics.checkNotNull(paytmSDK17);
                                    activity2 = nativeSDKHelper.activity;
                                    i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
                                } else {
                                    paytmSDK17 = nativeSDKHelper.paytmSDK;
                                    Intrinsics.checkNotNull(paytmSDK17);
                                    activity2 = nativeSDKHelper.activity;
                                    i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
                                }
                                paytmSDK17.setHeaderLabelText(activity2.getString(i11));
                            }
                            PaytmSDK paytmSDK46 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK46);
                            paytmSDK46.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
                                @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
                                public final void finishActivity() {
                                    NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
                                }
                            });
                            PaytmSDK paytmSDK47 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK47);
                            paytmSDK47.setIsRetryTransaction(isRetryFlow);
                            PaytmSDK paytmSDK48 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK48);
                            paytmSDK48.setRetryErrorMsg(errorMsg);
                            z19 = booleanExtra7 ? true : true;
                            paytmSDK14 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK14 != null) {
                                paytmSDK14.setIsOffus(z19, z17);
                                Unit unit36 = Unit.INSTANCE;
                            }
                            if (p480pl.MY3jR.mTWLV()) {
                                server2 = Server.STAGING;
                            } else {
                                server2 = Server.PRODUCTION;
                            }
                            PaytmSDK.setServer(server2);
                            paytmSDK15 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK15 != null) {
                                paytmSDK15.setVerticalAdditionalInfo(str13);
                                Unit unit37 = Unit.INSTANCE;
                            }
                            if (nativeSDKHelper.isBankOffer) {
                                PaytmSDK paytmSDK49 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK49);
                                paytmSDK49.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                                    @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                                    public final void finishActivity() {
                                        NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                                    }
                                });
                                PaytmSDK paytmSDK50 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK50);
                                paytmSDK50.startTransactionOrFlow();
                                Unit unit38 = Unit.INSTANCE;
                            } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                if (upiResultIntent != null) {
                                    intent2 = upiResultIntent;
                                    stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
                                } else {
                                    intent2 = upiResultIntent;
                                    stringExtra5 = str5;
                                }
                                if (intent2 != null) {
                                    stringExtra6 = intent2.getStringExtra("seq_no");
                                } else {
                                    stringExtra6 = str5;
                                }
                                if (intent2 != null) {
                                    stringExtra7 = intent2.getStringExtra("device_id");
                                } else {
                                    stringExtra7 = str5;
                                }
                                String stringExtra20 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
                                String stringExtra21 = intent.getStringExtra("upi_bankAccount_details_json");
                                Gson gson = new Gson();
                                Object objFromJson = gson.fromJson(stringExtra21, (Class<Object>) BankAccountDetails.BankAccount.class);
                                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                                UpiProfileDefaultBank upiProfileDefaultBank = new UpiProfileDefaultBank();
                                upiProfileDefaultBank.setDebitBank((BankAccountDetails.BankAccount) objFromJson);
                                upiProfileDefaultBank.setVirtualAddress(stringExtra20);
                                PaytmSDK paytmSDK51 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK51);
                                paytmSDK51.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson.toJson(upiProfileDefaultBank), stringExtra8);
                                Unit unit39 = Unit.INSTANCE;
                            } else {
                                paytmSDK16 = nativeSDKHelper.paytmSDK;
                                if (paytmSDK16 != null) {
                                    paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                                    Unit unit40 = Unit.INSTANCE;
                                }
                            }
                            net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
                            DirectPaymentBL.getInstance().setPennyDropFlow(false);
                            DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
                            sDKUtils = SDKUtils.INSTANCE;
                            if (sDKUtils.IsOlderPrefCleared()) {
                            }
                            sDKUtils.clearSharedPrefOnBackgroundCoroutine();
                            sDKUtils.setOlderPrefCleared();
                        }
                        PaytmSDK paytmSDKForDeferredCheckout2 = nativeSDKHelper.getPaytmSDKForDeferredCheckout(stringExtra, str21);
                        nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout2;
                        Intrinsics.checkNotNull(paytmSDKForDeferredCheckout2);
                        paytmSDKForDeferredCheckout2.setRequestClient(p594te.MY3jR.ivfTYNl());
                        PaytmSDK paytmSDK52 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK52);
                        paytmSDK52.setSubventionProvider(p594te.MY3jR.mTWLV());
                        PaytmSDK paytmSDK53 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK53);
                        paytmSDK53.setTotalCashBackAmount(intent.getDoubleExtra("Cashback", 0.0d));
                        Unit unit41 = Unit.INSTANCE;
                        str14 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                        str11 = str3;
                        z14 = booleanExtra2;
                        str13 = stringExtra16;
                        if (subventionProvider != 0) {
                            paytmSDK20.setSubventionProvider(subventionProvider);
                            Unit unit110 = Unit.INSTANCE;
                        }
                        stringExtra4 = intent.getStringExtra("appInvokeFrom");
                        paytmSDK = nativeSDKHelper.paytmSDK;
                        if (paytmSDK != null) {
                            paytmSDK.setAppInvokeFrom(stringExtra4);
                            Unit unit210 = Unit.INSTANCE;
                        }
                        paytmSDK2 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK2 != null) {
                            paytmSDK2.setIsBankOfferNew(isBankOfferNew);
                            Unit unit211 = Unit.INSTANCE;
                        }
                        if (reviewViewListener != null) {
                            paytmSDK19.setCommonReviewViewListener(reviewViewListener);
                            Unit unit212 = Unit.INSTANCE;
                        }
                        paytmSDK3 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK3 != null) {
                            paytmSDK3.setIsAOAMerchant(booleanExtra9);
                            Unit unit213 = Unit.INSTANCE;
                        }
                        paytmSDK4 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK4 != null) {
                            paytmSDK4.setMerchantType(str4);
                            Unit unit214 = Unit.INSTANCE;
                        }
                        paytmSDK5 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK5 != null) {
                            paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
                            Unit unit215 = Unit.INSTANCE;
                        }
                        paytmSDK6 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK6 != null) {
                            z16 = false;
                            paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
                            Unit unit216 = Unit.INSTANCE;
                        } else {
                            z16 = false;
                        }
                        paytmSDK7 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK7 != null) {
                            paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
                            Unit unit217 = Unit.INSTANCE;
                        }
                        str15 = str20;
                        if (intent.hasExtra(str15)) {
                            paytmSDK18.setPromoContext(intent.getStringExtra(str15));
                            Unit unit218 = Unit.INSTANCE;
                        }
                        nativeSDKInteractor = new NativeSDKInteractor();
                        z17 = z12;
                        upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
                        upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
                        paytmSDK8 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK8 != null) {
                            paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
                            Unit unit219 = Unit.INSTANCE;
                        }
                        NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
                        LastUpiTxnHelper lastUpiTxnHelper2 = LastUpiTxnHelper.INSTANCE;
                        QLaNltKD.MY3jR mY3jR2 = QLaNltKD.eszJ2B0a;
                        Context applicationContext2 = nativeSDKHelper.activity.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                        lastUpiTxnHelper2.setPrefWrapperMT(mY3jR2.aXYSYCVY(applicationContext2));
                        paytmSDK9 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK9 != null) {
                            paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
                            Unit unit310 = Unit.INSTANCE;
                        }
                        paytmSDK10 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK10 != null) {
                            paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
                            Unit unit311 = Unit.INSTANCE;
                        }
                        PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
                        UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
                        paytmSDK11 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK11 != null) {
                            paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
                            Unit unit312 = Unit.INSTANCE;
                        }
                        serializableExtra = intent.getSerializableExtra("extraParams");
                        if (serializableExtra != null) {
                            PaytmSDK paytmSDK310 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK310);
                            paytmSDK310.setExtraParamsFromSdk((HashMap) serializableExtra);
                            Unit unit313 = Unit.INSTANCE;
                        }
                        PaytmSDK paytmSDK311 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK311);
                        paytmSDK311.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
                        PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
                        strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
                        if (TextUtils.isEmpty(strFk0tr)) {
                            strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
                        }
                        String str31 = strFk0tr;
                        boolean booleanExtra12 = intent.getBooleanExtra("native_plus_enabled", false);
                        PaytmSDK paytmSDK312 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK312);
                        paytmSDK312.setNativePlusEnabled(booleanExtra12);
                        PaytmSDK paytmSDK313 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK313);
                        z18 = z14;
                        paytmSDK313.setIsFromAllInOneSDK(z18);
                        str16 = str22;
                        if (str16 != null) {
                            PaytmSDK paytmSDK314 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK314);
                            paytmSDK314.setCheckoutProduct(str16);
                        }
                        if (z18) {
                            PaytmSDK paytmSDK315 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK315);
                            paytmSDK315.setAioSDKVersion(str19);
                        }
                        str17 = str23;
                        if (str17 != null) {
                            PaytmSDK paytmSDK316 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK316);
                            paytmSDK316.setCustomUISDKVersion(str17);
                        }
                        str18 = str;
                        if (str18 != null) {
                            PaytmSDK paytmSDK317 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK317);
                            paytmSDK317.setAppInvokeUrl(str18);
                        }
                        if (booleanExtra8) {
                            PaytmSDK paytmSDK318 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK318);
                            paytmSDK318.setTransparentAppInvoke(false);
                        } else {
                            PaytmSDK paytmSDK319 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK319);
                            paytmSDK319.setTransparentAppInvoke(false);
                        }
                        PaytmSDK paytmSDK410 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK410);
                        paytmSDK410.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
                        PaytmSDK paytmSDK411 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK411);
                        paytmSDK411.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
                        PaytmSDK paytmSDK412 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK412);
                        paytmSDK412.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str31, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
                        PaytmSDK paytmSDK413 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK413);
                        paytmSDK413.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str31);
                        PaytmSDK paytmSDK414 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK414);
                        paytmSDK414.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
                        paytmSDK12 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK12 != null) {
                            paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
                            Unit unit314 = Unit.INSTANCE;
                        }
                        paytmSDK13 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK13 != null) {
                            paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
                            Unit unit315 = Unit.INSTANCE;
                        }
                        C6.AAnYcst aAnYcstAXYSYCVY2 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
                        PaytmSDK paytmSDK415 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK415);
                        paytmSDK415.setEnablePaytmAssist(aAnYcstAXYSYCVY2.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
                        if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
                            if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                                paytmSDK17 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK17);
                                activity2 = nativeSDKHelper.activity;
                                i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
                            } else {
                                paytmSDK17 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK17);
                                activity2 = nativeSDKHelper.activity;
                                i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
                            }
                            paytmSDK17.setHeaderLabelText(activity2.getString(i11));
                        }
                        PaytmSDK paytmSDK416 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK416);
                        paytmSDK416.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
                            @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
                            public final void finishActivity() {
                                NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
                            }
                        });
                        PaytmSDK paytmSDK417 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK417);
                        paytmSDK417.setIsRetryTransaction(isRetryFlow);
                        PaytmSDK paytmSDK418 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK418);
                        paytmSDK418.setRetryErrorMsg(errorMsg);
                        if (booleanExtra7) {
                        }
                        paytmSDK14 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK14 != null) {
                            paytmSDK14.setIsOffus(z19, z17);
                            Unit unit316 = Unit.INSTANCE;
                        }
                        if (p480pl.MY3jR.mTWLV()) {
                            server2 = Server.STAGING;
                        } else {
                            server2 = Server.PRODUCTION;
                        }
                        PaytmSDK.setServer(server2);
                        paytmSDK15 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK15 != null) {
                            paytmSDK15.setVerticalAdditionalInfo(str13);
                            Unit unit317 = Unit.INSTANCE;
                        }
                        if (nativeSDKHelper.isBankOffer) {
                            PaytmSDK paytmSDK419 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK419);
                            paytmSDK419.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                                @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                                public final void finishActivity() {
                                    NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                                }
                            });
                            PaytmSDK paytmSDK54 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK54);
                            paytmSDK54.startTransactionOrFlow();
                            Unit unit318 = Unit.INSTANCE;
                        } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                            if (upiResultIntent != null) {
                                intent2 = upiResultIntent;
                                stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
                            } else {
                                intent2 = upiResultIntent;
                                stringExtra5 = str5;
                            }
                            if (intent2 != null) {
                                stringExtra6 = intent2.getStringExtra("seq_no");
                            } else {
                                stringExtra6 = str5;
                            }
                            if (intent2 != null) {
                                stringExtra7 = intent2.getStringExtra("device_id");
                            } else {
                                stringExtra7 = str5;
                            }
                            String stringExtra22 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
                            String stringExtra23 = intent.getStringExtra("upi_bankAccount_details_json");
                            Gson gson2 = new Gson();
                            Object objFromJson2 = gson2.fromJson(stringExtra23, (Class<Object>) BankAccountDetails.BankAccount.class);
                            Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                            UpiProfileDefaultBank upiProfileDefaultBank2 = new UpiProfileDefaultBank();
                            upiProfileDefaultBank2.setDebitBank((BankAccountDetails.BankAccount) objFromJson2);
                            upiProfileDefaultBank2.setVirtualAddress(stringExtra22);
                            PaytmSDK paytmSDK55 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK55);
                            paytmSDK55.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson2.toJson(upiProfileDefaultBank2), stringExtra8);
                            Unit unit319 = Unit.INSTANCE;
                        } else {
                            paytmSDK16 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK16 != null) {
                                paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                                Unit unit42 = Unit.INSTANCE;
                            }
                        }
                        net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
                        DirectPaymentBL.getInstance().setPennyDropFlow(false);
                        DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
                        sDKUtils = SDKUtils.INSTANCE;
                        if (sDKUtils.IsOlderPrefCleared()) {
                            sDKUtils.clearSharedPrefOnBackgroundCoroutine();
                            sDKUtils.setOlderPrefCleared();
                        }
                    }
                    z10 = true;
                    if (StringsKt.equals(str4, PaymentBankConstants.EXTRA_ALL_SLFD, z10)) {
                    }
                    if (booleanExtra9) {
                        Object obj3 = gTMHashMap.get(SDKConstants.PG_KEY_ROUTER_BASEURL);
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Any");
                        gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, obj3);
                        str5 = null;
                        z11 = false;
                    } else {
                        if (StringsKt.equals(str4, "O", true)) {
                            if (booleanExtra8) {
                                str5 = null;
                                i10 = 2;
                                z11 = false;
                                if (!StringsKt.equals$default(str4, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, false, 2, null)) {
                                }
                            } else {
                                str5 = null;
                                i10 = 2;
                                z11 = false;
                            }
                            if (StringsKt.equals$default(str4, "", z11, i10, str5)) {
                            }
                        } else {
                            str5 = null;
                            z11 = false;
                        }
                        gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_SECUREGW_BASE_URL));
                    }
                    boolean booleanExtra13 = intent.getBooleanExtra("isOffusAppInvokeFlow", z11);
                    NativeSdkPrefTraceHelper nativeSdkPrefTraceHelper2 = NativeSdkPrefTraceHelper.INSTANCE;
                    nativeSdkPrefTraceHelper2.putNativeSDK_GTM_Atrributes("isNewAppInvoke", String.valueOf(nativeSDKHelper.isNewAppInvoke));
                    nativeSdkPrefTraceHelper2.putNativeSDK_GTM_Atrributes("isFromAllInOne", String.valueOf(booleanExtra2));
                    nativeSdkPrefTraceHelper2.putNativeSDK_GTM_Atrributes("isAOAMerchant", String.valueOf(booleanExtra9));
                    nativeSdkPrefTraceHelper2.putNativeSDK_GTM_Atrributes("isOffusAppInvoke", String.valueOf(booleanExtra13));
                    nativeSdkPrefTraceHelper2.putNativeSDK_GTM_Atrributes("isLinkPayment", String.valueOf(booleanExtra8));
                    nativeSdkPrefTraceHelper2.stopSDK_GTM_Init_Trace(true);
                    String strRjljd6i2 = ZQB7k.eszJ2B0a.rjljd6i(jSONObject);
                    if (TextUtils.isEmpty(strRjljd6i2)) {
                    }
                    if (booleanExtra7) {
                    }
                    DirectPaymentBL.getInstance().setStaticQrFlow(booleanExtra5);
                    str7 = stringExtra15;
                    if (StringsKt.equals("Shopping_cart", str7, true)) {
                        str8 = stringExtra;
                        if (booleanExtra) {
                            activity = nativeSDKHelper.activity;
                            Intrinsics.checkNotNull(str6);
                            cJRRechargeCart3 = cJRRechargeCart2;
                            if (!ZQB7k.yxejkub(activity, str6, cJRRechargeCart3, true)) {
                                if (StringsKt.equals("channel", str7, true)) {
                                    nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                    Unit unit111 = Unit.INSTANCE;
                                } else {
                                    if (intent.hasExtra("isDeferredCheckoutEnable")) {
                                        booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                                    } else {
                                        booleanExtra3 = false;
                                    }
                                    if (GTMLoader.pGHyP().ygu2r()) {
                                        str10 = str3;
                                        stringExtra3 = intent.getStringExtra(str10);
                                        str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                        z13 = true;
                                        if (StringsKt.equals(str9, stringExtra3, true)) {
                                            nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                            UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                            if (requestClient != null) {
                                                PaytmSDK paytmSDK213 = nativeSDKHelper.paytmSDK;
                                                Intrinsics.checkNotNull(paytmSDK213);
                                                paytmSDK213.setRequestClient(requestClient);
                                                UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                            }
                                            Unit unit112 = Unit.INSTANCE;
                                        }
                                        str11 = str10;
                                        str14 = str9;
                                        z14 = booleanExtra2;
                                        str13 = stringExtra16;
                                    } else {
                                        str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                        str10 = str3;
                                        z13 = true;
                                    }
                                    if (booleanExtra3) {
                                        paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                        nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                                        if (requestClient != null) {
                                            Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                            paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                                        }
                                        Unit unit113 = Unit.INSTANCE;
                                        str11 = str10;
                                        str14 = str9;
                                        z14 = booleanExtra2;
                                        str13 = stringExtra16;
                                    } else {
                                        if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                            Activity activity10 = nativeSDKHelper.activity;
                                            Intrinsics.checkNotNull(str8);
                                            Double dValueOf7 = Double.valueOf(str8);
                                            Intrinsics.checkNotNullExpressionValue(dValueOf7, "valueOf(...)");
                                            str12 = str9;
                                            str22 = str22;
                                            str = str;
                                            str2 = str2;
                                            str23 = str23;
                                            booleanExtra9 = booleanExtra9;
                                            str11 = str10;
                                            z14 = booleanExtra2;
                                            str13 = stringExtra16;
                                            str5 = str5;
                                            booleanExtra5 = booleanExtra5;
                                            PaytmSDK paytmSDK214 = new PaytmSDK(activity10, stringExtra14, true, dValueOf7.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                            nativeSDKHelper.paytmSDK = paytmSDK214;
                                            paytmSDK214.setIsAppInvoke(z13);
                                            Unit unit114 = Unit.INSTANCE;
                                        } else {
                                            str5 = str5;
                                            str11 = str10;
                                            str12 = str9;
                                            booleanExtra5 = booleanExtra5;
                                            str22 = str22;
                                            str = str;
                                            str2 = str2;
                                            str23 = str23;
                                            booleanExtra9 = booleanExtra9;
                                            z14 = booleanExtra2;
                                            str13 = stringExtra16;
                                            z15 = z13;
                                            if (booleanExtra8) {
                                                PaytmSDK paytmSDK215 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                                nativeSDKHelper = nativeSDKHelper;
                                                nativeSDKHelper.paytmSDK = paytmSDK215;
                                                paytmSDK215.setIsAppInvoke(z15);
                                                Unit unit115 = Unit.INSTANCE;
                                            } else {
                                                Activity activity11 = nativeSDKHelper.activity;
                                                String string5 = jSONObject3.toString();
                                                Intrinsics.checkNotNull(str8);
                                                Double dValueOf8 = Double.valueOf(str8);
                                                Intrinsics.checkNotNullExpressionValue(dValueOf8, "valueOf(...)");
                                                double dDoubleValue4 = dValueOf8.doubleValue();
                                                String stringExtra110 = intent.getStringExtra("mid");
                                                String str211 = nativeSDKHelper.orderId;
                                                String str212 = nativeSDKHelper.mVerticalName;
                                                if (p480pl.MY3jR.mTWLV()) {
                                                    server = Server.STAGING;
                                                } else {
                                                    server = Server.PRODUCTION;
                                                }
                                                Server server6 = server;
                                                str4 = str4;
                                                z12 = z12;
                                                str20 = str20;
                                                booleanExtra7 = booleanExtra7;
                                                str14 = str12;
                                                PaytmSDK paytmSDK216 = new PaytmSDK(booleanExtra7, activity11, string5, this, dDoubleValue4, stringExtra110, str211, "Paytm", str212, 0, server6, nativeSDKHelper.mLangCode);
                                                nativeSDKHelper = this;
                                                nativeSDKHelper.paytmSDK = paytmSDK216;
                                                Unit unit116 = Unit.INSTANCE;
                                            }
                                        }
                                        str4 = str4;
                                        z12 = z12;
                                        str20 = str20;
                                        booleanExtra7 = booleanExtra7;
                                        str14 = str12;
                                    }
                                }
                            } else if (StringsKt.equals("channel", str7, true)) {
                                nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                Unit unit117 = Unit.INSTANCE;
                            } else {
                                if (intent.hasExtra("isDeferredCheckoutEnable")) {
                                    booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                                } else {
                                    booleanExtra3 = false;
                                }
                                if (GTMLoader.pGHyP().ygu2r()) {
                                    str10 = str3;
                                    stringExtra3 = intent.getStringExtra(str10);
                                    str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                    z13 = true;
                                    if (StringsKt.equals(str9, stringExtra3, true)) {
                                        nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                        UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                        if (requestClient != null) {
                                            PaytmSDK paytmSDK217 = nativeSDKHelper.paytmSDK;
                                            Intrinsics.checkNotNull(paytmSDK217);
                                            paytmSDK217.setRequestClient(requestClient);
                                            UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                        }
                                        Unit unit118 = Unit.INSTANCE;
                                    }
                                    str11 = str10;
                                    str14 = str9;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                } else {
                                    str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                    str10 = str3;
                                    z13 = true;
                                }
                                if (booleanExtra3) {
                                    paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                    nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                                    if (requestClient != null) {
                                        Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                        paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                                    }
                                    Unit unit119 = Unit.INSTANCE;
                                    str11 = str10;
                                    str14 = str9;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                } else {
                                    if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                        Activity activity12 = nativeSDKHelper.activity;
                                        Intrinsics.checkNotNull(str8);
                                        Double dValueOf9 = Double.valueOf(str8);
                                        Intrinsics.checkNotNullExpressionValue(dValueOf9, "valueOf(...)");
                                        str12 = str9;
                                        str22 = str22;
                                        str = str;
                                        str2 = str2;
                                        str23 = str23;
                                        booleanExtra9 = booleanExtra9;
                                        str11 = str10;
                                        z14 = booleanExtra2;
                                        str13 = stringExtra16;
                                        str5 = str5;
                                        booleanExtra5 = booleanExtra5;
                                        PaytmSDK paytmSDK218 = new PaytmSDK(activity12, stringExtra14, true, dValueOf9.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                        nativeSDKHelper.paytmSDK = paytmSDK218;
                                        paytmSDK218.setIsAppInvoke(z13);
                                        Unit unit1110 = Unit.INSTANCE;
                                    } else {
                                        str5 = str5;
                                        str11 = str10;
                                        str12 = str9;
                                        booleanExtra5 = booleanExtra5;
                                        str22 = str22;
                                        str = str;
                                        str2 = str2;
                                        str23 = str23;
                                        booleanExtra9 = booleanExtra9;
                                        z14 = booleanExtra2;
                                        str13 = stringExtra16;
                                        z15 = z13;
                                        if (booleanExtra8) {
                                            PaytmSDK paytmSDK219 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                            nativeSDKHelper = nativeSDKHelper;
                                            nativeSDKHelper.paytmSDK = paytmSDK219;
                                            paytmSDK219.setIsAppInvoke(z15);
                                            Unit unit1111 = Unit.INSTANCE;
                                        } else {
                                            Activity activity13 = nativeSDKHelper.activity;
                                            String string6 = jSONObject3.toString();
                                            Intrinsics.checkNotNull(str8);
                                            Double dValueOf10 = Double.valueOf(str8);
                                            Intrinsics.checkNotNullExpressionValue(dValueOf10, "valueOf(...)");
                                            double dDoubleValue5 = dValueOf10.doubleValue();
                                            String stringExtra111 = intent.getStringExtra("mid");
                                            String str213 = nativeSDKHelper.orderId;
                                            String str214 = nativeSDKHelper.mVerticalName;
                                            if (p480pl.MY3jR.mTWLV()) {
                                                server = Server.STAGING;
                                            } else {
                                                server = Server.PRODUCTION;
                                            }
                                            Server server7 = server;
                                            str4 = str4;
                                            z12 = z12;
                                            str20 = str20;
                                            booleanExtra7 = booleanExtra7;
                                            str14 = str12;
                                            PaytmSDK paytmSDK2110 = new PaytmSDK(booleanExtra7, activity13, string6, this, dDoubleValue5, stringExtra111, str213, "Paytm", str214, 0, server7, nativeSDKHelper.mLangCode);
                                            nativeSDKHelper = this;
                                            nativeSDKHelper.paytmSDK = paytmSDK2110;
                                            Unit unit1112 = Unit.INSTANCE;
                                        }
                                    }
                                    str4 = str4;
                                    z12 = z12;
                                    str20 = str20;
                                    booleanExtra7 = booleanExtra7;
                                    str14 = str12;
                                }
                            }
                        } else if (StringsKt.equals("channel", str7, true)) {
                            nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            Unit unit1113 = Unit.INSTANCE;
                        } else {
                            if (intent.hasExtra("isDeferredCheckoutEnable")) {
                                booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                            } else {
                                booleanExtra3 = false;
                            }
                            if (GTMLoader.pGHyP().ygu2r()) {
                                str10 = str3;
                                stringExtra3 = intent.getStringExtra(str10);
                                str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                z13 = true;
                                if (StringsKt.equals(str9, stringExtra3, true)) {
                                    nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                    UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                    if (requestClient != null) {
                                        PaytmSDK paytmSDK2111 = nativeSDKHelper.paytmSDK;
                                        Intrinsics.checkNotNull(paytmSDK2111);
                                        paytmSDK2111.setRequestClient(requestClient);
                                        UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                    }
                                    Unit unit1114 = Unit.INSTANCE;
                                }
                                str11 = str10;
                                str14 = str9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                            } else {
                                str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                str10 = str3;
                                z13 = true;
                            }
                            if (booleanExtra3) {
                                paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                                if (requestClient != null) {
                                    Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                    paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                                }
                                Unit unit1115 = Unit.INSTANCE;
                                str11 = str10;
                                str14 = str9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                            } else {
                                if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                    Activity activity14 = nativeSDKHelper.activity;
                                    Intrinsics.checkNotNull(str8);
                                    Double dValueOf11 = Double.valueOf(str8);
                                    Intrinsics.checkNotNullExpressionValue(dValueOf11, "valueOf(...)");
                                    str12 = str9;
                                    str22 = str22;
                                    str = str;
                                    str2 = str2;
                                    str23 = str23;
                                    booleanExtra9 = booleanExtra9;
                                    str11 = str10;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                    str5 = str5;
                                    booleanExtra5 = booleanExtra5;
                                    PaytmSDK paytmSDK2112 = new PaytmSDK(activity14, stringExtra14, true, dValueOf11.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                    nativeSDKHelper.paytmSDK = paytmSDK2112;
                                    paytmSDK2112.setIsAppInvoke(z13);
                                    Unit unit1116 = Unit.INSTANCE;
                                } else {
                                    str5 = str5;
                                    str11 = str10;
                                    str12 = str9;
                                    booleanExtra5 = booleanExtra5;
                                    str22 = str22;
                                    str = str;
                                    str2 = str2;
                                    str23 = str23;
                                    booleanExtra9 = booleanExtra9;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                    z15 = z13;
                                    if (booleanExtra8) {
                                        PaytmSDK paytmSDK2113 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                        nativeSDKHelper = nativeSDKHelper;
                                        nativeSDKHelper.paytmSDK = paytmSDK2113;
                                        paytmSDK2113.setIsAppInvoke(z15);
                                        Unit unit1117 = Unit.INSTANCE;
                                    } else {
                                        Activity activity15 = nativeSDKHelper.activity;
                                        String string7 = jSONObject3.toString();
                                        Intrinsics.checkNotNull(str8);
                                        Double dValueOf12 = Double.valueOf(str8);
                                        Intrinsics.checkNotNullExpressionValue(dValueOf12, "valueOf(...)");
                                        double dDoubleValue6 = dValueOf12.doubleValue();
                                        String stringExtra112 = intent.getStringExtra("mid");
                                        String str215 = nativeSDKHelper.orderId;
                                        String str216 = nativeSDKHelper.mVerticalName;
                                        if (p480pl.MY3jR.mTWLV()) {
                                            server = Server.STAGING;
                                        } else {
                                            server = Server.PRODUCTION;
                                        }
                                        Server server8 = server;
                                        str4 = str4;
                                        z12 = z12;
                                        str20 = str20;
                                        booleanExtra7 = booleanExtra7;
                                        str14 = str12;
                                        PaytmSDK paytmSDK2114 = new PaytmSDK(booleanExtra7, activity15, string7, this, dDoubleValue6, stringExtra112, str215, "Paytm", str216, 0, server8, nativeSDKHelper.mLangCode);
                                        nativeSDKHelper = this;
                                        nativeSDKHelper.paytmSDK = paytmSDK2114;
                                        Unit unit1118 = Unit.INSTANCE;
                                    }
                                }
                                str4 = str4;
                                z12 = z12;
                                str20 = str20;
                                booleanExtra7 = booleanExtra7;
                                str14 = str12;
                            }
                        }
                        if (subventionProvider != 0) {
                            paytmSDK20.setSubventionProvider(subventionProvider);
                            Unit unit1119 = Unit.INSTANCE;
                        }
                        stringExtra4 = intent.getStringExtra("appInvokeFrom");
                        paytmSDK = nativeSDKHelper.paytmSDK;
                        if (paytmSDK != null) {
                            paytmSDK.setAppInvokeFrom(stringExtra4);
                            Unit unit2110 = Unit.INSTANCE;
                        }
                        paytmSDK2 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK2 != null) {
                            paytmSDK2.setIsBankOfferNew(isBankOfferNew);
                            Unit unit2111 = Unit.INSTANCE;
                        }
                        if (reviewViewListener != null) {
                            paytmSDK19.setCommonReviewViewListener(reviewViewListener);
                            Unit unit2112 = Unit.INSTANCE;
                        }
                        paytmSDK3 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK3 != null) {
                            paytmSDK3.setIsAOAMerchant(booleanExtra9);
                            Unit unit2113 = Unit.INSTANCE;
                        }
                        paytmSDK4 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK4 != null) {
                            paytmSDK4.setMerchantType(str4);
                            Unit unit2114 = Unit.INSTANCE;
                        }
                        paytmSDK5 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK5 != null) {
                            paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
                            Unit unit2115 = Unit.INSTANCE;
                        }
                        paytmSDK6 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK6 != null) {
                            z16 = false;
                            paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
                            Unit unit2116 = Unit.INSTANCE;
                        } else {
                            z16 = false;
                        }
                        paytmSDK7 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK7 != null) {
                            paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
                            Unit unit2117 = Unit.INSTANCE;
                        }
                        str15 = str20;
                        if (intent.hasExtra(str15)) {
                            paytmSDK18.setPromoContext(intent.getStringExtra(str15));
                            Unit unit2118 = Unit.INSTANCE;
                        }
                        nativeSDKInteractor = new NativeSDKInteractor();
                        z17 = z12;
                        upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
                        upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
                        paytmSDK8 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK8 != null) {
                            paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
                            Unit unit2119 = Unit.INSTANCE;
                        }
                        NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
                        LastUpiTxnHelper lastUpiTxnHelper3 = LastUpiTxnHelper.INSTANCE;
                        QLaNltKD.MY3jR mY3jR3 = QLaNltKD.eszJ2B0a;
                        Context applicationContext3 = nativeSDKHelper.activity.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                        lastUpiTxnHelper3.setPrefWrapperMT(mY3jR3.aXYSYCVY(applicationContext3));
                        paytmSDK9 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK9 != null) {
                            paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
                            Unit unit3110 = Unit.INSTANCE;
                        }
                        paytmSDK10 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK10 != null) {
                            paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
                            Unit unit3111 = Unit.INSTANCE;
                        }
                        PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
                        UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
                        paytmSDK11 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK11 != null) {
                            paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
                            Unit unit3112 = Unit.INSTANCE;
                        }
                        serializableExtra = intent.getSerializableExtra("extraParams");
                        if (serializableExtra != null) {
                            PaytmSDK paytmSDK3110 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK3110);
                            paytmSDK3110.setExtraParamsFromSdk((HashMap) serializableExtra);
                            Unit unit3113 = Unit.INSTANCE;
                        }
                        PaytmSDK paytmSDK3111 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK3111);
                        paytmSDK3111.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
                        PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
                        strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
                        if (TextUtils.isEmpty(strFk0tr)) {
                            strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
                        }
                        String str32 = strFk0tr;
                        boolean booleanExtra14 = intent.getBooleanExtra("native_plus_enabled", false);
                        PaytmSDK paytmSDK3112 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK3112);
                        paytmSDK3112.setNativePlusEnabled(booleanExtra14);
                        PaytmSDK paytmSDK3113 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK3113);
                        z18 = z14;
                        paytmSDK3113.setIsFromAllInOneSDK(z18);
                        str16 = str22;
                        if (str16 != null) {
                            PaytmSDK paytmSDK3114 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK3114);
                            paytmSDK3114.setCheckoutProduct(str16);
                        }
                        if (z18) {
                            PaytmSDK paytmSDK3115 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK3115);
                            paytmSDK3115.setAioSDKVersion(str19);
                        }
                        str17 = str23;
                        if (str17 != null) {
                            PaytmSDK paytmSDK3116 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK3116);
                            paytmSDK3116.setCustomUISDKVersion(str17);
                        }
                        str18 = str;
                        if (str18 != null) {
                            PaytmSDK paytmSDK3117 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK3117);
                            paytmSDK3117.setAppInvokeUrl(str18);
                        }
                        if (booleanExtra8) {
                            PaytmSDK paytmSDK3118 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK3118);
                            paytmSDK3118.setTransparentAppInvoke(false);
                        } else {
                            PaytmSDK paytmSDK3119 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK3119);
                            paytmSDK3119.setTransparentAppInvoke(false);
                        }
                        PaytmSDK paytmSDK4110 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK4110);
                        paytmSDK4110.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
                        PaytmSDK paytmSDK4111 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK4111);
                        paytmSDK4111.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
                        PaytmSDK paytmSDK4112 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK4112);
                        paytmSDK4112.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str32, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
                        PaytmSDK paytmSDK4113 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK4113);
                        paytmSDK4113.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str32);
                        PaytmSDK paytmSDK4114 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK4114);
                        paytmSDK4114.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
                        paytmSDK12 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK12 != null) {
                            paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
                            Unit unit3114 = Unit.INSTANCE;
                        }
                        paytmSDK13 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK13 != null) {
                            paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
                            Unit unit3115 = Unit.INSTANCE;
                        }
                        C6.AAnYcst aAnYcstAXYSYCVY3 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
                        PaytmSDK paytmSDK4115 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK4115);
                        paytmSDK4115.setEnablePaytmAssist(aAnYcstAXYSYCVY3.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
                        if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
                            if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                                paytmSDK17 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK17);
                                activity2 = nativeSDKHelper.activity;
                                i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
                            } else {
                                paytmSDK17 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK17);
                                activity2 = nativeSDKHelper.activity;
                                i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
                            }
                            paytmSDK17.setHeaderLabelText(activity2.getString(i11));
                        }
                        PaytmSDK paytmSDK4116 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK4116);
                        paytmSDK4116.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
                            @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
                            public final void finishActivity() {
                                NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
                            }
                        });
                        PaytmSDK paytmSDK4117 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK4117);
                        paytmSDK4117.setIsRetryTransaction(isRetryFlow);
                        PaytmSDK paytmSDK4118 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK4118);
                        paytmSDK4118.setRetryErrorMsg(errorMsg);
                        if (booleanExtra7) {
                        }
                        paytmSDK14 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK14 != null) {
                            paytmSDK14.setIsOffus(z19, z17);
                            Unit unit3116 = Unit.INSTANCE;
                        }
                        if (p480pl.MY3jR.mTWLV()) {
                            server2 = Server.STAGING;
                        } else {
                            server2 = Server.PRODUCTION;
                        }
                        PaytmSDK.setServer(server2);
                        paytmSDK15 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK15 != null) {
                            paytmSDK15.setVerticalAdditionalInfo(str13);
                            Unit unit3117 = Unit.INSTANCE;
                        }
                        if (nativeSDKHelper.isBankOffer) {
                            PaytmSDK paytmSDK4119 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK4119);
                            paytmSDK4119.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                                @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                                public final void finishActivity() {
                                    NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                                }
                            });
                            PaytmSDK paytmSDK56 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK56);
                            paytmSDK56.startTransactionOrFlow();
                            Unit unit3118 = Unit.INSTANCE;
                        } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                            if (upiResultIntent != null) {
                                intent2 = upiResultIntent;
                                stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
                            } else {
                                intent2 = upiResultIntent;
                                stringExtra5 = str5;
                            }
                            if (intent2 != null) {
                                stringExtra6 = intent2.getStringExtra("seq_no");
                            } else {
                                stringExtra6 = str5;
                            }
                            if (intent2 != null) {
                                stringExtra7 = intent2.getStringExtra("device_id");
                            } else {
                                stringExtra7 = str5;
                            }
                            String stringExtra24 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
                            String stringExtra25 = intent.getStringExtra("upi_bankAccount_details_json");
                            Gson gson3 = new Gson();
                            Object objFromJson3 = gson3.fromJson(stringExtra25, (Class<Object>) BankAccountDetails.BankAccount.class);
                            Intrinsics.checkNotNullExpressionValue(objFromJson3, "fromJson(...)");
                            UpiProfileDefaultBank upiProfileDefaultBank3 = new UpiProfileDefaultBank();
                            upiProfileDefaultBank3.setDebitBank((BankAccountDetails.BankAccount) objFromJson3);
                            upiProfileDefaultBank3.setVirtualAddress(stringExtra24);
                            PaytmSDK paytmSDK57 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK57);
                            paytmSDK57.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson3.toJson(upiProfileDefaultBank3), stringExtra8);
                            Unit unit3119 = Unit.INSTANCE;
                        } else {
                            paytmSDK16 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK16 != null) {
                                paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                                Unit unit43 = Unit.INSTANCE;
                            }
                        }
                        net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
                        DirectPaymentBL.getInstance().setPennyDropFlow(false);
                        DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
                        sDKUtils = SDKUtils.INSTANCE;
                        if (sDKUtils.IsOlderPrefCleared()) {
                            sDKUtils.clearSharedPrefOnBackgroundCoroutine();
                            sDKUtils.setOlderPrefCleared();
                        }
                    }
                    PaytmSDK paytmSDKForDeferredCheckout3 = nativeSDKHelper.getPaytmSDKForDeferredCheckout(stringExtra, str21);
                    nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout3;
                    Intrinsics.checkNotNull(paytmSDKForDeferredCheckout3);
                    paytmSDKForDeferredCheckout3.setRequestClient(p594te.MY3jR.ivfTYNl());
                    PaytmSDK paytmSDK58 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK58);
                    paytmSDK58.setSubventionProvider(p594te.MY3jR.mTWLV());
                    PaytmSDK paytmSDK59 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK59);
                    paytmSDK59.setTotalCashBackAmount(intent.getDoubleExtra("Cashback", 0.0d));
                    Unit unit44 = Unit.INSTANCE;
                    str14 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                    str11 = str3;
                    z14 = booleanExtra2;
                    str13 = stringExtra16;
                    if (subventionProvider != 0) {
                        paytmSDK20.setSubventionProvider(subventionProvider);
                        Unit unit11110 = Unit.INSTANCE;
                    }
                    stringExtra4 = intent.getStringExtra("appInvokeFrom");
                    paytmSDK = nativeSDKHelper.paytmSDK;
                    if (paytmSDK != null) {
                        paytmSDK.setAppInvokeFrom(stringExtra4);
                        Unit unit21110 = Unit.INSTANCE;
                    }
                    paytmSDK2 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK2 != null) {
                        paytmSDK2.setIsBankOfferNew(isBankOfferNew);
                        Unit unit21111 = Unit.INSTANCE;
                    }
                    if (reviewViewListener != null) {
                        paytmSDK19.setCommonReviewViewListener(reviewViewListener);
                        Unit unit21112 = Unit.INSTANCE;
                    }
                    paytmSDK3 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK3 != null) {
                        paytmSDK3.setIsAOAMerchant(booleanExtra9);
                        Unit unit21113 = Unit.INSTANCE;
                    }
                    paytmSDK4 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK4 != null) {
                        paytmSDK4.setMerchantType(str4);
                        Unit unit21114 = Unit.INSTANCE;
                    }
                    paytmSDK5 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK5 != null) {
                        paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
                        Unit unit21115 = Unit.INSTANCE;
                    }
                    paytmSDK6 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK6 != null) {
                        z16 = false;
                        paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
                        Unit unit21116 = Unit.INSTANCE;
                    } else {
                        z16 = false;
                    }
                    paytmSDK7 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK7 != null) {
                        paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
                        Unit unit21117 = Unit.INSTANCE;
                    }
                    str15 = str20;
                    if (intent.hasExtra(str15)) {
                        paytmSDK18.setPromoContext(intent.getStringExtra(str15));
                        Unit unit21118 = Unit.INSTANCE;
                    }
                    nativeSDKInteractor = new NativeSDKInteractor();
                    z17 = z12;
                    upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
                    upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
                    paytmSDK8 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK8 != null) {
                        paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
                        Unit unit21119 = Unit.INSTANCE;
                    }
                    NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
                    LastUpiTxnHelper lastUpiTxnHelper4 = LastUpiTxnHelper.INSTANCE;
                    QLaNltKD.MY3jR mY3jR4 = QLaNltKD.eszJ2B0a;
                    Context applicationContext4 = nativeSDKHelper.activity.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
                    lastUpiTxnHelper4.setPrefWrapperMT(mY3jR4.aXYSYCVY(applicationContext4));
                    paytmSDK9 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK9 != null) {
                        paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
                        Unit unit31110 = Unit.INSTANCE;
                    }
                    paytmSDK10 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK10 != null) {
                        paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
                        Unit unit31111 = Unit.INSTANCE;
                    }
                    PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
                    UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
                    paytmSDK11 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK11 != null) {
                        paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
                        Unit unit31112 = Unit.INSTANCE;
                    }
                    serializableExtra = intent.getSerializableExtra("extraParams");
                    if (serializableExtra != null) {
                        PaytmSDK paytmSDK31110 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK31110);
                        paytmSDK31110.setExtraParamsFromSdk((HashMap) serializableExtra);
                        Unit unit31113 = Unit.INSTANCE;
                    }
                    PaytmSDK paytmSDK31111 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK31111);
                    paytmSDK31111.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
                    PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
                    strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
                    if (TextUtils.isEmpty(strFk0tr)) {
                        strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
                    }
                    String str33 = strFk0tr;
                    boolean booleanExtra15 = intent.getBooleanExtra("native_plus_enabled", false);
                    PaytmSDK paytmSDK31112 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK31112);
                    paytmSDK31112.setNativePlusEnabled(booleanExtra15);
                    PaytmSDK paytmSDK31113 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK31113);
                    z18 = z14;
                    paytmSDK31113.setIsFromAllInOneSDK(z18);
                    str16 = str22;
                    if (str16 != null) {
                        PaytmSDK paytmSDK31114 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK31114);
                        paytmSDK31114.setCheckoutProduct(str16);
                    }
                    if (z18) {
                        PaytmSDK paytmSDK31115 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK31115);
                        paytmSDK31115.setAioSDKVersion(str19);
                    }
                    str17 = str23;
                    if (str17 != null) {
                        PaytmSDK paytmSDK31116 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK31116);
                        paytmSDK31116.setCustomUISDKVersion(str17);
                    }
                    str18 = str;
                    if (str18 != null) {
                        PaytmSDK paytmSDK31117 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK31117);
                        paytmSDK31117.setAppInvokeUrl(str18);
                    }
                    if (booleanExtra8) {
                        PaytmSDK paytmSDK31118 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK31118);
                        paytmSDK31118.setTransparentAppInvoke(false);
                    } else {
                        PaytmSDK paytmSDK31119 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK31119);
                        paytmSDK31119.setTransparentAppInvoke(false);
                    }
                    PaytmSDK paytmSDK41110 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41110);
                    paytmSDK41110.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
                    PaytmSDK paytmSDK41111 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41111);
                    paytmSDK41111.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
                    PaytmSDK paytmSDK41112 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41112);
                    paytmSDK41112.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str33, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
                    PaytmSDK paytmSDK41113 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41113);
                    paytmSDK41113.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str33);
                    PaytmSDK paytmSDK41114 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41114);
                    paytmSDK41114.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
                    paytmSDK12 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK12 != null) {
                        paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
                        Unit unit31114 = Unit.INSTANCE;
                    }
                    paytmSDK13 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK13 != null) {
                        paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
                        Unit unit31115 = Unit.INSTANCE;
                    }
                    C6.AAnYcst aAnYcstAXYSYCVY4 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
                    PaytmSDK paytmSDK41115 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41115);
                    paytmSDK41115.setEnablePaytmAssist(aAnYcstAXYSYCVY4.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
                    if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
                        if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                            paytmSDK17 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK17);
                            activity2 = nativeSDKHelper.activity;
                            i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
                        } else {
                            paytmSDK17 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK17);
                            activity2 = nativeSDKHelper.activity;
                            i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
                        }
                        paytmSDK17.setHeaderLabelText(activity2.getString(i11));
                    }
                    PaytmSDK paytmSDK41116 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41116);
                    paytmSDK41116.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
                        @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
                        public final void finishActivity() {
                            NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
                        }
                    });
                    PaytmSDK paytmSDK41117 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41117);
                    paytmSDK41117.setIsRetryTransaction(isRetryFlow);
                    PaytmSDK paytmSDK41118 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41118);
                    paytmSDK41118.setRetryErrorMsg(errorMsg);
                    if (booleanExtra7) {
                    }
                    paytmSDK14 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK14 != null) {
                        paytmSDK14.setIsOffus(z19, z17);
                        Unit unit31116 = Unit.INSTANCE;
                    }
                    if (p480pl.MY3jR.mTWLV()) {
                        server2 = Server.STAGING;
                    } else {
                        server2 = Server.PRODUCTION;
                    }
                    PaytmSDK.setServer(server2);
                    paytmSDK15 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK15 != null) {
                        paytmSDK15.setVerticalAdditionalInfo(str13);
                        Unit unit31117 = Unit.INSTANCE;
                    }
                    if (nativeSDKHelper.isBankOffer) {
                        PaytmSDK paytmSDK41119 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK41119);
                        paytmSDK41119.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                            @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                            public final void finishActivity() {
                                NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                            }
                        });
                        PaytmSDK paytmSDK510 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK510);
                        paytmSDK510.startTransactionOrFlow();
                        Unit unit31118 = Unit.INSTANCE;
                    } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                        if (upiResultIntent != null) {
                            intent2 = upiResultIntent;
                            stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
                        } else {
                            intent2 = upiResultIntent;
                            stringExtra5 = str5;
                        }
                        if (intent2 != null) {
                            stringExtra6 = intent2.getStringExtra("seq_no");
                        } else {
                            stringExtra6 = str5;
                        }
                        if (intent2 != null) {
                            stringExtra7 = intent2.getStringExtra("device_id");
                        } else {
                            stringExtra7 = str5;
                        }
                        String stringExtra26 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
                        String stringExtra27 = intent.getStringExtra("upi_bankAccount_details_json");
                        Gson gson4 = new Gson();
                        Object objFromJson4 = gson4.fromJson(stringExtra27, (Class<Object>) BankAccountDetails.BankAccount.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson4, "fromJson(...)");
                        UpiProfileDefaultBank upiProfileDefaultBank4 = new UpiProfileDefaultBank();
                        upiProfileDefaultBank4.setDebitBank((BankAccountDetails.BankAccount) objFromJson4);
                        upiProfileDefaultBank4.setVirtualAddress(stringExtra26);
                        PaytmSDK paytmSDK511 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK511);
                        paytmSDK511.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson4.toJson(upiProfileDefaultBank4), stringExtra8);
                        Unit unit31119 = Unit.INSTANCE;
                    } else {
                        paytmSDK16 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK16 != null) {
                            paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                            Unit unit45 = Unit.INSTANCE;
                        }
                    }
                    net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
                    DirectPaymentBL.getInstance().setPennyDropFlow(false);
                    DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
                    sDKUtils = SDKUtils.INSTANCE;
                    if (sDKUtils.IsOlderPrefCleared()) {
                        sDKUtils.clearSharedPrefOnBackgroundCoroutine();
                        sDKUtils.setOlderPrefCleared();
                    }
                    booleanExtra9 = true;
                    if (booleanExtra9) {
                        Object obj4 = gTMHashMap.get(SDKConstants.PG_KEY_ROUTER_BASEURL);
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Any");
                        gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, obj4);
                        str5 = null;
                        z11 = false;
                    } else {
                        if (StringsKt.equals(str4, "O", true)) {
                            if (booleanExtra8) {
                                str5 = null;
                                i10 = 2;
                                z11 = false;
                                if (!StringsKt.equals$default(str4, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, false, 2, null)) {
                                }
                            } else {
                                str5 = null;
                                i10 = 2;
                                z11 = false;
                            }
                            if (StringsKt.equals$default(str4, "", z11, i10, str5)) {
                            }
                        } else {
                            str5 = null;
                            z11 = false;
                        }
                        gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_SECUREGW_BASE_URL));
                    }
                    boolean booleanExtra16 = intent.getBooleanExtra("isOffusAppInvokeFlow", z11);
                    NativeSdkPrefTraceHelper nativeSdkPrefTraceHelper3 = NativeSdkPrefTraceHelper.INSTANCE;
                    nativeSdkPrefTraceHelper3.putNativeSDK_GTM_Atrributes("isNewAppInvoke", String.valueOf(nativeSDKHelper.isNewAppInvoke));
                    nativeSdkPrefTraceHelper3.putNativeSDK_GTM_Atrributes("isFromAllInOne", String.valueOf(booleanExtra2));
                    nativeSdkPrefTraceHelper3.putNativeSDK_GTM_Atrributes("isAOAMerchant", String.valueOf(booleanExtra9));
                    nativeSdkPrefTraceHelper3.putNativeSDK_GTM_Atrributes("isOffusAppInvoke", String.valueOf(booleanExtra16));
                    nativeSdkPrefTraceHelper3.putNativeSDK_GTM_Atrributes("isLinkPayment", String.valueOf(booleanExtra8));
                    nativeSdkPrefTraceHelper3.stopSDK_GTM_Init_Trace(true);
                    String strRjljd6i3 = ZQB7k.eszJ2B0a.rjljd6i(jSONObject);
                    if (TextUtils.isEmpty(strRjljd6i3)) {
                    }
                    if (booleanExtra7) {
                    }
                    DirectPaymentBL.getInstance().setStaticQrFlow(booleanExtra5);
                    str7 = stringExtra15;
                    if (StringsKt.equals("Shopping_cart", str7, true)) {
                        str8 = stringExtra;
                        if (booleanExtra) {
                            activity = nativeSDKHelper.activity;
                            Intrinsics.checkNotNull(str6);
                            cJRRechargeCart3 = cJRRechargeCart2;
                            if (!ZQB7k.yxejkub(activity, str6, cJRRechargeCart3, true)) {
                                if (StringsKt.equals("channel", str7, true)) {
                                    nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                    Unit unit11111 = Unit.INSTANCE;
                                } else {
                                    if (intent.hasExtra("isDeferredCheckoutEnable")) {
                                        booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                                    } else {
                                        booleanExtra3 = false;
                                    }
                                    if (GTMLoader.pGHyP().ygu2r()) {
                                        str10 = str3;
                                        stringExtra3 = intent.getStringExtra(str10);
                                        str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                        z13 = true;
                                        if (StringsKt.equals(str9, stringExtra3, true)) {
                                            nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                            UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                            if (requestClient != null) {
                                                PaytmSDK paytmSDK2115 = nativeSDKHelper.paytmSDK;
                                                Intrinsics.checkNotNull(paytmSDK2115);
                                                paytmSDK2115.setRequestClient(requestClient);
                                                UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                            }
                                            Unit unit11112 = Unit.INSTANCE;
                                        }
                                        str11 = str10;
                                        str14 = str9;
                                        z14 = booleanExtra2;
                                        str13 = stringExtra16;
                                    } else {
                                        str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                        str10 = str3;
                                        z13 = true;
                                    }
                                    if (booleanExtra3) {
                                        paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                        nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                                        if (requestClient != null) {
                                            Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                            paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                                        }
                                        Unit unit11113 = Unit.INSTANCE;
                                        str11 = str10;
                                        str14 = str9;
                                        z14 = booleanExtra2;
                                        str13 = stringExtra16;
                                    } else {
                                        if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                            Activity activity16 = nativeSDKHelper.activity;
                                            Intrinsics.checkNotNull(str8);
                                            Double dValueOf13 = Double.valueOf(str8);
                                            Intrinsics.checkNotNullExpressionValue(dValueOf13, "valueOf(...)");
                                            str12 = str9;
                                            str22 = str22;
                                            str = str;
                                            str2 = str2;
                                            str23 = str23;
                                            booleanExtra9 = booleanExtra9;
                                            str11 = str10;
                                            z14 = booleanExtra2;
                                            str13 = stringExtra16;
                                            str5 = str5;
                                            booleanExtra5 = booleanExtra5;
                                            PaytmSDK paytmSDK2116 = new PaytmSDK(activity16, stringExtra14, true, dValueOf13.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                            nativeSDKHelper.paytmSDK = paytmSDK2116;
                                            paytmSDK2116.setIsAppInvoke(z13);
                                            Unit unit11114 = Unit.INSTANCE;
                                        } else {
                                            str5 = str5;
                                            str11 = str10;
                                            str12 = str9;
                                            booleanExtra5 = booleanExtra5;
                                            str22 = str22;
                                            str = str;
                                            str2 = str2;
                                            str23 = str23;
                                            booleanExtra9 = booleanExtra9;
                                            z14 = booleanExtra2;
                                            str13 = stringExtra16;
                                            z15 = z13;
                                            if (booleanExtra8) {
                                                PaytmSDK paytmSDK2117 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                                nativeSDKHelper = nativeSDKHelper;
                                                nativeSDKHelper.paytmSDK = paytmSDK2117;
                                                paytmSDK2117.setIsAppInvoke(z15);
                                                Unit unit11115 = Unit.INSTANCE;
                                            } else {
                                                Activity activity17 = nativeSDKHelper.activity;
                                                String string8 = jSONObject3.toString();
                                                Intrinsics.checkNotNull(str8);
                                                Double dValueOf14 = Double.valueOf(str8);
                                                Intrinsics.checkNotNullExpressionValue(dValueOf14, "valueOf(...)");
                                                double dDoubleValue7 = dValueOf14.doubleValue();
                                                String stringExtra113 = intent.getStringExtra("mid");
                                                String str217 = nativeSDKHelper.orderId;
                                                String str218 = nativeSDKHelper.mVerticalName;
                                                if (p480pl.MY3jR.mTWLV()) {
                                                    server = Server.STAGING;
                                                } else {
                                                    server = Server.PRODUCTION;
                                                }
                                                Server server9 = server;
                                                str4 = str4;
                                                z12 = z12;
                                                str20 = str20;
                                                booleanExtra7 = booleanExtra7;
                                                str14 = str12;
                                                PaytmSDK paytmSDK2118 = new PaytmSDK(booleanExtra7, activity17, string8, this, dDoubleValue7, stringExtra113, str217, "Paytm", str218, 0, server9, nativeSDKHelper.mLangCode);
                                                nativeSDKHelper = this;
                                                nativeSDKHelper.paytmSDK = paytmSDK2118;
                                                Unit unit11116 = Unit.INSTANCE;
                                            }
                                        }
                                        str4 = str4;
                                        z12 = z12;
                                        str20 = str20;
                                        booleanExtra7 = booleanExtra7;
                                        str14 = str12;
                                    }
                                }
                            } else if (StringsKt.equals("channel", str7, true)) {
                                nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                Unit unit11117 = Unit.INSTANCE;
                            } else {
                                if (intent.hasExtra("isDeferredCheckoutEnable")) {
                                    booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                                } else {
                                    booleanExtra3 = false;
                                }
                                if (GTMLoader.pGHyP().ygu2r()) {
                                    str10 = str3;
                                    stringExtra3 = intent.getStringExtra(str10);
                                    str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                    z13 = true;
                                    if (StringsKt.equals(str9, stringExtra3, true)) {
                                        nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                        UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                        if (requestClient != null) {
                                            PaytmSDK paytmSDK2119 = nativeSDKHelper.paytmSDK;
                                            Intrinsics.checkNotNull(paytmSDK2119);
                                            paytmSDK2119.setRequestClient(requestClient);
                                            UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                        }
                                        Unit unit11118 = Unit.INSTANCE;
                                    }
                                    str11 = str10;
                                    str14 = str9;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                } else {
                                    str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                    str10 = str3;
                                    z13 = true;
                                }
                                if (booleanExtra3) {
                                    paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                    nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                                    if (requestClient != null) {
                                        Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                        paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                                    }
                                    Unit unit11119 = Unit.INSTANCE;
                                    str11 = str10;
                                    str14 = str9;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                } else {
                                    if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                        Activity activity18 = nativeSDKHelper.activity;
                                        Intrinsics.checkNotNull(str8);
                                        Double dValueOf15 = Double.valueOf(str8);
                                        Intrinsics.checkNotNullExpressionValue(dValueOf15, "valueOf(...)");
                                        str12 = str9;
                                        str22 = str22;
                                        str = str;
                                        str2 = str2;
                                        str23 = str23;
                                        booleanExtra9 = booleanExtra9;
                                        str11 = str10;
                                        z14 = booleanExtra2;
                                        str13 = stringExtra16;
                                        str5 = str5;
                                        booleanExtra5 = booleanExtra5;
                                        PaytmSDK paytmSDK21110 = new PaytmSDK(activity18, stringExtra14, true, dValueOf15.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                        nativeSDKHelper.paytmSDK = paytmSDK21110;
                                        paytmSDK21110.setIsAppInvoke(z13);
                                        Unit unit111110 = Unit.INSTANCE;
                                    } else {
                                        str5 = str5;
                                        str11 = str10;
                                        str12 = str9;
                                        booleanExtra5 = booleanExtra5;
                                        str22 = str22;
                                        str = str;
                                        str2 = str2;
                                        str23 = str23;
                                        booleanExtra9 = booleanExtra9;
                                        z14 = booleanExtra2;
                                        str13 = stringExtra16;
                                        z15 = z13;
                                        if (booleanExtra8) {
                                            PaytmSDK paytmSDK21111 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                            nativeSDKHelper = nativeSDKHelper;
                                            nativeSDKHelper.paytmSDK = paytmSDK21111;
                                            paytmSDK21111.setIsAppInvoke(z15);
                                            Unit unit111111 = Unit.INSTANCE;
                                        } else {
                                            Activity activity19 = nativeSDKHelper.activity;
                                            String string9 = jSONObject3.toString();
                                            Intrinsics.checkNotNull(str8);
                                            Double dValueOf16 = Double.valueOf(str8);
                                            Intrinsics.checkNotNullExpressionValue(dValueOf16, "valueOf(...)");
                                            double dDoubleValue8 = dValueOf16.doubleValue();
                                            String stringExtra114 = intent.getStringExtra("mid");
                                            String str219 = nativeSDKHelper.orderId;
                                            String str2110 = nativeSDKHelper.mVerticalName;
                                            if (p480pl.MY3jR.mTWLV()) {
                                                server = Server.STAGING;
                                            } else {
                                                server = Server.PRODUCTION;
                                            }
                                            Server server10 = server;
                                            str4 = str4;
                                            z12 = z12;
                                            str20 = str20;
                                            booleanExtra7 = booleanExtra7;
                                            str14 = str12;
                                            PaytmSDK paytmSDK21112 = new PaytmSDK(booleanExtra7, activity19, string9, this, dDoubleValue8, stringExtra114, str219, "Paytm", str2110, 0, server10, nativeSDKHelper.mLangCode);
                                            nativeSDKHelper = this;
                                            nativeSDKHelper.paytmSDK = paytmSDK21112;
                                            Unit unit111112 = Unit.INSTANCE;
                                        }
                                    }
                                    str4 = str4;
                                    z12 = z12;
                                    str20 = str20;
                                    booleanExtra7 = booleanExtra7;
                                    str14 = str12;
                                }
                            }
                        } else if (StringsKt.equals("channel", str7, true)) {
                            nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            Unit unit111113 = Unit.INSTANCE;
                        } else {
                            if (intent.hasExtra("isDeferredCheckoutEnable")) {
                                booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                            } else {
                                booleanExtra3 = false;
                            }
                            if (GTMLoader.pGHyP().ygu2r()) {
                                str10 = str3;
                                stringExtra3 = intent.getStringExtra(str10);
                                str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                z13 = true;
                                if (StringsKt.equals(str9, stringExtra3, true)) {
                                    nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                    UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                    if (requestClient != null) {
                                        PaytmSDK paytmSDK21113 = nativeSDKHelper.paytmSDK;
                                        Intrinsics.checkNotNull(paytmSDK21113);
                                        paytmSDK21113.setRequestClient(requestClient);
                                        UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                    }
                                    Unit unit111114 = Unit.INSTANCE;
                                }
                                str11 = str10;
                                str14 = str9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                            } else {
                                str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                str10 = str3;
                                z13 = true;
                            }
                            if (booleanExtra3) {
                                paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                                if (requestClient != null) {
                                    Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                    paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                                }
                                Unit unit111115 = Unit.INSTANCE;
                                str11 = str10;
                                str14 = str9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                            } else {
                                if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                    Activity activity110 = nativeSDKHelper.activity;
                                    Intrinsics.checkNotNull(str8);
                                    Double dValueOf17 = Double.valueOf(str8);
                                    Intrinsics.checkNotNullExpressionValue(dValueOf17, "valueOf(...)");
                                    str12 = str9;
                                    str22 = str22;
                                    str = str;
                                    str2 = str2;
                                    str23 = str23;
                                    booleanExtra9 = booleanExtra9;
                                    str11 = str10;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                    str5 = str5;
                                    booleanExtra5 = booleanExtra5;
                                    PaytmSDK paytmSDK21114 = new PaytmSDK(activity110, stringExtra14, true, dValueOf17.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                    nativeSDKHelper.paytmSDK = paytmSDK21114;
                                    paytmSDK21114.setIsAppInvoke(z13);
                                    Unit unit111116 = Unit.INSTANCE;
                                } else {
                                    str5 = str5;
                                    str11 = str10;
                                    str12 = str9;
                                    booleanExtra5 = booleanExtra5;
                                    str22 = str22;
                                    str = str;
                                    str2 = str2;
                                    str23 = str23;
                                    booleanExtra9 = booleanExtra9;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                    z15 = z13;
                                    if (booleanExtra8) {
                                        PaytmSDK paytmSDK21115 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                        nativeSDKHelper = nativeSDKHelper;
                                        nativeSDKHelper.paytmSDK = paytmSDK21115;
                                        paytmSDK21115.setIsAppInvoke(z15);
                                        Unit unit111117 = Unit.INSTANCE;
                                    } else {
                                        Activity activity111 = nativeSDKHelper.activity;
                                        String string10 = jSONObject3.toString();
                                        Intrinsics.checkNotNull(str8);
                                        Double dValueOf18 = Double.valueOf(str8);
                                        Intrinsics.checkNotNullExpressionValue(dValueOf18, "valueOf(...)");
                                        double dDoubleValue9 = dValueOf18.doubleValue();
                                        String stringExtra115 = intent.getStringExtra("mid");
                                        String str2111 = nativeSDKHelper.orderId;
                                        String str2112 = nativeSDKHelper.mVerticalName;
                                        if (p480pl.MY3jR.mTWLV()) {
                                            server = Server.STAGING;
                                        } else {
                                            server = Server.PRODUCTION;
                                        }
                                        Server server11 = server;
                                        str4 = str4;
                                        z12 = z12;
                                        str20 = str20;
                                        booleanExtra7 = booleanExtra7;
                                        str14 = str12;
                                        PaytmSDK paytmSDK21116 = new PaytmSDK(booleanExtra7, activity111, string10, this, dDoubleValue9, stringExtra115, str2111, "Paytm", str2112, 0, server11, nativeSDKHelper.mLangCode);
                                        nativeSDKHelper = this;
                                        nativeSDKHelper.paytmSDK = paytmSDK21116;
                                        Unit unit111118 = Unit.INSTANCE;
                                    }
                                }
                                str4 = str4;
                                z12 = z12;
                                str20 = str20;
                                booleanExtra7 = booleanExtra7;
                                str14 = str12;
                            }
                        }
                        if (subventionProvider != 0) {
                            paytmSDK20.setSubventionProvider(subventionProvider);
                            Unit unit111119 = Unit.INSTANCE;
                        }
                        stringExtra4 = intent.getStringExtra("appInvokeFrom");
                        paytmSDK = nativeSDKHelper.paytmSDK;
                        if (paytmSDK != null) {
                            paytmSDK.setAppInvokeFrom(stringExtra4);
                            Unit unit211110 = Unit.INSTANCE;
                        }
                        paytmSDK2 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK2 != null) {
                            paytmSDK2.setIsBankOfferNew(isBankOfferNew);
                            Unit unit211111 = Unit.INSTANCE;
                        }
                        if (reviewViewListener != null) {
                            paytmSDK19.setCommonReviewViewListener(reviewViewListener);
                            Unit unit211112 = Unit.INSTANCE;
                        }
                        paytmSDK3 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK3 != null) {
                            paytmSDK3.setIsAOAMerchant(booleanExtra9);
                            Unit unit211113 = Unit.INSTANCE;
                        }
                        paytmSDK4 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK4 != null) {
                            paytmSDK4.setMerchantType(str4);
                            Unit unit211114 = Unit.INSTANCE;
                        }
                        paytmSDK5 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK5 != null) {
                            paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
                            Unit unit211115 = Unit.INSTANCE;
                        }
                        paytmSDK6 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK6 != null) {
                            z16 = false;
                            paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
                            Unit unit211116 = Unit.INSTANCE;
                        } else {
                            z16 = false;
                        }
                        paytmSDK7 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK7 != null) {
                            paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
                            Unit unit211117 = Unit.INSTANCE;
                        }
                        str15 = str20;
                        if (intent.hasExtra(str15)) {
                            paytmSDK18.setPromoContext(intent.getStringExtra(str15));
                            Unit unit211118 = Unit.INSTANCE;
                        }
                        nativeSDKInteractor = new NativeSDKInteractor();
                        z17 = z12;
                        upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
                        upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
                        paytmSDK8 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK8 != null) {
                            paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
                            Unit unit211119 = Unit.INSTANCE;
                        }
                        NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
                        LastUpiTxnHelper lastUpiTxnHelper5 = LastUpiTxnHelper.INSTANCE;
                        QLaNltKD.MY3jR mY3jR5 = QLaNltKD.eszJ2B0a;
                        Context applicationContext5 = nativeSDKHelper.activity.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext5, "getApplicationContext(...)");
                        lastUpiTxnHelper5.setPrefWrapperMT(mY3jR5.aXYSYCVY(applicationContext5));
                        paytmSDK9 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK9 != null) {
                            paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
                            Unit unit311110 = Unit.INSTANCE;
                        }
                        paytmSDK10 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK10 != null) {
                            paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
                            Unit unit311111 = Unit.INSTANCE;
                        }
                        PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
                        UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
                        paytmSDK11 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK11 != null) {
                            paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
                            Unit unit311112 = Unit.INSTANCE;
                        }
                        serializableExtra = intent.getSerializableExtra("extraParams");
                        if (serializableExtra != null) {
                            PaytmSDK paytmSDK311110 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK311110);
                            paytmSDK311110.setExtraParamsFromSdk((HashMap) serializableExtra);
                            Unit unit311113 = Unit.INSTANCE;
                        }
                        PaytmSDK paytmSDK311111 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK311111);
                        paytmSDK311111.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
                        PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
                        strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
                        if (TextUtils.isEmpty(strFk0tr)) {
                            strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
                        }
                        String str34 = strFk0tr;
                        boolean booleanExtra17 = intent.getBooleanExtra("native_plus_enabled", false);
                        PaytmSDK paytmSDK311112 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK311112);
                        paytmSDK311112.setNativePlusEnabled(booleanExtra17);
                        PaytmSDK paytmSDK311113 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK311113);
                        z18 = z14;
                        paytmSDK311113.setIsFromAllInOneSDK(z18);
                        str16 = str22;
                        if (str16 != null) {
                            PaytmSDK paytmSDK311114 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK311114);
                            paytmSDK311114.setCheckoutProduct(str16);
                        }
                        if (z18) {
                            PaytmSDK paytmSDK311115 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK311115);
                            paytmSDK311115.setAioSDKVersion(str19);
                        }
                        str17 = str23;
                        if (str17 != null) {
                            PaytmSDK paytmSDK311116 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK311116);
                            paytmSDK311116.setCustomUISDKVersion(str17);
                        }
                        str18 = str;
                        if (str18 != null) {
                            PaytmSDK paytmSDK311117 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK311117);
                            paytmSDK311117.setAppInvokeUrl(str18);
                        }
                        if (booleanExtra8) {
                            PaytmSDK paytmSDK311118 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK311118);
                            paytmSDK311118.setTransparentAppInvoke(false);
                        } else {
                            PaytmSDK paytmSDK311119 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK311119);
                            paytmSDK311119.setTransparentAppInvoke(false);
                        }
                        PaytmSDK paytmSDK411110 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK411110);
                        paytmSDK411110.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
                        PaytmSDK paytmSDK411111 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK411111);
                        paytmSDK411111.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
                        PaytmSDK paytmSDK411112 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK411112);
                        paytmSDK411112.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str34, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
                        PaytmSDK paytmSDK411113 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK411113);
                        paytmSDK411113.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str34);
                        PaytmSDK paytmSDK411114 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK411114);
                        paytmSDK411114.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
                        paytmSDK12 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK12 != null) {
                            paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
                            Unit unit311114 = Unit.INSTANCE;
                        }
                        paytmSDK13 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK13 != null) {
                            paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
                            Unit unit311115 = Unit.INSTANCE;
                        }
                        C6.AAnYcst aAnYcstAXYSYCVY5 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
                        PaytmSDK paytmSDK411115 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK411115);
                        paytmSDK411115.setEnablePaytmAssist(aAnYcstAXYSYCVY5.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
                        if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
                            if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                                paytmSDK17 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK17);
                                activity2 = nativeSDKHelper.activity;
                                i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
                            } else {
                                paytmSDK17 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK17);
                                activity2 = nativeSDKHelper.activity;
                                i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
                            }
                            paytmSDK17.setHeaderLabelText(activity2.getString(i11));
                        }
                        PaytmSDK paytmSDK411116 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK411116);
                        paytmSDK411116.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
                            @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
                            public final void finishActivity() {
                                NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
                            }
                        });
                        PaytmSDK paytmSDK411117 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK411117);
                        paytmSDK411117.setIsRetryTransaction(isRetryFlow);
                        PaytmSDK paytmSDK411118 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK411118);
                        paytmSDK411118.setRetryErrorMsg(errorMsg);
                        if (booleanExtra7) {
                        }
                        paytmSDK14 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK14 != null) {
                            paytmSDK14.setIsOffus(z19, z17);
                            Unit unit311116 = Unit.INSTANCE;
                        }
                        if (p480pl.MY3jR.mTWLV()) {
                            server2 = Server.STAGING;
                        } else {
                            server2 = Server.PRODUCTION;
                        }
                        PaytmSDK.setServer(server2);
                        paytmSDK15 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK15 != null) {
                            paytmSDK15.setVerticalAdditionalInfo(str13);
                            Unit unit311117 = Unit.INSTANCE;
                        }
                        if (nativeSDKHelper.isBankOffer) {
                            PaytmSDK paytmSDK411119 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK411119);
                            paytmSDK411119.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                                @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                                public final void finishActivity() {
                                    NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                                }
                            });
                            PaytmSDK paytmSDK512 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK512);
                            paytmSDK512.startTransactionOrFlow();
                            Unit unit311118 = Unit.INSTANCE;
                        } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                            if (upiResultIntent != null) {
                                intent2 = upiResultIntent;
                                stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
                            } else {
                                intent2 = upiResultIntent;
                                stringExtra5 = str5;
                            }
                            if (intent2 != null) {
                                stringExtra6 = intent2.getStringExtra("seq_no");
                            } else {
                                stringExtra6 = str5;
                            }
                            if (intent2 != null) {
                                stringExtra7 = intent2.getStringExtra("device_id");
                            } else {
                                stringExtra7 = str5;
                            }
                            String stringExtra28 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
                            String stringExtra29 = intent.getStringExtra("upi_bankAccount_details_json");
                            Gson gson5 = new Gson();
                            Object objFromJson5 = gson5.fromJson(stringExtra29, (Class<Object>) BankAccountDetails.BankAccount.class);
                            Intrinsics.checkNotNullExpressionValue(objFromJson5, "fromJson(...)");
                            UpiProfileDefaultBank upiProfileDefaultBank5 = new UpiProfileDefaultBank();
                            upiProfileDefaultBank5.setDebitBank((BankAccountDetails.BankAccount) objFromJson5);
                            upiProfileDefaultBank5.setVirtualAddress(stringExtra28);
                            PaytmSDK paytmSDK513 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK513);
                            paytmSDK513.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson5.toJson(upiProfileDefaultBank5), stringExtra8);
                            Unit unit311119 = Unit.INSTANCE;
                        } else {
                            paytmSDK16 = nativeSDKHelper.paytmSDK;
                            if (paytmSDK16 != null) {
                                paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                                Unit unit46 = Unit.INSTANCE;
                            }
                        }
                        net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
                        DirectPaymentBL.getInstance().setPennyDropFlow(false);
                        DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
                        sDKUtils = SDKUtils.INSTANCE;
                        if (sDKUtils.IsOlderPrefCleared()) {
                            sDKUtils.clearSharedPrefOnBackgroundCoroutine();
                            sDKUtils.setOlderPrefCleared();
                        }
                    }
                    PaytmSDK paytmSDKForDeferredCheckout4 = nativeSDKHelper.getPaytmSDKForDeferredCheckout(stringExtra, str21);
                    nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout4;
                    Intrinsics.checkNotNull(paytmSDKForDeferredCheckout4);
                    paytmSDKForDeferredCheckout4.setRequestClient(p594te.MY3jR.ivfTYNl());
                    PaytmSDK paytmSDK514 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK514);
                    paytmSDK514.setSubventionProvider(p594te.MY3jR.mTWLV());
                    PaytmSDK paytmSDK515 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK515);
                    paytmSDK515.setTotalCashBackAmount(intent.getDoubleExtra("Cashback", 0.0d));
                    Unit unit47 = Unit.INSTANCE;
                    str14 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                    str11 = str3;
                    z14 = booleanExtra2;
                    str13 = stringExtra16;
                    if (subventionProvider != 0) {
                        paytmSDK20.setSubventionProvider(subventionProvider);
                        Unit unit1111110 = Unit.INSTANCE;
                    }
                    stringExtra4 = intent.getStringExtra("appInvokeFrom");
                    paytmSDK = nativeSDKHelper.paytmSDK;
                    if (paytmSDK != null) {
                        paytmSDK.setAppInvokeFrom(stringExtra4);
                        Unit unit2111110 = Unit.INSTANCE;
                    }
                    paytmSDK2 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK2 != null) {
                        paytmSDK2.setIsBankOfferNew(isBankOfferNew);
                        Unit unit2111111 = Unit.INSTANCE;
                    }
                    if (reviewViewListener != null) {
                        paytmSDK19.setCommonReviewViewListener(reviewViewListener);
                        Unit unit2111112 = Unit.INSTANCE;
                    }
                    paytmSDK3 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK3 != null) {
                        paytmSDK3.setIsAOAMerchant(booleanExtra9);
                        Unit unit2111113 = Unit.INSTANCE;
                    }
                    paytmSDK4 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK4 != null) {
                        paytmSDK4.setMerchantType(str4);
                        Unit unit2111114 = Unit.INSTANCE;
                    }
                    paytmSDK5 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK5 != null) {
                        paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
                        Unit unit2111115 = Unit.INSTANCE;
                    }
                    paytmSDK6 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK6 != null) {
                        z16 = false;
                        paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
                        Unit unit2111116 = Unit.INSTANCE;
                    } else {
                        z16 = false;
                    }
                    paytmSDK7 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK7 != null) {
                        paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
                        Unit unit2111117 = Unit.INSTANCE;
                    }
                    str15 = str20;
                    if (intent.hasExtra(str15)) {
                        paytmSDK18.setPromoContext(intent.getStringExtra(str15));
                        Unit unit2111118 = Unit.INSTANCE;
                    }
                    nativeSDKInteractor = new NativeSDKInteractor();
                    z17 = z12;
                    upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
                    upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
                    paytmSDK8 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK8 != null) {
                        paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
                        Unit unit2111119 = Unit.INSTANCE;
                    }
                    NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
                    LastUpiTxnHelper lastUpiTxnHelper6 = LastUpiTxnHelper.INSTANCE;
                    QLaNltKD.MY3jR mY3jR6 = QLaNltKD.eszJ2B0a;
                    Context applicationContext6 = nativeSDKHelper.activity.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext6, "getApplicationContext(...)");
                    lastUpiTxnHelper6.setPrefWrapperMT(mY3jR6.aXYSYCVY(applicationContext6));
                    paytmSDK9 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK9 != null) {
                        paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
                        Unit unit3111110 = Unit.INSTANCE;
                    }
                    paytmSDK10 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK10 != null) {
                        paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
                        Unit unit3111111 = Unit.INSTANCE;
                    }
                    PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
                    UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
                    paytmSDK11 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK11 != null) {
                        paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
                        Unit unit3111112 = Unit.INSTANCE;
                    }
                    serializableExtra = intent.getSerializableExtra("extraParams");
                    if (serializableExtra != null) {
                        PaytmSDK paytmSDK3111110 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK3111110);
                        paytmSDK3111110.setExtraParamsFromSdk((HashMap) serializableExtra);
                        Unit unit3111113 = Unit.INSTANCE;
                    }
                    PaytmSDK paytmSDK3111111 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK3111111);
                    paytmSDK3111111.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
                    PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
                    strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
                    if (TextUtils.isEmpty(strFk0tr)) {
                        strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
                    }
                    String str35 = strFk0tr;
                    boolean booleanExtra18 = intent.getBooleanExtra("native_plus_enabled", false);
                    PaytmSDK paytmSDK3111112 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK3111112);
                    paytmSDK3111112.setNativePlusEnabled(booleanExtra18);
                    PaytmSDK paytmSDK3111113 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK3111113);
                    z18 = z14;
                    paytmSDK3111113.setIsFromAllInOneSDK(z18);
                    str16 = str22;
                    if (str16 != null) {
                        PaytmSDK paytmSDK3111114 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK3111114);
                        paytmSDK3111114.setCheckoutProduct(str16);
                    }
                    if (z18) {
                        PaytmSDK paytmSDK3111115 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK3111115);
                        paytmSDK3111115.setAioSDKVersion(str19);
                    }
                    str17 = str23;
                    if (str17 != null) {
                        PaytmSDK paytmSDK3111116 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK3111116);
                        paytmSDK3111116.setCustomUISDKVersion(str17);
                    }
                    str18 = str;
                    if (str18 != null) {
                        PaytmSDK paytmSDK3111117 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK3111117);
                        paytmSDK3111117.setAppInvokeUrl(str18);
                    }
                    if (booleanExtra8) {
                        PaytmSDK paytmSDK3111118 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK3111118);
                        paytmSDK3111118.setTransparentAppInvoke(false);
                    } else {
                        PaytmSDK paytmSDK3111119 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK3111119);
                        paytmSDK3111119.setTransparentAppInvoke(false);
                    }
                    PaytmSDK paytmSDK4111110 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK4111110);
                    paytmSDK4111110.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
                    PaytmSDK paytmSDK4111111 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK4111111);
                    paytmSDK4111111.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
                    PaytmSDK paytmSDK4111112 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK4111112);
                    paytmSDK4111112.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str35, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
                    PaytmSDK paytmSDK4111113 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK4111113);
                    paytmSDK4111113.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str35);
                    PaytmSDK paytmSDK4111114 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK4111114);
                    paytmSDK4111114.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
                    paytmSDK12 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK12 != null) {
                        paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
                        Unit unit3111114 = Unit.INSTANCE;
                    }
                    paytmSDK13 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK13 != null) {
                        paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
                        Unit unit3111115 = Unit.INSTANCE;
                    }
                    C6.AAnYcst aAnYcstAXYSYCVY6 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
                    PaytmSDK paytmSDK4111115 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK4111115);
                    paytmSDK4111115.setEnablePaytmAssist(aAnYcstAXYSYCVY6.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
                    if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
                        if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                            paytmSDK17 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK17);
                            activity2 = nativeSDKHelper.activity;
                            i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
                        } else {
                            paytmSDK17 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK17);
                            activity2 = nativeSDKHelper.activity;
                            i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
                        }
                        paytmSDK17.setHeaderLabelText(activity2.getString(i11));
                    }
                    PaytmSDK paytmSDK4111116 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK4111116);
                    paytmSDK4111116.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
                        @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
                        public final void finishActivity() {
                            NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
                        }
                    });
                    PaytmSDK paytmSDK4111117 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK4111117);
                    paytmSDK4111117.setIsRetryTransaction(isRetryFlow);
                    PaytmSDK paytmSDK4111118 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK4111118);
                    paytmSDK4111118.setRetryErrorMsg(errorMsg);
                    if (booleanExtra7) {
                    }
                    paytmSDK14 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK14 != null) {
                        paytmSDK14.setIsOffus(z19, z17);
                        Unit unit3111116 = Unit.INSTANCE;
                    }
                    if (p480pl.MY3jR.mTWLV()) {
                        server2 = Server.STAGING;
                    } else {
                        server2 = Server.PRODUCTION;
                    }
                    PaytmSDK.setServer(server2);
                    paytmSDK15 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK15 != null) {
                        paytmSDK15.setVerticalAdditionalInfo(str13);
                        Unit unit3111117 = Unit.INSTANCE;
                    }
                    if (nativeSDKHelper.isBankOffer) {
                        PaytmSDK paytmSDK4111119 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK4111119);
                        paytmSDK4111119.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                            @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                            public final void finishActivity() {
                                NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                            }
                        });
                        PaytmSDK paytmSDK516 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK516);
                        paytmSDK516.startTransactionOrFlow();
                        Unit unit3111118 = Unit.INSTANCE;
                    } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                        if (upiResultIntent != null) {
                            intent2 = upiResultIntent;
                            stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
                        } else {
                            intent2 = upiResultIntent;
                            stringExtra5 = str5;
                        }
                        if (intent2 != null) {
                            stringExtra6 = intent2.getStringExtra("seq_no");
                        } else {
                            stringExtra6 = str5;
                        }
                        if (intent2 != null) {
                            stringExtra7 = intent2.getStringExtra("device_id");
                        } else {
                            stringExtra7 = str5;
                        }
                        String stringExtra210 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
                        String stringExtra211 = intent.getStringExtra("upi_bankAccount_details_json");
                        Gson gson6 = new Gson();
                        Object objFromJson6 = gson6.fromJson(stringExtra211, (Class<Object>) BankAccountDetails.BankAccount.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson6, "fromJson(...)");
                        UpiProfileDefaultBank upiProfileDefaultBank6 = new UpiProfileDefaultBank();
                        upiProfileDefaultBank6.setDebitBank((BankAccountDetails.BankAccount) objFromJson6);
                        upiProfileDefaultBank6.setVirtualAddress(stringExtra210);
                        PaytmSDK paytmSDK517 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK517);
                        paytmSDK517.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson6.toJson(upiProfileDefaultBank6), stringExtra8);
                        Unit unit3111119 = Unit.INSTANCE;
                    } else {
                        paytmSDK16 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK16 != null) {
                            paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                            Unit unit48 = Unit.INSTANCE;
                        }
                    }
                    net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
                    DirectPaymentBL.getInstance().setPennyDropFlow(false);
                    DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
                    sDKUtils = SDKUtils.INSTANCE;
                    if (sDKUtils.IsOlderPrefCleared()) {
                        sDKUtils.clearSharedPrefOnBackgroundCoroutine();
                        sDKUtils.setOlderPrefCleared();
                    }
                }
            } catch (Exception e13) {
                e = e13;
                str3 = "From";
            }
            DirectPaymentBL.getInstance().setGTMStringValues(gTMHashMap);
            booleanExtra = intent.getBooleanExtra(p497q7.SFMiYa.EXTRA_INTENT_STARTED_FROM_RECHARGE, false);
            booleanExtra2 = intent.getBooleanExtra(SDKConstants.IS_FROM_AIO, false);
            String strKHUok5hr2 = GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_ROUTER_CHECK_REGEX, "^[0-9]*$");
            if (!GTMLoader.pGHyP().mK94T(SDKConstants.PG_KEY_ROUTER_CHECK_REGEX_ENABLED, false) && !booleanExtra9 && !booleanExtra2 && str21 != null) {
                Intrinsics.checkNotNull(strKHUok5hr2);
                z10 = true;
                if (new Regex(strKHUok5hr2).matches(str21)) {
                    booleanExtra9 = true;
                }
                if (booleanExtra9) {
                    Object obj5 = gTMHashMap.get(SDKConstants.PG_KEY_ROUTER_BASEURL);
                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Any");
                    gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, obj5);
                    str5 = null;
                    z11 = false;
                } else {
                    if (StringsKt.equals(str4, "O", true)) {
                        if (booleanExtra8) {
                            str5 = null;
                            i10 = 2;
                            z11 = false;
                            if (!StringsKt.equals$default(str4, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, false, 2, null)) {
                            }
                        } else {
                            str5 = null;
                            i10 = 2;
                            z11 = false;
                        }
                        if (StringsKt.equals$default(str4, "", z11, i10, str5)) {
                        }
                    } else {
                        str5 = null;
                        z11 = false;
                    }
                    gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_SECUREGW_BASE_URL));
                }
                boolean booleanExtra19 = intent.getBooleanExtra("isOffusAppInvokeFlow", z11);
                NativeSdkPrefTraceHelper nativeSdkPrefTraceHelper4 = NativeSdkPrefTraceHelper.INSTANCE;
                nativeSdkPrefTraceHelper4.putNativeSDK_GTM_Atrributes("isNewAppInvoke", String.valueOf(nativeSDKHelper.isNewAppInvoke));
                nativeSdkPrefTraceHelper4.putNativeSDK_GTM_Atrributes("isFromAllInOne", String.valueOf(booleanExtra2));
                nativeSdkPrefTraceHelper4.putNativeSDK_GTM_Atrributes("isAOAMerchant", String.valueOf(booleanExtra9));
                nativeSdkPrefTraceHelper4.putNativeSDK_GTM_Atrributes("isOffusAppInvoke", String.valueOf(booleanExtra19));
                nativeSdkPrefTraceHelper4.putNativeSDK_GTM_Atrributes("isLinkPayment", String.valueOf(booleanExtra8));
                nativeSdkPrefTraceHelper4.stopSDK_GTM_Init_Trace(true);
                String strRjljd6i4 = ZQB7k.eszJ2B0a.rjljd6i(jSONObject);
                if (TextUtils.isEmpty(strRjljd6i4)) {
                }
                z12 = !((booleanExtra7 && !booleanExtra2) || booleanExtra19 || intent.getBooleanExtra("isFromDeepLinkHandler", false)) || booleanExtra6;
                DirectPaymentBL.getInstance().setStaticQrFlow(booleanExtra5);
                str7 = stringExtra15;
                if (StringsKt.equals("Shopping_cart", str7, true)) {
                    str8 = stringExtra;
                    if (booleanExtra) {
                        activity = nativeSDKHelper.activity;
                        Intrinsics.checkNotNull(str6);
                        cJRRechargeCart3 = cJRRechargeCart2;
                        if (!ZQB7k.yxejkub(activity, str6, cJRRechargeCart3, true) && !intent.getBooleanExtra("key_pay_and_subscribe_flow_enable", false)) {
                            nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            Activity activity20 = nativeSDKHelper.activity;
                            Intrinsics.checkNotNull(cJRRechargeCart3);
                            nativeSDKHelper.client = Dl.AAnYcst.ivfTYNl(activity20, jSONObject, cJRRechargeCart3);
                            PaytmSDK paytmSDK60 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK60);
                            paytmSDK60.setRequestClient(nativeSDKHelper.client);
                            Unit unit49 = Unit.INSTANCE;
                        } else if (StringsKt.equals("channel", str7, true) && PaytmSDK.getCheckoutCallbackListener() == null) {
                            if (intent.hasExtra("isDeferredCheckoutEnable")) {
                                booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                            } else {
                                booleanExtra3 = false;
                            }
                            if (GTMLoader.pGHyP().ygu2r()) {
                                str10 = str3;
                                stringExtra3 = intent.getStringExtra(str10);
                                str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                z13 = true;
                                if (StringsKt.equals(str9, stringExtra3, true)) {
                                    nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                    UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                    if (requestClient != null) {
                                        PaytmSDK paytmSDK21117 = nativeSDKHelper.paytmSDK;
                                        Intrinsics.checkNotNull(paytmSDK21117);
                                        paytmSDK21117.setRequestClient(requestClient);
                                        UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                    }
                                    Unit unit1111111 = Unit.INSTANCE;
                                }
                                str11 = str10;
                                str14 = str9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                            } else {
                                str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                str10 = str3;
                                z13 = true;
                            }
                            if (booleanExtra3) {
                                paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                                if (requestClient != null) {
                                    Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                    paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                                }
                                Unit unit1111112 = Unit.INSTANCE;
                                str11 = str10;
                                str14 = str9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                            } else {
                                if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                    Activity activity112 = nativeSDKHelper.activity;
                                    Intrinsics.checkNotNull(str8);
                                    Double dValueOf19 = Double.valueOf(str8);
                                    Intrinsics.checkNotNullExpressionValue(dValueOf19, "valueOf(...)");
                                    str12 = str9;
                                    str22 = str22;
                                    str = str;
                                    str2 = str2;
                                    str23 = str23;
                                    booleanExtra9 = booleanExtra9;
                                    str11 = str10;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                    str5 = str5;
                                    booleanExtra5 = booleanExtra5;
                                    PaytmSDK paytmSDK21118 = new PaytmSDK(activity112, stringExtra14, true, dValueOf19.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                    nativeSDKHelper.paytmSDK = paytmSDK21118;
                                    paytmSDK21118.setIsAppInvoke(z13);
                                    Unit unit1111113 = Unit.INSTANCE;
                                } else {
                                    str5 = str5;
                                    str11 = str10;
                                    str12 = str9;
                                    booleanExtra5 = booleanExtra5;
                                    str22 = str22;
                                    str = str;
                                    str2 = str2;
                                    str23 = str23;
                                    booleanExtra9 = booleanExtra9;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                    z15 = z13;
                                    if (booleanExtra8) {
                                        PaytmSDK paytmSDK21119 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                        nativeSDKHelper = nativeSDKHelper;
                                        nativeSDKHelper.paytmSDK = paytmSDK21119;
                                        paytmSDK21119.setIsAppInvoke(z15);
                                        Unit unit1111114 = Unit.INSTANCE;
                                    } else {
                                        Activity activity113 = nativeSDKHelper.activity;
                                        String string11 = jSONObject3.toString();
                                        Intrinsics.checkNotNull(str8);
                                        Double dValueOf110 = Double.valueOf(str8);
                                        Intrinsics.checkNotNullExpressionValue(dValueOf110, "valueOf(...)");
                                        double dDoubleValue10 = dValueOf110.doubleValue();
                                        String stringExtra116 = intent.getStringExtra("mid");
                                        String str2113 = nativeSDKHelper.orderId;
                                        String str2114 = nativeSDKHelper.mVerticalName;
                                        if (p480pl.MY3jR.mTWLV()) {
                                            server = Server.STAGING;
                                        } else {
                                            server = Server.PRODUCTION;
                                        }
                                        Server server12 = server;
                                        str4 = str4;
                                        z12 = z12;
                                        str20 = str20;
                                        booleanExtra7 = booleanExtra7;
                                        str14 = str12;
                                        PaytmSDK paytmSDK211110 = new PaytmSDK(booleanExtra7, activity113, string11, this, dDoubleValue10, stringExtra116, str2113, "Paytm", str2114, 0, server12, nativeSDKHelper.mLangCode);
                                        nativeSDKHelper = this;
                                        nativeSDKHelper.paytmSDK = paytmSDK211110;
                                        Unit unit1111115 = Unit.INSTANCE;
                                    }
                                }
                                str4 = str4;
                                z12 = z12;
                                str20 = str20;
                                booleanExtra7 = booleanExtra7;
                                str14 = str12;
                            }
                        } else {
                            nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            Unit unit50 = Unit.INSTANCE;
                        }
                    } else if (StringsKt.equals("channel", str7, true)) {
                        nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                        Unit unit1111116 = Unit.INSTANCE;
                    } else {
                        if (intent.hasExtra("isDeferredCheckoutEnable")) {
                            booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                        } else {
                            booleanExtra3 = false;
                        }
                        if (GTMLoader.pGHyP().ygu2r()) {
                            str10 = str3;
                            stringExtra3 = intent.getStringExtra(str10);
                            str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                            z13 = true;
                            if (StringsKt.equals(str9, stringExtra3, true)) {
                                nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                if (requestClient != null) {
                                    PaytmSDK paytmSDK211111 = nativeSDKHelper.paytmSDK;
                                    Intrinsics.checkNotNull(paytmSDK211111);
                                    paytmSDK211111.setRequestClient(requestClient);
                                    UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                }
                                Unit unit1111117 = Unit.INSTANCE;
                            }
                            str11 = str10;
                            str14 = str9;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                        } else {
                            str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                            str10 = str3;
                            z13 = true;
                        }
                        if (booleanExtra3) {
                            paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                            if (requestClient != null) {
                                Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                            }
                            Unit unit1111118 = Unit.INSTANCE;
                            str11 = str10;
                            str14 = str9;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                        } else {
                            if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                Activity activity114 = nativeSDKHelper.activity;
                                Intrinsics.checkNotNull(str8);
                                Double dValueOf111 = Double.valueOf(str8);
                                Intrinsics.checkNotNullExpressionValue(dValueOf111, "valueOf(...)");
                                str12 = str9;
                                str22 = str22;
                                str = str;
                                str2 = str2;
                                str23 = str23;
                                booleanExtra9 = booleanExtra9;
                                str11 = str10;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                                str5 = str5;
                                booleanExtra5 = booleanExtra5;
                                PaytmSDK paytmSDK211112 = new PaytmSDK(activity114, stringExtra14, true, dValueOf111.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                nativeSDKHelper.paytmSDK = paytmSDK211112;
                                paytmSDK211112.setIsAppInvoke(z13);
                                Unit unit1111119 = Unit.INSTANCE;
                            } else {
                                str5 = str5;
                                str11 = str10;
                                str12 = str9;
                                booleanExtra5 = booleanExtra5;
                                str22 = str22;
                                str = str;
                                str2 = str2;
                                str23 = str23;
                                booleanExtra9 = booleanExtra9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                                z15 = z13;
                                if (booleanExtra8) {
                                    PaytmSDK paytmSDK211113 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                    nativeSDKHelper = nativeSDKHelper;
                                    nativeSDKHelper.paytmSDK = paytmSDK211113;
                                    paytmSDK211113.setIsAppInvoke(z15);
                                    Unit unit11111110 = Unit.INSTANCE;
                                } else {
                                    Activity activity115 = nativeSDKHelper.activity;
                                    String string12 = jSONObject3.toString();
                                    Intrinsics.checkNotNull(str8);
                                    Double dValueOf112 = Double.valueOf(str8);
                                    Intrinsics.checkNotNullExpressionValue(dValueOf112, "valueOf(...)");
                                    double dDoubleValue11 = dValueOf112.doubleValue();
                                    String stringExtra117 = intent.getStringExtra("mid");
                                    String str2115 = nativeSDKHelper.orderId;
                                    String str2116 = nativeSDKHelper.mVerticalName;
                                    if (p480pl.MY3jR.mTWLV()) {
                                        server = Server.STAGING;
                                    } else {
                                        server = Server.PRODUCTION;
                                    }
                                    Server server13 = server;
                                    str4 = str4;
                                    z12 = z12;
                                    str20 = str20;
                                    booleanExtra7 = booleanExtra7;
                                    str14 = str12;
                                    PaytmSDK paytmSDK211114 = new PaytmSDK(booleanExtra7, activity115, string12, this, dDoubleValue11, stringExtra117, str2115, "Paytm", str2116, 0, server13, nativeSDKHelper.mLangCode);
                                    nativeSDKHelper = this;
                                    nativeSDKHelper.paytmSDK = paytmSDK211114;
                                    Unit unit11111111 = Unit.INSTANCE;
                                }
                            }
                            str4 = str4;
                            z12 = z12;
                            str20 = str20;
                            booleanExtra7 = booleanExtra7;
                            str14 = str12;
                        }
                    }
                    if (subventionProvider != 0 && (paytmSDK20 = nativeSDKHelper.paytmSDK) != null) {
                        paytmSDK20.setSubventionProvider(subventionProvider);
                        Unit unit11111112 = Unit.INSTANCE;
                    }
                    stringExtra4 = intent.getStringExtra("appInvokeFrom");
                    paytmSDK = nativeSDKHelper.paytmSDK;
                    if (paytmSDK != null) {
                        paytmSDK.setAppInvokeFrom(stringExtra4);
                        Unit unit21111110 = Unit.INSTANCE;
                    }
                    paytmSDK2 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK2 != null) {
                        paytmSDK2.setIsBankOfferNew(isBankOfferNew);
                        Unit unit21111111 = Unit.INSTANCE;
                    }
                    if (reviewViewListener != null && (paytmSDK19 = nativeSDKHelper.paytmSDK) != null) {
                        paytmSDK19.setCommonReviewViewListener(reviewViewListener);
                        Unit unit21111112 = Unit.INSTANCE;
                    }
                    paytmSDK3 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK3 != null) {
                        paytmSDK3.setIsAOAMerchant(booleanExtra9);
                        Unit unit21111113 = Unit.INSTANCE;
                    }
                    paytmSDK4 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK4 != null) {
                        paytmSDK4.setMerchantType(str4);
                        Unit unit21111114 = Unit.INSTANCE;
                    }
                    paytmSDK5 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK5 != null) {
                        paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
                        Unit unit21111115 = Unit.INSTANCE;
                    }
                    paytmSDK6 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK6 != null) {
                        z16 = false;
                        paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
                        Unit unit21111116 = Unit.INSTANCE;
                    } else {
                        z16 = false;
                    }
                    paytmSDK7 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK7 != null) {
                        paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
                        Unit unit21111117 = Unit.INSTANCE;
                    }
                    str15 = str20;
                    if (intent.hasExtra(str15) && (paytmSDK18 = nativeSDKHelper.paytmSDK) != null) {
                        paytmSDK18.setPromoContext(intent.getStringExtra(str15));
                        Unit unit21111118 = Unit.INSTANCE;
                    }
                    nativeSDKInteractor = new NativeSDKInteractor();
                    z17 = z12;
                    upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
                    upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
                    paytmSDK8 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK8 != null) {
                        paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
                        Unit unit21111119 = Unit.INSTANCE;
                    }
                    NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
                    LastUpiTxnHelper lastUpiTxnHelper7 = LastUpiTxnHelper.INSTANCE;
                    QLaNltKD.MY3jR mY3jR7 = QLaNltKD.eszJ2B0a;
                    Context applicationContext7 = nativeSDKHelper.activity.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext7, "getApplicationContext(...)");
                    lastUpiTxnHelper7.setPrefWrapperMT(mY3jR7.aXYSYCVY(applicationContext7));
                    paytmSDK9 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK9 != null) {
                        paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
                        Unit unit31111110 = Unit.INSTANCE;
                    }
                    paytmSDK10 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK10 != null) {
                        paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
                        Unit unit31111111 = Unit.INSTANCE;
                    }
                    PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
                    UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
                    paytmSDK11 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK11 != null) {
                        paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
                        Unit unit31111112 = Unit.INSTANCE;
                    }
                    serializableExtra = intent.getSerializableExtra("extraParams");
                    if (serializableExtra != null) {
                        PaytmSDK paytmSDK31111110 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK31111110);
                        paytmSDK31111110.setExtraParamsFromSdk((HashMap) serializableExtra);
                        Unit unit31111113 = Unit.INSTANCE;
                    }
                    PaytmSDK paytmSDK31111111 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK31111111);
                    paytmSDK31111111.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
                    PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
                    strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
                    if (TextUtils.isEmpty(strFk0tr)) {
                        strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
                    }
                    String str36 = strFk0tr;
                    boolean booleanExtra110 = intent.getBooleanExtra("native_plus_enabled", false);
                    PaytmSDK paytmSDK31111112 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK31111112);
                    paytmSDK31111112.setNativePlusEnabled(booleanExtra110);
                    PaytmSDK paytmSDK31111113 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK31111113);
                    z18 = z14;
                    paytmSDK31111113.setIsFromAllInOneSDK(z18);
                    str16 = str22;
                    if (str16 != null && str16.length() != 0) {
                        PaytmSDK paytmSDK31111114 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK31111114);
                        paytmSDK31111114.setCheckoutProduct(str16);
                    }
                    if (z18 && (str19 = str2) != null && str19.length() != 0) {
                        PaytmSDK paytmSDK31111115 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK31111115);
                        paytmSDK31111115.setAioSDKVersion(str19);
                    }
                    str17 = str23;
                    if (str17 != null && str17.length() != 0) {
                        PaytmSDK paytmSDK31111116 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK31111116);
                        paytmSDK31111116.setCustomUISDKVersion(str17);
                    }
                    str18 = str;
                    if (str18 != null && str18.length() != 0) {
                        PaytmSDK paytmSDK31111117 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK31111117);
                        paytmSDK31111117.setAppInvokeUrl(str18);
                    }
                    if (booleanExtra8 || booleanExtra5) {
                        PaytmSDK paytmSDK31111118 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK31111118);
                        paytmSDK31111118.setTransparentAppInvoke(false);
                    } else {
                        PaytmSDK paytmSDK61 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK61);
                        paytmSDK61.setTransparentAppInvoke(nativeSDKHelper.isNewAppInvoke);
                    }
                    PaytmSDK paytmSDK41111110 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41111110);
                    paytmSDK41111110.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
                    PaytmSDK paytmSDK41111111 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41111111);
                    paytmSDK41111111.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
                    PaytmSDK paytmSDK41111112 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41111112);
                    paytmSDK41111112.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str36, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
                    PaytmSDK paytmSDK41111113 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41111113);
                    paytmSDK41111113.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str36);
                    PaytmSDK paytmSDK41111114 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41111114);
                    paytmSDK41111114.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
                    paytmSDK12 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK12 != null) {
                        paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
                        Unit unit31111114 = Unit.INSTANCE;
                    }
                    paytmSDK13 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK13 != null) {
                        paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
                        Unit unit31111115 = Unit.INSTANCE;
                    }
                    C6.AAnYcst aAnYcstAXYSYCVY7 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
                    PaytmSDK paytmSDK41111115 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41111115);
                    paytmSDK41111115.setEnablePaytmAssist(aAnYcstAXYSYCVY7.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
                    if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
                        if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                            paytmSDK17 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK17);
                            activity2 = nativeSDKHelper.activity;
                            i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
                        } else {
                            paytmSDK17 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK17);
                            activity2 = nativeSDKHelper.activity;
                            i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
                        }
                        paytmSDK17.setHeaderLabelText(activity2.getString(i11));
                    }
                    PaytmSDK paytmSDK41111116 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41111116);
                    paytmSDK41111116.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
                        @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
                        public final void finishActivity() {
                            NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
                        }
                    });
                    PaytmSDK paytmSDK41111117 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41111117);
                    paytmSDK41111117.setIsRetryTransaction(isRetryFlow);
                    PaytmSDK paytmSDK41111118 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK41111118);
                    paytmSDK41111118.setRetryErrorMsg(errorMsg);
                    if ((booleanExtra7 && !z18) || booleanExtra19) {
                        z19 = false;
                    }
                    paytmSDK14 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK14 != null) {
                        paytmSDK14.setIsOffus(z19, z17);
                        Unit unit31111116 = Unit.INSTANCE;
                    }
                    if (p480pl.MY3jR.mTWLV()) {
                        server2 = Server.STAGING;
                    } else {
                        server2 = Server.PRODUCTION;
                    }
                    PaytmSDK.setServer(server2);
                    paytmSDK15 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK15 != null) {
                        paytmSDK15.setVerticalAdditionalInfo(str13);
                        Unit unit31111117 = Unit.INSTANCE;
                    }
                    if (nativeSDKHelper.isBankOffer) {
                        PaytmSDK paytmSDK41111119 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK41111119);
                        paytmSDK41111119.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                            @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                            public final void finishActivity() {
                                NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                            }
                        });
                        PaytmSDK paytmSDK518 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK518);
                        paytmSDK518.startTransactionOrFlow();
                        Unit unit31111118 = Unit.INSTANCE;
                    } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                        if (upiResultIntent != null) {
                            intent2 = upiResultIntent;
                            stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
                        } else {
                            intent2 = upiResultIntent;
                            stringExtra5 = str5;
                        }
                        if (intent2 != null) {
                            stringExtra6 = intent2.getStringExtra("seq_no");
                        } else {
                            stringExtra6 = str5;
                        }
                        if (intent2 != null) {
                            stringExtra7 = intent2.getStringExtra("device_id");
                        } else {
                            stringExtra7 = str5;
                        }
                        String stringExtra212 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
                        String stringExtra213 = intent.getStringExtra("upi_bankAccount_details_json");
                        Gson gson7 = new Gson();
                        Object objFromJson7 = gson7.fromJson(stringExtra213, (Class<Object>) BankAccountDetails.BankAccount.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson7, "fromJson(...)");
                        UpiProfileDefaultBank upiProfileDefaultBank7 = new UpiProfileDefaultBank();
                        upiProfileDefaultBank7.setDebitBank((BankAccountDetails.BankAccount) objFromJson7);
                        upiProfileDefaultBank7.setVirtualAddress(stringExtra212);
                        PaytmSDK paytmSDK519 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK519);
                        paytmSDK519.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson7.toJson(upiProfileDefaultBank7), stringExtra8);
                        Unit unit31111119 = Unit.INSTANCE;
                    } else {
                        paytmSDK16 = nativeSDKHelper.paytmSDK;
                        if (paytmSDK16 != null) {
                            paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                            Unit unit410 = Unit.INSTANCE;
                        }
                    }
                    net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
                    DirectPaymentBL.getInstance().setPennyDropFlow(false);
                    DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
                    sDKUtils = SDKUtils.INSTANCE;
                    if (sDKUtils.IsOlderPrefCleared()) {
                        sDKUtils.clearSharedPrefOnBackgroundCoroutine();
                        sDKUtils.setOlderPrefCleared();
                    }
                }
                PaytmSDK paytmSDKForDeferredCheckout5 = nativeSDKHelper.getPaytmSDKForDeferredCheckout(stringExtra, str21);
                nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout5;
                Intrinsics.checkNotNull(paytmSDKForDeferredCheckout5);
                paytmSDKForDeferredCheckout5.setRequestClient(p594te.MY3jR.ivfTYNl());
                PaytmSDK paytmSDK5110 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK5110);
                paytmSDK5110.setSubventionProvider(p594te.MY3jR.mTWLV());
                PaytmSDK paytmSDK5111 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK5111);
                paytmSDK5111.setTotalCashBackAmount(intent.getDoubleExtra("Cashback", 0.0d));
                Unit unit411 = Unit.INSTANCE;
                str14 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                str11 = str3;
                z14 = booleanExtra2;
                str13 = stringExtra16;
                if (subventionProvider != 0) {
                    paytmSDK20.setSubventionProvider(subventionProvider);
                    Unit unit11111113 = Unit.INSTANCE;
                }
                stringExtra4 = intent.getStringExtra("appInvokeFrom");
                paytmSDK = nativeSDKHelper.paytmSDK;
                if (paytmSDK != null) {
                    paytmSDK.setAppInvokeFrom(stringExtra4);
                    Unit unit211111110 = Unit.INSTANCE;
                }
                paytmSDK2 = nativeSDKHelper.paytmSDK;
                if (paytmSDK2 != null) {
                    paytmSDK2.setIsBankOfferNew(isBankOfferNew);
                    Unit unit211111111 = Unit.INSTANCE;
                }
                if (reviewViewListener != null) {
                    paytmSDK19.setCommonReviewViewListener(reviewViewListener);
                    Unit unit211111112 = Unit.INSTANCE;
                }
                paytmSDK3 = nativeSDKHelper.paytmSDK;
                if (paytmSDK3 != null) {
                    paytmSDK3.setIsAOAMerchant(booleanExtra9);
                    Unit unit211111113 = Unit.INSTANCE;
                }
                paytmSDK4 = nativeSDKHelper.paytmSDK;
                if (paytmSDK4 != null) {
                    paytmSDK4.setMerchantType(str4);
                    Unit unit211111114 = Unit.INSTANCE;
                }
                paytmSDK5 = nativeSDKHelper.paytmSDK;
                if (paytmSDK5 != null) {
                    paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
                    Unit unit211111115 = Unit.INSTANCE;
                }
                paytmSDK6 = nativeSDKHelper.paytmSDK;
                if (paytmSDK6 != null) {
                    z16 = false;
                    paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
                    Unit unit211111116 = Unit.INSTANCE;
                } else {
                    z16 = false;
                }
                paytmSDK7 = nativeSDKHelper.paytmSDK;
                if (paytmSDK7 != null) {
                    paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
                    Unit unit211111117 = Unit.INSTANCE;
                }
                str15 = str20;
                if (intent.hasExtra(str15)) {
                    paytmSDK18.setPromoContext(intent.getStringExtra(str15));
                    Unit unit211111118 = Unit.INSTANCE;
                }
                nativeSDKInteractor = new NativeSDKInteractor();
                z17 = z12;
                upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
                upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
                paytmSDK8 = nativeSDKHelper.paytmSDK;
                if (paytmSDK8 != null) {
                    paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
                    Unit unit211111119 = Unit.INSTANCE;
                }
                NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
                LastUpiTxnHelper lastUpiTxnHelper8 = LastUpiTxnHelper.INSTANCE;
                QLaNltKD.MY3jR mY3jR8 = QLaNltKD.eszJ2B0a;
                Context applicationContext8 = nativeSDKHelper.activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext8, "getApplicationContext(...)");
                lastUpiTxnHelper8.setPrefWrapperMT(mY3jR8.aXYSYCVY(applicationContext8));
                paytmSDK9 = nativeSDKHelper.paytmSDK;
                if (paytmSDK9 != null) {
                    paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
                    Unit unit311111110 = Unit.INSTANCE;
                }
                paytmSDK10 = nativeSDKHelper.paytmSDK;
                if (paytmSDK10 != null) {
                    paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
                    Unit unit311111111 = Unit.INSTANCE;
                }
                PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
                UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
                paytmSDK11 = nativeSDKHelper.paytmSDK;
                if (paytmSDK11 != null) {
                    paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
                    Unit unit311111112 = Unit.INSTANCE;
                }
                serializableExtra = intent.getSerializableExtra("extraParams");
                if (serializableExtra != null) {
                    PaytmSDK paytmSDK31111119 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK31111119);
                    paytmSDK31111119.setExtraParamsFromSdk((HashMap) serializableExtra);
                    Unit unit311111113 = Unit.INSTANCE;
                }
                PaytmSDK paytmSDK311111110 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK311111110);
                paytmSDK311111110.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
                PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
                strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
                if (TextUtils.isEmpty(strFk0tr)) {
                    strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
                }
                String str37 = strFk0tr;
                boolean booleanExtra111 = intent.getBooleanExtra("native_plus_enabled", false);
                PaytmSDK paytmSDK311111111 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK311111111);
                paytmSDK311111111.setNativePlusEnabled(booleanExtra111);
                PaytmSDK paytmSDK311111112 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK311111112);
                z18 = z14;
                paytmSDK311111112.setIsFromAllInOneSDK(z18);
                str16 = str22;
                if (str16 != null) {
                    PaytmSDK paytmSDK311111113 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK311111113);
                    paytmSDK311111113.setCheckoutProduct(str16);
                }
                if (z18) {
                    PaytmSDK paytmSDK311111114 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK311111114);
                    paytmSDK311111114.setAioSDKVersion(str19);
                }
                str17 = str23;
                if (str17 != null) {
                    PaytmSDK paytmSDK311111115 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK311111115);
                    paytmSDK311111115.setCustomUISDKVersion(str17);
                }
                str18 = str;
                if (str18 != null) {
                    PaytmSDK paytmSDK311111116 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK311111116);
                    paytmSDK311111116.setAppInvokeUrl(str18);
                }
                if (booleanExtra8) {
                    PaytmSDK paytmSDK311111117 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK311111117);
                    paytmSDK311111117.setTransparentAppInvoke(false);
                } else {
                    PaytmSDK paytmSDK311111118 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK311111118);
                    paytmSDK311111118.setTransparentAppInvoke(false);
                }
                PaytmSDK paytmSDK411111110 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111110);
                paytmSDK411111110.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
                PaytmSDK paytmSDK411111111 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111111);
                paytmSDK411111111.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
                PaytmSDK paytmSDK411111112 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111112);
                paytmSDK411111112.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str37, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
                PaytmSDK paytmSDK411111113 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111113);
                paytmSDK411111113.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str37);
                PaytmSDK paytmSDK411111114 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111114);
                paytmSDK411111114.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
                paytmSDK12 = nativeSDKHelper.paytmSDK;
                if (paytmSDK12 != null) {
                    paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
                    Unit unit311111114 = Unit.INSTANCE;
                }
                paytmSDK13 = nativeSDKHelper.paytmSDK;
                if (paytmSDK13 != null) {
                    paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
                    Unit unit311111115 = Unit.INSTANCE;
                }
                C6.AAnYcst aAnYcstAXYSYCVY8 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
                PaytmSDK paytmSDK411111115 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111115);
                paytmSDK411111115.setEnablePaytmAssist(aAnYcstAXYSYCVY8.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
                if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
                    if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                        paytmSDK17 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK17);
                        activity2 = nativeSDKHelper.activity;
                        i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
                    } else {
                        paytmSDK17 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK17);
                        activity2 = nativeSDKHelper.activity;
                        i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
                    }
                    paytmSDK17.setHeaderLabelText(activity2.getString(i11));
                }
                PaytmSDK paytmSDK411111116 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111116);
                paytmSDK411111116.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
                    @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
                    public final void finishActivity() {
                        NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
                    }
                });
                PaytmSDK paytmSDK411111117 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111117);
                paytmSDK411111117.setIsRetryTransaction(isRetryFlow);
                PaytmSDK paytmSDK411111118 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111118);
                paytmSDK411111118.setRetryErrorMsg(errorMsg);
                if (booleanExtra7) {
                }
                paytmSDK14 = nativeSDKHelper.paytmSDK;
                if (paytmSDK14 != null) {
                    paytmSDK14.setIsOffus(z19, z17);
                    Unit unit311111116 = Unit.INSTANCE;
                }
                if (p480pl.MY3jR.mTWLV()) {
                    server2 = Server.STAGING;
                } else {
                    server2 = Server.PRODUCTION;
                }
                PaytmSDK.setServer(server2);
                paytmSDK15 = nativeSDKHelper.paytmSDK;
                if (paytmSDK15 != null) {
                    paytmSDK15.setVerticalAdditionalInfo(str13);
                    Unit unit311111117 = Unit.INSTANCE;
                }
                if (nativeSDKHelper.isBankOffer) {
                    PaytmSDK paytmSDK411111119 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK411111119);
                    paytmSDK411111119.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                        @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                        public final void finishActivity() {
                            NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                        }
                    });
                    PaytmSDK paytmSDK5112 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK5112);
                    paytmSDK5112.startTransactionOrFlow();
                    Unit unit311111118 = Unit.INSTANCE;
                } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                    if (upiResultIntent != null) {
                        intent2 = upiResultIntent;
                        stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
                    } else {
                        intent2 = upiResultIntent;
                        stringExtra5 = str5;
                    }
                    if (intent2 != null) {
                        stringExtra6 = intent2.getStringExtra("seq_no");
                    } else {
                        stringExtra6 = str5;
                    }
                    if (intent2 != null) {
                        stringExtra7 = intent2.getStringExtra("device_id");
                    } else {
                        stringExtra7 = str5;
                    }
                    String stringExtra214 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
                    String stringExtra215 = intent.getStringExtra("upi_bankAccount_details_json");
                    Gson gson8 = new Gson();
                    Object objFromJson8 = gson8.fromJson(stringExtra215, (Class<Object>) BankAccountDetails.BankAccount.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson8, "fromJson(...)");
                    UpiProfileDefaultBank upiProfileDefaultBank8 = new UpiProfileDefaultBank();
                    upiProfileDefaultBank8.setDebitBank((BankAccountDetails.BankAccount) objFromJson8);
                    upiProfileDefaultBank8.setVirtualAddress(stringExtra214);
                    PaytmSDK paytmSDK5113 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK5113);
                    paytmSDK5113.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson8.toJson(upiProfileDefaultBank8), stringExtra8);
                    Unit unit311111119 = Unit.INSTANCE;
                } else {
                    paytmSDK16 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK16 != null) {
                        paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                        Unit unit412 = Unit.INSTANCE;
                    }
                }
                net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
                DirectPaymentBL.getInstance().setPennyDropFlow(false);
                DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
                sDKUtils = SDKUtils.INSTANCE;
                if (sDKUtils.IsOlderPrefCleared()) {
                    sDKUtils.clearSharedPrefOnBackgroundCoroutine();
                    sDKUtils.setOlderPrefCleared();
                }
            }
            z10 = true;
            if (StringsKt.equals(str4, PaymentBankConstants.EXTRA_ALL_SLFD, z10)) {
                booleanExtra9 = true;
            }
            if (booleanExtra9) {
                Object obj6 = gTMHashMap.get(SDKConstants.PG_KEY_ROUTER_BASEURL);
                Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Any");
                gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, obj6);
                str5 = null;
                z11 = false;
            } else {
                if (StringsKt.equals(str4, "O", true)) {
                    if (booleanExtra8) {
                        str5 = null;
                        i10 = 2;
                        z11 = false;
                        if (!StringsKt.equals$default(str4, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, false, 2, null)) {
                        }
                    } else {
                        str5 = null;
                        i10 = 2;
                        z11 = false;
                    }
                    if (StringsKt.equals$default(str4, "", z11, i10, str5)) {
                    }
                } else {
                    str5 = null;
                    z11 = false;
                }
                gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_SECUREGW_BASE_URL));
            }
            boolean booleanExtra112 = intent.getBooleanExtra("isOffusAppInvokeFlow", z11);
            NativeSdkPrefTraceHelper nativeSdkPrefTraceHelper5 = NativeSdkPrefTraceHelper.INSTANCE;
            nativeSdkPrefTraceHelper5.putNativeSDK_GTM_Atrributes("isNewAppInvoke", String.valueOf(nativeSDKHelper.isNewAppInvoke));
            nativeSdkPrefTraceHelper5.putNativeSDK_GTM_Atrributes("isFromAllInOne", String.valueOf(booleanExtra2));
            nativeSdkPrefTraceHelper5.putNativeSDK_GTM_Atrributes("isAOAMerchant", String.valueOf(booleanExtra9));
            nativeSdkPrefTraceHelper5.putNativeSDK_GTM_Atrributes("isOffusAppInvoke", String.valueOf(booleanExtra112));
            nativeSdkPrefTraceHelper5.putNativeSDK_GTM_Atrributes("isLinkPayment", String.valueOf(booleanExtra8));
            nativeSdkPrefTraceHelper5.stopSDK_GTM_Init_Trace(true);
            String strRjljd6i5 = ZQB7k.eszJ2B0a.rjljd6i(jSONObject);
            if (TextUtils.isEmpty(strRjljd6i5)) {
            }
            if (booleanExtra7) {
            }
            DirectPaymentBL.getInstance().setStaticQrFlow(booleanExtra5);
            str7 = stringExtra15;
            if (StringsKt.equals("Shopping_cart", str7, true)) {
                str8 = stringExtra;
                if (booleanExtra) {
                    activity = nativeSDKHelper.activity;
                    Intrinsics.checkNotNull(str6);
                    cJRRechargeCart3 = cJRRechargeCart2;
                    if (!ZQB7k.yxejkub(activity, str6, cJRRechargeCart3, true)) {
                        if (StringsKt.equals("channel", str7, true)) {
                            nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            Unit unit11111114 = Unit.INSTANCE;
                        } else {
                            if (intent.hasExtra("isDeferredCheckoutEnable")) {
                                booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                            } else {
                                booleanExtra3 = false;
                            }
                            if (GTMLoader.pGHyP().ygu2r()) {
                                str10 = str3;
                                stringExtra3 = intent.getStringExtra(str10);
                                str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                z13 = true;
                                if (StringsKt.equals(str9, stringExtra3, true)) {
                                    nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                    UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                    if (requestClient != null) {
                                        PaytmSDK paytmSDK211115 = nativeSDKHelper.paytmSDK;
                                        Intrinsics.checkNotNull(paytmSDK211115);
                                        paytmSDK211115.setRequestClient(requestClient);
                                        UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                    }
                                    Unit unit11111115 = Unit.INSTANCE;
                                }
                                str11 = str10;
                                str14 = str9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                            } else {
                                str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                str10 = str3;
                                z13 = true;
                            }
                            if (booleanExtra3) {
                                paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                                if (requestClient != null) {
                                    Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                    paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                                }
                                Unit unit11111116 = Unit.INSTANCE;
                                str11 = str10;
                                str14 = str9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                            } else {
                                if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                    Activity activity116 = nativeSDKHelper.activity;
                                    Intrinsics.checkNotNull(str8);
                                    Double dValueOf113 = Double.valueOf(str8);
                                    Intrinsics.checkNotNullExpressionValue(dValueOf113, "valueOf(...)");
                                    str12 = str9;
                                    str22 = str22;
                                    str = str;
                                    str2 = str2;
                                    str23 = str23;
                                    booleanExtra9 = booleanExtra9;
                                    str11 = str10;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                    str5 = str5;
                                    booleanExtra5 = booleanExtra5;
                                    PaytmSDK paytmSDK211116 = new PaytmSDK(activity116, stringExtra14, true, dValueOf113.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                    nativeSDKHelper.paytmSDK = paytmSDK211116;
                                    paytmSDK211116.setIsAppInvoke(z13);
                                    Unit unit11111117 = Unit.INSTANCE;
                                } else {
                                    str5 = str5;
                                    str11 = str10;
                                    str12 = str9;
                                    booleanExtra5 = booleanExtra5;
                                    str22 = str22;
                                    str = str;
                                    str2 = str2;
                                    str23 = str23;
                                    booleanExtra9 = booleanExtra9;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                    z15 = z13;
                                    if (booleanExtra8) {
                                        PaytmSDK paytmSDK211117 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                        nativeSDKHelper = nativeSDKHelper;
                                        nativeSDKHelper.paytmSDK = paytmSDK211117;
                                        paytmSDK211117.setIsAppInvoke(z15);
                                        Unit unit11111118 = Unit.INSTANCE;
                                    } else {
                                        Activity activity117 = nativeSDKHelper.activity;
                                        String string13 = jSONObject3.toString();
                                        Intrinsics.checkNotNull(str8);
                                        Double dValueOf114 = Double.valueOf(str8);
                                        Intrinsics.checkNotNullExpressionValue(dValueOf114, "valueOf(...)");
                                        double dDoubleValue12 = dValueOf114.doubleValue();
                                        String stringExtra118 = intent.getStringExtra("mid");
                                        String str2117 = nativeSDKHelper.orderId;
                                        String str2118 = nativeSDKHelper.mVerticalName;
                                        if (p480pl.MY3jR.mTWLV()) {
                                            server = Server.STAGING;
                                        } else {
                                            server = Server.PRODUCTION;
                                        }
                                        Server server14 = server;
                                        str4 = str4;
                                        z12 = z12;
                                        str20 = str20;
                                        booleanExtra7 = booleanExtra7;
                                        str14 = str12;
                                        PaytmSDK paytmSDK211118 = new PaytmSDK(booleanExtra7, activity117, string13, this, dDoubleValue12, stringExtra118, str2117, "Paytm", str2118, 0, server14, nativeSDKHelper.mLangCode);
                                        nativeSDKHelper = this;
                                        nativeSDKHelper.paytmSDK = paytmSDK211118;
                                        Unit unit11111119 = Unit.INSTANCE;
                                    }
                                }
                                str4 = str4;
                                z12 = z12;
                                str20 = str20;
                                booleanExtra7 = booleanExtra7;
                                str14 = str12;
                            }
                        }
                    } else if (StringsKt.equals("channel", str7, true)) {
                        nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                        Unit unit111111110 = Unit.INSTANCE;
                    } else {
                        if (intent.hasExtra("isDeferredCheckoutEnable")) {
                            booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                        } else {
                            booleanExtra3 = false;
                        }
                        if (GTMLoader.pGHyP().ygu2r()) {
                            str10 = str3;
                            stringExtra3 = intent.getStringExtra(str10);
                            str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                            z13 = true;
                            if (StringsKt.equals(str9, stringExtra3, true)) {
                                nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                if (requestClient != null) {
                                    PaytmSDK paytmSDK211119 = nativeSDKHelper.paytmSDK;
                                    Intrinsics.checkNotNull(paytmSDK211119);
                                    paytmSDK211119.setRequestClient(requestClient);
                                    UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                }
                                Unit unit111111111 = Unit.INSTANCE;
                            }
                            str11 = str10;
                            str14 = str9;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                        } else {
                            str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                            str10 = str3;
                            z13 = true;
                        }
                        if (booleanExtra3) {
                            paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                            if (requestClient != null) {
                                Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                            }
                            Unit unit111111112 = Unit.INSTANCE;
                            str11 = str10;
                            str14 = str9;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                        } else {
                            if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                Activity activity118 = nativeSDKHelper.activity;
                                Intrinsics.checkNotNull(str8);
                                Double dValueOf115 = Double.valueOf(str8);
                                Intrinsics.checkNotNullExpressionValue(dValueOf115, "valueOf(...)");
                                str12 = str9;
                                str22 = str22;
                                str = str;
                                str2 = str2;
                                str23 = str23;
                                booleanExtra9 = booleanExtra9;
                                str11 = str10;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                                str5 = str5;
                                booleanExtra5 = booleanExtra5;
                                PaytmSDK paytmSDK2111110 = new PaytmSDK(activity118, stringExtra14, true, dValueOf115.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                nativeSDKHelper.paytmSDK = paytmSDK2111110;
                                paytmSDK2111110.setIsAppInvoke(z13);
                                Unit unit111111113 = Unit.INSTANCE;
                            } else {
                                str5 = str5;
                                str11 = str10;
                                str12 = str9;
                                booleanExtra5 = booleanExtra5;
                                str22 = str22;
                                str = str;
                                str2 = str2;
                                str23 = str23;
                                booleanExtra9 = booleanExtra9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                                z15 = z13;
                                if (booleanExtra8) {
                                    PaytmSDK paytmSDK2111111 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                    nativeSDKHelper = nativeSDKHelper;
                                    nativeSDKHelper.paytmSDK = paytmSDK2111111;
                                    paytmSDK2111111.setIsAppInvoke(z15);
                                    Unit unit111111114 = Unit.INSTANCE;
                                } else {
                                    Activity activity119 = nativeSDKHelper.activity;
                                    String string14 = jSONObject3.toString();
                                    Intrinsics.checkNotNull(str8);
                                    Double dValueOf116 = Double.valueOf(str8);
                                    Intrinsics.checkNotNullExpressionValue(dValueOf116, "valueOf(...)");
                                    double dDoubleValue13 = dValueOf116.doubleValue();
                                    String stringExtra119 = intent.getStringExtra("mid");
                                    String str2119 = nativeSDKHelper.orderId;
                                    String str21110 = nativeSDKHelper.mVerticalName;
                                    if (p480pl.MY3jR.mTWLV()) {
                                        server = Server.STAGING;
                                    } else {
                                        server = Server.PRODUCTION;
                                    }
                                    Server server15 = server;
                                    str4 = str4;
                                    z12 = z12;
                                    str20 = str20;
                                    booleanExtra7 = booleanExtra7;
                                    str14 = str12;
                                    PaytmSDK paytmSDK2111112 = new PaytmSDK(booleanExtra7, activity119, string14, this, dDoubleValue13, stringExtra119, str2119, "Paytm", str21110, 0, server15, nativeSDKHelper.mLangCode);
                                    nativeSDKHelper = this;
                                    nativeSDKHelper.paytmSDK = paytmSDK2111112;
                                    Unit unit111111115 = Unit.INSTANCE;
                                }
                            }
                            str4 = str4;
                            z12 = z12;
                            str20 = str20;
                            booleanExtra7 = booleanExtra7;
                            str14 = str12;
                        }
                    }
                } else if (StringsKt.equals("channel", str7, true)) {
                    nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                    Unit unit111111116 = Unit.INSTANCE;
                } else {
                    if (intent.hasExtra("isDeferredCheckoutEnable")) {
                        booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                    } else {
                        booleanExtra3 = false;
                    }
                    if (GTMLoader.pGHyP().ygu2r()) {
                        str10 = str3;
                        stringExtra3 = intent.getStringExtra(str10);
                        str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                        z13 = true;
                        if (StringsKt.equals(str9, stringExtra3, true)) {
                            nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                            if (requestClient != null) {
                                PaytmSDK paytmSDK2111113 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK2111113);
                                paytmSDK2111113.setRequestClient(requestClient);
                                UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                            }
                            Unit unit111111117 = Unit.INSTANCE;
                        }
                        str11 = str10;
                        str14 = str9;
                        z14 = booleanExtra2;
                        str13 = stringExtra16;
                    } else {
                        str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                        str10 = str3;
                        z13 = true;
                    }
                    if (booleanExtra3) {
                        paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                        nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                        if (requestClient != null) {
                            Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                            paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                        }
                        Unit unit111111118 = Unit.INSTANCE;
                        str11 = str10;
                        str14 = str9;
                        z14 = booleanExtra2;
                        str13 = stringExtra16;
                    } else {
                        if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                            Activity activity1110 = nativeSDKHelper.activity;
                            Intrinsics.checkNotNull(str8);
                            Double dValueOf117 = Double.valueOf(str8);
                            Intrinsics.checkNotNullExpressionValue(dValueOf117, "valueOf(...)");
                            str12 = str9;
                            str22 = str22;
                            str = str;
                            str2 = str2;
                            str23 = str23;
                            booleanExtra9 = booleanExtra9;
                            str11 = str10;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                            str5 = str5;
                            booleanExtra5 = booleanExtra5;
                            PaytmSDK paytmSDK2111114 = new PaytmSDK(activity1110, stringExtra14, true, dValueOf117.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                            nativeSDKHelper.paytmSDK = paytmSDK2111114;
                            paytmSDK2111114.setIsAppInvoke(z13);
                            Unit unit111111119 = Unit.INSTANCE;
                        } else {
                            str5 = str5;
                            str11 = str10;
                            str12 = str9;
                            booleanExtra5 = booleanExtra5;
                            str22 = str22;
                            str = str;
                            str2 = str2;
                            str23 = str23;
                            booleanExtra9 = booleanExtra9;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                            z15 = z13;
                            if (booleanExtra8) {
                                PaytmSDK paytmSDK2111115 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                nativeSDKHelper = nativeSDKHelper;
                                nativeSDKHelper.paytmSDK = paytmSDK2111115;
                                paytmSDK2111115.setIsAppInvoke(z15);
                                Unit unit1111111110 = Unit.INSTANCE;
                            } else {
                                Activity activity1111 = nativeSDKHelper.activity;
                                String string15 = jSONObject3.toString();
                                Intrinsics.checkNotNull(str8);
                                Double dValueOf118 = Double.valueOf(str8);
                                Intrinsics.checkNotNullExpressionValue(dValueOf118, "valueOf(...)");
                                double dDoubleValue14 = dValueOf118.doubleValue();
                                String stringExtra1110 = intent.getStringExtra("mid");
                                String str21111 = nativeSDKHelper.orderId;
                                String str21112 = nativeSDKHelper.mVerticalName;
                                if (p480pl.MY3jR.mTWLV()) {
                                    server = Server.STAGING;
                                } else {
                                    server = Server.PRODUCTION;
                                }
                                Server server16 = server;
                                str4 = str4;
                                z12 = z12;
                                str20 = str20;
                                booleanExtra7 = booleanExtra7;
                                str14 = str12;
                                PaytmSDK paytmSDK2111116 = new PaytmSDK(booleanExtra7, activity1111, string15, this, dDoubleValue14, stringExtra1110, str21111, "Paytm", str21112, 0, server16, nativeSDKHelper.mLangCode);
                                nativeSDKHelper = this;
                                nativeSDKHelper.paytmSDK = paytmSDK2111116;
                                Unit unit1111111111 = Unit.INSTANCE;
                            }
                        }
                        str4 = str4;
                        z12 = z12;
                        str20 = str20;
                        booleanExtra7 = booleanExtra7;
                        str14 = str12;
                    }
                }
                if (subventionProvider != 0) {
                    paytmSDK20.setSubventionProvider(subventionProvider);
                    Unit unit111111120 = Unit.INSTANCE;
                }
                stringExtra4 = intent.getStringExtra("appInvokeFrom");
                paytmSDK = nativeSDKHelper.paytmSDK;
                if (paytmSDK != null) {
                    paytmSDK.setAppInvokeFrom(stringExtra4);
                    Unit unit2111111110 = Unit.INSTANCE;
                }
                paytmSDK2 = nativeSDKHelper.paytmSDK;
                if (paytmSDK2 != null) {
                    paytmSDK2.setIsBankOfferNew(isBankOfferNew);
                    Unit unit2111111111 = Unit.INSTANCE;
                }
                if (reviewViewListener != null) {
                    paytmSDK19.setCommonReviewViewListener(reviewViewListener);
                    Unit unit2111111112 = Unit.INSTANCE;
                }
                paytmSDK3 = nativeSDKHelper.paytmSDK;
                if (paytmSDK3 != null) {
                    paytmSDK3.setIsAOAMerchant(booleanExtra9);
                    Unit unit2111111113 = Unit.INSTANCE;
                }
                paytmSDK4 = nativeSDKHelper.paytmSDK;
                if (paytmSDK4 != null) {
                    paytmSDK4.setMerchantType(str4);
                    Unit unit2111111114 = Unit.INSTANCE;
                }
                paytmSDK5 = nativeSDKHelper.paytmSDK;
                if (paytmSDK5 != null) {
                    paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
                    Unit unit2111111115 = Unit.INSTANCE;
                }
                paytmSDK6 = nativeSDKHelper.paytmSDK;
                if (paytmSDK6 != null) {
                    z16 = false;
                    paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
                    Unit unit2111111116 = Unit.INSTANCE;
                } else {
                    z16 = false;
                }
                paytmSDK7 = nativeSDKHelper.paytmSDK;
                if (paytmSDK7 != null) {
                    paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
                    Unit unit2111111117 = Unit.INSTANCE;
                }
                str15 = str20;
                if (intent.hasExtra(str15)) {
                    paytmSDK18.setPromoContext(intent.getStringExtra(str15));
                    Unit unit2111111118 = Unit.INSTANCE;
                }
                nativeSDKInteractor = new NativeSDKInteractor();
                z17 = z12;
                upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
                upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
                paytmSDK8 = nativeSDKHelper.paytmSDK;
                if (paytmSDK8 != null) {
                    paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
                    Unit unit2111111119 = Unit.INSTANCE;
                }
                NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
                LastUpiTxnHelper lastUpiTxnHelper9 = LastUpiTxnHelper.INSTANCE;
                QLaNltKD.MY3jR mY3jR9 = QLaNltKD.eszJ2B0a;
                Context applicationContext9 = nativeSDKHelper.activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext9, "getApplicationContext(...)");
                lastUpiTxnHelper9.setPrefWrapperMT(mY3jR9.aXYSYCVY(applicationContext9));
                paytmSDK9 = nativeSDKHelper.paytmSDK;
                if (paytmSDK9 != null) {
                    paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
                    Unit unit3111111110 = Unit.INSTANCE;
                }
                paytmSDK10 = nativeSDKHelper.paytmSDK;
                if (paytmSDK10 != null) {
                    paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
                    Unit unit3111111111 = Unit.INSTANCE;
                }
                PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
                UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
                paytmSDK11 = nativeSDKHelper.paytmSDK;
                if (paytmSDK11 != null) {
                    paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
                    Unit unit3111111112 = Unit.INSTANCE;
                }
                serializableExtra = intent.getSerializableExtra("extraParams");
                if (serializableExtra != null) {
                    PaytmSDK paytmSDK311111119 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK311111119);
                    paytmSDK311111119.setExtraParamsFromSdk((HashMap) serializableExtra);
                    Unit unit3111111113 = Unit.INSTANCE;
                }
                PaytmSDK paytmSDK3111111110 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111110);
                paytmSDK3111111110.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
                PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
                strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
                if (TextUtils.isEmpty(strFk0tr)) {
                    strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
                }
                String str38 = strFk0tr;
                boolean booleanExtra113 = intent.getBooleanExtra("native_plus_enabled", false);
                PaytmSDK paytmSDK3111111111 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111111);
                paytmSDK3111111111.setNativePlusEnabled(booleanExtra113);
                PaytmSDK paytmSDK3111111112 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111112);
                z18 = z14;
                paytmSDK3111111112.setIsFromAllInOneSDK(z18);
                str16 = str22;
                if (str16 != null) {
                    PaytmSDK paytmSDK3111111113 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK3111111113);
                    paytmSDK3111111113.setCheckoutProduct(str16);
                }
                if (z18) {
                    PaytmSDK paytmSDK3111111114 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK3111111114);
                    paytmSDK3111111114.setAioSDKVersion(str19);
                }
                str17 = str23;
                if (str17 != null) {
                    PaytmSDK paytmSDK3111111115 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK3111111115);
                    paytmSDK3111111115.setCustomUISDKVersion(str17);
                }
                str18 = str;
                if (str18 != null) {
                    PaytmSDK paytmSDK3111111116 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK3111111116);
                    paytmSDK3111111116.setAppInvokeUrl(str18);
                }
                if (booleanExtra8) {
                    PaytmSDK paytmSDK3111111117 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK3111111117);
                    paytmSDK3111111117.setTransparentAppInvoke(false);
                } else {
                    PaytmSDK paytmSDK3111111118 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK3111111118);
                    paytmSDK3111111118.setTransparentAppInvoke(false);
                }
                PaytmSDK paytmSDK4111111110 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK4111111110);
                paytmSDK4111111110.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
                PaytmSDK paytmSDK4111111111 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK4111111111);
                paytmSDK4111111111.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
                PaytmSDK paytmSDK4111111112 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK4111111112);
                paytmSDK4111111112.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str38, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
                PaytmSDK paytmSDK4111111113 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK4111111113);
                paytmSDK4111111113.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str38);
                PaytmSDK paytmSDK4111111114 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK4111111114);
                paytmSDK4111111114.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
                paytmSDK12 = nativeSDKHelper.paytmSDK;
                if (paytmSDK12 != null) {
                    paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
                    Unit unit3111111114 = Unit.INSTANCE;
                }
                paytmSDK13 = nativeSDKHelper.paytmSDK;
                if (paytmSDK13 != null) {
                    paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
                    Unit unit3111111115 = Unit.INSTANCE;
                }
                C6.AAnYcst aAnYcstAXYSYCVY9 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
                PaytmSDK paytmSDK4111111115 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK4111111115);
                paytmSDK4111111115.setEnablePaytmAssist(aAnYcstAXYSYCVY9.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
                if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
                    if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                        paytmSDK17 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK17);
                        activity2 = nativeSDKHelper.activity;
                        i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
                    } else {
                        paytmSDK17 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK17);
                        activity2 = nativeSDKHelper.activity;
                        i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
                    }
                    paytmSDK17.setHeaderLabelText(activity2.getString(i11));
                }
                PaytmSDK paytmSDK4111111116 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK4111111116);
                paytmSDK4111111116.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
                    @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
                    public final void finishActivity() {
                        NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
                    }
                });
                PaytmSDK paytmSDK4111111117 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK4111111117);
                paytmSDK4111111117.setIsRetryTransaction(isRetryFlow);
                PaytmSDK paytmSDK4111111118 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK4111111118);
                paytmSDK4111111118.setRetryErrorMsg(errorMsg);
                if (booleanExtra7) {
                }
                paytmSDK14 = nativeSDKHelper.paytmSDK;
                if (paytmSDK14 != null) {
                    paytmSDK14.setIsOffus(z19, z17);
                    Unit unit3111111116 = Unit.INSTANCE;
                }
                if (p480pl.MY3jR.mTWLV()) {
                    server2 = Server.STAGING;
                } else {
                    server2 = Server.PRODUCTION;
                }
                PaytmSDK.setServer(server2);
                paytmSDK15 = nativeSDKHelper.paytmSDK;
                if (paytmSDK15 != null) {
                    paytmSDK15.setVerticalAdditionalInfo(str13);
                    Unit unit3111111117 = Unit.INSTANCE;
                }
                if (nativeSDKHelper.isBankOffer) {
                    PaytmSDK paytmSDK4111111119 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK4111111119);
                    paytmSDK4111111119.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                        @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                        public final void finishActivity() {
                            NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                        }
                    });
                    PaytmSDK paytmSDK5114 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK5114);
                    paytmSDK5114.startTransactionOrFlow();
                    Unit unit3111111118 = Unit.INSTANCE;
                } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                    if (upiResultIntent != null) {
                        intent2 = upiResultIntent;
                        stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
                    } else {
                        intent2 = upiResultIntent;
                        stringExtra5 = str5;
                    }
                    if (intent2 != null) {
                        stringExtra6 = intent2.getStringExtra("seq_no");
                    } else {
                        stringExtra6 = str5;
                    }
                    if (intent2 != null) {
                        stringExtra7 = intent2.getStringExtra("device_id");
                    } else {
                        stringExtra7 = str5;
                    }
                    String stringExtra216 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
                    String stringExtra217 = intent.getStringExtra("upi_bankAccount_details_json");
                    Gson gson9 = new Gson();
                    Object objFromJson9 = gson9.fromJson(stringExtra217, (Class<Object>) BankAccountDetails.BankAccount.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson9, "fromJson(...)");
                    UpiProfileDefaultBank upiProfileDefaultBank9 = new UpiProfileDefaultBank();
                    upiProfileDefaultBank9.setDebitBank((BankAccountDetails.BankAccount) objFromJson9);
                    upiProfileDefaultBank9.setVirtualAddress(stringExtra216);
                    PaytmSDK paytmSDK5115 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK5115);
                    paytmSDK5115.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson9.toJson(upiProfileDefaultBank9), stringExtra8);
                    Unit unit3111111119 = Unit.INSTANCE;
                } else {
                    paytmSDK16 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK16 != null) {
                        paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                        Unit unit413 = Unit.INSTANCE;
                    }
                }
                net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
                DirectPaymentBL.getInstance().setPennyDropFlow(false);
                DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
                sDKUtils = SDKUtils.INSTANCE;
                if (sDKUtils.IsOlderPrefCleared()) {
                    sDKUtils.clearSharedPrefOnBackgroundCoroutine();
                    sDKUtils.setOlderPrefCleared();
                }
            }
            PaytmSDK paytmSDKForDeferredCheckout6 = nativeSDKHelper.getPaytmSDKForDeferredCheckout(stringExtra, str21);
            nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout6;
            Intrinsics.checkNotNull(paytmSDKForDeferredCheckout6);
            paytmSDKForDeferredCheckout6.setRequestClient(p594te.MY3jR.ivfTYNl());
            PaytmSDK paytmSDK5116 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK5116);
            paytmSDK5116.setSubventionProvider(p594te.MY3jR.mTWLV());
            PaytmSDK paytmSDK5117 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK5117);
            paytmSDK5117.setTotalCashBackAmount(intent.getDoubleExtra("Cashback", 0.0d));
            Unit unit414 = Unit.INSTANCE;
            str14 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
            str11 = str3;
            z14 = booleanExtra2;
            str13 = stringExtra16;
            if (subventionProvider != 0) {
                paytmSDK20.setSubventionProvider(subventionProvider);
                Unit unit111111121 = Unit.INSTANCE;
            }
            stringExtra4 = intent.getStringExtra("appInvokeFrom");
            paytmSDK = nativeSDKHelper.paytmSDK;
            if (paytmSDK != null) {
                paytmSDK.setAppInvokeFrom(stringExtra4);
                Unit unit21111111110 = Unit.INSTANCE;
            }
            paytmSDK2 = nativeSDKHelper.paytmSDK;
            if (paytmSDK2 != null) {
                paytmSDK2.setIsBankOfferNew(isBankOfferNew);
                Unit unit21111111111 = Unit.INSTANCE;
            }
            if (reviewViewListener != null) {
                paytmSDK19.setCommonReviewViewListener(reviewViewListener);
                Unit unit21111111112 = Unit.INSTANCE;
            }
            paytmSDK3 = nativeSDKHelper.paytmSDK;
            if (paytmSDK3 != null) {
                paytmSDK3.setIsAOAMerchant(booleanExtra9);
                Unit unit21111111113 = Unit.INSTANCE;
            }
            paytmSDK4 = nativeSDKHelper.paytmSDK;
            if (paytmSDK4 != null) {
                paytmSDK4.setMerchantType(str4);
                Unit unit21111111114 = Unit.INSTANCE;
            }
            paytmSDK5 = nativeSDKHelper.paytmSDK;
            if (paytmSDK5 != null) {
                paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
                Unit unit21111111115 = Unit.INSTANCE;
            }
            paytmSDK6 = nativeSDKHelper.paytmSDK;
            if (paytmSDK6 != null) {
                z16 = false;
                paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
                Unit unit21111111116 = Unit.INSTANCE;
            } else {
                z16 = false;
            }
            paytmSDK7 = nativeSDKHelper.paytmSDK;
            if (paytmSDK7 != null) {
                paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
                Unit unit21111111117 = Unit.INSTANCE;
            }
            str15 = str20;
            if (intent.hasExtra(str15)) {
                paytmSDK18.setPromoContext(intent.getStringExtra(str15));
                Unit unit21111111118 = Unit.INSTANCE;
            }
            nativeSDKInteractor = new NativeSDKInteractor();
            z17 = z12;
            upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
            upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
            paytmSDK8 = nativeSDKHelper.paytmSDK;
            if (paytmSDK8 != null) {
                paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
                Unit unit21111111119 = Unit.INSTANCE;
            }
            NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
            LastUpiTxnHelper lastUpiTxnHelper10 = LastUpiTxnHelper.INSTANCE;
            QLaNltKD.MY3jR mY3jR10 = QLaNltKD.eszJ2B0a;
            Context applicationContext10 = nativeSDKHelper.activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext10, "getApplicationContext(...)");
            lastUpiTxnHelper10.setPrefWrapperMT(mY3jR10.aXYSYCVY(applicationContext10));
            paytmSDK9 = nativeSDKHelper.paytmSDK;
            if (paytmSDK9 != null) {
                paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
                Unit unit31111111110 = Unit.INSTANCE;
            }
            paytmSDK10 = nativeSDKHelper.paytmSDK;
            if (paytmSDK10 != null) {
                paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
                Unit unit31111111111 = Unit.INSTANCE;
            }
            PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
            UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
            paytmSDK11 = nativeSDKHelper.paytmSDK;
            if (paytmSDK11 != null) {
                paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
                Unit unit31111111112 = Unit.INSTANCE;
            }
            serializableExtra = intent.getSerializableExtra("extraParams");
            if (serializableExtra != null) {
                PaytmSDK paytmSDK3111111119 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111119);
                paytmSDK3111111119.setExtraParamsFromSdk((HashMap) serializableExtra);
                Unit unit31111111113 = Unit.INSTANCE;
            }
            PaytmSDK paytmSDK31111111110 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK31111111110);
            paytmSDK31111111110.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
            PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
            strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
            if (TextUtils.isEmpty(strFk0tr)) {
                strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
            }
            String str39 = strFk0tr;
            boolean booleanExtra114 = intent.getBooleanExtra("native_plus_enabled", false);
            PaytmSDK paytmSDK31111111111 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK31111111111);
            paytmSDK31111111111.setNativePlusEnabled(booleanExtra114);
            PaytmSDK paytmSDK31111111112 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK31111111112);
            z18 = z14;
            paytmSDK31111111112.setIsFromAllInOneSDK(z18);
            str16 = str22;
            if (str16 != null) {
                PaytmSDK paytmSDK31111111113 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK31111111113);
                paytmSDK31111111113.setCheckoutProduct(str16);
            }
            if (z18) {
                PaytmSDK paytmSDK31111111114 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK31111111114);
                paytmSDK31111111114.setAioSDKVersion(str19);
            }
            str17 = str23;
            if (str17 != null) {
                PaytmSDK paytmSDK31111111115 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK31111111115);
                paytmSDK31111111115.setCustomUISDKVersion(str17);
            }
            str18 = str;
            if (str18 != null) {
                PaytmSDK paytmSDK31111111116 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK31111111116);
                paytmSDK31111111116.setAppInvokeUrl(str18);
            }
            if (booleanExtra8) {
                PaytmSDK paytmSDK31111111117 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK31111111117);
                paytmSDK31111111117.setTransparentAppInvoke(false);
            } else {
                PaytmSDK paytmSDK31111111118 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK31111111118);
                paytmSDK31111111118.setTransparentAppInvoke(false);
            }
            PaytmSDK paytmSDK41111111110 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111110);
            paytmSDK41111111110.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
            PaytmSDK paytmSDK41111111111 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111111);
            paytmSDK41111111111.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
            PaytmSDK paytmSDK41111111112 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111112);
            paytmSDK41111111112.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str39, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
            PaytmSDK paytmSDK41111111113 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111113);
            paytmSDK41111111113.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str39);
            PaytmSDK paytmSDK41111111114 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111114);
            paytmSDK41111111114.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
            paytmSDK12 = nativeSDKHelper.paytmSDK;
            if (paytmSDK12 != null) {
                paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
                Unit unit31111111114 = Unit.INSTANCE;
            }
            paytmSDK13 = nativeSDKHelper.paytmSDK;
            if (paytmSDK13 != null) {
                paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
                Unit unit31111111115 = Unit.INSTANCE;
            }
            C6.AAnYcst aAnYcstAXYSYCVY10 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
            PaytmSDK paytmSDK41111111115 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111115);
            paytmSDK41111111115.setEnablePaytmAssist(aAnYcstAXYSYCVY10.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
            if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
                if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                    paytmSDK17 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK17);
                    activity2 = nativeSDKHelper.activity;
                    i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
                } else {
                    paytmSDK17 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK17);
                    activity2 = nativeSDKHelper.activity;
                    i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
                }
                paytmSDK17.setHeaderLabelText(activity2.getString(i11));
            }
            PaytmSDK paytmSDK41111111116 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111116);
            paytmSDK41111111116.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
                @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
                public final void finishActivity() {
                    NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
                }
            });
            PaytmSDK paytmSDK41111111117 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111117);
            paytmSDK41111111117.setIsRetryTransaction(isRetryFlow);
            PaytmSDK paytmSDK41111111118 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111118);
            paytmSDK41111111118.setRetryErrorMsg(errorMsg);
            if (booleanExtra7) {
            }
            paytmSDK14 = nativeSDKHelper.paytmSDK;
            if (paytmSDK14 != null) {
                paytmSDK14.setIsOffus(z19, z17);
                Unit unit31111111116 = Unit.INSTANCE;
            }
            if (p480pl.MY3jR.mTWLV()) {
                server2 = Server.STAGING;
            } else {
                server2 = Server.PRODUCTION;
            }
            PaytmSDK.setServer(server2);
            paytmSDK15 = nativeSDKHelper.paytmSDK;
            if (paytmSDK15 != null) {
                paytmSDK15.setVerticalAdditionalInfo(str13);
                Unit unit31111111117 = Unit.INSTANCE;
            }
            if (nativeSDKHelper.isBankOffer) {
                PaytmSDK paytmSDK41111111119 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK41111111119);
                paytmSDK41111111119.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                    @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                    public final void finishActivity() {
                        NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                    }
                });
                PaytmSDK paytmSDK5118 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK5118);
                paytmSDK5118.startTransactionOrFlow();
                Unit unit31111111118 = Unit.INSTANCE;
            } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                if (upiResultIntent != null) {
                    intent2 = upiResultIntent;
                    stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
                } else {
                    intent2 = upiResultIntent;
                    stringExtra5 = str5;
                }
                if (intent2 != null) {
                    stringExtra6 = intent2.getStringExtra("seq_no");
                } else {
                    stringExtra6 = str5;
                }
                if (intent2 != null) {
                    stringExtra7 = intent2.getStringExtra("device_id");
                } else {
                    stringExtra7 = str5;
                }
                String stringExtra218 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
                String stringExtra219 = intent.getStringExtra("upi_bankAccount_details_json");
                Gson gson10 = new Gson();
                Object objFromJson10 = gson10.fromJson(stringExtra219, (Class<Object>) BankAccountDetails.BankAccount.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson10, "fromJson(...)");
                UpiProfileDefaultBank upiProfileDefaultBank10 = new UpiProfileDefaultBank();
                upiProfileDefaultBank10.setDebitBank((BankAccountDetails.BankAccount) objFromJson10);
                upiProfileDefaultBank10.setVirtualAddress(stringExtra218);
                PaytmSDK paytmSDK5119 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK5119);
                paytmSDK5119.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson10.toJson(upiProfileDefaultBank10), stringExtra8);
                Unit unit31111111119 = Unit.INSTANCE;
            } else {
                paytmSDK16 = nativeSDKHelper.paytmSDK;
                if (paytmSDK16 != null) {
                    paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                    Unit unit415 = Unit.INSTANCE;
                }
            }
            net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
            DirectPaymentBL.getInstance().setPennyDropFlow(false);
            DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
            sDKUtils = SDKUtils.INSTANCE;
            if (sDKUtils.IsOlderPrefCleared()) {
                sDKUtils.clearSharedPrefOnBackgroundCoroutine();
                sDKUtils.setOlderPrefCleared();
            }
        }
        stringExtra16 = stringExtra16;
        stringExtra15 = stringExtra15;
        str3 = "From";
        cJRRechargeCart2 = cJRRechargeCart;
        str4 = strValueOf;
        DirectPaymentBL.getInstance().setGTMStringValues(gTMHashMap);
        booleanExtra = intent.getBooleanExtra(p497q7.SFMiYa.EXTRA_INTENT_STARTED_FROM_RECHARGE, false);
        booleanExtra2 = intent.getBooleanExtra(SDKConstants.IS_FROM_AIO, false);
        String strKHUok5hr3 = GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_ROUTER_CHECK_REGEX, "^[0-9]*$");
        if (!GTMLoader.pGHyP().mK94T(SDKConstants.PG_KEY_ROUTER_CHECK_REGEX_ENABLED, false)) {
            z10 = true;
            if (StringsKt.equals(str4, PaymentBankConstants.EXTRA_ALL_SLFD, z10)) {
            }
            if (booleanExtra9) {
                Object obj7 = gTMHashMap.get(SDKConstants.PG_KEY_ROUTER_BASEURL);
                Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Any");
                gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, obj7);
                str5 = null;
                z11 = false;
            } else {
                if (StringsKt.equals(str4, "O", true)) {
                    if (booleanExtra8) {
                        str5 = null;
                        i10 = 2;
                        z11 = false;
                        if (!StringsKt.equals$default(str4, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, false, 2, null)) {
                        }
                    } else {
                        str5 = null;
                        i10 = 2;
                        z11 = false;
                    }
                    if (StringsKt.equals$default(str4, "", z11, i10, str5)) {
                    }
                } else {
                    str5 = null;
                    z11 = false;
                }
                gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_SECUREGW_BASE_URL));
            }
            boolean booleanExtra115 = intent.getBooleanExtra("isOffusAppInvokeFlow", z11);
            NativeSdkPrefTraceHelper nativeSdkPrefTraceHelper6 = NativeSdkPrefTraceHelper.INSTANCE;
            nativeSdkPrefTraceHelper6.putNativeSDK_GTM_Atrributes("isNewAppInvoke", String.valueOf(nativeSDKHelper.isNewAppInvoke));
            nativeSdkPrefTraceHelper6.putNativeSDK_GTM_Atrributes("isFromAllInOne", String.valueOf(booleanExtra2));
            nativeSdkPrefTraceHelper6.putNativeSDK_GTM_Atrributes("isAOAMerchant", String.valueOf(booleanExtra9));
            nativeSdkPrefTraceHelper6.putNativeSDK_GTM_Atrributes("isOffusAppInvoke", String.valueOf(booleanExtra115));
            nativeSdkPrefTraceHelper6.putNativeSDK_GTM_Atrributes("isLinkPayment", String.valueOf(booleanExtra8));
            nativeSdkPrefTraceHelper6.stopSDK_GTM_Init_Trace(true);
            String strRjljd6i6 = ZQB7k.eszJ2B0a.rjljd6i(jSONObject);
            if (TextUtils.isEmpty(strRjljd6i6)) {
            }
            if (booleanExtra7) {
            }
            DirectPaymentBL.getInstance().setStaticQrFlow(booleanExtra5);
            str7 = stringExtra15;
            if (StringsKt.equals("Shopping_cart", str7, true)) {
                str8 = stringExtra;
                if (booleanExtra) {
                    activity = nativeSDKHelper.activity;
                    Intrinsics.checkNotNull(str6);
                    cJRRechargeCart3 = cJRRechargeCart2;
                    if (!ZQB7k.yxejkub(activity, str6, cJRRechargeCart3, true)) {
                        if (StringsKt.equals("channel", str7, true)) {
                            nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            Unit unit1111111112 = Unit.INSTANCE;
                        } else {
                            if (intent.hasExtra("isDeferredCheckoutEnable")) {
                                booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                            } else {
                                booleanExtra3 = false;
                            }
                            if (GTMLoader.pGHyP().ygu2r()) {
                                str10 = str3;
                                stringExtra3 = intent.getStringExtra(str10);
                                str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                z13 = true;
                                if (StringsKt.equals(str9, stringExtra3, true)) {
                                    nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                    UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                    if (requestClient != null) {
                                        PaytmSDK paytmSDK2111117 = nativeSDKHelper.paytmSDK;
                                        Intrinsics.checkNotNull(paytmSDK2111117);
                                        paytmSDK2111117.setRequestClient(requestClient);
                                        UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                    }
                                    Unit unit1111111113 = Unit.INSTANCE;
                                }
                                str11 = str10;
                                str14 = str9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                            } else {
                                str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                                str10 = str3;
                                z13 = true;
                            }
                            if (booleanExtra3) {
                                paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                                if (requestClient != null) {
                                    Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                    paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                                }
                                Unit unit1111111114 = Unit.INSTANCE;
                                str11 = str10;
                                str14 = str9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                            } else {
                                if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                    Activity activity1112 = nativeSDKHelper.activity;
                                    Intrinsics.checkNotNull(str8);
                                    Double dValueOf119 = Double.valueOf(str8);
                                    Intrinsics.checkNotNullExpressionValue(dValueOf119, "valueOf(...)");
                                    str12 = str9;
                                    str22 = str22;
                                    str = str;
                                    str2 = str2;
                                    str23 = str23;
                                    booleanExtra9 = booleanExtra9;
                                    str11 = str10;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                    str5 = str5;
                                    booleanExtra5 = booleanExtra5;
                                    PaytmSDK paytmSDK2111118 = new PaytmSDK(activity1112, stringExtra14, true, dValueOf119.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                    nativeSDKHelper.paytmSDK = paytmSDK2111118;
                                    paytmSDK2111118.setIsAppInvoke(z13);
                                    Unit unit1111111115 = Unit.INSTANCE;
                                } else {
                                    str5 = str5;
                                    str11 = str10;
                                    str12 = str9;
                                    booleanExtra5 = booleanExtra5;
                                    str22 = str22;
                                    str = str;
                                    str2 = str2;
                                    str23 = str23;
                                    booleanExtra9 = booleanExtra9;
                                    z14 = booleanExtra2;
                                    str13 = stringExtra16;
                                    z15 = z13;
                                    if (booleanExtra8) {
                                        PaytmSDK paytmSDK2111119 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                        nativeSDKHelper = nativeSDKHelper;
                                        nativeSDKHelper.paytmSDK = paytmSDK2111119;
                                        paytmSDK2111119.setIsAppInvoke(z15);
                                        Unit unit1111111116 = Unit.INSTANCE;
                                    } else {
                                        Activity activity1113 = nativeSDKHelper.activity;
                                        String string16 = jSONObject3.toString();
                                        Intrinsics.checkNotNull(str8);
                                        Double dValueOf1110 = Double.valueOf(str8);
                                        Intrinsics.checkNotNullExpressionValue(dValueOf1110, "valueOf(...)");
                                        double dDoubleValue15 = dValueOf1110.doubleValue();
                                        String stringExtra1111 = intent.getStringExtra("mid");
                                        String str21113 = nativeSDKHelper.orderId;
                                        String str21114 = nativeSDKHelper.mVerticalName;
                                        if (p480pl.MY3jR.mTWLV()) {
                                            server = Server.STAGING;
                                        } else {
                                            server = Server.PRODUCTION;
                                        }
                                        Server server17 = server;
                                        str4 = str4;
                                        z12 = z12;
                                        str20 = str20;
                                        booleanExtra7 = booleanExtra7;
                                        str14 = str12;
                                        PaytmSDK paytmSDK21111110 = new PaytmSDK(booleanExtra7, activity1113, string16, this, dDoubleValue15, stringExtra1111, str21113, "Paytm", str21114, 0, server17, nativeSDKHelper.mLangCode);
                                        nativeSDKHelper = this;
                                        nativeSDKHelper.paytmSDK = paytmSDK21111110;
                                        Unit unit1111111117 = Unit.INSTANCE;
                                    }
                                }
                                str4 = str4;
                                z12 = z12;
                                str20 = str20;
                                booleanExtra7 = booleanExtra7;
                                str14 = str12;
                            }
                        }
                    } else if (StringsKt.equals("channel", str7, true)) {
                        nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                        Unit unit1111111118 = Unit.INSTANCE;
                    } else {
                        if (intent.hasExtra("isDeferredCheckoutEnable")) {
                            booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                        } else {
                            booleanExtra3 = false;
                        }
                        if (GTMLoader.pGHyP().ygu2r()) {
                            str10 = str3;
                            stringExtra3 = intent.getStringExtra(str10);
                            str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                            z13 = true;
                            if (StringsKt.equals(str9, stringExtra3, true)) {
                                nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                if (requestClient != null) {
                                    PaytmSDK paytmSDK21111111 = nativeSDKHelper.paytmSDK;
                                    Intrinsics.checkNotNull(paytmSDK21111111);
                                    paytmSDK21111111.setRequestClient(requestClient);
                                    UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                }
                                Unit unit1111111119 = Unit.INSTANCE;
                            }
                            str11 = str10;
                            str14 = str9;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                        } else {
                            str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                            str10 = str3;
                            z13 = true;
                        }
                        if (booleanExtra3) {
                            paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                            if (requestClient != null) {
                                Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                            }
                            Unit unit11111111110 = Unit.INSTANCE;
                            str11 = str10;
                            str14 = str9;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                        } else {
                            if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                Activity activity1114 = nativeSDKHelper.activity;
                                Intrinsics.checkNotNull(str8);
                                Double dValueOf1111 = Double.valueOf(str8);
                                Intrinsics.checkNotNullExpressionValue(dValueOf1111, "valueOf(...)");
                                str12 = str9;
                                str22 = str22;
                                str = str;
                                str2 = str2;
                                str23 = str23;
                                booleanExtra9 = booleanExtra9;
                                str11 = str10;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                                str5 = str5;
                                booleanExtra5 = booleanExtra5;
                                PaytmSDK paytmSDK21111112 = new PaytmSDK(activity1114, stringExtra14, true, dValueOf1111.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                nativeSDKHelper.paytmSDK = paytmSDK21111112;
                                paytmSDK21111112.setIsAppInvoke(z13);
                                Unit unit11111111111 = Unit.INSTANCE;
                            } else {
                                str5 = str5;
                                str11 = str10;
                                str12 = str9;
                                booleanExtra5 = booleanExtra5;
                                str22 = str22;
                                str = str;
                                str2 = str2;
                                str23 = str23;
                                booleanExtra9 = booleanExtra9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                                z15 = z13;
                                if (booleanExtra8) {
                                    PaytmSDK paytmSDK21111113 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                    nativeSDKHelper = nativeSDKHelper;
                                    nativeSDKHelper.paytmSDK = paytmSDK21111113;
                                    paytmSDK21111113.setIsAppInvoke(z15);
                                    Unit unit11111111112 = Unit.INSTANCE;
                                } else {
                                    Activity activity1115 = nativeSDKHelper.activity;
                                    String string17 = jSONObject3.toString();
                                    Intrinsics.checkNotNull(str8);
                                    Double dValueOf1112 = Double.valueOf(str8);
                                    Intrinsics.checkNotNullExpressionValue(dValueOf1112, "valueOf(...)");
                                    double dDoubleValue16 = dValueOf1112.doubleValue();
                                    String stringExtra1112 = intent.getStringExtra("mid");
                                    String str21115 = nativeSDKHelper.orderId;
                                    String str21116 = nativeSDKHelper.mVerticalName;
                                    if (p480pl.MY3jR.mTWLV()) {
                                        server = Server.STAGING;
                                    } else {
                                        server = Server.PRODUCTION;
                                    }
                                    Server server18 = server;
                                    str4 = str4;
                                    z12 = z12;
                                    str20 = str20;
                                    booleanExtra7 = booleanExtra7;
                                    str14 = str12;
                                    PaytmSDK paytmSDK21111114 = new PaytmSDK(booleanExtra7, activity1115, string17, this, dDoubleValue16, stringExtra1112, str21115, "Paytm", str21116, 0, server18, nativeSDKHelper.mLangCode);
                                    nativeSDKHelper = this;
                                    nativeSDKHelper.paytmSDK = paytmSDK21111114;
                                    Unit unit11111111113 = Unit.INSTANCE;
                                }
                            }
                            str4 = str4;
                            z12 = z12;
                            str20 = str20;
                            booleanExtra7 = booleanExtra7;
                            str14 = str12;
                        }
                    }
                } else if (StringsKt.equals("channel", str7, true)) {
                    nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                    Unit unit11111111114 = Unit.INSTANCE;
                } else {
                    if (intent.hasExtra("isDeferredCheckoutEnable")) {
                        booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                    } else {
                        booleanExtra3 = false;
                    }
                    if (GTMLoader.pGHyP().ygu2r()) {
                        str10 = str3;
                        stringExtra3 = intent.getStringExtra(str10);
                        str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                        z13 = true;
                        if (StringsKt.equals(str9, stringExtra3, true)) {
                            nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                            if (requestClient != null) {
                                PaytmSDK paytmSDK21111115 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK21111115);
                                paytmSDK21111115.setRequestClient(requestClient);
                                UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                            }
                            Unit unit11111111115 = Unit.INSTANCE;
                        }
                        str11 = str10;
                        str14 = str9;
                        z14 = booleanExtra2;
                        str13 = stringExtra16;
                    } else {
                        str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                        str10 = str3;
                        z13 = true;
                    }
                    if (booleanExtra3) {
                        paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                        nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                        if (requestClient != null) {
                            Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                            paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                        }
                        Unit unit11111111116 = Unit.INSTANCE;
                        str11 = str10;
                        str14 = str9;
                        z14 = booleanExtra2;
                        str13 = stringExtra16;
                    } else {
                        if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                            Activity activity1116 = nativeSDKHelper.activity;
                            Intrinsics.checkNotNull(str8);
                            Double dValueOf1113 = Double.valueOf(str8);
                            Intrinsics.checkNotNullExpressionValue(dValueOf1113, "valueOf(...)");
                            str12 = str9;
                            str22 = str22;
                            str = str;
                            str2 = str2;
                            str23 = str23;
                            booleanExtra9 = booleanExtra9;
                            str11 = str10;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                            str5 = str5;
                            booleanExtra5 = booleanExtra5;
                            PaytmSDK paytmSDK21111116 = new PaytmSDK(activity1116, stringExtra14, true, dValueOf1113.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                            nativeSDKHelper.paytmSDK = paytmSDK21111116;
                            paytmSDK21111116.setIsAppInvoke(z13);
                            Unit unit11111111117 = Unit.INSTANCE;
                        } else {
                            str5 = str5;
                            str11 = str10;
                            str12 = str9;
                            booleanExtra5 = booleanExtra5;
                            str22 = str22;
                            str = str;
                            str2 = str2;
                            str23 = str23;
                            booleanExtra9 = booleanExtra9;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                            z15 = z13;
                            if (booleanExtra8) {
                                PaytmSDK paytmSDK21111117 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                nativeSDKHelper = nativeSDKHelper;
                                nativeSDKHelper.paytmSDK = paytmSDK21111117;
                                paytmSDK21111117.setIsAppInvoke(z15);
                                Unit unit11111111118 = Unit.INSTANCE;
                            } else {
                                Activity activity1117 = nativeSDKHelper.activity;
                                String string18 = jSONObject3.toString();
                                Intrinsics.checkNotNull(str8);
                                Double dValueOf1114 = Double.valueOf(str8);
                                Intrinsics.checkNotNullExpressionValue(dValueOf1114, "valueOf(...)");
                                double dDoubleValue17 = dValueOf1114.doubleValue();
                                String stringExtra1113 = intent.getStringExtra("mid");
                                String str21117 = nativeSDKHelper.orderId;
                                String str21118 = nativeSDKHelper.mVerticalName;
                                if (p480pl.MY3jR.mTWLV()) {
                                    server = Server.STAGING;
                                } else {
                                    server = Server.PRODUCTION;
                                }
                                Server server19 = server;
                                str4 = str4;
                                z12 = z12;
                                str20 = str20;
                                booleanExtra7 = booleanExtra7;
                                str14 = str12;
                                PaytmSDK paytmSDK21111118 = new PaytmSDK(booleanExtra7, activity1117, string18, this, dDoubleValue17, stringExtra1113, str21117, "Paytm", str21118, 0, server19, nativeSDKHelper.mLangCode);
                                nativeSDKHelper = this;
                                nativeSDKHelper.paytmSDK = paytmSDK21111118;
                                Unit unit11111111119 = Unit.INSTANCE;
                            }
                        }
                        str4 = str4;
                        z12 = z12;
                        str20 = str20;
                        booleanExtra7 = booleanExtra7;
                        str14 = str12;
                    }
                }
                if (subventionProvider != 0) {
                    paytmSDK20.setSubventionProvider(subventionProvider);
                    Unit unit111111122 = Unit.INSTANCE;
                }
                stringExtra4 = intent.getStringExtra("appInvokeFrom");
                paytmSDK = nativeSDKHelper.paytmSDK;
                if (paytmSDK != null) {
                    paytmSDK.setAppInvokeFrom(stringExtra4);
                    Unit unit211111111110 = Unit.INSTANCE;
                }
                paytmSDK2 = nativeSDKHelper.paytmSDK;
                if (paytmSDK2 != null) {
                    paytmSDK2.setIsBankOfferNew(isBankOfferNew);
                    Unit unit211111111111 = Unit.INSTANCE;
                }
                if (reviewViewListener != null) {
                    paytmSDK19.setCommonReviewViewListener(reviewViewListener);
                    Unit unit211111111112 = Unit.INSTANCE;
                }
                paytmSDK3 = nativeSDKHelper.paytmSDK;
                if (paytmSDK3 != null) {
                    paytmSDK3.setIsAOAMerchant(booleanExtra9);
                    Unit unit211111111113 = Unit.INSTANCE;
                }
                paytmSDK4 = nativeSDKHelper.paytmSDK;
                if (paytmSDK4 != null) {
                    paytmSDK4.setMerchantType(str4);
                    Unit unit211111111114 = Unit.INSTANCE;
                }
                paytmSDK5 = nativeSDKHelper.paytmSDK;
                if (paytmSDK5 != null) {
                    paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
                    Unit unit211111111115 = Unit.INSTANCE;
                }
                paytmSDK6 = nativeSDKHelper.paytmSDK;
                if (paytmSDK6 != null) {
                    z16 = false;
                    paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
                    Unit unit211111111116 = Unit.INSTANCE;
                } else {
                    z16 = false;
                }
                paytmSDK7 = nativeSDKHelper.paytmSDK;
                if (paytmSDK7 != null) {
                    paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
                    Unit unit211111111117 = Unit.INSTANCE;
                }
                str15 = str20;
                if (intent.hasExtra(str15)) {
                    paytmSDK18.setPromoContext(intent.getStringExtra(str15));
                    Unit unit211111111118 = Unit.INSTANCE;
                }
                nativeSDKInteractor = new NativeSDKInteractor();
                z17 = z12;
                upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
                upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
                paytmSDK8 = nativeSDKHelper.paytmSDK;
                if (paytmSDK8 != null) {
                    paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
                    Unit unit211111111119 = Unit.INSTANCE;
                }
                NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
                LastUpiTxnHelper lastUpiTxnHelper11 = LastUpiTxnHelper.INSTANCE;
                QLaNltKD.MY3jR mY3jR11 = QLaNltKD.eszJ2B0a;
                Context applicationContext11 = nativeSDKHelper.activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext11, "getApplicationContext(...)");
                lastUpiTxnHelper11.setPrefWrapperMT(mY3jR11.aXYSYCVY(applicationContext11));
                paytmSDK9 = nativeSDKHelper.paytmSDK;
                if (paytmSDK9 != null) {
                    paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
                    Unit unit311111111110 = Unit.INSTANCE;
                }
                paytmSDK10 = nativeSDKHelper.paytmSDK;
                if (paytmSDK10 != null) {
                    paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
                    Unit unit311111111111 = Unit.INSTANCE;
                }
                PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
                UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
                paytmSDK11 = nativeSDKHelper.paytmSDK;
                if (paytmSDK11 != null) {
                    paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
                    Unit unit311111111112 = Unit.INSTANCE;
                }
                serializableExtra = intent.getSerializableExtra("extraParams");
                if (serializableExtra != null) {
                    PaytmSDK paytmSDK31111111119 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK31111111119);
                    paytmSDK31111111119.setExtraParamsFromSdk((HashMap) serializableExtra);
                    Unit unit311111111113 = Unit.INSTANCE;
                }
                PaytmSDK paytmSDK311111111110 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK311111111110);
                paytmSDK311111111110.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
                PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
                strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
                if (TextUtils.isEmpty(strFk0tr)) {
                    strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
                }
                String str310 = strFk0tr;
                boolean booleanExtra116 = intent.getBooleanExtra("native_plus_enabled", false);
                PaytmSDK paytmSDK311111111111 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK311111111111);
                paytmSDK311111111111.setNativePlusEnabled(booleanExtra116);
                PaytmSDK paytmSDK311111111112 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK311111111112);
                z18 = z14;
                paytmSDK311111111112.setIsFromAllInOneSDK(z18);
                str16 = str22;
                if (str16 != null) {
                    PaytmSDK paytmSDK311111111113 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK311111111113);
                    paytmSDK311111111113.setCheckoutProduct(str16);
                }
                if (z18) {
                    PaytmSDK paytmSDK311111111114 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK311111111114);
                    paytmSDK311111111114.setAioSDKVersion(str19);
                }
                str17 = str23;
                if (str17 != null) {
                    PaytmSDK paytmSDK311111111115 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK311111111115);
                    paytmSDK311111111115.setCustomUISDKVersion(str17);
                }
                str18 = str;
                if (str18 != null) {
                    PaytmSDK paytmSDK311111111116 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK311111111116);
                    paytmSDK311111111116.setAppInvokeUrl(str18);
                }
                if (booleanExtra8) {
                    PaytmSDK paytmSDK311111111117 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK311111111117);
                    paytmSDK311111111117.setTransparentAppInvoke(false);
                } else {
                    PaytmSDK paytmSDK311111111118 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK311111111118);
                    paytmSDK311111111118.setTransparentAppInvoke(false);
                }
                PaytmSDK paytmSDK411111111110 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111111110);
                paytmSDK411111111110.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
                PaytmSDK paytmSDK411111111111 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111111111);
                paytmSDK411111111111.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
                PaytmSDK paytmSDK411111111112 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111111112);
                paytmSDK411111111112.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str310, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
                PaytmSDK paytmSDK411111111113 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111111113);
                paytmSDK411111111113.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str310);
                PaytmSDK paytmSDK411111111114 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111111114);
                paytmSDK411111111114.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
                paytmSDK12 = nativeSDKHelper.paytmSDK;
                if (paytmSDK12 != null) {
                    paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
                    Unit unit311111111114 = Unit.INSTANCE;
                }
                paytmSDK13 = nativeSDKHelper.paytmSDK;
                if (paytmSDK13 != null) {
                    paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
                    Unit unit311111111115 = Unit.INSTANCE;
                }
                C6.AAnYcst aAnYcstAXYSYCVY11 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
                PaytmSDK paytmSDK411111111115 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111111115);
                paytmSDK411111111115.setEnablePaytmAssist(aAnYcstAXYSYCVY11.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
                if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
                    if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                        paytmSDK17 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK17);
                        activity2 = nativeSDKHelper.activity;
                        i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
                    } else {
                        paytmSDK17 = nativeSDKHelper.paytmSDK;
                        Intrinsics.checkNotNull(paytmSDK17);
                        activity2 = nativeSDKHelper.activity;
                        i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
                    }
                    paytmSDK17.setHeaderLabelText(activity2.getString(i11));
                }
                PaytmSDK paytmSDK411111111116 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111111116);
                paytmSDK411111111116.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
                    @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
                    public final void finishActivity() {
                        NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
                    }
                });
                PaytmSDK paytmSDK411111111117 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111111117);
                paytmSDK411111111117.setIsRetryTransaction(isRetryFlow);
                PaytmSDK paytmSDK411111111118 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK411111111118);
                paytmSDK411111111118.setRetryErrorMsg(errorMsg);
                if (booleanExtra7) {
                }
                paytmSDK14 = nativeSDKHelper.paytmSDK;
                if (paytmSDK14 != null) {
                    paytmSDK14.setIsOffus(z19, z17);
                    Unit unit311111111116 = Unit.INSTANCE;
                }
                if (p480pl.MY3jR.mTWLV()) {
                    server2 = Server.STAGING;
                } else {
                    server2 = Server.PRODUCTION;
                }
                PaytmSDK.setServer(server2);
                paytmSDK15 = nativeSDKHelper.paytmSDK;
                if (paytmSDK15 != null) {
                    paytmSDK15.setVerticalAdditionalInfo(str13);
                    Unit unit311111111117 = Unit.INSTANCE;
                }
                if (nativeSDKHelper.isBankOffer) {
                    PaytmSDK paytmSDK411111111119 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK411111111119);
                    paytmSDK411111111119.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                        @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                        public final void finishActivity() {
                            NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                        }
                    });
                    PaytmSDK paytmSDK51110 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK51110);
                    paytmSDK51110.startTransactionOrFlow();
                    Unit unit311111111118 = Unit.INSTANCE;
                } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                    if (upiResultIntent != null) {
                        intent2 = upiResultIntent;
                        stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
                    } else {
                        intent2 = upiResultIntent;
                        stringExtra5 = str5;
                    }
                    if (intent2 != null) {
                        stringExtra6 = intent2.getStringExtra("seq_no");
                    } else {
                        stringExtra6 = str5;
                    }
                    if (intent2 != null) {
                        stringExtra7 = intent2.getStringExtra("device_id");
                    } else {
                        stringExtra7 = str5;
                    }
                    String stringExtra2110 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
                    String stringExtra2111 = intent.getStringExtra("upi_bankAccount_details_json");
                    Gson gson11 = new Gson();
                    Object objFromJson11 = gson11.fromJson(stringExtra2111, (Class<Object>) BankAccountDetails.BankAccount.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson11, "fromJson(...)");
                    UpiProfileDefaultBank upiProfileDefaultBank11 = new UpiProfileDefaultBank();
                    upiProfileDefaultBank11.setDebitBank((BankAccountDetails.BankAccount) objFromJson11);
                    upiProfileDefaultBank11.setVirtualAddress(stringExtra2110);
                    PaytmSDK paytmSDK51111 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK51111);
                    paytmSDK51111.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson11.toJson(upiProfileDefaultBank11), stringExtra8);
                    Unit unit311111111119 = Unit.INSTANCE;
                } else {
                    paytmSDK16 = nativeSDKHelper.paytmSDK;
                    if (paytmSDK16 != null) {
                        paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                        Unit unit416 = Unit.INSTANCE;
                    }
                }
                net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
                DirectPaymentBL.getInstance().setPennyDropFlow(false);
                DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
                sDKUtils = SDKUtils.INSTANCE;
                if (sDKUtils.IsOlderPrefCleared()) {
                    sDKUtils.clearSharedPrefOnBackgroundCoroutine();
                    sDKUtils.setOlderPrefCleared();
                }
            }
            PaytmSDK paytmSDKForDeferredCheckout7 = nativeSDKHelper.getPaytmSDKForDeferredCheckout(stringExtra, str21);
            nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout7;
            Intrinsics.checkNotNull(paytmSDKForDeferredCheckout7);
            paytmSDKForDeferredCheckout7.setRequestClient(p594te.MY3jR.ivfTYNl());
            PaytmSDK paytmSDK51112 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK51112);
            paytmSDK51112.setSubventionProvider(p594te.MY3jR.mTWLV());
            PaytmSDK paytmSDK51113 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK51113);
            paytmSDK51113.setTotalCashBackAmount(intent.getDoubleExtra("Cashback", 0.0d));
            Unit unit417 = Unit.INSTANCE;
            str14 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
            str11 = str3;
            z14 = booleanExtra2;
            str13 = stringExtra16;
            if (subventionProvider != 0) {
                paytmSDK20.setSubventionProvider(subventionProvider);
                Unit unit111111123 = Unit.INSTANCE;
            }
            stringExtra4 = intent.getStringExtra("appInvokeFrom");
            paytmSDK = nativeSDKHelper.paytmSDK;
            if (paytmSDK != null) {
                paytmSDK.setAppInvokeFrom(stringExtra4);
                Unit unit2111111111110 = Unit.INSTANCE;
            }
            paytmSDK2 = nativeSDKHelper.paytmSDK;
            if (paytmSDK2 != null) {
                paytmSDK2.setIsBankOfferNew(isBankOfferNew);
                Unit unit2111111111111 = Unit.INSTANCE;
            }
            if (reviewViewListener != null) {
                paytmSDK19.setCommonReviewViewListener(reviewViewListener);
                Unit unit2111111111112 = Unit.INSTANCE;
            }
            paytmSDK3 = nativeSDKHelper.paytmSDK;
            if (paytmSDK3 != null) {
                paytmSDK3.setIsAOAMerchant(booleanExtra9);
                Unit unit2111111111113 = Unit.INSTANCE;
            }
            paytmSDK4 = nativeSDKHelper.paytmSDK;
            if (paytmSDK4 != null) {
                paytmSDK4.setMerchantType(str4);
                Unit unit2111111111114 = Unit.INSTANCE;
            }
            paytmSDK5 = nativeSDKHelper.paytmSDK;
            if (paytmSDK5 != null) {
                paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
                Unit unit2111111111115 = Unit.INSTANCE;
            }
            paytmSDK6 = nativeSDKHelper.paytmSDK;
            if (paytmSDK6 != null) {
                z16 = false;
                paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
                Unit unit2111111111116 = Unit.INSTANCE;
            } else {
                z16 = false;
            }
            paytmSDK7 = nativeSDKHelper.paytmSDK;
            if (paytmSDK7 != null) {
                paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
                Unit unit2111111111117 = Unit.INSTANCE;
            }
            str15 = str20;
            if (intent.hasExtra(str15)) {
                paytmSDK18.setPromoContext(intent.getStringExtra(str15));
                Unit unit2111111111118 = Unit.INSTANCE;
            }
            nativeSDKInteractor = new NativeSDKInteractor();
            z17 = z12;
            upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
            upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
            paytmSDK8 = nativeSDKHelper.paytmSDK;
            if (paytmSDK8 != null) {
                paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
                Unit unit2111111111119 = Unit.INSTANCE;
            }
            NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
            LastUpiTxnHelper lastUpiTxnHelper12 = LastUpiTxnHelper.INSTANCE;
            QLaNltKD.MY3jR mY3jR12 = QLaNltKD.eszJ2B0a;
            Context applicationContext12 = nativeSDKHelper.activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext12, "getApplicationContext(...)");
            lastUpiTxnHelper12.setPrefWrapperMT(mY3jR12.aXYSYCVY(applicationContext12));
            paytmSDK9 = nativeSDKHelper.paytmSDK;
            if (paytmSDK9 != null) {
                paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
                Unit unit3111111111110 = Unit.INSTANCE;
            }
            paytmSDK10 = nativeSDKHelper.paytmSDK;
            if (paytmSDK10 != null) {
                paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
                Unit unit3111111111111 = Unit.INSTANCE;
            }
            PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
            UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
            paytmSDK11 = nativeSDKHelper.paytmSDK;
            if (paytmSDK11 != null) {
                paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
                Unit unit3111111111112 = Unit.INSTANCE;
            }
            serializableExtra = intent.getSerializableExtra("extraParams");
            if (serializableExtra != null) {
                PaytmSDK paytmSDK311111111119 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK311111111119);
                paytmSDK311111111119.setExtraParamsFromSdk((HashMap) serializableExtra);
                Unit unit3111111111113 = Unit.INSTANCE;
            }
            PaytmSDK paytmSDK3111111111110 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK3111111111110);
            paytmSDK3111111111110.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
            PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
            strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
            if (TextUtils.isEmpty(strFk0tr)) {
                strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
            }
            String str311 = strFk0tr;
            boolean booleanExtra117 = intent.getBooleanExtra("native_plus_enabled", false);
            PaytmSDK paytmSDK3111111111111 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK3111111111111);
            paytmSDK3111111111111.setNativePlusEnabled(booleanExtra117);
            PaytmSDK paytmSDK3111111111112 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK3111111111112);
            z18 = z14;
            paytmSDK3111111111112.setIsFromAllInOneSDK(z18);
            str16 = str22;
            if (str16 != null) {
                PaytmSDK paytmSDK3111111111113 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111111113);
                paytmSDK3111111111113.setCheckoutProduct(str16);
            }
            if (z18) {
                PaytmSDK paytmSDK3111111111114 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111111114);
                paytmSDK3111111111114.setAioSDKVersion(str19);
            }
            str17 = str23;
            if (str17 != null) {
                PaytmSDK paytmSDK3111111111115 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111111115);
                paytmSDK3111111111115.setCustomUISDKVersion(str17);
            }
            str18 = str;
            if (str18 != null) {
                PaytmSDK paytmSDK3111111111116 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111111116);
                paytmSDK3111111111116.setAppInvokeUrl(str18);
            }
            if (booleanExtra8) {
                PaytmSDK paytmSDK3111111111117 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111111117);
                paytmSDK3111111111117.setTransparentAppInvoke(false);
            } else {
                PaytmSDK paytmSDK3111111111118 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111111118);
                paytmSDK3111111111118.setTransparentAppInvoke(false);
            }
            PaytmSDK paytmSDK4111111111110 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111110);
            paytmSDK4111111111110.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
            PaytmSDK paytmSDK4111111111111 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111111);
            paytmSDK4111111111111.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
            PaytmSDK paytmSDK4111111111112 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111112);
            paytmSDK4111111111112.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str311, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
            PaytmSDK paytmSDK4111111111113 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111113);
            paytmSDK4111111111113.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str311);
            PaytmSDK paytmSDK4111111111114 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111114);
            paytmSDK4111111111114.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
            paytmSDK12 = nativeSDKHelper.paytmSDK;
            if (paytmSDK12 != null) {
                paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
                Unit unit3111111111114 = Unit.INSTANCE;
            }
            paytmSDK13 = nativeSDKHelper.paytmSDK;
            if (paytmSDK13 != null) {
                paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
                Unit unit3111111111115 = Unit.INSTANCE;
            }
            C6.AAnYcst aAnYcstAXYSYCVY12 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
            PaytmSDK paytmSDK4111111111115 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111115);
            paytmSDK4111111111115.setEnablePaytmAssist(aAnYcstAXYSYCVY12.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
            if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
                if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                    paytmSDK17 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK17);
                    activity2 = nativeSDKHelper.activity;
                    i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
                } else {
                    paytmSDK17 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK17);
                    activity2 = nativeSDKHelper.activity;
                    i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
                }
                paytmSDK17.setHeaderLabelText(activity2.getString(i11));
            }
            PaytmSDK paytmSDK4111111111116 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111116);
            paytmSDK4111111111116.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
                @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
                public final void finishActivity() {
                    NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
                }
            });
            PaytmSDK paytmSDK4111111111117 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111117);
            paytmSDK4111111111117.setIsRetryTransaction(isRetryFlow);
            PaytmSDK paytmSDK4111111111118 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111118);
            paytmSDK4111111111118.setRetryErrorMsg(errorMsg);
            if (booleanExtra7) {
            }
            paytmSDK14 = nativeSDKHelper.paytmSDK;
            if (paytmSDK14 != null) {
                paytmSDK14.setIsOffus(z19, z17);
                Unit unit3111111111116 = Unit.INSTANCE;
            }
            if (p480pl.MY3jR.mTWLV()) {
                server2 = Server.STAGING;
            } else {
                server2 = Server.PRODUCTION;
            }
            PaytmSDK.setServer(server2);
            paytmSDK15 = nativeSDKHelper.paytmSDK;
            if (paytmSDK15 != null) {
                paytmSDK15.setVerticalAdditionalInfo(str13);
                Unit unit3111111111117 = Unit.INSTANCE;
            }
            if (nativeSDKHelper.isBankOffer) {
                PaytmSDK paytmSDK4111111111119 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK4111111111119);
                paytmSDK4111111111119.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                    @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                    public final void finishActivity() {
                        NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                    }
                });
                PaytmSDK paytmSDK51114 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK51114);
                paytmSDK51114.startTransactionOrFlow();
                Unit unit3111111111118 = Unit.INSTANCE;
            } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                if (upiResultIntent != null) {
                    intent2 = upiResultIntent;
                    stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
                } else {
                    intent2 = upiResultIntent;
                    stringExtra5 = str5;
                }
                if (intent2 != null) {
                    stringExtra6 = intent2.getStringExtra("seq_no");
                } else {
                    stringExtra6 = str5;
                }
                if (intent2 != null) {
                    stringExtra7 = intent2.getStringExtra("device_id");
                } else {
                    stringExtra7 = str5;
                }
                String stringExtra2112 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
                String stringExtra2113 = intent.getStringExtra("upi_bankAccount_details_json");
                Gson gson12 = new Gson();
                Object objFromJson12 = gson12.fromJson(stringExtra2113, (Class<Object>) BankAccountDetails.BankAccount.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson12, "fromJson(...)");
                UpiProfileDefaultBank upiProfileDefaultBank12 = new UpiProfileDefaultBank();
                upiProfileDefaultBank12.setDebitBank((BankAccountDetails.BankAccount) objFromJson12);
                upiProfileDefaultBank12.setVirtualAddress(stringExtra2112);
                PaytmSDK paytmSDK51115 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK51115);
                paytmSDK51115.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson12.toJson(upiProfileDefaultBank12), stringExtra8);
                Unit unit3111111111119 = Unit.INSTANCE;
            } else {
                paytmSDK16 = nativeSDKHelper.paytmSDK;
                if (paytmSDK16 != null) {
                    paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                    Unit unit418 = Unit.INSTANCE;
                }
            }
            net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
            DirectPaymentBL.getInstance().setPennyDropFlow(false);
            DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
            sDKUtils = SDKUtils.INSTANCE;
            if (sDKUtils.IsOlderPrefCleared()) {
                sDKUtils.clearSharedPrefOnBackgroundCoroutine();
                sDKUtils.setOlderPrefCleared();
            }
        }
        z10 = true;
        if (StringsKt.equals(str4, PaymentBankConstants.EXTRA_ALL_SLFD, z10)) {
        }
        if (booleanExtra9) {
            Object obj8 = gTMHashMap.get(SDKConstants.PG_KEY_ROUTER_BASEURL);
            Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Any");
            gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, obj8);
            str5 = null;
            z11 = false;
        } else {
            if (StringsKt.equals(str4, "O", true)) {
                if (booleanExtra8) {
                    str5 = null;
                    i10 = 2;
                    z11 = false;
                    if (!StringsKt.equals$default(str4, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, false, 2, null)) {
                    }
                } else {
                    str5 = null;
                    i10 = 2;
                    z11 = false;
                }
                if (StringsKt.equals$default(str4, "", z11, i10, str5)) {
                }
            } else {
                str5 = null;
                z11 = false;
            }
            gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_SECUREGW_BASE_URL));
        }
        boolean booleanExtra118 = intent.getBooleanExtra("isOffusAppInvokeFlow", z11);
        NativeSdkPrefTraceHelper nativeSdkPrefTraceHelper7 = NativeSdkPrefTraceHelper.INSTANCE;
        nativeSdkPrefTraceHelper7.putNativeSDK_GTM_Atrributes("isNewAppInvoke", String.valueOf(nativeSDKHelper.isNewAppInvoke));
        nativeSdkPrefTraceHelper7.putNativeSDK_GTM_Atrributes("isFromAllInOne", String.valueOf(booleanExtra2));
        nativeSdkPrefTraceHelper7.putNativeSDK_GTM_Atrributes("isAOAMerchant", String.valueOf(booleanExtra9));
        nativeSdkPrefTraceHelper7.putNativeSDK_GTM_Atrributes("isOffusAppInvoke", String.valueOf(booleanExtra118));
        nativeSdkPrefTraceHelper7.putNativeSDK_GTM_Atrributes("isLinkPayment", String.valueOf(booleanExtra8));
        nativeSdkPrefTraceHelper7.stopSDK_GTM_Init_Trace(true);
        String strRjljd6i7 = ZQB7k.eszJ2B0a.rjljd6i(jSONObject);
        if (TextUtils.isEmpty(strRjljd6i7)) {
        }
        if (booleanExtra7) {
        }
        DirectPaymentBL.getInstance().setStaticQrFlow(booleanExtra5);
        str7 = stringExtra15;
        if (StringsKt.equals("Shopping_cart", str7, true)) {
            str8 = stringExtra;
            if (booleanExtra) {
                activity = nativeSDKHelper.activity;
                Intrinsics.checkNotNull(str6);
                cJRRechargeCart3 = cJRRechargeCart2;
                if (!ZQB7k.yxejkub(activity, str6, cJRRechargeCart3, true)) {
                    if (StringsKt.equals("channel", str7, true)) {
                        nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                        Unit unit111111111110 = Unit.INSTANCE;
                    } else {
                        if (intent.hasExtra("isDeferredCheckoutEnable")) {
                            booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                        } else {
                            booleanExtra3 = false;
                        }
                        if (GTMLoader.pGHyP().ygu2r()) {
                            str10 = str3;
                            stringExtra3 = intent.getStringExtra(str10);
                            str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                            z13 = true;
                            if (StringsKt.equals(str9, stringExtra3, true)) {
                                nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                if (requestClient != null) {
                                    PaytmSDK paytmSDK21111119 = nativeSDKHelper.paytmSDK;
                                    Intrinsics.checkNotNull(paytmSDK21111119);
                                    paytmSDK21111119.setRequestClient(requestClient);
                                    UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                }
                                Unit unit111111111111 = Unit.INSTANCE;
                            }
                            str11 = str10;
                            str14 = str9;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                        } else {
                            str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                            str10 = str3;
                            z13 = true;
                        }
                        if (booleanExtra3) {
                            paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                            if (requestClient != null) {
                                Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                            }
                            Unit unit111111111112 = Unit.INSTANCE;
                            str11 = str10;
                            str14 = str9;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                        } else {
                            if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                Activity activity1118 = nativeSDKHelper.activity;
                                Intrinsics.checkNotNull(str8);
                                Double dValueOf1115 = Double.valueOf(str8);
                                Intrinsics.checkNotNullExpressionValue(dValueOf1115, "valueOf(...)");
                                str12 = str9;
                                str22 = str22;
                                str = str;
                                str2 = str2;
                                str23 = str23;
                                booleanExtra9 = booleanExtra9;
                                str11 = str10;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                                str5 = str5;
                                booleanExtra5 = booleanExtra5;
                                PaytmSDK paytmSDK211111110 = new PaytmSDK(activity1118, stringExtra14, true, dValueOf1115.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                nativeSDKHelper.paytmSDK = paytmSDK211111110;
                                paytmSDK211111110.setIsAppInvoke(z13);
                                Unit unit111111111113 = Unit.INSTANCE;
                            } else {
                                str5 = str5;
                                str11 = str10;
                                str12 = str9;
                                booleanExtra5 = booleanExtra5;
                                str22 = str22;
                                str = str;
                                str2 = str2;
                                str23 = str23;
                                booleanExtra9 = booleanExtra9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                                z15 = z13;
                                if (booleanExtra8) {
                                    PaytmSDK paytmSDK211111111 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                    nativeSDKHelper = nativeSDKHelper;
                                    nativeSDKHelper.paytmSDK = paytmSDK211111111;
                                    paytmSDK211111111.setIsAppInvoke(z15);
                                    Unit unit111111111114 = Unit.INSTANCE;
                                } else {
                                    Activity activity1119 = nativeSDKHelper.activity;
                                    String string19 = jSONObject3.toString();
                                    Intrinsics.checkNotNull(str8);
                                    Double dValueOf1116 = Double.valueOf(str8);
                                    Intrinsics.checkNotNullExpressionValue(dValueOf1116, "valueOf(...)");
                                    double dDoubleValue18 = dValueOf1116.doubleValue();
                                    String stringExtra1114 = intent.getStringExtra("mid");
                                    String str21119 = nativeSDKHelper.orderId;
                                    String str211110 = nativeSDKHelper.mVerticalName;
                                    if (p480pl.MY3jR.mTWLV()) {
                                        server = Server.STAGING;
                                    } else {
                                        server = Server.PRODUCTION;
                                    }
                                    Server server110 = server;
                                    str4 = str4;
                                    z12 = z12;
                                    str20 = str20;
                                    booleanExtra7 = booleanExtra7;
                                    str14 = str12;
                                    PaytmSDK paytmSDK211111112 = new PaytmSDK(booleanExtra7, activity1119, string19, this, dDoubleValue18, stringExtra1114, str21119, "Paytm", str211110, 0, server110, nativeSDKHelper.mLangCode);
                                    nativeSDKHelper = this;
                                    nativeSDKHelper.paytmSDK = paytmSDK211111112;
                                    Unit unit111111111115 = Unit.INSTANCE;
                                }
                            }
                            str4 = str4;
                            z12 = z12;
                            str20 = str20;
                            booleanExtra7 = booleanExtra7;
                            str14 = str12;
                        }
                    }
                } else if (StringsKt.equals("channel", str7, true)) {
                    nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                    Unit unit111111111116 = Unit.INSTANCE;
                } else {
                    if (intent.hasExtra("isDeferredCheckoutEnable")) {
                        booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                    } else {
                        booleanExtra3 = false;
                    }
                    if (GTMLoader.pGHyP().ygu2r()) {
                        str10 = str3;
                        stringExtra3 = intent.getStringExtra(str10);
                        str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                        z13 = true;
                        if (StringsKt.equals(str9, stringExtra3, true)) {
                            nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                            if (requestClient != null) {
                                PaytmSDK paytmSDK211111113 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK211111113);
                                paytmSDK211111113.setRequestClient(requestClient);
                                UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                            }
                            Unit unit111111111117 = Unit.INSTANCE;
                        }
                        str11 = str10;
                        str14 = str9;
                        z14 = booleanExtra2;
                        str13 = stringExtra16;
                    } else {
                        str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                        str10 = str3;
                        z13 = true;
                    }
                    if (booleanExtra3) {
                        paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                        nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                        if (requestClient != null) {
                            Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                            paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                        }
                        Unit unit111111111118 = Unit.INSTANCE;
                        str11 = str10;
                        str14 = str9;
                        z14 = booleanExtra2;
                        str13 = stringExtra16;
                    } else {
                        if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                            Activity activity11110 = nativeSDKHelper.activity;
                            Intrinsics.checkNotNull(str8);
                            Double dValueOf1117 = Double.valueOf(str8);
                            Intrinsics.checkNotNullExpressionValue(dValueOf1117, "valueOf(...)");
                            str12 = str9;
                            str22 = str22;
                            str = str;
                            str2 = str2;
                            str23 = str23;
                            booleanExtra9 = booleanExtra9;
                            str11 = str10;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                            str5 = str5;
                            booleanExtra5 = booleanExtra5;
                            PaytmSDK paytmSDK211111114 = new PaytmSDK(activity11110, stringExtra14, true, dValueOf1117.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                            nativeSDKHelper.paytmSDK = paytmSDK211111114;
                            paytmSDK211111114.setIsAppInvoke(z13);
                            Unit unit111111111119 = Unit.INSTANCE;
                        } else {
                            str5 = str5;
                            str11 = str10;
                            str12 = str9;
                            booleanExtra5 = booleanExtra5;
                            str22 = str22;
                            str = str;
                            str2 = str2;
                            str23 = str23;
                            booleanExtra9 = booleanExtra9;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                            z15 = z13;
                            if (booleanExtra8) {
                                PaytmSDK paytmSDK211111115 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                nativeSDKHelper = nativeSDKHelper;
                                nativeSDKHelper.paytmSDK = paytmSDK211111115;
                                paytmSDK211111115.setIsAppInvoke(z15);
                                Unit unit1111111111110 = Unit.INSTANCE;
                            } else {
                                Activity activity11111 = nativeSDKHelper.activity;
                                String string110 = jSONObject3.toString();
                                Intrinsics.checkNotNull(str8);
                                Double dValueOf1118 = Double.valueOf(str8);
                                Intrinsics.checkNotNullExpressionValue(dValueOf1118, "valueOf(...)");
                                double dDoubleValue19 = dValueOf1118.doubleValue();
                                String stringExtra1115 = intent.getStringExtra("mid");
                                String str211111 = nativeSDKHelper.orderId;
                                String str211112 = nativeSDKHelper.mVerticalName;
                                if (p480pl.MY3jR.mTWLV()) {
                                    server = Server.STAGING;
                                } else {
                                    server = Server.PRODUCTION;
                                }
                                Server server111 = server;
                                str4 = str4;
                                z12 = z12;
                                str20 = str20;
                                booleanExtra7 = booleanExtra7;
                                str14 = str12;
                                PaytmSDK paytmSDK211111116 = new PaytmSDK(booleanExtra7, activity11111, string110, this, dDoubleValue19, stringExtra1115, str211111, "Paytm", str211112, 0, server111, nativeSDKHelper.mLangCode);
                                nativeSDKHelper = this;
                                nativeSDKHelper.paytmSDK = paytmSDK211111116;
                                Unit unit1111111111111 = Unit.INSTANCE;
                            }
                        }
                        str4 = str4;
                        z12 = z12;
                        str20 = str20;
                        booleanExtra7 = booleanExtra7;
                        str14 = str12;
                    }
                }
            } else if (StringsKt.equals("channel", str7, true)) {
                nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                Unit unit1111111111112 = Unit.INSTANCE;
            } else {
                if (intent.hasExtra("isDeferredCheckoutEnable")) {
                    booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                } else {
                    booleanExtra3 = false;
                }
                if (GTMLoader.pGHyP().ygu2r()) {
                    str10 = str3;
                    stringExtra3 = intent.getStringExtra(str10);
                    str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                    z13 = true;
                    if (StringsKt.equals(str9, stringExtra3, true)) {
                        nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                        UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                        if (requestClient != null) {
                            PaytmSDK paytmSDK211111117 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK211111117);
                            paytmSDK211111117.setRequestClient(requestClient);
                            UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                        }
                        Unit unit1111111111113 = Unit.INSTANCE;
                    }
                    str11 = str10;
                    str14 = str9;
                    z14 = booleanExtra2;
                    str13 = stringExtra16;
                } else {
                    str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                    str10 = str3;
                    z13 = true;
                }
                if (booleanExtra3) {
                    paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                    nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                    if (requestClient != null) {
                        Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                        paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                    }
                    Unit unit1111111111114 = Unit.INSTANCE;
                    str11 = str10;
                    str14 = str9;
                    z14 = booleanExtra2;
                    str13 = stringExtra16;
                } else {
                    if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                        Activity activity11112 = nativeSDKHelper.activity;
                        Intrinsics.checkNotNull(str8);
                        Double dValueOf1119 = Double.valueOf(str8);
                        Intrinsics.checkNotNullExpressionValue(dValueOf1119, "valueOf(...)");
                        str12 = str9;
                        str22 = str22;
                        str = str;
                        str2 = str2;
                        str23 = str23;
                        booleanExtra9 = booleanExtra9;
                        str11 = str10;
                        z14 = booleanExtra2;
                        str13 = stringExtra16;
                        str5 = str5;
                        booleanExtra5 = booleanExtra5;
                        PaytmSDK paytmSDK211111118 = new PaytmSDK(activity11112, stringExtra14, true, dValueOf1119.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                        nativeSDKHelper.paytmSDK = paytmSDK211111118;
                        paytmSDK211111118.setIsAppInvoke(z13);
                        Unit unit1111111111115 = Unit.INSTANCE;
                    } else {
                        str5 = str5;
                        str11 = str10;
                        str12 = str9;
                        booleanExtra5 = booleanExtra5;
                        str22 = str22;
                        str = str;
                        str2 = str2;
                        str23 = str23;
                        booleanExtra9 = booleanExtra9;
                        z14 = booleanExtra2;
                        str13 = stringExtra16;
                        z15 = z13;
                        if (booleanExtra8) {
                            PaytmSDK paytmSDK211111119 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                            nativeSDKHelper = nativeSDKHelper;
                            nativeSDKHelper.paytmSDK = paytmSDK211111119;
                            paytmSDK211111119.setIsAppInvoke(z15);
                            Unit unit1111111111116 = Unit.INSTANCE;
                        } else {
                            Activity activity11113 = nativeSDKHelper.activity;
                            String string111 = jSONObject3.toString();
                            Intrinsics.checkNotNull(str8);
                            Double dValueOf11110 = Double.valueOf(str8);
                            Intrinsics.checkNotNullExpressionValue(dValueOf11110, "valueOf(...)");
                            double dDoubleValue110 = dValueOf11110.doubleValue();
                            String stringExtra1116 = intent.getStringExtra("mid");
                            String str211113 = nativeSDKHelper.orderId;
                            String str211114 = nativeSDKHelper.mVerticalName;
                            if (p480pl.MY3jR.mTWLV()) {
                                server = Server.STAGING;
                            } else {
                                server = Server.PRODUCTION;
                            }
                            Server server112 = server;
                            str4 = str4;
                            z12 = z12;
                            str20 = str20;
                            booleanExtra7 = booleanExtra7;
                            str14 = str12;
                            PaytmSDK paytmSDK2111111110 = new PaytmSDK(booleanExtra7, activity11113, string111, this, dDoubleValue110, stringExtra1116, str211113, "Paytm", str211114, 0, server112, nativeSDKHelper.mLangCode);
                            nativeSDKHelper = this;
                            nativeSDKHelper.paytmSDK = paytmSDK2111111110;
                            Unit unit1111111111117 = Unit.INSTANCE;
                        }
                    }
                    str4 = str4;
                    z12 = z12;
                    str20 = str20;
                    booleanExtra7 = booleanExtra7;
                    str14 = str12;
                }
            }
            if (subventionProvider != 0) {
                paytmSDK20.setSubventionProvider(subventionProvider);
                Unit unit111111124 = Unit.INSTANCE;
            }
            stringExtra4 = intent.getStringExtra("appInvokeFrom");
            paytmSDK = nativeSDKHelper.paytmSDK;
            if (paytmSDK != null) {
                paytmSDK.setAppInvokeFrom(stringExtra4);
                Unit unit21111111111110 = Unit.INSTANCE;
            }
            paytmSDK2 = nativeSDKHelper.paytmSDK;
            if (paytmSDK2 != null) {
                paytmSDK2.setIsBankOfferNew(isBankOfferNew);
                Unit unit21111111111111 = Unit.INSTANCE;
            }
            if (reviewViewListener != null) {
                paytmSDK19.setCommonReviewViewListener(reviewViewListener);
                Unit unit21111111111112 = Unit.INSTANCE;
            }
            paytmSDK3 = nativeSDKHelper.paytmSDK;
            if (paytmSDK3 != null) {
                paytmSDK3.setIsAOAMerchant(booleanExtra9);
                Unit unit21111111111113 = Unit.INSTANCE;
            }
            paytmSDK4 = nativeSDKHelper.paytmSDK;
            if (paytmSDK4 != null) {
                paytmSDK4.setMerchantType(str4);
                Unit unit21111111111114 = Unit.INSTANCE;
            }
            paytmSDK5 = nativeSDKHelper.paytmSDK;
            if (paytmSDK5 != null) {
                paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
                Unit unit21111111111115 = Unit.INSTANCE;
            }
            paytmSDK6 = nativeSDKHelper.paytmSDK;
            if (paytmSDK6 != null) {
                z16 = false;
                paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
                Unit unit21111111111116 = Unit.INSTANCE;
            } else {
                z16 = false;
            }
            paytmSDK7 = nativeSDKHelper.paytmSDK;
            if (paytmSDK7 != null) {
                paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
                Unit unit21111111111117 = Unit.INSTANCE;
            }
            str15 = str20;
            if (intent.hasExtra(str15)) {
                paytmSDK18.setPromoContext(intent.getStringExtra(str15));
                Unit unit21111111111118 = Unit.INSTANCE;
            }
            nativeSDKInteractor = new NativeSDKInteractor();
            z17 = z12;
            upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
            upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
            paytmSDK8 = nativeSDKHelper.paytmSDK;
            if (paytmSDK8 != null) {
                paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
                Unit unit21111111111119 = Unit.INSTANCE;
            }
            NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
            LastUpiTxnHelper lastUpiTxnHelper13 = LastUpiTxnHelper.INSTANCE;
            QLaNltKD.MY3jR mY3jR13 = QLaNltKD.eszJ2B0a;
            Context applicationContext13 = nativeSDKHelper.activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext13, "getApplicationContext(...)");
            lastUpiTxnHelper13.setPrefWrapperMT(mY3jR13.aXYSYCVY(applicationContext13));
            paytmSDK9 = nativeSDKHelper.paytmSDK;
            if (paytmSDK9 != null) {
                paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
                Unit unit31111111111110 = Unit.INSTANCE;
            }
            paytmSDK10 = nativeSDKHelper.paytmSDK;
            if (paytmSDK10 != null) {
                paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
                Unit unit31111111111111 = Unit.INSTANCE;
            }
            PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
            UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
            paytmSDK11 = nativeSDKHelper.paytmSDK;
            if (paytmSDK11 != null) {
                paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
                Unit unit31111111111112 = Unit.INSTANCE;
            }
            serializableExtra = intent.getSerializableExtra("extraParams");
            if (serializableExtra != null) {
                PaytmSDK paytmSDK3111111111119 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111111119);
                paytmSDK3111111111119.setExtraParamsFromSdk((HashMap) serializableExtra);
                Unit unit31111111111113 = Unit.INSTANCE;
            }
            PaytmSDK paytmSDK31111111111110 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK31111111111110);
            paytmSDK31111111111110.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
            PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
            strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
            if (TextUtils.isEmpty(strFk0tr)) {
                strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
            }
            String str312 = strFk0tr;
            boolean booleanExtra119 = intent.getBooleanExtra("native_plus_enabled", false);
            PaytmSDK paytmSDK31111111111111 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK31111111111111);
            paytmSDK31111111111111.setNativePlusEnabled(booleanExtra119);
            PaytmSDK paytmSDK31111111111112 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK31111111111112);
            z18 = z14;
            paytmSDK31111111111112.setIsFromAllInOneSDK(z18);
            str16 = str22;
            if (str16 != null) {
                PaytmSDK paytmSDK31111111111113 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK31111111111113);
                paytmSDK31111111111113.setCheckoutProduct(str16);
            }
            if (z18) {
                PaytmSDK paytmSDK31111111111114 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK31111111111114);
                paytmSDK31111111111114.setAioSDKVersion(str19);
            }
            str17 = str23;
            if (str17 != null) {
                PaytmSDK paytmSDK31111111111115 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK31111111111115);
                paytmSDK31111111111115.setCustomUISDKVersion(str17);
            }
            str18 = str;
            if (str18 != null) {
                PaytmSDK paytmSDK31111111111116 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK31111111111116);
                paytmSDK31111111111116.setAppInvokeUrl(str18);
            }
            if (booleanExtra8) {
                PaytmSDK paytmSDK31111111111117 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK31111111111117);
                paytmSDK31111111111117.setTransparentAppInvoke(false);
            } else {
                PaytmSDK paytmSDK31111111111118 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK31111111111118);
                paytmSDK31111111111118.setTransparentAppInvoke(false);
            }
            PaytmSDK paytmSDK41111111111110 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111111110);
            paytmSDK41111111111110.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
            PaytmSDK paytmSDK41111111111111 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111111111);
            paytmSDK41111111111111.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
            PaytmSDK paytmSDK41111111111112 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111111112);
            paytmSDK41111111111112.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str312, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
            PaytmSDK paytmSDK41111111111113 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111111113);
            paytmSDK41111111111113.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str312);
            PaytmSDK paytmSDK41111111111114 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111111114);
            paytmSDK41111111111114.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
            paytmSDK12 = nativeSDKHelper.paytmSDK;
            if (paytmSDK12 != null) {
                paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
                Unit unit31111111111114 = Unit.INSTANCE;
            }
            paytmSDK13 = nativeSDKHelper.paytmSDK;
            if (paytmSDK13 != null) {
                paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
                Unit unit31111111111115 = Unit.INSTANCE;
            }
            C6.AAnYcst aAnYcstAXYSYCVY13 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
            PaytmSDK paytmSDK41111111111115 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111111115);
            paytmSDK41111111111115.setEnablePaytmAssist(aAnYcstAXYSYCVY13.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
            if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
                if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                    paytmSDK17 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK17);
                    activity2 = nativeSDKHelper.activity;
                    i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
                } else {
                    paytmSDK17 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK17);
                    activity2 = nativeSDKHelper.activity;
                    i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
                }
                paytmSDK17.setHeaderLabelText(activity2.getString(i11));
            }
            PaytmSDK paytmSDK41111111111116 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111111116);
            paytmSDK41111111111116.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
                @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
                public final void finishActivity() {
                    NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
                }
            });
            PaytmSDK paytmSDK41111111111117 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111111117);
            paytmSDK41111111111117.setIsRetryTransaction(isRetryFlow);
            PaytmSDK paytmSDK41111111111118 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111111118);
            paytmSDK41111111111118.setRetryErrorMsg(errorMsg);
            if (booleanExtra7) {
            }
            paytmSDK14 = nativeSDKHelper.paytmSDK;
            if (paytmSDK14 != null) {
                paytmSDK14.setIsOffus(z19, z17);
                Unit unit31111111111116 = Unit.INSTANCE;
            }
            if (p480pl.MY3jR.mTWLV()) {
                server2 = Server.STAGING;
            } else {
                server2 = Server.PRODUCTION;
            }
            PaytmSDK.setServer(server2);
            paytmSDK15 = nativeSDKHelper.paytmSDK;
            if (paytmSDK15 != null) {
                paytmSDK15.setVerticalAdditionalInfo(str13);
                Unit unit31111111111117 = Unit.INSTANCE;
            }
            if (nativeSDKHelper.isBankOffer) {
                PaytmSDK paytmSDK41111111111119 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK41111111111119);
                paytmSDK41111111111119.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                    @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                    public final void finishActivity() {
                        NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                    }
                });
                PaytmSDK paytmSDK51116 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK51116);
                paytmSDK51116.startTransactionOrFlow();
                Unit unit31111111111118 = Unit.INSTANCE;
            } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                if (upiResultIntent != null) {
                    intent2 = upiResultIntent;
                    stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
                } else {
                    intent2 = upiResultIntent;
                    stringExtra5 = str5;
                }
                if (intent2 != null) {
                    stringExtra6 = intent2.getStringExtra("seq_no");
                } else {
                    stringExtra6 = str5;
                }
                if (intent2 != null) {
                    stringExtra7 = intent2.getStringExtra("device_id");
                } else {
                    stringExtra7 = str5;
                }
                String stringExtra2114 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
                String stringExtra2115 = intent.getStringExtra("upi_bankAccount_details_json");
                Gson gson13 = new Gson();
                Object objFromJson13 = gson13.fromJson(stringExtra2115, (Class<Object>) BankAccountDetails.BankAccount.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson13, "fromJson(...)");
                UpiProfileDefaultBank upiProfileDefaultBank13 = new UpiProfileDefaultBank();
                upiProfileDefaultBank13.setDebitBank((BankAccountDetails.BankAccount) objFromJson13);
                upiProfileDefaultBank13.setVirtualAddress(stringExtra2114);
                PaytmSDK paytmSDK51117 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK51117);
                paytmSDK51117.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson13.toJson(upiProfileDefaultBank13), stringExtra8);
                Unit unit31111111111119 = Unit.INSTANCE;
            } else {
                paytmSDK16 = nativeSDKHelper.paytmSDK;
                if (paytmSDK16 != null) {
                    paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                    Unit unit419 = Unit.INSTANCE;
                }
            }
            net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
            DirectPaymentBL.getInstance().setPennyDropFlow(false);
            DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
            sDKUtils = SDKUtils.INSTANCE;
            if (sDKUtils.IsOlderPrefCleared()) {
                sDKUtils.clearSharedPrefOnBackgroundCoroutine();
                sDKUtils.setOlderPrefCleared();
            }
        }
        PaytmSDK paytmSDKForDeferredCheckout8 = nativeSDKHelper.getPaytmSDKForDeferredCheckout(stringExtra, str21);
        nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout8;
        Intrinsics.checkNotNull(paytmSDKForDeferredCheckout8);
        paytmSDKForDeferredCheckout8.setRequestClient(p594te.MY3jR.ivfTYNl());
        PaytmSDK paytmSDK51118 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK51118);
        paytmSDK51118.setSubventionProvider(p594te.MY3jR.mTWLV());
        PaytmSDK paytmSDK51119 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK51119);
        paytmSDK51119.setTotalCashBackAmount(intent.getDoubleExtra("Cashback", 0.0d));
        Unit unit4110 = Unit.INSTANCE;
        str14 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
        str11 = str3;
        z14 = booleanExtra2;
        str13 = stringExtra16;
        if (subventionProvider != 0) {
            paytmSDK20.setSubventionProvider(subventionProvider);
            Unit unit111111125 = Unit.INSTANCE;
        }
        stringExtra4 = intent.getStringExtra("appInvokeFrom");
        paytmSDK = nativeSDKHelper.paytmSDK;
        if (paytmSDK != null) {
            paytmSDK.setAppInvokeFrom(stringExtra4);
            Unit unit211111111111110 = Unit.INSTANCE;
        }
        paytmSDK2 = nativeSDKHelper.paytmSDK;
        if (paytmSDK2 != null) {
            paytmSDK2.setIsBankOfferNew(isBankOfferNew);
            Unit unit211111111111111 = Unit.INSTANCE;
        }
        if (reviewViewListener != null) {
            paytmSDK19.setCommonReviewViewListener(reviewViewListener);
            Unit unit211111111111112 = Unit.INSTANCE;
        }
        paytmSDK3 = nativeSDKHelper.paytmSDK;
        if (paytmSDK3 != null) {
            paytmSDK3.setIsAOAMerchant(booleanExtra9);
            Unit unit211111111111113 = Unit.INSTANCE;
        }
        paytmSDK4 = nativeSDKHelper.paytmSDK;
        if (paytmSDK4 != null) {
            paytmSDK4.setMerchantType(str4);
            Unit unit211111111111114 = Unit.INSTANCE;
        }
        paytmSDK5 = nativeSDKHelper.paytmSDK;
        if (paytmSDK5 != null) {
            paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
            Unit unit211111111111115 = Unit.INSTANCE;
        }
        paytmSDK6 = nativeSDKHelper.paytmSDK;
        if (paytmSDK6 != null) {
            z16 = false;
            paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
            Unit unit211111111111116 = Unit.INSTANCE;
        } else {
            z16 = false;
        }
        paytmSDK7 = nativeSDKHelper.paytmSDK;
        if (paytmSDK7 != null) {
            paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
            Unit unit211111111111117 = Unit.INSTANCE;
        }
        str15 = str20;
        if (intent.hasExtra(str15)) {
            paytmSDK18.setPromoContext(intent.getStringExtra(str15));
            Unit unit211111111111118 = Unit.INSTANCE;
        }
        nativeSDKInteractor = new NativeSDKInteractor();
        z17 = z12;
        upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
        upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
        paytmSDK8 = nativeSDKHelper.paytmSDK;
        if (paytmSDK8 != null) {
            paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
            Unit unit211111111111119 = Unit.INSTANCE;
        }
        NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
        LastUpiTxnHelper lastUpiTxnHelper14 = LastUpiTxnHelper.INSTANCE;
        QLaNltKD.MY3jR mY3jR14 = QLaNltKD.eszJ2B0a;
        Context applicationContext14 = nativeSDKHelper.activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext14, "getApplicationContext(...)");
        lastUpiTxnHelper14.setPrefWrapperMT(mY3jR14.aXYSYCVY(applicationContext14));
        paytmSDK9 = nativeSDKHelper.paytmSDK;
        if (paytmSDK9 != null) {
            paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
            Unit unit311111111111110 = Unit.INSTANCE;
        }
        paytmSDK10 = nativeSDKHelper.paytmSDK;
        if (paytmSDK10 != null) {
            paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
            Unit unit311111111111111 = Unit.INSTANCE;
        }
        PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
        UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
        paytmSDK11 = nativeSDKHelper.paytmSDK;
        if (paytmSDK11 != null) {
            paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
            Unit unit311111111111112 = Unit.INSTANCE;
        }
        serializableExtra = intent.getSerializableExtra("extraParams");
        if (serializableExtra != null) {
            PaytmSDK paytmSDK31111111111119 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK31111111111119);
            paytmSDK31111111111119.setExtraParamsFromSdk((HashMap) serializableExtra);
            Unit unit311111111111113 = Unit.INSTANCE;
        }
        PaytmSDK paytmSDK311111111111110 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK311111111111110);
        paytmSDK311111111111110.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
        PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
        strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
        if (TextUtils.isEmpty(strFk0tr)) {
            strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
        }
        String str313 = strFk0tr;
        boolean booleanExtra1110 = intent.getBooleanExtra("native_plus_enabled", false);
        PaytmSDK paytmSDK311111111111111 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK311111111111111);
        paytmSDK311111111111111.setNativePlusEnabled(booleanExtra1110);
        PaytmSDK paytmSDK311111111111112 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK311111111111112);
        z18 = z14;
        paytmSDK311111111111112.setIsFromAllInOneSDK(z18);
        str16 = str22;
        if (str16 != null) {
            PaytmSDK paytmSDK311111111111113 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK311111111111113);
            paytmSDK311111111111113.setCheckoutProduct(str16);
        }
        if (z18) {
            PaytmSDK paytmSDK311111111111114 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK311111111111114);
            paytmSDK311111111111114.setAioSDKVersion(str19);
        }
        str17 = str23;
        if (str17 != null) {
            PaytmSDK paytmSDK311111111111115 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK311111111111115);
            paytmSDK311111111111115.setCustomUISDKVersion(str17);
        }
        str18 = str;
        if (str18 != null) {
            PaytmSDK paytmSDK311111111111116 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK311111111111116);
            paytmSDK311111111111116.setAppInvokeUrl(str18);
        }
        if (booleanExtra8) {
            PaytmSDK paytmSDK311111111111117 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK311111111111117);
            paytmSDK311111111111117.setTransparentAppInvoke(false);
        } else {
            PaytmSDK paytmSDK311111111111118 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK311111111111118);
            paytmSDK311111111111118.setTransparentAppInvoke(false);
        }
        PaytmSDK paytmSDK411111111111110 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK411111111111110);
        paytmSDK411111111111110.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
        PaytmSDK paytmSDK411111111111111 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK411111111111111);
        paytmSDK411111111111111.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
        PaytmSDK paytmSDK411111111111112 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK411111111111112);
        paytmSDK411111111111112.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str313, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
        PaytmSDK paytmSDK411111111111113 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK411111111111113);
        paytmSDK411111111111113.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str313);
        PaytmSDK paytmSDK411111111111114 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK411111111111114);
        paytmSDK411111111111114.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
        paytmSDK12 = nativeSDKHelper.paytmSDK;
        if (paytmSDK12 != null) {
            paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
            Unit unit311111111111114 = Unit.INSTANCE;
        }
        paytmSDK13 = nativeSDKHelper.paytmSDK;
        if (paytmSDK13 != null) {
            paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
            Unit unit311111111111115 = Unit.INSTANCE;
        }
        C6.AAnYcst aAnYcstAXYSYCVY14 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
        PaytmSDK paytmSDK411111111111115 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK411111111111115);
        paytmSDK411111111111115.setEnablePaytmAssist(aAnYcstAXYSYCVY14.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
        if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
            if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                paytmSDK17 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK17);
                activity2 = nativeSDKHelper.activity;
                i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
            } else {
                paytmSDK17 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK17);
                activity2 = nativeSDKHelper.activity;
                i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
            }
            paytmSDK17.setHeaderLabelText(activity2.getString(i11));
        }
        PaytmSDK paytmSDK411111111111116 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK411111111111116);
        paytmSDK411111111111116.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
            @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
            public final void finishActivity() {
                NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
            }
        });
        PaytmSDK paytmSDK411111111111117 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK411111111111117);
        paytmSDK411111111111117.setIsRetryTransaction(isRetryFlow);
        PaytmSDK paytmSDK411111111111118 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK411111111111118);
        paytmSDK411111111111118.setRetryErrorMsg(errorMsg);
        if (booleanExtra7) {
        }
        paytmSDK14 = nativeSDKHelper.paytmSDK;
        if (paytmSDK14 != null) {
            paytmSDK14.setIsOffus(z19, z17);
            Unit unit311111111111116 = Unit.INSTANCE;
        }
        if (p480pl.MY3jR.mTWLV()) {
            server2 = Server.STAGING;
        } else {
            server2 = Server.PRODUCTION;
        }
        PaytmSDK.setServer(server2);
        paytmSDK15 = nativeSDKHelper.paytmSDK;
        if (paytmSDK15 != null) {
            paytmSDK15.setVerticalAdditionalInfo(str13);
            Unit unit311111111111117 = Unit.INSTANCE;
        }
        if (nativeSDKHelper.isBankOffer) {
            PaytmSDK paytmSDK411111111111119 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK411111111111119);
            paytmSDK411111111111119.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                public final void finishActivity() {
                    NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                }
            });
            PaytmSDK paytmSDK511110 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK511110);
            paytmSDK511110.startTransactionOrFlow();
            Unit unit311111111111118 = Unit.INSTANCE;
        } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
            if (upiResultIntent != null) {
                intent2 = upiResultIntent;
                stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
            } else {
                intent2 = upiResultIntent;
                stringExtra5 = str5;
            }
            if (intent2 != null) {
                stringExtra6 = intent2.getStringExtra("seq_no");
            } else {
                stringExtra6 = str5;
            }
            if (intent2 != null) {
                stringExtra7 = intent2.getStringExtra("device_id");
            } else {
                stringExtra7 = str5;
            }
            String stringExtra2116 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
            String stringExtra2117 = intent.getStringExtra("upi_bankAccount_details_json");
            Gson gson14 = new Gson();
            Object objFromJson14 = gson14.fromJson(stringExtra2117, (Class<Object>) BankAccountDetails.BankAccount.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson14, "fromJson(...)");
            UpiProfileDefaultBank upiProfileDefaultBank14 = new UpiProfileDefaultBank();
            upiProfileDefaultBank14.setDebitBank((BankAccountDetails.BankAccount) objFromJson14);
            upiProfileDefaultBank14.setVirtualAddress(stringExtra2116);
            PaytmSDK paytmSDK511111 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK511111);
            paytmSDK511111.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson14.toJson(upiProfileDefaultBank14), stringExtra8);
            Unit unit311111111111119 = Unit.INSTANCE;
        } else {
            paytmSDK16 = nativeSDKHelper.paytmSDK;
            if (paytmSDK16 != null) {
                paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                Unit unit4111 = Unit.INSTANCE;
            }
        }
        net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
        DirectPaymentBL.getInstance().setPennyDropFlow(false);
        DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
        sDKUtils = SDKUtils.INSTANCE;
        if (sDKUtils.IsOlderPrefCleared()) {
            sDKUtils.clearSharedPrefOnBackgroundCoroutine();
            sDKUtils.setOlderPrefCleared();
        }
        booleanExtra9 = true;
        if (booleanExtra9) {
            Object obj9 = gTMHashMap.get(SDKConstants.PG_KEY_ROUTER_BASEURL);
            Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Any");
            gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, obj9);
            str5 = null;
            z11 = false;
        } else {
            if (StringsKt.equals(str4, "O", true)) {
                if (booleanExtra8) {
                    str5 = null;
                    i10 = 2;
                    z11 = false;
                    if (!StringsKt.equals$default(str4, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, false, 2, null)) {
                    }
                } else {
                    str5 = null;
                    i10 = 2;
                    z11 = false;
                }
                if (StringsKt.equals$default(str4, "", z11, i10, str5)) {
                }
            } else {
                str5 = null;
                z11 = false;
            }
            gTMHashMap.put(SDKConstants.PG_KEY_APP_BASEURL, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_SECUREGW_BASE_URL));
        }
        boolean booleanExtra1111 = intent.getBooleanExtra("isOffusAppInvokeFlow", z11);
        NativeSdkPrefTraceHelper nativeSdkPrefTraceHelper8 = NativeSdkPrefTraceHelper.INSTANCE;
        nativeSdkPrefTraceHelper8.putNativeSDK_GTM_Atrributes("isNewAppInvoke", String.valueOf(nativeSDKHelper.isNewAppInvoke));
        nativeSdkPrefTraceHelper8.putNativeSDK_GTM_Atrributes("isFromAllInOne", String.valueOf(booleanExtra2));
        nativeSdkPrefTraceHelper8.putNativeSDK_GTM_Atrributes("isAOAMerchant", String.valueOf(booleanExtra9));
        nativeSdkPrefTraceHelper8.putNativeSDK_GTM_Atrributes("isOffusAppInvoke", String.valueOf(booleanExtra1111));
        nativeSdkPrefTraceHelper8.putNativeSDK_GTM_Atrributes("isLinkPayment", String.valueOf(booleanExtra8));
        nativeSdkPrefTraceHelper8.stopSDK_GTM_Init_Trace(true);
        String strRjljd6i8 = ZQB7k.eszJ2B0a.rjljd6i(jSONObject);
        if (TextUtils.isEmpty(strRjljd6i8)) {
        }
        if (booleanExtra7) {
        }
        DirectPaymentBL.getInstance().setStaticQrFlow(booleanExtra5);
        str7 = stringExtra15;
        if (StringsKt.equals("Shopping_cart", str7, true)) {
            str8 = stringExtra;
            if (booleanExtra) {
                activity = nativeSDKHelper.activity;
                Intrinsics.checkNotNull(str6);
                cJRRechargeCart3 = cJRRechargeCart2;
                if (!ZQB7k.yxejkub(activity, str6, cJRRechargeCart3, true)) {
                    if (StringsKt.equals("channel", str7, true)) {
                        nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                        Unit unit1111111111118 = Unit.INSTANCE;
                    } else {
                        if (intent.hasExtra("isDeferredCheckoutEnable")) {
                            booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                        } else {
                            booleanExtra3 = false;
                        }
                        if (GTMLoader.pGHyP().ygu2r()) {
                            str10 = str3;
                            stringExtra3 = intent.getStringExtra(str10);
                            str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                            z13 = true;
                            if (StringsKt.equals(str9, stringExtra3, true)) {
                                nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                                UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                                if (requestClient != null) {
                                    PaytmSDK paytmSDK2111111111 = nativeSDKHelper.paytmSDK;
                                    Intrinsics.checkNotNull(paytmSDK2111111111);
                                    paytmSDK2111111111.setRequestClient(requestClient);
                                    UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                                }
                                Unit unit1111111111119 = Unit.INSTANCE;
                            }
                            str11 = str10;
                            str14 = str9;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                        } else {
                            str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                            str10 = str3;
                            z13 = true;
                        }
                        if (booleanExtra3) {
                            paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                            if (requestClient != null) {
                                Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                                paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                            }
                            Unit unit11111111111110 = Unit.INSTANCE;
                            str11 = str10;
                            str14 = str9;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                        } else {
                            if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                                Activity activity11114 = nativeSDKHelper.activity;
                                Intrinsics.checkNotNull(str8);
                                Double dValueOf11111 = Double.valueOf(str8);
                                Intrinsics.checkNotNullExpressionValue(dValueOf11111, "valueOf(...)");
                                str12 = str9;
                                str22 = str22;
                                str = str;
                                str2 = str2;
                                str23 = str23;
                                booleanExtra9 = booleanExtra9;
                                str11 = str10;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                                str5 = str5;
                                booleanExtra5 = booleanExtra5;
                                PaytmSDK paytmSDK2111111112 = new PaytmSDK(activity11114, stringExtra14, true, dValueOf11111.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                                nativeSDKHelper.paytmSDK = paytmSDK2111111112;
                                paytmSDK2111111112.setIsAppInvoke(z13);
                                Unit unit11111111111111 = Unit.INSTANCE;
                            } else {
                                str5 = str5;
                                str11 = str10;
                                str12 = str9;
                                booleanExtra5 = booleanExtra5;
                                str22 = str22;
                                str = str;
                                str2 = str2;
                                str23 = str23;
                                booleanExtra9 = booleanExtra9;
                                z14 = booleanExtra2;
                                str13 = stringExtra16;
                                z15 = z13;
                                if (booleanExtra8) {
                                    PaytmSDK paytmSDK2111111113 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                    nativeSDKHelper = nativeSDKHelper;
                                    nativeSDKHelper.paytmSDK = paytmSDK2111111113;
                                    paytmSDK2111111113.setIsAppInvoke(z15);
                                    Unit unit11111111111112 = Unit.INSTANCE;
                                } else {
                                    Activity activity11115 = nativeSDKHelper.activity;
                                    String string112 = jSONObject3.toString();
                                    Intrinsics.checkNotNull(str8);
                                    Double dValueOf11112 = Double.valueOf(str8);
                                    Intrinsics.checkNotNullExpressionValue(dValueOf11112, "valueOf(...)");
                                    double dDoubleValue111 = dValueOf11112.doubleValue();
                                    String stringExtra1117 = intent.getStringExtra("mid");
                                    String str211115 = nativeSDKHelper.orderId;
                                    String str211116 = nativeSDKHelper.mVerticalName;
                                    if (p480pl.MY3jR.mTWLV()) {
                                        server = Server.STAGING;
                                    } else {
                                        server = Server.PRODUCTION;
                                    }
                                    Server server113 = server;
                                    str4 = str4;
                                    z12 = z12;
                                    str20 = str20;
                                    booleanExtra7 = booleanExtra7;
                                    str14 = str12;
                                    PaytmSDK paytmSDK2111111114 = new PaytmSDK(booleanExtra7, activity11115, string112, this, dDoubleValue111, stringExtra1117, str211115, "Paytm", str211116, 0, server113, nativeSDKHelper.mLangCode);
                                    nativeSDKHelper = this;
                                    nativeSDKHelper.paytmSDK = paytmSDK2111111114;
                                    Unit unit11111111111113 = Unit.INSTANCE;
                                }
                            }
                            str4 = str4;
                            z12 = z12;
                            str20 = str20;
                            booleanExtra7 = booleanExtra7;
                            str14 = str12;
                        }
                    }
                } else if (StringsKt.equals("channel", str7, true)) {
                    nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                    Unit unit11111111111114 = Unit.INSTANCE;
                } else {
                    if (intent.hasExtra("isDeferredCheckoutEnable")) {
                        booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                    } else {
                        booleanExtra3 = false;
                    }
                    if (GTMLoader.pGHyP().ygu2r()) {
                        str10 = str3;
                        stringExtra3 = intent.getStringExtra(str10);
                        str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                        z13 = true;
                        if (StringsKt.equals(str9, stringExtra3, true)) {
                            nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                            UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                            if (requestClient != null) {
                                PaytmSDK paytmSDK2111111115 = nativeSDKHelper.paytmSDK;
                                Intrinsics.checkNotNull(paytmSDK2111111115);
                                paytmSDK2111111115.setRequestClient(requestClient);
                                UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                            }
                            Unit unit11111111111115 = Unit.INSTANCE;
                        }
                        str11 = str10;
                        str14 = str9;
                        z14 = booleanExtra2;
                        str13 = stringExtra16;
                    } else {
                        str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                        str10 = str3;
                        z13 = true;
                    }
                    if (booleanExtra3) {
                        paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                        nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                        if (requestClient != null) {
                            Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                            paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                        }
                        Unit unit11111111111116 = Unit.INSTANCE;
                        str11 = str10;
                        str14 = str9;
                        z14 = booleanExtra2;
                        str13 = stringExtra16;
                    } else {
                        if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                            Activity activity11116 = nativeSDKHelper.activity;
                            Intrinsics.checkNotNull(str8);
                            Double dValueOf11113 = Double.valueOf(str8);
                            Intrinsics.checkNotNullExpressionValue(dValueOf11113, "valueOf(...)");
                            str12 = str9;
                            str22 = str22;
                            str = str;
                            str2 = str2;
                            str23 = str23;
                            booleanExtra9 = booleanExtra9;
                            str11 = str10;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                            str5 = str5;
                            booleanExtra5 = booleanExtra5;
                            PaytmSDK paytmSDK2111111116 = new PaytmSDK(activity11116, stringExtra14, true, dValueOf11113.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                            nativeSDKHelper.paytmSDK = paytmSDK2111111116;
                            paytmSDK2111111116.setIsAppInvoke(z13);
                            Unit unit11111111111117 = Unit.INSTANCE;
                        } else {
                            str5 = str5;
                            str11 = str10;
                            str12 = str9;
                            booleanExtra5 = booleanExtra5;
                            str22 = str22;
                            str = str;
                            str2 = str2;
                            str23 = str23;
                            booleanExtra9 = booleanExtra9;
                            z14 = booleanExtra2;
                            str13 = stringExtra16;
                            z15 = z13;
                            if (booleanExtra8) {
                                PaytmSDK paytmSDK2111111117 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                                nativeSDKHelper = nativeSDKHelper;
                                nativeSDKHelper.paytmSDK = paytmSDK2111111117;
                                paytmSDK2111111117.setIsAppInvoke(z15);
                                Unit unit11111111111118 = Unit.INSTANCE;
                            } else {
                                Activity activity11117 = nativeSDKHelper.activity;
                                String string113 = jSONObject3.toString();
                                Intrinsics.checkNotNull(str8);
                                Double dValueOf11114 = Double.valueOf(str8);
                                Intrinsics.checkNotNullExpressionValue(dValueOf11114, "valueOf(...)");
                                double dDoubleValue112 = dValueOf11114.doubleValue();
                                String stringExtra1118 = intent.getStringExtra("mid");
                                String str211117 = nativeSDKHelper.orderId;
                                String str211118 = nativeSDKHelper.mVerticalName;
                                if (p480pl.MY3jR.mTWLV()) {
                                    server = Server.STAGING;
                                } else {
                                    server = Server.PRODUCTION;
                                }
                                Server server114 = server;
                                str4 = str4;
                                z12 = z12;
                                str20 = str20;
                                booleanExtra7 = booleanExtra7;
                                str14 = str12;
                                PaytmSDK paytmSDK2111111118 = new PaytmSDK(booleanExtra7, activity11117, string113, this, dDoubleValue112, stringExtra1118, str211117, "Paytm", str211118, 0, server114, nativeSDKHelper.mLangCode);
                                nativeSDKHelper = this;
                                nativeSDKHelper.paytmSDK = paytmSDK2111111118;
                                Unit unit11111111111119 = Unit.INSTANCE;
                            }
                        }
                        str4 = str4;
                        z12 = z12;
                        str20 = str20;
                        booleanExtra7 = booleanExtra7;
                        str14 = str12;
                    }
                }
            } else if (StringsKt.equals("channel", str7, true)) {
                nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                Unit unit111111111111110 = Unit.INSTANCE;
            } else {
                if (intent.hasExtra("isDeferredCheckoutEnable")) {
                    booleanExtra3 = intent.getBooleanExtra("isDeferredCheckoutEnable", false);
                } else {
                    booleanExtra3 = false;
                }
                if (GTMLoader.pGHyP().ygu2r()) {
                    str10 = str3;
                    stringExtra3 = intent.getStringExtra(str10);
                    str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                    z13 = true;
                    if (StringsKt.equals(str9, stringExtra3, true)) {
                        nativeSDKHelper.paytmSDK = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                        UvR31Td.rjljd6i(str24, "addmoney:setting deferred client " + requestClient);
                        if (requestClient != null) {
                            PaytmSDK paytmSDK2111111119 = nativeSDKHelper.paytmSDK;
                            Intrinsics.checkNotNull(paytmSDK2111111119);
                            paytmSDK2111111119.setRequestClient(requestClient);
                            UvR31Td.rjljd6i(str24, "addmoney:deferred client set");
                        }
                        Unit unit111111111111111 = Unit.INSTANCE;
                    }
                    str11 = str10;
                    str14 = str9;
                    z14 = booleanExtra2;
                    str13 = stringExtra16;
                } else {
                    str9 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
                    str10 = str3;
                    z13 = true;
                }
                if (booleanExtra3) {
                    paytmSDKForDeferredCheckout = nativeSDKHelper.getPaytmSDKForDeferredCheckout(str8, str21);
                    nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout;
                    if (requestClient != null) {
                        Intrinsics.checkNotNull(paytmSDKForDeferredCheckout);
                        paytmSDKForDeferredCheckout.setRequestClient(requestClient);
                    }
                    Unit unit111111111111112 = Unit.INSTANCE;
                    str11 = str10;
                    str14 = str9;
                    z14 = booleanExtra2;
                    str13 = stringExtra16;
                } else {
                    if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                        Activity activity11118 = nativeSDKHelper.activity;
                        Intrinsics.checkNotNull(str8);
                        Double dValueOf11115 = Double.valueOf(str8);
                        Intrinsics.checkNotNullExpressionValue(dValueOf11115, "valueOf(...)");
                        str12 = str9;
                        str22 = str22;
                        str = str;
                        str2 = str2;
                        str23 = str23;
                        booleanExtra9 = booleanExtra9;
                        str11 = str10;
                        z14 = booleanExtra2;
                        str13 = stringExtra16;
                        str5 = str5;
                        booleanExtra5 = booleanExtra5;
                        PaytmSDK paytmSDK21111111110 = new PaytmSDK(activity11118, stringExtra14, true, dValueOf11115.doubleValue(), str21, nativeSDKHelper.orderId, nativeSDKHelper.mVerticalName, nativeSDKHelper, nativeSDKHelper.mLangCode);
                        nativeSDKHelper.paytmSDK = paytmSDK21111111110;
                        paytmSDK21111111110.setIsAppInvoke(z13);
                        Unit unit111111111111113 = Unit.INSTANCE;
                    } else {
                        str5 = str5;
                        str11 = str10;
                        str12 = str9;
                        booleanExtra5 = booleanExtra5;
                        str22 = str22;
                        str = str;
                        str2 = str2;
                        str23 = str23;
                        booleanExtra9 = booleanExtra9;
                        z14 = booleanExtra2;
                        str13 = stringExtra16;
                        z15 = z13;
                        if (booleanExtra8) {
                            PaytmSDK paytmSDK21111111111 = new PaytmSDK(nativeSDKHelper.activity, intent.getStringExtra(SDKConstants.KEY_LINKID), intent.getStringExtra(SDKConstants.KEY_LINK_NAME), p497q7.LNd998w.d3penA(nativeSDKHelper.activity), p497q7.LNd998w.iQPti(nativeSDKHelper.activity) ^ z15, intent.getStringExtra(SDKConstants.KEY_LINK_QUERY), nativeSDKHelper.orderId, stringExtra14, str8, nativeSDKHelper);
                            nativeSDKHelper = nativeSDKHelper;
                            nativeSDKHelper.paytmSDK = paytmSDK21111111111;
                            paytmSDK21111111111.setIsAppInvoke(z15);
                            Unit unit111111111111114 = Unit.INSTANCE;
                        } else {
                            Activity activity11119 = nativeSDKHelper.activity;
                            String string114 = jSONObject3.toString();
                            Intrinsics.checkNotNull(str8);
                            Double dValueOf11116 = Double.valueOf(str8);
                            Intrinsics.checkNotNullExpressionValue(dValueOf11116, "valueOf(...)");
                            double dDoubleValue113 = dValueOf11116.doubleValue();
                            String stringExtra1119 = intent.getStringExtra("mid");
                            String str211119 = nativeSDKHelper.orderId;
                            String str2111110 = nativeSDKHelper.mVerticalName;
                            if (p480pl.MY3jR.mTWLV()) {
                                server = Server.STAGING;
                            } else {
                                server = Server.PRODUCTION;
                            }
                            Server server115 = server;
                            str4 = str4;
                            z12 = z12;
                            str20 = str20;
                            booleanExtra7 = booleanExtra7;
                            str14 = str12;
                            PaytmSDK paytmSDK21111111112 = new PaytmSDK(booleanExtra7, activity11119, string114, this, dDoubleValue113, stringExtra1119, str211119, "Paytm", str2111110, 0, server115, nativeSDKHelper.mLangCode);
                            nativeSDKHelper = this;
                            nativeSDKHelper.paytmSDK = paytmSDK21111111112;
                            Unit unit111111111111115 = Unit.INSTANCE;
                        }
                    }
                    str4 = str4;
                    z12 = z12;
                    str20 = str20;
                    booleanExtra7 = booleanExtra7;
                    str14 = str12;
                }
            }
            if (subventionProvider != 0) {
                paytmSDK20.setSubventionProvider(subventionProvider);
                Unit unit111111126 = Unit.INSTANCE;
            }
            stringExtra4 = intent.getStringExtra("appInvokeFrom");
            paytmSDK = nativeSDKHelper.paytmSDK;
            if (paytmSDK != null) {
                paytmSDK.setAppInvokeFrom(stringExtra4);
                Unit unit2111111111111110 = Unit.INSTANCE;
            }
            paytmSDK2 = nativeSDKHelper.paytmSDK;
            if (paytmSDK2 != null) {
                paytmSDK2.setIsBankOfferNew(isBankOfferNew);
                Unit unit2111111111111111 = Unit.INSTANCE;
            }
            if (reviewViewListener != null) {
                paytmSDK19.setCommonReviewViewListener(reviewViewListener);
                Unit unit2111111111111112 = Unit.INSTANCE;
            }
            paytmSDK3 = nativeSDKHelper.paytmSDK;
            if (paytmSDK3 != null) {
                paytmSDK3.setIsAOAMerchant(booleanExtra9);
                Unit unit2111111111111113 = Unit.INSTANCE;
            }
            paytmSDK4 = nativeSDKHelper.paytmSDK;
            if (paytmSDK4 != null) {
                paytmSDK4.setMerchantType(str4);
                Unit unit2111111111111114 = Unit.INSTANCE;
            }
            paytmSDK5 = nativeSDKHelper.paytmSDK;
            if (paytmSDK5 != null) {
                paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
                Unit unit2111111111111115 = Unit.INSTANCE;
            }
            paytmSDK6 = nativeSDKHelper.paytmSDK;
            if (paytmSDK6 != null) {
                z16 = false;
                paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
                Unit unit2111111111111116 = Unit.INSTANCE;
            } else {
                z16 = false;
            }
            paytmSDK7 = nativeSDKHelper.paytmSDK;
            if (paytmSDK7 != null) {
                paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
                Unit unit2111111111111117 = Unit.INSTANCE;
            }
            str15 = str20;
            if (intent.hasExtra(str15)) {
                paytmSDK18.setPromoContext(intent.getStringExtra(str15));
                Unit unit2111111111111118 = Unit.INSTANCE;
            }
            nativeSDKInteractor = new NativeSDKInteractor();
            z17 = z12;
            upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
            upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
            paytmSDK8 = nativeSDKHelper.paytmSDK;
            if (paytmSDK8 != null) {
                paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
                Unit unit2111111111111119 = Unit.INSTANCE;
            }
            NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
            LastUpiTxnHelper lastUpiTxnHelper15 = LastUpiTxnHelper.INSTANCE;
            QLaNltKD.MY3jR mY3jR15 = QLaNltKD.eszJ2B0a;
            Context applicationContext15 = nativeSDKHelper.activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext15, "getApplicationContext(...)");
            lastUpiTxnHelper15.setPrefWrapperMT(mY3jR15.aXYSYCVY(applicationContext15));
            paytmSDK9 = nativeSDKHelper.paytmSDK;
            if (paytmSDK9 != null) {
                paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
                Unit unit3111111111111110 = Unit.INSTANCE;
            }
            paytmSDK10 = nativeSDKHelper.paytmSDK;
            if (paytmSDK10 != null) {
                paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
                Unit unit3111111111111111 = Unit.INSTANCE;
            }
            PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
            UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
            paytmSDK11 = nativeSDKHelper.paytmSDK;
            if (paytmSDK11 != null) {
                paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
                Unit unit3111111111111112 = Unit.INSTANCE;
            }
            serializableExtra = intent.getSerializableExtra("extraParams");
            if (serializableExtra != null) {
                PaytmSDK paytmSDK311111111111119 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK311111111111119);
                paytmSDK311111111111119.setExtraParamsFromSdk((HashMap) serializableExtra);
                Unit unit3111111111111113 = Unit.INSTANCE;
            }
            PaytmSDK paytmSDK3111111111111110 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK3111111111111110);
            paytmSDK3111111111111110.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
            PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
            strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
            if (TextUtils.isEmpty(strFk0tr)) {
                strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
            }
            String str314 = strFk0tr;
            boolean booleanExtra1112 = intent.getBooleanExtra("native_plus_enabled", false);
            PaytmSDK paytmSDK3111111111111111 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK3111111111111111);
            paytmSDK3111111111111111.setNativePlusEnabled(booleanExtra1112);
            PaytmSDK paytmSDK3111111111111112 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK3111111111111112);
            z18 = z14;
            paytmSDK3111111111111112.setIsFromAllInOneSDK(z18);
            str16 = str22;
            if (str16 != null) {
                PaytmSDK paytmSDK3111111111111113 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111111111113);
                paytmSDK3111111111111113.setCheckoutProduct(str16);
            }
            if (z18) {
                PaytmSDK paytmSDK3111111111111114 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111111111114);
                paytmSDK3111111111111114.setAioSDKVersion(str19);
            }
            str17 = str23;
            if (str17 != null) {
                PaytmSDK paytmSDK3111111111111115 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111111111115);
                paytmSDK3111111111111115.setCustomUISDKVersion(str17);
            }
            str18 = str;
            if (str18 != null) {
                PaytmSDK paytmSDK3111111111111116 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111111111116);
                paytmSDK3111111111111116.setAppInvokeUrl(str18);
            }
            if (booleanExtra8) {
                PaytmSDK paytmSDK3111111111111117 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111111111117);
                paytmSDK3111111111111117.setTransparentAppInvoke(false);
            } else {
                PaytmSDK paytmSDK3111111111111118 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK3111111111111118);
                paytmSDK3111111111111118.setTransparentAppInvoke(false);
            }
            PaytmSDK paytmSDK4111111111111110 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111111110);
            paytmSDK4111111111111110.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
            PaytmSDK paytmSDK4111111111111111 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111111111);
            paytmSDK4111111111111111.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
            PaytmSDK paytmSDK4111111111111112 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111111112);
            paytmSDK4111111111111112.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str314, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
            PaytmSDK paytmSDK4111111111111113 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111111113);
            paytmSDK4111111111111113.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str314);
            PaytmSDK paytmSDK4111111111111114 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111111114);
            paytmSDK4111111111111114.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
            paytmSDK12 = nativeSDKHelper.paytmSDK;
            if (paytmSDK12 != null) {
                paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
                Unit unit3111111111111114 = Unit.INSTANCE;
            }
            paytmSDK13 = nativeSDKHelper.paytmSDK;
            if (paytmSDK13 != null) {
                paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
                Unit unit3111111111111115 = Unit.INSTANCE;
            }
            C6.AAnYcst aAnYcstAXYSYCVY15 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
            PaytmSDK paytmSDK4111111111111115 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111111115);
            paytmSDK4111111111111115.setEnablePaytmAssist(aAnYcstAXYSYCVY15.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
            if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
                if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                    paytmSDK17 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK17);
                    activity2 = nativeSDKHelper.activity;
                    i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
                } else {
                    paytmSDK17 = nativeSDKHelper.paytmSDK;
                    Intrinsics.checkNotNull(paytmSDK17);
                    activity2 = nativeSDKHelper.activity;
                    i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
                }
                paytmSDK17.setHeaderLabelText(activity2.getString(i11));
            }
            PaytmSDK paytmSDK4111111111111116 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111111116);
            paytmSDK4111111111111116.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
                @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
                public final void finishActivity() {
                    NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
                }
            });
            PaytmSDK paytmSDK4111111111111117 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111111117);
            paytmSDK4111111111111117.setIsRetryTransaction(isRetryFlow);
            PaytmSDK paytmSDK4111111111111118 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK4111111111111118);
            paytmSDK4111111111111118.setRetryErrorMsg(errorMsg);
            if (booleanExtra7) {
            }
            paytmSDK14 = nativeSDKHelper.paytmSDK;
            if (paytmSDK14 != null) {
                paytmSDK14.setIsOffus(z19, z17);
                Unit unit3111111111111116 = Unit.INSTANCE;
            }
            if (p480pl.MY3jR.mTWLV()) {
                server2 = Server.STAGING;
            } else {
                server2 = Server.PRODUCTION;
            }
            PaytmSDK.setServer(server2);
            paytmSDK15 = nativeSDKHelper.paytmSDK;
            if (paytmSDK15 != null) {
                paytmSDK15.setVerticalAdditionalInfo(str13);
                Unit unit3111111111111117 = Unit.INSTANCE;
            }
            if (nativeSDKHelper.isBankOffer) {
                PaytmSDK paytmSDK4111111111111119 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK4111111111111119);
                paytmSDK4111111111111119.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                    @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                    public final void finishActivity() {
                        NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                    }
                });
                PaytmSDK paytmSDK511112 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK511112);
                paytmSDK511112.startTransactionOrFlow();
                Unit unit3111111111111118 = Unit.INSTANCE;
            } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
                if (upiResultIntent != null) {
                    intent2 = upiResultIntent;
                    stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
                } else {
                    intent2 = upiResultIntent;
                    stringExtra5 = str5;
                }
                if (intent2 != null) {
                    stringExtra6 = intent2.getStringExtra("seq_no");
                } else {
                    stringExtra6 = str5;
                }
                if (intent2 != null) {
                    stringExtra7 = intent2.getStringExtra("device_id");
                } else {
                    stringExtra7 = str5;
                }
                String stringExtra2118 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
                String stringExtra2119 = intent.getStringExtra("upi_bankAccount_details_json");
                Gson gson15 = new Gson();
                Object objFromJson15 = gson15.fromJson(stringExtra2119, (Class<Object>) BankAccountDetails.BankAccount.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson15, "fromJson(...)");
                UpiProfileDefaultBank upiProfileDefaultBank15 = new UpiProfileDefaultBank();
                upiProfileDefaultBank15.setDebitBank((BankAccountDetails.BankAccount) objFromJson15);
                upiProfileDefaultBank15.setVirtualAddress(stringExtra2118);
                PaytmSDK paytmSDK511113 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK511113);
                paytmSDK511113.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson15.toJson(upiProfileDefaultBank15), stringExtra8);
                Unit unit3111111111111119 = Unit.INSTANCE;
            } else {
                paytmSDK16 = nativeSDKHelper.paytmSDK;
                if (paytmSDK16 != null) {
                    paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                    Unit unit4112 = Unit.INSTANCE;
                }
            }
            net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
            DirectPaymentBL.getInstance().setPennyDropFlow(false);
            DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
            sDKUtils = SDKUtils.INSTANCE;
            if (sDKUtils.IsOlderPrefCleared()) {
                sDKUtils.clearSharedPrefOnBackgroundCoroutine();
                sDKUtils.setOlderPrefCleared();
            }
        }
        PaytmSDK paytmSDKForDeferredCheckout9 = nativeSDKHelper.getPaytmSDKForDeferredCheckout(stringExtra, str21);
        nativeSDKHelper.paytmSDK = paytmSDKForDeferredCheckout9;
        Intrinsics.checkNotNull(paytmSDKForDeferredCheckout9);
        paytmSDKForDeferredCheckout9.setRequestClient(p594te.MY3jR.ivfTYNl());
        PaytmSDK paytmSDK511114 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK511114);
        paytmSDK511114.setSubventionProvider(p594te.MY3jR.mTWLV());
        PaytmSDK paytmSDK511115 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK511115);
        paytmSDK511115.setTotalCashBackAmount(intent.getDoubleExtra("Cashback", 0.0d));
        Unit unit4113 = Unit.INSTANCE;
        str14 = p497q7.SFMiYa.ADD_TO_PAYTM_CASH;
        str11 = str3;
        z14 = booleanExtra2;
        str13 = stringExtra16;
        if (subventionProvider != 0) {
            paytmSDK20.setSubventionProvider(subventionProvider);
            Unit unit111111127 = Unit.INSTANCE;
        }
        stringExtra4 = intent.getStringExtra("appInvokeFrom");
        paytmSDK = nativeSDKHelper.paytmSDK;
        if (paytmSDK != null) {
            paytmSDK.setAppInvokeFrom(stringExtra4);
            Unit unit21111111111111110 = Unit.INSTANCE;
        }
        paytmSDK2 = nativeSDKHelper.paytmSDK;
        if (paytmSDK2 != null) {
            paytmSDK2.setIsBankOfferNew(isBankOfferNew);
            Unit unit21111111111111111 = Unit.INSTANCE;
        }
        if (reviewViewListener != null) {
            paytmSDK19.setCommonReviewViewListener(reviewViewListener);
            Unit unit21111111111111112 = Unit.INSTANCE;
        }
        paytmSDK3 = nativeSDKHelper.paytmSDK;
        if (paytmSDK3 != null) {
            paytmSDK3.setIsAOAMerchant(booleanExtra9);
            Unit unit21111111111111113 = Unit.INSTANCE;
        }
        paytmSDK4 = nativeSDKHelper.paytmSDK;
        if (paytmSDK4 != null) {
            paytmSDK4.setMerchantType(str4);
            Unit unit21111111111111114 = Unit.INSTANCE;
        }
        paytmSDK5 = nativeSDKHelper.paytmSDK;
        if (paytmSDK5 != null) {
            paytmSDK5.setDeviceBindingStatus(net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess());
            Unit unit21111111111111115 = Unit.INSTANCE;
        }
        paytmSDK6 = nativeSDKHelper.paytmSDK;
        if (paytmSDK6 != null) {
            z16 = false;
            paytmSDK6.setPriorityEnabledForOnUs(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_ONUS, false));
            Unit unit21111111111111116 = Unit.INSTANCE;
        } else {
            z16 = false;
        }
        paytmSDK7 = nativeSDKHelper.paytmSDK;
        if (paytmSDK7 != null) {
            paytmSDK7.setPriorityEnableForAppInvokeFull(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PAYMENT_PRIORITY_APPINVOKE_FULL, z16));
            Unit unit21111111111111117 = Unit.INSTANCE;
        }
        str15 = str20;
        if (intent.hasExtra(str15)) {
            paytmSDK18.setPromoContext(intent.getStringExtra(str15));
            Unit unit21111111111111118 = Unit.INSTANCE;
        }
        nativeSDKInteractor = new NativeSDKInteractor();
        z17 = z12;
        upiPushCallbackListener = nativeSDKInteractor.getUpiPushCallbackListener(z17);
        upiWalletCallback = nativeSDKInteractor.getUpiWalletCallback();
        paytmSDK8 = nativeSDKHelper.paytmSDK;
        if (paytmSDK8 != null) {
            paytmSDK8.setUpiPushCallBackListener(upiPushCallbackListener);
            Unit unit21111111111111119 = Unit.INSTANCE;
        }
        NativeSDKInteractor.INSTANCE.registerOrFlowListeners(upiPushCallbackListener, upiWalletCallback);
        LastUpiTxnHelper lastUpiTxnHelper16 = LastUpiTxnHelper.INSTANCE;
        QLaNltKD.MY3jR mY3jR16 = QLaNltKD.eszJ2B0a;
        Context applicationContext16 = nativeSDKHelper.activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext16, "getApplicationContext(...)");
        lastUpiTxnHelper16.setPrefWrapperMT(mY3jR16.aXYSYCVY(applicationContext16));
        paytmSDK9 = nativeSDKHelper.paytmSDK;
        if (paytmSDK9 != null) {
            paytmSDK9.setmBankAuthFlowCallbackListener(nativeSDKInteractor.getBankAuthFlowCallbackListener());
            Unit unit31111111111111110 = Unit.INSTANCE;
        }
        paytmSDK10 = nativeSDKHelper.paytmSDK;
        if (paytmSDK10 != null) {
            paytmSDK10.setmOAuthDeviceBindingCallbackListener(nativeSDKInteractor.getOAuthDeviceBindingCallbackListener());
            Unit unit31111111111111111 = Unit.INSTANCE;
        }
        PaytmSDK.setGtmHelper(nativeSDKInteractor.getGTMHelper());
        UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(nativeSDKHelper.activity);
        paytmSDK11 = nativeSDKHelper.paytmSDK;
        if (paytmSDK11 != null) {
            paytmSDK11.setUpiWalletCallBackListener(upiWalletCallback);
            Unit unit31111111111111112 = Unit.INSTANCE;
        }
        serializableExtra = intent.getSerializableExtra("extraParams");
        if (serializableExtra != null) {
            PaytmSDK paytmSDK3111111111111119 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK3111111111111119);
            paytmSDK3111111111111119.setExtraParamsFromSdk((HashMap) serializableExtra);
            Unit unit31111111111111113 = Unit.INSTANCE;
        }
        PaytmSDK paytmSDK31111111111111110 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK31111111111111110);
        paytmSDK31111111111111110.setCustomerId(p497q7.LNd998w.gOqrBax(nativeSDKHelper.activity));
        PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
        strFk0tr = p497q7.LNd998w.fk0tr(nativeSDKHelper.activity);
        if (TextUtils.isEmpty(strFk0tr)) {
            strFk0tr = p497q7.Lx1jI.iQPti(nativeSDKHelper.activity);
        }
        String str315 = strFk0tr;
        boolean booleanExtra1113 = intent.getBooleanExtra("native_plus_enabled", false);
        PaytmSDK paytmSDK31111111111111111 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK31111111111111111);
        paytmSDK31111111111111111.setNativePlusEnabled(booleanExtra1113);
        PaytmSDK paytmSDK31111111111111112 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK31111111111111112);
        z18 = z14;
        paytmSDK31111111111111112.setIsFromAllInOneSDK(z18);
        str16 = str22;
        if (str16 != null) {
            PaytmSDK paytmSDK31111111111111113 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK31111111111111113);
            paytmSDK31111111111111113.setCheckoutProduct(str16);
        }
        if (z18) {
            PaytmSDK paytmSDK31111111111111114 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK31111111111111114);
            paytmSDK31111111111111114.setAioSDKVersion(str19);
        }
        str17 = str23;
        if (str17 != null) {
            PaytmSDK paytmSDK31111111111111115 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK31111111111111115);
            paytmSDK31111111111111115.setCustomUISDKVersion(str17);
        }
        str18 = str;
        if (str18 != null) {
            PaytmSDK paytmSDK31111111111111116 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK31111111111111116);
            paytmSDK31111111111111116.setAppInvokeUrl(str18);
        }
        if (booleanExtra8) {
            PaytmSDK paytmSDK31111111111111117 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK31111111111111117);
            paytmSDK31111111111111117.setTransparentAppInvoke(false);
        } else {
            PaytmSDK paytmSDK31111111111111118 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK31111111111111118);
            paytmSDK31111111111111118.setTransparentAppInvoke(false);
        }
        PaytmSDK paytmSDK41111111111111110 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK41111111111111110);
        paytmSDK41111111111111110.setMWebAppInvoke(nativeSDKHelper.isMWebAppInvoke);
        PaytmSDK paytmSDK41111111111111111 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK41111111111111111);
        paytmSDK41111111111111111.disableRecording(!p497q7.Lx1jI.ytuWpJ(nativeSDKHelper.activity));
        PaytmSDK paytmSDK41111111111111112 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK41111111111111112);
        paytmSDK41111111111111112.setBankParams(GTMLoader.pGHyP().mO2eijT("pb_rsa_key"), nativeSDKHelper.getAuthorizationValue(), p480pl.MY3jR.zDWsfFRp(), str315, p497q7.LNd998w.d3penA(nativeSDKHelper.activity));
        PaytmSDK paytmSDK41111111111111113 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK41111111111111113);
        paytmSDK41111111111111113.enablePushUpi(p497q7.LNd998w.d3penA(nativeSDKHelper.activity), str315);
        PaytmSDK paytmSDK41111111111111114 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK41111111111111114);
        paytmSDK41111111111111114.setDeviceId(NativeSDKUtility.getDeviceId(nativeSDKHelper.getApplicationContext()));
        paytmSDK12 = nativeSDKHelper.paytmSDK;
        if (paytmSDK12 != null) {
            paytmSDK12.setIsDeviceRooted(net.one97.paytm.controller.MY3jR.eLbhX59K().oZ7qYn());
            Unit unit31111111111111114 = Unit.INSTANCE;
        }
        paytmSDK13 = nativeSDKHelper.paytmSDK;
        if (paytmSDK13 != null) {
            paytmSDK13.setGender(p497q7.Lx1jI.pv6OM(nativeSDKHelper.getApplicationContext()));
            Unit unit31111111111111115 = Unit.INSTANCE;
        }
        C6.AAnYcst aAnYcstAXYSYCVY16 = CPitRVD.eszJ2B0a.aXYSYCVY(nativeSDKHelper.getApplicationContext());
        PaytmSDK paytmSDK41111111111111115 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK41111111111111115);
        paytmSDK41111111111111115.setEnablePaytmAssist(aAnYcstAXYSYCVY16.qLLw0g(p497q7.SFMiYa.PREF_KEY_EASY_PAY, true, true));
        if (StringsKt.equals(str14, intent.getStringExtra(str11), true)) {
            if (intent.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false)) {
                paytmSDK17 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK17);
                activity2 = nativeSDKHelper.activity;
                i11 = net.one97.paytm.R.string.sdk_add_money_gv_title_new;
            } else {
                paytmSDK17 = nativeSDKHelper.paytmSDK;
                Intrinsics.checkNotNull(paytmSDK17);
                activity2 = nativeSDKHelper.activity;
                i11 = net.one97.paytm.R.string.sdk_add_money_wallet_title;
            }
            paytmSDK17.setHeaderLabelText(activity2.getString(i11));
        }
        PaytmSDK paytmSDK41111111111111116 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK41111111111111116);
        paytmSDK41111111111111116.setDeferredCheckoutCallbackListener(new DeferredCheckoutCallbackListener() { // from class: net.one97.paytm.nativesdk.SFMiYa
            @Override // net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener
            public final void finishActivity() {
                NativeSDKHelper.initializeSDK$lambda$3(this.eszJ2B0a);
            }
        });
        PaytmSDK paytmSDK41111111111111117 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK41111111111111117);
        paytmSDK41111111111111117.setIsRetryTransaction(isRetryFlow);
        PaytmSDK paytmSDK41111111111111118 = nativeSDKHelper.paytmSDK;
        Intrinsics.checkNotNull(paytmSDK41111111111111118);
        paytmSDK41111111111111118.setRetryErrorMsg(errorMsg);
        if (booleanExtra7) {
        }
        paytmSDK14 = nativeSDKHelper.paytmSDK;
        if (paytmSDK14 != null) {
            paytmSDK14.setIsOffus(z19, z17);
            Unit unit31111111111111116 = Unit.INSTANCE;
        }
        if (p480pl.MY3jR.mTWLV()) {
            server2 = Server.STAGING;
        } else {
            server2 = Server.PRODUCTION;
        }
        PaytmSDK.setServer(server2);
        paytmSDK15 = nativeSDKHelper.paytmSDK;
        if (paytmSDK15 != null) {
            paytmSDK15.setVerticalAdditionalInfo(str13);
            Unit unit31111111111111117 = Unit.INSTANCE;
        }
        if (nativeSDKHelper.isBankOffer) {
            PaytmSDK paytmSDK41111111111111119 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK41111111111111119);
            paytmSDK41111111111111119.setOrFlowCallbackListener(new OrFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.U080F
                @Override // net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener
                public final void finishActivity() {
                    NativeSDKHelper.initializeSDK$lambda$4(this.eszJ2B0a);
                }
            });
            PaytmSDK paytmSDK511116 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK511116);
            paytmSDK511116.startTransactionOrFlow();
            Unit unit31111111111111118 = Unit.INSTANCE;
        } else if (nativeSDKHelper.isUpiPushExpressSdkFlow) {
            if (upiResultIntent != null) {
                intent2 = upiResultIntent;
                stringExtra5 = intent2.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
            } else {
                intent2 = upiResultIntent;
                stringExtra5 = str5;
            }
            if (intent2 != null) {
                stringExtra6 = intent2.getStringExtra("seq_no");
            } else {
                stringExtra6 = str5;
            }
            if (intent2 != null) {
                stringExtra7 = intent2.getStringExtra("device_id");
            } else {
                stringExtra7 = str5;
            }
            String stringExtra21110 = intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
            String stringExtra21111 = intent.getStringExtra("upi_bankAccount_details_json");
            Gson gson16 = new Gson();
            Object objFromJson16 = gson16.fromJson(stringExtra21111, (Class<Object>) BankAccountDetails.BankAccount.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson16, "fromJson(...)");
            UpiProfileDefaultBank upiProfileDefaultBank16 = new UpiProfileDefaultBank();
            upiProfileDefaultBank16.setDebitBank((BankAccountDetails.BankAccount) objFromJson16);
            upiProfileDefaultBank16.setVirtualAddress(stringExtra21110);
            PaytmSDK paytmSDK511117 = nativeSDKHelper.paytmSDK;
            Intrinsics.checkNotNull(paytmSDK511117);
            paytmSDK511117.startTransactionUpiTokenFlow(stringExtra5, stringExtra6, stringExtra7, gson16.toJson(upiProfileDefaultBank16), stringExtra8);
            Unit unit31111111111111119 = Unit.INSTANCE;
        } else {
            paytmSDK16 = nativeSDKHelper.paytmSDK;
            if (paytmSDK16 != null) {
                paytmSDK16.startTransaction(Long.valueOf(jCurrentTimeMillis));
                Unit unit4114 = Unit.INSTANCE;
            }
        }
        net.one97.paytm.gtm.LNd998w.wsnPLH(SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "wallet", nativeSDKHelper.activity);
        DirectPaymentBL.getInstance().setPennyDropFlow(false);
        DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(false);
        sDKUtils = SDKUtils.INSTANCE;
        if (sDKUtils.IsOlderPrefCleared()) {
            sDKUtils.clearSharedPrefOnBackgroundCoroutine();
            sDKUtils.setOlderPrefCleared();
        }
    }

    /* JADX INFO: renamed from: isOffUsAndNotDeepLink, reason: from getter */
    public final boolean getIsOffUsAndNotDeepLink() {
        return this.isOffUsAndNotDeepLink;
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void logCrashAnalytics(String s10, String s11) {
        UvR31Td.rjljd6i(s10, s11);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void logException(String s10, String s11, Throwable throwable) {
        UvR31Td.rJCQt16(s10, s11, throwable);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void logHawkEyeEvents(String flowName, String uri, String responseTime, int responseCode, String mid, String customMessage, String eventType, Context context) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        if (uri == null) {
            uri = "";
        }
        n1vNRFSd.hykDcAq(uri);
        n1vNRFSd.vBYu1("Payment Gateway");
        if (flowName == null) {
            flowName = "online_payments";
        }
        n1vNRFSd.tV9jQB5(flowName);
        n1vNRFSd.leZeY("json");
        n1vNRFSd.tF6en9aP(responseTime != null ? Long.parseLong(responseTime) : 0L);
        n1vNRFSd.iqeJCB(responseCode);
        if (mid != null && mid.length() != 0) {
            n1vNRFSd.bYzRfh(mid);
        }
        if (customMessage != null && customMessage.length() != 0) {
            n1vNRFSd.pIeOLUO0(customMessage);
        }
        PI2oT3rO.qLLw0g(n1vNRFSd, eventType, context);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void networkError() {
        NativeSDKListener nativeSDKListener = this.listener;
        if (nativeSDKListener != null) {
            nativeSDKListener.networkError(this.orderId);
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void onBackPressedCancelTransaction() {
        NativeSDKListener nativeSDKListener = this.listener;
        if (nativeSDKListener != null) {
            nativeSDKListener.onBackPressedCancelTransaction(this.orderId);
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void onBackPressedFinish() {
        NativeSDKListener nativeSDKListener = this.listener;
        if (nativeSDKListener != null) {
            nativeSDKListener.onBackPressedFinish();
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void onSessionExpire(CustomVolleyError error) {
        NativeSDKListener nativeSDKListener = this.listener;
        if (nativeSDKListener != null) {
            nativeSDKListener.onSessionExpire(error);
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void onTransactionCancel(String message) {
        NativeSDKListener nativeSDKListener = this.listener;
        if (nativeSDKListener != null) {
            nativeSDKListener.onTransactionCancel(message, this.orderId);
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void onTransactionResponse(Bundle bundle) {
        NativeSDKListener nativeSDKListener = this.listener;
        if (nativeSDKListener != null) {
            nativeSDKListener.onTransactionResponse(bundle, this.orderId);
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void openScreenViaDeeplink(Context context, String s10) {
        NativeSDKListener nativeSDKListener = this.listener;
        if (nativeSDKListener != null) {
            nativeSDKListener.openScreenViaDeeplink(context, s10);
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void performGAOperation(Map<String, Object> eventMap) {
        if (eventMap != null) {
            try {
                String strGOqrBax = p497q7.LNd998w.gOqrBax(this.activity);
                Intrinsics.checkNotNullExpressionValue(strGOqrBax, "getUserId(...)");
                eventMap.put("user_id", strGOqrBax);
            } catch (Exception unused) {
                return;
            }
        }
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", eventMap, this.activity);
    }

    public final void setClient(net.one97.paytm.recharge.common.utils.LksRT6 lksRT6) {
        this.client = lksRT6;
    }

    public final void setMVerticalName(String str) {
        this.mVerticalName = str;
    }

    public final void setOffUsAndNotDeepLink(boolean z10) {
        this.isOffUsAndNotDeepLink = z10;
    }

    public final void setPaytmSDK(PaytmSDK paytmSDK) {
        this.paytmSDK = paytmSDK;
    }

    public final void setSDKListener(NativeSDKListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void updateConvFeeHelper(JSONObject pVerifyJson, CJRRechargeCart pRechargeCart) {
        Intrinsics.checkNotNullParameter(pVerifyJson, "pVerifyJson");
        Intrinsics.checkNotNullParameter(pRechargeCart, "pRechargeCart");
        net.one97.paytm.recharge.common.utils.LksRT6 lksRT6 = this.client;
        if (lksRT6 != null) {
            lksRT6.fk0tr(pVerifyJson);
        }
        net.one97.paytm.recharge.common.utils.LksRT6 lksRT7 = this.client;
        if (lksRT7 != null) {
            lksRT7.gA0EO(pRechargeCart);
        }
    }

    private final HashMap<String, Object> getGTMHashMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put(SDKConstants.KEY_SCP_TRANSACTION_MAX_TIME, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_SCP_TRANSACTION_MAX_TIME, 45)));
        map.put(SDKConstants.KEY_SCP_TRANSACTION_STATE_CHANGE_TIME, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_SCP_TRANSACTION_STATE_CHANGE_TIME, 4)));
        map.put("offlineUpiPromotionalText", GTMLoader.pGHyP().kHUok5hr("offlineUpiPromotionalText", null));
        map.put(SDKConstants.KEY_SCP_PAYMENT_TITLE, GTMLoader.pGHyP().kHUok5hr(SDKConstants.KEY_SCP_PAYMENT_TITLE, null));
        map.put(SDKConstants.KEY_SCP_PAYMENT_PROCESSING_ERROR, GTMLoader.pGHyP().kHUok5hr(SDKConstants.KEY_SCP_PAYMENT_PROCESSING_ERROR, null));
        map.put(SDKConstants.GOOGLE_SAFTEY_NET_KEY, GTMLoader.pGHyP().gbFHS2());
        map.put(SDKConstants.VISA_GTM_BANK_OFFER, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.VISA_GTM_BANK_OFFER, false)));
        map.put(SDKConstants.KEY_VISA_CONSENT, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_VISA_CONSENT, -1)));
        map.put(SDKConstants.NATIVE_PG_ENABLED_BANK_MANDATE, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.NATIVE_PG_ENABLED_BANK_MANDATE, true)));
        map.put(SDKConstants.TRANSPARENT_WEBVIEW_FLOW, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.TRANSPARENT_WEBVIEW_FLOW, true)));
        map.put(SDKConstants.ADDMONEY_FEE_PROMOTION_TAG, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.ADDMONEY_FEE_PROMOTION_TAG, false)));
        map.put(SDKConstants.NB_TOP_BANK_NAMES, GTMLoader.pGHyP().mO2eijT(SDKConstants.NB_TOP_BANK_NAMES));
        map.put(SDKConstants.ALT_UPI_INTENT_APP_NAMES, GTMLoader.pGHyP().mO2eijT(SDKConstants.ALT_UPI_INTENT_APP_NAMES));
        map.put("linkBasedWarningRedirectionURL", GTMLoader.pGHyP().kHUok5hr("linkBasedWarningRedirectionURL", "paytmmp://homepage_primary"));
        map.put("emi_tenures_info", GTMLoader.pGHyP().kHUok5hr("emi_tenures_info", ""));
        map.put(SDKConstants.KEY_GTM_EMI_TNC_INFO, GTMLoader.pGHyP().kHUok5hr(SDKConstants.KEY_GTM_EMI_TNC_INFO, ""));
        map.put("walletVpaSuggestionsList", GTMLoader.pGHyP().kHUok5hr("walletVpaSuggestionsList", ""));
        map.put(SDKConstants.KEY_SUBS_VPA_SUGGESTIONS_LIST, GTMLoader.pGHyP().kHUok5hr(SDKConstants.KEY_SUBS_VPA_SUGGESTIONS_LIST, ""));
        map.put(SDKConstants.KEY_GTM_CONSENT_COFT_LIMITED_VALUE, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_GTM_CONSENT_COFT_LIMITED_VALUE, 2)));
        map.put(SDKConstants.KEY_GTM_PG_VSC_ENABLED_NEW_CARD, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_GTM_PG_VSC_ENABLED_NEW_CARD, false)));
        map.put(SDKConstants.KEY_GTM_PG_ENABLE_SCP_TEXT_NEW, GTMLoader.pGHyP().kHUok5hr(SDKConstants.KEY_GTM_PG_ENABLE_SCP_TEXT_NEW, "Enable Single Click Payments up to Rs.2000 with one-time OTP setup. (Please uncheck if you do not wish to enable)"));
        map.put(SDKConstants.KEY_GTM_PG_SCP_ENABLED_INFO_DESCRIPTION_NEW, GTMLoader.pGHyP().kHUok5hr(SDKConstants.KEY_GTM_PG_SCP_ENABLED_INFO_DESCRIPTION_NEW, "For payments up to 2000, OTP  and CVV are not required"));
        map.put(SDKConstants.KEY_GTM_PG_SCP_NOTE_SETUP_PAYMENT, GTMLoader.pGHyP().kHUok5hr(SDKConstants.KEY_GTM_PG_SCP_NOTE_SETUP_PAYMENT, "This is a setup payment. Single click will be enabled from the next payment"));
        map.put(SDKConstants.KEY_GTM_COFT_PRE_TICK_CONSENT, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_GTM_COFT_PRE_TICK_CONSENT, true)));
        map.put(SDKConstants.POSTPIAD_VISIBILITY_GTM, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.POSTPIAD_VISIBILITY_GTM, false)));
        map.put(SDKConstants.KEY_PPB_UPI_OFFUS, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PPB_UPI_OFFUS, false)));
        map.put(SDKConstants.KEY_PPB_UPI_ONUS, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PPB_UPI_ONUS, false)));
        map.put(SDKConstants.KEY_GTM_COFT_BIN_DIGIT_LENGTH, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_GTM_COFT_BIN_DIGIT_LENGTH, 9)));
        map.put(SDKConstants.KEY_GTM_UPI_COLLECT_NON_VERIFIED_MERCHANT_LIMIT, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_GTM_UPI_COLLECT_NON_VERIFIED_MERCHANT_LIMIT, 2000)));
        map.put(SDKConstants.PG_SHOP_SUMMARY_CALL_BACK, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_SHOP_SUMMARY_CALL_BACK, null));
        map.put(SDKConstants.PG_KEY_GTM_POSTPAID_ONBOARDING_PROD_DEEPLINK, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_GTM_POSTPAID_ONBOARDING_PROD_DEEPLINK, ""));
        map.put(SDKConstants.PG_KEY_GTM_POSTPAID_ONBOARDING_STAGE_DEEPLINK, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_GTM_POSTPAID_ONBOARDING_STAGE_DEEPLINK, ""));
        map.put(SDKConstants.PG_KEY_APP_BASEURL, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_APP_PAYMENT_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL));
        map.put(SDKConstants.CF_LABEL_WV_GTM, GTMLoader.pGHyP().kHUok5hr(SDKConstants.CF_LABEL_WV_GTM, ""));
        map.put(SDKConstants.KEY_GTM_ENABLE_AUTO_SUBMIT_NATIVE_OTP, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_GTM_ENABLE_AUTO_SUBMIT_NATIVE_OTP, true)));
        map.put(SDKConstants.KEY_GTM_CONSENT_COFT_POP_UP_LIMIT_VALUE, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_GTM_CONSENT_COFT_POP_UP_LIMIT_VALUE, 2)));
        map.put(SDKConstants.KEY_GTM_AUTO_SUBMIT_NATIVE_OTP_TIMER, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_GTM_AUTO_SUBMIT_NATIVE_OTP_TIMER, 5)));
        map.put(SDKConstants.KEY_GTM_AUTO_SUBMIT_NATIVE_AMOUNT_CAPPING, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_GTM_AUTO_SUBMIT_NATIVE_AMOUNT_CAPPING, 1000)));
        map.put(SDKConstants.PG_UILogger_BATCH_TIME, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.PG_UILogger_BATCH_TIME, 30)));
        map.put(SDKConstants.PG_UILogger_BATCH_SIZE, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.PG_UILogger_BATCH_SIZE, 8)));
        map.put(SDKConstants.KEY_ENABLE_INITIALIZE_VSCP_SDK, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_ENABLE_INITIALIZE_VSCP_SDK, false)));
        map.put(SDKConstants.KEY_GTM_AUTO_SUBMIT_NATIVE_OTP_CUST_PERCENTAGE, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_GTM_AUTO_SUBMIT_NATIVE_OTP_CUST_PERCENTAGE, 10)));
        map.put(SDKConstants.PG_GEOLOCATION_REQUIRED_TAG, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.PG_GEOLOCATION_REQUIRED_TAG, true)));
        map.put(SDKConstants.PG_GEOLOCATION_API_TIMEOUT, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.PG_GEOLOCATION_API_TIMEOUT, 2000)));
        map.put(SDKConstants.PG_KEY_AUTOLINKING_NEW_RUPAY_CC, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.PG_KEY_AUTOLINKING_NEW_RUPAY_CC, true)));
        map.put(SDKConstants.PG_KEY_AUTOLINKING_NEW_RUPAY_CC_CHECK, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.PG_KEY_AUTOLINKING_NEW_RUPAY_CC_CHECK, true)));
        map.put("JRWalletReactivationDeeplink", GTMLoader.pGHyP().kHUok5hr("JRWalletReactivationDeeplink", ""));
        map.put(SDKConstants.PG_KEY_GTM_WALLET_REACTIVATION_STRING, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_GTM_WALLET_REACTIVATION_STRING, ""));
        map.put(SDKConstants.PG_KEY_ROUTER_BASEURL, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_ROUTER_BASEURL, SDKConstants.PG_ROUTER_BASE_URL));
        map.put(SDKConstants.KEY_PG_CHARGE_CCF_RUPAY_CC, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PG_CHARGE_CCF_RUPAY_CC, true)));
        map.put(SDKConstants.GTM_INTERNAL_ERROR_CODE_ID, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_INTERNAL_ERROR_CODE_ID, ""));
        map.put(SDKConstants.PG_KEY_SHOW_PAYTM_INTENT_VIEW, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.PG_KEY_SHOW_PAYTM_INTENT_VIEW, false)));
        map.put(SDKConstants.PG_KEY_SHOW_PAYTM_INTENT_VIEW_AOA, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.PG_KEY_SHOW_PAYTM_INTENT_VIEW_AOA, false)));
        map.put(SDKConstants.PG_KEY_DISABLE_MERCHANT_CONFIG_AOAONUS, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.PG_KEY_DISABLE_MERCHANT_CONFIG_AOAONUS, true)));
        map.put(SDKConstants.PG_KEY_ENABLE_INTENT_VIEW_ADDNPAY, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.PG_KEY_ENABLE_INTENT_VIEW_ADDNPAY, false)));
        map.put(SDKConstants.KEY_CHECK_FOR_PAYTM_HANDLE, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_CHECK_FOR_PAYTM_HANDLE, false)));
        map.put(lOwuPvixBgDWa.IlRCFudVhYOw, GTMLoader.pGHyP().kHUok5hr(lOwuPvixBgDWa.IlRCFudVhYOw, ""));
        map.put(SDKConstants.KEY_ENABLE_TPAP_FLOW, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_ENABLE_TPAP_FLOW, false)));
        map.put(SDKConstants.KEY_CO_BRANDED_OFFER_ENABLED, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_CO_BRANDED_OFFER_ENABLED, true)));
        map.put(SDKConstants.PG_SHOULD_REMOVE_WALLET_IF_INACTIVE, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.PG_SHOULD_REMOVE_WALLET_IF_INACTIVE, true)));
        map.put(SDKConstants.PG_SHOULD_SHOW_UPI_ENCOURAGEMENT_STRIP, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.PG_SHOULD_SHOW_UPI_ENCOURAGEMENT_STRIP, false)));
        map.put(SDKConstants.PG_KEY_CANCEL_PAYMENT_RETENTION_SHEET, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.PG_KEY_CANCEL_PAYMENT_RETENTION_SHEET, true)));
        map.put(SDKConstants.PG_KEY_UPI_PROD_BASEURL, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_UPI_PROD_BASEURL, SDKConstants.PG_UPI_PROD_BASE_URL));
        map.put(SDKConstants.KEY_TPV_CASHIER_ACCOUNT_FILTERING_DISABLED, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_TPV_CASHIER_ACCOUNT_FILTERING_DISABLED, false)));
        map.put(SDKConstants.PG_KEY_DISABLE_PAYTM_PSP_COLLECT, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.PG_KEY_DISABLE_PAYTM_PSP_COLLECT, false)));
        map.put(SDKConstants.PG_KEY_UPI_NON_GENERIC_ERROR_CODES, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_UPI_NON_GENERIC_ERROR_CODES, ""));
        map.put(SDKConstants.PG_KEY_UPI_DISABLE_ERROR_CODES, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_UPI_DISABLE_ERROR_CODES, ""));
        map.put(SDKConstants.PG_UPI_CLEAN_TOKEN_ERROR_CODES, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_UPI_CLEAN_TOKEN_ERROR_CODES, SDKConstants.PG_UPI_CLEAN_TOKEN_ERROR_DEFAULT));
        map.put(SDKConstants.GTM_KEY_PREF_PK_TIME_DAYS, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.GTM_KEY_PREF_PK_TIME_DAYS, 7)));
        map.put(SDKConstants.GTM_KEY_PREF_ENC_ENABLE, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.GTM_KEY_PREF_ENC_ENABLE, true)));
        map.put(SDKConstants.PG_KEY_SHOW_PAY_BUTTON_OVERLAY, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.PG_KEY_SHOW_PAY_BUTTON_OVERLAY, false)));
        map.put(SDKConstants.KEY_GTM_SHOW_CREDIT_UPI_CARD_LOGO, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_GTM_SHOW_CREDIT_UPI_CARD_LOGO, true)));
        map.put(SDKConstants.GTM_PAY_ASSIST_CLIENT_ID, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_PAY_ASSIST_CLIENT_ID, ""));
        map.put(SDKConstants.GTM_PAY_ASSIST_SECRET_KEY, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_PAY_ASSIST_SECRET_KEY, ""));
        map.put(SDKConstants.GTM_WRONG_MPIN_ERROR_CODE_ID, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_WRONG_MPIN_ERROR_CODE_ID, ""));
        map.put(SDKConstants.GTM_INSUFFICIENT_BALANCE_ERROR_CODE_ID, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_INSUFFICIENT_BALANCE_ERROR_CODE_ID, ""));
        map.put(SDKConstants.PROD_UPI_CHECK_STATUS_URL_KEY, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PROD_UPI_CHECK_STATUS_URL_KEY, ""));
        map.put(SDKConstants.PROD_UPI_MANDATE_CHECK_STATUS_URL_KEY, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PROD_UPI_MANDATE_CHECK_STATUS_URL_KEY, ""));
        map.put(SDKConstants.GTM_PG_PRIORITISE_SETTLEMENT_ACCOUNT, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.GTM_PG_PRIORITISE_SETTLEMENT_ACCOUNT, false)));
        map.put(SDKConstants.KEY_IS_PF_CF_SPLIT_ENABLED, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_IS_PF_CF_SPLIT_ENABLED, false)));
        map.put(SDKConstants.KEY_USE_LAST_USED_UPI_FILTER, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_USE_LAST_USED_UPI_FILTER, true)));
        map.put(SDKConstants.GTM_PG_SHOW_ITINERARY_DISPLAY_URL, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.GTM_PG_SHOW_ITINERARY_DISPLAY_URL, false)));
        map.put(SDKConstants.KEY_GTM_PG_DEFAULT_FULLSCREEN_CHECKOUT, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_GTM_PG_DEFAULT_FULLSCREEN_CHECKOUT, false)));
        map.put(SDKConstants.GTM_KEY_ENABLE_PAYMODE_ORDERING, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.GTM_KEY_ENABLE_PAYMODE_ORDERING, true)));
        map.put(SDKConstants.KEY_UPI_APP_ORDER_LIST, GTMLoader.pGHyP().kHUok5hr(SDKConstants.KEY_UPI_APP_ORDER_LIST, ""));
        map.put(SDKConstants.PROD_P3_POST_PAYMENT_CHECK_STATUS_URL_KEY, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PROD_P3_POST_PAYMENT_CHECK_STATUS_URL_KEY, ""));
        map.put(SDKConstants.GTM_PG_OPT_OUT_COUNTER_SOFT, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_PG_OPT_OUT_COUNTER_SOFT, null));
        map.put(SDKConstants.GTM_PG_OPT_OUT_COUNTER_MEDIUM, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_PG_OPT_OUT_COUNTER_MEDIUM, null));
        map.put(SDKConstants.GTM_PG_OPT_OUT_COUNTER_HARD, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_PG_OPT_OUT_COUNTER_HARD, null));
        map.put(SDKConstants.KEY_SHOW_UPI_POSTPAID_AVAILABLE_LIMIT, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_SHOW_UPI_POSTPAID_AVAILABLE_LIMIT, true)));
        map.put(SDKConstants.GTM_PG_SHOW_UPI_ENHANCED_LIMIT, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.GTM_PG_SHOW_UPI_ENHANCED_LIMIT, true)));
        map.put(SDKConstants.GTM_PG_UPI_ENHANCED_LIMIT_EXCLUDED_MCC, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_PG_UPI_ENHANCED_LIMIT_EXCLUDED_MCC, "0742,6211,8011,8021,8031,8041,8042,8049,8050,8062,8071,8099,8211,8220,8241,8244,8249,8299,9311"));
        return map;
    }
}
