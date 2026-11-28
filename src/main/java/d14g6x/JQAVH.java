package d14g6x;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH {
    public static final JQAVH eszJ2B0a = new MY3jR();
    public static final JQAVH aXYSYCVY = new AAnYcst();
    public static final JQAVH eLbhX59K = new RFQ3AA8();
    public static final JQAVH zDWsfFRp = new LNd998w();
    public static final JQAVH ivfTYNl = new N1vNRFSd();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends JQAVH {
        @Override // d14g6x.JQAVH
        public boolean aXYSYCVY() {
            return false;
        }

        @Override // d14g6x.JQAVH
        public boolean eLbhX59K(wtq3v5k.MY3jR mY3jR) {
            return false;
        }

        @Override // d14g6x.JQAVH
        public boolean eszJ2B0a() {
            return false;
        }

        @Override // d14g6x.JQAVH
        public boolean zDWsfFRp(boolean z10, wtq3v5k.MY3jR mY3jR, wtq3v5k.RFQ3AA8 rfq3aa8) {
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends JQAVH {
        @Override // d14g6x.JQAVH
        public boolean aXYSYCVY() {
            return true;
        }

        @Override // d14g6x.JQAVH
        public boolean eLbhX59K(wtq3v5k.MY3jR mY3jR) {
            return false;
        }

        @Override // d14g6x.JQAVH
        public boolean eszJ2B0a() {
            return false;
        }

        @Override // d14g6x.JQAVH
        public boolean zDWsfFRp(boolean z10, wtq3v5k.MY3jR mY3jR, wtq3v5k.RFQ3AA8 rfq3aa8) {
            return (mY3jR == wtq3v5k.MY3jR.RESOURCE_DISK_CACHE || mY3jR == wtq3v5k.MY3jR.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends JQAVH {
        @Override // d14g6x.JQAVH
        public boolean aXYSYCVY() {
            return true;
        }

        @Override // d14g6x.JQAVH
        public boolean eLbhX59K(wtq3v5k.MY3jR mY3jR) {
            return mY3jR == wtq3v5k.MY3jR.REMOTE;
        }

        @Override // d14g6x.JQAVH
        public boolean eszJ2B0a() {
            return true;
        }

        @Override // d14g6x.JQAVH
        public boolean zDWsfFRp(boolean z10, wtq3v5k.MY3jR mY3jR, wtq3v5k.RFQ3AA8 rfq3aa8) {
            return (mY3jR == wtq3v5k.MY3jR.RESOURCE_DISK_CACHE || mY3jR == wtq3v5k.MY3jR.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends JQAVH {
        @Override // d14g6x.JQAVH
        public boolean aXYSYCVY() {
            return true;
        }

        @Override // d14g6x.JQAVH
        public boolean eLbhX59K(wtq3v5k.MY3jR mY3jR) {
            return mY3jR == wtq3v5k.MY3jR.REMOTE;
        }

        @Override // d14g6x.JQAVH
        public boolean eszJ2B0a() {
            return true;
        }

        @Override // d14g6x.JQAVH
        public boolean zDWsfFRp(boolean z10, wtq3v5k.MY3jR mY3jR, wtq3v5k.RFQ3AA8 rfq3aa8) {
            return ((z10 && mY3jR == wtq3v5k.MY3jR.DATA_DISK_CACHE) || mY3jR == wtq3v5k.MY3jR.LOCAL) && rfq3aa8 == wtq3v5k.RFQ3AA8.TRANSFORMED;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends JQAVH {
        @Override // d14g6x.JQAVH
        public boolean aXYSYCVY() {
            return false;
        }

        @Override // d14g6x.JQAVH
        public boolean eLbhX59K(wtq3v5k.MY3jR mY3jR) {
            return (mY3jR == wtq3v5k.MY3jR.DATA_DISK_CACHE || mY3jR == wtq3v5k.MY3jR.MEMORY_CACHE) ? false : true;
        }

        @Override // d14g6x.JQAVH
        public boolean eszJ2B0a() {
            return true;
        }

        @Override // d14g6x.JQAVH
        public boolean zDWsfFRp(boolean z10, wtq3v5k.MY3jR mY3jR, wtq3v5k.RFQ3AA8 rfq3aa8) {
            return false;
        }
    }

    public abstract boolean aXYSYCVY();

    public abstract boolean eLbhX59K(wtq3v5k.MY3jR mY3jR);

    public abstract boolean eszJ2B0a();

    public abstract boolean zDWsfFRp(boolean z10, wtq3v5k.MY3jR mY3jR, wtq3v5k.RFQ3AA8 rfq3aa8);
}
