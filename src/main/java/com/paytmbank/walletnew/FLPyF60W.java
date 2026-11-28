package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.common.entity.beneficiaryModels.BeneficiaryEntity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class FLPyF60W implements X6H9XP {
    public F0vTb aXYSYCVY;
    public boolean eLbhX59K;
    public SendMoneyToBankDataSource eszJ2B0a;
    public String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
        public AAnYcst() {
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            F0vTb f0vTb = FLPyF60W.this.aXYSYCVY;
            if (f0vTb != null) {
                f0vTb.b();
            }
            F0vTb f0vTb2 = FLPyF60W.this.aXYSYCVY;
            if (f0vTb2 != null) {
                f0vTb2.xAepMXB(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            F0vTb f0vTb = FLPyF60W.this.aXYSYCVY;
            if (f0vTb != null) {
                f0vTb.b();
            }
            p497q7.Lx1jI.l7N8t();
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBAddBeneficiary");
            J40qTdSw j40qTdSw = (J40qTdSw) pBNetworkDataModel;
            if (j40qTdSw.a() == null) {
                F0vTb f0vTb2 = FLPyF60W.this.aXYSYCVY;
                if (f0vTb2 != null) {
                    f0vTb2.dalcauvV(j40qTdSw);
                    return;
                }
                return;
            }
            if (j40qTdSw.a().b() == null || !StringsKt.equals(j40qTdSw.a().a(), "403", true)) {
                F0vTb f0vTb3 = FLPyF60W.this.aXYSYCVY;
                if (f0vTb3 != null) {
                    f0vTb3.dalcauvV(j40qTdSw);
                    return;
                }
                return;
            }
            PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
            pBNetworkCustomError.setAlertMessage(j40qTdSw.a().b());
            F0vTb f0vTb4 = FLPyF60W.this.aXYSYCVY;
            if (f0vTb4 != null) {
                f0vTb4.xAepMXB(pBNetworkCustomError);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            FLPyF60W.this.dUI84(pBNetworkCustomError);
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            FLPyF60W.this.oZ7qYn(pBNetworkDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
        public RFQ3AA8() {
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            FLPyF60W.this.dUI84(pBNetworkCustomError);
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            FLPyF60W.this.oZ7qYn(pBNetworkDataModel);
        }
    }

    public FLPyF60W(F0vTb view, SendMoneyToBankDataSource sendMoneyToBankDataSource, boolean z10, String TAG) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        this.aXYSYCVY = view;
        this.eszJ2B0a = sendMoneyToBankDataSource;
        this.eLbhX59K = z10;
        this.zDWsfFRp = TAG;
    }

    @Override // com.paytmbank.walletnew.X6H9XP
    public void aXYSYCVY(BeneficiaryEntity beneficiaryEntity, boolean z10) {
        F0vTb f0vTb = this.aXYSYCVY;
        if (f0vTb != null) {
            f0vTb.a();
        }
        SendMoneyToBankDataSource sendMoneyToBankDataSource = this.eszJ2B0a;
        if (sendMoneyToBankDataSource != null) {
            sendMoneyToBankDataSource.editBeneficiary(beneficiaryEntity, z10, new RFQ3AA8(), this.zDWsfFRp);
        }
    }

    @Override // com.paytmbank.walletnew.X6H9XP
    public void c1pvtY(String str, String str2) {
        F0vTb f0vTb = this.aXYSYCVY;
        if (f0vTb != null) {
            f0vTb.a();
        }
        SendMoneyToBankDataSource sendMoneyToBankDataSource = this.eszJ2B0a;
        if (sendMoneyToBankDataSource != null) {
            sendMoneyToBankDataSource.validateAddBeneficiary(str, str2, new AAnYcst(), this.zDWsfFRp);
        }
    }

    public final void dUI84(PBNetworkCustomError pBNetworkCustomError) {
        F0vTb f0vTb = this.aXYSYCVY;
        if (f0vTb != null) {
            f0vTb.b();
        }
        F0vTb f0vTb2 = this.aXYSYCVY;
        if (f0vTb2 != null) {
            f0vTb2.pv6OM(pBNetworkCustomError);
        }
    }

    @Override // com.paytmbank.walletnew.XoX1tMk
    public void destroy() {
        SendMoneyToBankDataSource sendMoneyToBankDataSource = this.eszJ2B0a;
        if (sendMoneyToBankDataSource != null) {
            sendMoneyToBankDataSource.cancelRequestsWithTag(this.zDWsfFRp);
        }
    }

    public final void oZ7qYn(PBNetworkDataModel pBNetworkDataModel) {
        Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBAddBeneficiary");
        J40qTdSw j40qTdSw = (J40qTdSw) pBNetworkDataModel;
        F0vTb f0vTb = this.aXYSYCVY;
        if (f0vTb != null) {
            f0vTb.b();
        }
        if (!TextUtils.isEmpty(j40qTdSw.c()) && j40qTdSw.a() == null && !TextUtils.isEmpty(j40qTdSw.d()) && StringsKt.equals(j40qTdSw.d(), WebLogin.RESPONSE_CODE_SUCCESS, true)) {
            F0vTb f0vTb2 = this.aXYSYCVY;
            if (f0vTb2 != null) {
                f0vTb2.ixFdeR(j40qTdSw.c());
                return;
            }
            return;
        }
        if (j40qTdSw.a() != null) {
            if (j40qTdSw.a().c() != null) {
                F0vTb f0vTb3 = this.aXYSYCVY;
                if (f0vTb3 != null) {
                    f0vTb3.sKXAQ1t(j40qTdSw.a().c(), j40qTdSw.c());
                    return;
                }
                return;
            }
            String strB = j40qTdSw.a().b();
            PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
            pBNetworkCustomError.setAlertMessage(strB);
            F0vTb f0vTb4 = this.aXYSYCVY;
            if (f0vTb4 != null) {
                f0vTb4.pv6OM(pBNetworkCustomError);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(j40qTdSw.b())) {
            F0vTb f0vTb5 = this.aXYSYCVY;
            if (f0vTb5 != null) {
                f0vTb5.pv6OM(null);
                return;
            }
            return;
        }
        String strB2 = j40qTdSw.b();
        PBNetworkCustomError pBNetworkCustomError2 = new PBNetworkCustomError();
        pBNetworkCustomError2.setAlertMessage(strB2);
        F0vTb f0vTb6 = this.aXYSYCVY;
        if (f0vTb6 != null) {
            f0vTb6.pv6OM(pBNetworkCustomError2);
        }
    }

    @Override // com.paytmbank.walletnew.X6H9XP
    public void zDWsfFRp(String str, String str2, String str3, String str4, boolean z10) {
        F0vTb f0vTb = this.aXYSYCVY;
        if (f0vTb != null) {
            f0vTb.a();
        }
        SendMoneyToBankDataSource sendMoneyToBankDataSource = this.eszJ2B0a;
        if (sendMoneyToBankDataSource != null) {
            sendMoneyToBankDataSource.addBeneficiary(str, str2, str3, str4, z10, new MY3jR(), this.zDWsfFRp);
        }
    }
}
