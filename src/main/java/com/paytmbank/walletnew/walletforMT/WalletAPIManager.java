package com.paytmbank.walletnew.walletforMT;

import android.app.Activity;
import android.content.Context;
import com.paytmbank.walletnew.MF0hzK;
import com.paytmbank.walletnew.YPuLKyXn;
import com.paytmbank.walletnew.utilitycommon.common.model.RecentPayeeDetailsRequest;
import com.paytmbank.walletnew.utilitycommon.common.model.SendMoneyRequestModel;
import com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013JA\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u00162\u0006\u0010\u0018\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010!\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/paytmbank/walletnew/walletforMT/WalletAPIManager;", "Lcom/paytmbank/walletnew/walletforMT/WalletApiListener;", "<init>", "()V", "Landroid/content/Context;", "context", "", "init", "(Landroid/content/Context;)V", "Lcom/paytmbank/walletnew/walletaddmoney/WalletMTCallBack;", "callback", "", "requestTag", "checkUserBalance", "(Lcom/paytmbank/walletnew/walletaddmoney/WalletMTCallBack;Ljava/lang/String;)V", "amount", "getUserWalletLimits", "(Ljava/lang/String;Lcom/paytmbank/walletnew/walletaddmoney/WalletMTCallBack;Ljava/lang/String;)V", "getUserTransactionHistoryForContactV2", "(Landroid/content/Context;Lcom/paytmbank/walletnew/walletaddmoney/WalletMTCallBack;)V", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/utilitycommon/common/model/RecentPayeeDetailsRequest;", "Lkotlin/collections/ArrayList;", "recentList", "type", "updateUserTransactionHistoryForContactV3", "(Landroid/content/Context;Ljava/util/ArrayList;Ljava/lang/String;Lcom/paytmbank/walletnew/walletaddmoney/WalletMTCallBack;)V", "Landroid/app/Activity;", "mActivity", "Lcom/paytmbank/walletnew/utilitycommon/common/model/SendMoneyRequestModel;", "sendMoneyRequestModel", "Lnet/one97/paytm/common/entity/p2p/WalletPaymentCallbackListener;", "walletPaymentCallbackListener", "sendMoneyP2P", "(Landroid/app/Activity;Lcom/paytmbank/walletnew/utilitycommon/common/model/SendMoneyRequestModel;Lcom/paytmbank/walletnew/walletaddmoney/WalletMTCallBack;Lnet/one97/paytm/common/entity/p2p/WalletPaymentCallbackListener;)V", "Lcom/paytmbank/walletnew/MF0hzK;", "addMoneyRepository", "Lcom/paytmbank/walletnew/MF0hzK;", RkpDetection.RKP_TAG, "Ljava/lang/String;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WalletAPIManager implements WalletApiListener {
    public static final WalletAPIManager INSTANCE = new WalletAPIManager();
    public static final String TAG = "WalletAPIManager";
    private static MF0hzK addMoneyRepository;

    private WalletAPIManager() {
    }

    @Override // com.paytmbank.walletnew.walletforMT.WalletApiListener
    public void checkUserBalance(WalletMTCallBack callback, String requestTag) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        MF0hzK mF0hzK = addMoneyRepository;
        if (mF0hzK != null) {
            mF0hzK.jAM6dcNA(callback, requestTag);
        }
    }

    @Override // com.paytmbank.walletnew.walletforMT.WalletApiListener
    public void getUserTransactionHistoryForContactV2(Context context, WalletMTCallBack callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MF0hzK mF0hzK = addMoneyRepository;
        if (mF0hzK != null) {
            mF0hzK.getUserTransactionHistoryForContactV2(context, callback);
        }
    }

    @Override // com.paytmbank.walletnew.walletforMT.WalletApiListener
    public void getUserWalletLimits(String amount, WalletMTCallBack callback, String requestTag) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        MF0hzK mF0hzK = addMoneyRepository;
        if (mF0hzK != null) {
            mF0hzK.rtsRj(amount, callback, requestTag);
        }
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (addMoneyRepository == null) {
            addMoneyRepository = YPuLKyXn.eszJ2B0a(context, null);
        }
    }

    @Override // com.paytmbank.walletnew.walletforMT.WalletApiListener
    public void sendMoneyP2P(Activity mActivity, SendMoneyRequestModel sendMoneyRequestModel, WalletMTCallBack callback, WalletPaymentCallbackListener walletPaymentCallbackListener) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(sendMoneyRequestModel, "sendMoneyRequestModel");
        Intrinsics.checkNotNullParameter(walletPaymentCallbackListener, "walletPaymentCallbackListener");
        MF0hzK mF0hzK = addMoneyRepository;
        if (mF0hzK != null) {
            mF0hzK.sendMoneyP2P(mActivity, sendMoneyRequestModel, callback, walletPaymentCallbackListener);
        }
    }

    @Override // com.paytmbank.walletnew.walletforMT.WalletApiListener
    public void updateUserTransactionHistoryForContactV3(Context context, ArrayList<RecentPayeeDetailsRequest> recentList, String type, WalletMTCallBack callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recentList, "recentList");
        Intrinsics.checkNotNullParameter(type, "type");
        MF0hzK mF0hzK = addMoneyRepository;
        if (mF0hzK != null) {
            mF0hzK.updateUserTransactionHistoryForContactV3(context, recentList, type, callback);
        }
    }
}
