package com.paytmbank.walletnew;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.AndroidViewModel;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class r7 extends AndroidViewModel implements SendMoneyToBankDataSource.MY3jR {
    public String aunfN;
    public Double bBHqyf;
    public Double cOkM2;
    public String ca3iT;
    public String dNE3s;
    public androidx.lifecycle.AfGFIA fdmP9GD;
    public androidx.lifecycle.AfGFIA gmzPK;
    public String gzG2nSGx;
    public String i2VlO;
    public String kEFka3;
    public String lw3QOa;
    public String nhkrxQ;
    public com.paytmbank.walletnew.p2b.data.source.MY3jR njNibPNp;
    public androidx.lifecycle.AfGFIA pz7TsV;
    public Boolean qLTwSRg;
    public PxxW8Q1 sRtu3PUY;
    public androidx.lifecycle.AfGFIA vo5p9AUA;
    public androidx.lifecycle.AfGFIA vskcqLTQ;
    public androidx.lifecycle.AfGFIA xINpNt2d;
    public String xnFvJEz;
    public String ytgMq;
    public androidx.lifecycle.AfGFIA zYD7SXW6;
    public String zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
        public AAnYcst() {
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            r7.this.xINpNt2d.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, null, false, 2, null));
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel instanceof PxxW8Q1) {
                r7.this.xINpNt2d.setValue(L6ItbIS.MY3jR.eLbhX59K(L6ItbIS.ivfTYNl, pBNetworkDataModel, false, 2, null));
            } else {
                r7.this.xINpNt2d.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, null, false, 2, null));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
        public LNd998w() {
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            r7.this.fdmP9GD.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, pBNetworkCustomError, false, 2, null));
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel instanceof LuF0Mbnr) {
                r7.this.fdmP9GD.setValue(L6ItbIS.MY3jR.eLbhX59K(L6ItbIS.ivfTYNl, pBNetworkDataModel, false, 2, null));
            } else {
                r7.this.fdmP9GD.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, null, false, 2, null));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            r7.this.vskcqLTQ.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, pBNetworkCustomError, false, 2, null));
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel instanceof VaiTyLF) {
                r7.this.vskcqLTQ.setValue(L6ItbIS.MY3jR.eLbhX59K(L6ItbIS.ivfTYNl, pBNetworkDataModel, false, 2, null));
            } else {
                r7.this.vskcqLTQ.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, null, false, 2, null));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
        public RFQ3AA8() {
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            r7.this.zYD7SXW6.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, pBNetworkCustomError, false, 2, null));
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (!(pBNetworkDataModel instanceof NTSBUX)) {
                r7.this.zYD7SXW6.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, null, false, 2, null));
                return;
            }
            androidx.lifecycle.AfGFIA afGFIA = r7.this.zYD7SXW6;
            L6ItbIS.MY3jR mY3jR = L6ItbIS.ivfTYNl;
            Wgo6ZTRg wgo6ZTRg = Wgo6ZTRg.eszJ2B0a;
            R19Com r19ComA = ((NTSBUX) pBNetworkDataModel).a();
            Intrinsics.checkNotNullExpressionValue(r19ComA, "getResponse(...)");
            afGFIA.setValue(L6ItbIS.MY3jR.eLbhX59K(mY3jR, wgo6ZTRg.aXYSYCVY(r19ComA), false, 2, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.vo5p9AUA = new androidx.lifecycle.AfGFIA();
        this.gmzPK = new androidx.lifecycle.AfGFIA();
        this.zYD7SXW6 = new androidx.lifecycle.AfGFIA();
        this.xINpNt2d = new androidx.lifecycle.AfGFIA();
        this.fdmP9GD = new androidx.lifecycle.AfGFIA();
        this.vskcqLTQ = new androidx.lifecycle.AfGFIA();
        this.pz7TsV = new androidx.lifecycle.AfGFIA();
        this.qLTwSRg = Boolean.FALSE;
        this.aunfN = r7.class.getName();
        this.njNibPNp = com.paytmbank.walletnew.p2b.data.source.MY3jR.zDWsfFRp.eszJ2B0a(application);
    }

    public final void aaT6EaG(String str) {
        this.lw3QOa = str;
    }

    public final androidx.lifecycle.AfGFIA ahxwvx7() {
        return this.zYD7SXW6;
    }

    public final androidx.lifecycle.AfGFIA cS1hSU() {
        return this.vo5p9AUA;
    }

    public final void dQccS3(String str) {
        this.dNE3s = str;
    }

    public final PxxW8Q1 eGN7m5() {
        return this.sRtu3PUY;
    }

    public final androidx.lifecycle.AfGFIA eeGvX4e() {
        return this.xINpNt2d;
    }

    public final Boolean fxjjp3L() {
        return this.qLTwSRg;
    }

    public final String gUh8W() {
        return this.ca3iT;
    }

    public final void hOufK(String str) {
        this.kEFka3 = str;
    }

    public final void hk3cm(String str, String str2) {
        com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            mY3jR.resetPollingTimerCountAndStartTime();
        }
        com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jR2 = this.njNibPNp;
        if (mY3jR2 != null) {
            mY3jR2.checkTransactionStatus(str2, str, this.aunfN, new LNd998w());
        }
    }

    public final void i8UtiT(Double d10) {
        this.cOkM2 = d10;
    }

    public final androidx.lifecycle.AfGFIA jcL6PiUV() {
        return this.vskcqLTQ;
    }

    public final String kHUok5hr() {
        return this.nhkrxQ;
    }

    public final Double kYt7w() {
        return this.cOkM2;
    }

    public final androidx.lifecycle.AfGFIA kwniG() {
        return this.fdmP9GD;
    }

    public final String lAA5v0F() {
        return this.zigsCJW;
    }

    public final Double lJEvO() {
        return this.bBHqyf;
    }

    public final void lLajV96G(String str) {
        this.i2VlO = str;
    }

    public final String lRish() {
        return this.ytgMq;
    }

    public final String m8rcW6() {
        return this.gzG2nSGx;
    }

    public final void mO2eijT(String str) {
        this.zigsCJW = str;
    }

    public final void mdZSo(Double d10) {
        this.bBHqyf = d10;
    }

    public final void n40GqHTQ(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            this.fdmP9GD.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, null, false, 2, null));
        } else {
            this.fdmP9GD.setValue(L6ItbIS.MY3jR.zDWsfFRp(L6ItbIS.ivfTYNl, false, 1, null));
            hk3cm(str2, str);
        }
    }

    public final String nTsRtF9() {
        return this.dNE3s;
    }

    public final String o8XBpFs() {
        return this.kEFka3;
    }

    public final void pRC4y(String str) {
        if (TextUtils.isEmpty(str)) {
            this.vskcqLTQ.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, null, false, 2, null));
            return;
        }
        this.vskcqLTQ.setValue(L6ItbIS.MY3jR.zDWsfFRp(L6ItbIS.ivfTYNl, false, 1, null));
        com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            mY3jR.getTransactionDetails(new MY3jR(), str, this.aunfN);
        }
    }

    public final void pYrsb() {
        this.xINpNt2d.setValue(L6ItbIS.MY3jR.zDWsfFRp(L6ItbIS.ivfTYNl, false, 1, null));
        com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            mY3jR.getComission(new AAnYcst(), "", "", "", false, this.aunfN);
        }
    }

    public final void q621agW(PxxW8Q1 pxxW8Q1) {
        this.sRtu3PUY = pxxW8Q1;
    }

    public final androidx.lifecycle.AfGFIA rGuJugJ() {
        return this.pz7TsV;
    }

    public final String rJZoEBN() {
        return this.lw3QOa;
    }

    public final String rOicYIrx() {
        return this.xnFvJEz;
    }

    public final void t6NhO2(String str) {
        this.nhkrxQ = str;
    }

    public final androidx.lifecycle.AfGFIA uGNMI() {
        return this.gmzPK;
    }

    public final void vY04b() {
        com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            mY3jR.cancelRequestsWithTag(this.aunfN);
        }
    }

    public final void vZ7b2(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public final void vtWRdB6(String str) {
        this.gzG2nSGx = str;
    }

    public final void wsnPLH(Boolean bool) {
        this.qLTwSRg = bool;
    }

    public final void xaBTL6e(String str) {
        this.xnFvJEz = str;
    }

    public final void zY0gbzI(String str) {
        this.ytgMq = str;
    }

    public final void znIff() {
        this.zYD7SXW6.setValue(L6ItbIS.MY3jR.zDWsfFRp(L6ItbIS.ivfTYNl, false, 1, null));
        com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            mY3jR.fetchWalletBalance(new RFQ3AA8(), this, this.aunfN);
        }
    }

    public final androidx.lifecycle.AfGFIA zqwV0() {
        return this.pz7TsV;
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.MY3jR
    public void a() {
    }
}
