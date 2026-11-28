package p208go;

import Mj.UpiMultiPspProfileResponse;
import Mj.UpiSinglePspBankAccount;
import Mj.UpiVpaDetails;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class MY3jR implements p177fo.MY3jR {
    public final p630uk.AAnYcst aXYSYCVY;
    public final N1vNRFSd eLbhX59K;
    public final HicDZW eszJ2B0a;
    public p177fo.AAnYcst ivfTYNl;
    public boolean rjljd6i;
    public final String zPJpxWz;
    public final String zDWsfFRp = "UpiLandingPagePresenter";
    public List osx7Pl0E = new ArrayList();
    public List dUI84 = new ArrayList();
    public int oZ7qYn = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements GU39Hcg.MY3jR {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (MY3jR.this.ivfTYNl == null) {
                return;
            }
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                MY3jR.this.ivfTYNl.rmtav5sj("", null);
                return;
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
            if (!aAnYcst.isSuccess() || !"0".equals(aAnYcst.getResponse())) {
                MY3jR.this.ivfTYNl.rmtav5sj(aAnYcst.getMessage(), aAnYcst.getResponse());
            } else {
                MY3jR.this.ivfTYNl.uTIfLNK0();
                MY3jR.this.gOqrBax();
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (MY3jR.this.ivfTYNl == null) {
                return;
            }
            MY3jR.this.ivfTYNl.rmtav5sj("", n1vNRFSd.getmErrorCode());
        }
    }

    /* JADX INFO: renamed from: go.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1386MY3jR implements JQAVH {
        public C1386MY3jR() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (MY3jR.this.ivfTYNl == null) {
                return;
            }
            if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                MY3jR.this.ivfTYNl.eszJ2B0a(null);
                return;
            }
            UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
            if (!upiMultiPspProfileResponse.getStatus().equalsIgnoreCase("SUCCESS") || !"0".equalsIgnoreCase(upiMultiPspProfileResponse.getRespCode()) || upiMultiPspProfileResponse.getUpiRespDetails() == null || upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail() == null) {
                MY3jR.this.ivfTYNl.eszJ2B0a(null);
                return;
            }
            for (UpiVpaDetails upiVpaDetails : upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail().getUpiVpaDetails()) {
                UpiSinglePspBankAccount singlePspInstrumentByAccRefId = upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail().getSinglePspInstrumentByAccRefId(upiVpaDetails.getDefaultAccRefId());
                singlePspInstrumentByAccRefId.setQrData(upiVpaDetails.getQrData());
                MY3jR.this.osx7Pl0E.add(singlePspInstrumentByAccRefId);
            }
            MY3jR.this.dUI84 = upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail().getSinglePspInstrumentList();
            MY3jR.this.ivfTYNl.o2Yc6s8(MY3jR.this.osx7Pl0E, MY3jR.this.dUI84);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (MY3jR.this.ivfTYNl == null) {
                return;
            }
            MY3jR.this.ivfTYNl.eszJ2B0a(n1vNRFSd);
        }
    }

    public MY3jR(HicDZW hicDZW, p630uk.AAnYcst aAnYcst, N1vNRFSd n1vNRFSd, p177fo.AAnYcst aAnYcst2, boolean z10) {
        this.eszJ2B0a = hicDZW;
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = n1vNRFSd;
        this.ivfTYNl = aAnYcst2;
        this.rjljd6i = z10;
        this.zPJpxWz = aAnYcst2.getClass().getSimpleName();
        this.ivfTYNl.setPresenter(this);
    }

    @Override // p177fo.MY3jR
    public void aXYSYCVY(boolean z10) {
        this.ivfTYNl.q1ORKN();
        this.eszJ2B0a.uTIfLNK0(new AAnYcst(), "UpiLandingPagePresenter", this.zPJpxWz, z10);
    }

    @Override // p177fo.MY3jR
    public void eLbhX59K(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR) {
        p177fo.AAnYcst aAnYcst = this.ivfTYNl;
        if (aAnYcst == null || this.oZ7qYn <= 0) {
            return;
        }
        aAnYcst.dUI84(c1889MY3jR, ((UpiSinglePspBankAccount) this.osx7Pl0E.get(0)).getPspLinkedAccount().getVpa());
    }

    public final void gOqrBax() {
        this.eLbhX59K.uTIfLNK0(new RFQ3AA8(), "", "");
    }

    @Override // p775zj.MY3jR
    public void start() {
        this.ivfTYNl.showLoading();
        if (this.rjljd6i) {
            return;
        }
        Vj.MY3jR.zDWsfFRp(null, null).oZ7qYn(new C1386MY3jR(), "UpiLandingPagePresenter", this.zPJpxWz);
    }

    @Override // p177fo.MY3jR
    public void uYRSwDm(boolean z10) {
        this.rjljd6i = z10;
    }

    @Override // p177fo.MY3jR
    public void zDWsfFRp(int i10) {
        if (this.oZ7qYn >= i10) {
            this.ivfTYNl.yiLiUsMh(i10);
        } else {
            this.ivfTYNl.eImdmIyv();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements JQAVH {
        public RFQ3AA8() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        }
    }
}
