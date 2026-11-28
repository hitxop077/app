package net.one97.paytm.upi.onboarding.profile.presenter;

import Mj.UpiSinglePspBankAccount;
import Zn.GU39Hcg;
import Zn.W7Cnq5;
import net.one97.paytm.pluginupi.common.repository.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class LNd998w implements W7Cnq5 {
    public GU39Hcg aXYSYCVY;
    public final UpiSinglePspBankAccount eLbhX59K;
    public final HicDZW eszJ2B0a;

    public LNd998w(HicDZW hicDZW, GU39Hcg gU39Hcg, UpiSinglePspBankAccount upiSinglePspBankAccount) {
        this.eszJ2B0a = hicDZW;
        this.aXYSYCVY = gU39Hcg;
        this.eLbhX59K = upiSinglePspBankAccount;
        gU39Hcg.setPresenter(this);
    }

    @Override // Zn.W7Cnq5
    public UpiSinglePspBankAccount d3penA() {
        return this.eLbhX59K;
    }

    @Override // p775zj.MY3jR
    public void start() {
        String vpa = this.eLbhX59K.getPspLinkedAccount().getVpa();
        GU39Hcg gU39Hcg = this.aXYSYCVY;
        boolean zBooleanValue = this.eLbhX59K.isPrimary().booleanValue();
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.eLbhX59K;
        gU39Hcg.fRUMnd(vpa, zBooleanValue, upiSinglePspBankAccount, upiSinglePspBankAccount.getQrData());
    }

    @Override // Zn.W7Cnq5
    public void yxejkub() {
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.eLbhX59K;
        if (upiSinglePspBankAccount == null || upiSinglePspBankAccount == null) {
            this.aXYSYCVY.mam7B();
        } else {
            this.aXYSYCVY.iAHTCl();
        }
    }
}
