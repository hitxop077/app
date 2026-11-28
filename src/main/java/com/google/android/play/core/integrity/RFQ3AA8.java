package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class AAnYcst {

        /* JADX INFO: renamed from: com.google.android.play.core.integrity.RFQ3AA8$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static abstract class AbstractC0861AAnYcst {

            /* JADX INFO: renamed from: com.google.android.play.core.integrity.RFQ3AA8$AAnYcst$AAnYcst$MY3jR */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends AbstractC0861AAnYcst {
                public final com.google.android.play.core.integrity.AAnYcst eszJ2B0a;

                public MY3jR(com.google.android.play.core.integrity.AAnYcst aAnYcst) {
                    super(null);
                    aAnYcst.getClass();
                    this.eszJ2B0a = aAnYcst;
                }

                @Override // com.google.android.play.core.integrity.RFQ3AA8.AAnYcst.AbstractC0861AAnYcst
                public final boolean aXYSYCVY(int i10) {
                    if (i10 == 4 || i10 == 5) {
                        return this.eszJ2B0a.b();
                    }
                    return false;
                }

                public com.google.android.play.core.integrity.AAnYcst eLbhX59K() {
                    return this.eszJ2B0a;
                }

                @Override // com.google.android.play.core.integrity.RFQ3AA8.AAnYcst.AbstractC0861AAnYcst
                public final void eszJ2B0a(boolean z10) {
                    this.eszJ2B0a.a(true);
                }
            }

            public /* synthetic */ AbstractC0861AAnYcst(GMtmhHQ gMtmhHQ) {
            }

            public abstract boolean aXYSYCVY(int i10);

            public abstract void eszJ2B0a(boolean z10);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static abstract class MY3jR {
            public abstract MY3jR aXYSYCVY(Activity activity);

            public abstract MY3jR eLbhX59K(AbstractC0861AAnYcst abstractC0861AAnYcst);

            public abstract AAnYcst eszJ2B0a();

            public abstract MY3jR zDWsfFRp(int i10);
        }

        public static MY3jR aXYSYCVY() {
            return new D4KLUvX();
        }

        public abstract AbstractC0861AAnYcst eLbhX59K();

        public abstract Activity eszJ2B0a();

        public abstract int zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        Task eszJ2B0a(N1vNRFSd n1vNRFSd);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {

        /* JADX INFO: renamed from: com.google.android.play.core.integrity.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static abstract class AbstractC0862MY3jR {
            public abstract AbstractC0862MY3jR aXYSYCVY(long j10);

            public abstract MY3jR eszJ2B0a();
        }

        public static AbstractC0862MY3jR eLbhX59K() {
            Q5YIo q5YIo = new Q5YIo();
            q5YIo.eLbhX59K(0);
            return q5YIo;
        }

        public abstract long aXYSYCVY();

        public abstract int eszJ2B0a();

        public abstract String zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class N1vNRFSd {

        /* JADX INFO: compiled from: Obfuscated */
        public static abstract class MY3jR {
            public abstract MY3jR aXYSYCVY(String str);

            public abstract MY3jR eLbhX59K(Set set);

            public abstract N1vNRFSd eszJ2B0a();
        }

        public static MY3jR eszJ2B0a() {
            PNhZ1c pNhZ1c = new PNhZ1c();
            pNhZ1c.eLbhX59K(com.google.android.play.integrity.internal.NUIvmoc.h());
            return pNhZ1c;
        }

        public abstract String aXYSYCVY();

        public abstract Set eLbhX59K();
    }

    /* JADX INFO: renamed from: com.google.android.play.core.integrity.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class AbstractC0863RFQ3AA8 {
        public abstract String eszJ2B0a();
    }

    Task aXYSYCVY(AAnYcst aAnYcst);

    Task eszJ2B0a(MY3jR mY3jR);
}
