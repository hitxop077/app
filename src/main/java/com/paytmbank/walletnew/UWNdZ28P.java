package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.paytmbank.walletnew.utilitycommon.common.model.SendMoneyRequestModel;
import com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack;
import java.util.ArrayList;
import net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class UWNdZ28P implements IKE5V1 {
    public static UWNdZ28P aXYSYCVY;
    public final Context eszJ2B0a;

    public UWNdZ28P(Context context) {
        this.eszJ2B0a = context;
    }

    public static synchronized UWNdZ28P wtGiK9b(Context context, Fragment fragment) {
        try {
            if (aXYSYCVY == null) {
                aXYSYCVY = new UWNdZ28P(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aXYSYCVY;
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public boolean a() {
        return false;
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void bsO5Vo(DuP75 duP75) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void c1pvtY(String str, DuP75 duP75) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void dUI84(DuP75 duP75, String str) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void eImdmIyv(String str, boolean z10) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void eLbhX59K(DuP75 duP75, String str) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void getUserTransactionHistoryForContactV2(Context context, WalletMTCallBack walletMTCallBack) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void ivfTYNl(DuP75 duP75, String str) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void jAM6dcNA(WalletMTCallBack walletMTCallBack, String str) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void nyeBEo(DuP75 duP75, String str) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void uYRSwDm(Boolean bool, DuP75 duP75) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void zDWsfFRp(DuP75 duP75, String str) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void eTQUrp(String str, String str2, DuP75 duP75) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void osx7Pl0E(boolean z10, DuP75 duP75, String str) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void rjljd6i(String str, DuP75 duP75, String str2) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void rtsRj(String str, WalletMTCallBack walletMTCallBack, String str2) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void mTWLV(String str, String str2, String str3, DuP75 duP75) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void rJCQt16(String str, String str2, String str3, DuP75 duP75) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void sendMoneyP2P(Activity activity, SendMoneyRequestModel sendMoneyRequestModel, WalletMTCallBack walletMTCallBack, WalletPaymentCallbackListener walletPaymentCallbackListener) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void updateUserTransactionHistoryForContactV3(Context context, ArrayList arrayList, String str, WalletMTCallBack walletMTCallBack) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void eszJ2B0a(DuP75 duP75, String str, String str2, int i10, String str3) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void n84TFkA9(String str, String str2, String str3, DuP75 duP75, String str4) {
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void qLLw0g(DuP75 duP75, String str, String str2, int i10, String str3) {
    }
}
