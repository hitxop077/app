package net.one97.paytm.upi.onboarding.profile.presenter;

import Hj.AXWzg4r;
import Zn.Bv3FS;
import Zn.Lx1jI;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.repository.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class XbU7b implements Lx1jI {
    public final Bv3FS aXYSYCVY;
    public final HicDZW eLbhX59K;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String zDWsfFRp;
    public final String eszJ2B0a = "UpiSelectDefaultAccountPresenter";
    public int osx7Pl0E = -1;
    public final List dUI84 = new LinkedList();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements JQAVH {
        public MY3jR() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            XbU7b.this.aXYSYCVY.jHUNSAOY(false);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            XbU7b.this.aXYSYCVY.jHUNSAOY(false);
        }
    }

    public XbU7b(Bv3FS bv3FS, HicDZW hicDZW, String str, String str2) {
        this.aXYSYCVY = bv3FS;
        this.oZ7qYn = bv3FS.getClass().getSimpleName();
        this.eLbhX59K = hicDZW;
        this.zDWsfFRp = str;
        this.ivfTYNl = str2;
    }

    @Override // Zn.Lx1jI
    public void ceTXybVl(int i10, boolean z10) {
        AXWzg4r.AAnYcst aAnYcst = AXWzg4r.AAnYcst.DEBIT;
        if (z10) {
            this.aXYSYCVY.showLoader(true);
        }
        new ArrayList().add((net.one97.paytm.pluginupi.common.model.JQAVH) this.dUI84.get(i10));
    }

    @Override // p775zj.MY3jR
    public void destroy() {
        this.eLbhX59K.osx7Pl0E("UpiSelectDefaultAccountPresenter");
    }

    @Override // Zn.Lx1jI
    public void fIz14cTt(int i10, net.one97.paytm.upi.onboarding.profile.view.JQAVH.MY3jR mY3jR) {
        net.one97.paytm.pluginupi.common.model.JQAVH jqavh = (net.one97.paytm.pluginupi.common.model.JQAVH) this.dUI84.get(i10);
        mY3jR.bsO5Vo(jqavh.isDefaultDebit(), jqavh.getBankName(), jqavh.getAccRefNumber(), i10);
    }

    @Override // Zn.Lx1jI
    public int ivfTYNl() {
        return this.dUI84.size();
    }

    public void m7KrVcu() {
        this.aXYSYCVY.jHUNSAOY(true);
        Vj.MY3jR.zDWsfFRp(null, null).oZ7qYn(new MY3jR(), "UpiSelectDefaultAccountPresenter", this.oZ7qYn);
    }

    @Override // p775zj.MY3jR
    public void start() {
        int size = this.dUI84.size();
        if (size > 0) {
            this.dUI84.clear();
            this.aXYSYCVY.rq4qoQ(0, size);
        }
        m7KrVcu();
    }

    @Override // Zn.Lx1jI
    public void nyeBEo(int i10) {
    }
}
