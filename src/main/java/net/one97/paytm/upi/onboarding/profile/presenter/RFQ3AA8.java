package net.one97.paytm.upi.onboarding.profile.presenter;

import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiVpaDetails;
import java.util.ArrayList;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.UpiPluginAvailabilityModel;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.repository.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class RFQ3AA8 implements Zn.RFQ3AA8 {
    public final HicDZW aXYSYCVY;
    public int dUI84;
    public final p630uk.AAnYcst eLbhX59K;
    public final String eszJ2B0a = "UpiProfilePresenter";
    public Zn.LNd998w ivfTYNl;
    public final String oZ7qYn;
    public UpiProfileDetail osx7Pl0E;
    public final net.one97.paytm.pluginupi.common.repository.N1vNRFSd zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements JQAVH {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (RFQ3AA8.this.ivfTYNl == null) {
                return;
            }
            if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                RFQ3AA8.this.ivfTYNl.eszJ2B0a(null);
                return;
            }
            UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
            if (!upiMultiPspProfileResponse.getStatus().equalsIgnoreCase("SUCCESS") || !"0".equalsIgnoreCase(upiMultiPspProfileResponse.getRespCode())) {
                RFQ3AA8.this.ivfTYNl.eszJ2B0a(null);
                return;
            }
            RFQ3AA8.this.osx7Pl0E = upiMultiPspProfileResponse.getUpiRespDetails().getUpiProfileDetail();
            if (RFQ3AA8.this.osx7Pl0E.getUpiVpaDetails() != null) {
                RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                rfq3aa8.dUI84 = rfq3aa8.osx7Pl0E.getUpiVpaDetails().size();
            }
            RFQ3AA8.this.ivfTYNl.vdTItb1(RFQ3AA8.this.osx7Pl0E);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (RFQ3AA8.this.ivfTYNl == null) {
                return;
            }
            RFQ3AA8.this.ivfTYNl.eszJ2B0a(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements JQAVH {
        public MY3jR() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (RFQ3AA8.this.ivfTYNl == null) {
                return;
            }
            if (!(sFMiYa instanceof UpiPluginAvailabilityModel)) {
                RFQ3AA8.this.ivfTYNl.rJZoEBN();
                return;
            }
            UpiPluginAvailabilityModel upiPluginAvailabilityModel = (UpiPluginAvailabilityModel) sFMiYa;
            if (upiPluginAvailabilityModel.getResponse() != null) {
                if (upiPluginAvailabilityModel.getResponse().getIsUpiUser()) {
                    RFQ3AA8.this.zPJpxWz(false);
                } else {
                    RFQ3AA8.this.ivfTYNl.rJZoEBN();
                }
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (RFQ3AA8.this.ivfTYNl == null) {
                return;
            }
            RFQ3AA8.this.ivfTYNl.eszJ2B0a(n1vNRFSd);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.presenter.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C2051RFQ3AA8 implements GU39Hcg.MY3jR {
        public C2051RFQ3AA8() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (RFQ3AA8.this.ivfTYNl == null) {
                return;
            }
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                RFQ3AA8.this.ivfTYNl.nyeBEo("");
                return;
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
            if (aAnYcst.isSuccess() && "0".equals(aAnYcst.getResponse())) {
                RFQ3AA8.this.ivfTYNl.uTIfLNK0();
            } else {
                RFQ3AA8.this.ivfTYNl.nyeBEo(aAnYcst.getMessage());
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (RFQ3AA8.this.ivfTYNl == null) {
                return;
            }
            RFQ3AA8.this.ivfTYNl.nyeBEo("");
        }
    }

    public RFQ3AA8(HicDZW hicDZW, p630uk.AAnYcst aAnYcst, net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd, Zn.LNd998w lNd998w) {
        this.aXYSYCVY = hicDZW;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = n1vNRFSd;
        this.ivfTYNl = lNd998w;
        this.oZ7qYn = lNd998w.getClass().getSimpleName();
        this.ivfTYNl.setPresenter(this);
    }

    private void yiLiUsMh() {
        this.ivfTYNl.showLoading();
        this.zDWsfFRp.uTIfLNK0(new MY3jR(), "UpiProfilePresenter", this.oZ7qYn);
    }

    @Override // Zn.RFQ3AA8
    public void aXYSYCVY(boolean z10) {
        this.ivfTYNl.q1ORKN();
        this.aXYSYCVY.uTIfLNK0(new C2051RFQ3AA8(), "UpiProfilePresenter", this.oZ7qYn, z10);
    }

    @Override // p775zj.MY3jR
    public void destroy() {
        this.ivfTYNl = null;
        this.aXYSYCVY.osx7Pl0E("UpiProfilePresenter");
    }

    @Override // Zn.RFQ3AA8
    public void eLbhX59K(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR) {
        UpiProfileDetail upiProfileDetail;
        ArrayList<UpiVpaDetails> upiVpaDetails;
        if (this.ivfTYNl == null || (upiProfileDetail = this.osx7Pl0E) == null || (upiVpaDetails = upiProfileDetail.getUpiVpaDetails()) == null) {
            return;
        }
        this.ivfTYNl.dUI84(c1889MY3jR, upiVpaDetails.get(0).getName());
    }

    @Override // p775zj.MY3jR
    public void start() {
        yiLiUsMh();
    }

    @Override // Zn.RFQ3AA8
    public void zDWsfFRp(int i10) {
        if (this.dUI84 >= i10) {
            this.ivfTYNl.yiLiUsMh(i10);
        } else {
            this.ivfTYNl.eImdmIyv();
        }
    }

    @Override // Zn.RFQ3AA8
    public void zPJpxWz(boolean z10) {
        if (z10) {
            this.ivfTYNl.showLoading();
        }
        Vj.MY3jR.zDWsfFRp(null, null).oZ7qYn(new AAnYcst(), "UpiProfilePresenter", this.oZ7qYn);
    }
}
