package nuw20tz;

import androidx.camera.core.impl.ANdw3bYe;
import androidx.camera.core.impl.O4Wup9pT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface CpUzy {
    public static final CpUzy eszJ2B0a = new CpUzy() { // from class: nuw20tz.ANa7XE
        @Override // nuw20tz.CpUzy
        public final CpUzy.RFQ3AA8 zDWsfFRp(CpUzy.AAnYcst aAnYcst) {
            return CpUzy.RFQ3AA8.zDWsfFRp;
        }
    };
    public static final CpUzy aXYSYCVY = new androidx.camera.core.impl.ECK8f.AAnYcst(eLbhX59K());
    public static final CpUzy eLbhX59K = new androidx.camera.core.impl.ECK8f(eLbhX59K());

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
        long aXYSYCVY();

        Throwable eszJ2B0a();

        int ivfTYNl();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public long aXYSYCVY;
        public final CpUzy eszJ2B0a;

        public MY3jR(CpUzy cpUzy) {
            this.eszJ2B0a = cpUzy;
            this.aXYSYCVY = cpUzy.eszJ2B0a();
        }

        public CpUzy eszJ2B0a() {
            CpUzy cpUzy = this.eszJ2B0a;
            return cpUzy instanceof ANdw3bYe ? ((ANdw3bYe) cpUzy).aXYSYCVY(this.aXYSYCVY) : new O4Wup9pT(this.aXYSYCVY, this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final long eszJ2B0a;
        public static final RFQ3AA8 zDWsfFRp = new RFQ3AA8(false, 0);
        public static final RFQ3AA8 ivfTYNl = new RFQ3AA8(true);
        public static final RFQ3AA8 osx7Pl0E = new RFQ3AA8(true, 100);
        public static RFQ3AA8 dUI84 = new RFQ3AA8(false, 0, true);

        public RFQ3AA8(boolean z10) {
            this(z10, eszJ2B0a());
        }

        public static long eszJ2B0a() {
            return 500L;
        }

        public long aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean zDWsfFRp() {
            return this.aXYSYCVY;
        }

        public RFQ3AA8(boolean z10, long j10) {
            this(z10, j10, false);
        }

        public RFQ3AA8(boolean z10, long j10, boolean z11) {
            this.aXYSYCVY = z10;
            this.eszJ2B0a = j10;
            if (z11) {
                wodoxfe.HicDZW.aXYSYCVY(!z10, "shouldRetry must be false when completeWithoutFailure is set to true");
            }
            this.eLbhX59K = z11;
        }
    }

    static long eLbhX59K() {
        return 6000L;
    }

    default long eszJ2B0a() {
        return 0L;
    }

    RFQ3AA8 zDWsfFRp(AAnYcst aAnYcst);
}
