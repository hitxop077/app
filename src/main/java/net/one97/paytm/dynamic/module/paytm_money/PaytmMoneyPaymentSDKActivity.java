package net.one97.paytm.dynamic.module.paytm_money;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ProgressBar;
import com.google.gson.Gson;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.dynamic.module.money.PaytmMoneyModuleHelper;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.dataSource.models.UPIRequestModel;
import net.one97.paytm.nativesdk.dataSource.utils.PaymentUtility;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickTransactionInfo;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.ProcessingInfo;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.State;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.utils.UvR31Td;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p539rk.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0006\u0010\u001b\u001a\u00020\u0018J \u0010\u001c\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0002J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020\u0018H\u0002J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"H\u0002J\"\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010(H\u0014J\u0012\u0010)\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010+H\u0014J\b\u0010,\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006-"}, d2 = {"Lnet/one97/paytm/dynamic/module/paytm_money/PaytmMoneyPaymentSDKActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "paytmSDK", "Lnet/one97/paytm/nativesdk/PaytmSDK;", "mid", "", SDKConstants.SEQUENCE_NUMBER, "mpin", PMConstants.TXN_REQ_PARAMS, "Lnet/one97/paytm/dynamic/module/paytm_money/ProcessTxnRequestParams;", "bankAccountString", "Lnet/one97/paytm/dynamic/module/paytm_money/BankAccountString;", "merchantDetailString", "Lnet/one97/paytm/dynamic/module/paytm_money/MerchantDetailString;", "vpaDetails", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "txnId", "getTxnId", "()Ljava/lang/String;", "txnId$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "startUpiFlow", "createModelAndInitiatePayment", "deviceId", "checkUpiInitialisation", "fetchMpinForNativeTokenSDK", "handleRedirectLogic", PMConstants.IS_TRANSACTION_DONE, "", "onActivityResult", CJRWalletConstants.REQUEST_CODE, "", SDKConstants.GA_KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "attachBaseContext", "newBase", "Landroid/content/Context;", "parseData", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmMoneyPaymentSDKActivity extends PaytmActivity {
    public static final int $stable = 8;
    private BankAccountString bankAccountString;
    private MerchantDetailString merchantDetailString;
    private String mid;
    private PaytmSDK paytmSDK;
    private ProcessTxnRequestParams processTxnRequestParams;
    private String seqNo;
    private VpaBankAccountDetail vpaDetails;
    private String mpin = "";

    /* JADX INFO: renamed from: txnId$delegate, reason: from kotlin metadata */
    private final Lazy txnId = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.dynamic.module.paytm_money.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaytmMoneyPaymentSDKActivity.txnId_delegate$lambda$0(this.njNibPNp);
        }
    });

    private final void checkUpiInitialisation() {
        W7Cnq5.rJCQt16(getApplicationContext(), new W7Cnq5.XbU7b() { // from class: net.one97.paytm.dynamic.module.paytm_money.PaytmMoneyPaymentSDKActivity.checkUpiInitialisation.1
            @Override // rk.W7Cnq5.XbU7b
            public void onServiceConnected() {
                PaytmMoneyPaymentSDKActivity.this.fetchMpinForNativeTokenSDK();
            }

            @Override // rk.W7Cnq5.XbU7b
            public void onServiceDisconnected() {
                UvR31Td.rJCQt16("PaytmMoneyPaymentSDKActivity", "checkUpiInitialisation", new Throwable("Error intialising UPI lib"));
            }
        });
    }

    private final void createModelAndInitiatePayment(String mpin, String seqNo, String deviceId) {
        VpaBankAccountDetail vpaBankAccountDetail;
        PaymentUtility.FlowType flowType = PaymentUtility.FlowType.PUSH;
        VpaBankAccountDetail vpaBankAccountDetail2 = this.vpaDetails;
        PaytmSDK paytmSDK = null;
        if (vpaBankAccountDetail2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpaDetails");
            vpaBankAccountDetail = null;
        } else {
            vpaBankAccountDetail = vpaBankAccountDetail2;
        }
        UPIRequestModel uPIRequestModel = new UPIRequestModel(mpin, flowType, "NONE", seqNo, deviceId, vpaBankAccountDetail);
        PaytmSDK paytmSDK2 = this.paytmSDK;
        if (paytmSDK2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paytmSDK");
        } else {
            paytmSDK = paytmSDK2;
        }
        paytmSDK.startTransaction(this, uPIRequestModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchMpinForNativeTokenSDK() {
        MerchantDetailString merchantDetailString = this.merchantDetailString;
        ProcessTxnRequestParams processTxnRequestParams = null;
        if (merchantDetailString == null) {
            Intrinsics.throwUninitializedPropertyAccessException("merchantDetailString");
            merchantDetailString = null;
        }
        merchantDetailString.getMerchantName();
        MerchantDetailString merchantDetailString2 = this.merchantDetailString;
        if (merchantDetailString2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("merchantDetailString");
            merchantDetailString2 = null;
        }
        merchantDetailString2.getMerchantVpa();
        MerchantDetailString merchantDetailString3 = this.merchantDetailString;
        if (merchantDetailString3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("merchantDetailString");
            merchantDetailString3 = null;
        }
        merchantDetailString3.getMcc();
        getIntent().getStringExtra("amount");
        ProcessTxnRequestParams processTxnRequestParams2 = this.processTxnRequestParams;
        if (processTxnRequestParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PMConstants.TXN_REQ_PARAMS);
            processTxnRequestParams2 = null;
        }
        processTxnRequestParams2.getUpiPushRequestParams().getVpa();
        ProcessTxnRequestParams processTxnRequestParams3 = this.processTxnRequestParams;
        if (processTxnRequestParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PMConstants.TXN_REQ_PARAMS);
            processTxnRequestParams3 = null;
        }
        processTxnRequestParams3.getUpiPushRequestParams().getBankAccountString();
        ProcessTxnRequestParams processTxnRequestParams4 = this.processTxnRequestParams;
        if (processTxnRequestParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PMConstants.TXN_REQ_PARAMS);
        } else {
            processTxnRequestParams = processTxnRequestParams4;
        }
        this.mid = processTxnRequestParams.getMid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTxnId() {
        return (String) this.txnId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleRedirectLogic(boolean isTransactionDone) throws JSONException {
        PaytmSDK.clearInstance();
        Intent intent = new Intent();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("order_id", getIntent().getStringExtra("txnId"));
        jSONObject.put(PMConstants.IS_TRANSACTION_DONE, isTransactionDone);
        intent.putExtra("payload", jSONObject.toString());
        setResult(-1, intent);
        finish();
    }

    private final void parseData() {
        this.processTxnRequestParams = (ProcessTxnRequestParams) new Gson().fromJson(getIntent().getStringExtra(PMConstants.TXN_REQ_PARAMS), ProcessTxnRequestParams.class);
        Gson gson = new Gson();
        ProcessTxnRequestParams processTxnRequestParams = this.processTxnRequestParams;
        ProcessTxnRequestParams processTxnRequestParams2 = null;
        if (processTxnRequestParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PMConstants.TXN_REQ_PARAMS);
            processTxnRequestParams = null;
        }
        this.bankAccountString = (BankAccountString) gson.fromJson(processTxnRequestParams.getUpiPushRequestParams().getBankAccountString(), BankAccountString.class);
        Gson gson2 = new Gson();
        ProcessTxnRequestParams processTxnRequestParams3 = this.processTxnRequestParams;
        if (processTxnRequestParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PMConstants.TXN_REQ_PARAMS);
        } else {
            processTxnRequestParams2 = processTxnRequestParams3;
        }
        this.merchantDetailString = (MerchantDetailString) gson2.fromJson(processTxnRequestParams2.getUpiPushRequestParams().getMerchantDetailString(), MerchantDetailString.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String txnId_delegate$lambda$0(PaytmMoneyPaymentSDKActivity paytmMoneyPaymentSDKActivity) {
        String stringExtra = paytmMoneyPaymentSDKActivity.getIntent().getStringExtra("txnId");
        return stringExtra == null ? "" : stringExtra;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        super.attachBaseContext(newBase);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws JSONException {
        String stringExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1002) {
            if (resultCode == -1) {
                if (data != null && (stringExtra = data.getStringExtra(SDKConstants.EXTRA_UPI_MPIN)) != null) {
                    this.mpin = stringExtra;
                }
                if (TextUtils.isEmpty(this.mpin)) {
                    return;
                }
                createModelAndInitiatePayment(this.mpin, String.valueOf(data != null ? data.getStringExtra("seq_no") : null), String.valueOf(data != null ? data.getStringExtra("device_id") : null));
                return;
            }
            if (resultCode == 0) {
                PaytmMoneyModuleHelper.INSTANCE.sendAnalytics(this, "paytm_stocks_upi_push", "payment_gateway", "backpress_upi_push", "resultCode0", "", getTxnId());
                handleRedirectLogic(false);
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pm_empty_screen);
        Lx1jI.uYRSwDm(this);
        parseData();
        startUpiFlow();
    }

    public final void startUpiFlow() {
        ((ProgressBar) findViewById(R.id.progress_bar_view)).setVisibility(0);
        Context applicationContext = getApplicationContext();
        ProcessTxnRequestParams processTxnRequestParams = this.processTxnRequestParams;
        PaytmSDK paytmSDK = null;
        if (processTxnRequestParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PMConstants.TXN_REQ_PARAMS);
            processTxnRequestParams = null;
        }
        String mid = processTxnRequestParams.getMid();
        String stringExtra = getIntent().getStringExtra("txnId");
        ProcessTxnRequestParams processTxnRequestParams2 = this.processTxnRequestParams;
        if (processTxnRequestParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PMConstants.TXN_REQ_PARAMS);
            processTxnRequestParams2 = null;
        }
        String txnToken = processTxnRequestParams2.getTxnToken();
        String stringExtra2 = getIntent().getStringExtra("amount");
        PaytmSDK.Builder builder = new PaytmSDK.Builder(applicationContext, mid, stringExtra, txnToken, stringExtra2 != null ? Double.parseDouble(stringExtra2) : 0.0d, new PaytmSDKCallbackListener() { // from class: net.one97.paytm.dynamic.module.paytm_money.PaytmMoneyPaymentSDKActivity$startUpiFlow$builder$1
            @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
            public Context getBaseContext(Context p10) {
                Context applicationContext2 = this.this$0.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                return applicationContext2;
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
            public void networkError() throws JSONException {
                PaytmMoneyModuleHelper paytmMoneyModuleHelper = PaytmMoneyModuleHelper.INSTANCE;
                PaytmMoneyPaymentSDKActivity paytmMoneyPaymentSDKActivity = this.this$0;
                paytmMoneyModuleHelper.sendAnalytics(paytmMoneyPaymentSDKActivity, "paytm_stocks_upi_push", "payment_gateway", "networkError", "", "", paytmMoneyPaymentSDKActivity.getTxnId());
                this.this$0.handleRedirectLogic(false);
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
            public void onBackPressedCancelTransaction() throws JSONException {
                PaytmMoneyModuleHelper paytmMoneyModuleHelper = PaytmMoneyModuleHelper.INSTANCE;
                PaytmMoneyPaymentSDKActivity paytmMoneyPaymentSDKActivity = this.this$0;
                paytmMoneyModuleHelper.sendAnalytics(paytmMoneyPaymentSDKActivity, "paytm_stocks_upi_push", "payment_gateway", "onBackPressedCancelTransaction", "", "", paytmMoneyPaymentSDKActivity.getTxnId());
                this.this$0.handleRedirectLogic(false);
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
            public void onSessionExpire(CustomVolleyError p10) throws JSONException {
                PaytmMoneyModuleHelper paytmMoneyModuleHelper = PaytmMoneyModuleHelper.INSTANCE;
                PaytmMoneyPaymentSDKActivity paytmMoneyPaymentSDKActivity = this.this$0;
                paytmMoneyModuleHelper.sendAnalytics(paytmMoneyPaymentSDKActivity, "paytm_stocks_upi_push", "payment_gateway", "onSessionExpire", "", "", paytmMoneyPaymentSDKActivity.getTxnId());
                this.this$0.handleRedirectLogic(false);
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
            public void onTransactionCancel(String p10) throws JSONException {
                PaytmMoneyModuleHelper paytmMoneyModuleHelper = PaytmMoneyModuleHelper.INSTANCE;
                PaytmMoneyPaymentSDKActivity paytmMoneyPaymentSDKActivity = this.this$0;
                paytmMoneyModuleHelper.sendAnalytics(paytmMoneyPaymentSDKActivity, "paytm_stocks_upi_push", "payment_gateway", "onTransactionCancel", "", "", paytmMoneyPaymentSDKActivity.getTxnId());
                this.this$0.handleRedirectLogic(false);
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
            public void onTransactionResponse(Bundle p10) throws JSONException {
                this.this$0.handleRedirectLogic(true);
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
            public void onBackPressedFinish() {
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
            public void performGAOperation(Map<String, Object> p10) {
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
            public void logCrashAnalytics(String p10, String p11) {
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
            public void openScreenViaDeeplink(Context context, String s10) {
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
            public void logException(String p10, String p11, Throwable p12) {
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
            public void logHawkEyeEvents(String flowName, String uri, String responseTime, int responseCode, String mid2, String customMessage, String eventType, Context context) {
            }
        });
        builder.setMerchantCallbackUrl(PMConstants.CALL_BACK_URL);
        builder.setNativePlusEnabled(true);
        PaytmSDK paytmSDKBuild = builder.build();
        this.paytmSDK = paytmSDKBuild;
        if (paytmSDKBuild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paytmSDK");
        } else {
            paytmSDK = paytmSDKBuild;
        }
        paytmSDK.registerOneClickTranscationListener(new OneClickTransactionInfo() { // from class: net.one97.paytm.dynamic.module.paytm_money.PaytmMoneyPaymentSDKActivity.startUpiFlow.1
            @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickTransactionInfo
            public void oneClickProgressInfo(State state, ProcessingInfo info) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(info, "info");
            }
        });
        checkUpiInitialisation();
    }
}
