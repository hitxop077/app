package w1kfa9;

import n6gcj6.sMYe.vCeOCsg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class Qx6rZux1 implements nuw20tz.QeEV5ji {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public float eszJ2B0a;
    public float zDWsfFRp;

    public Qx6rZux1(float f10, float f11) {
        this.aXYSYCVY = f10;
        this.eLbhX59K = f11;
    }

    @Override // nuw20tz.QeEV5ji
    public float aXYSYCVY() {
        return this.zDWsfFRp;
    }

    @Override // nuw20tz.QeEV5ji
    public float eLbhX59K() {
        return this.eLbhX59K;
    }

    @Override // nuw20tz.QeEV5ji
    public float eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public void ivfTYNl(float f10) {
        if (f10 <= 1.0f && f10 >= 0.0f) {
            this.zDWsfFRp = f10;
            this.eszJ2B0a = androidx.camera.core.impl.LNd998w.fk0tr(f10, this.eLbhX59K, this.aXYSYCVY);
        } else {
            throw new IllegalArgumentException("Requested linearZoom " + f10 + " is not within valid range [0..1]");
        }
    }

    @Override // nuw20tz.QeEV5ji
    public float zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public void osx7Pl0E(float f10) {
        float f11 = this.aXYSYCVY;
        if (f10 <= f11) {
            float f12 = this.eLbhX59K;
            if (f10 >= f12) {
                this.eszJ2B0a = f10;
                this.zDWsfFRp = androidx.camera.core.impl.LNd998w.jdF33N(f10, f12, f11);
                return;
            }
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f10 + " is not within valid range [" + this.eLbhX59K + vCeOCsg.NExX + this.aXYSYCVY + "]");
    }
}
