package net.one97.paytm.nativesdk;

import Ef.CommonPayResponseModel;
import Ef.LitePayResponseModel;
import Mj.UpiCircleDetails;
import Mj.UpiCircleSecondaryAccountDetail;
import Mj.UpiLrnDetails;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.NetworkResponse;
import com.google.gson.Gson;
import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.paymentsBank.twofa.DeviceBindingConfig;
import com.paytmbank.paymentsBank.twofa.DeviceBindingManager;
import com.paytmbank.paymentsBank.twofa.PB2FAWidgetModel;
import com.paytmbank.paymentsBank.twofa.PBAuthServiceV2;
import com.paytmbank.paymentsBank.twofa.PBFailure;
import com.paytmbank.paymentsBank.twofa.PBServiceDelegate;
import com.paytmbank.paymentsBank.twofa.PBSucess;
import com.paytmbank.paymentsBank.twofa.PasscodeSetStatus;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.deeplink.AL02fFI;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.moneytransfer.base.helper.MTSDKInteractor;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener;
import net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.app.UpiWalletCallbackListener;
import net.one97.paytm.nativesdk.common.listeners.GTMHelper;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.model.NativePostpaidEligibilityBaseResponse;
import net.one97.paytm.nativesdk.common.model.NativePostpaidEligibilityResponse;
import net.one97.paytm.nativesdk.common.view.activity.BaseActivity;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.UIModel.FDUIModel;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.BankAccountDetails;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.UpiProfileDefaultBank;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.ppsmapper.CommonPayDataModel;
import net.one97.paytm.upi.ppsmapper.CreateMandateModel;
import net.one97.paytm.upi.ppsmapper.LitePayModel;
import org.json.JSONObject;
import p230hf.PostpaidEligibilityBaseResponse;
import p230hf.PostpaidTransactionEligibilityResponse;
import p483po.MandateResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 h2\u00020\u0001:\u0001hB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010!\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J;\u0010%\u001a\u00020\n2\u0006\u0010#\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020 2\b\b\u0002\u0010\u001f\u001a\u00020\u001d2\b\b\u0002\u0010$\u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010&J%\u0010)\u001a\u00020\n2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010'H\u0002¢\u0006\u0004\b)\u0010*J)\u0010/\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\b\b\u0002\u0010.\u001a\u00020\u001dH\u0002¢\u0006\u0004\b/\u00100J/\u00105\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u00042\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b5\u00106J7\u00109\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u00042\u0006\u00102\u001a\u0002012\u0006\u00107\u001a\u0002032\u0006\u00108\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b9\u0010:J7\u0010;\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u00042\u0006\u00102\u001a\u0002012\u0006\u00107\u001a\u0002032\u0006\u00108\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b;\u0010:J?\u0010>\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u00042\u0006\u00102\u001a\u0002012\u0006\u0010=\u001a\u00020<2\u0006\u00107\u001a\u0002032\u0006\u00108\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b>\u0010?J\u001b\u0010C\u001a\u0004\u0018\u00010B2\b\u0010A\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0004\bC\u0010DJ!\u0010H\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010E2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ\u0015\u0010L\u001a\u00020K2\u0006\u0010J\u001a\u00020\u001d¢\u0006\u0004\bL\u0010MJ\r\u0010O\u001a\u00020N¢\u0006\u0004\bO\u0010PJ\r\u0010R\u001a\u00020Q¢\u0006\u0004\bR\u0010SJ%\u0010V\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u001d¢\u0006\u0004\bV\u0010WJ\u0015\u0010X\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bX\u0010YJ\r\u0010[\u001a\u00020Z¢\u0006\u0004\b[\u0010\\J\r\u0010^\u001a\u00020]¢\u0006\u0004\b^\u0010_R\u0018\u0010`\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010b\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u0014\u0010d\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\bd\u0010aR\u0014\u0010e\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\be\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010aR\u0018\u0010g\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010a¨\u0006i"}, d2 = {"Lnet/one97/paytm/nativesdk/NativeSDKInteractor;", "", "<init>", "()V", "Landroid/app/Activity;", "context", "Landroid/os/Bundle;", p497q7.SFMiYa.KEY_SEATS_INFO, "Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/UIModel/FDUIModel;", "fdUIModel", "", "openBankAuthPasscodeScreen", "(Landroid/app/Activity;Landroid/os/Bundle;Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/UIModel/FDUIModel;)V", "", "scope", "getClientId", "(Ljava/lang/String;)Ljava/lang/String;", "getClientSecret", "", "getRequestId", "(Ljava/lang/String;)I", "Lnet/one97/paytm/nativesdk/app/BankAuthFlowCallbackListener$DeviceBindingListener;", "deviceBindingListener", "checkForDeviceBinding", "(Landroid/app/Activity;Lnet/one97/paytm/nativesdk/app/BankAuthFlowCallbackListener$DeviceBindingListener;)V", "flowType", "Lcom/paytmbank/paymentsBank/twofa/DeviceBindingConfig;", "getAuthDeviceBindingConfig", "(Ljava/lang/String;)Lcom/paytmbank/paymentsBank/twofa/DeviceBindingConfig;", "", "isDeviceBindingRequired", "isSecuritySheildRequired", "Lnet/one97/paytm/nativesdk/app/OAuthDeviceBindingCallbackListener$OAuthDeviceBindingListener;", "checkForPostPaidDeviceBinding", "(Landroid/app/Activity;ZZLnet/one97/paytm/nativesdk/app/OAuthDeviceBindingCallbackListener$OAuthDeviceBindingListener;)V", "flowName", "isDeviceLockEnabled", "initiateOAuthDeviceBinding", "(Ljava/lang/String;Landroid/app/Activity;Lnet/one97/paytm/nativesdk/app/OAuthDeviceBindingCallbackListener$OAuthDeviceBindingListener;ZZ)V", "", "additionalMetaData", "setIntegrityChecks", "(Ljava/util/Map;)V", "activity", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$UpiProfileListener;", "listener", "fromMerchantSdk", "fetchUpiProfile", "(Landroid/app/Activity;Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$UpiProfileListener;Z)V", "Lnet/one97/paytm/pluginupi/AAnYcst;", "metaInfo", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/UpiProfile;", "upiProfile", "fetchCircleDetails", "(Landroid/app/Activity;Lnet/one97/paytm/pluginupi/AAnYcst;Lnet/one97/paytm/nativesdk/instruments/upipush/model/UpiProfile;Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$UpiProfileListener;)V", "profile", "isCircleEligible", "finishProfileAfterLrn", "(Landroid/app/Activity;Lnet/one97/paytm/pluginupi/AAnYcst;Lnet/one97/paytm/nativesdk/instruments/upipush/model/UpiProfile;ZLnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$UpiProfileListener;)V", "fetchLrnDetail", "LMj/Bv3FS;", "lrnDetails", "fetchLrnAccountDetail", "(Landroid/app/Activity;Lnet/one97/paytm/pluginupi/AAnYcst;LMj/Bv3FS;Lnet/one97/paytm/nativesdk/instruments/upipush/model/UpiProfile;ZLnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$UpiProfileListener;)V", "Lhf/RFQ3AA8;", "parsedResponse", "Lnet/one97/paytm/nativesdk/common/model/NativePostpaidEligibilityResponse;", "mapToNativePostpaidEligibilityResponse", "(Lhf/RFQ3AA8;)Lnet/one97/paytm/nativesdk/common/model/NativePostpaidEligibilityResponse;", "Landroid/content/Context;", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$PostpaidEligibilityCallback;", "postpaidEligibilityCallback", "fetchPostpaidEligibility1", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$PostpaidEligibilityCallback;)V", "isOffUsAndNotDeepLink", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener;", "getUpiPushCallbackListener", "(Z)Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener;", "Lnet/one97/paytm/nativesdk/app/BankAuthFlowCallbackListener;", "getBankAuthFlowCallbackListener", "()Lnet/one97/paytm/nativesdk/app/BankAuthFlowCallbackListener;", "Lnet/one97/paytm/nativesdk/app/OAuthDeviceBindingCallbackListener;", "getOAuthDeviceBindingCallbackListener", "()Lnet/one97/paytm/nativesdk/app/OAuthDeviceBindingCallbackListener;", ScanNPayPaymentsConstants.KEY_BUNDLE, "isFromMerchantSDK", "openMpinScreen", "(Landroid/app/Activity;Landroid/os/Bundle;Z)V", "checkAndInitiateSecuritySheildFlow", "(Landroid/app/Activity;)V", "Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener;", "getUpiWalletCallback", "()Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener;", "Lnet/one97/paytm/nativesdk/common/listeners/GTMHelper;", "getGTMHelper", "()Lnet/one97/paytm/nativesdk/common/listeners/GTMHelper;", SDKConstants.SEQUENCE_NUMBER, "Ljava/lang/String;", SDKConstants.PAYEE_VPA, SDKConstants.PAYER_VPA, "flowNameLite", "keyShowUpiOnboarding", "upiTxnAmount", "integrityChecks", "Companion", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeSDKInteractor {
    private static final String UPI_PUSH_CALLBACK_LISTENER_FIELD = "mUpiPushCallBackListener";
    private static final String UPI_WALLET_CALLBACK_LISTENER_FIELD = "mUpiWalletCallBackListener";
    private String integrityChecks;
    private String payeeVpa;
    private String payerVpa;
    private String seqNo;
    private String upiTxnAmount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final String flowNameLite = "pg_online_upi_lite";
    private final String keyShowUpiOnboarding = "pg_show_upi_onboarding";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\rH\u0002J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J\u0018\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/nativesdk/NativeSDKInteractor$Companion;", "", "<init>", "()V", "UPI_PUSH_CALLBACK_LISTENER_FIELD", "", "UPI_WALLET_CALLBACK_LISTENER_FIELD", "registerProductionUpiListeners", "", "isOffUsAndNotDeepLink", "", "registerOrFlowListeners", "upiListener", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener;", "walletListener", "Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener;", "ensurePaytmSdkUpiPushListener", "listener", "ensurePaytmSdkUpiWalletListener", "setPaytmSdkStaticListener", "fieldName", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void ensurePaytmSdkUpiPushListener(UpiPushCallbackListener listener) {
            if (PaytmSDK.getUpiCallBackListener() != null) {
                return;
            }
            setPaytmSdkStaticListener(NativeSDKInteractor.UPI_PUSH_CALLBACK_LISTENER_FIELD, listener);
        }

        private final void ensurePaytmSdkUpiWalletListener(UpiWalletCallbackListener listener) {
            if (PaytmSDK.getUpiWalletCallBackListener() != null) {
                return;
            }
            setPaytmSdkStaticListener(NativeSDKInteractor.UPI_WALLET_CALLBACK_LISTENER_FIELD, listener);
        }

        public static /* synthetic */ void registerProductionUpiListeners$default(Companion companion, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            companion.registerProductionUpiListeners(z10);
        }

        private final void setPaytmSdkStaticListener(String fieldName, Object listener) {
            try {
                Field declaredField = PaytmSDK.class.getDeclaredField(fieldName);
                declaredField.setAccessible(true);
                declaredField.set(null, listener);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }

        public final void registerOrFlowListeners(UpiPushCallbackListener upiListener, UpiWalletCallbackListener walletListener) {
            Intrinsics.checkNotNullParameter(upiListener, "upiListener");
            Intrinsics.checkNotNullParameter(walletListener, "walletListener");
            PromoHelper.Companion companion = PromoHelper.INSTANCE;
            companion.getInstance().setOrFlowUpiCallbackListener(upiListener);
            companion.getInstance().setOrFlowUpiWalletCallbackListener(walletListener);
            ensurePaytmSdkUpiPushListener(upiListener);
            ensurePaytmSdkUpiWalletListener(walletListener);
        }

        public final void registerProductionUpiListeners(boolean isOffUsAndNotDeepLink) {
            NativeSDKInteractor nativeSDKInteractor = new NativeSDKInteractor();
            registerOrFlowListeners(nativeSDKInteractor.getUpiPushCallbackListener(isOffUsAndNotDeepLink), nativeSDKInteractor.getUpiWalletCallback());
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.NativeSDKInteractor$getUpiPushCallbackListener$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u007f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J(\u0010\u0010\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J \u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0019H\u0016J&\u0010\u001a\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001cH\u0016J\u001c\u0010\u001d\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0018\u0010 \u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H\u0016J\u0018\u0010#\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u000fH\u0016J$\u0010%\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\u000f2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J<\u0010)\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u000f2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u000f2\u0006\u00100\u001a\u00020\u0012H\u0016J,\u00101\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u000f2\u0006\u0010+\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010\u000fH\u0016¨\u00062"}, d2 = {"net/one97/paytm/nativesdk/NativeSDKInteractor$getUpiPushCallbackListener$1", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener;", "openMPINScreen", "", "activity", "Landroid/app/Activity;", "inResponse", "Landroid/os/Bundle;", "fetchUpiSeqNo", "context", "Landroid/content/Context;", "fetchUpiSeqNoListener", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$FetchUpiSeqNoListener;", "openMTUPIIntentFlow", "deeplink", "", "callMtForCommonPay", "isUpiCircle", "", "payRequest", "Lorg/json/JSONObject;", "listener", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$CommonPayResponseListener;", "checkPaytmVpa", "vpa", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$CheckPaytmVpaListener;", "authenticateDeBAndShield", "pspName", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$authenticateDeBAndShieldListener;", "fetchPostpaidEligibility", "callback", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$PostpaidEligibilityCallback;", "fetchNewUpiProfile", "upiProfileListener", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$UpiProfileListener;", "startUpiOnBoarding", "upiType", "onUpiPushTxnFailure", "amount", "customVolleyError", "Lnet/one97/paytm/nativesdk/common/model/CustomVolleyError;", SDKConstants.CTA_ID_CHECK_BALANCE, p524r4.HicDZW.KEY_ACC_REF_ID, CJRWalletConstants.REQUEST_CODE, "", "checkBalanceListener", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$CheckBalanceListener;", "screenName", "supressBioAuth", "setUpiPin", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C25931 implements UpiPushCallbackListener {
        final /* synthetic */ boolean $isOffUsAndNotDeepLink;

        public C25931(boolean z10) {
            this.$isOffUsAndNotDeepLink = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r4v2, types: [T, com.paytm.integrity.securitymonitor.DeviceIntegrityObserver] */
        public static final void authenticateDeBAndShield$lambda$3(Ref.ObjectRef objectRef, Activity activity) {
            objectRef.element = DeviceIntegrityObserver.INSTANCE.init((ComponentActivity) activity, net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.sMxPLer(activity));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit authenticateDeBAndShield$lambda$4(UpiPushCallbackListener.authenticateDeBAndShieldListener authenticatedebandshieldlistener, NativeSDKInteractor nativeSDKInteractor, boolean z10, String str, boolean z11, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z12, Map map, String str2) {
            if (z10) {
                if (authenticatedebandshieldlistener != null) {
                    authenticatedebandshieldlistener.onResponse(nativeSDKInteractor.seqNo);
                }
            } else if (authenticatedebandshieldlistener != null) {
                authenticatedebandshieldlistener.onError(n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit checkPaytmVpa$lambda$2(UpiPushCallbackListener.CheckPaytmVpaListener checkPaytmVpaListener, net.one97.paytm.pluginupi.common.utils.GMtmhHQ either) {
            Intrinsics.checkNotNullParameter(either, "either");
            if (either instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
                List<UpiSinglePspBankAccount> list = (List) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) either).eLbhX59K();
                Object obj = null;
                for (UpiSinglePspBankAccount upiSinglePspBankAccount : list) {
                    if (Intrinsics.areEqual(upiSinglePspBankAccount.isPrimary(), Boolean.TRUE)) {
                        obj = upiSinglePspBankAccount;
                    }
                }
                if (obj == null && !list.isEmpty()) {
                    obj = list.get(0);
                }
                UpiSinglePspBankAccount upiSinglePspBankAccount2 = (UpiSinglePspBankAccount) obj;
                if (upiSinglePspBankAccount2 != null) {
                    upiSinglePspBankAccount2.getBank();
                    checkPaytmVpaListener.onResponse(NativeSDKUtility.INSTANCE.mapToVpaBankAccountDetail(upiSinglePspBankAccount2));
                } else {
                    checkPaytmVpaListener.onResponse(null);
                }
            } else {
                if (!(either instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR)) {
                    throw new NoWhenBranchMatchedException();
                }
                Objects.toString(((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) either).eLbhX59K());
                checkPaytmVpaListener.onResponse(null);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener
        public void authenticateDeBAndShield(final Activity activity, String pspName, final UpiPushCallbackListener.authenticateDeBAndShieldListener listener) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            NativeSDKInteractor.this.seqNo = ZTkvew3.fIz14cTt();
            if (activity instanceof PaytmActivity) {
                ((PaytmActivity) activity).runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.LksRT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        NativeSDKInteractor.C25931.authenticateDeBAndShield$lambda$3(objectRef, activity);
                    }
                });
            }
            if (activity == null || pspName == null) {
                return;
            }
            MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
            String strFIz14cTt = ZTkvew3.fIz14cTt();
            Intrinsics.checkNotNullExpressionValue(strFIz14cTt, "getUpiSequenceNo(...)");
            CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYMENTS;
            DeviceIntegrityObserver deviceIntegrityObserver = (DeviceIntegrityObserver) objectRef.element;
            final NativeSDKInteractor nativeSDKInteractor = NativeSDKInteractor.this;
            mTSDKInteractor.rJCQt16(activity, pspName, strFIz14cTt, verticalId, deviceIntegrityObserver, true, new Function7() { // from class: net.one97.paytm.nativesdk.RkdvoZ
                @Override // kotlin.jvm.functions.Function7
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                    return NativeSDKInteractor.C25931.authenticateDeBAndShield$lambda$4(listener, nativeSDKInteractor, ((Boolean) obj).booleanValue(), (String) obj2, ((Boolean) obj3).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj4, ((Boolean) obj5).booleanValue(), (Map) obj6, (String) obj7);
                }
            });
        }

        @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener
        public void callMtForCommonPay(Context context, boolean isUpiCircle, JSONObject payRequest, final UpiPushCallbackListener.CommonPayResponseListener listener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(payRequest, "payRequest");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Df.AAnYcst aAnYcst = new Df.AAnYcst() { // from class: net.one97.paytm.nativesdk.NativeSDKInteractor$getUpiPushCallbackListener$1$callMtForCommonPay$commonCallback$1
                @Override // Df.AAnYcst
                public void onError(NetworkResponse error) {
                    byte[] bArr;
                    Objects.toString(error);
                    UpiPushCallbackListener.CommonPayResponseListener commonPayResponseListener = listener;
                    String str = null;
                    String strValueOf = String.valueOf(error != null ? Integer.valueOf(error.statusCode) : null);
                    if (error != null && (bArr = error.data) != null) {
                        str = new String(bArr, Charsets.UTF_8);
                    }
                    commonPayResponseListener.onError(strValueOf, str);
                }

                @Override // Df.AAnYcst
                public void onSuccess(CommonPayResponseModel response) {
                    Objects.toString(response);
                    if (response == null || !response.getSuccess()) {
                        if (!Intrinsics.areEqual(response != null ? response.getResponse() : null, "92")) {
                            listener.onError(response != null ? response.getResponse() : null, response != null ? response.getMessage() : null);
                            return;
                        }
                    }
                    listener.onResponse();
                }

                @Override // Df.AAnYcst
                public void onSuccess(LitePayResponseModel response) {
                }

                @Override // Df.AAnYcst
                public void onSuccess(MandateResponse response) {
                    Objects.toString(response);
                    if (Intrinsics.areEqual(response != null ? response.getStatus() : null, "FAILURE")) {
                        listener.onError(response != null ? response.getRespCode() : null, response != null ? response.getRespMessage() : null);
                    } else {
                        listener.onResponse();
                    }
                }
            };
            if (isUpiCircle) {
                CommonPayDataModel commonPayData = NativeSDKUtility.getCommonPayData(payRequest, NativeSDKInteractor.this.integrityChecks, true);
                Objects.toString(commonPayData);
                MTSDKInteractor.eszJ2B0a.oyaOvpOs(context, commonPayData, aAnYcst, CJRCommonNetworkCall.VerticalId.PAYMENTS);
            } else if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                CreateMandateModel mandateData = NativeSDKUtility.getMandateData(payRequest);
                Objects.toString(mandateData);
                MTSDKInteractor.eszJ2B0a.bsO5Vo(context, mandateData, aAnYcst, CJRCommonNetworkCall.VerticalId.PAYMENTS);
            } else {
                CommonPayDataModel commonPayData$default = NativeSDKUtility.getCommonPayData$default(payRequest, NativeSDKInteractor.this.integrityChecks, false, 4, null);
                Objects.toString(commonPayData$default);
                MTSDKInteractor.eszJ2B0a.n84TFkA9(context, commonPayData$default, aAnYcst, CJRCommonNetworkCall.VerticalId.PAYMENTS);
            }
        }

        @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener
        public void checkBalance(final Activity activity, String accRefId, int requestCode, final UpiPushCallbackListener.CheckBalanceListener checkBalanceListener, String screenName, boolean supressBioAuth) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(checkBalanceListener, "checkBalanceListener");
            if (accRefId == null) {
                checkBalanceListener.onError(0, "AccRefId is null", false);
            } else {
                net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.oZ7qYn(accRefId, activity, requestCode, NativeSDKUtility.INSTANCE.getMetaInfo(screenName, this.$isOffUsAndNotDeepLink, Boolean.valueOf(supressBioAuth)), new UPICheckBalanceWrapper.UPICheckBalanceListener() { // from class: net.one97.paytm.nativesdk.NativeSDKInteractor$getUpiPushCallbackListener$1$checkBalance$1
                    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
                    public void onError(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum errorUPI) {
                        Intrinsics.checkNotNullParameter(errorUPI, "errorUPI");
                        String errorMessage = errorUPI.getErrorMessage(activity);
                        if (errorUPI.getErrorCode() == 4) {
                            errorMessage = "Something went wrong, please try again.";
                        }
                        checkBalanceListener.onError(errorUPI.getErrorCode(), errorMessage, true);
                    }

                    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
                    public void onFetchBalanceSuccess(String totalBalance, String availableBalance, String accountType) {
                        Intrinsics.checkNotNullParameter(accountType, "accountType");
                        checkBalanceListener.onFetchBalanceSuccess(availableBalance);
                    }

                    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
                    public void onRequestEnd() {
                        checkBalanceListener.onRequestEnd();
                    }

                    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
                    public void onRequestStart() {
                        checkBalanceListener.onRequestStart();
                    }
                });
            }
        }

        @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener
        public void checkPaytmVpa(Activity activity, String vpa, final UpiPushCallbackListener.CheckPaytmVpaListener listener) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(vpa, "vpa");
            Intrinsics.checkNotNullParameter(listener, "listener");
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.jAM6dcNA(activity, vpa, NativeSDKUtility.getMetaInfo$default(NativeSDKUtility.INSTANCE, null, this.$isOffUsAndNotDeepLink, null, 4, null), new Function1() { // from class: net.one97.paytm.nativesdk.IMpOqqn
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NativeSDKInteractor.C25931.checkPaytmVpa$lambda$2(listener, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
                }
            });
        }

        @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener
        public void fetchNewUpiProfile(Activity activity, UpiPushCallbackListener.UpiProfileListener upiProfileListener) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(upiProfileListener, "upiProfileListener");
            NativeSDKInteractor.this.fetchUpiProfile(activity, upiProfileListener, this.$isOffUsAndNotDeepLink);
        }

        @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener
        public void fetchPostpaidEligibility(Context context, UpiPushCallbackListener.PostpaidEligibilityCallback callback) {
            if (callback == null) {
                return;
            }
            NativeSDKInteractor.this.fetchPostpaidEligibility1(context, callback);
        }

        @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener
        public void fetchUpiSeqNo(Context context, UpiPushCallbackListener.FetchUpiSeqNoListener fetchUpiSeqNoListener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(fetchUpiSeqNoListener, "fetchUpiSeqNoListener");
            HashMap<String, String> map = new HashMap<>();
            map.put(SDKConstants.SEQUENCE_NUMBER, ZTkvew3.fIz14cTt());
            map.put("deviceId", ZTkvew3.c1pvtY(context));
            fetchUpiSeqNoListener.setUpiMetaData(map);
        }

        @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener
        public void onUpiPushTxnFailure(Activity activity, String amount, CustomVolleyError customVolleyError) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (TextUtils.isEmpty(NativeSDKInteractor.this.seqNo) || TextUtils.isEmpty(amount) || TextUtils.isEmpty(NativeSDKInteractor.this.payerVpa) || TextUtils.isEmpty(NativeSDKInteractor.this.payeeVpa)) {
                return;
            }
            HashMap map = new HashMap();
            String strQLLw0g = net.one97.paytm.pluginupi.common.network.XbU7b.eszJ2B0a.qLLw0g(activity);
            if (strQLLw0g != null) {
                map.put("trust", strQLLw0g);
            }
            map.put("deviceToken", Ce.LNd998w.eszJ2B0a(activity).ivfTYNl());
            net.one97.paytm.pluginupi.common.repository.HicDZW hicDZWOZ7qYn = Vj.MY3jR.oZ7qYn(activity);
            String str = NativeSDKInteractor.this.seqNo;
            String str2 = NativeSDKInteractor.this.upiTxnAmount;
            hicDZWOZ7qYn.dUI84("U66", str, str2 == null ? amount : str2, NativeSDKInteractor.this.payerVpa, NativeSDKInteractor.this.payeeVpa, map);
            Je.GU39Hcg.eLbhX59K(activity);
        }

        @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener
        public void openMPINScreen(Activity activity, Bundle inResponse) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(inResponse, "inResponse");
            NativeSDKInteractor.this.openMpinScreen(activity, inResponse, this.$isOffUsAndNotDeepLink);
        }

        @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener
        public void openMTUPIIntentFlow(Context context, String deeplink) {
            net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, context, deeplink, null, null, 8, null);
        }

        @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener
        public void setUpiPin(Activity activity, String accRefId, int requestCode, String screenName) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (accRefId == null) {
                return;
            }
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.nyeBEo(accRefId, activity, NativeSDKUtility.getMetaInfo$default(NativeSDKUtility.INSTANCE, screenName, this.$isOffUsAndNotDeepLink, null, 4, null), DirectPaymentBL.getInstance().getSetPinMtactivityResultLauncher());
        }

        @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener
        public void startUpiOnBoarding(Context activity, String upiType) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(upiType, "upiType");
            net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, activity, upiType.equals(SDKConstants.UPI_CREDIT_CARD) ? GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_KEY_UPI_CC_ONBOARDING_LINK, SDKConstants.PG_DEEPLINK_UPI_CC_ONBOARDING) : GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_KEY_UPI_BANK_ONBOARDING_LINK, SDKConstants.PG_DEEPLINK_UPI_BANK_ONBOARDING), null, null, 8, null);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.NativeSDKInteractor$getUpiWalletCallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000Q\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016JR\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u000eH\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u000eH\u0016J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u000eH\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0016J(\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006#"}, d2 = {"net/one97/paytm/nativesdk/NativeSDKInteractor$getUpiWalletCallback$1", "Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener;", "callMtForLitePay", "", "context", "Landroid/content/Context;", "litePayRequest", "Lorg/json/JSONObject;", "litePayListener", "Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener$LitePayResponseListener;", "getARQC", "activity", "Landroid/app/Activity;", "amount", "", SDKConstants.UPI_LITE_LRN_DETAIL, "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/LRNDetail;", SDKConstants.PAYEE_VPA, "payeeName", SDKConstants.PAYER_VPA, "txnType", SDKConstants.SEQUENCE_NUMBER, "arqcListener", "Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener$UpiWalletARQCListener;", "getUpiLiteBalance", "accountRef", "isLiteSyncRequired", "", "isUpiWalletBinded", "isUpiWalletSupported", SDKConstants.KEY_SYNC_LITE_REMOTELY, PayUtility.LRN, "upiSyncListener", "Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener$UpiWalletSyncListener;", "syncLiteSilently", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C25941 implements UpiWalletCallbackListener {
        public C25941() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r4v2, types: [T, com.paytm.integrity.securitymonitor.DeviceIntegrityObserver] */
        public static final void getARQC$lambda$0(Ref.ObjectRef objectRef, Activity activity) {
            objectRef.element = DeviceIntegrityObserver.INSTANCE.init((ComponentActivity) activity, net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.sMxPLer(activity));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getARQC$lambda$2$lambda$1(NativeSDKInteractor nativeSDKInteractor, UpiWalletCallbackListener.UpiWalletARQCListener upiWalletARQCListener, String str, Activity activity, String str2, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10, Map map) {
            nativeSDKInteractor.setIntegrityChecks(map);
            if (n1vNRFSd != null) {
                upiWalletARQCListener.failure(new CustomVolleyError(n1vNRFSd.networkResponse, n1vNRFSd.getUrl(), n1vNRFSd.getAlertMessage()), z10);
            } else {
                upiWalletARQCListener.success(str2, str, ZTkvew3.c1pvtY(activity), z10);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit syncLiteRemotely$lambda$3(UpiWalletCallbackListener.UpiWalletSyncListener upiWalletSyncListener, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (n1vNRFSd != null) {
                upiWalletSyncListener.failure(new CustomVolleyError(n1vNRFSd.networkResponse, n1vNRFSd.getUrl(), n1vNRFSd.getAlertMessage()));
            } else {
                upiWalletSyncListener.success(z10);
            }
            return Unit.INSTANCE;
        }

        @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener
        public void callMtForLitePay(Context context, JSONObject litePayRequest, final UpiWalletCallbackListener.LitePayResponseListener litePayListener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(litePayRequest, "litePayRequest");
            Intrinsics.checkNotNullParameter(litePayListener, "litePayListener");
            LitePayModel litePayModel = NativeSDKUtility.getLitePayModel(litePayRequest, NativeSDKInteractor.this.integrityChecks);
            Objects.toString(litePayModel);
            MTSDKInteractor.eszJ2B0a.c1pvtY(context, litePayModel, new Df.AAnYcst() { // from class: net.one97.paytm.nativesdk.NativeSDKInteractor$getUpiWalletCallback$1$callMtForLitePay$1
                @Override // Df.AAnYcst
                public void onError(NetworkResponse error) {
                    byte[] bArr;
                    Objects.toString(error);
                    UpiWalletCallbackListener.LitePayResponseListener litePayResponseListener = litePayListener;
                    String str = null;
                    String strValueOf = String.valueOf(error != null ? Integer.valueOf(error.statusCode) : null);
                    if (error != null && (bArr = error.data) != null) {
                        str = new String(bArr, Charsets.UTF_8);
                    }
                    litePayResponseListener.onError(strValueOf, str);
                }

                @Override // Df.AAnYcst
                public void onSuccess(LitePayResponseModel response) {
                    Objects.toString(response);
                    if (Intrinsics.areEqual(response != null ? response.getStatus() : null, "FAILURE")) {
                        litePayListener.onError(response != null ? response.getRespCode() : null, response != null ? response.getRespMessage() : null);
                    } else {
                        litePayListener.onResponse();
                    }
                }

                @Override // Df.AAnYcst
                public void onSuccess(MandateResponse response) {
                }

                @Override // Df.AAnYcst
                public void onSuccess(CommonPayResponseModel response) {
                }
            }, CJRCommonNetworkCall.VerticalId.PAYMENTS);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener
        public void getARQC(final Activity activity, String amount, LRNDetail lrnDetail, String payeeVpa, String payeeName, String payerVpa, String txnType, String seqNo, final UpiWalletCallbackListener.UpiWalletARQCListener arqcListener) {
            String pspName;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(lrnDetail, "lrnDetail");
            Intrinsics.checkNotNullParameter(payeeVpa, "payeeVpa");
            Intrinsics.checkNotNullParameter(payeeName, "payeeName");
            Intrinsics.checkNotNullParameter(payerVpa, "payerVpa");
            Intrinsics.checkNotNullParameter(txnType, "txnType");
            Intrinsics.checkNotNullParameter(arqcListener, "arqcListener");
            try {
                UpiLrnDetails upiLrnDetail = NativeSDKUtility.getUpiLrnDetail(lrnDetail);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (activity instanceof PaytmActivity) {
                    activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.AliKj1I
                        @Override // java.lang.Runnable
                        public final void run() {
                            NativeSDKInteractor.C25941.getARQC$lambda$0(objectRef, activity);
                        }
                    });
                }
                final String strFIz14cTt = seqNo == null ? ZTkvew3.fIz14cTt() : seqNo;
                VpaBankAccountDetail vpaBankAccountDetail = lrnDetail.getVpaBankAccountDetail();
                if (vpaBankAccountDetail == null || (pspName = vpaBankAccountDetail.getPspName()) == null) {
                    return;
                }
                final NativeSDKInteractor nativeSDKInteractor = NativeSDKInteractor.this;
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                PaytmActivity paytmActivity = (PaytmActivity) activity;
                Intrinsics.checkNotNull(strFIz14cTt);
                upiPluginUPILiteInteractor.asrpyB(paytmActivity, strFIz14cTt, amount, upiLrnDetail, payeeVpa, payeeName, payerVpa, txnType, pspName, CJRCommonNetworkCall.VerticalId.PAYMENTS, nativeSDKInteractor.flowNameLite, MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.ALL_IN_ONE_SDK : "payment_gateway", (DeviceIntegrityObserver) objectRef.element, new Function4() { // from class: net.one97.paytm.nativesdk.ItX6BnZf
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return NativeSDKInteractor.C25941.getARQC$lambda$2$lambda$1(nativeSDKInteractor, arqcListener, strFIz14cTt, activity, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2, ((Boolean) obj3).booleanValue(), (Map) obj4);
                    }
                });
            } catch (Exception e10) {
                arqcListener.failure(null, false);
                e10.getMessage();
            }
        }

        @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener
        public String getUpiLiteBalance(String accountRef) {
            Intrinsics.checkNotNullParameter(accountRef, "accountRef");
            return UpiPluginUPILiteInteractor.eszJ2B0a.bYzRfh(accountRef);
        }

        @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener
        public boolean isLiteSyncRequired(String accountRef) {
            Intrinsics.checkNotNullParameter(accountRef, "accountRef");
            return UpiPluginUPILiteInteractor.eszJ2B0a.owktvLvb(accountRef);
        }

        @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener
        public boolean isUpiWalletBinded(String accountRef) {
            Intrinsics.checkNotNullParameter(accountRef, "accountRef");
            return UpiPluginUPILiteInteractor.eszJ2B0a.ksKCnVS(accountRef);
        }

        @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener
        public boolean isUpiWalletSupported() {
            return UpiPluginUPILiteInteractor.eszJ2B0a.wsnPLH();
        }

        @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener
        public void syncLiteRemotely(Context context, String accountRef, String lrn, final UpiWalletCallbackListener.UpiWalletSyncListener upiSyncListener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(accountRef, "accountRef");
            Intrinsics.checkNotNullParameter(lrn, "lrn");
            Intrinsics.checkNotNullParameter(upiSyncListener, "upiSyncListener");
            UpiPluginUPILiteInteractor.eszJ2B0a.xaBTL6e((Activity) context, accountRef, lrn, null, new Function2() { // from class: net.one97.paytm.nativesdk.PGzD6265
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NativeSDKInteractor.C25941.syncLiteRemotely$lambda$3(upiSyncListener, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                }
            });
        }

        @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener
        public void syncLiteSilently(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            UpiPluginUPILiteInteractor.eszJ2B0a.hOufK((Activity) context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkForDeviceBinding(Activity context, final BankAuthFlowCallbackListener.DeviceBindingListener deviceBindingListener) {
        DeviceBindingManager deviceBindingManager = new DeviceBindingManager(getAuthDeviceBindingConfig(SDKConstants.WALLET_FLOW_TYPE_BANK_AUTH));
        if (deviceBindingManager.isDeviceBindingExist()) {
            deviceBindingListener.deviceBindingSuccess(false);
        } else {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            deviceBindingManager.initiateDeviceBinding((AppCompatActivity) context, new PBServiceDelegate() { // from class: net.one97.paytm.nativesdk.NativeSDKInteractor.checkForDeviceBinding.1
                @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
                public void onBankPasscodeBackPressed() {
                    PBServiceDelegate.DefaultImpls.onBankPasscodeBackPressed(this);
                }

                @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
                public void onError(boolean isUserCancelled, PBFailure error) {
                    deviceBindingListener.deviceBindingFailure(isUserCancelled);
                }

                @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
                public void onSuccess(PBSucess pbSuccess) {
                    deviceBindingListener.deviceBindingSuccess(true);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkForPostPaidDeviceBinding(Activity context, boolean isDeviceBindingRequired, boolean isSecuritySheildRequired, OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener deviceBindingListener) {
        boolean zMK94T = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.mK94T(context);
        if (isDeviceBindingRequired && !net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess()) {
            initiateOAuthDeviceBinding(SDKConstants.POSTPAID_FLOW_TYPE_OCL_AUTH, context, deviceBindingListener, isSecuritySheildRequired, zMK94T);
        } else if (!isSecuritySheildRequired || !zMK94T) {
            deviceBindingListener.deviceBindingSuccess(false, false);
        } else {
            deviceBindingListener.deviceBindingSuccess(false, true);
            checkAndInitiateSecuritySheildFlow(context);
        }
    }

    private final void fetchCircleDetails(Activity activity, net.one97.paytm.pluginupi.AAnYcst metaInfo, final UpiProfile upiProfile, final UpiPushCallbackListener.UpiProfileListener listener) {
        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.uTIfLNK0(activity, metaInfo, new Function1() { // from class: net.one97.paytm.nativesdk.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NativeSDKInteractor.fetchCircleDetails$lambda$12(listener, upiProfile, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchCircleDetails$lambda$12(UpiPushCallbackListener.UpiProfileListener upiProfileListener, UpiProfile upiProfile, net.one97.paytm.pluginupi.common.utils.GMtmhHQ result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            UpiCircleDetails upiCircleDetails = (UpiCircleDetails) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) result).eLbhX59K();
            upiCircleDetails.getPrimaryUser();
            List<UpiCircleSecondaryAccountDetail> secondaryAccountDetails = upiCircleDetails.getSecondaryAccountDetails();
            if (secondaryAccountDetails != null) {
                secondaryAccountDetails.size();
            }
            Objects.toString(upiCircleDetails.getMetaDetails());
            List<VpaBankAccountDetail> circleDetails = NativeSDKUtility.INSTANCE.getCircleDetails(upiCircleDetails);
            if (circleDetails != null) {
                upiProfile.setCircleDetails(circleDetails);
                circleDetails.size();
            }
        } else {
            if (!(result instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            ((net.one97.paytm.pluginupi.common.network.N1vNRFSd) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) result).eLbhX59K()).getAlertMessage();
        }
        upiProfileListener.onSuccess(upiProfile);
        return Unit.INSTANCE;
    }

    private final void fetchLrnAccountDetail(final Activity activity, final net.one97.paytm.pluginupi.AAnYcst metaInfo, final UpiLrnDetails lrnDetails, final UpiProfile profile, final boolean isCircleEligible, final UpiPushCallbackListener.UpiProfileListener listener) {
        String accRefId = lrnDetails.getAccRefId();
        if (accRefId == null || StringsKt.isBlank(accRefId)) {
            finishProfileAfterLrn(activity, metaInfo, profile, isCircleEligible, listener);
        } else {
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.yxejkub(activity, accRefId, metaInfo, new Function1() { // from class: net.one97.paytm.nativesdk.AXWzg4r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NativeSDKInteractor.fetchLrnAccountDetail$lambda$14(profile, lrnDetails, this, activity, metaInfo, isCircleEligible, listener, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchLrnAccountDetail$lambda$14(UpiProfile upiProfile, UpiLrnDetails upiLrnDetails, NativeSDKInteractor nativeSDKInteractor, Activity activity, net.one97.paytm.pluginupi.AAnYcst aAnYcst, boolean z10, UpiPushCallbackListener.UpiProfileListener upiProfileListener, net.one97.paytm.pluginupi.common.utils.GMtmhHQ either) {
        Intrinsics.checkNotNullParameter(either, "either");
        if (either instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            NativeSDKUtility.getLRNDetail(upiProfile, upiLrnDetails, (UpiSinglePspBankAccount) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) either).eLbhX59K());
            nativeSDKInteractor.finishProfileAfterLrn(activity, aAnYcst, upiProfile, z10, upiProfileListener);
        } else {
            if (!(either instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            Objects.toString(((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) either).eLbhX59K());
            nativeSDKInteractor.finishProfileAfterLrn(activity, aAnYcst, upiProfile, z10, upiProfileListener);
        }
        return Unit.INSTANCE;
    }

    private final void fetchLrnDetail(final Activity activity, final net.one97.paytm.pluginupi.AAnYcst metaInfo, final UpiProfile profile, final boolean isCircleEligible, final UpiPushCallbackListener.UpiProfileListener listener) {
        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.oyaOvpOs(activity, metaInfo, new Function1() { // from class: net.one97.paytm.nativesdk.NUIvmoc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NativeSDKInteractor.fetchLrnDetail$lambda$13(this.njNibPNp, activity, metaInfo, profile, isCircleEligible, listener, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchLrnDetail$lambda$13(NativeSDKInteractor nativeSDKInteractor, Activity activity, net.one97.paytm.pluginupi.AAnYcst aAnYcst, UpiProfile upiProfile, boolean z10, UpiPushCallbackListener.UpiProfileListener upiProfileListener, net.one97.paytm.pluginupi.common.utils.GMtmhHQ either) {
        Intrinsics.checkNotNullParameter(either, "either");
        if (either instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            UpiLrnDetails upiLrnDetails = (UpiLrnDetails) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) either).eLbhX59K();
            if (upiLrnDetails.getStatus() == null || !Intrinsics.areEqual("ACTIVE", upiLrnDetails.getStatus())) {
                nativeSDKInteractor.finishProfileAfterLrn(activity, aAnYcst, upiProfile, z10, upiProfileListener);
            } else {
                nativeSDKInteractor.fetchLrnAccountDetail(activity, aAnYcst, upiLrnDetails, upiProfile, z10, upiProfileListener);
            }
        } else {
            if (!(either instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            Objects.toString(((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) either).eLbhX59K());
            nativeSDKInteractor.finishProfileAfterLrn(activity, aAnYcst, upiProfile, z10, upiProfileListener);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchPostpaidEligibility1(Context context, final UpiPushCallbackListener.PostpaidEligibilityCallback postpaidEligibilityCallback) {
        if (context == null) {
            postpaidEligibilityCallback.onError(null, false);
        } else {
            MTSDKInteractor.eszJ2B0a.sMxPLer(context, new p230hf.AAnYcst(null, null, 3, null), new Df.RFQ3AA8() { // from class: net.one97.paytm.nativesdk.NativeSDKInteractor.fetchPostpaidEligibility1.1
                @Override // Df.RFQ3AA8
                public void onError(NetworkResponse networkResponse, boolean isTimeout) {
                    postpaidEligibilityCallback.onError(networkResponse, isTimeout);
                }

                @Override // Df.RFQ3AA8
                public void onSuccess(String rawResponse, PostpaidTransactionEligibilityResponse parsedResponse) {
                    Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
                    postpaidEligibilityCallback.onSuccess(rawResponse, NativeSDKInteractor.this.mapToNativePostpaidEligibilityResponse(parsedResponse));
                }
            }, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void fetchUpiProfile(final Activity activity, final UpiPushCallbackListener.UpiProfileListener listener, boolean fromMerchantSdk) {
        p023ak.MY3jR mY3jR;
        List listDUI84;
        final net.one97.paytm.pluginupi.AAnYcst metaInfo$default = NativeSDKUtility.getMetaInfo$default(NativeSDKUtility.INSTANCE, null, fromMerchantSdk, null, 4, null);
        net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
        boolean zMK94T = gU39Hcg.mK94T(activity, metaInfo$default);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final UpiProfile upiProfile = new UpiProfile(null, Boolean.valueOf(!zMK94T), Boolean.TRUE, null, null, null, 32, null);
        net.one97.paytm.pluginupi.RFQ3AA8.eLbhX59K(gU39Hcg, activity, metaInfo$default, false, new Function1() { // from class: net.one97.paytm.nativesdk.JmXmcSi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NativeSDKInteractor.fetchUpiProfile$lambda$8(objectRef, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
            }
        }, 4, null);
        if (zMK94T) {
            if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                gU39Hcg.mTWLV(activity, "SUBSCRIPTION", metaInfo$default, new Function1() { // from class: net.one97.paytm.nativesdk.Jg4Z0Io9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NativeSDKInteractor.fetchUpiProfile$lambda$9(upiProfile, listener, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
                    }
                });
                return;
            } else {
                gU39Hcg.bsO5Vo(activity, metaInfo$default, new Function1() { // from class: net.one97.paytm.nativesdk.XR9Xco
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NativeSDKInteractor.fetchUpiProfile$lambda$10(upiProfile, objectRef, this, activity, metaInfo$default, listener, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
                    }
                });
                return;
            }
        }
        if (GTMLoader.pGHyP().mK94T(this.keyShowUpiOnboarding, false)) {
            listener.onSuccess(upiProfile);
            return;
        }
        T t10 = objectRef.element;
        if (t10 == 0 || !((mY3jR = (p023ak.MY3jR) t10) == null || (listDUI84 = mY3jR.dUI84()) == null || !listDUI84.isEmpty())) {
            listener.onError();
        } else {
            listener.onSuccess(upiProfile);
        }
    }

    public static /* synthetic */ void fetchUpiProfile$default(NativeSDKInteractor nativeSDKInteractor, Activity activity, UpiPushCallbackListener.UpiProfileListener upiProfileListener, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        nativeSDKInteractor.fetchUpiProfile(activity, upiProfileListener, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit fetchUpiProfile$lambda$10(UpiProfile upiProfile, Ref.ObjectRef objectRef, NativeSDKInteractor nativeSDKInteractor, Activity activity, net.one97.paytm.pluginupi.AAnYcst aAnYcst, UpiPushCallbackListener.UpiProfileListener upiProfileListener, net.one97.paytm.pluginupi.common.utils.GMtmhHQ either) {
        Intrinsics.checkNotNullParameter(either, "either");
        if (either instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            List list = (List) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) either).eLbhX59K();
            Objects.toString(list);
            upiProfile.setRespDetails(NativeSDKUtility.getResponseDetail(list));
            boolean z10 = (!MerchantBL.getMerchantInstance().isUpiLiteEligible() || DirectPaymentBL.getInstance().isSubsCriptionFlow() || list.isEmpty()) ? false : true;
            p023ak.MY3jR mY3jR = (p023ak.MY3jR) objectRef.element;
            boolean z11 = mY3jR != null && mY3jR.rjljd6i();
            if (z10) {
                nativeSDKInteractor.fetchLrnDetail(activity, aAnYcst, upiProfile, z11, upiProfileListener);
            } else if (z11) {
                nativeSDKInteractor.fetchCircleDetails(activity, aAnYcst, upiProfile, upiProfileListener);
            } else {
                upiProfileListener.onSuccess(upiProfile);
            }
        } else {
            if (!(either instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            Objects.toString(((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) either).eLbhX59K());
            upiProfileListener.onError();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Object] */
    public static final Unit fetchUpiProfile$lambda$8(Ref.ObjectRef objectRef, net.one97.paytm.pluginupi.common.utils.GMtmhHQ either) {
        Intrinsics.checkNotNullParameter(either, "either");
        if (either instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            objectRef.element = ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) either).eLbhX59K();
        } else {
            if (!(either instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            Objects.toString(((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) either).eLbhX59K());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchUpiProfile$lambda$9(UpiProfile upiProfile, UpiPushCallbackListener.UpiProfileListener upiProfileListener, net.one97.paytm.pluginupi.common.utils.GMtmhHQ either) {
        Intrinsics.checkNotNullParameter(either, "either");
        if (either instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            List list = (List) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) either).eLbhX59K();
            Objects.toString(list);
            upiProfile.setRespDetails(NativeSDKUtility.getResponseDetail(list));
            upiProfileListener.onSuccess(upiProfile);
        } else {
            if (!(either instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            Objects.toString(((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) either).eLbhX59K());
            upiProfileListener.onError();
        }
        return Unit.INSTANCE;
    }

    private final void finishProfileAfterLrn(Activity activity, net.one97.paytm.pluginupi.AAnYcst metaInfo, UpiProfile profile, boolean isCircleEligible, UpiPushCallbackListener.UpiProfileListener listener) {
        if (isCircleEligible) {
            fetchCircleDetails(activity, metaInfo, profile, listener);
        } else {
            listener.onSuccess(profile);
        }
    }

    private final DeviceBindingConfig getAuthDeviceBindingConfig(String flowType) {
        return new DeviceBindingConfig(flowType, MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.ALL_IN_ONE_SDK : "payment_gateway", CJRCommonNetworkCall.VerticalId.PAYMENTS.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r4.equals(net.one97.paytm.nativesdk.Constants.SDKConstants.DC_TXN_SCOPE) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        if (r4.equals("bank_txn") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        if (p480pl.MY3jR.mTWLV() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        r4 = net.one97.paytm.gtm.GTMLoader.pGHyP().kHUok5hr(net.one97.paytm.nativesdk.Constants.SDKConstants.KEY_BANK_AUTH_CLIENT_ID_STAGING, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r4 = net.one97.paytm.gtm.GTMLoader.pGHyP().kHUok5hr(net.one97.paytm.nativesdk.Constants.SDKConstants.KEY_BANK_AUTH_CLIENT_ID, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String getClientId(java.lang.String r4) {
        /*
            r3 = this;
            int r0 = r4.hashCode()
            r1 = -1858766361(0xffffffff913579e7, float:-1.4315946E-28)
            java.lang.String r2 = ""
            if (r0 == r1) goto L47
            r1 = -1826971356(0xffffffff931aa124, float:-1.9516981E-27)
            if (r0 == r1) goto L1f
            r1 = -1337678166(0xffffffffb044a6aa, float:-7.154123E-10)
            if (r0 == r1) goto L16
            goto L4f
        L16:
            java.lang.String r0 = "dc_txn"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L50
            goto L4f
        L1f:
            java.lang.String r0 = "wallet_txn"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L28
            goto L4f
        L28:
            boolean r4 = p480pl.MY3jR.mTWLV()
            if (r4 == 0) goto L39
            net.one97.paytm.gtm.GTMLoader r4 = net.one97.paytm.gtm.GTMLoader.pGHyP()
            java.lang.String r0 = "PG_Wallet_ClientId_Staging"
            java.lang.String r4 = r4.kHUok5hr(r0, r2)
            goto L43
        L39:
            net.one97.paytm.gtm.GTMLoader r4 = net.one97.paytm.gtm.GTMLoader.pGHyP()
            java.lang.String r0 = "PG_Wallet_ClientId"
            java.lang.String r4 = r4.kHUok5hr(r0, r2)
        L43:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            return r4
        L47:
            java.lang.String r0 = "bank_txn"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L50
        L4f:
            return r2
        L50:
            boolean r4 = p480pl.MY3jR.mTWLV()
            if (r4 == 0) goto L61
            net.one97.paytm.gtm.GTMLoader r4 = net.one97.paytm.gtm.GTMLoader.pGHyP()
            java.lang.String r0 = "PG_Bank_ClientId_Staging"
            java.lang.String r4 = r4.kHUok5hr(r0, r2)
            goto L6b
        L61:
            net.one97.paytm.gtm.GTMLoader r4 = net.one97.paytm.gtm.GTMLoader.pGHyP()
            java.lang.String r0 = "PG_Bank_ClientId"
            java.lang.String r4 = r4.kHUok5hr(r0, r2)
        L6b:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.NativeSDKInteractor.getClientId(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r4.equals(net.one97.paytm.nativesdk.Constants.SDKConstants.DC_TXN_SCOPE) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        if (r4.equals("bank_txn") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        if (p480pl.MY3jR.mTWLV() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        r4 = net.one97.paytm.gtm.GTMLoader.pGHyP().kHUok5hr(net.one97.paytm.nativesdk.Constants.SDKConstants.KEY_BANK_AUTH_CLIENT_SECRET_STAGING, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r4 = net.one97.paytm.gtm.GTMLoader.pGHyP().kHUok5hr(net.one97.paytm.nativesdk.Constants.SDKConstants.KEY_BANK_AUTH_CLIENT_SECRET, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String getClientSecret(java.lang.String r4) {
        /*
            r3 = this;
            int r0 = r4.hashCode()
            r1 = -1858766361(0xffffffff913579e7, float:-1.4315946E-28)
            java.lang.String r2 = ""
            if (r0 == r1) goto L47
            r1 = -1826971356(0xffffffff931aa124, float:-1.9516981E-27)
            if (r0 == r1) goto L1f
            r1 = -1337678166(0xffffffffb044a6aa, float:-7.154123E-10)
            if (r0 == r1) goto L16
            goto L4f
        L16:
            java.lang.String r0 = "dc_txn"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L50
            goto L4f
        L1f:
            java.lang.String r0 = "wallet_txn"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L28
            goto L4f
        L28:
            boolean r4 = p480pl.MY3jR.mTWLV()
            if (r4 == 0) goto L39
            net.one97.paytm.gtm.GTMLoader r4 = net.one97.paytm.gtm.GTMLoader.pGHyP()
            java.lang.String r0 = "PG_Wallet_ClientSecret_Staging"
            java.lang.String r4 = r4.kHUok5hr(r0, r2)
            goto L43
        L39:
            net.one97.paytm.gtm.GTMLoader r4 = net.one97.paytm.gtm.GTMLoader.pGHyP()
            java.lang.String r0 = "PG_Wallet_ClientSecret"
            java.lang.String r4 = r4.kHUok5hr(r0, r2)
        L43:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            return r4
        L47:
            java.lang.String r0 = "bank_txn"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L50
        L4f:
            return r2
        L50:
            boolean r4 = p480pl.MY3jR.mTWLV()
            if (r4 == 0) goto L61
            net.one97.paytm.gtm.GTMLoader r4 = net.one97.paytm.gtm.GTMLoader.pGHyP()
            java.lang.String r0 = "PG_Bank_ClientSecret_Staging"
            java.lang.String r4 = r4.kHUok5hr(r0, r2)
            goto L6b
        L61:
            net.one97.paytm.gtm.GTMLoader r4 = net.one97.paytm.gtm.GTMLoader.pGHyP()
            java.lang.String r0 = "PG_Bank_ClientSecret"
            java.lang.String r4 = r4.kHUok5hr(r0, r2)
        L6b:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.NativeSDKInteractor.getClientSecret(java.lang.String):java.lang.String");
    }

    private final int getRequestId(String scope) {
        int iHashCode = scope.hashCode();
        if (iHashCode == -1858766361) {
            return !scope.equals("bank_txn") ? 0 : 1008;
        }
        if (iHashCode != -1826971356) {
            return (iHashCode == -1337678166 && scope.equals(SDKConstants.DC_TXN_SCOPE)) ? 1009 : 0;
        }
        if (!scope.equals(SDKConstants.WALLET_SCOPE_BANK_AUTH)) {
            return 0;
        }
        Integer REQ_CODE_2FA_ENTER_PASS = SDKConstants.REQ_CODE_2FA_ENTER_PASS;
        Intrinsics.checkNotNullExpressionValue(REQ_CODE_2FA_ENTER_PASS, "REQ_CODE_2FA_ENTER_PASS");
        return REQ_CODE_2FA_ENTER_PASS.intValue();
    }

    private final void initiateOAuthDeviceBinding(final String flowName, final Activity context, final OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener deviceBindingListener, final boolean isSecuritySheildRequired, final boolean isDeviceLockEnabled) {
        net.one97.paytm.oauth.utils.SFMiYa sFMiYaAXYSYCVY = new net.one97.paytm.oauth.utils.SFMiYa.MY3jR(flowName, "payment_gateway", CJRCommonNetworkCall.VerticalId.PAYMENTS.toString()).aXYSYCVY();
        net.one97.paytm.oauth.utils.Gyx10a gyx10a = net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        net.one97.paytm.oauth.utils.Gyx10a.zPJpxWz(gyx10a, (AppCompatActivity) context, sFMiYaAXYSYCVY, new p445og.RFQ3AA8() { // from class: net.one97.paytm.nativesdk.NativeSDKInteractor.initiateOAuthDeviceBinding.1
            @Override // p445og.RFQ3AA8
            public /* bridge */ /* synthetic */ void onFailure(boolean z10, String str, p475pg.Lx1jI lx1jI) {
                super.onFailure(z10, str, lx1jI);
            }

            @Override // p445og.RFQ3AA8
            public void onSuccess(Bundle metaInfo) {
                Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
                if (!Intrinsics.areEqual(flowName, SDKConstants.POSTPAID_FLOW_TYPE_OCL_AUTH)) {
                    deviceBindingListener.deviceBindingSuccess(true);
                } else if (!isSecuritySheildRequired || !isDeviceLockEnabled) {
                    deviceBindingListener.deviceBindingSuccess(true, false);
                } else {
                    deviceBindingListener.deviceBindingSuccess(true, true);
                    this.checkAndInitiateSecuritySheildFlow(context);
                }
            }

            @Override // p445og.RFQ3AA8
            public void onFailure(boolean isUserCancelled, String previousScreen, p475pg.Lx1jI errorType, Bundle metaInfo) {
                Intrinsics.checkNotNullParameter(previousScreen, "previousScreen");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
                deviceBindingListener.deviceBindingFailure(isUserCancelled);
            }

            @Override // p445og.RFQ3AA8
            public void onContinueWithOtpClicked() {
            }
        }, false, 8, null);
    }

    public static /* synthetic */ void initiateOAuthDeviceBinding$default(NativeSDKInteractor nativeSDKInteractor, String str, Activity activity, OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener oAuthDeviceBindingListener, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        nativeSDKInteractor.initiateOAuthDeviceBinding(str, activity, oAuthDeviceBindingListener, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NativePostpaidEligibilityResponse mapToNativePostpaidEligibilityResponse(PostpaidTransactionEligibilityResponse parsedResponse) {
        if (parsedResponse == null) {
            return null;
        }
        PostpaidEligibilityBaseResponse baseResponse = parsedResponse.getBaseResponse();
        NativePostpaidEligibilityResponse nativePostpaidEligibilityResponse = new NativePostpaidEligibilityResponse(parsedResponse.getStatus(), parsedResponse.getCode(), new NativePostpaidEligibilityBaseResponse(baseResponse != null ? baseResponse.getAvailableLimit() : null, baseResponse != null ? baseResponse.getUsableLimit() : null, baseResponse != null ? baseResponse.getAccountStatus() : null, baseResponse != null ? baseResponse.getMessage() : null, baseResponse != null ? baseResponse.getAction() : null));
        nativePostpaidEligibilityResponse.setNetworkResponse(parsedResponse.getNetworkResponse());
        return nativePostpaidEligibilityResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openBankAuthPasscodeScreen(Activity context, Bundle info, FDUIModel fdUIModel) {
        ArrayList arrayList;
        PBAuthServiceV2 pBAuthServiceV2 = new PBAuthServiceV2();
        pBAuthServiceV2.setScope(info.getString("scope", ""));
        String clientId = getClientId(pBAuthServiceV2.getScope());
        String clientSecret = getClientSecret(pBAuthServiceV2.getScope());
        Boolean bool = (Boolean) info.getSerializable(SDKConstants.AUTH_PASS_CODE_EXIST);
        if (bool == null) {
            pBAuthServiceV2.setPasscodeExist(PasscodeSetStatus.PASSCODE_SET_UNKNOWN);
        } else {
            pBAuthServiceV2.setPasscodeExist(bool.booleanValue() ? PasscodeSetStatus.PASSCODE_SET : PasscodeSetStatus.PASSCODE_NOT_SET);
        }
        pBAuthServiceV2.setClientId(clientId);
        pBAuthServiceV2.setUserToken(p497q7.LNd998w.d3penA(context));
        pBAuthServiceV2.setFlowType(info.getString("flowType", ""));
        pBAuthServiceV2.setRequestId(getRequestId(pBAuthServiceV2.getScope()));
        pBAuthServiceV2.setJwToken(NativeSDKUtility.getBankJWTAuthToken(clientId, clientSecret));
        pBAuthServiceV2.setDeviceBindingConfig(getAuthDeviceBindingConfig(pBAuthServiceV2.getFlowType()));
        if (Intrinsics.areEqual(pBAuthServiceV2.getScope(), "bank_txn")) {
            pBAuthServiceV2.setContextId(MerchantBL.getMerchantInstance().getOrderId());
            pBAuthServiceV2.setContextMetaData(NativeSDKUtility.getPpblContextParams(context));
        }
        if (fdUIModel != null) {
            PB2FAWidgetModel pB2FAWidgetModel = new PB2FAWidgetModel();
            List<FDUIModel.WidgetRowItem> rowList = fdUIModel.getRowList();
            if (rowList != null) {
                List<FDUIModel.WidgetRowItem> list = rowList;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (FDUIModel.WidgetRowItem widgetRowItem : list) {
                    PB2FAWidgetModel.PBWidgetRowItem pBWidgetRowItem = new PB2FAWidgetModel.PBWidgetRowItem();
                    pBWidgetRowItem.setImage(widgetRowItem.getImage());
                    pBWidgetRowItem.setLeftSubTitle(widgetRowItem.getLeftSubTitle());
                    pBWidgetRowItem.setLeftTitle(widgetRowItem.getLeftTitle());
                    pBWidgetRowItem.setRightText(widgetRowItem.getRightText());
                    arrayList.add(pBWidgetRowItem);
                }
            } else {
                arrayList = null;
            }
            pB2FAWidgetModel.setRowList(arrayList);
            PB2FAWidgetModel.PBWidgetFooterItem pBWidgetFooterItem = new PB2FAWidgetModel.PBWidgetFooterItem();
            FDUIModel.WidgetFooterItem footerItem = fdUIModel.getFooterItem();
            pBWidgetFooterItem.setRightText(footerItem != null ? footerItem.getRightText() : null);
            FDUIModel.WidgetFooterItem footerItem2 = fdUIModel.getFooterItem();
            pBWidgetFooterItem.setLeftText(footerItem2 != null ? footerItem2.getLeftText() : null);
            pB2FAWidgetModel.setFooterItem(pBWidgetFooterItem);
            pBAuthServiceV2.setWidgetModel(pB2FAWidgetModel);
        }
        PBAuthServiceV2.PBUIService pBUIService = new PBAuthServiceV2.PBUIService();
        pBUIService.setDescp(context.getString(net.one97.paytm.R.string.pg_passcode_screen_desc));
        pBUIService.setTitle(info.getString("title", ""));
        pBAuthServiceV2.setUiService(pBUIService);
        AL02fFI.qLLw0g(AL02fFI.eszJ2B0a, context, pBAuthServiceV2, null, null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, com.paytm.integrity.securitymonitor.DeviceIntegrityObserver] */
    public static final void openMpinScreen$lambda$0(Ref.ObjectRef objectRef, Activity activity) {
        objectRef.element = DeviceIntegrityObserver.INSTANCE.init((ComponentActivity) activity, net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.sMxPLer(activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openMpinScreen$lambda$3(String str, NativeSDKInteractor nativeSDKInteractor, final Activity activity, String str2, boolean z10, String str3, boolean z11, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z12, Map map, String str4) {
        String string;
        int i10;
        String str5;
        Intent intent = new Intent();
        intent.putExtra(SDKConstants.KEY_UPI_SUBTYPE, str);
        if (n1vNRFSd != null) {
            n1vNRFSd.getAlertMessage();
        }
        if (n1vNRFSd != null) {
            n1vNRFSd.getmErrorCode();
        }
        nativeSDKInteractor.setIntegrityChecks(map);
        if (!z10 || ((str3 == null || StringsKt.isBlank(str3)) && (str4 == null || StringsKt.isBlank(str4)))) {
            if (!StringsKt.equals(n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null, SDKConstants.MPIN_BACK_PRESS_MESSAGE, true) && !z12) {
                DialogUtility.showDialog(activity, activity.getString(net.one97.paytm.R.string.pg_upi_mpin_error_title), activity.getString(net.one97.paytm.R.string.pg_upi_mpin_error_message), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.H8UuVVi
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        NativeSDKInteractor.openMpinScreen$lambda$3$lambda$2(activity, dialogInterface, i11);
                    }
                });
            }
            if (n1vNRFSd == null || (str5 = n1vNRFSd.getmErrorCode()) == null || (string = str5.toString()) == null) {
                string = "";
            }
            intent.putExtra("errorCode", string);
            intent.putExtra("errorMessage", n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null);
            intent.putExtra("suppressError", z12);
            i10 = 0;
        } else {
            intent.putExtra(SDKConstants.PG_BIO_AUTH_CRED, str4);
            intent.putExtra(SDKConstants.EXTRA_UPI_MPIN, str3);
            intent.putExtra("seq_no", nativeSDKInteractor.seqNo);
            intent.putExtra("device_id", ZTkvew3.c1pvtY(activity));
            intent.putExtra(SDKConstants.EXTRA_PUSH_TYPE, str2);
            i10 = -1;
        }
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).resultFromActivity(1002, i10, intent);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openMpinScreen$lambda$3$lambda$2(Activity activity, DialogInterface dialogInterface, int i10) {
        if (activity.isFinishing()) {
            return;
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setIntegrityChecks(Map<String, ? extends Object> additionalMetaData) {
        if (additionalMetaData == null) {
            this.integrityChecks = null;
            return;
        }
        Object obj = additionalMetaData.get("integrityChecksJson");
        if (obj instanceof String) {
            this.integrityChecks = (String) obj;
        } else {
            this.integrityChecks = null;
        }
    }

    public final void checkAndInitiateSecuritySheildFlow(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.oauth.utils.HicDZW.rtsRj(net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a, context, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, "confirm", false, false, null, true, null, null, null, null, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), Boolean.TRUE, null, 10168, null);
    }

    public final BankAuthFlowCallbackListener getBankAuthFlowCallbackListener() {
        return new BankAuthFlowCallbackListener() { // from class: net.one97.paytm.nativesdk.NativeSDKInteractor.getBankAuthFlowCallbackListener.1
            @Override // net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener
            public void isDeviceBindingExist(Activity context, BankAuthFlowCallbackListener.DeviceBindingListener deviceBindingListener) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(deviceBindingListener, "deviceBindingListener");
                NativeSDKInteractor.this.checkForDeviceBinding(context, deviceBindingListener);
            }

            @Override // net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener
            public void openBankPasscodeScreen(Activity context, Bundle info, FDUIModel fdUIModel) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(info, "info");
                NativeSDKInteractor.this.openBankAuthPasscodeScreen(context, info, fdUIModel);
            }
        };
    }

    public final GTMHelper getGTMHelper() {
        return new GTMHelper() { // from class: net.one97.paytm.nativesdk.NativeSDKInteractor.getGTMHelper.1
            @Override // net.one97.paytm.nativesdk.common.listeners.GTMHelper
            public boolean getBoolean(String key, boolean defaultValue) {
                Intrinsics.checkNotNullParameter(key, "key");
                return GTMLoader.pGHyP().mK94T(key, defaultValue);
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.GTMHelper
            public int getInt(String key, int defaultValue) {
                Intrinsics.checkNotNullParameter(key, "key");
                return GTMLoader.pGHyP().pIeOLUO0(key, defaultValue);
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.GTMHelper
            public String getString(String key, String defaultValue) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
                String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(key, defaultValue);
                Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
                return strKHUok5hr;
            }
        };
    }

    public final OAuthDeviceBindingCallbackListener getOAuthDeviceBindingCallbackListener() {
        return new OAuthDeviceBindingCallbackListener() { // from class: net.one97.paytm.nativesdk.NativeSDKInteractor.getOAuthDeviceBindingCallbackListener.1
            @Override // net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener
            public void isDeviceBindingExist(Activity context, boolean isDeviceBindingRequired, boolean isSecuritySheildRequired, OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener deviceBindingListener) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(deviceBindingListener, "deviceBindingListener");
                NativeSDKInteractor.this.checkForPostPaidDeviceBinding(context, isDeviceBindingRequired, isSecuritySheildRequired, deviceBindingListener);
            }

            @Override // net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener
            public void isDeviceBindingExist(Activity context, OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener deviceBindingListener, String flowName) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(deviceBindingListener, "deviceBindingListener");
                Intrinsics.checkNotNullParameter(flowName, "flowName");
                if (net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, CJRCommonNetworkCall.VerticalId.PAYMENTS.toString(), null, null, false, 14, null).getSuccess()) {
                    deviceBindingListener.deviceBindingSuccess(false);
                } else {
                    NativeSDKInteractor.initiateOAuthDeviceBinding$default(NativeSDKInteractor.this, flowName, context, deviceBindingListener, false, false, 24, null);
                }
            }
        };
    }

    public final UpiPushCallbackListener getUpiPushCallbackListener(boolean isOffUsAndNotDeepLink) {
        return new C25931(isOffUsAndNotDeepLink);
    }

    public final UpiWalletCallbackListener getUpiWalletCallback() {
        return new C25941();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void openMpinScreen(final Activity activity, Bundle bundle, boolean isFromMerchantSDK) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("payee_name", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = bundle.getString(SDKConstants.NATIVESDK_PAYEE_VPA);
        if (string2 == null) {
            string2 = "";
        }
        bundle.getString(SDKConstants.NATIVESDK_MERCHANT_CODE);
        String string3 = bundle.getString(SDKConstants.NATIVESDK_USER_UPI_DETAILS);
        String string4 = bundle.getString("amount");
        if (string4 == null) {
            string4 = "";
        }
        final String string5 = bundle.getString(SDKConstants.EXTRA_PUSH_TYPE);
        boolean z10 = bundle.getBoolean("verifiedMerchant", false);
        String str = DirectPaymentBL.getInstance().isSubsCriptionFlow() ? "create" : null;
        String string6 = bundle.getString(SDKConstants.PG_BIO_AUTH_REF, null);
        Double dValueOf = Double.valueOf(bundle.getDouble(SDKConstants.PG_MAX_AMOUNT_BIO_AUTH));
        String string7 = bundle.getString(SDKConstants.NATIVESDK_MPIN_MANDATE_PAY_NOTE);
        final String string8 = bundle.getString(SDKConstants.KEY_UPI_SUBTYPE, "");
        Gson gson = new Gson();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (activity instanceof PaytmActivity) {
            activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.VI3TfJlk
                @Override // java.lang.Runnable
                public final void run() {
                    NativeSDKInteractor.openMpinScreen$lambda$0(objectRef, activity);
                }
            });
        }
        Object objFromJson = gson.fromJson(string3, (Class<Object>) UpiProfileDefaultBank.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        UpiProfileDefaultBank upiProfileDefaultBank = (UpiProfileDefaultBank) objFromJson;
        this.payeeVpa = string2;
        this.payerVpa = upiProfileDefaultBank.getVirtualAddress();
        this.upiTxnAmount = string4;
        List<BankAccountDetails.BankAccountCredentials> child = upiProfileDefaultBank.getDebitBank().getCredsAllowed().getChild();
        if (child != null) {
            List<BankAccountDetails.BankAccountCredentials> list = child;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (BankAccountDetails.BankAccountCredentials bankAccountCredentials : list) {
                Intrinsics.checkNotNull(bankAccountCredentials);
                arrayList2.add(NativeSDKUtility.mapUpiCredsAllowed(bankAccountCredentials));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.pluginupi.common.model.profile.UpiCredsAllowed>");
        this.seqNo = bundle.getString(SDKConstants.SEQUENCE_NUMBER, ZTkvew3.fIz14cTt());
        MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
        String str2 = this.payerVpa;
        String str3 = str2 != null ? str2 : "";
        String accRefId = upiProfileDefaultBank.getDebitBank().getAccRefId();
        String str4 = this.seqNo;
        net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc = DirectPaymentBL.getInstance().isSubsCriptionFlow() ? net.one97.paytm.pluginupi.common.utils.NUIvmoc.Mandate : net.one97.paytm.pluginupi.common.utils.NUIvmoc.Pay;
        ArrayList arrayList3 = arrayList;
        net.one97.paytm.pluginupi.common.model.LNd998w lNd998w = new net.one97.paytm.pluginupi.common.model.LNd998w(string, string7, null, str, upiProfileDefaultBank.getDebitBank().getBankName(), null, z10, isFromMerchantSDK, null, null, null, false, false, null, 16164, null);
        String pspName = upiProfileDefaultBank.getPspName();
        Intrinsics.checkNotNullExpressionValue(pspName, "getPspName(...)");
        mTSDKInteractor.myMyVU(activity, null, string4, string2, str3, accRefId, str4, nUIvmoc, arrayList3, pspName, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : lNd998w, CJRCommonNetworkCall.VerticalId.PAYMENTS, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & 4096) != 0 ? null : (DeviceIntegrityObserver) objectRef.element, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & 8192) != 0 ? null : dValueOf, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : string6, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : null, new Function7() { // from class: net.one97.paytm.nativesdk.Gyx10a
            @Override // kotlin.jvm.functions.Function7
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                return NativeSDKInteractor.openMpinScreen$lambda$3(string8, this, activity, string5, ((Boolean) obj).booleanValue(), (String) obj2, ((Boolean) obj3).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj4, ((Boolean) obj5).booleanValue(), (Map) obj6, (String) obj7);
            }
        });
    }
}
