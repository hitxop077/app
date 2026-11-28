package pjtlds;

import androidx.work.H8UuVVi;
import androidx.work.I1KGSb0S;
import androidx.work.impl.Jg4Z0Io9;
import java.util.HashMap;
import java.util.Map;
import weea2.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public static final String ivfTYNl = H8UuVVi.rjljd6i("DelayedWorkTracker");
    public final I1KGSb0S aXYSYCVY;
    public final androidx.work.AAnYcst eLbhX59K;
    public final Jg4Z0Io9 eszJ2B0a;
    public final Map zDWsfFRp = new HashMap();

    /* JADX INFO: renamed from: pjtlds.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class RunnableC2191MY3jR implements Runnable {
        public final /* synthetic */ JmXmcSi njNibPNp;

        public RunnableC2191MY3jR(JmXmcSi jmXmcSi) {
            this.njNibPNp = jmXmcSi;
        }

        @Override // java.lang.Runnable
        public void run() {
            H8UuVVi.ivfTYNl().eszJ2B0a(MY3jR.ivfTYNl, "Scheduling work " + this.njNibPNp.eszJ2B0a);
            MY3jR.this.eszJ2B0a.ivfTYNl(this.njNibPNp);
        }
    }

    public MY3jR(Jg4Z0Io9 jg4Z0Io9, I1KGSb0S i1KGSb0S, androidx.work.AAnYcst aAnYcst) {
        this.eszJ2B0a = jg4Z0Io9;
        this.aXYSYCVY = i1KGSb0S;
        this.eLbhX59K = aAnYcst;
    }

    public void aXYSYCVY(String str) {
        Runnable runnable = (Runnable) this.zDWsfFRp.remove(str);
        if (runnable != null) {
            this.aXYSYCVY.eszJ2B0a(runnable);
        }
    }

    public void eszJ2B0a(JmXmcSi jmXmcSi, long j10) {
        Runnable runnable = (Runnable) this.zDWsfFRp.remove(jmXmcSi.eszJ2B0a);
        if (runnable != null) {
            this.aXYSYCVY.eszJ2B0a(runnable);
        }
        RunnableC2191MY3jR runnableC2191MY3jR = new RunnableC2191MY3jR(jmXmcSi);
        this.zDWsfFRp.put(jmXmcSi.eszJ2B0a, runnableC2191MY3jR);
        this.aXYSYCVY.aXYSYCVY(j10 - this.eLbhX59K.currentTimeMillis(), runnableC2191MY3jR);
    }
}
