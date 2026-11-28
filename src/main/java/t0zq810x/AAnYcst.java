package t0zq810x;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public boolean aXYSYCVY = false;
    public int eLbhX59K = 0;
    public final View eszJ2B0a;

    /* JADX WARN: Multi-variable type inference failed */
    public AAnYcst(MY3jR mY3jR) {
        this.eszJ2B0a = (View) mY3jR;
    }

    public int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final void eszJ2B0a() {
        ViewParent parent = this.eszJ2B0a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).dispatchDependentViewsChanged(this.eszJ2B0a);
        }
    }

    public Bundle ivfTYNl() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.aXYSYCVY);
        bundle.putInt("expandedComponentIdHint", this.eLbhX59K);
        return bundle;
    }

    public void osx7Pl0E(int i10) {
        this.eLbhX59K = i10;
    }

    public void zDWsfFRp(Bundle bundle) {
        this.aXYSYCVY = bundle.getBoolean("expanded", false);
        this.eLbhX59K = bundle.getInt("expandedComponentIdHint", 0);
        if (this.aXYSYCVY) {
            eszJ2B0a();
        }
    }
}
