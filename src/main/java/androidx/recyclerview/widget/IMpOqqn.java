package androidx.recyclerview.widget;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface IMpOqqn {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements IMpOqqn {
        public final LNd998w eszJ2B0a = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements LNd998w {
            public MY3jR() {
            }

            @Override // androidx.recyclerview.widget.IMpOqqn.LNd998w
            public long eszJ2B0a(long j10) {
                return -1L;
            }
        }

        @Override // androidx.recyclerview.widget.IMpOqqn
        public LNd998w eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        long eszJ2B0a(long j10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements IMpOqqn {
        public long eszJ2B0a = 0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.IMpOqqn$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0680MY3jR implements LNd998w {
            public final androidx.collection.Jg4Z0Io9 eszJ2B0a = new androidx.collection.Jg4Z0Io9();

            public C0680MY3jR() {
            }

            @Override // androidx.recyclerview.widget.IMpOqqn.LNd998w
            public long eszJ2B0a(long j10) {
                Long lValueOf = (Long) this.eszJ2B0a.zDWsfFRp(j10);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(MY3jR.this.aXYSYCVY());
                    this.eszJ2B0a.rjljd6i(j10, lValueOf);
                }
                return lValueOf.longValue();
            }
        }

        public long aXYSYCVY() {
            long j10 = this.eszJ2B0a;
            this.eszJ2B0a = 1 + j10;
            return j10;
        }

        @Override // androidx.recyclerview.widget.IMpOqqn
        public LNd998w eszJ2B0a() {
            return new C0680MY3jR();
        }
    }

    LNd998w eszJ2B0a();

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements IMpOqqn {
        public final LNd998w eszJ2B0a = new MY3jR();

        @Override // androidx.recyclerview.widget.IMpOqqn
        public LNd998w eszJ2B0a() {
            return this.eszJ2B0a;
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements LNd998w {
            public MY3jR() {
            }

            @Override // androidx.recyclerview.widget.IMpOqqn.LNd998w
            public long eszJ2B0a(long j10) {
                return j10;
            }
        }
    }
}
