package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CPitRVD implements L3Buo3, DuP75 {
    public OeX8efFe ca3iT;
    public String dNE3s;
    public final Xad7syi gmzPK;
    public List i2VlO;
    public String pz7TsV;
    public final SFMiYa vo5p9AUA;
    public String vskcqLTQ;
    public final int xINpNt2d;
    public final String zYD7SXW6;
    public double zigsCJW;
    public final String njNibPNp = "SourceOtherBankPresenter";
    public int fdmP9GD = 0;

    public CPitRVD(SFMiYa sFMiYa, Xad7syi xad7syi, int i10, String str, double d10) {
        this.vo5p9AUA = sFMiYa;
        this.gmzPK = xad7syi;
        this.xINpNt2d = i10;
        this.zYD7SXW6 = str;
        this.zigsCJW = d10;
    }

    public static HashMap q1ORKN(String str, String str2, String str3) {
        HashMap map = new HashMap();
        Ak77mr0Z.MY3jR mY3jR = Ak77mr0Z.qLLw0g;
        map.put("mid", mY3jR.eszJ2B0a().uTIfLNK0());
        map.put("orderId", mY3jR.eszJ2B0a().uYRSwDm());
        map.put("channelId", "WAP");
        map.put("txnToken", mY3jR.eszJ2B0a().rJCQt16());
        map.put("paymentMode", str);
        map.put("channelCode", str2);
        if (!str3.equalsIgnoreCase("none")) {
            map.put("paymentFlow", str3);
        }
        return map;
    }

    private void uTIfLNK0(boolean z10) {
        if (z10) {
            this.fdmP9GD++;
            this.vo5p9AUA.showLoader(true);
            return;
        }
        int i10 = this.fdmP9GD - 1;
        this.fdmP9GD = i10;
        if (i10 <= 0) {
            this.vo5p9AUA.showLoader(false);
            this.fdmP9GD = 0;
        }
    }

    private void zPJpxWz(PBPGTokenList pBPGTokenList) {
        String pgToken = AddMoneyListenerProvider.getAddMoneyListener().getPgToken(pBPGTokenList);
        if (TextUtils.isEmpty(pgToken)) {
            uTIfLNK0(false);
            this.vo5p9AUA.showSessionTimeoutAlert();
            return;
        }
        uTIfLNK0(true);
        uTIfLNK0(false);
        this.gmzPK.eszJ2B0a(this, pgToken, this.zigsCJW + "", this.xINpNt2d, "SourceOtherBankPresenter");
    }

    @Override // com.paytmbank.walletnew.L3Buo3
    public void a(int i10) {
        if (this.vo5p9AUA.validateOnProceed()) {
            this.vo5p9AUA.j();
            this.zigsCJW = this.vo5p9AUA.getAmount();
            this.ca3iT = (OeX8efFe) this.i2VlO.get(i10);
            rjljd6i();
        }
    }

    @Override // com.paytmbank.walletnew.L3Buo3
    public String dUI84(int i10) {
        List list = this.i2VlO;
        if (list != null) {
            ((OeX8efFe) list.get(i10)).uYRSwDm();
        }
        return null;
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void destroy() {
        this.gmzPK.a("SourceOtherBankPresenter");
    }

    @Override // com.paytmbank.walletnew.L3Buo3
    public String e() {
        OeX8efFe oeX8efFe = this.ca3iT;
        return oeX8efFe != null ? oeX8efFe.dUI84() : "";
    }

    @Override // com.paytmbank.walletnew.L3Buo3
    public String l() {
        OeX8efFe oeX8efFe = this.ca3iT;
        return oeX8efFe != null ? oeX8efFe.rjljd6i() : "";
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onError(PBNetworkCustomError pBNetworkCustomError) {
        if (this.vo5p9AUA == null) {
            return;
        }
        uTIfLNK0(false);
        if (pBNetworkCustomError == null || TextUtils.isEmpty(pBNetworkCustomError.getMessage()) || !AddMoneyConstants.ADD_MONEY_SESSION_TIMEOUT_CODES.contains(pBNetworkCustomError.getMessage())) {
            this.vo5p9AUA.a(pBNetworkCustomError.getAlertMessage());
        } else {
            this.vo5p9AUA.onSessionTimeoutError(pBNetworkCustomError);
        }
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
        if (this.vo5p9AUA == null) {
            return;
        }
        if (pBNetworkDataModel instanceof PBPGTokenList) {
            zPJpxWz((PBPGTokenList) pBNetworkDataModel);
            return;
        }
        if (pBNetworkDataModel instanceof PBRechargePayment) {
            uTIfLNK0(false);
            PBRechargePayment pBRechargePayment = (PBRechargePayment) pBNetworkDataModel;
            this.vskcqLTQ = pBRechargePayment.getMID();
            this.pz7TsV = pBRechargePayment.getOrderId();
            this.dNE3s = pBRechargePayment.getmTxnToken();
            Ak77mr0Z.MY3jR mY3jR = Ak77mr0Z.qLLw0g;
            mY3jR.eszJ2B0a().eLbhX59K(pBRechargePayment);
            mY3jR.eszJ2B0a().dUI84(this.vskcqLTQ, this.pz7TsV, this.dNE3s);
            this.vo5p9AUA.oZ7qYn(q1ORKN(this.ca3iT.qLLw0g(), this.ca3iT.eszJ2B0a(), "NONE"));
        }
    }

    @Override // com.paytmbank.walletnew.L3Buo3
    public int p() {
        List list = this.i2VlO;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void rjljd6i() {
        uTIfLNK0(true);
        this.gmzPK.aXYSYCVY(this, "SourceOtherBankPresenter");
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void start() {
        this.i2VlO = com.paytmbank.walletnew.utilitycommon.AAnYcst.rtsRj.eszJ2B0a().uYRSwDm(false);
        this.vo5p9AUA.notifyAdapter();
    }

    @Override // com.paytmbank.walletnew.L3Buo3
    public boolean uYRSwDm(int i10) {
        List list = this.i2VlO;
        if (list != null) {
            ((OeX8efFe) list.get(i10)).uYRSwDm();
        }
        return false;
    }

    @Override // com.paytmbank.walletnew.L3Buo3
    public String w() {
        OeX8efFe oeX8efFe = this.ca3iT;
        return oeX8efFe != null ? oeX8efFe.ivfTYNl() : "";
    }

    @Override // com.paytmbank.walletnew.L3Buo3
    public void z3luKc(OeX8efFe oeX8efFe) {
        this.ca3iT = oeX8efFe;
        rjljd6i();
    }

    @Override // com.paytmbank.walletnew.L3Buo3
    public void zDWsfFRp(int i10, HlbLQNsM hlbLQNsM) {
        OeX8efFe oeX8efFe = (OeX8efFe) this.i2VlO.get(i10);
        hlbLQNsM.a(oeX8efFe.rjljd6i(), oeX8efFe.dUI84());
    }
}
