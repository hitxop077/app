package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class D4KLUvX implements IJQvNt {
    public static final D4KLUvX aXYSYCVY = new D4KLUvX();
    public static final boolean eLbhX59K = false;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements CuakH3s9 {
        public final Magnifier eszJ2B0a;

        public MY3jR(Magnifier magnifier) {
            this.eszJ2B0a = magnifier;
        }

        @Override // androidx.compose.foundation.CuakH3s9
        public long aXYSYCVY() {
            return fxz8mb.O5Z56VT6.eszJ2B0a(this.eszJ2B0a.getWidth(), this.eszJ2B0a.getHeight());
        }

        @Override // androidx.compose.foundation.CuakH3s9
        public void dismiss() {
            this.eszJ2B0a.dismiss();
        }

        @Override // androidx.compose.foundation.CuakH3s9
        public void eLbhX59K(long j10, long j11, float f10) {
            this.eszJ2B0a.show(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10));
        }

        public final Magnifier eszJ2B0a() {
            return this.eszJ2B0a;
        }

        @Override // androidx.compose.foundation.CuakH3s9
        public void zDWsfFRp() {
            this.eszJ2B0a.update();
        }
    }

    @Override // androidx.compose.foundation.IJQvNt
    public boolean aXYSYCVY() {
        return eLbhX59K;
    }

    @Override // androidx.compose.foundation.IJQvNt
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public MY3jR eszJ2B0a(View view, boolean z10, long j10, float f10, float f11, boolean z11, fxz8mb.LNd998w lNd998w, float f12) {
        return new MY3jR(new Magnifier(view));
    }
}
