package nuw20tz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Qq2TyU2J {
    public static final Qq2TyU2J zDWsfFRp = new AAnYcst().aXYSYCVY(1.0f).eLbhX59K(0.0f, 0.0f).zDWsfFRp(1.0f, 1.0f).eszJ2B0a();
    public final wodoxfe.N1vNRFSd aXYSYCVY;
    public final wodoxfe.N1vNRFSd eLbhX59K;
    public final float eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public wodoxfe.N1vNRFSd aXYSYCVY;
        public wodoxfe.N1vNRFSd eLbhX59K;
        public float eszJ2B0a;

        public AAnYcst() {
            Float fValueOf = Float.valueOf(1.0f);
            this.eszJ2B0a = 1.0f;
            Float fValueOf2 = Float.valueOf(0.0f);
            this.aXYSYCVY = wodoxfe.N1vNRFSd.eszJ2B0a(fValueOf2, fValueOf2);
            this.eLbhX59K = wodoxfe.N1vNRFSd.eszJ2B0a(fValueOf, fValueOf);
        }

        public AAnYcst aXYSYCVY(float f10) {
            this.eszJ2B0a = f10;
            return this;
        }

        public AAnYcst eLbhX59K(float f10, float f11) {
            this.aXYSYCVY = wodoxfe.N1vNRFSd.eszJ2B0a(Float.valueOf(f10), Float.valueOf(f11));
            return this;
        }

        public Qq2TyU2J eszJ2B0a() {
            return new Qq2TyU2J(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        public AAnYcst zDWsfFRp(float f10, float f11) {
            this.eLbhX59K = wodoxfe.N1vNRFSd.eszJ2B0a(Float.valueOf(f10), Float.valueOf(f11));
            return this;
        }
    }

    public wodoxfe.N1vNRFSd aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public wodoxfe.N1vNRFSd eLbhX59K() {
        return this.eLbhX59K;
    }

    public float eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public Qq2TyU2J(float f10, wodoxfe.N1vNRFSd n1vNRFSd, wodoxfe.N1vNRFSd n1vNRFSd2) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = n1vNRFSd;
        this.eLbhX59K = n1vNRFSd2;
    }
}
