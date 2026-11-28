package androidx.core.view;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public MY3jR aXYSYCVY;
    public InterfaceC0576AAnYcst eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: androidx.core.view.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0576AAnYcst {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(boolean z10);
    }

    public AAnYcst(Context context) {
        this.eszJ2B0a = context;
    }

    public boolean aXYSYCVY() {
        return false;
    }

    public abstract boolean eLbhX59K();

    public Context eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public View ivfTYNl(MenuItem menuItem) {
        return zDWsfFRp();
    }

    public abstract boolean oZ7qYn();

    public abstract boolean osx7Pl0E();

    public void q1ORKN(InterfaceC0576AAnYcst interfaceC0576AAnYcst) {
        this.eLbhX59K = interfaceC0576AAnYcst;
    }

    public void qLLw0g(MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    public void rjljd6i() {
        if (this.eLbhX59K == null || !oZ7qYn()) {
            return;
        }
        this.eLbhX59K.onActionProviderVisibilityChanged(eLbhX59K());
    }

    public void uTIfLNK0(boolean z10) {
        MY3jR mY3jR = this.aXYSYCVY;
        if (mY3jR != null) {
            mY3jR.aXYSYCVY(z10);
        }
    }

    public abstract View zDWsfFRp();

    public void zPJpxWz() {
        this.eLbhX59K = null;
        this.aXYSYCVY = null;
    }

    public void dUI84(SubMenu subMenu) {
    }
}
