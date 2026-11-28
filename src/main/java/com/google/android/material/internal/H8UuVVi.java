package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class H8UuVVi {
    public qphrm.LNd998w dUI84;
    public float eLbhX59K;
    public float zDWsfFRp;
    public final TextPaint eszJ2B0a = new TextPaint(1);
    public final qphrm.XbU7b aXYSYCVY = new MY3jR();
    public boolean ivfTYNl = true;
    public WeakReference osx7Pl0E = new WeakReference(null);

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends qphrm.XbU7b {
        public MY3jR() {
        }

        @Override // qphrm.XbU7b
        public void aXYSYCVY(Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            H8UuVVi.this.ivfTYNl = true;
            AAnYcst aAnYcst = (AAnYcst) H8UuVVi.this.osx7Pl0E.get();
            if (aAnYcst != null) {
                aAnYcst.eszJ2B0a();
            }
        }

        @Override // qphrm.XbU7b
        public void eszJ2B0a(int i10) {
            H8UuVVi.this.ivfTYNl = true;
            AAnYcst aAnYcst = (AAnYcst) H8UuVVi.this.osx7Pl0E.get();
            if (aAnYcst != null) {
                aAnYcst.eszJ2B0a();
            }
        }
    }

    public H8UuVVi(AAnYcst aAnYcst) {
        zPJpxWz(aAnYcst);
    }

    public TextPaint dUI84() {
        return this.eszJ2B0a;
    }

    public final float eLbhX59K(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.eszJ2B0a.getFontMetrics().ascent);
    }

    public qphrm.LNd998w ivfTYNl() {
        return this.dUI84;
    }

    public float oZ7qYn(String str) {
        if (!this.ivfTYNl) {
            return this.eLbhX59K;
        }
        rjljd6i(str);
        return this.eLbhX59K;
    }

    public float osx7Pl0E(String str) {
        if (!this.ivfTYNl) {
            return this.zDWsfFRp;
        }
        rjljd6i(str);
        return this.zDWsfFRp;
    }

    public void q1ORKN(boolean z10) {
        this.ivfTYNl = z10;
    }

    public void qLLw0g(qphrm.LNd998w lNd998w, Context context) {
        if (this.dUI84 != lNd998w) {
            this.dUI84 = lNd998w;
            if (lNd998w != null) {
                lNd998w.yxejkub(context, this.eszJ2B0a, this.aXYSYCVY);
                AAnYcst aAnYcst = (AAnYcst) this.osx7Pl0E.get();
                if (aAnYcst != null) {
                    this.eszJ2B0a.drawableState = aAnYcst.getState();
                }
                lNd998w.uYRSwDm(context, this.eszJ2B0a, this.aXYSYCVY);
                this.ivfTYNl = true;
            }
            AAnYcst aAnYcst2 = (AAnYcst) this.osx7Pl0E.get();
            if (aAnYcst2 != null) {
                aAnYcst2.eszJ2B0a();
                aAnYcst2.onStateChange(aAnYcst2.getState());
            }
        }
    }

    public final void rjljd6i(String str) {
        this.eLbhX59K = zDWsfFRp(str);
        this.zDWsfFRp = eLbhX59K(str);
        this.ivfTYNl = false;
    }

    public void uTIfLNK0(boolean z10) {
        this.ivfTYNl = z10;
    }

    public void uYRSwDm(Context context) {
        this.dUI84.uYRSwDm(context, this.eszJ2B0a, this.aXYSYCVY);
    }

    public final float zDWsfFRp(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.eszJ2B0a.measureText(charSequence, 0, charSequence.length());
    }

    public void zPJpxWz(AAnYcst aAnYcst) {
        this.osx7Pl0E = new WeakReference(aAnYcst);
    }
}
