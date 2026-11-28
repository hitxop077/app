package androidx.compose.foundation;

import android.content.Context;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw extends EdgeEffect {
    public float aXYSYCVY;
    public final float eszJ2B0a;

    public UjGBKKw(Context context) {
        super(context);
        this.eszJ2B0a = fxz8mb.MY3jR.eszJ2B0a(context).wsnPLH(fxz8mb.GU39Hcg.qLLw0g(1));
    }

    public final void eszJ2B0a(float f10) {
        float f11 = this.aXYSYCVY + f10;
        this.aXYSYCVY = f11;
        if (Math.abs(f11) > this.eszJ2B0a) {
            onRelease();
        }
    }

    @Override // android.widget.EdgeEffect
    public void onAbsorb(int i10) {
        this.aXYSYCVY = 0.0f;
        super.onAbsorb(i10);
    }

    @Override // android.widget.EdgeEffect
    public void onPull(float f10, float f11) {
        this.aXYSYCVY = 0.0f;
        super.onPull(f10, f11);
    }

    @Override // android.widget.EdgeEffect
    public void onRelease() {
        this.aXYSYCVY = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public void onPull(float f10) {
        this.aXYSYCVY = 0.0f;
        super.onPull(f10);
    }
}
