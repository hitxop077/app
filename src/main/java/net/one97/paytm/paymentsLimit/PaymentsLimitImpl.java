package net.one97.paytm.paymentsLimit;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.paytmbank.bankCommon.data.bankscope.BankTokenManager;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit;
import com.paytmbank.walletnew.paymentslimit.helper.PaymentsLimitHelper;
import com.paytmbank.walletnew.walletwrapper.WalletNetworkCustomError;
import net.one97.paytm.Uax1Qkb;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.p414p2b.P2BDataProvider;
import net.one97.paytm.utils.UvR31Td;
import p136ed.MY3jR;
import p136ed.XbU7b;
import p227hc.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PaymentsLimitImpl implements IPaymentsLimit {
    public static final String KEY_GTM_ADD_MONEY_REFUND_VISIBILITY = "ps_key_gtm_add_money_refund_visibility";
    private static PaymentsLimitImpl mInstance;

    private PaymentsLimitImpl() {
    }

    public static void init() {
        P2BDataProvider.INSTANCE.eszJ2B0a();
        if (mInstance == null) {
            PaymentsLimitImpl paymentsLimitImpl = new PaymentsLimitImpl();
            mInstance = paymentsLimitImpl;
            PaymentsLimitHelper.init(paymentsLimitImpl);
        }
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public String addMoneyRefundToggleVisibility() {
        return GTMLoader.pGHyP().kHUok5hr("AddMoneyRefundOption", "");
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public boolean addMoneyRefundVisibility() {
        return GTMLoader.pGHyP().mK94T("ps_key_gtm_add_money_refund_visibility", true);
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public boolean checkErrorCode(Context context, WalletNetworkCustomError walletNetworkCustomError) {
        return UvR31Td.ivfTYNl(context, Uax1Qkb.eszJ2B0a.dUI84(walletNetworkCustomError));
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public boolean checkErrorCodeFromCommonUtility(Activity activity, Exception exc) {
        return false;
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public Context getApplicationContext() {
        return CJRJarvisApplication.getAppContext();
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public Class<? extends Activity> getAuthActivityClassFromMap() {
        return (Class) XbU7b.eLbhX59K().getActivityMap().get(MY3jR.EnumC1348MY3jR.AuthActivity);
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public String getBankSSOToken() {
        BankTokenManager bankTokenManager = BankTokenManager.INSTANCE;
        PBCommonNetworkCall.VerticalId verticalId = PBCommonNetworkCall.VerticalId.PB_WALLET;
        bankTokenManager.getENCToken(verticalId);
        return bankTokenManager.getENCToken(verticalId);
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public String getCheckUserBalanceServiceUrl() {
        return GTMLoader.pGHyP().ceTXybVl();
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public String getPaymentLimitDetailURL() {
        return GTMLoader.pGHyP().g6RGH0();
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public String getPaymentLimitUpdateURL() {
        return GTMLoader.pGHyP().bYzRfh();
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public String getResendOTPURL() {
        return GTMLoader.pGHyP().owktvLvb();
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public String getValidateTransactionLimitURL() {
        return GTMLoader.pGHyP().eeGvX4e();
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public void handleError(Activity activity, WalletNetworkCustomError walletNetworkCustomError, String str, Bundle bundle, boolean z10) {
        UvR31Td.uTIfLNK0(activity, Uax1Qkb.eszJ2B0a.dUI84(walletNetworkCustomError), null, null, false);
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public void handleSessionTimeOut(Activity activity) {
        BankTokenManager.INSTANCE.initiateBankPasscode(activity, PBCommonNetworkCall.VerticalId.PB_WALLET, "", "", "", null, true, false);
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public boolean isTransactionLimitP2BEnabled() {
        return GTMLoader.pGHyP().kD6QDVn();
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public boolean isTransactionLimitP2MEnabled() {
        return GTMLoader.pGHyP().m9CVKvQy();
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public boolean isTransactionLimitP2PEnabled() {
        return GTMLoader.pGHyP().sjlceay();
    }

    @Override // com.paytmbank.walletnew.paymentslimit.helper.IPaymentsLimit
    public void signOut(Activity activity, boolean z10, Object obj) {
        LNd998w.mTWLV(activity, z10, null);
    }
}
