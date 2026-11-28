package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.LoLNhIF;
import androidx.compose.ui.graphics.Wg91SLQ;
import fu36n3.SFMiYa;
import fu36n3.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements GU39Hcg {
        public final /* synthetic */ LNd998w eszJ2B0a;

        public MY3jR(LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w;
        }

        @Override // androidx.compose.ui.graphics.drawscope.GU39Hcg
        public void aXYSYCVY(float f10, float f11, float f12, float f13, int i10) {
            this.eszJ2B0a.zDWsfFRp().aXYSYCVY(f10, f11, f12, f13, i10);
        }

        @Override // androidx.compose.ui.graphics.drawscope.GU39Hcg
        public void dUI84(float f10, long j10) {
            Wg91SLQ wg91SLQZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
            wg91SLQZDWsfFRp.eLbhX59K(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10));
            wg91SLQZDWsfFRp.sMxPLer(f10);
            wg91SLQZDWsfFRp.eLbhX59K(-fu36n3.W7Cnq5.uTIfLNK0(j10), -fu36n3.W7Cnq5.uYRSwDm(j10));
        }

        @Override // androidx.compose.ui.graphics.drawscope.GU39Hcg
        public void eLbhX59K(float f10, float f11) {
            this.eszJ2B0a.zDWsfFRp().eLbhX59K(f10, f11);
        }

        @Override // androidx.compose.ui.graphics.drawscope.GU39Hcg
        public long eszJ2B0a() {
            return this.eszJ2B0a.eszJ2B0a();
        }

        @Override // androidx.compose.ui.graphics.drawscope.GU39Hcg
        public void ivfTYNl(FjpcyPCD fjpcyPCD, int i10) {
            this.eszJ2B0a.zDWsfFRp().ivfTYNl(fjpcyPCD, i10);
        }

        @Override // androidx.compose.ui.graphics.drawscope.GU39Hcg
        public void oZ7qYn(float f10, float f11, float f12, float f13) {
            Wg91SLQ wg91SLQZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
            LNd998w lNd998w = this.eszJ2B0a;
            long jEszJ2B0a = SFMiYa.eszJ2B0a(VVpVRy.rjljd6i(eszJ2B0a()) - (f12 + f10), VVpVRy.dUI84(eszJ2B0a()) - (f13 + f11));
            if (!(VVpVRy.rjljd6i(jEszJ2B0a) >= 0.0f && VVpVRy.dUI84(jEszJ2B0a) >= 0.0f)) {
                LoLNhIF.eszJ2B0a("Width and height must be greater than or equal to zero");
            }
            lNd998w.ivfTYNl(jEszJ2B0a);
            wg91SLQZDWsfFRp.eLbhX59K(f10, f11);
        }

        @Override // androidx.compose.ui.graphics.drawscope.GU39Hcg
        public void osx7Pl0E(float f10, float f11, long j10) {
            Wg91SLQ wg91SLQZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
            wg91SLQZDWsfFRp.eLbhX59K(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10));
            wg91SLQZDWsfFRp.qLLw0g(f10, f11);
            wg91SLQZDWsfFRp.eLbhX59K(-fu36n3.W7Cnq5.uTIfLNK0(j10), -fu36n3.W7Cnq5.uYRSwDm(j10));
        }

        @Override // androidx.compose.ui.graphics.drawscope.GU39Hcg
        public void zDWsfFRp(float[] fArr) {
            this.eszJ2B0a.zDWsfFRp().eImdmIyv(fArr);
        }
    }

    public static final GU39Hcg aXYSYCVY(LNd998w lNd998w) {
        return new MY3jR(lNd998w);
    }
}
