package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AjKBk;
import androidx.core.view.B7egvu;
import androidx.core.view.BcXKTU;
import androidx.core.view.CPitRVD;
import androidx.core.view.ROakya;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LksRT6 extends ActionBar implements ActionBarOverlayLayout.LNd998w {
    public Context aXYSYCVY;
    public boolean bsO5Vo;
    public ActionBarContextView dUI84;
    public nozcevf.GU39Hcg eImdmIyv;
    public Activity eLbhX59K;
    public boolean eTQUrp;
    public Context eszJ2B0a;
    public ActionBarContainer ivfTYNl;
    public boolean jAM6dcNA;
    public boolean mK94T;
    public boolean mTWLV;
    public boolean n84TFkA9;
    public View oZ7qYn;
    public androidx.appcompat.widget.JmXmcSi osx7Pl0E;
    public boolean q1ORKN;
    public ScrollingTabContainerView rjljd6i;
    public boolean sMxPLer;
    public LNd998w uTIfLNK0;
    public nozcevf.AAnYcst uYRSwDm;
    public nozcevf.AAnYcst.MY3jR yxejkub;
    public ActionBarOverlayLayout zDWsfFRp;
    public static final Interpolator gA0EO = new AccelerateInterpolator();
    public static final Interpolator fk0tr = new DecelerateInterpolator();
    public ArrayList zPJpxWz = new ArrayList();
    public int qLLw0g = -1;
    public ArrayList rJCQt16 = new ArrayList();
    public int rtsRj = 0;
    public boolean oyaOvpOs = true;
    public boolean c1pvtY = true;
    public final CPitRVD nyeBEo = new MY3jR();
    public final CPitRVD wtGiK9b = new AAnYcst();
    public final AjKBk jdF33N = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends BcXKTU {
        public AAnYcst() {
        }

        @Override // androidx.core.view.CPitRVD
        public void aXYSYCVY(View view) {
            LksRT6 lksRT6 = LksRT6.this;
            lksRT6.eImdmIyv = null;
            lksRT6.ivfTYNl.requestLayout();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends nozcevf.AAnYcst implements androidx.appcompat.view.menu.N1vNRFSd.MY3jR {
        public WeakReference fdmP9GD;
        public final Context gmzPK;
        public nozcevf.AAnYcst.MY3jR xINpNt2d;
        public final androidx.appcompat.view.menu.N1vNRFSd zYD7SXW6;

        public LNd998w(Context context, nozcevf.AAnYcst.MY3jR mY3jR) {
            this.gmzPK = context;
            this.xINpNt2d = mY3jR;
            androidx.appcompat.view.menu.N1vNRFSd n1vNRFSdJNLC3lHE = new androidx.appcompat.view.menu.N1vNRFSd(context).jNLC3lHE(1);
            this.zYD7SXW6 = n1vNRFSdJNLC3lHE;
            n1vNRFSdJNLC3lHE.bzHsCEa(this);
        }

        @Override // androidx.appcompat.view.menu.N1vNRFSd.MY3jR
        public void aXYSYCVY(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
            if (this.xINpNt2d == null) {
                return;
            }
            qLLw0g();
            LksRT6.this.dUI84.q1ORKN();
        }

        @Override // nozcevf.AAnYcst
        public CharSequence dUI84() {
            return LksRT6.this.dUI84.getSubtitle();
        }

        @Override // nozcevf.AAnYcst
        public void eLbhX59K() {
            LksRT6 lksRT6 = LksRT6.this;
            if (lksRT6.uTIfLNK0 != this) {
                return;
            }
            if (LksRT6.fIz14cTt(lksRT6.n84TFkA9, lksRT6.bsO5Vo, false)) {
                this.xINpNt2d.eszJ2B0a(this);
            } else {
                LksRT6 lksRT7 = LksRT6.this;
                lksRT7.uYRSwDm = this;
                lksRT7.yxejkub = this.xINpNt2d;
            }
            this.xINpNt2d = null;
            LksRT6.this.aNB31q(false);
            LksRT6.this.dUI84.dUI84();
            LksRT6 lksRT8 = LksRT6.this;
            lksRT8.zDWsfFRp.setHideOnContentScrollEnabled(lksRT8.eTQUrp);
            LksRT6.this.uTIfLNK0 = null;
        }

        @Override // androidx.appcompat.view.menu.N1vNRFSd.MY3jR
        public boolean eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, MenuItem menuItem) {
            nozcevf.AAnYcst.MY3jR mY3jR = this.xINpNt2d;
            if (mY3jR != null) {
                return mY3jR.zDWsfFRp(this, menuItem);
            }
            return false;
        }

        @Override // nozcevf.AAnYcst
        public Menu ivfTYNl() {
            return this.zYD7SXW6;
        }

        @Override // nozcevf.AAnYcst
        public void jAM6dcNA(CharSequence charSequence) {
            LksRT6.this.dUI84.setTitle(charSequence);
        }

        @Override // nozcevf.AAnYcst
        public MenuInflater osx7Pl0E() {
            return new nozcevf.W7Cnq5(this.gmzPK);
        }

        public boolean oyaOvpOs() {
            this.zYD7SXW6.gbFHS2();
            try {
                return this.xINpNt2d.aXYSYCVY(this, this.zYD7SXW6);
            } finally {
                this.zYD7SXW6.oFBLnx7();
            }
        }

        @Override // nozcevf.AAnYcst
        public boolean q1ORKN() {
            return LksRT6.this.dUI84.zPJpxWz();
        }

        @Override // nozcevf.AAnYcst
        public void qLLw0g() {
            if (LksRT6.this.uTIfLNK0 != this) {
                return;
            }
            this.zYD7SXW6.gbFHS2();
            try {
                this.xINpNt2d.eLbhX59K(this, this.zYD7SXW6);
            } finally {
                this.zYD7SXW6.oFBLnx7();
            }
        }

        @Override // nozcevf.AAnYcst
        public void rJCQt16(int i10) {
            jAM6dcNA(LksRT6.this.eszJ2B0a.getResources().getString(i10));
        }

        @Override // nozcevf.AAnYcst
        public CharSequence rjljd6i() {
            return LksRT6.this.dUI84.getTitle();
        }

        @Override // nozcevf.AAnYcst
        public void rtsRj(boolean z10) {
            super.rtsRj(z10);
            LksRT6.this.dUI84.setTitleOptional(z10);
        }

        @Override // nozcevf.AAnYcst
        public void uTIfLNK0(View view) {
            LksRT6.this.dUI84.setCustomView(view);
            this.fdmP9GD = new WeakReference(view);
        }

        @Override // nozcevf.AAnYcst
        public void uYRSwDm(int i10) {
            yxejkub(LksRT6.this.eszJ2B0a.getResources().getString(i10));
        }

        @Override // nozcevf.AAnYcst
        public void yxejkub(CharSequence charSequence) {
            LksRT6.this.dUI84.setSubtitle(charSequence);
        }

        @Override // nozcevf.AAnYcst
        public View zDWsfFRp() {
            WeakReference weakReference = this.fdmP9GD;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends BcXKTU {
        public MY3jR() {
        }

        @Override // androidx.core.view.CPitRVD
        public void aXYSYCVY(View view) {
            View view2;
            LksRT6 lksRT6 = LksRT6.this;
            if (lksRT6.oyaOvpOs && (view2 = lksRT6.oZ7qYn) != null) {
                view2.setTranslationY(0.0f);
                LksRT6.this.ivfTYNl.setTranslationY(0.0f);
            }
            LksRT6.this.ivfTYNl.setVisibility(8);
            LksRT6.this.ivfTYNl.setTransitioning(false);
            LksRT6 lksRT7 = LksRT6.this;
            lksRT7.eImdmIyv = null;
            lksRT7.sVizei();
            ActionBarOverlayLayout actionBarOverlayLayout = LksRT6.this.zDWsfFRp;
            if (actionBarOverlayLayout != null) {
                B7egvu.e13FQ6(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements AjKBk {
        public RFQ3AA8() {
        }

        @Override // androidx.core.view.AjKBk
        public void eszJ2B0a(View view) {
            ((View) LksRT6.this.ivfTYNl.getParent()).invalidate();
        }
    }

    public LksRT6(Activity activity, boolean z10) {
        this.eLbhX59K = activity;
        View decorView = activity.getWindow().getDecorView();
        bzHsCEa(decorView);
        if (z10) {
            return;
        }
        this.oZ7qYn = decorView.findViewById(R.id.content);
    }

    public static boolean fIz14cTt(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return (z10 || z11) ? false : true;
    }

    public void aNB31q(boolean z10) {
        ROakya rOakyaOyaOvpOs;
        ROakya rOakyaOsx7Pl0E;
        if (z10) {
            htsFy();
        } else {
            gOqrBax();
        }
        if (!oqgjooY()) {
            if (z10) {
                this.osx7Pl0E.setVisibility(4);
                this.dUI84.setVisibility(0);
                return;
            } else {
                this.osx7Pl0E.setVisibility(0);
                this.dUI84.setVisibility(8);
                return;
            }
        }
        if (z10) {
            rOakyaOsx7Pl0E = this.osx7Pl0E.oyaOvpOs(4, 100L);
            rOakyaOyaOvpOs = this.dUI84.osx7Pl0E(0, 200L);
        } else {
            rOakyaOyaOvpOs = this.osx7Pl0E.oyaOvpOs(0, 200L);
            rOakyaOsx7Pl0E = this.dUI84.osx7Pl0E(8, 100L);
        }
        nozcevf.GU39Hcg gU39Hcg = new nozcevf.GU39Hcg();
        gU39Hcg.zDWsfFRp(rOakyaOsx7Pl0E, rOakyaOyaOvpOs);
        gU39Hcg.oZ7qYn();
    }

    public void akPTh9t(boolean z10) {
        if (z10 && !this.zDWsfFRp.mTWLV()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.eTQUrp = z10;
        this.zDWsfFRp.setHideOnContentScrollEnabled(z10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void bsO5Vo(boolean z10) {
        if (this.q1ORKN) {
            return;
        }
        sMxPLer(z10);
    }

    public final void bzHsCEa(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(phbrmr.XbU7b.decor_content_parent);
        this.zDWsfFRp = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.osx7Pl0E = hOK23P5(view.findViewById(phbrmr.XbU7b.action_bar));
        this.dUI84 = (ActionBarContextView) view.findViewById(phbrmr.XbU7b.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(phbrmr.XbU7b.action_bar_container);
        this.ivfTYNl = actionBarContainer;
        androidx.appcompat.widget.JmXmcSi jmXmcSi = this.osx7Pl0E;
        if (jmXmcSi == null || this.dUI84 == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.eszJ2B0a = jmXmcSi.getContext();
        boolean z10 = (this.osx7Pl0E.uYRSwDm() & 4) != 0;
        if (z10) {
            this.q1ORKN = true;
        }
        nozcevf.MY3jR mY3jRAXYSYCVY = nozcevf.MY3jR.aXYSYCVY(this.eszJ2B0a);
        gA0EO(mY3jRAXYSYCVY.eszJ2B0a() || z10);
        wZvYQ(mY3jRAXYSYCVY.dUI84());
        TypedArray typedArrayObtainStyledAttributes = this.eszJ2B0a.obtainStyledAttributes(null, phbrmr.JQAVH.ActionBar, phbrmr.MY3jR.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(phbrmr.JQAVH.ActionBar_hideOnContentScroll, false)) {
            akPTh9t(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(phbrmr.JQAVH.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            eTQUrp(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void c1pvtY(boolean z10) {
        kOOHmYh(z10 ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void ceTXybVl(CharSequence charSequence) {
        this.osx7Pl0E.jAM6dcNA(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void d3penA(int i10) {
        f4bPf(this.eszJ2B0a.getString(i10));
    }

    public final void dhljW(boolean z10) {
        if (fIz14cTt(this.n84TFkA9, this.bsO5Vo, this.sMxPLer)) {
            if (this.c1pvtY) {
                return;
            }
            this.c1pvtY = true;
            rrOpSI(z10);
            return;
        }
        if (this.c1pvtY) {
            this.c1pvtY = false;
            m7KrVcu(z10);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void eImdmIyv(boolean z10) {
        kOOHmYh(z10 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.LNd998w
    public void eLbhX59K() {
        if (this.bsO5Vo) {
            return;
        }
        this.bsO5Vo = true;
        dhljW(true);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void eTQUrp(float f10) {
        B7egvu.cNOKsX(this.ivfTYNl, f10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void egsKh(boolean z10) {
        nozcevf.GU39Hcg gU39Hcg;
        this.mK94T = z10;
        if (z10 || (gU39Hcg = this.eImdmIyv) == null) {
            return;
        }
        gU39Hcg.eszJ2B0a();
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.LNd998w
    public void eszJ2B0a() {
        if (this.bsO5Vo) {
            this.bsO5Vo = false;
            dhljW(true);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void f4bPf(CharSequence charSequence) {
        this.osx7Pl0E.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void fk0tr(int i10) {
        this.osx7Pl0E.setIcon(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void gA0EO(boolean z10) {
        this.osx7Pl0E.bsO5Vo(z10);
    }

    public final void gOqrBax() {
        if (this.sMxPLer) {
            this.sMxPLer = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.zDWsfFRp;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            dhljW(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final androidx.appcompat.widget.JmXmcSi hOK23P5(View view) {
        if (view instanceof androidx.appcompat.widget.JmXmcSi) {
            return (androidx.appcompat.widget.JmXmcSi) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        sb2.append(view != 0 ? view.getClass().getSimpleName() : p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        throw new IllegalStateException(sb2.toString());
    }

    public final void htsFy() {
        if (this.sMxPLer) {
            return;
        }
        this.sMxPLer = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.zDWsfFRp;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        dhljW(false);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.LNd998w
    public void ivfTYNl(int i10) {
        this.rtsRj = i10;
    }

    public void jNLC3lHE(View view) {
        this.osx7Pl0E.yxejkub(view);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void jdF33N(Drawable drawable) {
        this.osx7Pl0E.rJCQt16(drawable);
    }

    public void kOOHmYh(int i10, int i11) {
        int iUYRSwDm = this.osx7Pl0E.uYRSwDm();
        if ((i11 & 4) != 0) {
            this.q1ORKN = true;
        }
        this.osx7Pl0E.oZ7qYn((i10 & i11) | ((~i11) & iUYRSwDm));
    }

    public void m7KrVcu(boolean z10) {
        View view;
        nozcevf.GU39Hcg gU39Hcg = this.eImdmIyv;
        if (gU39Hcg != null) {
            gU39Hcg.eszJ2B0a();
        }
        if (this.rtsRj != 0 || (!this.mK94T && !z10)) {
            this.nyeBEo.aXYSYCVY(null);
            return;
        }
        this.ivfTYNl.setAlpha(1.0f);
        this.ivfTYNl.setTransitioning(true);
        nozcevf.GU39Hcg gU39Hcg2 = new nozcevf.GU39Hcg();
        float f10 = -this.ivfTYNl.getHeight();
        if (z10) {
            int[] iArr = {0, 0};
            this.ivfTYNl.getLocationInWindow(iArr);
            f10 -= iArr[1];
        }
        ROakya rOakyaQ1ORKN = B7egvu.ivfTYNl(this.ivfTYNl).q1ORKN(f10);
        rOakyaQ1ORKN.zPJpxWz(this.jdF33N);
        gU39Hcg2.eLbhX59K(rOakyaQ1ORKN);
        if (this.oyaOvpOs && (view = this.oZ7qYn) != null) {
            gU39Hcg2.eLbhX59K(B7egvu.ivfTYNl(view).q1ORKN(f10));
        }
        gU39Hcg2.osx7Pl0E(gA0EO);
        gU39Hcg2.ivfTYNl(250L);
        gU39Hcg2.dUI84(this.nyeBEo);
        this.eImdmIyv = gU39Hcg2;
        gU39Hcg2.oZ7qYn();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void mK94T(boolean z10) {
        kOOHmYh(z10 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void myMyVU(CharSequence charSequence) {
        this.osx7Pl0E.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void n84TFkA9(int i10) {
        jNLC3lHE(LayoutInflater.from(q1ORKN()).inflate(i10, this.osx7Pl0E.n84TFkA9(), false));
    }

    @Override // androidx.appcompat.app.ActionBar
    public void nyeBEo(int i10) {
        this.osx7Pl0E.zPJpxWz(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean oZ7qYn() {
        androidx.appcompat.widget.JmXmcSi jmXmcSi = this.osx7Pl0E;
        if (jmXmcSi == null || !jmXmcSi.dUI84()) {
            return false;
        }
        this.osx7Pl0E.collapseActionView();
        return true;
    }

    public final boolean oqgjooY() {
        return this.ivfTYNl.isLaidOut();
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.LNd998w
    public void osx7Pl0E(boolean z10) {
        this.oyaOvpOs = z10;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void oyaOvpOs(Drawable drawable) {
        this.ivfTYNl.setPrimaryBackground(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context q1ORKN() {
        if (this.aXYSYCVY == null) {
            TypedValue typedValue = new TypedValue();
            this.eszJ2B0a.getTheme().resolveAttribute(phbrmr.MY3jR.actionBarWidgetTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.aXYSYCVY = new ContextThemeWrapper(this.eszJ2B0a, i10);
            } else {
                this.aXYSYCVY = this.eszJ2B0a;
            }
        }
        return this.aXYSYCVY;
    }

    @Override // androidx.appcompat.app.ActionBar
    public int qLLw0g() {
        return this.ivfTYNl.getHeight();
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean rJCQt16(int i10, KeyEvent keyEvent) {
        Menu menuIvfTYNl;
        LNd998w lNd998w = this.uTIfLNK0;
        if (lNd998w == null || (menuIvfTYNl = lNd998w.ivfTYNl()) == null) {
            return false;
        }
        menuIvfTYNl.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuIvfTYNl.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void rjljd6i(boolean z10) {
        if (z10 == this.mTWLV) {
            return;
        }
        this.mTWLV = z10;
        if (this.rJCQt16.size() <= 0) {
            return;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(this.rJCQt16.get(0));
        throw null;
    }

    public void rrOpSI(boolean z10) {
        View view;
        View view2;
        nozcevf.GU39Hcg gU39Hcg = this.eImdmIyv;
        if (gU39Hcg != null) {
            gU39Hcg.eszJ2B0a();
        }
        this.ivfTYNl.setVisibility(0);
        if (this.rtsRj == 0 && (this.mK94T || z10)) {
            this.ivfTYNl.setTranslationY(0.0f);
            float f10 = -this.ivfTYNl.getHeight();
            if (z10) {
                int[] iArr = {0, 0};
                this.ivfTYNl.getLocationInWindow(iArr);
                f10 -= iArr[1];
            }
            this.ivfTYNl.setTranslationY(f10);
            nozcevf.GU39Hcg gU39Hcg2 = new nozcevf.GU39Hcg();
            ROakya rOakyaQ1ORKN = B7egvu.ivfTYNl(this.ivfTYNl).q1ORKN(0.0f);
            rOakyaQ1ORKN.zPJpxWz(this.jdF33N);
            gU39Hcg2.eLbhX59K(rOakyaQ1ORKN);
            if (this.oyaOvpOs && (view2 = this.oZ7qYn) != null) {
                view2.setTranslationY(f10);
                gU39Hcg2.eLbhX59K(B7egvu.ivfTYNl(this.oZ7qYn).q1ORKN(0.0f));
            }
            gU39Hcg2.osx7Pl0E(fk0tr);
            gU39Hcg2.ivfTYNl(250L);
            gU39Hcg2.dUI84(this.wtGiK9b);
            this.eImdmIyv = gU39Hcg2;
            gU39Hcg2.oZ7qYn();
        } else {
            this.ivfTYNl.setAlpha(1.0f);
            this.ivfTYNl.setTranslationY(0.0f);
            if (this.oyaOvpOs && (view = this.oZ7qYn) != null) {
                view.setTranslationY(0.0f);
            }
            this.wtGiK9b.aXYSYCVY(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.zDWsfFRp;
        if (actionBarOverlayLayout != null) {
            B7egvu.e13FQ6(actionBarOverlayLayout);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void sMxPLer(boolean z10) {
        kOOHmYh(z10 ? 4 : 0, 4);
    }

    public void sVizei() {
        nozcevf.AAnYcst.MY3jR mY3jR = this.yxejkub;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(this.uYRSwDm);
            this.uYRSwDm = null;
            this.yxejkub = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void sgXstV() {
        if (this.n84TFkA9) {
            this.n84TFkA9 = false;
            dhljW(false);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void uTIfLNK0() {
        if (this.n84TFkA9) {
            return;
        }
        this.n84TFkA9 = true;
        dhljW(false);
    }

    public final void wZvYQ(boolean z10) {
        this.jAM6dcNA = z10;
        if (z10) {
            this.ivfTYNl.setTabContainer(null);
            this.osx7Pl0E.sMxPLer(this.rjljd6i);
        } else {
            this.osx7Pl0E.sMxPLer(null);
            this.ivfTYNl.setTabContainer(this.rjljd6i);
        }
        boolean z11 = yiLiUsMh() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.rjljd6i;
        if (scrollingTabContainerView != null) {
            if (z11) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.zDWsfFRp;
                if (actionBarOverlayLayout != null) {
                    B7egvu.e13FQ6(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.osx7Pl0E.q1ORKN(!this.jAM6dcNA && z11);
        this.zDWsfFRp.setHasNonEmbeddedTabs(!this.jAM6dcNA && z11);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void wtGiK9b(int i10) {
        this.osx7Pl0E.eImdmIyv(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public nozcevf.AAnYcst ydGaB1bU(nozcevf.AAnYcst.MY3jR mY3jR) {
        LNd998w lNd998w = this.uTIfLNK0;
        if (lNd998w != null) {
            lNd998w.eLbhX59K();
        }
        this.zDWsfFRp.setHideOnContentScrollEnabled(false);
        this.dUI84.qLLw0g();
        LNd998w lNd998w2 = new LNd998w(this.dUI84.getContext(), mY3jR);
        if (!lNd998w2.oyaOvpOs()) {
            return null;
        }
        this.uTIfLNK0 = lNd998w2;
        lNd998w2.qLLw0g();
        this.dUI84.oZ7qYn(lNd998w2);
        aNB31q(true);
        return lNd998w2;
    }

    public int yiLiUsMh() {
        return this.osx7Pl0E.rjljd6i();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void yxejkub(Configuration configuration) {
        wZvYQ(nozcevf.MY3jR.aXYSYCVY(this.eszJ2B0a).dUI84());
    }

    @Override // androidx.appcompat.app.ActionBar
    public void z3luKc(int i10) {
        this.osx7Pl0E.c1pvtY(i10);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.LNd998w
    public void zDWsfFRp() {
        nozcevf.GU39Hcg gU39Hcg = this.eImdmIyv;
        if (gU39Hcg != null) {
            gU39Hcg.eszJ2B0a();
            this.eImdmIyv = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public int zPJpxWz() {
        return this.osx7Pl0E.uYRSwDm();
    }

    public LksRT6(Dialog dialog) {
        bzHsCEa(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.LNd998w
    public void aXYSYCVY() {
    }
}
