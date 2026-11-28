package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QUO1U implements ELNnP, SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
    public PxxW8Q1 aXYSYCVY;
    public double dUI84;
    public double eLbhX59K;
    public final FYcTlQb eszJ2B0a;
    public double ivfTYNl;
    public double oZ7qYn;
    public double osx7Pl0E;
    public String q1ORKN;
    public boolean qLLw0g;
    public double rjljd6i;
    public boolean uTIfLNK0;
    public String uYRSwDm;
    public double zDWsfFRp;
    public SendMoneyToBankDataSource zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            QUO1U.this.eszJ2B0a.hideProgressBar();
            QUO1U.this.eszJ2B0a.d(null);
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            boolean z10;
            QUO1U.this.eszJ2B0a.hideProgressBar();
            SSStvurU sSStvurU = (SSStvurU) pBNetworkDataModel;
            String message = null;
            if (sSStvurU == null || sSStvurU.a() == null) {
                QUO1U.this.eszJ2B0a.d(null);
                return;
            }
            Iterator it2 = sSStvurU.a().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            loop0: while (true) {
                z10 = false;
                while (true) {
                    if (!it2.hasNext()) {
                        break loop0;
                    }
                    net.one97.paytm.P2B.LNd998w lNd998w = (net.one97.paytm.P2B.LNd998w) it2.next();
                    if (lNd998w.isLimitApplicable()) {
                        message = lNd998w.getMessage();
                    }
                    if (z10 || lNd998w.isLimitApplicable()) {
                        z10 = true;
                    }
                }
            }
            if (z10) {
                QUO1U.this.eszJ2B0a.d(message);
            } else {
                QUO1U.this.eszJ2B0a.onWalletLimitSuccess();
            }
        }
    }

    public QUO1U(FYcTlQb mView, SendMoneyToBankDataSource sendMoneyToBankDataSource, boolean z10, String TAG) {
        Intrinsics.checkNotNullParameter(mView, "mView");
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        this.eszJ2B0a = mView;
        this.zPJpxWz = sendMoneyToBankDataSource;
        this.qLLw0g = z10;
        this.q1ORKN = TAG;
        Boolean boolValueOf = mView != null ? Boolean.valueOf(mView.c()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        this.uTIfLNK0 = boolValueOf.booleanValue();
        String strQ = mView != null ? mView.q() : null;
        this.uYRSwDm = strQ;
        try {
            if (!this.uTIfLNK0 || TextUtils.isEmpty(strQ)) {
                return;
            }
            String str = this.uYRSwDm;
            Double dValueOf = str != null ? Double.valueOf(Double.parseDouble(str)) : null;
            Intrinsics.checkNotNull(dValueOf);
            this.zDWsfFRp = dValueOf.doubleValue();
        } catch (Exception e10) {
            System.out.getClass();
            e10.printStackTrace();
            String P2B_TWO_FA_BLOCK_AMOUNT_DEFAULT_VALUE = DbVfpSJ.fk0tr;
            Intrinsics.checkNotNullExpressionValue(P2B_TWO_FA_BLOCK_AMOUNT_DEFAULT_VALUE, "P2B_TWO_FA_BLOCK_AMOUNT_DEFAULT_VALUE");
            this.zDWsfFRp = Double.parseDouble(P2B_TWO_FA_BLOCK_AMOUNT_DEFAULT_VALUE);
        }
    }

    @Override // com.paytmbank.walletnew.ELNnP
    public double a() {
        return this.ivfTYNl;
    }

    @Override // com.paytmbank.walletnew.ELNnP
    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strF = f(str);
        try {
            Intrinsics.checkNotNull(strF);
            double d10 = Double.parseDouble(strF);
            this.dUI84 = d10;
            double d11 = this.osx7Pl0E;
            this.oZ7qYn = d11;
            this.rjljd6i = CLofV.eszJ2B0a(d10, d11);
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.paytmbank.walletnew.ELNnP
    public double c() {
        return this.oZ7qYn;
    }

    @Override // com.paytmbank.walletnew.ELNnP
    public void d(String str) {
        this.eszJ2B0a.showProgressBar();
        SendMoneyToBankDataSource sendMoneyToBankDataSource = this.zPJpxWz;
        if (sendMoneyToBankDataSource != null) {
            sendMoneyToBankDataSource.getComission(this, null, str, null, this.qLLw0g, this.q1ORKN);
        }
    }

    public final boolean dUI84(PxxW8Q1 pxxW8Q1) {
        if (pxxW8Q1 != null && pxxW8Q1.a() != null && pxxW8Q1.a().c() != null) {
            return pxxW8Q1.a().d();
        }
        if (pxxW8Q1 == null || !pxxW8Q1.b().equals(AddMoneyConstants.ERROR_CODE_FOR_TXN_VALIDATION_LIMIT_BREACH)) {
            this.eszJ2B0a.ax4dV(null);
            return false;
        }
        PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
        pBNetworkCustomError.setAlertMessage(pxxW8Q1.c());
        this.eszJ2B0a.ax4dV(pBNetworkCustomError);
        return false;
    }

    @Override // com.paytmbank.walletnew.XoX1tMk
    public void destroy() {
        SendMoneyToBankDataSource sendMoneyToBankDataSource = this.zPJpxWz;
        if (sendMoneyToBankDataSource != null) {
            sendMoneyToBankDataSource.cancelRequestsWithTag(this.q1ORKN);
        }
    }

    @Override // com.paytmbank.walletnew.ELNnP
    public void eLbhX59K(double d10, double d11) {
        this.eszJ2B0a.showProgressBar();
        SendMoneyToBankDataSource sendMoneyToBankDataSource = this.zPJpxWz;
        if (sendMoneyToBankDataSource != null) {
            sendMoneyToBankDataSource.getWalletLimits(new MY3jR(), d10, d11, this.q1ORKN);
        }
    }

    @Override // com.paytmbank.walletnew.ELNnP
    public boolean eTQUrp(String str) {
        if (oZ7qYn(str)) {
            return true;
        }
        FYcTlQb fYcTlQb = this.eszJ2B0a;
        double d10 = this.eLbhX59K;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(d10);
        String string = sb2.toString();
        double d11 = this.zDWsfFRp;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(d11);
        fYcTlQb.rxiMtKDl(string, sb3.toString());
        return false;
    }

    @Override // com.paytmbank.walletnew.ELNnP
    public String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Intrinsics.checkNotNull(str);
        String strReplace = new Regex("[₹, ]").replace(str, "");
        int length = strReplace.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) strReplace.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return new Regex("^\\s+").replace(strReplace.subSequence(i10, length + 1).toString(), "");
    }

    @Override // com.paytmbank.walletnew.ELNnP
    public double h() {
        return this.rjljd6i;
    }

    @Override // com.paytmbank.walletnew.ELNnP
    public boolean k() {
        return this.aXYSYCVY != null;
    }

    @Override // com.paytmbank.walletnew.ELNnP
    public double l() {
        return this.osx7Pl0E;
    }

    public boolean oZ7qYn(String str) {
        try {
            if (TextUtils.isEmpty(str) || !k()) {
                return false;
            }
            Intrinsics.checkNotNull(str);
            double d10 = Double.parseDouble(str);
            double d11 = this.zDWsfFRp;
            if (d11 <= 0.0d) {
                return true;
            }
            return d10 >= this.eLbhX59K && d10 <= d11;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
    public void onError(PBNetworkCustomError pBNetworkCustomError) {
        this.eszJ2B0a.hideProgressBar();
        this.eszJ2B0a.ax4dV(pBNetworkCustomError);
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
    public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
        this.eszJ2B0a.hideProgressBar();
        if (pBNetworkDataModel instanceof PxxW8Q1) {
            PxxW8Q1 pxxW8Q1 = (PxxW8Q1) pBNetworkDataModel;
            this.aXYSYCVY = pxxW8Q1;
            if (!dUI84(pxxW8Q1)) {
                this.eszJ2B0a.t();
            } else {
                oyaOvpOs(this.aXYSYCVY);
                this.eszJ2B0a.oFBLnx7(this.aXYSYCVY);
            }
        }
    }

    @Override // com.paytmbank.walletnew.ELNnP
    public void oyaOvpOs(PxxW8Q1 pxxW8Q1) {
        CkUmZ9 ckUmZ9A;
        CkUmZ9 ckUmZ9A2;
        this.aXYSYCVY = pxxW8Q1;
        if (pxxW8Q1 == null || pxxW8Q1.a() == null) {
            return;
        }
        PxxW8Q1 pxxW8Q2 = this.aXYSYCVY;
        TYys0Y tYys0YC = null;
        if (((pxxW8Q2 == null || (ckUmZ9A2 = pxxW8Q2.a()) == null) ? null : ckUmZ9A2.c()) != null) {
            PxxW8Q1 pxxW8Q3 = this.aXYSYCVY;
            if (pxxW8Q3 != null && (ckUmZ9A = pxxW8Q3.a()) != null) {
                tYys0YC = ckUmZ9A.c();
            }
            Intrinsics.checkNotNull(tYys0YC);
            try {
                if (!TextUtils.isEmpty(tYys0YC.d())) {
                    String strD = tYys0YC.d();
                    Intrinsics.checkNotNullExpressionValue(strD, "getMinTxnAmount(...)");
                    this.eLbhX59K = Double.parseDouble(strD);
                }
                if (!this.uTIfLNK0 && !TextUtils.isEmpty(tYys0YC.c())) {
                    String strC = tYys0YC.c();
                    Intrinsics.checkNotNullExpressionValue(strC, "getMaxTxnAmount(...)");
                    this.zDWsfFRp = Double.parseDouble(strC);
                }
                if (!TextUtils.isEmpty(tYys0YC.a())) {
                    String strA = tYys0YC.a();
                    Intrinsics.checkNotNullExpressionValue(strA, "getFixedCommission(...)");
                    this.ivfTYNl = Double.parseDouble(strA);
                }
                if (!TextUtils.isEmpty(tYys0YC.b())) {
                    String strB = tYys0YC.b();
                    Intrinsics.checkNotNullExpressionValue(strB, "getFloatCommission(...)");
                    this.osx7Pl0E = Double.parseDouble(strB);
                }
                if (!TextUtils.isEmpty(this.eszJ2B0a.eLbhX59K())) {
                    String strF = f(this.eszJ2B0a.eLbhX59K());
                    Intrinsics.checkNotNull(strF);
                    Double.parseDouble(strF);
                    this.oZ7qYn = this.osx7Pl0E;
                }
                this.eszJ2B0a.u4hrVG5i(Double.toString(this.osx7Pl0E));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.paytmbank.walletnew.ELNnP
    public double d() {
        return this.dUI84;
    }

    @Override // com.paytmbank.walletnew.XoX1tMk
    public void start() {
    }
}
