package androidx.databinding;

import android.view.View;
import android.view.ViewStub;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Gyx10a {
    public VI3TfJlk aXYSYCVY;
    public View eLbhX59K;
    public ViewStub eszJ2B0a;
    public VI3TfJlk ivfTYNl;
    public ViewStub.OnInflateListener osx7Pl0E;
    public ViewStub.OnInflateListener zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewStub.OnInflateListener {
        public MY3jR() {
        }

        @Override // android.view.ViewStub.OnInflateListener
        public void onInflate(ViewStub viewStub, View view) {
            Gyx10a.this.eLbhX59K = view;
            Gyx10a gyx10a = Gyx10a.this;
            gyx10a.ivfTYNl.getClass();
            gyx10a.aXYSYCVY = W7Cnq5.eLbhX59K(null, view, viewStub.getLayoutResource());
            Gyx10a.this.eszJ2B0a = null;
            if (Gyx10a.this.zDWsfFRp != null) {
                Gyx10a.this.zDWsfFRp.onInflate(viewStub, view);
                Gyx10a.this.zDWsfFRp = null;
            }
            Gyx10a.this.ivfTYNl.invalidateAll();
            Gyx10a.this.ivfTYNl.forceExecuteBindings();
        }
    }

    public Gyx10a(ViewStub viewStub) {
        MY3jR mY3jR = new MY3jR();
        this.osx7Pl0E = mY3jR;
        this.eszJ2B0a = viewStub;
        viewStub.setOnInflateListener(mY3jR);
    }

    public VI3TfJlk dUI84() {
        return this.aXYSYCVY;
    }

    public View oZ7qYn() {
        return this.eLbhX59K;
    }

    public void q1ORKN(ViewStub.OnInflateListener onInflateListener) {
        if (this.eszJ2B0a != null) {
            this.zDWsfFRp = onInflateListener;
        }
    }

    public void qLLw0g(VI3TfJlk vI3TfJlk) {
        this.ivfTYNl = vI3TfJlk;
    }

    public ViewStub rjljd6i() {
        return this.eszJ2B0a;
    }

    public boolean zPJpxWz() {
        return this.eLbhX59K != null;
    }
}
