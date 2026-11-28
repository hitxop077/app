package com.paytmbank.walletnew.passbook.mapping;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.passbook.beans.CJRP2BStatus;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.beans.mlv.MerchantItem;
import com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utils.KYCInfoListener;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&Jd\u0010\u0007\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u001e\u0010\f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\rj\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u0001`\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\nH&J&\u0010\u0012\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&Jd\u0010\u0014\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u001e\u0010\f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\rj\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u0001`\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\nH&J&\u0010\u0015\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\nH&J\u001e\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\nH&J\u001a\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\u001aH&J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\nH&J\u001a\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\u001cH&J&\u0010\u001d\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH&J\u001c\u0010 \u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H&J\u0012\u0010$\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010!H&J\u001a\u0010,\u001a\u0004\u0018\u00010\n2\u000e\u0010-\u001a\n\u0018\u00010.j\u0004\u0018\u0001`/H&J\u0012\u00100\u001a\u00020\u001a2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\u0014\u00101\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\u0012\u00102\u001a\u00020\u001c2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\u0012\u00103\u001a\u00020\u001a2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\u001a\u00104\u001a\u00020\u001c2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u00105\u001a\u000206H&JN\u00107\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u00108\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\nH&J\u0014\u00109\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\u0014\u0010>\u001a\u0004\u0018\u00010#2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\u0014\u0010A\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010B\u001a\u00020\u001a2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\u0014\u0010C\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\u001c\u0010D\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010!2\b\u0010E\u001a\u0004\u0018\u00010FH&J\b\u0010J\u001a\u00020\bH&J\u0012\u0010K\u001a\u00020\b2\b\u0010L\u001a\u0004\u0018\u00010\nH&J6\u0010M\u001a\u00020\b2\b\u0010N\u001a\u0004\u0018\u00010\n2\u0018\u0010O\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010P2\b\u0010Q\u001a\u0004\u0018\u00010\u0003H&J\u001c\u0010R\u001a\u00020\b2\b\u0010S\u001a\u0004\u0018\u00010\n2\b\u0010%\u001a\u0004\u0018\u00010!H&J\u001c\u0010T\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010U2\b\u0010V\u001a\u0004\u0018\u00010WH&J$\u0010X\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010!2\u000e\u0010Y\u001a\n\u0018\u00010Zj\u0004\u0018\u0001`[H&J\"\u0010\\\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010]2\u000e\u0010^\u001a\n\u0018\u00010Zj\u0004\u0018\u0001`[H&J\u0014\u0010_\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\b\u0010b\u001a\u00020\u001aH&J\b\u0010c\u001a\u00020\u001aH&J\b\u0010d\u001a\u00020\u001aH&J\u0014\u0010e\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\u0014\u0010h\u001a\u0004\u0018\u00010#2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J&\u0010i\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010!2\b\u0010j\u001a\u0004\u0018\u00010k2\b\u0010\"\u001a\u0004\u0018\u00010#H&J\"\u0010l\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010!2\u000e\u0010m\u001a\n\u0018\u00010nj\u0004\u0018\u0001`oH&J\u001e\u0010p\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010!2\b\u0010j\u001a\u0004\u0018\u00010kH&JX\u0010q\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u00108\u001a\u0004\u0018\u00010\n2\b\u0010r\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\nH&J\u0014\u0010s\u001a\u0004\u0018\u00010\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\nH&J\u001c\u0010w\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\b\u0010x\u001a\u0004\u0018\u00010yH&J2\u0010z\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010!2\u000e\u0010{\u001a\n\u0018\u00010|j\u0004\u0018\u0001`}2\u000e\u0010\u0011\u001a\n\u0018\u00010~j\u0004\u0018\u0001`\u007fH&JL\u0010\u0080\u0001\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010!2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\n2\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u00012\u000e\u0010m\u001a\n\u0018\u00010nj\u0004\u0018\u0001`o2\u0007\u0010\u0084\u0001\u001a\u00020\u001a2\u0007\u0010\u0085\u0001\u001a\u00020\u001aH&JX\u0010\u0080\u0001\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010!2\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u00012\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\n2\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u00012\u000e\u0010m\u001a\n\u0018\u00010nj\u0004\u0018\u0001`o2\u0007\u0010\u0084\u0001\u001a\u00020\u001a2\u0007\u0010\u0085\u0001\u001a\u00020\u001aH&J\u001e\u0010\u0088\u0001\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\t\u0010{\u001a\u0005\u0018\u00010\u0089\u0001H&J\u000b\u0010\u008a\u0001\u001a\u0004\u0018\u00010\nH&J\u001d\u0010\u008b\u0001\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\"\u001a\u0004\u0018\u00010#H&R\u0018\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010'X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0018\u0010*\u001a\b\u0012\u0002\b\u0003\u0018\u00010'X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010)R\u0018\u0010:\u001a\b\u0012\u0002\b\u0003\u0018\u00010'X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010)R\u0012\u0010<\u001a\u00020\u001aX¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0018\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010'X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010)R\u0012\u0010G\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0018\u0010`\u001a\b\u0012\u0002\b\u0003\u0018\u00010'X¦\u0004¢\u0006\u0006\u001a\u0004\ba\u0010)R\u0018\u0010f\u001a\b\u0012\u0002\b\u0003\u0018\u00010'X¦\u0004¢\u0006\u0006\u001a\u0004\bg\u0010)R\u0014\u0010t\u001a\u0004\u0018\u00010\nX¦\u0004¢\u0006\u0006\u001a\u0004\bu\u0010v¨\u0006\u008c\u0001"}, d2 = {"Lcom/paytmbank/walletnew/passbook/mapping/IPassbookListener;", "", "getApplicationContext", "Landroid/content/Context;", "getWrapedContextWithRestring", "Landroid/content/ContextWrapper;", "context", "sendNewCustomGTMEventsWithMultipleLabel", "", "category", "", "action", "labels", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "value", "screenName", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "sendOpenScreenWithDeviceInfo", "vertical", "sendOpenScreenGTMEventWithMultipleLabels", "sendOpenScreenWithDeviceInfoWST", "getStringFromGTM", "key", "defaultValue", "getBooleanFromGTM", "", "getIntFromGTM", "", "openWebViewActivity", "url", "title", "verifyPasscodeActivity", "Landroid/app/Activity;", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "callLoginActivity", "activity", "authActivityClass", "Ljava/lang/Class;", "getAuthActivityClass", "()Ljava/lang/Class;", "aJROrderSummaryActivityClass", "getAJROrderSummaryActivityClass", "getPgToken", "tokenList", "Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRPGTokenList;", "getisAddMoneyToPpb2Enabled", "getAddMoneyPassbookHide", "getKYCUserStatus", "getIsMinKyc", "getIsKycExpired", "kycInfoListener", "Lcom/paytmbank/walletnew/utils/KYCInfoListener;", "sendCustomGTMEvents", "label", "getP2BBlockedStateStatus", "moneyTransferV3Activity", "getMoneyTransferV3Activity", "isPaytmBank", "()Z", "getAddMoneyBankActivityIntent", "addMoneyToPPBActivity", "getAddMoneyToPPBActivity", "getSavingAccountHelpVisible", "getP2BMoneyTransferStatus", "getCSTHelpineCallingNumber", "getOnAttachToFragment", "addMoneyHelperListener", "Lcom/paytmbank/walletnew/passbook/subWallet/IJRAddMoneyHelperListener;", "onDetachFromFragment", "getOnDetachFromFragment", "()Lkotlin/Unit;", "initializeAddMoneyHelper", "getAddMoneyMethod", "amountString", "sendCustomEventWithMap", "custom_event", "manageTollTagEvent", "", "applicationContext", "fireDeeplink", "deeplink", "openCSTOrderIssueClass", "Landroidx/appcompat/app/AppCompatActivity;", "mTransactionInstance", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "openAJRCSTOrderIssuesClassForToll", "passedData", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "openBrtsBookingSuccessActivity", "Landroidx/fragment/app/FragmentActivity;", "response", "getGiftVoucherTitleNew", "addMoneyToGVActivity", "getAddMoneyToGVActivity", "isWalletAddMoneyCTAEnabled", "isWalletBuySendGVCTAEnabled", "isWalletAutoAddMoneyCTAEnabled", "getGiftVoucherPurchaseEnable", "walletAdmoneyActivity", "getWalletAdmoneyActivity", "getEditEmailIdIntent", "openTransferToBankActivity", "mP2BStatus", "Lcom/paytmbank/walletnew/passbook/beans/CJRP2BStatus;", "checkErrorCodeFromCommonUtility", AddMoneyConstants.THIRD_PARTY_ERROR, "Ljava/lang/Exception;", "Lkotlin/Exception;", "openAJRTransferToBankActivityClass", "sendNewCustomGTMEvents", "label2", "getStringFromGTMContainer4", "applicationId", "getApplicationId", "()Ljava/lang/String;", "launchH5ForMLV", "merchantItem", "Lcom/paytmbank/walletnew/passbook/beans/mlv/MerchantItem;", "getWalletTokenFromJarvis", "listener", "Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankCommonApiListener;", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRCommonNetworkCallVerticalId;", "showSessionTimeoutAlert", "targetClassName", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "finishCurrent", "startForResult", "fragment", "Landroidx/fragment/app/Fragment;", "getUserName", "Lcom/paytmbank/walletnew/passbook/utility/PassbookAppUtils$PassCallbackListener;", "getBankSSOToken", "openActivityWithAction", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IPassbookListener {
    void callLoginActivity(Activity activity);

    boolean checkErrorCodeFromCommonUtility(Activity activity, Exception error);

    void fireDeeplink(String deeplink, Activity activity);

    Class<?> getAJROrderSummaryActivityClass();

    Intent getAddMoneyBankActivityIntent(Context context);

    void getAddMoneyMethod(String amountString);

    String getAddMoneyPassbookHide(Context context);

    Class<?> getAddMoneyToGVActivity();

    Class<?> getAddMoneyToPPBActivity();

    Context getApplicationContext();

    String getApplicationId();

    Class<?> getAuthActivityClass();

    String getBankSSOToken();

    boolean getBooleanFromGTM(String key, boolean defaultValue);

    String getCSTHelpineCallingNumber(Context context);

    Intent getEditEmailIdIntent(Context context);

    String getGiftVoucherPurchaseEnable(Context context);

    String getGiftVoucherTitleNew(Context context);

    int getIntFromGTM(String key);

    int getIntFromGTM(String key, int defaultValue);

    int getIsKycExpired(Context context, KYCInfoListener kycInfoListener);

    boolean getIsMinKyc(Context context);

    int getKYCUserStatus(Context context);

    Class<?> getMoneyTransferV3Activity();

    void getOnAttachToFragment(Activity activity, IJRAddMoneyHelperListener addMoneyHelperListener);

    Unit getOnDetachFromFragment();

    String getP2BBlockedStateStatus(Context context);

    boolean getP2BMoneyTransferStatus(Context context);

    String getPgToken(PBPGTokenList tokenList);

    String getSavingAccountHelpVisible(Context context);

    String getStringFromGTM(String key);

    String getStringFromGTM(String key, String defaultValue);

    String getStringFromGTMContainer4(String key);

    void getUserName(Context context, PassbookAppUtils.PassCallbackListener listener);

    Class<?> getWalletAdmoneyActivity();

    void getWalletTokenFromJarvis(Activity activity, PBNetworkCommonApiListener listener, PBCommonNetworkCall.VerticalId verticalId);

    ContextWrapper getWrapedContextWithRestring(Context context);

    boolean getisAddMoneyToPpb2Enabled(Context context);

    void initializeAddMoneyHelper();

    boolean isPaytmBank();

    boolean isWalletAddMoneyCTAEnabled();

    boolean isWalletAutoAddMoneyCTAEnabled();

    boolean isWalletBuySendGVCTAEnabled();

    void launchH5ForMLV(String url, MerchantItem merchantItem);

    Intent openAJRCSTOrderIssuesClassForToll(Activity activity, PBNetworkDataModel passedData);

    Intent openAJRTransferToBankActivityClass(Activity activity, CJRP2BStatus mP2BStatus);

    void openActivityWithAction(Context context, Intent intent);

    void openBrtsBookingSuccessActivity(FragmentActivity activity, PBNetworkDataModel response);

    void openCSTOrderIssueClass(AppCompatActivity activity, PBCJRTransaction mTransactionInstance);

    void openTransferToBankActivity(Activity activity, CJRP2BStatus mP2BStatus, Intent intent);

    void openWebViewActivity(Context context, String url, String title);

    void sendCustomEventWithMap(String custom_event, Map<String, ? extends Object> manageTollTagEvent, Context applicationContext);

    void sendCustomGTMEvents(Context context, String category, String action, String label, String value, String screenName, String verticalId);

    void sendNewCustomGTMEvents(Context context, String category, String action, String label, String label2, String value, String screenName, String verticalId);

    void sendNewCustomGTMEventsWithMultipleLabel(Context context, String category, String action, ArrayList<String> labels, String value, String screenName, String verticalId);

    void sendOpenScreenGTMEventWithMultipleLabels(Context context, String category, String action, ArrayList<String> labels, String value, String screenName, String verticalId);

    void sendOpenScreenWithDeviceInfo(String screenName, String vertical, Context context);

    void sendOpenScreenWithDeviceInfoWST(String screenName, String vertical, Context context);

    void showSessionTimeoutAlert(Activity activity, Fragment fragment, String targetClassName, Bundle bundle, Exception error, boolean finishCurrent, boolean startForResult);

    void showSessionTimeoutAlert(Activity activity, String targetClassName, Bundle bundle, Exception error, boolean finishCurrent, boolean startForResult);

    void verifyPasscodeActivity(Activity context, Intent intent);
}
