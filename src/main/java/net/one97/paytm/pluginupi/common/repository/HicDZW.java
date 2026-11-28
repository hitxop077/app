package net.one97.paytm.pluginupi.common.repository;

import Qj.ZQB7k;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginCommonPayRequestModelPlugin;
import net.one97.paytm.pluginupi.setmpin.model.UpiPluginAOTPSupportDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class HicDZW implements net.one97.paytm.pluginupi.common.repository.GU39Hcg {
    public static HicDZW rjljd6i;
    public final net.one97.paytm.pluginupi.common.repository.local.XbU7b aXYSYCVY;
    public final p630uk.AAnYcst eLbhX59K;
    public final ZQB7k eszJ2B0a;
    public SFMiYa oZ7qYn;
    public final boolean zDWsfFRp = false;
    public final ArrayList ivfTYNl = new ArrayList();
    public ExecutorService osx7Pl0E = Executors.newCachedThreadPool();
    public Handler dUI84 = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR eszJ2B0a;

        public AAnYcst(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            this.eszJ2B0a.eszJ2B0a(sFMiYa);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR eszJ2B0a;

        public GU39Hcg(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            Vj.MY3jR.zDWsfFRp(null, null).dUI84();
            this.eszJ2B0a.eszJ2B0a(sFMiYa);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.repository.HicDZW$HicDZW, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1873HicDZW implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR eszJ2B0a;

        public C1873HicDZW(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst) {
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
                if (aAnYcst.isSuccess() && "0".equals(aAnYcst.getResponse())) {
                    HicDZW.this.eLbhX59K.eLbhX59K(false);
                    HicDZW.this.eLbhX59K.zDWsfFRp(false);
                    HicDZW.this.zPJpxWz(false);
                    Vj.MY3jR.zDWsfFRp(null, null).dUI84();
                    HicDZW.this.oyaOvpOs();
                    net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a.osx7Pl0E();
                }
            }
            this.eszJ2B0a.eszJ2B0a(sFMiYa);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR eszJ2B0a;

        public JQAVH(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.eszJ2B0a(sFMiYa);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.onError(n1vNRFSd);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR aXYSYCVY;
        public final /* synthetic */ ItX6BnZf eszJ2B0a;

        public LNd998w(ItX6BnZf itX6BnZf, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
            this.eszJ2B0a = itX6BnZf;
            this.aXYSYCVY = mY3jR;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            Vj.MY3jR.zDWsfFRp(null, null).dUI84();
            net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a.oZ7qYn(this.eszJ2B0a.getSelectedBankAccount().getDerivedAccRefId());
            this.aXYSYCVY.eszJ2B0a(sFMiYa);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.aXYSYCVY.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR eszJ2B0a;

        public MY3jR(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            this.eszJ2B0a.eszJ2B0a(sFMiYa);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR eszJ2B0a;

        public N1vNRFSd(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            Vj.MY3jR.zDWsfFRp(null, null).dUI84();
            net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a.zDWsfFRp();
            this.eszJ2B0a.eszJ2B0a(sFMiYa);
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().gA0EO();
            Vj.MY3jR.zDWsfFRp(null, null).oZ7qYn(null, HicDZW.class.getSimpleName(), HicDZW.class.getSimpleName());
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR eszJ2B0a;

        public RFQ3AA8(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            this.eszJ2B0a.eszJ2B0a(sFMiYa);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR eszJ2B0a;

        public W7Cnq5(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            Vj.MY3jR.zDWsfFRp(null, null).dUI84();
            HicDZW.this.oyaOvpOs();
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().gA0EO();
            this.eszJ2B0a.eszJ2B0a(sFMiYa);
            net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a.ivfTYNl();
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR aXYSYCVY;
        public final /* synthetic */ ItX6BnZf eszJ2B0a;

        public XbU7b(ItX6BnZf itX6BnZf, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
            this.eszJ2B0a = itX6BnZf;
            this.aXYSYCVY = mY3jR;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            ItX6BnZf itX6BnZf = this.eszJ2B0a;
            if (itX6BnZf != null) {
                net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a.dUI84(itX6BnZf.getSelectedBankAccount().getDerivedAccRefId());
            }
            this.aXYSYCVY.eszJ2B0a(sFMiYa);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.aXYSYCVY.onError(n1vNRFSd);
        }
    }

    public HicDZW(ZQB7k zQB7k, net.one97.paytm.pluginupi.common.repository.local.XbU7b xbU7b, p630uk.AAnYcst aAnYcst) {
        this.eszJ2B0a = zQB7k;
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = aAnYcst;
    }

    public static HicDZW mTWLV(ZQB7k zQB7k, net.one97.paytm.pluginupi.common.repository.local.XbU7b xbU7b, p630uk.AAnYcst aAnYcst) {
        if (rjljd6i == null) {
            rjljd6i = new HicDZW(zQB7k, xbU7b, aAnYcst);
        }
        return rjljd6i;
    }

    @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg
    public void aXYSYCVY(List list, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2) {
        this.eszJ2B0a.aXYSYCVY(list, new N1vNRFSd(mY3jR), str, str2);
    }

    public void bsO5Vo(String str, String str2, String str3, String str4, Ej.N1vNRFSd n1vNRFSd, ItX6BnZf itX6BnZf, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str5) {
        this.eszJ2B0a.fDw2PHn(str, str2, str3, str4, n1vNRFSd, itX6BnZf, new LNd998w(itX6BnZf, mY3jR), str5);
    }

    public void dUI84(String str, String str2, String str3, String str4, String str5, HashMap map) {
        this.eszJ2B0a.hOK23P5(str, str2, str3, str4, str5, map);
    }

    @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg
    public void eLbhX59K(net.one97.paytm.pluginupi.common.repository.GU39Hcg.AAnYcst aAnYcst, String str, String str2) {
        this.eszJ2B0a.eLbhX59K(aAnYcst, str, str2);
    }

    @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg
    public void eszJ2B0a(List list, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2) {
        this.eszJ2B0a.eszJ2B0a(list, new W7Cnq5(mY3jR), str, str2);
    }

    public p630uk.AAnYcst jAM6dcNA() {
        return this.eLbhX59K;
    }

    public void n84TFkA9(ItX6BnZf itX6BnZf, String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str2, String str3) {
        this.eszJ2B0a.bYzRfh(itX6BnZf, str, new GU39Hcg(mY3jR), str2, str3);
    }

    public void oZ7qYn(String str, Ej.N1vNRFSd n1vNRFSd, ItX6BnZf itX6BnZf, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str2, String str3) {
        this.eszJ2B0a.yiLiUsMh(str, n1vNRFSd, itX6BnZf, new XbU7b(itX6BnZf, mY3jR), str2, str3);
    }

    public void osx7Pl0E(String str) {
        this.eszJ2B0a.rrOpSI(str);
    }

    public final void oyaOvpOs() {
        rtsRj();
        net.one97.paytm.pluginupi.eventflux.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp;
        gU39Hcg.eLbhX59K(gU39Hcg.eszJ2B0a(UpiGTMLoader.pv6OM().lRish()));
    }

    public void q1ORKN(String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str2, String str3) {
        this.eszJ2B0a.wZvYQ(str, mY3jR, str2, str3);
    }

    public void qLLw0g(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
        this.eszJ2B0a.jNLC3lHE(mY3jR, upiPluginCommonPayRequestModelPlugin);
    }

    public void rJCQt16(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str) {
        this.eszJ2B0a.rCZ0V(new JQAVH(mY3jR), str);
    }

    public void rjljd6i(String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str2, String str3) {
        this.eszJ2B0a.gOqrBax(str, new MY3jR(mY3jR), str2, str3);
    }

    public final void rtsRj() {
        net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp.uTIfLNK0();
    }

    public void uTIfLNK0(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2, boolean z10) {
        this.eszJ2B0a.akPTh9t(new C1873HicDZW(mY3jR), str, str2, z10);
    }

    public void uYRSwDm(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.eszJ2B0a.oqgjooY(new AAnYcst(mY3jR), str, str2, str3, str4, str5, str6, str7);
    }

    public void yxejkub(ItX6BnZf itX6BnZf, Ej.N1vNRFSd n1vNRFSd, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel, Mk.MY3jR mY3jR2, String str) {
        this.eszJ2B0a.htsFy(itX6BnZf, n1vNRFSd, new RFQ3AA8(mY3jR), upiPluginAOTPSupportDataModel, mY3jR2, str);
    }

    public void zPJpxWz(boolean z10) {
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl().eszJ2B0a();
        Vj.MY3jR.zDWsfFRp(null, null).dUI84();
        this.oZ7qYn = null;
        this.aXYSYCVY.ivfTYNl(z10);
    }
}
