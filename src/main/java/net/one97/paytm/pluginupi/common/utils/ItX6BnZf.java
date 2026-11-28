package net.one97.paytm.pluginupi.common.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.Snackbar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class ItX6BnZf {
    public Snackbar dUI84;
    public final LayoutInflater eszJ2B0a;
    public Snackbar.SnackbarLayout oZ7qYn;
    public View zDWsfFRp;
    public RFQ3AA8 ivfTYNl = RFQ3AA8.LONG;
    public int eLbhX59K = -1;
    public int aXYSYCVY = -1;
    public boolean osx7Pl0E = true;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends RuntimeException {
        public AAnYcst(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewTreeObserver.OnPreDrawListener {
        public MY3jR() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ItX6BnZf.this.oZ7qYn.getViewTreeObserver().removeOnPreDrawListener(this);
            ((CoordinatorLayout.LayoutParams) ItX6BnZf.this.oZ7qYn.getLayoutParams()).setBehavior(null);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        INDEFINITE,
        SHORT,
        LONG
    }

    public ItX6BnZf(Context context) {
        this.eszJ2B0a = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public static ItX6BnZf aXYSYCVY(Context context) {
        return new ItX6BnZf(context);
    }

    public View dUI84() {
        return this.zDWsfFRp;
    }

    public ItX6BnZf eLbhX59K(int i10) {
        this.eLbhX59K = i10;
        return this;
    }

    public void ivfTYNl() {
        Snackbar snackbar = this.dUI84;
        if (snackbar != null) {
            snackbar.eImdmIyv();
        }
    }

    public ItX6BnZf oZ7qYn(int i10) {
        this.aXYSYCVY = i10;
        return this;
    }

    public ItX6BnZf osx7Pl0E(RFQ3AA8 rfq3aa8) {
        this.ivfTYNl = rfq3aa8;
        return this;
    }

    public void rjljd6i() {
        this.dUI84.kOOHmYh();
    }

    public ItX6BnZf zDWsfFRp(View view) {
        if (view == null) {
            throw new AAnYcst("view can not be null");
        }
        if (this.aXYSYCVY == -1) {
            throw new AAnYcst("layout must be setted");
        }
        int iOrdinal = this.ivfTYNl.ordinal();
        if (iOrdinal == 0) {
            this.dUI84 = Snackbar.e13FQ6(view, "", -2);
        } else if (iOrdinal == 1) {
            this.dUI84 = Snackbar.e13FQ6(view, "", -1);
        } else if (iOrdinal == 2) {
            this.dUI84 = Snackbar.e13FQ6(view, "", 0);
        }
        Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) this.dUI84.egsKh();
        this.oZ7qYn = snackbarLayout;
        ViewGroup.LayoutParams layoutParams = snackbarLayout.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            ((CoordinatorLayout.LayoutParams) layoutParams).gravity = 48;
        } else {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 48;
        }
        this.dUI84.egsKh().setLayoutParams(layoutParams);
        this.oZ7qYn.setLayoutParams(layoutParams);
        if (!this.osx7Pl0E) {
            this.oZ7qYn.getViewTreeObserver().addOnPreDrawListener(new MY3jR());
        }
        this.oZ7qYn.setPadding(0, 0, 0, 0);
        int i10 = this.eLbhX59K;
        if (i10 != -1) {
            this.oZ7qYn.setBackgroundResource(i10);
        }
        ((TextView) this.oZ7qYn.findViewById(p363lp.N1vNRFSd.snackbar_text)).setVisibility(4);
        ((TextView) this.oZ7qYn.findViewById(p363lp.N1vNRFSd.snackbar_action)).setVisibility(4);
        View viewInflate = this.eszJ2B0a.inflate(this.aXYSYCVY, (ViewGroup) null);
        this.zDWsfFRp = viewInflate;
        this.oZ7qYn.addView(viewInflate, 0);
        return this;
    }

    public ItX6BnZf zPJpxWz(boolean z10) {
        this.osx7Pl0E = z10;
        return this;
    }
}
