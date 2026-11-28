package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.google.android.exoplayer2.WRf.SMGb;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.coreModel.PBRechargeCart;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.c;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class QChIE25g implements TyQwcK3, DuP75 {
    public boolean aunfN;
    public final int bBHqyf;
    public List c7YX1WU9;
    public boolean cOkM2;
    public int ca3iT;
    public final Wg91SLQ dNE3s;
    public String gmzPK;
    public String gzG2nSGx;
    public HUx1xD i2VlO;
    public String kEFka3;
    public String lw3QOa;
    public String lxTJQA;
    public String nhkrxQ;
    public ZSJvWug pz7TsV;
    public String qLTwSRg;
    public String sRtu3PUY;
    public String unpHX;
    public String xINpNt2d;
    public double xnFvJEz;
    public String ytgMq;
    public String zYD7SXW6;
    public String zigsCJW;
    public final String njNibPNp = "AddMoneyDebitCardPresenter";
    public final String vo5p9AUA = p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL;
    public final char fdmP9GD = '-';
    public final char vskcqLTQ = '/';

    public QChIE25g(ZSJvWug zSJvWug, Wg91SLQ wg91SLQ, int i10, double d10, String str, String str2) {
        this.pz7TsV = zSJvWug;
        this.dNE3s = wg91SLQ;
        this.xnFvJEz = d10;
        this.bBHqyf = i10;
        this.lxTJQA = str;
        this.ytgMq = str2;
    }

    @Override // com.paytmbank.walletnew.TyQwcK3
    public void a(String str) {
        String str2 = this.xINpNt2d;
        if (str2 != null) {
            if (str2.equalsIgnoreCase("Amex")) {
                if (str.trim().length() == 4) {
                    this.pz7TsV.l();
                }
            } else if (str.trim().length() == 3) {
                this.pz7TsV.l();
            }
        }
        this.zYD7SXW6 = str;
    }

    @Override // com.paytmbank.walletnew.TyQwcK3
    public void aXYSYCVY(OeX8efFe oeX8efFe, String str, String str2, double d10) {
        if (this.lxTJQA.equalsIgnoreCase("DEBIT_CARD")) {
            com.paytmbank.walletnew.utilitycommon.AAnYcst.rtsRj.eszJ2B0a().rtsRj(oeX8efFe.q1ORKN());
        } else {
            com.paytmbank.walletnew.utilitycommon.AAnYcst.rtsRj.eszJ2B0a().mTWLV(oeX8efFe.q1ORKN());
        }
        this.sRtu3PUY = str2;
        this.unpHX = oeX8efFe.q1ORKN() + "||" + str + "|";
        this.kEFka3 = oeX8efFe.dUI84();
        this.nhkrxQ = oeX8efFe.ivfTYNl();
        this.gzG2nSGx = oeX8efFe.eLbhX59K();
        this.xnFvJEz = d10;
        rjljd6i();
    }

    @Override // com.paytmbank.walletnew.TyQwcK3
    public void b(String str) {
        if (str.length() == 5) {
            this.pz7TsV.a(LDeUE.NEW_CVV.b());
        }
        this.gmzPK = str.replace(String.valueOf('/'), "/20");
    }

    @Override // com.paytmbank.walletnew.TyQwcK3
    public void c(String str) {
        String str2 = this.xINpNt2d;
        if (str2 != null) {
            if (str2.equalsIgnoreCase("Amex") && str.length() == 18) {
                this.ca3iT = 15;
                this.pz7TsV.a(LDeUE.NEW_EXPIRY.b());
            } else if (this.xINpNt2d.equalsIgnoreCase("Diners") && str.length() == 17) {
                this.ca3iT = 14;
                this.pz7TsV.a(LDeUE.NEW_EXPIRY.b());
            } else if (this.xINpNt2d.equalsIgnoreCase("MAESTRO") && str.length() == 23) {
                this.ca3iT = 19;
                this.pz7TsV.a(LDeUE.NEW_EXPIRY.b());
            } else if ((this.xINpNt2d.equalsIgnoreCase("Master") || this.xINpNt2d.equalsIgnoreCase("VISA")) && str.length() == 19) {
                this.ca3iT = 16;
                this.pz7TsV.a(LDeUE.NEW_EXPIRY.b());
            }
        }
        this.zigsCJW = str;
        if (str.length() == 7) {
            this.dNE3s.oZ7qYn(this.zigsCJW.replace(String.valueOf('-'), ""), this.ytgMq, this, "binDetailRequest");
        }
        if (this.zigsCJW.length() < 7) {
            this.dNE3s.a("binDetailRequest");
            this.xINpNt2d = null;
            this.i2VlO = null;
            this.pz7TsV.akPTh9t();
            this.ca3iT = 0;
        }
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void destroy() {
        this.pz7TsV = null;
        this.dNE3s.a("AddMoneyDebitCardPresenter");
    }

    @Override // com.paytmbank.walletnew.TyQwcK3
    public String egsKh() {
        Ak77mr0Z.MY3jR mY3jR = Ak77mr0Z.qLLw0g;
        if (mY3jR.eszJ2B0a().q1ORKN() != null) {
            return mY3jR.eszJ2B0a().q1ORKN().a();
        }
        return null;
    }

    @Override // com.paytmbank.walletnew.TyQwcK3
    public void eszJ2B0a(double d10) {
        if (zPJpxWz()) {
            this.xnFvJEz = d10;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("|");
            sb2.append(this.zigsCJW.replace(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, ""));
            sb2.append("|");
            sb2.append(TextUtils.isEmpty(this.zYD7SXW6) ? "" : this.zYD7SXW6);
            sb2.append("|");
            sb2.append(TextUtils.isEmpty(this.gmzPK) ? "" : this.gmzPK.replace(String.valueOf('/'), ""));
            this.unpHX = sb2.toString();
            this.sRtu3PUY = "otp";
            this.i2VlO.a();
            throw null;
        }
    }

    @Override // com.paytmbank.walletnew.TyQwcK3
    public String f() {
        return this.gzG2nSGx;
    }

    @Override // com.paytmbank.walletnew.TyQwcK3
    public void j() {
        Mck3C6 mck3C6 = (this.xINpNt2d == null || TextUtils.isEmpty(this.zigsCJW) || !this.xINpNt2d.equalsIgnoreCase("Amex")) ? Mck3C6.NON_AMEX : Mck3C6.AMEX;
        this.pz7TsV.bbHLTg0(mck3C6);
    }

    public final boolean mTWLV(String str) {
        int i10 = 0;
        boolean z10 = false;
        for (int length = str.length() - 1; length >= 0; length--) {
            int iCharAt = str.charAt(length) - 'a';
            if (z10) {
                iCharAt *= 2;
            }
            i10 = i10 + (iCharAt / 10) + (iCharAt % 10);
            z10 = !z10;
        }
        return i10 % 10 == 0;
    }

    @Override // com.paytmbank.walletnew.TyQwcK3
    public String n() {
        return this.kEFka3;
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onError(PBNetworkCustomError pBNetworkCustomError) {
        ZSJvWug zSJvWug = this.pz7TsV;
        if (zSJvWug == null) {
            return;
        }
        zSJvWug.showProgressLoading(false);
        this.pz7TsV.showLoader(false);
        if (pBNetworkCustomError == null || TextUtils.isEmpty(pBNetworkCustomError.getMessage()) || !AddMoneyConstants.ADD_MONEY_SESSION_TIMEOUT_CODES.contains(pBNetworkCustomError.getMessage())) {
            this.pz7TsV.a(pBNetworkCustomError.getAlertMessage());
        } else {
            this.pz7TsV.onSessionTimeoutError(pBNetworkCustomError);
        }
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
        ZSJvWug zSJvWug = this.pz7TsV;
        if (zSJvWug == null) {
            return;
        }
        if (pBNetworkDataModel instanceof PBPGTokenList) {
            q1ORKN((PBPGTokenList) pBNetworkDataModel);
            return;
        }
        if (pBNetworkDataModel instanceof PBRechargePayment) {
            zSJvWug.showProgressLoading(false);
            PBRechargePayment pBRechargePayment = (PBRechargePayment) pBNetworkDataModel;
            this.ytgMq = pBRechargePayment.getMID();
            this.qLTwSRg = pBRechargePayment.getOrderId();
            this.lw3QOa = pBRechargePayment.getmTxnToken();
            Ak77mr0Z.MY3jR mY3jR = Ak77mr0Z.qLLw0g;
            mY3jR.eszJ2B0a().eLbhX59K(pBRechargePayment);
            mY3jR.eszJ2B0a().dUI84(this.ytgMq, this.qLTwSRg, this.lw3QOa);
            uTIfLNK0(this.sRtu3PUY, this.unpHX, pBRechargePayment);
            return;
        }
        if (pBNetworkDataModel instanceof PBRechargeCart) {
            this.dNE3s.aXYSYCVY(this, "AddMoneyDebitCardPresenter");
            return;
        }
        if (!(pBNetworkDataModel instanceof HUx1xD)) {
            zSJvWug.fk0tr(false, "");
        } else {
            if (this.zigsCJW.length() < 7) {
                return;
            }
            HUx1xD hUx1xD = (HUx1xD) pBNetworkDataModel;
            this.i2VlO = hUx1xD;
            hUx1xD.a();
            throw null;
        }
    }

    @Override // com.paytmbank.walletnew.TyQwcK3
    public void pXVfQS(boolean z10) {
        this.sRtu3PUY = p497q7.SFMiYa.KEY_PIN;
    }

    @Override // com.paytmbank.walletnew.TyQwcK3
    public String qLLw0g() {
        return this.nhkrxQ;
    }

    public final boolean rJCQt16(String str) {
        String[] strArrSplit = str.split("/");
        if (TextUtils.isEmpty(strArrSplit[0])) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        return Integer.valueOf(strArrSplit[0]).intValue() <= 12 && (Integer.valueOf(strArrSplit[1]).intValue() > calendar.get(1) || (Integer.valueOf(strArrSplit[1]).intValue() == calendar.get(1) && Integer.valueOf(strArrSplit[0]).intValue() > calendar.get(2)));
    }

    public void rjljd6i() {
        this.pz7TsV.showProgressLoading(true);
        this.dNE3s.aXYSYCVY(this, "AddMoneyDebitCardPresenter");
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void start() {
        if (this.lxTJQA.equals("CREDIT_CARD")) {
            this.c7YX1WU9 = com.paytmbank.walletnew.utilitycommon.AAnYcst.rtsRj.eszJ2B0a().osx7Pl0E("CREDIT_CARD");
        } else if (this.lxTJQA.equals("DEBIT_CARD")) {
            this.c7YX1WU9 = com.paytmbank.walletnew.utilitycommon.AAnYcst.rtsRj.eszJ2B0a().osx7Pl0E("DEBIT_CARD");
        }
        this.pz7TsV.aXYSYCVY(this.c7YX1WU9);
    }

    public final void uTIfLNK0(String str, String str2, PBRechargePayment pBRechargePayment) {
        this.pz7TsV.oZ7qYn(c.eszJ2B0a.zPJpxWz(str, pBRechargePayment.getmTxnToken(), pBRechargePayment.getMID(), pBRechargePayment.getOrderId(), this.lxTJQA.equalsIgnoreCase("DEBIT_CARD") ? "DEBIT_CARD" : "CREDIT_CARD", str2, this.cOkM2 ? "1" : "0"));
    }

    public final boolean zPJpxWz() {
        String str;
        String str2;
        String str3 = this.zigsCJW;
        if (str3 == null || str3.length() <= 0) {
            this.pz7TsV.l7N8t(true, 1);
            return false;
        }
        String str4 = this.zigsCJW;
        if (str4 != null && str4.length() > 0) {
            if (!"RUPAY".equalsIgnoreCase(this.xINpNt2d)) {
                this.pz7TsV.l7N8t(true, 4);
                return false;
            }
            if (CKABY.a(this.zigsCJW.replace(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "")) == CKABY.UNKNOWN) {
                if (this.ca3iT != 0 && this.zigsCJW.replace(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "").trim().length() != this.ca3iT) {
                    this.pz7TsV.l7N8t(true, 1);
                    return false;
                }
                String strReplace = this.zigsCJW.replace(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "");
                if (strReplace.length() < 14 || !mTWLV(strReplace)) {
                    this.pz7TsV.l7N8t(true, 1);
                    return false;
                }
            }
            HUx1xD hUx1xD = this.i2VlO;
            if (hUx1xD != null) {
                hUx1xD.a();
            }
            if (!"MAESTRO".equalsIgnoreCase(this.xINpNt2d) && ((str2 = this.gmzPK) == null || str2.length() < 7 || !rJCQt16(this.gmzPK))) {
                this.pz7TsV.l7N8t(true, 2);
                return false;
            }
            if (!"MAESTRO".equalsIgnoreCase(this.xINpNt2d) && !this.pz7TsV.yxejkub(LDeUE.RADIO_ATM_NEW_CARD.b()) && ((str = this.zYD7SXW6) == null || str.length() < 3)) {
                this.pz7TsV.l7N8t(true, 3);
                return false;
            }
            String str5 = this.xINpNt2d;
            if (str5 != null) {
                if (str5.equalsIgnoreCase("Amex")) {
                    if (!this.pz7TsV.yxejkub(LDeUE.RADIO_ATM_NEW_CARD.b()) && this.zYD7SXW6.trim().length() != 4) {
                        this.pz7TsV.l7N8t(true, 3);
                        return false;
                    }
                } else if (!this.xINpNt2d.equalsIgnoreCase("MAESTRO") && !this.pz7TsV.yxejkub(LDeUE.RADIO_ATM_NEW_CARD.b()) && this.zYD7SXW6.trim().length() != 3) {
                    this.pz7TsV.l7N8t(true, 3);
                    return false;
                }
            }
            if (this.i2VlO == null) {
                this.aunfN = true;
                this.pz7TsV.showProgressLoading(true);
                this.dNE3s.oZ7qYn(this.zigsCJW.replace(String.valueOf('-'), "").substring(0, 6), this.ytgMq, this, "binDetailRequest");
                return false;
            }
        }
        return true;
    }

    private void q1ORKN(PBPGTokenList pBPGTokenList) {
        if (pBPGTokenList != null) {
            String pgToken = AddMoneyListenerProvider.getAddMoneyListener().getPgToken(pBPGTokenList);
            if (TextUtils.isEmpty(pgToken)) {
                this.pz7TsV.showProgressLoading(false);
                this.pz7TsV.showSessionTimeoutAlert();
                return;
            }
            this.dNE3s.eszJ2B0a(this, pgToken, this.xnFvJEz + SMGb.NoedzX, this.bBHqyf, "AddMoneyDebitCardPresenter");
        }
    }

    @Override // com.paytmbank.walletnew.TyQwcK3
    public void b(boolean z10) {
        this.cOkM2 = z10;
    }

    @Override // com.paytmbank.walletnew.TyQwcK3
    public void c(boolean z10) {
        this.sRtu3PUY = "otp";
    }
}
