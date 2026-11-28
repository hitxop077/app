package net.one97.paytm.upi.onboarding.profile.presenter;

import Hj.AXWzg4r;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class AAnYcst implements Zn.N1vNRFSd {
    public final String aXYSYCVY = "ProfileCreateVpaPresenter";
    public Zn.XbU7b eLbhX59K;
    public final HicDZW eszJ2B0a;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements GU39Hcg.MY3jR {
        public final /* synthetic */ String eszJ2B0a;

        public MY3jR(String str) {
            this.eszJ2B0a = str;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (AAnYcst.this.eLbhX59K == null) {
                return;
            }
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                AAnYcst.this.eLbhX59K.ytuWpJ();
                return;
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
            if (aAnYcst.isSuccess() && "0".equals(aAnYcst.getResponse())) {
                AAnYcst.this.eLbhX59K.yTL1Gt(this.eszJ2B0a);
            } else {
                AAnYcst.this.eLbhX59K.bx8pGa(aAnYcst.getResponse(), aAnYcst.getMessage());
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (AAnYcst.this.eLbhX59K == null) {
                return;
            }
            AAnYcst.this.eLbhX59K.ytuWpJ();
        }
    }

    public AAnYcst(HicDZW hicDZW, Zn.XbU7b xbU7b) {
        this.eszJ2B0a = hicDZW;
        this.eLbhX59K = xbU7b;
        this.zDWsfFRp = xbU7b.getClass().getSimpleName();
        this.eLbhX59K.setPresenter(this);
    }

    @Override // p775zj.MY3jR
    public void destroy() {
        this.eLbhX59K = null;
        this.eszJ2B0a.osx7Pl0E("ProfileCreateVpaPresenter");
    }

    @Override // Zn.N1vNRFSd
    public void mK94T(String str) {
        AXWzg4r.LNd998w lNd998wBzHsCEa = ZTkvew3.bzHsCEa(str);
        if (lNd998wBzHsCEa != null) {
            this.eLbhX59K.mmRtg(lNd998wBzHsCEa);
            return;
        }
        String strELbhX59K = ZTkvew3.eLbhX59K(str);
        this.eLbhX59K.mdZSo();
        this.eszJ2B0a.rjljd6i(strELbhX59K, new MY3jR(strELbhX59K), "ProfileCreateVpaPresenter", this.zDWsfFRp);
    }

    @Override // p775zj.MY3jR
    public void start() {
    }

    @Override // Zn.N1vNRFSd
    public void f4bPf(String str) {
    }
}
