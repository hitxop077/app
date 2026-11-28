package net.one97.paytm.walletpassbook;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.bankCommon.data.bankscope.BankTokenManager;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.CJRP2BStatus;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.beans.mlv.MerchantItem;
import com.paytmbank.walletnew.passbook.mapping.IPassbookListener;
import com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utils.KYCInfoListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import net.one97.paytm.AJROrderSummaryActivity;
import net.one97.paytm.AJRWebViewActivity;
import net.one97.paytm.Uax1Qkb;
import net.one97.paytm.addmoney.AddMoneyDataProvider;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.deeplink.AL02fFI;
import net.one97.paytm.deeplink.QChIE25g;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.gtm.LNd998w;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.ItX6BnZf;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.Qq2TyU2J;
import net.one97.paytm.utils.YcaGN;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p563se.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class WalletPassbookImplProvider implements IPassbookListener {
    private static final String TAG = "PassbookImplProvider";
    private static WalletPassbookImplProvider mInstance;
    private String cstDefaultValue = "paytmmp://mini-app?aId=5bdde7c737ee423b98beb769b281df5e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXJhbXMiOiI/ZmVhdHVyZXR5cGU9Y29tbW9uX21pbmkmb3Blbl9zY3JlZW49Y3N0X2Zsb3cifQ==&verticalId=2";
    Object mAddMoneyHelper;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ PBNetworkCommonApiListener njNibPNp;

        public AAnYcst(PBNetworkCommonApiListener pBNetworkCommonApiListener) {
            this.njNibPNp = pBNetworkCommonApiListener;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            Uax1Qkb uax1Qkb = Uax1Qkb.eszJ2B0a;
            PBNetworkCustomError pBNetworkCustomErrorOsx7Pl0E = uax1Qkb.osx7Pl0E(networkCustomError);
            this.njNibPNp.handleErrorCode(i10, uax1Qkb.ivfTYNl(iJRPaytmDataModel), pBNetworkCustomErrorOsx7Pl0E);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            this.njNibPNp.onApiSuccess(Uax1Qkb.eszJ2B0a.eszJ2B0a(iJRPaytmDataModel));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public class MY3jR implements IVerticalCallbackListener {
        public final /* synthetic */ PassbookAppUtils.PassCallbackListener eszJ2B0a;

        public MY3jR(PassbookAppUtils.PassCallbackListener passCallbackListener) {
            this.eszJ2B0a = passCallbackListener;
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Pair pair) {
            this.eszJ2B0a.onSuccess((String) pair.getSecond());
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        public void onError(SFVerticalErrorModel sFVerticalErrorModel) {
            this.eszJ2B0a.onError(sFVerticalErrorModel.getErrorMsg());
        }
    }

    private WalletPassbookImplProvider() {
    }

    public static void init() {
        if (mInstance == null) {
            mInstance = new WalletPassbookImplProvider();
        }
        PassbookHelper.init(mInstance);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void callLoginActivity(Activity activity) {
        p227hc.MY3jR.eszJ2B0a(activity);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public boolean checkErrorCodeFromCommonUtility(Activity activity, Exception exc) {
        return net.one97.paytm.walletpassbook.MY3jR.eszJ2B0a(activity, exc);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void fireDeeplink(String str, Activity activity) {
        p745yi.MY3jR.eszJ2B0a(activity, str);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public Class<?> getAJROrderSummaryActivityClass() {
        return AJROrderSummaryActivity.class;
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public Intent getAddMoneyBankActivityIntent(Context context) {
        return YcaGN.eszJ2B0a.eLbhX59K(context);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void getAddMoneyMethod(String str) {
        AddMoneyDataProvider addMoneyDataProviderEszJ2B0a = AddMoneyDataProvider.INSTANCE.eszJ2B0a();
        Objects.requireNonNull(addMoneyDataProviderEszJ2B0a);
        addMoneyDataProviderEszJ2B0a.addMoney(this.mAddMoneyHelper, str);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public String getAddMoneyPassbookHide(Context context) {
        return GTMLoader.pGHyP().eszJ2B0a();
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public Class<?> getAddMoneyToGVActivity() {
        AddMoneyDataProvider addMoneyDataProviderEszJ2B0a = AddMoneyDataProvider.INSTANCE.eszJ2B0a();
        Objects.requireNonNull(addMoneyDataProviderEszJ2B0a);
        return addMoneyDataProviderEszJ2B0a.getAddmoneyToGvActivity();
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public Class<?> getAddMoneyToPPBActivity() {
        AddMoneyDataProvider addMoneyDataProviderEszJ2B0a = AddMoneyDataProvider.INSTANCE.eszJ2B0a();
        Objects.requireNonNull(addMoneyDataProviderEszJ2B0a);
        return addMoneyDataProviderEszJ2B0a.getIntentForAJrBankActivity();
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public Context getApplicationContext() {
        return CJRJarvisApplication.getAppContext();
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public String getApplicationId() {
        return "net.one97.paytm";
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public Class<?> getAuthActivityClass() {
        return AJRAuthActivity.class;
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public String getBankSSOToken() {
        BankTokenManager bankTokenManager = BankTokenManager.INSTANCE;
        PBCommonNetworkCall.VerticalId verticalId = PBCommonNetworkCall.VerticalId.PB_WALLET;
        bankTokenManager.getENCToken(verticalId);
        return bankTokenManager.getENCToken(verticalId);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public boolean getBooleanFromGTM(String str, boolean z10) {
        return BankAppManager.getInstance().getBoolean(str, z10);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public String getCSTHelpineCallingNumber(Context context) {
        return GTMLoader.pGHyP().gA0EO();
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public Intent getEditEmailIdIntent(Context context) {
        return net.one97.paytm.walletpassbook.MY3jR.eLbhX59K(context);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public String getGiftVoucherPurchaseEnable(Context context) {
        return GTMLoader.pGHyP().baBvqf();
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public String getGiftVoucherTitleNew(Context context) {
        return GTMLoader.pGHyP().zlPyDfl();
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public int getIntFromGTM(String str) {
        return BankAppManager.getInstance().getInteger(str, 0);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public int getIsKycExpired(Context context, KYCInfoListener kYCInfoListener) {
        QChIE25g.eszJ2B0a.zDWsfFRp(context, 2, kYCInfoListener);
        return 1;
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public boolean getIsMinKyc(Context context) {
        AddMoneyDataProvider addMoneyDataProviderEszJ2B0a = AddMoneyDataProvider.INSTANCE.eszJ2B0a();
        if (addMoneyDataProviderEszJ2B0a != null) {
            return addMoneyDataProviderEszJ2B0a.getIsMinKyc();
        }
        return false;
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public int getKYCUserStatus(Context context) {
        AddMoneyDataProvider addMoneyDataProviderEszJ2B0a = AddMoneyDataProvider.INSTANCE.eszJ2B0a();
        if (addMoneyDataProviderEszJ2B0a != null) {
            return addMoneyDataProviderEszJ2B0a.getKYCUserStatus();
        }
        return 0;
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public Class<?> getMoneyTransferV3Activity() {
        return null;
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public Unit getOnDetachFromFragment() {
        AddMoneyDataProvider addMoneyDataProviderEszJ2B0a = AddMoneyDataProvider.INSTANCE.eszJ2B0a();
        Objects.requireNonNull(addMoneyDataProviderEszJ2B0a);
        addMoneyDataProviderEszJ2B0a.onDetachFromFragment(this.mAddMoneyHelper);
        return null;
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public String getP2BBlockedStateStatus(Context context) {
        return GTMLoader.pGHyP().pjLCAo();
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public boolean getP2BMoneyTransferStatus(Context context) {
        return GTMLoader.pGHyP().ixFdeR();
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public String getPgToken(PBPGTokenList pBPGTokenList) {
        return net.one97.paytm.walletpassbook.MY3jR.zDWsfFRp(pBPGTokenList);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public String getSavingAccountHelpVisible(Context context) {
        return GTMLoader.pGHyP().pRC4y();
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public String getStringFromGTM(String str) {
        return BankAppManager.getInstance().getString(str, "");
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public String getStringFromGTMContainer4(String str) {
        return GTMLoader.pGHyP().kHUok5hr(str, "");
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void getUserName(Context context, PassbookAppUtils.PassCallbackListener passCallbackListener) {
        Qq2TyU2J.eszJ2B0a.dUI84(context, new MY3jR(passCallbackListener));
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public Class<?> getWalletAdmoneyActivity() {
        AddMoneyDataProvider addMoneyDataProviderEszJ2B0a = AddMoneyDataProvider.INSTANCE.eszJ2B0a();
        Objects.requireNonNull(addMoneyDataProviderEszJ2B0a);
        return addMoneyDataProviderEszJ2B0a.getWalletAddMoneyActivity();
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void getWalletTokenFromJarvis(Activity activity, PBNetworkCommonApiListener pBNetworkCommonApiListener, PBCommonNetworkCall.VerticalId verticalId) {
        O0DWnU.zPJpxWz(activity, new AAnYcst(pBNetworkCommonApiListener), CJRCommonNetworkCall.VerticalId.WALLET);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public ContextWrapper getWrapedContextWithRestring(Context context) {
        return W7Cnq5.osx7Pl0E(context);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public boolean getisAddMoneyToPpb2Enabled(Context context) {
        return GTMLoader.pGHyP().mpAwBV();
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void initializeAddMoneyHelper() {
        if (this.mAddMoneyHelper == null) {
            this.mAddMoneyHelper = AddMoneyListenerProvider.getAddMoneyListener().initCJRAddmoneyHelper();
        }
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public boolean isPaytmBank() {
        return ItX6BnZf.eLbhX59K();
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public boolean isWalletAddMoneyCTAEnabled() {
        String stringFromGTM = getStringFromGTM(AddMoneyGTMConstants.WALLET_ADD_MONEY_CTA_ENABLED, AddMoneyConstants.WALLET_COMPLIANCE_DEFAULT_VERSION);
        if (stringFromGTM == null || stringFromGTM.isEmpty()) {
            return false;
        }
        return CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringFromGTM, Lx1jI.aNB31q(getApplicationContext()));
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public boolean isWalletAutoAddMoneyCTAEnabled() {
        String stringFromGTM = getStringFromGTM(AddMoneyGTMConstants.WALLET_AUTO_ADD_MONEY_CTA_ENABLED, AddMoneyConstants.WALLET_COMPLIANCE_DEFAULT_VERSION);
        if (stringFromGTM == null || stringFromGTM.isEmpty()) {
            return false;
        }
        return CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringFromGTM, Lx1jI.aNB31q(getApplicationContext()));
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public boolean isWalletBuySendGVCTAEnabled() {
        String stringFromGTM = getStringFromGTM(AddMoneyGTMConstants.WALLET_BUY_SEND_GV_CTA_ENABLED, AddMoneyConstants.WALLET_COMPLIANCE_DEFAULT_VERSION);
        if (stringFromGTM == null || stringFromGTM.isEmpty()) {
            return false;
        }
        return CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringFromGTM, Lx1jI.aNB31q(getApplicationContext()));
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void launchH5ForMLV(String str, MerchantItem merchantItem) {
        Bundle bundle = new Bundle();
        bundle.putString("balancePoints", merchantItem.getBalancePoints());
        bundle.putString(SDKConstants.KEY_MERCHANT_ID, merchantItem.getMerchantId());
        bundle.putString("name", merchantItem.getName());
        bundle.putString("logo", merchantItem.getLogo());
        bundle.putString(SFMiYa.UTILITY_KEY_DESCRIPTION, merchantItem.getDescription());
        bundle.putString("status", merchantItem.getStatus());
        bundle.putString("txnListUrl", merchantItem.getTxnListUrl());
        bundle.putBoolean("showTitleBar", false);
        UjGBKKw.qLLw0g().n84TFkA9("WALLET", "fd0f0ecc57a10b7ddd45e29d12415dd1b9e5147e", str, bundle, null, false, getApplicationContext());
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public Intent openAJRCSTOrderIssuesClassForToll(Activity activity, PBNetworkDataModel pBNetworkDataModel) {
        net.one97.paytm.deeplink.AAnYcst.eLbhX59K(getApplicationContext(), new Bundle());
        return null;
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public Intent openAJRTransferToBankActivityClass(Activity activity, CJRP2BStatus cJRP2BStatus) {
        return null;
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void openActivityWithAction(Context context, Intent intent) {
        AL02fFI.eszJ2B0a.osx7Pl0E(context, intent);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void openCSTOrderIssueClass(AppCompatActivity appCompatActivity, PBCJRTransaction pBCJRTransaction) {
        p745yi.MY3jR.eszJ2B0a(appCompatActivity, GTMLoader.pGHyP().kHUok5hr("amWalletPassbookTxnDetailsCstDeeplink", this.cstDefaultValue));
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void openTransferToBankActivity(Activity activity, CJRP2BStatus cJRP2BStatus, Intent intent) {
        net.one97.paytm.walletpassbook.MY3jR.ivfTYNl(activity, cJRP2BStatus, intent);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void openWebViewActivity(Context context, String str, String str2) {
        Intent intent = new Intent(context, (Class<?>) AJRWebViewActivity.class);
        intent.putExtra("url", str);
        intent.putExtra("title", str2);
        context.startActivity(intent);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void sendCustomEventWithMap(String str, Map<String, ?> map, Context context) {
        LNd998w.jwHWK("custom_event", map, getApplicationContext());
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void sendCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        LNd998w.tV9jQB5(context.getApplicationContext(), str, str2, str3, str4, str5, str6);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void sendNewCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        LNd998w.tLvuDX9(context, str, str2, str3, str4, str5, str6, str7);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void sendNewCustomGTMEventsWithMultipleLabel(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, String str5) {
        LNd998w.iH2Sq1o7(context, str, str2, arrayList, str3, str4, str5);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void sendOpenScreenGTMEventWithMultipleLabels(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, String str5) {
        LNd998w.q621agW(context, str, str2, arrayList, str3, str4, str5);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void sendOpenScreenWithDeviceInfo(String str, String str2, Context context) {
        LNd998w.wsnPLH(str, str2, context);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void sendOpenScreenWithDeviceInfoWST(String str, String str2, Context context) {
        LNd998w.mdZSo(str, str2, context, "all");
    }

    public void sendSessionTimedOutHawkeyeError() {
        HashMap<String, String> map = new HashMap<>();
        map.put("errorMsg", "session timed out");
        AddMoneyDataProvider.INSTANCE.eszJ2B0a().sendSilentHawkEyeEvent(map);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        sendSessionTimedOutHawkeyeError();
        BankTokenManager.INSTANCE.initiateBankPasscode(activity, PBCommonNetworkCall.VerticalId.PB_WALLET, "", "", "", null, true, false);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void verifyPasscodeActivity(Activity activity, Intent intent) {
        intent.setAction(PaymentBankConstants.ACTION_PASSCODE_ACTIVITY);
        intent.putExtra("is_from_passbook", true);
        AL02fFI.eszJ2B0a.uTIfLNK0(activity, intent);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public int getIntFromGTM(String str, int i10) {
        return BankAppManager.getInstance().getInteger(str, i10);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public String getStringFromGTM(String str, String str2) {
        return BankAppManager.getInstance().getString(str, str2);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void showSessionTimeoutAlert(Activity activity, Fragment fragment, String str, Bundle bundle, Exception exc, boolean z10, boolean z11) {
        sendSessionTimedOutHawkeyeError();
        BankTokenManager.INSTANCE.initiateBankPasscode(activity, PBCommonNetworkCall.VerticalId.PB_WALLET, "", "", "", null, true, false);
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void getOnAttachToFragment(Activity activity, IJRAddMoneyHelperListener iJRAddMoneyHelperListener) {
    }

    @Override // com.paytmbank.walletnew.passbook.mapping.IPassbookListener
    public void openBrtsBookingSuccessActivity(FragmentActivity fragmentActivity, PBNetworkDataModel pBNetworkDataModel) {
    }
}
