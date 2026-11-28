package h7sblt;

import android.graphics.PointF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public final PointF aXYSYCVY;
    public final PointF eLbhX59K;
    public final PointF eszJ2B0a;

    public MY3jR() {
        this.eszJ2B0a = new PointF();
        this.aXYSYCVY = new PointF();
        this.eLbhX59K = new PointF();
    }

    public PointF aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public PointF eLbhX59K() {
        return this.eLbhX59K;
    }

    public PointF eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public void ivfTYNl(float f10, float f11) {
        this.aXYSYCVY.set(f10, f11);
    }

    public void osx7Pl0E(float f10, float f11) {
        this.eLbhX59K.set(f10, f11);
    }

    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.eLbhX59K.x), Float.valueOf(this.eLbhX59K.y), Float.valueOf(this.eszJ2B0a.x), Float.valueOf(this.eszJ2B0a.y), Float.valueOf(this.aXYSYCVY.x), Float.valueOf(this.aXYSYCVY.y));
    }

    public void zDWsfFRp(float f10, float f11) {
        this.eszJ2B0a.set(f10, f11);
    }

    public MY3jR(PointF pointF, PointF pointF2, PointF pointF3) {
        this.eszJ2B0a = pointF;
        this.aXYSYCVY = pointF2;
        this.eLbhX59K = pointF3;
    }
}
