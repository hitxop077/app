package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.coreModel.PBRechargeCart;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.c;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class W5mV2ako implements IxACKa, DuP75 {
    public String dNE3s;
    public String fdmP9GD;
    public final ZNtCTIY gmzPK;
    public final PiBgHC njNibPNp;
    public String pz7TsV;
    public final int vo5p9AUA;
    public double vskcqLTQ;
    public String xINpNt2d;
    public String zYD7SXW6;

    public W5mV2ako(PiBgHC piBgHC, ZNtCTIY zNtCTIY, int i10, double d10) {
        this.njNibPNp = piBgHC;
        this.vo5p9AUA = i10;
        this.gmzPK = zNtCTIY;
        this.vskcqLTQ = d10;
    }

    private void rjljd6i(PBPGTokenList pBPGTokenList) {
        String pgToken = AddMoneyListenerProvider.getAddMoneyListener().getPgToken(pBPGTokenList);
        this.pz7TsV = pgToken;
        if (!TextUtils.isEmpty(pgToken)) {
            this.gmzPK.eszJ2B0a(this, this.pz7TsV, Double.toString(this.vskcqLTQ), this.vo5p9AUA, "SourcePPBPresenter");
        } else {
            this.njNibPNp.egsKh();
            this.njNibPNp.showSessionTimeoutAlert();
        }
    }

    @Override // com.paytmbank.walletnew.IxACKa
    public void oZ7qYn(String str, double d10) {
        this.vskcqLTQ = this.njNibPNp.getAmount();
        this.njNibPNp.k();
        this.njNibPNp.c1pvtY(null, null);
        this.gmzPK.zPJpxWz(str, this, "SourcePPBPresenter");
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onError(PBNetworkCustomError pBNetworkCustomError) {
        this.njNibPNp.egsKh();
        if (pBNetworkCustomError == null || TextUtils.isEmpty(pBNetworkCustomError.getMessage()) || !AddMoneyConstants.ADD_MONEY_SESSION_TIMEOUT_CODES.contains(pBNetworkCustomError.getMessage())) {
            this.njNibPNp.sMxPLer(pBNetworkCustomError.getAlertMessage());
        } else {
            this.njNibPNp.onSessionTimeoutError(pBNetworkCustomError);
        }
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
        this.njNibPNp.egsKh();
        if (pBNetworkDataModel instanceof PBPGTokenList) {
            rjljd6i((PBPGTokenList) pBNetworkDataModel);
            return;
        }
        if (pBNetworkDataModel instanceof PBRechargePayment) {
            this.njNibPNp.c1pvtY(null, null);
            PBRechargePayment pBRechargePayment = (PBRechargePayment) pBNetworkDataModel;
            this.zYD7SXW6 = pBRechargePayment.getMID();
            this.fdmP9GD = pBRechargePayment.getOrderId();
            this.xINpNt2d = pBRechargePayment.getmTxnToken();
            Ak77mr0Z.MY3jR mY3jR = Ak77mr0Z.qLLw0g;
            mY3jR.eszJ2B0a().eLbhX59K(pBRechargePayment);
            mY3jR.eszJ2B0a().dUI84(this.zYD7SXW6, this.fdmP9GD, this.xINpNt2d);
            zPJpxWz(pBRechargePayment);
            return;
        }
        if (pBNetworkDataModel instanceof PBRechargeCart) {
            this.gmzPK.aXYSYCVY(this, "SourcePPBPresenter");
            return;
        }
        if (pBNetworkDataModel instanceof AOkjayE) {
            AOkjayE aOkjayE = (AOkjayE) pBNetworkDataModel;
            if (aOkjayE.b() != null) {
                this.njNibPNp.sMxPLer(aOkjayE.c());
                return;
            }
            this.njNibPNp.k();
            this.dNE3s = aOkjayE.a();
            this.njNibPNp.c1pvtY(null, null);
            this.gmzPK.aXYSYCVY(this, "SourcePPBPresenter");
        }
    }

    @Override // com.paytmbank.walletnew.IxACKa
    public void v() {
        this.njNibPNp.e();
    }

    public final void zPJpxWz(PBRechargePayment pBRechargePayment) {
        this.njNibPNp.oZ7qYn(c.eszJ2B0a.rjljd6i(pBRechargePayment.getMID(), pBRechargePayment.getOrderId(), "PPBL", pBRechargePayment.getmTxnToken(), this.dNE3s));
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void destroy() {
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void start() {
    }
}
