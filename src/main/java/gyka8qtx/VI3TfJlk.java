package gyka8qtx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class VI3TfJlk {
    public float aXYSYCVY;
    public float eLbhX59K;
    public float eszJ2B0a;
    public float ivfTYNl;
    public float osx7Pl0E;
    public float zDWsfFRp;

    public void aXYSYCVY() {
        this.ivfTYNl = 0.0f;
        this.zDWsfFRp = 0.0f;
        this.eLbhX59K = 0.0f;
        this.aXYSYCVY = 0.0f;
        this.eszJ2B0a = 0.0f;
    }

    public void dUI84(N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2, float f10) {
        if (n1vNRFSd != null) {
            this.eLbhX59K = n1vNRFSd.aXYSYCVY(f10);
        }
        if (n1vNRFSd2 != null) {
            this.zDWsfFRp = n1vNRFSd2.aXYSYCVY(f10);
        }
    }

    public void eLbhX59K(N1vNRFSd n1vNRFSd, float f10) {
        if (n1vNRFSd != null) {
            this.ivfTYNl = n1vNRFSd.aXYSYCVY(f10);
        }
    }

    public void eszJ2B0a(float f10, float f11, int i10, int i11, float[] fArr) {
        float f12 = fArr[0];
        float f13 = fArr[1];
        float f14 = (f10 - 0.5f) * 2.0f;
        float f15 = (f11 - 0.5f) * 2.0f;
        float f16 = f12 + this.eLbhX59K;
        float f17 = f13 + this.zDWsfFRp;
        float f18 = f16 + (this.eszJ2B0a * f14);
        float f19 = f17 + (this.aXYSYCVY * f15);
        float radians = (float) Math.toRadians(this.osx7Pl0E);
        float radians2 = (float) Math.toRadians(this.ivfTYNl);
        double d10 = radians;
        double d11 = i11 * f15;
        float fSin = f18 + (((float) ((((double) ((-i10) * f14)) * Math.sin(d10)) - (Math.cos(d10) * d11))) * radians2);
        float fCos = f19 + (radians2 * ((float) ((((double) (i10 * f14)) * Math.cos(d10)) - (d11 * Math.sin(d10)))));
        fArr[0] = fSin;
        fArr[1] = fCos;
    }

    public void ivfTYNl(N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2, float f10) {
        if (n1vNRFSd != null) {
            this.eszJ2B0a = n1vNRFSd.aXYSYCVY(f10);
        }
        if (n1vNRFSd2 != null) {
            this.aXYSYCVY = n1vNRFSd2.aXYSYCVY(f10);
        }
    }

    public void oZ7qYn(JQAVH jqavh, JQAVH jqavh2, float f10) {
        if (jqavh != null) {
            this.eLbhX59K = jqavh.aXYSYCVY(f10);
        }
        if (jqavh2 != null) {
            this.zDWsfFRp = jqavh2.aXYSYCVY(f10);
        }
    }

    public void osx7Pl0E(JQAVH jqavh, JQAVH jqavh2, float f10) {
        if (jqavh != null) {
            this.eszJ2B0a = jqavh.aXYSYCVY(f10);
        }
        if (jqavh2 != null) {
            this.aXYSYCVY = jqavh2.aXYSYCVY(f10);
        }
    }

    public void zDWsfFRp(JQAVH jqavh, float f10) {
        if (jqavh != null) {
            this.ivfTYNl = jqavh.aXYSYCVY(f10);
            this.osx7Pl0E = jqavh.eszJ2B0a(f10);
        }
    }
}
