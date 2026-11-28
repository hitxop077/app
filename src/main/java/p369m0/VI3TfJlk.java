package p369m0;

import com.google.firebase.remoteconfig.internal.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VI3TfJlk {
    public final long aXYSYCVY;
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public long eszJ2B0a = 60;
        public long aXYSYCVY = RFQ3AA8.zPJpxWz;

        public VI3TfJlk eLbhX59K() {
            return new VI3TfJlk(this);
        }

        public AAnYcst ivfTYNl(long j10) {
            if (j10 >= 0) {
                this.aXYSYCVY = j10;
                return this;
            }
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j10 + " is an invalid argument");
        }

        public AAnYcst zDWsfFRp(long j10) {
            if (j10 < 0) {
                throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", Long.valueOf(j10)));
            }
            this.eszJ2B0a = j10;
            return this;
        }
    }

    public long aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public long eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public VI3TfJlk(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst.eszJ2B0a;
        this.aXYSYCVY = aAnYcst.aXYSYCVY;
    }
}
