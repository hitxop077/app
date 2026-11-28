package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.ItX6BnZf;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.AXWzg4r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends w21gkqr.LNd998w implements HicDZW, View.OnKeyListener, PopupWindow.OnDismissListener {
    public static final int egwiL = phbrmr.W7Cnq5.abc_cascading_menu_item_layout;
    public boolean aunfN;
    public ViewTreeObserver c7YX1WU9;
    public View cOkM2;
    public final boolean fdmP9GD;
    public final int gmzPK;
    public boolean jac3rpKK;
    public int kEFka3;
    public boolean lw3QOa;
    public HicDZW.MY3jR lxTJQA;
    public int nhkrxQ;
    public boolean qLTwSRg;
    public View sRtu3PUY;
    public PopupWindow.OnDismissListener unpHX;
    public final Context vo5p9AUA;
    public final Handler vskcqLTQ;
    public final int xINpNt2d;
    public final int zYD7SXW6;
    public final List pz7TsV = new ArrayList();
    public final List dNE3s = new ArrayList();
    public final ViewTreeObserver.OnGlobalLayoutListener i2VlO = new MY3jR();
    public final View.OnAttachStateChangeListener zigsCJW = new ViewOnAttachStateChangeListenerC0288AAnYcst();
    public final ItX6BnZf ca3iT = new RFQ3AA8();
    public int bBHqyf = 0;
    public int xnFvJEz = 0;
    public boolean gzG2nSGx = false;
    public int ytgMq = gA0EO();

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public final N1vNRFSd aXYSYCVY;
        public final int eLbhX59K;
        public final MenuPopupWindow eszJ2B0a;

        public LNd998w(MenuPopupWindow menuPopupWindow, N1vNRFSd n1vNRFSd, int i10) {
            this.eszJ2B0a = menuPopupWindow;
            this.aXYSYCVY = n1vNRFSd;
            this.eLbhX59K = i10;
        }

        public ListView eszJ2B0a() {
            return this.eszJ2B0a.zPJpxWz();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewTreeObserver.OnGlobalLayoutListener {
        public MY3jR() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!AAnYcst.this.aXYSYCVY() || AAnYcst.this.dNE3s.size() <= 0 || ((LNd998w) AAnYcst.this.dNE3s.get(0)).eszJ2B0a.eTQUrp()) {
                return;
            }
            View view = AAnYcst.this.sRtu3PUY;
            if (view == null || !view.isShown()) {
                AAnYcst.this.dismiss();
                return;
            }
            Iterator it2 = AAnYcst.this.dNE3s.iterator();
            while (it2.hasNext()) {
                ((LNd998w) it2.next()).eszJ2B0a.show();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements ItX6BnZf {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public final /* synthetic */ N1vNRFSd gmzPK;
            public final /* synthetic */ LNd998w njNibPNp;
            public final /* synthetic */ MenuItem vo5p9AUA;

            public MY3jR(LNd998w lNd998w, MenuItem menuItem, N1vNRFSd n1vNRFSd) {
                this.njNibPNp = lNd998w;
                this.vo5p9AUA = menuItem;
                this.gmzPK = n1vNRFSd;
            }

            @Override // java.lang.Runnable
            public void run() {
                LNd998w lNd998w = this.njNibPNp;
                if (lNd998w != null) {
                    AAnYcst.this.jac3rpKK = true;
                    lNd998w.aXYSYCVY.ivfTYNl(false);
                    AAnYcst.this.jac3rpKK = false;
                }
                if (this.vo5p9AUA.isEnabled() && this.vo5p9AUA.hasSubMenu()) {
                    this.gmzPK.aNB31q(this.vo5p9AUA, 4);
                }
            }
        }

        public RFQ3AA8() {
        }

        @Override // androidx.appcompat.widget.ItX6BnZf
        public void eLbhX59K(N1vNRFSd n1vNRFSd, MenuItem menuItem) {
            AAnYcst.this.vskcqLTQ.removeCallbacksAndMessages(null);
            int size = AAnYcst.this.dNE3s.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (n1vNRFSd == ((LNd998w) AAnYcst.this.dNE3s.get(i10)).aXYSYCVY) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            AAnYcst.this.vskcqLTQ.postAtTime(new MY3jR(i11 < AAnYcst.this.dNE3s.size() ? (LNd998w) AAnYcst.this.dNE3s.get(i11) : null, menuItem, n1vNRFSd), n1vNRFSd, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.ItX6BnZf
        public void rjljd6i(N1vNRFSd n1vNRFSd, MenuItem menuItem) {
            AAnYcst.this.vskcqLTQ.removeCallbacksAndMessages(n1vNRFSd);
        }
    }

    public AAnYcst(Context context, View view, int i10, int i11, boolean z10) {
        this.vo5p9AUA = context;
        this.cOkM2 = view;
        this.zYD7SXW6 = i10;
        this.xINpNt2d = i11;
        this.fdmP9GD = z10;
        Resources resources = context.getResources();
        this.gmzPK = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(phbrmr.LNd998w.abc_config_prefDialogWidth));
        this.vskcqLTQ = new Handler();
    }

    @Override // w21gkqr.XbU7b
    public boolean aXYSYCVY() {
        return this.dNE3s.size() > 0 && ((LNd998w) this.dNE3s.get(0)).eszJ2B0a.aXYSYCVY();
    }

    @Override // w21gkqr.LNd998w
    public void bsO5Vo(PopupWindow.OnDismissListener onDismissListener) {
        this.unpHX = onDismissListener;
    }

    @Override // w21gkqr.LNd998w
    public void c1pvtY(int i10) {
        this.qLTwSRg = true;
        this.nhkrxQ = i10;
    }

    @Override // w21gkqr.XbU7b
    public void dismiss() {
        int size = this.dNE3s.size();
        if (size > 0) {
            LNd998w[] lNd998wArr = (LNd998w[]) this.dNE3s.toArray(new LNd998w[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                LNd998w lNd998w = lNd998wArr[i10];
                if (lNd998w.eszJ2B0a.aXYSYCVY()) {
                    lNd998w.eszJ2B0a.dismiss();
                }
            }
        }
    }

    public final MenuPopupWindow eTQUrp() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.vo5p9AUA, null, this.zYD7SXW6, this.xINpNt2d);
        menuPopupWindow.hOK23P5(this.ca3iT);
        menuPopupWindow.f4bPf(this);
        menuPopupWindow.d3penA(this);
        menuPopupWindow.wtGiK9b(this.cOkM2);
        menuPopupWindow.fk0tr(this.xnFvJEz);
        menuPopupWindow.ceTXybVl(true);
        menuPopupWindow.egsKh(2);
        return menuPopupWindow;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void eszJ2B0a(N1vNRFSd n1vNRFSd, boolean z10) {
        int iNyeBEo = nyeBEo(n1vNRFSd);
        if (iNyeBEo < 0) {
            return;
        }
        int i10 = iNyeBEo + 1;
        if (i10 < this.dNE3s.size()) {
            ((LNd998w) this.dNE3s.get(i10)).aXYSYCVY.ivfTYNl(false);
        }
        LNd998w lNd998w = (LNd998w) this.dNE3s.remove(iNyeBEo);
        lNd998w.aXYSYCVY.m7KrVcu(this);
        if (this.jac3rpKK) {
            lNd998w.eszJ2B0a.rrOpSI(null);
            lNd998w.eszJ2B0a.jdF33N(0);
        }
        lNd998w.eszJ2B0a.dismiss();
        int size = this.dNE3s.size();
        if (size > 0) {
            this.ytgMq = ((LNd998w) this.dNE3s.get(size - 1)).eLbhX59K;
        } else {
            this.ytgMq = gA0EO();
        }
        if (size != 0) {
            if (z10) {
                ((LNd998w) this.dNE3s.get(0)).aXYSYCVY.ivfTYNl(false);
                return;
            }
            return;
        }
        dismiss();
        HicDZW.MY3jR mY3jR = this.lxTJQA;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(n1vNRFSd, true);
        }
        ViewTreeObserver viewTreeObserver = this.c7YX1WU9;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.c7YX1WU9.removeGlobalOnLayoutListener(this.i2VlO);
            }
            this.c7YX1WU9 = null;
        }
        this.sRtu3PUY.removeOnAttachStateChangeListener(this.zigsCJW);
        this.unpHX.onDismiss();
    }

    public final int fk0tr(int i10) {
        List list = this.dNE3s;
        ListView listViewEszJ2B0a = ((LNd998w) list.get(list.size() - 1)).eszJ2B0a();
        int[] iArr = new int[2];
        listViewEszJ2B0a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.sRtu3PUY.getWindowVisibleDisplayFrame(rect);
        if (this.ytgMq == 1) {
            return (iArr[0] + listViewEszJ2B0a.getWidth()) + i10 > rect.right ? 0 : 1;
        }
        return iArr[0] - i10 < 0 ? 1 : 0;
    }

    public final int gA0EO() {
        return this.cOkM2.getLayoutDirection() == 1 ? 0 : 1;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void ivfTYNl(boolean z10) {
        Iterator it2 = this.dNE3s.iterator();
        while (it2.hasNext()) {
            w21gkqr.LNd998w.mK94T(((LNd998w) it2.next()).eszJ2B0a().getAdapter()).notifyDataSetChanged();
        }
    }

    public final View jdF33N(LNd998w lNd998w, N1vNRFSd n1vNRFSd) {
        androidx.appcompat.view.menu.LNd998w lNd998w2;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemWtGiK9b = wtGiK9b(lNd998w.aXYSYCVY, n1vNRFSd);
        if (menuItemWtGiK9b == null) {
            return null;
        }
        ListView listViewEszJ2B0a = lNd998w.eszJ2B0a();
        ListAdapter adapter = listViewEszJ2B0a.getAdapter();
        int i10 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            lNd998w2 = (androidx.appcompat.view.menu.LNd998w) headerViewListAdapter.getWrappedAdapter();
        } else {
            lNd998w2 = (androidx.appcompat.view.menu.LNd998w) adapter;
            headersCount = 0;
        }
        int count = lNd998w2.getCount();
        while (true) {
            if (i10 >= count) {
                i10 = -1;
                break;
            }
            if (menuItemWtGiK9b == lNd998w2.getItem(i10)) {
                break;
            }
            i10++;
        }
        if (i10 != -1 && (firstVisiblePosition = (i10 + headersCount) - listViewEszJ2B0a.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewEszJ2B0a.getChildCount()) {
            return listViewEszJ2B0a.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    @Override // w21gkqr.LNd998w
    public void n84TFkA9(int i10) {
        this.lw3QOa = true;
        this.kEFka3 = i10;
    }

    public final int nyeBEo(N1vNRFSd n1vNRFSd) {
        int size = this.dNE3s.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (n1vNRFSd == ((LNd998w) this.dNE3s.get(i10)).aXYSYCVY) {
                return i10;
            }
        }
        return -1;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        LNd998w lNd998w;
        int size = this.dNE3s.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                lNd998w = null;
                break;
            }
            lNd998w = (LNd998w) this.dNE3s.get(i10);
            if (!lNd998w.eszJ2B0a.aXYSYCVY()) {
                break;
            } else {
                i10++;
            }
        }
        if (lNd998w != null) {
            lNd998w.aXYSYCVY.ivfTYNl(false);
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
        if (this.bBHqyf != i10) {
            this.bBHqyf = i10;
            this.xnFvJEz = AXWzg4r.aXYSYCVY(i10, this.cOkM2.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean q1ORKN(Bv3FS bv3FS) {
        for (LNd998w lNd998w : this.dNE3s) {
            if (bv3FS == lNd998w.aXYSYCVY) {
                lNd998w.eszJ2B0a().requestFocus();
                return true;
            }
        }
        if (!bv3FS.hasVisibleItems()) {
            return false;
        }
        uTIfLNK0(bv3FS);
        HicDZW.MY3jR mY3jR = this.lxTJQA;
        if (mY3jR != null) {
            mY3jR.aXYSYCVY(bv3FS);
        }
        return true;
    }

    @Override // w21gkqr.LNd998w
    public void rJCQt16(View view) {
        if (this.cOkM2 != view) {
            this.cOkM2 = view;
            this.xnFvJEz = AXWzg4r.aXYSYCVY(this.bBHqyf, view.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void rjljd6i(HicDZW.MY3jR mY3jR) {
        this.lxTJQA = mY3jR;
    }

    @Override // w21gkqr.LNd998w
    public void rtsRj(boolean z10) {
        this.gzG2nSGx = z10;
    }

    @Override // w21gkqr.LNd998w
    public void sMxPLer(boolean z10) {
        this.aunfN = z10;
    }

    @Override // w21gkqr.XbU7b
    public void show() {
        if (aXYSYCVY()) {
            return;
        }
        Iterator it2 = this.pz7TsV.iterator();
        while (it2.hasNext()) {
            z3luKc((N1vNRFSd) it2.next());
        }
        this.pz7TsV.clear();
        View view = this.cOkM2;
        this.sRtu3PUY = view;
        if (view != null) {
            boolean z10 = this.c7YX1WU9 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.c7YX1WU9 = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.i2VlO);
            }
            this.sRtu3PUY.addOnAttachStateChangeListener(this.zigsCJW);
        }
    }

    @Override // w21gkqr.LNd998w
    public void uTIfLNK0(N1vNRFSd n1vNRFSd) {
        n1vNRFSd.eLbhX59K(this, this.vo5p9AUA);
        if (aXYSYCVY()) {
            z3luKc(n1vNRFSd);
        } else {
            this.pz7TsV.add(n1vNRFSd);
        }
    }

    @Override // w21gkqr.LNd998w
    public boolean uYRSwDm() {
        return false;
    }

    public final MenuItem wtGiK9b(N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2) {
        int size = n1vNRFSd.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = n1vNRFSd.getItem(i10);
            if (item.hasSubMenu() && n1vNRFSd2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    public final void z3luKc(N1vNRFSd n1vNRFSd) {
        LNd998w lNd998w;
        View viewJdF33N;
        int i10;
        int i11;
        int i12;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.vo5p9AUA);
        androidx.appcompat.view.menu.LNd998w lNd998w2 = new androidx.appcompat.view.menu.LNd998w(n1vNRFSd, layoutInflaterFrom, this.fdmP9GD, egwiL);
        if (!aXYSYCVY() && this.gzG2nSGx) {
            lNd998w2.zDWsfFRp(true);
        } else if (aXYSYCVY()) {
            lNd998w2.zDWsfFRp(w21gkqr.LNd998w.eImdmIyv(n1vNRFSd));
        }
        int iMTWLV = w21gkqr.LNd998w.mTWLV(lNd998w2, null, this.vo5p9AUA, this.gmzPK);
        MenuPopupWindow menuPopupWindowETQUrp = eTQUrp();
        menuPopupWindowETQUrp.yxejkub(lNd998w2);
        menuPopupWindowETQUrp.gA0EO(iMTWLV);
        menuPopupWindowETQUrp.fk0tr(this.xnFvJEz);
        if (this.dNE3s.size() > 0) {
            List list = this.dNE3s;
            lNd998w = (LNd998w) list.get(list.size() - 1);
            viewJdF33N = jdF33N(lNd998w, n1vNRFSd);
        } else {
            lNd998w = null;
            viewJdF33N = null;
        }
        if (viewJdF33N != null) {
            menuPopupWindowETQUrp.yiLiUsMh(false);
            menuPopupWindowETQUrp.m7KrVcu(null);
            int iFk0tr = fk0tr(iMTWLV);
            boolean z10 = iFk0tr == 1;
            this.ytgMq = iFk0tr;
            if (Build.VERSION.SDK_INT >= 26) {
                menuPopupWindowETQUrp.wtGiK9b(viewJdF33N);
                i11 = 0;
                i10 = 0;
            } else {
                int[] iArr = new int[2];
                this.cOkM2.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewJdF33N.getLocationOnScreen(iArr2);
                if ((this.xnFvJEz & 7) == 5) {
                    iArr[0] = iArr[0] + this.cOkM2.getWidth();
                    iArr2[0] = iArr2[0] + viewJdF33N.getWidth();
                }
                i10 = iArr2[0] - iArr[0];
                i11 = iArr2[1] - iArr[1];
            }
            if ((this.xnFvJEz & 5) == 5) {
                if (z10) {
                    i12 = i10 + iMTWLV;
                } else {
                    iMTWLV = viewJdF33N.getWidth();
                    i12 = i10 - iMTWLV;
                }
            } else if (z10) {
                iMTWLV = viewJdF33N.getWidth();
                i12 = i10 + iMTWLV;
            } else {
                i12 = i10 - iMTWLV;
            }
            menuPopupWindowETQUrp.q1ORKN(i12);
            menuPopupWindowETQUrp.sgXstV(true);
            menuPopupWindowETQUrp.ivfTYNl(i11);
        } else {
            if (this.lw3QOa) {
                menuPopupWindowETQUrp.q1ORKN(this.kEFka3);
            }
            if (this.qLTwSRg) {
                menuPopupWindowETQUrp.ivfTYNl(this.nhkrxQ);
            }
            menuPopupWindowETQUrp.z3luKc(yxejkub());
        }
        this.dNE3s.add(new LNd998w(menuPopupWindowETQUrp, n1vNRFSd, this.ytgMq));
        menuPopupWindowETQUrp.show();
        ListView listViewZPJpxWz = menuPopupWindowETQUrp.zPJpxWz();
        listViewZPJpxWz.setOnKeyListener(this);
        if (lNd998w == null && this.aunfN && n1vNRFSd.mK94T() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(phbrmr.W7Cnq5.abc_popup_menu_header_item_layout, (ViewGroup) listViewZPJpxWz, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(n1vNRFSd.mK94T());
            listViewZPJpxWz.addHeaderView(frameLayout, null, false);
            menuPopupWindowETQUrp.show();
        }
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public Parcelable zDWsfFRp() {
        return null;
    }

    @Override // w21gkqr.XbU7b
    public ListView zPJpxWz() {
        if (this.dNE3s.isEmpty()) {
            return null;
        }
        List list = this.dNE3s;
        return ((LNd998w) list.get(list.size() - 1)).eszJ2B0a();
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class ViewOnAttachStateChangeListenerC0288AAnYcst implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0288AAnYcst() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = AAnYcst.this.c7YX1WU9;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    AAnYcst.this.c7YX1WU9 = view.getViewTreeObserver();
                }
                AAnYcst aAnYcst = AAnYcst.this;
                aAnYcst.c7YX1WU9.removeGlobalOnLayoutListener(aAnYcst.i2VlO);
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
}
