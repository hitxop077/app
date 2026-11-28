package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class IMpOqqn {
    public final CopyOnWriteArrayList aXYSYCVY = new CopyOnWriteArrayList();
    public final Map eLbhX59K = new HashMap();
    public final Runnable eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public androidx.lifecycle.XR9Xco aXYSYCVY;
        public final androidx.lifecycle.VI3TfJlk eszJ2B0a;

        public MY3jR(androidx.lifecycle.VI3TfJlk vI3TfJlk, androidx.lifecycle.XR9Xco xR9Xco) {
            this.eszJ2B0a = vI3TfJlk;
            this.aXYSYCVY = xR9Xco;
            vI3TfJlk.eszJ2B0a(xR9Xco);
        }

        public void eszJ2B0a() {
            this.eszJ2B0a.zDWsfFRp(this.aXYSYCVY);
            this.aXYSYCVY = null;
        }
    }

    public IMpOqqn(Runnable runnable) {
        this.eszJ2B0a = runnable;
    }

    public static /* synthetic */ void aXYSYCVY(IMpOqqn iMpOqqn, AliKj1I aliKj1I, androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
        iMpOqqn.getClass();
        if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY) {
            iMpOqqn.zPJpxWz(aliKj1I);
        }
    }

    public static /* synthetic */ void eszJ2B0a(IMpOqqn iMpOqqn, androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst, AliKj1I aliKj1I, androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
        iMpOqqn.getClass();
        if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.upTo(aAnYcst)) {
            iMpOqqn.eLbhX59K(aliKj1I);
            return;
        }
        if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY) {
            iMpOqqn.zPJpxWz(aliKj1I);
        } else if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.downFrom(aAnYcst)) {
            iMpOqqn.aXYSYCVY.remove(aliKj1I);
            iMpOqqn.eszJ2B0a.run();
        }
    }

    public void dUI84(Menu menu) {
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            ((AliKj1I) it2.next()).aXYSYCVY(menu);
        }
    }

    public void eLbhX59K(AliKj1I aliKj1I) {
        this.aXYSYCVY.add(aliKj1I);
        this.eszJ2B0a.run();
    }

    public void ivfTYNl(final AliKj1I aliKj1I, androidx.lifecycle.RkdvoZ rkdvoZ, final androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst) {
        androidx.lifecycle.VI3TfJlk lifecycle = rkdvoZ.getLifecycle();
        MY3jR mY3jR = (MY3jR) this.eLbhX59K.remove(aliKj1I);
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
        this.eLbhX59K.put(aliKj1I, new MY3jR(lifecycle, new androidx.lifecycle.XR9Xco() { // from class: androidx.core.view.LksRT6
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ2, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR2) {
                IMpOqqn.eszJ2B0a(this.njNibPNp, aAnYcst, aliKj1I, rkdvoZ2, mY3jR2);
            }
        }));
    }

    public boolean oZ7qYn(MenuItem menuItem) {
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            if (((AliKj1I) it2.next()).zDWsfFRp(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void osx7Pl0E(Menu menu, MenuInflater menuInflater) {
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            ((AliKj1I) it2.next()).eszJ2B0a(menu, menuInflater);
        }
    }

    public void rjljd6i(Menu menu) {
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            ((AliKj1I) it2.next()).eLbhX59K(menu);
        }
    }

    public void zDWsfFRp(final AliKj1I aliKj1I, androidx.lifecycle.RkdvoZ rkdvoZ) {
        eLbhX59K(aliKj1I);
        androidx.lifecycle.VI3TfJlk lifecycle = rkdvoZ.getLifecycle();
        MY3jR mY3jR = (MY3jR) this.eLbhX59K.remove(aliKj1I);
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
        this.eLbhX59K.put(aliKj1I, new MY3jR(lifecycle, new androidx.lifecycle.XR9Xco() { // from class: androidx.core.view.RkdvoZ
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ2, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR2) {
                IMpOqqn.aXYSYCVY(this.njNibPNp, aliKj1I, rkdvoZ2, mY3jR2);
            }
        }));
    }

    public void zPJpxWz(AliKj1I aliKj1I) {
        this.aXYSYCVY.remove(aliKj1I);
        MY3jR mY3jR = (MY3jR) this.eLbhX59K.remove(aliKj1I);
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
        this.eszJ2B0a.run();
    }
}
