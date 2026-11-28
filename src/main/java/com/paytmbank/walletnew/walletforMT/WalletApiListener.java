package com.paytmbank.walletnew.walletforMT;

import android.app.Activity;
import android.content.Context;
import com.paytmbank.walletnew.utilitycommon.common.model.RecentPayeeDetailsRequest;
import com.paytmbank.walletnew.utilitycommon.common.model.SendMoneyRequestModel;
import com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack;
import java.util.ArrayList;
import kotlin.Metadata;
import net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J \u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H&J:\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00112\u0006\u0010\u0012\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J*\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u0019H&¨\u0006\u001a"}, d2 = {"Lcom/paytmbank/walletnew/walletforMT/WalletApiListener;", "", "checkUserBalance", "", "callback", "Lcom/paytmbank/walletnew/walletaddmoney/WalletMTCallBack;", "requestTag", "", "getUserWalletLimits", "amount", "getUserTransactionHistoryForContactV2", "context", "Landroid/content/Context;", "updateUserTransactionHistoryForContactV3", "recentList", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/utilitycommon/common/model/RecentPayeeDetailsRequest;", "Lkotlin/collections/ArrayList;", "type", "sendMoneyP2P", "mActivity", "Landroid/app/Activity;", "sendMoneyRequestModel", "Lcom/paytmbank/walletnew/utilitycommon/common/model/SendMoneyRequestModel;", "walletPaymentCallbackListener", "Lnet/one97/paytm/common/entity/p2p/WalletPaymentCallbackListener;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WalletApiListener {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ void eszJ2B0a(WalletApiListener walletApiListener, WalletMTCallBack walletMTCallBack, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkUserBalance");
            }
            if ((i10 & 2) != 0) {
                str = WalletAPIManager.TAG;
            }
            walletApiListener.checkUserBalance(walletMTCallBack, str);
        }
    }

    void checkUserBalance(WalletMTCallBack callback, String requestTag);

    void getUserTransactionHistoryForContactV2(Context context, WalletMTCallBack callback);

    void getUserWalletLimits(String amount, WalletMTCallBack callback, String requestTag);

    void sendMoneyP2P(Activity mActivity, SendMoneyRequestModel sendMoneyRequestModel, WalletMTCallBack callback, WalletPaymentCallbackListener walletPaymentCallbackListener);

    void updateUserTransactionHistoryForContactV3(Context context, ArrayList<RecentPayeeDetailsRequest> recentList, String type, WalletMTCallBack callback);
}
