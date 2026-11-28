package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;
import com.paytmbank.walletnew.utilitycommon.common.model.SendMoneyRequestModel;
import com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack;
import java.util.ArrayList;
import net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface IKE5V1 extends ITZxuzlB {
    boolean a();

    void bsO5Vo(DuP75 duP75);

    void c1pvtY(String str, DuP75 duP75);

    void dUI84(DuP75 duP75, String str);

    void eImdmIyv(String str, boolean z10);

    void eLbhX59K(DuP75 duP75, String str);

    void eTQUrp(String str, String str2, DuP75 duP75);

    void eszJ2B0a(DuP75 duP75, String str, String str2, int i10, String str3);

    void getUserTransactionHistoryForContactV2(Context context, WalletMTCallBack walletMTCallBack);

    void ivfTYNl(DuP75 duP75, String str);

    void jAM6dcNA(WalletMTCallBack walletMTCallBack, String str);

    void mTWLV(String str, String str2, String str3, DuP75 duP75);

    void n84TFkA9(String str, String str2, String str3, DuP75 duP75, String str4);

    void nyeBEo(DuP75 duP75, String str);

    void osx7Pl0E(boolean z10, DuP75 duP75, String str);

    void qLLw0g(DuP75 duP75, String str, String str2, int i10, String str3);

    void rJCQt16(String str, String str2, String str3, DuP75 duP75);

    void rjljd6i(String str, DuP75 duP75, String str2);

    void rtsRj(String str, WalletMTCallBack walletMTCallBack, String str2);

    void sendMoneyP2P(Activity activity, SendMoneyRequestModel sendMoneyRequestModel, WalletMTCallBack walletMTCallBack, WalletPaymentCallbackListener walletPaymentCallbackListener);

    void uYRSwDm(Boolean bool, DuP75 duP75);

    void updateUserTransactionHistoryForContactV3(Context context, ArrayList arrayList, String str, WalletMTCallBack walletMTCallBack);

    void zDWsfFRp(DuP75 duP75, String str);
}
