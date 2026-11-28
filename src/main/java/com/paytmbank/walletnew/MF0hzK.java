package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;
import com.paytmbank.walletnew.utilitycommon.common.model.SendMoneyRequestModel;
import com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MF0hzK implements IKE5V1 {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static volatile MF0hzK zDWsfFRp;
    public final IKE5V1 aXYSYCVY;
    public final IKE5V1 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MF0hzK eszJ2B0a(IKE5V1 localDataSource, IKE5V1 remoteDataSource) {
            MF0hzK mF0hzK;
            Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
            Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
            MF0hzK mF0hzK2 = MF0hzK.zDWsfFRp;
            if (mF0hzK2 != null) {
                return mF0hzK2;
            }
            synchronized (this) {
                mF0hzK = new MF0hzK(localDataSource, remoteDataSource, null);
                MF0hzK.zDWsfFRp = mF0hzK;
            }
            return mF0hzK;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ MF0hzK(IKE5V1 ike5v1, IKE5V1 ike5v2, DefaultConstructorMarker defaultConstructorMarker) {
        this(ike5v1, ike5v2);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public boolean a() {
        return this.aXYSYCVY.a();
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void bsO5Vo(DuP75 duP75) {
        this.aXYSYCVY.bsO5Vo(duP75);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void c1pvtY(String str, DuP75 duP75) {
        this.aXYSYCVY.c1pvtY(str, duP75);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void dUI84(DuP75 duP75, String str) {
        this.aXYSYCVY.dUI84(duP75, str);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void eImdmIyv(String str, boolean z10) {
        this.aXYSYCVY.eImdmIyv(str, z10);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void eLbhX59K(DuP75 duP75, String str) {
        this.aXYSYCVY.eLbhX59K(duP75, str);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void eTQUrp(String str, String str2, DuP75 duP75) {
        this.aXYSYCVY.eTQUrp(str, str2, duP75);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void eszJ2B0a(DuP75 duP75, String str, String str2, int i10, String str3) {
        this.aXYSYCVY.eszJ2B0a(duP75, str, str2, i10, str3);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void getUserTransactionHistoryForContactV2(Context context, WalletMTCallBack walletMTCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.aXYSYCVY.getUserTransactionHistoryForContactV2(context, walletMTCallBack);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void ivfTYNl(DuP75 duP75, String str) {
        this.aXYSYCVY.ivfTYNl(duP75, str);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void jAM6dcNA(WalletMTCallBack walletMTCallBack, String str) {
        this.aXYSYCVY.jAM6dcNA(walletMTCallBack, str);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void mTWLV(String str, String str2, String str3, DuP75 duP75) {
        this.aXYSYCVY.mTWLV(str, str2, str3, duP75);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void n84TFkA9(String str, String str2, String str3, DuP75 duP75, String str4) {
        this.aXYSYCVY.n84TFkA9(str, str2, str3, duP75, str4);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void nyeBEo(DuP75 duP75, String str) {
        this.aXYSYCVY.nyeBEo(duP75, str);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void osx7Pl0E(boolean z10, DuP75 callback, String requestTag) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        this.aXYSYCVY.osx7Pl0E(z10, callback, requestTag);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void qLLw0g(DuP75 duP75, String str, String str2, int i10, String str3) {
        this.aXYSYCVY.qLLw0g(duP75, str, str2, i10, str3);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void rJCQt16(String str, String str2, String str3, DuP75 duP75) {
        this.aXYSYCVY.rJCQt16(str, str2, str3, duP75);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void rjljd6i(String str, DuP75 duP75, String str2) {
        this.aXYSYCVY.rjljd6i(str, duP75, str2);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void rtsRj(String str, WalletMTCallBack walletMTCallBack, String str2) {
        this.aXYSYCVY.rtsRj(str, walletMTCallBack, str2);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void sendMoneyP2P(Activity mActivity, SendMoneyRequestModel sendMoneyRequestModel, WalletMTCallBack walletMTCallBack, WalletPaymentCallbackListener walletPaymentCallbackListener) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(sendMoneyRequestModel, "sendMoneyRequestModel");
        Intrinsics.checkNotNullParameter(walletPaymentCallbackListener, "walletPaymentCallbackListener");
        this.aXYSYCVY.sendMoneyP2P(mActivity, sendMoneyRequestModel, walletMTCallBack, walletPaymentCallbackListener);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void uYRSwDm(Boolean bool, DuP75 duP75) {
        this.aXYSYCVY.uYRSwDm(bool, duP75);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void updateUserTransactionHistoryForContactV3(Context context, ArrayList recentList, String type, WalletMTCallBack walletMTCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recentList, "recentList");
        Intrinsics.checkNotNullParameter(type, "type");
        this.aXYSYCVY.updateUserTransactionHistoryForContactV3(context, recentList, type, walletMTCallBack);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void zDWsfFRp(DuP75 duP75, String str) {
        this.aXYSYCVY.zDWsfFRp(duP75, str);
    }

    public MF0hzK(IKE5V1 ike5v1, IKE5V1 ike5v2) {
        this.eszJ2B0a = ike5v1;
        this.aXYSYCVY = ike5v2;
    }
}
