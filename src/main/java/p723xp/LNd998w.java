package p723xp;

import X9.HicDZW;
import net.one97.paytm.vipcashback.helper.PostTxnCashbackViewModel;
import net.one97.paytm.vipcashback.helper.RkdvoZ;
import p752yp.JQAVH;
import p752yp.Jg4Z0Io9;
import p752yp.JmXmcSi;
import p752yp.Lx1jI;
import p752yp.SFMiYa;
import p752yp.U080F;
import p752yp.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements GU39Hcg {
        public final JQAVH aXYSYCVY;
        public final AAnYcst eLbhX59K = this;
        public final JmXmcSi eszJ2B0a;
        public X9.JQAVH zDWsfFRp;

        public AAnYcst(SFMiYa sFMiYa, JmXmcSi jmXmcSi, JQAVH jqavh) {
            this.eszJ2B0a = jmXmcSi;
            this.aXYSYCVY = jqavh;
            eLbhX59K(sFMiYa, jmXmcSi, jqavh);
        }

        @Override // p723xp.GU39Hcg
        public PostTxnCashbackViewModel aXYSYCVY() {
            return (PostTxnCashbackViewModel) this.zDWsfFRp.get();
        }

        public final void eLbhX59K(SFMiYa sFMiYa, JmXmcSi jmXmcSi, JQAVH jqavh) {
            this.zDWsfFRp = X9.LNd998w.aXYSYCVY(U080F.eszJ2B0a(sFMiYa));
        }

        @Override // p723xp.GU39Hcg
        public void eszJ2B0a(PostTxnCashbackViewModel postTxnCashbackViewModel) {
            zDWsfFRp(postTxnCashbackViewModel);
        }

        public Pp.MY3jR ivfTYNl() {
            return XR9Xco.eszJ2B0a(this.eszJ2B0a, Lx1jI.eszJ2B0a(this.aXYSYCVY));
        }

        public Pp.AAnYcst osx7Pl0E() {
            return Jg4Z0Io9.eszJ2B0a(this.eszJ2B0a, ivfTYNl());
        }

        public final PostTxnCashbackViewModel zDWsfFRp(PostTxnCashbackViewModel postTxnCashbackViewModel) {
            RkdvoZ.eszJ2B0a(postTxnCashbackViewModel, osx7Pl0E());
            return postTxnCashbackViewModel;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public JmXmcSi aXYSYCVY;
        public JQAVH eLbhX59K;
        public SFMiYa eszJ2B0a;

        public MY3jR aXYSYCVY(JQAVH jqavh) {
            this.eLbhX59K = (JQAVH) HicDZW.aXYSYCVY(jqavh);
            return this;
        }

        public MY3jR eLbhX59K(SFMiYa sFMiYa) {
            this.eszJ2B0a = (SFMiYa) HicDZW.aXYSYCVY(sFMiYa);
            return this;
        }

        public GU39Hcg eszJ2B0a() {
            HicDZW.eszJ2B0a(this.eszJ2B0a, SFMiYa.class);
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = new JmXmcSi();
            }
            HicDZW.eszJ2B0a(this.eLbhX59K, JQAVH.class);
            return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        public MY3jR() {
        }
    }

    public static MY3jR eszJ2B0a() {
        return new MY3jR();
    }
}
