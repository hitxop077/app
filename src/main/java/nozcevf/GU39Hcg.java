package nozcevf;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.BcXKTU;
import androidx.core.view.CPitRVD;
import androidx.core.view.ROakya;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg {
    public Interpolator eLbhX59K;
    public boolean ivfTYNl;
    public CPitRVD zDWsfFRp;
    public long aXYSYCVY = -1;
    public final BcXKTU osx7Pl0E = new MY3jR();
    public final ArrayList eszJ2B0a = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends BcXKTU {
        public boolean eszJ2B0a = false;
        public int aXYSYCVY = 0;

        public MY3jR() {
        }

        @Override // androidx.core.view.CPitRVD
        public void aXYSYCVY(View view) {
            int i10 = this.aXYSYCVY + 1;
            this.aXYSYCVY = i10;
            if (i10 == GU39Hcg.this.eszJ2B0a.size()) {
                CPitRVD cPitRVD = GU39Hcg.this.zDWsfFRp;
                if (cPitRVD != null) {
                    cPitRVD.aXYSYCVY(null);
                }
                zDWsfFRp();
            }
        }

        @Override // androidx.core.view.BcXKTU, androidx.core.view.CPitRVD
        public void eLbhX59K(View view) {
            if (this.eszJ2B0a) {
                return;
            }
            this.eszJ2B0a = true;
            CPitRVD cPitRVD = GU39Hcg.this.zDWsfFRp;
            if (cPitRVD != null) {
                cPitRVD.eLbhX59K(null);
            }
        }

        public void zDWsfFRp() {
            this.aXYSYCVY = 0;
            this.eszJ2B0a = false;
            GU39Hcg.this.aXYSYCVY();
        }
    }

    public void aXYSYCVY() {
        this.ivfTYNl = false;
    }

    public GU39Hcg dUI84(CPitRVD cPitRVD) {
        if (!this.ivfTYNl) {
            this.zDWsfFRp = cPitRVD;
        }
        return this;
    }

    public GU39Hcg eLbhX59K(ROakya rOakya) {
        if (!this.ivfTYNl) {
            this.eszJ2B0a.add(rOakya);
        }
        return this;
    }

    public void eszJ2B0a() {
        if (this.ivfTYNl) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((ROakya) it2.next()).eLbhX59K();
            }
            this.ivfTYNl = false;
        }
    }

    public GU39Hcg ivfTYNl(long j10) {
        if (!this.ivfTYNl) {
            this.aXYSYCVY = j10;
        }
        return this;
    }

    public void oZ7qYn() {
        if (this.ivfTYNl) {
            return;
        }
        for (ROakya rOakya : this.eszJ2B0a) {
            long j10 = this.aXYSYCVY;
            if (j10 >= 0) {
                rOakya.ivfTYNl(j10);
            }
            Interpolator interpolator = this.eLbhX59K;
            if (interpolator != null) {
                rOakya.osx7Pl0E(interpolator);
            }
            if (this.zDWsfFRp != null) {
                rOakya.dUI84(this.osx7Pl0E);
            }
            rOakya.qLLw0g();
        }
        this.ivfTYNl = true;
    }

    public GU39Hcg osx7Pl0E(Interpolator interpolator) {
        if (!this.ivfTYNl) {
            this.eLbhX59K = interpolator;
        }
        return this;
    }

    public GU39Hcg zDWsfFRp(ROakya rOakya, ROakya rOakya2) {
        this.eszJ2B0a.add(rOakya);
        rOakya2.rjljd6i(rOakya.zDWsfFRp());
        this.eszJ2B0a.add(rOakya2);
        return this;
    }
}
