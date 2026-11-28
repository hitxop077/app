package net.one97.paytm.addmoney.bankmoneytransfer;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.paytmbank.bankCommon.data.bankscope.BankTokenManager;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.bankmt.moneytransfer.ppsNew.MTCommManager;
import com.paytmbank.bankmt.mtwallet.models.DeviceBindingConfig;
import com.paytmbank.bankmt.mtwallet.models.PBServiceListener;
import com.paytmbank.bankmt.mtwallet.models.TwoFaPassCodeStatus;
import com.paytmbank.bankmt.mtwallet.models.TwoFaWalletAuthModel;
import com.paytmbank.bankmt.mtwallet.models.TwoFaWalletAuthUI;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.activity.BankFlowActivity;
import com.paytmbank.paymentsBank.twofa.DeviceBindingManager;
import com.paytmbank.paymentsBank.twofa.PBAuthServiceV2;
import com.paytmbank.paymentsBank.twofa.PBFailure;
import com.paytmbank.paymentsBank.twofa.PBServiceDelegate;
import com.paytmbank.paymentsBank.twofa.PBSucess;
import com.paytmbank.paymentsBank.twofa.PasscodeSetStatus;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.Uax1Qkb;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.utils.UvR31Td;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 h2\u00020\u0001:\u0001iB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000e\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0012J\u001f\u0010\u001e\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJU\u0010&\u001a\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010\t2\b\u0010!\u001a\u0004\u0018\u00010\t2\b\u0010\"\u001a\u0004\u0018\u00010\t2\b\u0010#\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010$\u001a\u0004\u0018\u00010\t2\b\u0010%\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b&\u0010'J7\u0010,\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010)\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-JE\u00104\u001a\u00020\u00192\b\u0010.\u001a\u0004\u0018\u00010\u00102\u000e\u00101\u001a\n\u0018\u00010/j\u0004\u0018\u0001`02\b\u00102\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u00103\u001a\u00020\rH\u0016¢\u0006\u0004\b4\u00105J#\u00108\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109JM\u0010<\u001a\u00020\u00192\b\u0010.\u001a\u0004\u0018\u00010\u00102\u000e\u00101\u001a\n\u0018\u00010/j\u0004\u0018\u0001`02\b\u00102\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010:\u001a\u00020\r2\u0006\u0010;\u001a\u00020\rH\u0016¢\u0006\u0004\b<\u0010=Jk\u0010D\u001a\u00020\u00192\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010>\u001a\u0004\u0018\u00010\t2\b\u0010?\u001a\u0004\u0018\u00010\t2\u001e\u0010B\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010@j\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u0001`A2\b\u0010C\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\t2\b\u0010+\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bD\u0010EJ\u0019\u0010G\u001a\u00020\t2\b\u0010F\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bG\u0010HJ#\u0010G\u001a\u00020\t2\b\u0010F\u001a\u0004\u0018\u00010\t2\b\u0010I\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bG\u0010JJ!\u0010L\u001a\u00020\r2\b\u0010F\u001a\u0004\u0018\u00010\t2\u0006\u0010K\u001a\u00020\rH\u0016¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u00020N2\b\u0010F\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bO\u0010PJ!\u0010O\u001a\u00020N2\b\u0010F\u001a\u0004\u0018\u00010\t2\u0006\u0010I\u001a\u00020NH\u0016¢\u0006\u0004\bO\u0010QJ-\u0010V\u001a\u00020\u00192\b\u0010.\u001a\u0004\u0018\u00010\u00102\b\u0010S\u001a\u0004\u0018\u00010R2\b\u0010U\u001a\u0004\u0018\u00010TH\u0016¢\u0006\u0004\bV\u0010WJ-\u0010Z\u001a\u00020\u00192\b\u0010.\u001a\u0004\u0018\u00010\u00102\b\u0010Y\u001a\u0004\u0018\u00010X2\b\u0010U\u001a\u0004\u0018\u00010TH\u0016¢\u0006\u0004\bZ\u0010[R\u0014\u0010_\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u001a\u0010c\u001a\b\u0012\u0002\b\u0003\u0018\u00010`8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010bR\u0014\u0010\b\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u0014\u0010f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bf\u0010g¨\u0006j"}, d2 = {"Lnet/one97/paytm/addmoney/bankmoneytransfer/BankMTCommunicator;", "Lcom/paytmbank/bankmt/moneytransfer/ppsNew/BankMTInterface;", "<init>", "()V", "Landroid/content/Context;", "newBase", "wrapContextByRestring", "(Landroid/content/Context;)Landroid/content/Context;", "context", "", "deepLink", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "", "handleDeepLink", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Z", "Landroid/app/Activity;", "isFromAppEvoke", "(Landroid/app/Activity;)Z", "getBankToken", "()Ljava/lang/String;", "Landroid/content/ContextWrapper;", "getBaseContext", "(Landroid/content/Context;)Landroid/content/ContextWrapper;", "mActivity", "", "showSessionTimeoutAlert", "(Landroid/app/Activity;)V", "instanceOfTransferToBank", "url", "checkDeepLinking", "(Landroid/content/Context;Ljava/lang/String;)V", TxnTagBottomSheetV3.EVENT_CATEGORY, "event_action", "event_label", "event_value", "screenName", "verticalName", "sendCustomGTMEvents", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "flow", "customMessage", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "sendHawkeyeCustomMessage", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;)V", "activity", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error1", "targetClassName", "isPreProcess", "handleError", "(Landroid/app/Activity;Ljava/lang/Exception;Ljava/lang/String;Landroid/os/Bundle;Z)V", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "checkErrorCode", "(Landroid/app/Activity;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)Z", "isStartForActivityRequired", "isToFinishActivity", "handleSessionTimeout", "(Landroid/app/Activity;Ljava/lang/Exception;Ljava/lang/String;Landroid/os/Bundle;ZZ)V", "category", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "value", "sendNewCustomGTMEventsWithMultipleLabel", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "key", "getStringFromGTM", "(Ljava/lang/String;)Ljava/lang/String;", "defaultValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "defValue", "getBooleanFromGTM", "(Ljava/lang/String;Z)Z", "", "getIntegerFromGTM", "(Ljava/lang/String;)I", "(Ljava/lang/String;I)I", "Lcom/paytmbank/bankmt/mtwallet/models/TwoFaWalletAuthModel;", "twoFaWalletModelForAuth", "Lcom/paytmbank/bankmt/mtwallet/models/PBServiceListener;", "listener", "launch2FAWallet", "(Landroid/app/Activity;Lcom/paytmbank/bankmt/mtwallet/models/TwoFaWalletAuthModel;Lcom/paytmbank/bankmt/mtwallet/models/PBServiceListener;)V", "Lcom/paytmbank/bankmt/mtwallet/models/DeviceBindingConfig;", "debConfig", "initiateDeviceBinding", "(Landroid/app/Activity;Lcom/paytmbank/bankmt/mtwallet/models/DeviceBindingConfig;Lcom/paytmbank/bankmt/mtwallet/models/PBServiceListener;)V", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "application", "Ljava/lang/Class;", "getAuthActivityClass", "()Ljava/lang/Class;", "authActivityClass", "getContext", "()Landroid/content/Context;", "isStagingEnvironment", "()Z", "Companion", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankMTCommunicator implements BankMTInterface {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TwoFaPassCodeStatus.values().length];
            try {
                iArr[TwoFaPassCodeStatus.PASSCODE_EXIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TwoFaPassCodeStatus.PASSCODE_DOES_NOT_EXIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TwoFaPassCodeStatus.UNKNOWN_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.addmoney.bankmoneytransfer.BankMTCommunicator$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a() {
            MTCommManager.INSTANCE.initData();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements PBServiceDelegate {
        final /* synthetic */ PBServiceListener $listener;

        public RFQ3AA8(PBServiceListener pBServiceListener) {
            this.$listener = pBServiceListener;
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onBankPasscodeBackPressed() {
            PBServiceDelegate.DefaultImpls.onBankPasscodeBackPressed(this);
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onError(boolean z10, PBFailure pBFailure) {
            String dataBindingError;
            if (this.$listener == null || pBFailure == null) {
                return;
            }
            String string = null;
            if (pBFailure.getDataBindingError() != null && (dataBindingError = pBFailure.getDataBindingError()) != null) {
                string = dataBindingError.toString();
            }
            this.$listener.onFailure(z10, string, pBFailure.getNetworkCustomError());
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onSuccess(PBSucess pBSucess) {
            PBServiceListener pBServiceListener = this.$listener;
            if (pBServiceListener == null || pBSucess == null || pBSucess != PBSucess.DEVICE_BINDING_SUCCESS) {
                return;
            }
            pBServiceListener.onDeviceBindingSuccess();
        }
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public void checkDeepLinking(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        p745yi.MY3jR.aXYSYCVY(context, url);
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public boolean checkErrorCode(Activity mActivity, PBNetworkCustomError error) {
        return UvR31Td.ivfTYNl(mActivity, Uax1Qkb.eszJ2B0a.dUI84(error));
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public Application getApplication() {
        return new CJRJarvisApplication();
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public Class<?> getAuthActivityClass() {
        return null;
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public String getBankToken() {
        String token = BankTokenManager.INSTANCE.getToken(PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
        return token == null ? "" : token;
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public ContextWrapper getBaseContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ContextWrapper(context);
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public boolean getBooleanFromGTM(String key, boolean defValue) {
        if (key != null) {
            return BankAppManager.INSTANCE.aXYSYCVY().getBoolean(key, defValue);
        }
        return false;
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public Context getContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public int getIntegerFromGTM(String key) {
        if (key != null) {
            return BankAppManager.getInteger$default(BankAppManager.INSTANCE.aXYSYCVY(), key, 0, 2, null);
        }
        return 0;
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public String getStringFromGTM(String key) {
        String string$default;
        return (key == null || (string$default = BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), key, null, 2, null)) == null) ? "" : string$default;
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public boolean handleDeepLink(Context context, String deepLink, Bundle bundle) {
        return Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, context, deepLink, null, null, 8, null);
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public void handleError(Activity activity, Exception error1, String targetClassName, Bundle bundle, boolean isPreProcess) {
        UvR31Td.uTIfLNK0(activity, error1, targetClassName, bundle, isPreProcess);
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public void initiateDeviceBinding(Activity activity, DeviceBindingConfig debConfig, PBServiceListener listener) {
        DeviceBindingManager deviceBindingManager = new DeviceBindingManager(new com.paytmbank.paymentsBank.twofa.DeviceBindingConfig(debConfig != null ? debConfig.getFlowName() : null, debConfig != null ? debConfig.getScreenName() : null, debConfig != null ? debConfig.getVerticalName() : null));
        if (!deviceBindingManager.isBankDeviceBindingExist()) {
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            deviceBindingManager.initiateBankDeviceBinding((AppCompatActivity) activity, new RFQ3AA8(listener));
        } else if (listener != null) {
            listener.onDeviceBindingSuccess();
        }
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public boolean instanceOfTransferToBank(Activity mActivity) {
        return false;
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public boolean isFromAppEvoke(Activity context) {
        return false;
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public boolean isStagingEnvironment() {
        return p480pl.MY3jR.mTWLV();
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public void launch2FAWallet(Activity activity, TwoFaWalletAuthModel twoFaWalletModelForAuth, PBServiceListener listener) {
        TwoFaWalletAuthUI twoFaWalletAuthUIModel;
        TwoFaWalletAuthUI twoFaWalletAuthUIModel2;
        TwoFaWalletAuthUI twoFaWalletAuthUIModel3;
        TwoFaWalletAuthUI twoFaWalletAuthUIModel4;
        DeviceBindingConfig deviceBindingConfig;
        DeviceBindingConfig deviceBindingConfig2;
        DeviceBindingConfig deviceBindingConfig3;
        PBAuthServiceV2 pBAuthServiceV2 = new PBAuthServiceV2();
        String descp = null;
        pBAuthServiceV2.setScope(String.valueOf(twoFaWalletModelForAuth != null ? twoFaWalletModelForAuth.getScope() : null));
        pBAuthServiceV2.setClientId(String.valueOf(twoFaWalletModelForAuth != null ? twoFaWalletModelForAuth.getClientId() : null));
        pBAuthServiceV2.setUserToken(String.valueOf(twoFaWalletModelForAuth != null ? twoFaWalletModelForAuth.getUserToken() : null));
        pBAuthServiceV2.setJwToken(String.valueOf(twoFaWalletModelForAuth != null ? twoFaWalletModelForAuth.getJwToken() : null));
        pBAuthServiceV2.setFlowType(String.valueOf(twoFaWalletModelForAuth != null ? twoFaWalletModelForAuth.getFlowType() : null));
        boolean z10 = false;
        pBAuthServiceV2.setRequestId(twoFaWalletModelForAuth != null ? twoFaWalletModelForAuth.getRequestId() : 0);
        pBAuthServiceV2.setSingleUseToken(twoFaWalletModelForAuth != null && twoFaWalletModelForAuth.isSingleUseToken());
        pBAuthServiceV2.setDeviceBindingConfig(new com.paytmbank.paymentsBank.twofa.DeviceBindingConfig((twoFaWalletModelForAuth == null || (deviceBindingConfig3 = twoFaWalletModelForAuth.getDeviceBindingConfig()) == null) ? null : deviceBindingConfig3.getFlowName(), (twoFaWalletModelForAuth == null || (deviceBindingConfig2 = twoFaWalletModelForAuth.getDeviceBindingConfig()) == null) ? null : deviceBindingConfig2.getScreenName(), (twoFaWalletModelForAuth == null || (deviceBindingConfig = twoFaWalletModelForAuth.getDeviceBindingConfig()) == null) ? null : deviceBindingConfig.getVerticalName()));
        pBAuthServiceV2.setContextId(twoFaWalletModelForAuth != null ? twoFaWalletModelForAuth.getContextId() : null);
        pBAuthServiceV2.setContextMetaData(twoFaWalletModelForAuth != null ? twoFaWalletModelForAuth.getContextMetaData() : null);
        TwoFaPassCodeStatus passcodeStatus = twoFaWalletModelForAuth != null ? twoFaWalletModelForAuth.getPasscodeStatus() : null;
        int i10 = passcodeStatus == null ? -1 : AAnYcst.eszJ2B0a[passcodeStatus.ordinal()];
        if (i10 == 1) {
            pBAuthServiceV2.setPasscodeExist(PasscodeSetStatus.PASSCODE_SET);
        } else if (i10 == 2) {
            pBAuthServiceV2.setPasscodeExist(PasscodeSetStatus.PASSCODE_NOT_SET);
        } else if (i10 == 3) {
            pBAuthServiceV2.setPasscodeExist(PasscodeSetStatus.PASSCODE_SET_UNKNOWN);
        }
        PBAuthServiceV2.PBUIService pBUIService = new PBAuthServiceV2.PBUIService();
        pBUIService.setTitle(String.valueOf((twoFaWalletModelForAuth == null || (twoFaWalletAuthUIModel4 = twoFaWalletModelForAuth.getTwoFaWalletAuthUIModel()) == null) ? null : twoFaWalletAuthUIModel4.getTitle()));
        if (twoFaWalletModelForAuth != null && (twoFaWalletAuthUIModel3 = twoFaWalletModelForAuth.getTwoFaWalletAuthUIModel()) != null) {
            descp = twoFaWalletAuthUIModel3.getDescp();
        }
        pBUIService.setDescp(String.valueOf(descp));
        pBUIService.setBiometricRequired((twoFaWalletModelForAuth == null || (twoFaWalletAuthUIModel2 = twoFaWalletModelForAuth.getTwoFaWalletAuthUIModel()) == null || !twoFaWalletAuthUIModel2.isBiometricRequired()) ? false : true);
        if (twoFaWalletModelForAuth != null && (twoFaWalletAuthUIModel = twoFaWalletModelForAuth.getTwoFaWalletAuthUIModel()) != null && twoFaWalletAuthUIModel.isForgetPasscodeFlowRequired()) {
            z10 = true;
        }
        pBUIService.setForgetPasscodeFlowRequired(z10);
        pBAuthServiceV2.setUiService(pBUIService);
        pBAuthServiceV2.setBankAuthDeb(true);
        Intent intent = new Intent();
        intent.setPackage("com.paytmbank");
        intent.setAction(PaymentBankConstants.ACTION_TWO_FA_FLOW_PHASE_TWO);
        intent.putExtra("bank_auth_cred_v2", pBAuthServiceV2);
        if (activity != null) {
            intent.setClass(activity, BankFlowActivity.class);
        }
        if (activity != null) {
            activity.startActivityForResult(intent, 1701);
        }
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public Context wrapContextByRestring(Context newBase) {
        return new ContextWrapper(newBase);
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public int getIntegerFromGTM(String key, int defaultValue) {
        if (key != null) {
            return BankAppManager.INSTANCE.aXYSYCVY().getInteger(key, defaultValue);
        }
        return 0;
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public String getStringFromGTM(String key, String defaultValue) {
        if (key != null) {
            String string = defaultValue != null ? BankAppManager.INSTANCE.aXYSYCVY().getString(key, defaultValue) : "";
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public void sendHawkeyeCustomMessage(Context context, String flow, String screenName, String customMessage, PBCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(context, gVZkz.tTeVADfLRGvb);
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        if (BankAppManager.INSTANCE.aXYSYCVY().getBoolean("isBankMtHawkEyeEnabled", true)) {
            PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload = new PBHawkeyeErrorHandler.PBHawkEyePayload();
            pBHawkEyePayload.setVerticalName("PB_MONEY_TRANSFER");
            pBHawkEyePayload.setScreenName(screenName);
            pBHawkEyePayload.setFlownName(flow);
            pBHawkEyePayload.setCustomMessage(customMessage);
            pBHawkEyePayload.setUserFacing("None");
            PBHawkeyeErrorHandler.INSTANCE.sendEventToPaytmBankErrorAnalytics(pBHawkEyePayload, "LocalError", context, true);
        }
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public void showSessionTimeoutAlert(Activity mActivity) {
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public void sendCustomGTMEvents(String eventCategory, String event_action, String event_label, String event_value, Context context, String screenName, String verticalName) {
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public void sendNewCustomGTMEventsWithMultipleLabel(Context context, String category, String action, ArrayList<String> labels, String value, String screenName, String verticalId) {
    }

    @Override // com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface
    public void handleSessionTimeout(Activity activity, Exception error1, String targetClassName, Bundle bundle, boolean isStartForActivityRequired, boolean isToFinishActivity) {
    }
}
