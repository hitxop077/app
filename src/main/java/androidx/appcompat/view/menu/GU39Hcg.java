package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.core.view.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg {
    public final N1vNRFSd aXYSYCVY;
    public int dUI84;
    public final boolean eLbhX59K;
    public final Context eszJ2B0a;
    public final int ivfTYNl;
    public boolean oZ7qYn;
    public View osx7Pl0E;
    public final PopupWindow.OnDismissListener q1ORKN;
    public PopupWindow.OnDismissListener qLLw0g;
    public HicDZW.MY3jR rjljd6i;
    public final int zDWsfFRp;
    public w21gkqr.LNd998w zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PopupWindow.OnDismissListener {
        public MY3jR() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            GU39Hcg.this.ivfTYNl();
        }
    }

    public GU39Hcg(Context context, N1vNRFSd n1vNRFSd, View view, boolean z10, int i10) {
        this(context, n1vNRFSd, view, z10, i10, 0);
    }

    public void aXYSYCVY() {
        if (zDWsfFRp()) {
            this.zPJpxWz.dismiss();
        }
    }

    public void dUI84(boolean z10) {
        this.oZ7qYn = z10;
        w21gkqr.LNd998w lNd998w = this.zPJpxWz;
        if (lNd998w != null) {
            lNd998w.rtsRj(z10);
        }
    }

    public w21gkqr.LNd998w eLbhX59K() {
        if (this.zPJpxWz == null) {
            this.zPJpxWz = eszJ2B0a();
        }
        return this.zPJpxWz;
    }

    public final w21gkqr.LNd998w eszJ2B0a() {
        Display defaultDisplay = ((WindowManager) this.eszJ2B0a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        w21gkqr.LNd998w aAnYcst = Math.min(point.x, point.y) >= this.eszJ2B0a.getResources().getDimensionPixelSize(phbrmr.LNd998w.abc_cascading_menus_min_smallest_width) ? new AAnYcst(this.eszJ2B0a, this.osx7Pl0E, this.zDWsfFRp, this.ivfTYNl, this.eLbhX59K) : new Lx1jI(this.eszJ2B0a, this.aXYSYCVY, this.osx7Pl0E, this.zDWsfFRp, this.ivfTYNl, this.eLbhX59K);
        aAnYcst.uTIfLNK0(this.aXYSYCVY);
        aAnYcst.bsO5Vo(this.q1ORKN);
        aAnYcst.rJCQt16(this.osx7Pl0E);
        aAnYcst.rjljd6i(this.rjljd6i);
        aAnYcst.rtsRj(this.oZ7qYn);
        aAnYcst.oyaOvpOs(this.dUI84);
        return aAnYcst;
    }

    public void ivfTYNl() {
        this.zPJpxWz = null;
        PopupWindow.OnDismissListener onDismissListener = this.qLLw0g;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void oZ7qYn(int i10) {
        this.dUI84 = i10;
    }

    public void osx7Pl0E(View view) {
        this.osx7Pl0E = view;
    }

    public final void q1ORKN(int i10, int i11, boolean z10, boolean z11) {
        w21gkqr.LNd998w lNd998wELbhX59K = eLbhX59K();
        lNd998wELbhX59K.sMxPLer(z11);
        if (z10) {
            if ((AXWzg4r.aXYSYCVY(this.dUI84, this.osx7Pl0E.getLayoutDirection()) & 7) == 5) {
                i10 -= this.osx7Pl0E.getWidth();
            }
            lNd998wELbhX59K.n84TFkA9(i10);
            lNd998wELbhX59K.c1pvtY(i11);
            int i12 = (int) ((this.eszJ2B0a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            lNd998wELbhX59K.jAM6dcNA(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        lNd998wELbhX59K.show();
    }

    public void qLLw0g() {
        if (!uTIfLNK0()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public void rjljd6i(PopupWindow.OnDismissListener onDismissListener) {
        this.qLLw0g = onDismissListener;
    }

    public boolean uTIfLNK0() {
        if (zDWsfFRp()) {
            return true;
        }
        if (this.osx7Pl0E == null) {
            return false;
        }
        q1ORKN(0, 0, false, false);
        return true;
    }

    public boolean uYRSwDm(int i10, int i11) {
        if (zDWsfFRp()) {
            return true;
        }
        if (this.osx7Pl0E == null) {
            return false;
        }
        q1ORKN(i10, i11, true, true);
        return true;
    }

    public boolean zDWsfFRp() {
        w21gkqr.LNd998w lNd998w = this.zPJpxWz;
        return lNd998w != null && lNd998w.aXYSYCVY();
    }

    public void zPJpxWz(HicDZW.MY3jR mY3jR) {
        this.rjljd6i = mY3jR;
        w21gkqr.LNd998w lNd998w = this.zPJpxWz;
        if (lNd998w != null) {
            lNd998w.rjljd6i(mY3jR);
        }
    }

    public GU39Hcg(Context context, N1vNRFSd n1vNRFSd, View view, boolean z10, int i10, int i11) {
        this.dUI84 = 8388611;
        this.q1ORKN = new MY3jR();
        this.eszJ2B0a = context;
        this.aXYSYCVY = n1vNRFSd;
        this.osx7Pl0E = view;
        this.eLbhX59K = z10;
        this.zDWsfFRp = i10;
        this.ivfTYNl = i11;
    }
}
