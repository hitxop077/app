package com.paytmbank.walletnew;

import android.text.TextUtils;
import android.view.View;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.coreModel.PBRechargeCart;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.utilitycommon.AddMoneyCardView;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.common.paymethodresponse.CJPayMethodResponse;
import com.paytmbank.walletnew.utilitycommon.common.view.AddMoneySourceFragment;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ZbNvtLI implements VvllXs, DuP75 {
    public boolean aunfN;
    public String bBHqyf;
    public KUMoJVd ca3iT;
    public String gmzPK;
    public final MF0hzK i2VlO;
    public String nhkrxQ;
    public String vo5p9AUA;
    public final int vskcqLTQ;
    public SQB1Upd xINpNt2d;
    public int xnFvJEz;
    public String zYD7SXW6;
    public final String njNibPNp = "AddMoneySourcePresenter";
    public Ojk7cd pz7TsV = Ojk7cd.NO_CARD;
    public int dNE3s = -1;
    public int zigsCJW = 0;
    public double sRtu3PUY = 0.0d;
    public double ytgMq = 0.0d;
    public double lw3QOa = 100.0d;
    public double qLTwSRg = 5000.0d;
    public int kEFka3 = -1;
    public double cOkM2 = -1.0d;
    public WjPD3pJK gzG2nSGx = null;
    public final ArrayList fdmP9GD = new ArrayList();

    public ZbNvtLI(SQB1Upd sQB1Upd, int i10, MF0hzK mF0hzK) {
        this.xINpNt2d = sQB1Upd;
        this.i2VlO = mF0hzK;
        this.vskcqLTQ = i10;
    }

    private void bsO5Vo() {
        this.zigsCJW++;
        this.xINpNt2d.showFetchingInstrumentLoader();
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public double a() {
        return this.cOkM2;
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public KUMoJVd akPTh9t() {
        return this.ca3iT;
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public void b() {
        bsO5Vo();
        this.i2VlO.zDWsfFRp(this, getClass().getName());
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public String c() {
        KUMoJVd kUMoJVd = this.ca3iT;
        if (kUMoJVd != null) {
            return kUMoJVd.a();
        }
        return null;
    }

    public final /* synthetic */ void c1pvtY(D04vrp d04vrp, JL24N4 jl24n4, int i10, View view) {
        d04vrp.a(jl24n4.eLbhX59K().b());
        if (i10 == jAM6dcNA()) {
            d04vrp.eszJ2B0a(u());
        } else {
            d04vrp.eszJ2B0a(0.0d);
        }
        boolean zZDWsfFRp = jl24n4.zDWsfFRp();
        if (jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_UPI || jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_DC || jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
            zZDWsfFRp = true;
        }
        d04vrp.rJCQt16(jl24n4, zZDWsfFRp, view);
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public String d() {
        return this.nhkrxQ;
    }

    public final void eImdmIyv(PBPGTokenList pBPGTokenList) {
        String pgToken = AddMoneyListenerProvider.getAddMoneyListener().getPgToken(pBPGTokenList);
        if (TextUtils.isEmpty(pgToken)) {
            this.xINpNt2d.showSessionTimeoutAlert();
        } else {
            jdF33N(pgToken);
        }
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public int eLbhX59K() {
        return this.fdmP9GD.size();
    }

    public final void eTQUrp(String str, String str2) {
        SQB1Upd sQB1Upd = this.xINpNt2d;
        if (sQB1Upd == null) {
            return;
        }
        sQB1Upd.handleLimitError(str, str2);
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public double f4bPf() {
        if (Double.compare(this.ytgMq, 0.0d) < 0) {
            return -1.0d;
        }
        return CJRWalletUtility.INSTANCE.round(this.cOkM2 - q(), 2);
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public int g() {
        return this.kEFka3;
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public void h() {
        KUMoJVd kUMoJVd;
        if (TextUtils.isEmpty(this.bBHqyf) || (kUMoJVd = this.ca3iT) == null) {
            b();
        } else {
            this.xINpNt2d.openWalletFragment(kUMoJVd.a(), this.bBHqyf, this.ca3iT.b());
        }
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public void i() {
        KUMoJVd kUMoJVd;
        if (this.vskcqLTQ != UEMbFFg.TO_PAYTM_BANK.b()) {
            if (this.vskcqLTQ == UEMbFFg.TO_WALLET.b()) {
                this.xINpNt2d.openBhimUpiFragment("", "", "");
            }
        } else if (TextUtils.isEmpty(this.bBHqyf) || (kUMoJVd = this.ca3iT) == null) {
            b();
        } else {
            this.xINpNt2d.openBhimUpiFragment(kUMoJVd.a(), this.bBHqyf, this.ca3iT.b());
        }
    }

    public final int jAM6dcNA() {
        for (int i10 = 0; i10 < this.fdmP9GD.size(); i10++) {
            if (((JL24N4) this.fdmP9GD.get(i10)).eLbhX59K().b() == Ojk7cd.WALLET.b()) {
                return i10;
            }
        }
        return -1;
    }

    public final void jdF33N(String str) {
        bsO5Vo();
        this.i2VlO.eszJ2B0a(this, str, this.xINpNt2d.getUserAmount(), this.vskcqLTQ, "AddMoneySourcePresenter");
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public void k() {
        this.i2VlO.qLLw0g(this, this.xINpNt2d.getPromoFromEdittext(), this.xINpNt2d.getUserAmount(), this.vskcqLTQ, "AddMoneySourcePresenter");
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public SQB1Upd m() {
        return this.xINpNt2d;
    }

    public final void mK94T(String str, CJPayMethodResponse cJPayMethodResponse) {
        if (this.vskcqLTQ != UEMbFFg.TO_PAYTM_BANK.b()) {
            if (this.vskcqLTQ != UEMbFFg.TO_WALLET.b()) {
                return;
            }
            str.split("\\s*,\\s*");
            cJPayMethodResponse.getCjrPayMethods();
            throw null;
        }
        if (!p497q7.AliKj1I.eszJ2B0a() && AddMoneyListenerProvider.getAddMoneyListener().getBooleanfromGTM(AddMoneyGTMConstants.ADDMONEY_PPB_VIA_WALLET_ENABLED, true)) {
            this.fdmP9GD.add(new JL24N4(null, Ojk7cd.WALLET));
        }
        if (AddMoneyListenerProvider.getAddMoneyListener().getBooleanfromGTM(AddMoneyGTMConstants.ADDMONEY_PPB_VIA_FD_ENABLED, true) && this.aunfN && !com.paytmbank.walletnew.utilitycommon.AAnYcst.rtsRj.eszJ2B0a().eImdmIyv()) {
            OQe6H oQe6H = new OQe6H();
            Ak77mr0Z.MY3jR mY3jR = Ak77mr0Z.qLLw0g;
            oQe6H.b(mY3jR.eszJ2B0a().yxejkub().doubleValue());
            oQe6H.a(mY3jR.eszJ2B0a().mTWLV());
            this.fdmP9GD.add(new JL24N4(oQe6H, Ojk7cd.FD));
        }
        if (AddMoneyListenerProvider.getAddMoneyListener().getBooleanfromGTM(AddMoneyGTMConstants.ADDMONEY_PPB_VIA_DEBIT_CARD_ENABLED, false) && !AddMoneyListenerProvider.getAddMoneyListener().p4BApp()) {
            this.fdmP9GD.add(new JL24N4(null, Ojk7cd.DEBIT_CARD));
        }
        if (AddMoneyListenerProvider.getAddMoneyListener().getBooleanfromGTM(AddMoneyGTMConstants.ADDMONEY_PPB_VIA_OTHER_BANK_ENABLED, true)) {
            this.fdmP9GD.add(new JL24N4(null, Ojk7cd.OTHER_BANKS));
        }
        this.xINpNt2d.notifyAdapter();
    }

    public void mTWLV() {
        bsO5Vo();
        this.i2VlO.eLbhX59K(this, "AddMoneySourcePresenter");
    }

    public final void n84TFkA9() {
        KUMoJVd kUMoJVd = this.ca3iT;
        String strB = (kUMoJVd == null || TextUtils.isEmpty(kUMoJVd.b())) ? AddMoneyConstants.SENDER_BANK_IFSC : this.ca3iT.b();
        KUMoJVd kUMoJVd2 = this.ca3iT;
        String strA = (kUMoJVd2 == null || TextUtils.isEmpty(kUMoJVd2.a())) ? "" : this.ca3iT.a();
        bsO5Vo();
        this.i2VlO.n84TFkA9(strB, strA, "", this, "AddMoneySourcePresenter");
    }

    public final boolean nyeBEo(PBRechargeCart pBRechargeCart) {
        if (pBRechargeCart == null || pBRechargeCart.getCart() == null || TextUtils.isEmpty(pBRechargeCart.getCart().getErrorCode())) {
            return false;
        }
        String errorCode = pBRechargeCart.getCart().getErrorCode();
        if (!errorCode.equalsIgnoreCase(CJRWalletConstants.ERROR_CODE_ADD_MONEY_LIMIT_ERROR_1) && !errorCode.equalsIgnoreCase(CJRWalletConstants.ERROR_CODE_ADD_MONEY_LIMIT_ERROR_2) && !errorCode.equalsIgnoreCase(CJRWalletConstants.ERROR_CODE_ADD_MONEY_LIMIT_ERROR_3)) {
            return false;
        }
        eTQUrp(pBRechargeCart.getCart().getErrorInfo(), pBRechargeCart.getCart().getError());
        return true;
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public void o() {
        if (this.xnFvJEz == -1 || this.fdmP9GD.size() <= 0) {
            return;
        }
        int size = this.fdmP9GD.size();
        int i10 = this.xnFvJEz;
        if (size >= i10) {
            JL24N4 jl24n4 = (JL24N4) this.fdmP9GD.get(i10);
            if (jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_UPI || jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_DC || jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
                return;
            }
            jl24n4.aXYSYCVY(false);
            this.xINpNt2d.notifyItemChanged(this.xnFvJEz);
            this.xnFvJEz = -1;
        }
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onError(PBNetworkCustomError pBNetworkCustomError) {
        if (this.xINpNt2d == null) {
            return;
        }
        zPJpxWz();
        this.xINpNt2d.showProgressLoading(false);
        if (pBNetworkCustomError != null && !TextUtils.isEmpty(pBNetworkCustomError.getMessage()) && AddMoneyConstants.ADD_MONEY_SESSION_TIMEOUT_CODES.contains(pBNetworkCustomError.getMessage())) {
            this.xINpNt2d.onSessionTimeoutError(pBNetworkCustomError);
            return;
        }
        this.xINpNt2d.showError(pBNetworkCustomError);
        if (pBNetworkCustomError != null && !TextUtils.isEmpty(pBNetworkCustomError.getUrl()) && (pBNetworkCustomError.getUrl().contains("checkUserBalance") || pBNetworkCustomError.getUrl().contains("txnValidation"))) {
            this.xINpNt2d.notifyItemChanged(jAM6dcNA());
        }
        this.xINpNt2d.showLoader(false);
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
        if (this.xINpNt2d == null) {
            return;
        }
        zPJpxWz();
        if (pBNetworkDataModel instanceof KUMoJVd) {
            this.ca3iT = (KUMoJVd) pBNetworkDataModel;
            Ak77mr0Z.qLLw0g.eszJ2B0a().zDWsfFRp(this.ca3iT);
            rJCQt16();
            return;
        }
        if (pBNetworkDataModel instanceof FGC3qkj) {
            this.bBHqyf = ((FGC3qkj) pBNetworkDataModel).a();
            return;
        }
        if (pBNetworkDataModel instanceof PBPGTokenList) {
            eImdmIyv((PBPGTokenList) pBNetworkDataModel);
            return;
        }
        if (pBNetworkDataModel instanceof PBRechargePayment) {
            PBRechargePayment pBRechargePayment = (PBRechargePayment) pBNetworkDataModel;
            this.vo5p9AUA = pBRechargePayment.getMID();
            this.gmzPK = pBRechargePayment.getOrderId();
            this.zYD7SXW6 = pBRechargePayment.getmTxnToken();
            Ak77mr0Z.MY3jR mY3jR = Ak77mr0Z.qLLw0g;
            mY3jR.eszJ2B0a().eLbhX59K(pBRechargePayment);
            mY3jR.eszJ2B0a().dUI84(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
            return;
        }
        if (pBNetworkDataModel instanceof PBRechargeCart) {
            wtGiK9b((PBRechargeCart) pBNetworkDataModel);
            return;
        }
        if (pBNetworkDataModel instanceof NTSBUX) {
            NTSBUX ntsbux = (NTSBUX) pBNetworkDataModel;
            if (ntsbux.a() != null) {
                this.cOkM2 = ntsbux.a().a();
                if (this.vskcqLTQ == UEMbFFg.TO_PAYTM_BANK.b()) {
                    this.xINpNt2d.notifyItemChanged(jAM6dcNA());
                    return;
                }
                if (this.vskcqLTQ == UEMbFFg.TO_WALLET.b()) {
                    this.xINpNt2d.setAvailableBalanceOnHeader(this.cOkM2 + "");
                    return;
                }
                return;
            }
            return;
        }
        if (pBNetworkDataModel instanceof PxxW8Q1) {
            PxxW8Q1 pxxW8Q1 = (PxxW8Q1) pBNetworkDataModel;
            if (pxxW8Q1 == null || pxxW8Q1.a() == null || pxxW8Q1.a().c() == null) {
                return;
            }
            TYys0Y tYys0YC = pxxW8Q1.a().c();
            try {
                if (!TextUtils.isEmpty(tYys0YC.d())) {
                    this.lw3QOa = Double.parseDouble(tYys0YC.d());
                }
                if (!TextUtils.isEmpty(tYys0YC.c())) {
                    this.qLTwSRg = Double.parseDouble(tYys0YC.c());
                }
                if (!TextUtils.isEmpty(tYys0YC.a())) {
                    this.sRtu3PUY = Double.parseDouble(tYys0YC.a());
                }
                if (!TextUtils.isEmpty(tYys0YC.b())) {
                    this.ytgMq = Double.parseDouble(tYys0YC.b());
                }
                this.xINpNt2d.notifyItemChanged(jAM6dcNA());
                return;
            } catch (Exception e10) {
                e10.printStackTrace();
                return;
            }
        }
        if (pBNetworkDataModel instanceof CJPayMethodResponse) {
            CJPayMethodResponse cJPayMethodResponse = (CJPayMethodResponse) pBNetworkDataModel;
            this.xINpNt2d.setPayOptions(cJPayMethodResponse);
            rjljd6i();
            if (this.vskcqLTQ == UEMbFFg.TO_PAYTM_BANK.b()) {
                mK94T(this.xINpNt2d.getPaymentMethodOrderForPpb(), cJPayMethodResponse);
                return;
            } else {
                if (this.vskcqLTQ == UEMbFFg.TO_WALLET.b()) {
                    mK94T(this.xINpNt2d.getPaymentMethodOrderForWallet(), cJPayMethodResponse);
                    return;
                }
                return;
            }
        }
        if (!(pBNetworkDataModel instanceof XbZQF)) {
            if (!(pBNetworkDataModel instanceof WjPD3pJK)) {
                this.xINpNt2d.showLoader(false);
                return;
            } else {
                this.gzG2nSGx = (WjPD3pJK) pBNetworkDataModel;
                oyaOvpOs();
                return;
            }
        }
        XbZQF xbZQF = (XbZQF) pBNetworkDataModel;
        if (xbZQF == null || !xbZQF.c().equalsIgnoreCase("success")) {
            return;
        }
        Ak77mr0Z.MY3jR mY3jR2 = Ak77mr0Z.qLLw0g;
        if (Double.compare(mY3jR2.eszJ2B0a().yxejkub().doubleValue(), Double.MIN_VALUE) == 0) {
            mY3jR2.eszJ2B0a().aXYSYCVY(xbZQF.b());
            sMxPLer();
        }
        this.nhkrxQ = ((OQe6H) xbZQF.a().get(0)).getMEffectiveBalance() + "";
        if (this.vskcqLTQ == UEMbFFg.TO_PAYTM_BANK.b()) {
            this.xINpNt2d.setAvailableBalanceOnHeader(this.nhkrxQ);
        }
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public void oqgjooY(final int i10, final D04vrp d04vrp) {
        final JL24N4 jl24n4 = (JL24N4) this.fdmP9GD.get(i10);
        final AddMoneyCardView addMoneyCardViewRtsRj = d04vrp.rtsRj(jl24n4);
        addMoneyCardViewRtsRj.post(new Runnable() { // from class: com.paytmbank.walletnew.RB7yZ
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.c1pvtY(d04vrp, jl24n4, i10, addMoneyCardViewRtsRj);
            }
        });
    }

    public final void oyaOvpOs() {
        WjPD3pJK wjPD3pJK = this.gzG2nSGx;
        if (wjPD3pJK == null || wjPD3pJK.a() == null) {
            return;
        }
        if (!this.gzG2nSGx.a().b().booleanValue()) {
            rtsRj();
            int i10 = this.xnFvJEz;
            if (i10 < 0 || i10 >= this.fdmP9GD.size()) {
                return;
            }
            JL24N4 jl24n4 = (JL24N4) this.fdmP9GD.get(this.xnFvJEz);
            if (jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_UPI || jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_DC || jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
                this.xINpNt2d.sendValidationBroadcast(true, jl24n4.eLbhX59K().b());
                return;
            }
            return;
        }
        String strE = this.gzG2nSGx.a().e();
        if (this.gzG2nSGx.a().a() == null || this.gzG2nSGx.a().c() == null) {
            this.xINpNt2d.showErrorDialog(strE);
        } else {
            this.xINpNt2d.showCustomErrorDialog(strE, this.gzG2nSGx.a().a(), this.gzG2nSGx.a().c());
        }
        int i11 = this.xnFvJEz;
        if (i11 >= 0 && i11 < this.fdmP9GD.size()) {
            JL24N4 jl24n5 = (JL24N4) this.fdmP9GD.get(this.xnFvJEz);
            if (jl24n5.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_UPI || jl24n5.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_DC || jl24n5.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
                this.xINpNt2d.sendValidationBroadcast(false, jl24n5.eLbhX59K().b());
            }
        }
        this.xINpNt2d.showEditTextError(YjkkZ6uJ.WALLET_LIMIT_BREACH);
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public double q() {
        this.sRtu3PUY = 0.0d;
        double p2BCommission = CJRWalletUtility.INSTANCE.getP2BCommission(this.cOkM2, 0.0d, this.ytgMq);
        this.sRtu3PUY = p2BCommission;
        return p2BCommission;
    }

    public final void q1ORKN() {
        bsO5Vo();
        this.i2VlO.nyeBEo(this, "AddMoneySourcePresenter");
    }

    public final void rJCQt16() {
        KUMoJVd kUMoJVd = this.ca3iT;
        if (kUMoJVd == null || !"ISSUED".equals(kUMoJVd.c())) {
            return;
        }
        bsO5Vo();
        this.i2VlO.eTQUrp(this.ca3iT.a(), "AddMoneySourcePresenter", this);
    }

    public final void rjljd6i() {
        com.paytmbank.walletnew.utilitycommon.AAnYcst.rtsRj.eszJ2B0a().zDWsfFRp();
    }

    public final void rtsRj() {
        for (int i10 = 0; i10 < this.fdmP9GD.size(); i10++) {
            JL24N4 jl24n4 = (JL24N4) this.fdmP9GD.get(i10);
            if (i10 != this.xnFvJEz && jl24n4.zDWsfFRp() && jl24n4.eLbhX59K() != Ojk7cd.PAYMENT_ITEM_TYPE_UPI && jl24n4.eLbhX59K() != Ojk7cd.PAYMENT_ITEM_TYPE_DC && jl24n4.eLbhX59K() != Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
                jl24n4.aXYSYCVY(false);
                this.xINpNt2d.notifyItemChanged(i10);
            }
        }
        JL24N4 jl24n5 = (JL24N4) this.fdmP9GD.get(this.xnFvJEz);
        if (jl24n5.eLbhX59K() != Ojk7cd.PAYMENT_ITEM_TYPE_UPI && jl24n5.eLbhX59K() != Ojk7cd.PAYMENT_ITEM_TYPE_DC && jl24n5.eLbhX59K() != Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
            jl24n5.aXYSYCVY(!jl24n5.zDWsfFRp());
            this.xINpNt2d.notifyItemChanged(this.xnFvJEz);
        }
        if (this.xnFvJEz + 1 <= this.fdmP9GD.size() - 1) {
            this.xINpNt2d.scrollToItem(this.xnFvJEz + 1);
        } else {
            this.xINpNt2d.scrollToItem(this.xnFvJEz);
        }
        try {
            ((AddMoneySourceFragment) this.xINpNt2d).sendPaymentOptionGaEvent(((JL24N4) this.fdmP9GD.get(this.xnFvJEz)).eLbhX59K().b());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public void s() {
        this.gzG2nSGx = null;
    }

    public final void sMxPLer() {
        int i10 = 0;
        JL24N4 jl24n4 = null;
        while (i10 < this.fdmP9GD.size()) {
            jl24n4 = (JL24N4) this.fdmP9GD.get(i10);
            if (jl24n4.eLbhX59K() == Ojk7cd.FD) {
                break;
            } else {
                i10++;
            }
        }
        if (jl24n4 == null || !(jl24n4.eszJ2B0a() instanceof OQe6H)) {
            return;
        }
        ((OQe6H) jl24n4.eszJ2B0a()).b(Ak77mr0Z.qLLw0g.eszJ2B0a().yxejkub().doubleValue());
        this.xINpNt2d.notifyItemChanged(i10);
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void start() {
        uTIfLNK0();
        Ak77mr0Z.MY3jR mY3jR = Ak77mr0Z.qLLw0g;
        KUMoJVd kUMoJVdQ1ORKN = mY3jR.eszJ2B0a().q1ORKN();
        this.ca3iT = kUMoJVdQ1ORKN;
        if (kUMoJVdQ1ORKN == null) {
            b();
        } else if (mY3jR.eszJ2B0a().rtsRj() == null) {
            rJCQt16();
        } else {
            String strRtsRj = mY3jR.eszJ2B0a().rtsRj();
            this.nhkrxQ = strRtsRj;
            this.xINpNt2d.setAvailableBalanceOnHeader(strRtsRj);
        }
        if (!p497q7.AliKj1I.eszJ2B0a()) {
            q1ORKN();
        }
        mTWLV();
        if (this.vskcqLTQ != UEMbFFg.TO_PAYTM_BANK.b() || p497q7.AliKj1I.eszJ2B0a()) {
            return;
        }
        n84TFkA9();
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public String t() {
        return this.bBHqyf;
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public double u() {
        return this.ytgMq;
    }

    public final void uTIfLNK0() {
        bsO5Vo();
        this.i2VlO.rJCQt16(this.xINpNt2d.getMerchantId(), this.xINpNt2d.getSSOToken(), "AddMoneySourcePresenter", this);
    }

    public final void wtGiK9b(PBRechargeCart pBRechargeCart) {
        if (!pBRechargeCart.getCartStatus().getResult().equalsIgnoreCase("SUCCESS") || nyeBEo(pBRechargeCart) || this.xINpNt2d.containsError(pBRechargeCart)) {
            this.xINpNt2d.resetAndFinishPromoDialog();
        } else {
            this.xINpNt2d.checkPromoStatus(pBRechargeCart.getCart());
        }
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public void yxejkub(int i10) {
        if (this.zigsCJW > 0) {
            this.xINpNt2d.showToast(YjkkZ6uJ.PLEASE_WAIT);
            return;
        }
        int i11 = 0;
        JL24N4 jl24n4 = null;
        for (int i12 = 0; i12 < this.fdmP9GD.size(); i12++) {
            jl24n4 = (JL24N4) this.fdmP9GD.get(i12);
            if (jl24n4.eLbhX59K().b() == i10) {
                i11 = i12;
                break;
            }
        }
        this.xnFvJEz = i11;
        rtsRj();
        this.xINpNt2d.sendValidationBroadcast(true, jl24n4.eLbhX59K().b());
    }

    public final void zPJpxWz() {
        int i10 = this.zigsCJW - 1;
        this.zigsCJW = i10;
        if (i10 <= 0) {
            this.xINpNt2d.showLoader(false);
            this.zigsCJW = 0;
        }
    }

    @Override // com.paytmbank.walletnew.VvllXs
    public boolean validateOnProceed() {
        if (this.zigsCJW > 0) {
            this.xINpNt2d.showToast(YjkkZ6uJ.PLEASE_WAIT);
            return false;
        }
        JL24N4 jl24n4 = (JL24N4) this.fdmP9GD.get(this.xnFvJEz);
        String userAmount = this.xINpNt2d.getUserAmount();
        Ojk7cd ojk7cdELbhX59K = jl24n4.eLbhX59K();
        Ojk7cd ojk7cd = Ojk7cd.OTHER_BANKS;
        if (ojk7cdELbhX59K != ojk7cd) {
            if (TextUtils.isEmpty(userAmount) || userAmount.trim().equals("0")) {
                this.xINpNt2d.showEditTextError(YjkkZ6uJ.AMOUNTNULL);
                if (jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_UPI || jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_DC || jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
                    this.xINpNt2d.sendValidationBroadcast(false, jl24n4.eLbhX59K().b());
                }
                return false;
            }
            try {
                this.xINpNt2d.getAmountInDouble();
            } catch (NumberFormatException unused) {
                this.xINpNt2d.showEditTextError(YjkkZ6uJ.VALID_AMOUNT);
                if (jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_UPI || jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_DC || jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
                    this.xINpNt2d.sendValidationBroadcast(false, jl24n4.eLbhX59K().b());
                }
                return false;
            }
        }
        if (!this.xINpNt2d.isNetworkAvailable()) {
            this.xINpNt2d.showNoNetworkError();
            if (jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_UPI || jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_DC || jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
                this.xINpNt2d.sendValidationBroadcast(false, jl24n4.eLbhX59K().b());
            }
            return false;
        }
        Ojk7cd ojk7cdELbhX59K2 = jl24n4.eLbhX59K();
        Ojk7cd ojk7cd2 = Ojk7cd.DEBIT_CARD;
        String str = lOwuPvixBgDWa.hdpNIpheBa;
        if (ojk7cdELbhX59K2 == ojk7cd2) {
            try {
                double d10 = Double.parseDouble(userAmount);
                double debitCardLimit = this.xINpNt2d.getDebitCardLimit();
                if (Double.compare(d10, debitCardLimit) > 0) {
                    this.xINpNt2d.showEditTextError(str, debitCardLimit + str, jl24n4);
                    return false;
                }
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
                this.xINpNt2d.showEditTextError(YjkkZ6uJ.INVALID_AMOUNT);
                return false;
            }
        } else if (jl24n4.eLbhX59K() == ojk7cd) {
            if (this.ca3iT == null) {
                b();
                return false;
            }
        } else {
            if (jl24n4.eLbhX59K() == Ojk7cd.WALLET) {
                try {
                    double d11 = Double.parseDouble(userAmount);
                    if (Double.compare(d11, this.qLTwSRg) > 0) {
                        this.xINpNt2d.showEditTextError(this.qLTwSRg + str, str, jl24n4);
                        return false;
                    }
                    if (Double.compare(d11, this.lw3QOa) >= 0 && Double.compare(d11, this.qLTwSRg) <= 0) {
                        if (Double.compare(0.0d, f4bPf()) == 0) {
                            this.xINpNt2d.showEditTextError(YjkkZ6uJ.INSUFFICIENT_BALANCE);
                            return false;
                        }
                        if (Double.compare(d11, f4bPf()) > 0) {
                            this.xINpNt2d.showEditTextError(YjkkZ6uJ.INSUFFICIENT_BALANCE);
                            return false;
                        }
                    }
                    this.xINpNt2d.showEditTextError(this.lw3QOa + str, this.qLTwSRg + str, jl24n4);
                    return false;
                } catch (NumberFormatException e11) {
                    e11.printStackTrace();
                    this.xINpNt2d.showEditTextError(YjkkZ6uJ.INVALID_AMOUNT);
                    return false;
                }
            }
            if (jl24n4.eLbhX59K() == Ojk7cd.BHIM_UPI) {
                try {
                    double d12 = Double.parseDouble(userAmount);
                    if (Double.compare(d12, this.xINpNt2d.getBhimMaxAmount()) > 0) {
                        this.xINpNt2d.showEditTextError(str, this.xINpNt2d.getBhimMaxAmount() + str, jl24n4);
                        return false;
                    }
                    if (Double.compare(d12, this.xINpNt2d.getBhimMinAmount()) < 0 || Double.compare(d12, this.xINpNt2d.getBhimMaxAmount()) > 0) {
                        this.xINpNt2d.showEditTextError(this.xINpNt2d.getBhimMinAmount() + str, this.xINpNt2d.getBhimMaxAmount() + str, jl24n4);
                        return false;
                    }
                } catch (NumberFormatException e12) {
                    e12.printStackTrace();
                    this.xINpNt2d.showEditTextError(YjkkZ6uJ.INVALID_AMOUNT);
                    return false;
                }
            } else {
                if (jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_UPI) {
                    try {
                        double d13 = Double.parseDouble(userAmount);
                        if (Double.compare(d13, this.xINpNt2d.getBhimMaxAmount()) > 0) {
                            this.xINpNt2d.showEditTextError(str, this.xINpNt2d.getBhimMaxAmount() + str, jl24n4);
                            this.xINpNt2d.sendValidationBroadcast(false, jl24n4.eLbhX59K().b());
                            return false;
                        }
                        if (Double.compare(d13, this.xINpNt2d.getBhimMinAmount()) >= 0 && Double.compare(d13, this.xINpNt2d.getBhimMaxAmount()) <= 0) {
                            this.xINpNt2d.sendValidationBroadcast(true, jl24n4.eLbhX59K().b());
                        }
                        this.xINpNt2d.showEditTextError(this.xINpNt2d.getBhimMinAmount() + str, this.xINpNt2d.getBhimMaxAmount() + str, jl24n4);
                        this.xINpNt2d.sendValidationBroadcast(false, jl24n4.eLbhX59K().b());
                        return false;
                    } catch (NumberFormatException e13) {
                        e13.printStackTrace();
                        this.xINpNt2d.showEditTextError(YjkkZ6uJ.INVALID_AMOUNT);
                        this.xINpNt2d.sendValidationBroadcast(false, jl24n4.eLbhX59K().b());
                        return false;
                    }
                }
                if (jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_DC) {
                    try {
                        double d14 = Double.parseDouble(userAmount);
                        double debitCardLimit2 = this.xINpNt2d.getDebitCardLimit();
                        if (Double.compare(d14, debitCardLimit2) > 0) {
                            this.xINpNt2d.showEditTextError(str, debitCardLimit2 + str, jl24n4);
                            this.xINpNt2d.sendValidationBroadcast(false, jl24n4.eLbhX59K().b());
                            return false;
                        }
                        this.xINpNt2d.sendValidationBroadcast(true, jl24n4.eLbhX59K().b());
                    } catch (NumberFormatException e14) {
                        e14.printStackTrace();
                        this.xINpNt2d.showEditTextError(YjkkZ6uJ.INVALID_AMOUNT);
                        this.xINpNt2d.sendValidationBroadcast(false, jl24n4.eLbhX59K().b());
                        return false;
                    }
                } else if (jl24n4.eLbhX59K() == Ojk7cd.PAYMENT_ITEM_TYPE_CC) {
                    this.xINpNt2d.sendValidationBroadcast(true, jl24n4.eLbhX59K().b());
                }
            }
        }
        return true;
    }
}
