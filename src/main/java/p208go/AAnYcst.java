package p208go;

import Hj.AXWzg4r;
import Ij.UpiMultiPspAvailabilityModel;
import Lj.UpiPluginSetDefaultBankDataModel;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiSinglePspBankAccount;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import p539rk.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class AAnYcst implements p177fo.RFQ3AA8 {
    public final p177fo.LNd998w aXYSYCVY;
    public UpiSinglePspBankAccount dUI84;
    public final p630uk.AAnYcst eLbhX59K;
    public final Ak.MY3jR ivfTYNl;
    public ho.LNd998w.MY3jR oZ7qYn;
    public ArrayList osx7Pl0E;
    public final W7Cnq5 rjljd6i;
    public final HicDZW zDWsfFRp;
    public final String zPJpxWz;
    public final String eszJ2B0a = "MoneyTransferLinkedAccountPresenter";
    public final List qLLw0g = new ArrayList();

    /* JADX INFO: renamed from: go.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1385AAnYcst implements JQAVH {
        public C1385AAnYcst() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            UpiSinglePspBankAccount primaryInstrument;
            AAnYcst.this.aXYSYCVY.xKNXp(false, "");
            if (sFMiYa instanceof UpiMultiPspProfileResponse) {
                UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
                if (upiMultiPspProfileResponse.getStatus().equalsIgnoreCase("SUCCESS") && "0".equalsIgnoreCase(upiMultiPspProfileResponse.getRespCode())) {
                    if (upiMultiPspProfileResponse.getUpiRespDetails() != null && upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail() != null && (primaryInstrument = upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail().getPrimaryInstrument()) != null) {
                        AAnYcst.this.aXYSYCVY.cVvgdo(primaryInstrument.getPspLinkedAccount().getVpa());
                        AAnYcst.this.aXYSYCVY.jG3Kcwxd(primaryInstrument.getPspLinkedAccount().getVpa());
                    }
                    if (upiMultiPspProfileResponse.getStatus().equalsIgnoreCase("SUCCESS") && "0".equalsIgnoreCase(upiMultiPspProfileResponse.getRespCode())) {
                        UpiSinglePspBankAccount primaryInstrument2 = upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail().getPrimaryInstrument();
                        if (primaryInstrument2 != null) {
                            AAnYcst.this.aXYSYCVY.cVvgdo(primaryInstrument2.getPspLinkedAccount().getVpa());
                            AAnYcst.this.aXYSYCVY.jG3Kcwxd(primaryInstrument2.getPspLinkedAccount().getVpa());
                        }
                        if (upiMultiPspProfileResponse.getUpiRespDetails() == null || upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail().getBankAccountList() == null) {
                            return;
                        }
                        AAnYcst.this.osx7Pl0E = (ArrayList) upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail().getBankAccountList();
                        AAnYcst.this.aXYSYCVY.iAc5tE(AAnYcst.this.osx7Pl0E);
                    }
                }
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (AAnYcst.this.aXYSYCVY == null) {
                return;
            }
            AAnYcst.this.aXYSYCVY.xKNXp(false, "");
            if ("514".equalsIgnoreCase(n1vNRFSd.getmErrorCode())) {
                return;
            }
            AAnYcst.this.aXYSYCVY.eszJ2B0a(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements GU39Hcg.MY3jR {
        public final /* synthetic */ AXWzg4r.AAnYcst aXYSYCVY;
        public final /* synthetic */ UpiSinglePspBankAccount eszJ2B0a;

        public LNd998w(UpiSinglePspBankAccount upiSinglePspBankAccount, AXWzg4r.AAnYcst aAnYcst) {
            this.eszJ2B0a = upiSinglePspBankAccount;
            this.aXYSYCVY = aAnYcst;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (AAnYcst.this.aXYSYCVY == null) {
                return;
            }
            if (!(sFMiYa instanceof UpiPluginSetDefaultBankDataModel)) {
                AAnYcst.this.aXYSYCVY.zgyCN88q();
                return;
            }
            UpiPluginSetDefaultBankDataModel upiPluginSetDefaultBankDataModel = (UpiPluginSetDefaultBankDataModel) sFMiYa;
            if ((upiPluginSetDefaultBankDataModel.getStatus() == "SUCCESS" && "0" == upiPluginSetDefaultBankDataModel.getRespCode()) || (upiPluginSetDefaultBankDataModel.getStatus() == "FAILURE" && "INT-1345" == upiPluginSetDefaultBankDataModel.getRespCode())) {
                AAnYcst.this.aXYSYCVY.yeAakhkZ(this.eszJ2B0a, this.aXYSYCVY);
            } else {
                AAnYcst.this.aXYSYCVY.zgyCN88q();
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (AAnYcst.this.aXYSYCVY == null) {
                return;
            }
            AAnYcst.this.aXYSYCVY.zgyCN88q();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements GU39Hcg.MY3jR {
        public MY3jR() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            AAnYcst.this.aXYSYCVY.xKNXp(false, "");
            if (sFMiYa instanceof UpiMultiPspProfileResponse) {
                UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
                if (upiMultiPspProfileResponse.getStatus().equalsIgnoreCase("SUCCESS") && "0".equalsIgnoreCase(upiMultiPspProfileResponse.getRespCode())) {
                    UpiSinglePspBankAccount primaryInstrument = upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail().getPrimaryInstrument();
                    if (primaryInstrument != null) {
                        AAnYcst.this.aXYSYCVY.cVvgdo(primaryInstrument.getPspLinkedAccount().getVpa());
                    }
                    if (upiMultiPspProfileResponse.getUpiRespDetails() == null || upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail().getBankAccountList() == null) {
                        return;
                    }
                    AAnYcst.this.osx7Pl0E = (ArrayList) upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail().getBankAccountList();
                    AAnYcst.this.aXYSYCVY.iAc5tE(AAnYcst.this.osx7Pl0E);
                }
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (AAnYcst.this.aXYSYCVY == null) {
                return;
            }
            AAnYcst.this.aXYSYCVY.xKNXp(false, "");
            AAnYcst.this.aXYSYCVY.eszJ2B0a(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements JQAVH {
        public N1vNRFSd() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            AAnYcst.this.aXYSYCVY.xKNXp(false, "");
            UpiMultiPspAvailabilityModel upiMultiPspAvailabilityModel = (UpiMultiPspAvailabilityModel) sFMiYa;
            if (upiMultiPspAvailabilityModel == null || upiMultiPspAvailabilityModel.getResponse() == null) {
                return;
            }
            if (upiMultiPspAvailabilityModel.getResponse().isUpiUser()) {
                AAnYcst.this.jdF33N();
            } else {
                AAnYcst.this.aXYSYCVY.hPPIn();
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (AAnYcst.this.aXYSYCVY == null) {
                return;
            }
            AAnYcst.this.aXYSYCVY.xKNXp(false, "");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements GU39Hcg.MY3jR {
        public final /* synthetic */ int eszJ2B0a;

        public RFQ3AA8(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (AAnYcst.this.aXYSYCVY == null) {
                return;
            }
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                AAnYcst.this.aXYSYCVY.jdF33N(null, null);
                return;
            }
            UpiPluginSetDefaultBankDataModel upiPluginSetDefaultBankDataModel = (UpiPluginSetDefaultBankDataModel) sFMiYa;
            if (upiPluginSetDefaultBankDataModel.getStatus() == "SUCCESS" && "0" == upiPluginSetDefaultBankDataModel.getRespCode()) {
                AAnYcst.this.aXYSYCVY.p7HVIC(this.eszJ2B0a);
            } else {
                AAnYcst.this.aXYSYCVY.jdF33N(null, upiPluginSetDefaultBankDataModel.getRespMessage());
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (AAnYcst.this.aXYSYCVY == null) {
                return;
            }
            AAnYcst.this.aXYSYCVY.jdF33N(n1vNRFSd, null);
        }
    }

    public AAnYcst(p177fo.LNd998w lNd998w, p630uk.AAnYcst aAnYcst, HicDZW hicDZW, Ak.MY3jR mY3jR, W7Cnq5 w7Cnq5) {
        this.aXYSYCVY = lNd998w;
        this.zPJpxWz = lNd998w.getClass().getSimpleName();
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = hicDZW;
        this.ivfTYNl = mY3jR;
        this.rjljd6i = w7Cnq5;
        lNd998w.setPresenter(this);
    }

    @Override // p177fo.RFQ3AA8
    public void bsO5Vo(int i10) {
        this.aXYSYCVY.lw3QOa((UpiSinglePspBankAccount) this.osx7Pl0E.get(i10));
    }

    @Override // p177fo.RFQ3AA8
    public void c1pvtY(int i10, ho.LNd998w.MY3jR mY3jR) {
        UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) this.osx7Pl0E.get(i10);
        mY3jR.setBankName(upiSinglePspBankAccount.getName());
        mY3jR.nyeBEo(upiSinglePspBankAccount.getMaskedAccountNumber(), upiSinglePspBankAccount.getAccountType());
        mY3jR.jdF33N(upiSinglePspBankAccount.getLogoUrl());
        mY3jR.c1pvtY(i10, !upiSinglePspBankAccount.getPspLinkedAccount().isMpinSet());
        mY3jR.mK94T(i10);
        mY3jR.eImdmIyv(i10);
        mY3jR.eTQUrp(i10);
        if (this.dUI84 != null) {
            if (upiSinglePspBankAccount.getDerivedAccRefId() != null) {
                mY3jR.wtGiK9b(upiSinglePspBankAccount.getDerivedAccRefId().equalsIgnoreCase(this.dUI84.getDerivedAccRefId()));
            } else {
                mY3jR.wtGiK9b(false);
            }
        }
        ArrayList arrayList = this.osx7Pl0E;
        if (arrayList == null || arrayList.size() != 1) {
            return;
        }
        mY3jR.z3luKc(false);
    }

    @Override // p177fo.RFQ3AA8
    public void eLbhX59K(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR) {
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        p177fo.LNd998w lNd998w = this.aXYSYCVY;
        if (lNd998w == null || (upiSinglePspBankAccount = this.dUI84) == null) {
            return;
        }
        lNd998w.dUI84(c1889MY3jR, upiSinglePspBankAccount.getPspLinkedAccount().getVpa());
    }

    @Override // p177fo.RFQ3AA8
    public void gA0EO() {
        this.aXYSYCVY.xKNXp(true, "");
        this.eLbhX59K.uYRSwDm(new N1vNRFSd(), "MoneyTransferLinkedAccountPresenter", this.zPJpxWz);
    }

    public void hOK23P5(UpiSinglePspBankAccount upiSinglePspBankAccount, int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(upiSinglePspBankAccount);
        new ItX6BnZf.MY3jR(null, this.dUI84.getPspLinkedAccount().getVpa()).dUI84(arrayList).oZ7qYn(0).eszJ2B0a();
        this.aXYSYCVY.myMyVU();
        this.zDWsfFRp.eszJ2B0a(new ArrayList(), new RFQ3AA8(i10), "MoneyTransferLinkedAccountPresenter", this.zPJpxWz);
    }

    @Override // p177fo.RFQ3AA8
    public int ivfTYNl() {
        ArrayList arrayList = this.osx7Pl0E;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // p177fo.RFQ3AA8
    public void jdF33N() {
        if (this.aXYSYCVY.vY04b()) {
            this.zDWsfFRp.rJCQt16(new MY3jR(), "MoneyTransferLinkedAccountPresenter");
        } else {
            this.aXYSYCVY.xKNXp(true, "");
            Vj.MY3jR.zDWsfFRp(null, null).oZ7qYn(new C1385AAnYcst(), "MoneyTransferLinkedAccountPresenter", this.zPJpxWz);
        }
    }

    @Override // p177fo.RFQ3AA8
    public void myMyVU(String str, String str2, String str3) {
        ho.LNd998w.MY3jR mY3jR = this.oZ7qYn;
        if (mY3jR != null) {
            mY3jR.fk0tr(str, str2);
            this.oZ7qYn = null;
        }
    }

    @Override // p177fo.RFQ3AA8
    public void n84TFkA9(int i10, ho.LNd998w.MY3jR mY3jR) {
        UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) this.osx7Pl0E.get(i10);
        if (upiSinglePspBankAccount == null || upiSinglePspBankAccount.getPspLinkedAccount().isMpinSet()) {
            rtsRj(upiSinglePspBankAccount);
            this.oZ7qYn = mY3jR;
        } else {
            this.aXYSYCVY.pdXyh7Bq(upiSinglePspBankAccount);
            this.oZ7qYn = mY3jR;
        }
    }

    @Override // p177fo.RFQ3AA8
    public void onItemClicked(int i10) {
        this.aXYSYCVY.ueK9oLv((UpiSinglePspBankAccount) this.osx7Pl0E.get(i10));
    }

    @Override // p177fo.RFQ3AA8
    public void oyaOvpOs(int i10) {
        ArrayList arrayList = this.osx7Pl0E;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) this.osx7Pl0E.get(i10);
        yiLiUsMh(upiSinglePspBankAccount, AXWzg4r.AAnYcst.DEBIT);
        yiLiUsMh(upiSinglePspBankAccount, AXWzg4r.AAnYcst.CREDIT);
    }

    @Override // p177fo.RFQ3AA8
    public void rtsRj(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        this.aXYSYCVY.rtsRj(upiSinglePspBankAccount);
    }

    @Override // p177fo.RFQ3AA8
    public void sMxPLer(int i10) {
        ArrayList arrayList = this.osx7Pl0E;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        hOK23P5((UpiSinglePspBankAccount) this.osx7Pl0E.get(i10), i10);
    }

    @Override // p177fo.RFQ3AA8
    public void wtGiK9b(int i10) {
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.dUI84;
        if (upiSinglePspBankAccount == null || upiSinglePspBankAccount.getPspLinkedAccount().getVpa() == null) {
            return;
        }
        this.aXYSYCVY.dUI84((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) this.qLLw0g.get(i10), this.dUI84.getPspLinkedAccount().getVpa());
    }

    public void yiLiUsMh(UpiSinglePspBankAccount upiSinglePspBankAccount, AXWzg4r.AAnYcst aAnYcst) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(upiSinglePspBankAccount);
        UpiSinglePspBankAccount upiSinglePspBankAccount2 = this.dUI84;
        new ItX6BnZf.MY3jR(null, upiSinglePspBankAccount2 != null ? upiSinglePspBankAccount2.getPspLinkedAccount().getVpa() : "").dUI84(arrayList).eszJ2B0a();
        this.aXYSYCVY.j7Fl83();
        this.zDWsfFRp.aXYSYCVY(new ArrayList(), new LNd998w(upiSinglePspBankAccount, aAnYcst), "MoneyTransferLinkedAccountPresenter", this.zPJpxWz);
    }

    @Override // p177fo.RFQ3AA8
    public void z3luKc() {
        this.aXYSYCVY.dNE3s();
    }
}
