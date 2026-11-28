package j7p73;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public Animatable2.AnimationCallback eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Animatable2.AnimationCallback {
        public MY3jR() {
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationEnd(Drawable drawable) {
            AAnYcst.this.aXYSYCVY(drawable);
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationStart(Drawable drawable) {
            AAnYcst.this.eLbhX59K(drawable);
        }
    }

    public Animatable2.AnimationCallback eszJ2B0a() {
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = new MY3jR();
        }
        return this.eszJ2B0a;
    }

    public void aXYSYCVY(Drawable drawable) {
    }

    public void eLbhX59K(Drawable drawable) {
    }
}
