package Ye;

import Be.AAnYcst;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.repository.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MY3jR implements Be.MY3jR {
    public HicDZW aXYSYCVY;
    public String eLbhX59K;
    public AAnYcst eszJ2B0a;

    /* JADX INFO: renamed from: Ye.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0245MY3jR implements GU39Hcg.MY3jR {
        public C0245MY3jR() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (MY3jR.this.eszJ2B0a == null) {
                return;
            }
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                MY3jR.this.eszJ2B0a.nyeBEo("");
                return;
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
            if (aAnYcst.isSuccess() && "0".equals(aAnYcst.getResponse())) {
                MY3jR.this.eszJ2B0a.uTIfLNK0();
            } else {
                MY3jR.this.eszJ2B0a.nyeBEo(aAnYcst.getMessage());
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(N1vNRFSd n1vNRFSd) {
            if (MY3jR.this.eszJ2B0a == null) {
                return;
            }
            MY3jR.this.eszJ2B0a.nyeBEo("");
        }
    }

    public MY3jR(AAnYcst aAnYcst, HicDZW hicDZW) {
        this.eszJ2B0a = aAnYcst;
        this.eLbhX59K = aAnYcst.getClass().getSimpleName();
        this.aXYSYCVY = hicDZW;
        this.eszJ2B0a.setPresenter(this);
    }

    @Override // Be.MY3jR
    public void aXYSYCVY(boolean z10) {
        this.eszJ2B0a.q1ORKN();
        this.aXYSYCVY.uTIfLNK0(new C0245MY3jR(), "MoneyTransferLinkedAccountPresenter", this.eLbhX59K, false);
    }

    @Override // p775zj.MY3jR
    public void destroy() {
        HicDZW hicDZW = this.aXYSYCVY;
        if (hicDZW != null) {
            hicDZW.osx7Pl0E("MoneyTransferLinkedAccountPresenter");
        }
    }
}
