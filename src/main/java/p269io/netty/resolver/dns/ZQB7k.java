package p269io.netty.resolver.dns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZQB7k {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public int aXYSYCVY;
        public int eLbhX59K;
        public int eszJ2B0a;

        public void aXYSYCVY(int i10) {
            this.eLbhX59K = i10;
        }

        public void eLbhX59K(int i10) {
            this.eszJ2B0a = i10;
        }

        public ZQB7k eszJ2B0a() {
            return new ZQB7k(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        public void zDWsfFRp(int i10) {
            this.aXYSYCVY = i10;
        }

        public AAnYcst() {
            this.eszJ2B0a = 1;
            this.aXYSYCVY = 5;
            this.eLbhX59K = 16;
        }
    }

    public ZQB7k(int i10, int i11, int i12) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
    }

    public static AAnYcst eLbhX59K() {
        return new AAnYcst();
    }

    public int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public String toString() {
        return ZQB7k.class.getSimpleName() + "{ndots=" + this.eszJ2B0a + ", timeout=" + this.aXYSYCVY + ", attempts=" + this.eLbhX59K + '}';
    }

    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
