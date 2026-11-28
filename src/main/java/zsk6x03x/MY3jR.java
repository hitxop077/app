package zsk6x03x;

import android.animation.Animator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public Animator eszJ2B0a;

    public void aXYSYCVY() {
        this.eszJ2B0a = null;
    }

    public void eLbhX59K(Animator animator) {
        eszJ2B0a();
        this.eszJ2B0a = animator;
    }

    public void eszJ2B0a() {
        Animator animator = this.eszJ2B0a;
        if (animator != null) {
            animator.cancel();
        }
    }
}
