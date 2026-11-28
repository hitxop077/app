package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.core.view.B7egvu;
import androidx.core.view.BcXKTU;
import androidx.core.view.ROakya;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CWlPQz9u implements JmXmcSi {
    public int aXYSYCVY;
    public Drawable dUI84;
    public View eLbhX59K;
    public Toolbar eszJ2B0a;
    public Drawable ivfTYNl;
    public int mTWLV;
    public boolean oZ7qYn;
    public Drawable osx7Pl0E;
    public Window.Callback q1ORKN;
    public CharSequence qLLw0g;
    public Drawable rJCQt16;
    public CharSequence rjljd6i;
    public boolean uTIfLNK0;
    public ActionMenuPresenter uYRSwDm;
    public int yxejkub;
    public View zDWsfFRp;
    public CharSequence zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst extends BcXKTU {
        public final /* synthetic */ int aXYSYCVY;
        public boolean eszJ2B0a = false;

        public AAnYcst(int i10) {
            this.aXYSYCVY = i10;
        }

        @Override // androidx.core.view.CPitRVD
        public void aXYSYCVY(View view) {
            if (this.eszJ2B0a) {
                return;
            }
            CWlPQz9u.this.eszJ2B0a.setVisibility(this.aXYSYCVY);
        }

        @Override // androidx.core.view.BcXKTU, androidx.core.view.CPitRVD
        public void eLbhX59K(View view) {
            CWlPQz9u.this.eszJ2B0a.setVisibility(0);
        }

        @Override // androidx.core.view.BcXKTU, androidx.core.view.CPitRVD
        public void eszJ2B0a(View view) {
            this.eszJ2B0a = true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final w21gkqr.MY3jR njNibPNp;

        public MY3jR() {
            this.njNibPNp = new w21gkqr.MY3jR(CWlPQz9u.this.eszJ2B0a.getContext(), 0, R.id.home, 0, 0, CWlPQz9u.this.rjljd6i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CWlPQz9u cWlPQz9u = CWlPQz9u.this;
            Window.Callback callback = cWlPQz9u.q1ORKN;
            if (callback == null || !cWlPQz9u.uTIfLNK0) {
                return;
            }
            callback.onMenuItemSelected(0, this.njNibPNp);
        }
    }

    public CWlPQz9u(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, phbrmr.GU39Hcg.abc_action_bar_up_description, phbrmr.N1vNRFSd.abc_ic_ab_back_material);
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public boolean aXYSYCVY() {
        return this.eszJ2B0a.canShowOverflowMenu();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void c1pvtY(int i10) {
        wtGiK9b(i10 != 0 ? epklhjf.MY3jR.aXYSYCVY(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void collapseActionView() {
        this.eszJ2B0a.collapseActionView();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public boolean dUI84() {
        return this.eszJ2B0a.hasExpandedActionView();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void eImdmIyv(int i10) {
        rJCQt16(i10 != 0 ? epklhjf.MY3jR.aXYSYCVY(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public boolean eLbhX59K() {
        return this.eszJ2B0a.showOverflowMenu();
    }

    public final int eTQUrp() {
        if (this.eszJ2B0a.getNavigationIcon() == null) {
            return 11;
        }
        this.rJCQt16 = this.eszJ2B0a.getNavigationIcon();
        return 15;
    }

    public final void egsKh() {
        Drawable drawable;
        int i10 = this.aXYSYCVY;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.osx7Pl0E) == null) {
            drawable = this.ivfTYNl;
        }
        this.eszJ2B0a.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void eszJ2B0a(Drawable drawable) {
        this.eszJ2B0a.setBackground(drawable);
    }

    public final void fk0tr() {
        if ((this.aXYSYCVY & 4) != 0) {
            if (TextUtils.isEmpty(this.qLLw0g)) {
                this.eszJ2B0a.setNavigationContentDescription(this.mTWLV);
            } else {
                this.eszJ2B0a.setNavigationContentDescription(this.qLLw0g);
            }
        }
    }

    public final void gA0EO(CharSequence charSequence) {
        this.rjljd6i = charSequence;
        if ((this.aXYSYCVY & 8) != 0) {
            this.eszJ2B0a.setTitle(charSequence);
            if (this.oZ7qYn) {
                B7egvu.zgyCN88q(this.eszJ2B0a.getRootView(), charSequence);
            }
        }
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public Context getContext() {
        return this.eszJ2B0a.getContext();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public int getHeight() {
        return this.eszJ2B0a.getHeight();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public CharSequence getTitle() {
        return this.eszJ2B0a.getHeaderTitle();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public boolean ivfTYNl() {
        return this.eszJ2B0a.hideOverflowMenu();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void jAM6dcNA(CharSequence charSequence) {
        this.zPJpxWz = charSequence;
        if ((this.aXYSYCVY & 8) != 0) {
            this.eszJ2B0a.setSubtitle(charSequence);
        }
    }

    public void jdF33N(CharSequence charSequence) {
        this.qLLw0g = charSequence;
        fk0tr();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void mK94T(androidx.appcompat.view.menu.HicDZW.MY3jR mY3jR, androidx.appcompat.view.menu.N1vNRFSd.MY3jR mY3jR2) {
        this.eszJ2B0a.setMenuCallbacks(mY3jR, mY3jR2);
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public ViewGroup n84TFkA9() {
        return this.eszJ2B0a;
    }

    public void nyeBEo(int i10) {
        if (i10 == this.mTWLV) {
            return;
        }
        this.mTWLV = i10;
        if (TextUtils.isEmpty(this.eszJ2B0a.getNavigationContentDescription())) {
            zPJpxWz(this.mTWLV);
        }
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void oZ7qYn(int i10) {
        View view;
        int i11 = this.aXYSYCVY ^ i10;
        this.aXYSYCVY = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    fk0tr();
                }
                z3luKc();
            }
            if ((i11 & 3) != 0) {
                egsKh();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.eszJ2B0a.setTitle(this.rjljd6i);
                    this.eszJ2B0a.setSubtitle(this.zPJpxWz);
                } else {
                    this.eszJ2B0a.setTitle((CharSequence) null);
                    this.eszJ2B0a.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.zDWsfFRp) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                this.eszJ2B0a.addView(view);
            } else {
                this.eszJ2B0a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public boolean osx7Pl0E() {
        return this.eszJ2B0a.isOverflowMenuShowPending();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public ROakya oyaOvpOs(int i10, long j10) {
        return B7egvu.ivfTYNl(this.eszJ2B0a).aXYSYCVY(i10 == 0 ? 1.0f : 0.0f).ivfTYNl(j10).dUI84(new AAnYcst(i10));
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void q1ORKN(boolean z10) {
        this.eszJ2B0a.setCollapsible(z10);
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void rJCQt16(Drawable drawable) {
        this.dUI84 = drawable;
        z3luKc();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public int rjljd6i() {
        return this.yxejkub;
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public Menu rtsRj() {
        return this.eszJ2B0a.getMenu();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void sMxPLer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.eLbhX59K;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.eszJ2B0a;
            if (parent == toolbar) {
                toolbar.removeView(this.eLbhX59K);
            }
        }
        this.eLbhX59K = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.yxejkub != 2) {
            return;
        }
        this.eszJ2B0a.addView(scrollingTabContainerView, 0);
        Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.eLbhX59K.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
        layoutParams.eszJ2B0a = 8388691;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? epklhjf.MY3jR.aXYSYCVY(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void setMenu(Menu menu, androidx.appcompat.view.menu.HicDZW.MY3jR mY3jR) {
        if (this.uYRSwDm == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.eszJ2B0a.getContext());
            this.uYRSwDm = actionMenuPresenter;
            actionMenuPresenter.rtsRj(phbrmr.XbU7b.action_menu_presenter);
        }
        this.uYRSwDm.rjljd6i(mY3jR);
        this.eszJ2B0a.setMenu((androidx.appcompat.view.menu.N1vNRFSd) menu, this.uYRSwDm);
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void setMenuPrepared() {
        this.uTIfLNK0 = true;
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void setTitle(CharSequence charSequence) {
        this.oZ7qYn = true;
        gA0EO(charSequence);
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void setVisibility(int i10) {
        this.eszJ2B0a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void setWindowCallback(Window.Callback callback) {
        this.q1ORKN = callback;
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void setWindowTitle(CharSequence charSequence) {
        if (this.oZ7qYn) {
            return;
        }
        gA0EO(charSequence);
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void uTIfLNK0() {
        this.eszJ2B0a.dismissPopupMenus();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public int uYRSwDm() {
        return this.aXYSYCVY;
    }

    public void wtGiK9b(Drawable drawable) {
        this.osx7Pl0E = drawable;
        egsKh();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void yxejkub(View view) {
        View view2 = this.zDWsfFRp;
        if (view2 != null && (this.aXYSYCVY & 16) != 0) {
            this.eszJ2B0a.removeView(view2);
        }
        this.zDWsfFRp = view;
        if (view == null || (this.aXYSYCVY & 16) == 0) {
            return;
        }
        this.eszJ2B0a.addView(view);
    }

    public final void z3luKc() {
        if ((this.aXYSYCVY & 4) == 0) {
            this.eszJ2B0a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.eszJ2B0a;
        Drawable drawable = this.dUI84;
        if (drawable == null) {
            drawable = this.rJCQt16;
        }
        toolbar.setNavigationIcon(drawable);
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public boolean zDWsfFRp() {
        return this.eszJ2B0a.isOverflowMenuShowing();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void zPJpxWz(int i10) {
        jdF33N(i10 == 0 ? null : getContext().getString(i10));
    }

    public CWlPQz9u(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.yxejkub = 0;
        this.mTWLV = 0;
        this.eszJ2B0a = toolbar;
        this.rjljd6i = toolbar.getHeaderTitle();
        this.zPJpxWz = toolbar.getHeaderSubtitle();
        this.oZ7qYn = this.rjljd6i != null;
        this.dUI84 = toolbar.getNavigationIcon();
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(toolbar.getContext(), null, phbrmr.JQAVH.ActionBar, phbrmr.MY3jR.actionBarStyle, 0);
        this.rJCQt16 = uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.ActionBar_homeAsUpIndicator);
        if (z10) {
            CharSequence charSequenceMTWLV = uvR31TdBsO5Vo.mTWLV(phbrmr.JQAVH.ActionBar_title);
            if (!TextUtils.isEmpty(charSequenceMTWLV)) {
                setTitle(charSequenceMTWLV);
            }
            CharSequence charSequenceMTWLV2 = uvR31TdBsO5Vo.mTWLV(phbrmr.JQAVH.ActionBar_subtitle);
            if (!TextUtils.isEmpty(charSequenceMTWLV2)) {
                jAM6dcNA(charSequenceMTWLV2);
            }
            Drawable drawableDUI84 = uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.ActionBar_logo);
            if (drawableDUI84 != null) {
                wtGiK9b(drawableDUI84);
            }
            Drawable drawableDUI85 = uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.ActionBar_icon);
            if (drawableDUI85 != null) {
                setIcon(drawableDUI85);
            }
            if (this.dUI84 == null && (drawable = this.rJCQt16) != null) {
                rJCQt16(drawable);
            }
            oZ7qYn(uvR31TdBsO5Vo.qLLw0g(phbrmr.JQAVH.ActionBar_displayOptions, 0));
            int iUYRSwDm = uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.ActionBar_customNavigationLayout, 0);
            if (iUYRSwDm != 0) {
                yxejkub(LayoutInflater.from(this.eszJ2B0a.getContext()).inflate(iUYRSwDm, (ViewGroup) this.eszJ2B0a, false));
                oZ7qYn(this.aXYSYCVY | 16);
            }
            int iUTIfLNK0 = uvR31TdBsO5Vo.uTIfLNK0(phbrmr.JQAVH.ActionBar_height, 0);
            if (iUTIfLNK0 > 0) {
                ViewGroup.LayoutParams layoutParams = this.eszJ2B0a.getLayoutParams();
                layoutParams.height = iUTIfLNK0;
                this.eszJ2B0a.setLayoutParams(layoutParams);
            }
            int iIvfTYNl = uvR31TdBsO5Vo.ivfTYNl(phbrmr.JQAVH.ActionBar_contentInsetStart, -1);
            int iIvfTYNl2 = uvR31TdBsO5Vo.ivfTYNl(phbrmr.JQAVH.ActionBar_contentInsetEnd, -1);
            if (iIvfTYNl >= 0 || iIvfTYNl2 >= 0) {
                this.eszJ2B0a.setContentInsetsRelative(Math.max(iIvfTYNl, 0), Math.max(iIvfTYNl2, 0));
            }
            int iUYRSwDm2 = uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.ActionBar_titleTextStyle, 0);
            if (iUYRSwDm2 != 0) {
                Toolbar toolbar2 = this.eszJ2B0a;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), iUYRSwDm2);
            }
            int iUYRSwDm3 = uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.ActionBar_subtitleTextStyle, 0);
            if (iUYRSwDm3 != 0) {
                Toolbar toolbar3 = this.eszJ2B0a;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), iUYRSwDm3);
            }
            int iUYRSwDm4 = uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.ActionBar_popupTheme, 0);
            if (iUYRSwDm4 != 0) {
                this.eszJ2B0a.setPopupTheme(iUYRSwDm4);
            }
        } else {
            this.aXYSYCVY = eTQUrp();
        }
        uvR31TdBsO5Vo.c1pvtY();
        nyeBEo(i10);
        this.qLLw0g = this.eszJ2B0a.getNavigationContentDescription();
        this.eszJ2B0a.setNavigationOnClickListener(new MY3jR());
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void setIcon(Drawable drawable) {
        this.ivfTYNl = drawable;
        egsKh();
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void mTWLV() {
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void qLLw0g() {
    }

    @Override // androidx.appcompat.widget.JmXmcSi
    public void bsO5Vo(boolean z10) {
    }
}
