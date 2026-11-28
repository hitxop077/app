package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.MenuPopupWindow;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI extends w21gkqr.LNd998w implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, HicDZW, View.OnKeyListener {
    public static final int gzG2nSGx = phbrmr.W7Cnq5.abc_popup_menu_item_layout;
    public View bBHqyf;
    public HicDZW.MY3jR cOkM2;
    public PopupWindow.OnDismissListener ca3iT;
    public final MenuPopupWindow dNE3s;
    public final int fdmP9GD;
    public final N1vNRFSd gmzPK;
    public boolean lw3QOa;
    public boolean nhkrxQ;
    public final int pz7TsV;
    public int qLTwSRg;
    public ViewTreeObserver sRtu3PUY;
    public final Context vo5p9AUA;
    public final int vskcqLTQ;
    public final boolean xINpNt2d;
    public View xnFvJEz;
    public boolean ytgMq;
    public final LNd998w zYD7SXW6;
    public final ViewTreeObserver.OnGlobalLayoutListener i2VlO = new MY3jR();
    public final View.OnAttachStateChangeListener zigsCJW = new AAnYcst();
    public int kEFka3 = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewTreeObserver.OnGlobalLayoutListener {
        public MY3jR() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!Lx1jI.this.aXYSYCVY() || Lx1jI.this.dNE3s.eTQUrp()) {
                return;
            }
            View view = Lx1jI.this.xnFvJEz;
            if (view == null || !view.isShown()) {
                Lx1jI.this.dismiss();
            } else {
                Lx1jI.this.dNE3s.show();
            }
        }
    }

    public Lx1jI(Context context, N1vNRFSd n1vNRFSd, View view, int i10, int i11, boolean z10) {
        this.vo5p9AUA = context;
        this.gmzPK = n1vNRFSd;
        this.xINpNt2d = z10;
        this.zYD7SXW6 = new LNd998w(n1vNRFSd, LayoutInflater.from(context), z10, gzG2nSGx);
        this.vskcqLTQ = i10;
        this.pz7TsV = i11;
        Resources resources = context.getResources();
        this.fdmP9GD = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(phbrmr.LNd998w.abc_config_prefDialogWidth));
        this.bBHqyf = view;
        this.dNE3s = new MenuPopupWindow(context, null, i10, i11);
        n1vNRFSd.eLbhX59K(this, context);
    }

    @Override // w21gkqr.XbU7b
    public boolean aXYSYCVY() {
        return !this.ytgMq && this.dNE3s.aXYSYCVY();
    }

    @Override // w21gkqr.LNd998w
    public void bsO5Vo(PopupWindow.OnDismissListener onDismissListener) {
        this.ca3iT = onDismissListener;
    }

    @Override // w21gkqr.LNd998w
    public void c1pvtY(int i10) {
        this.dNE3s.ivfTYNl(i10);
    }

    @Override // w21gkqr.XbU7b
    public void dismiss() {
        if (aXYSYCVY()) {
            this.dNE3s.dismiss();
        }
    }

    public final boolean eTQUrp() {
        View view;
        if (aXYSYCVY()) {
            return true;
        }
        if (this.ytgMq || (view = this.bBHqyf) == null) {
            return false;
        }
        this.xnFvJEz = view;
        this.dNE3s.d3penA(this);
        this.dNE3s.f4bPf(this);
        this.dNE3s.ceTXybVl(true);
        View view2 = this.xnFvJEz;
        boolean z10 = this.sRtu3PUY == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.sRtu3PUY = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.i2VlO);
        }
        view2.addOnAttachStateChangeListener(this.zigsCJW);
        this.dNE3s.wtGiK9b(view2);
        this.dNE3s.fk0tr(this.kEFka3);
        if (!this.lw3QOa) {
            this.qLTwSRg = w21gkqr.LNd998w.mTWLV(this.zYD7SXW6, null, this.vo5p9AUA, this.fdmP9GD);
            this.lw3QOa = true;
        }
        this.dNE3s.gA0EO(this.qLTwSRg);
        this.dNE3s.egsKh(2);
        this.dNE3s.z3luKc(yxejkub());
        this.dNE3s.show();
        ListView listViewZPJpxWz = this.dNE3s.zPJpxWz();
        listViewZPJpxWz.setOnKeyListener(this);
        if (this.nhkrxQ && this.gmzPK.mK94T() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.vo5p9AUA).inflate(phbrmr.W7Cnq5.abc_popup_menu_header_item_layout, (ViewGroup) listViewZPJpxWz, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.gmzPK.mK94T());
            }
            frameLayout.setEnabled(false);
            listViewZPJpxWz.addHeaderView(frameLayout, null, false);
        }
        this.dNE3s.yxejkub(this.zYD7SXW6);
        this.dNE3s.show();
        return true;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void eszJ2B0a(N1vNRFSd n1vNRFSd, boolean z10) {
        if (n1vNRFSd != this.gmzPK) {
            return;
        }
        dismiss();
        HicDZW.MY3jR mY3jR = this.cOkM2;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(n1vNRFSd, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void ivfTYNl(boolean z10) {
        this.lw3QOa = false;
        LNd998w lNd998w = this.zYD7SXW6;
        if (lNd998w != null) {
            lNd998w.notifyDataSetChanged();
        }
    }

    @Override // w21gkqr.LNd998w
    public void n84TFkA9(int i10) {
        this.dNE3s.q1ORKN(i10);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.ytgMq = true;
        this.gmzPK.close();
        ViewTreeObserver viewTreeObserver = this.sRtu3PUY;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.sRtu3PUY = this.xnFvJEz.getViewTreeObserver();
            }
            this.sRtu3PUY.removeGlobalOnLayoutListener(this.i2VlO);
            this.sRtu3PUY = null;
        }
        this.xnFvJEz.removeOnAttachStateChangeListener(this.zigsCJW);
        PopupWindow.OnDismissListener onDismissListener = this.ca3iT;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean osx7Pl0E() {
        return false;
    }

    @Override // w21gkqr.LNd998w
    public void oyaOvpOs(int i10) {
        this.kEFka3 = i10;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean q1ORKN(Bv3FS bv3FS) {
        if (bv3FS.hasVisibleItems()) {
            GU39Hcg gU39Hcg = new GU39Hcg(this.vo5p9AUA, bv3FS, this.xnFvJEz, this.xINpNt2d, this.vskcqLTQ, this.pz7TsV);
            gU39Hcg.zPJpxWz(this.cOkM2);
            gU39Hcg.dUI84(w21gkqr.LNd998w.eImdmIyv(bv3FS));
            gU39Hcg.rjljd6i(this.ca3iT);
            this.ca3iT = null;
            this.gmzPK.ivfTYNl(false);
            int iQLLw0g = this.dNE3s.qLLw0g();
            int iOZ7qYn = this.dNE3s.oZ7qYn();
            if ((Gravity.getAbsoluteGravity(this.kEFka3, this.bBHqyf.getLayoutDirection()) & 7) == 5) {
                iQLLw0g += this.bBHqyf.getWidth();
            }
            if (gU39Hcg.uYRSwDm(iQLLw0g, iOZ7qYn)) {
                HicDZW.MY3jR mY3jR = this.cOkM2;
                if (mY3jR == null) {
                    return true;
                }
                mY3jR.aXYSYCVY(bv3FS);
                return true;
            }
        }
        return false;
    }

    @Override // w21gkqr.LNd998w
    public void rJCQt16(View view) {
        this.bBHqyf = view;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void rjljd6i(HicDZW.MY3jR mY3jR) {
        this.cOkM2 = mY3jR;
    }

    @Override // w21gkqr.LNd998w
    public void rtsRj(boolean z10) {
        this.zYD7SXW6.zDWsfFRp(z10);
    }

    @Override // w21gkqr.LNd998w
    public void sMxPLer(boolean z10) {
        this.nhkrxQ = z10;
    }

    @Override // w21gkqr.XbU7b
    public void show() {
        if (!eTQUrp()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public Parcelable zDWsfFRp() {
        return null;
    }

    @Override // w21gkqr.XbU7b
    public ListView zPJpxWz() {
        return this.dNE3s.zPJpxWz();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnAttachStateChangeListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = Lx1jI.this.sRtu3PUY;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    Lx1jI.this.sRtu3PUY = view.getViewTreeObserver();
                }
                Lx1jI lx1jI = Lx1jI.this;
                lx1jI.sRtu3PUY.removeGlobalOnLayoutListener(lx1jI.i2VlO);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void qLLw0g(Parcelable parcelable) {
    }

    @Override // w21gkqr.LNd998w
    public void uTIfLNK0(N1vNRFSd n1vNRFSd) {
    }
}
