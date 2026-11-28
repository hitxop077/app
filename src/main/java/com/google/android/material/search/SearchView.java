package com.google.android.material.search;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.PGzD6265;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.ZKBAd;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.AttachedBehavior, rsd3jae.AAnYcst {
    public static final int tEbMphw = g13xi.Bv3FS.Widget_Material3_SearchView;
    public boolean aunfN;
    public final TouchObserverFrameLayout bBHqyf;
    public final int c7YX1WU9;
    public final LksRT6 cOkM2;
    public final View ca3iT;
    public final TextView dNE3s;
    public AAnYcst egwiL;
    public final FrameLayout fdmP9GD;
    public final View gmzPK;
    public boolean gzG2nSGx;
    public Map hPPIn;
    public final EditText i2VlO;
    public boolean jac3rpKK;
    public SearchBar kEFka3;
    public final ui02i.MY3jR lw3QOa;
    public boolean lxTJQA;
    public int nhkrxQ;
    public final View njNibPNp;
    public final Toolbar pz7TsV;
    public final Set qLTwSRg;
    public final rsd3jae.RFQ3AA8 sRtu3PUY;
    public boolean unpHX;
    public final ClippableRoundedCornerLayout vo5p9AUA;
    public final MaterialToolbar vskcqLTQ;
    public final FrameLayout xINpNt2d;
    public final boolean xnFvJEz;
    public final boolean ytgMq;
    public final View zYD7SXW6;
    public final ImageButton zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Behavior extends CoordinatorLayout.Behavior<SearchView> {
        public Behavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, SearchView searchView, View view) {
            if (searchView.oyaOvpOs() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view);
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public String njNibPNp;
        public int vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.njNibPNp);
            parcel.writeInt(this.vo5p9AUA);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.njNibPNp = parcel.readString();
            this.vo5p9AUA = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ HTDmd aXYSYCVY(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11, View view, HTDmd hTDmd) {
        marginLayoutParams.leftMargin = i10 + hTDmd.qLLw0g();
        marginLayoutParams.rightMargin = i11 + hTDmd.q1ORKN();
        return hTDmd;
    }

    public static /* synthetic */ HTDmd dUI84(SearchView searchView, View view, HTDmd hTDmd, ZKBAd.N1vNRFSd n1vNRFSd) {
        boolean zYxejkub = ZKBAd.yxejkub(searchView.vskcqLTQ);
        searchView.vskcqLTQ.setPadding((zYxejkub ? n1vNRFSd.eLbhX59K : n1vNRFSd.eszJ2B0a) + hTDmd.qLLw0g(), n1vNRFSd.aXYSYCVY, (zYxejkub ? n1vNRFSd.eszJ2B0a : n1vNRFSd.eLbhX59K) + hTDmd.q1ORKN(), n1vNRFSd.zDWsfFRp);
        return hTDmd;
    }

    public static /* synthetic */ boolean eLbhX59K(SearchView searchView, View view, MotionEvent motionEvent) {
        if (!searchView.yxejkub()) {
            return false;
        }
        searchView.q1ORKN();
        return false;
    }

    private Window getActivityWindow() {
        Activity activityEszJ2B0a = com.google.android.material.internal.RFQ3AA8.eszJ2B0a(getContext());
        if (activityEszJ2B0a == null) {
            return null;
        }
        return activityEszJ2B0a.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.kEFka3;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(g13xi.N1vNRFSd.m3_searchview_elevation);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static /* synthetic */ void ivfTYNl(SearchView searchView) {
        if (searchView.i2VlO.requestFocus()) {
            searchView.i2VlO.sendAccessibilityEvent(8);
        }
        ZKBAd.rtsRj(searchView.i2VlO, searchView.unpHX);
    }

    public static /* synthetic */ HTDmd oZ7qYn(SearchView searchView, View view, HTDmd hTDmd) {
        searchView.getClass();
        int iUTIfLNK0 = hTDmd.uTIfLNK0();
        searchView.setUpStatusBarSpacer(iUTIfLNK0);
        if (!searchView.jac3rpKK) {
            searchView.setStatusBarSpacerEnabledInternal(iUTIfLNK0 > 0);
        }
        return hTDmd;
    }

    public static /* synthetic */ void osx7Pl0E(SearchView searchView, View view) {
        searchView.uTIfLNK0();
        searchView.bsO5Vo();
    }

    public static /* synthetic */ boolean rjljd6i(View view, MotionEvent motionEvent) {
        return true;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z10) {
        this.zYD7SXW6.setVisibility(z10 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f10) {
        ui02i.MY3jR mY3jR = this.lw3QOa;
        if (mY3jR == null || this.gmzPK == null) {
            return;
        }
        this.gmzPK.setBackgroundColor(mY3jR.eLbhX59K(this.c7YX1WU9, f10));
    }

    private void setUpHeaderLayout(int i10) {
        if (i10 != -1) {
            qLLw0g(LayoutInflater.from(getContext()).inflate(i10, (ViewGroup) this.xINpNt2d, false));
        }
    }

    private void setUpStatusBarSpacer(int i10) {
        if (this.zYD7SXW6.getLayoutParams().height != i10) {
            this.zYD7SXW6.getLayoutParams().height = i10;
            this.zYD7SXW6.requestLayout();
        }
    }

    public static /* synthetic */ void zDWsfFRp(SearchView searchView) {
        searchView.i2VlO.clearFocus();
        SearchBar searchBar = searchView.kEFka3;
        if (searchBar != null) {
            searchBar.requestFocus();
        }
        ZKBAd.uYRSwDm(searchView.i2VlO, searchView.unpHX);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.xnFvJEz) {
            this.bBHqyf.addView(view, i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    public void bsO5Vo() {
        if (this.lxTJQA) {
            n84TFkA9();
        }
    }

    public final void c1pvtY(boolean z10, boolean z11) {
        if (z11) {
            this.vskcqLTQ.setNavigationIcon((Drawable) null);
            return;
        }
        this.vskcqLTQ.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.VI3TfJlk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.uYRSwDm();
            }
        });
        if (z10) {
            c97kw.AAnYcst aAnYcst = new c97kw.AAnYcst(getContext());
            aAnYcst.eLbhX59K(rhrh7l5.MY3jR.zDWsfFRp(this, g13xi.RFQ3AA8.colorOnSurface));
            this.vskcqLTQ.setNavigationIcon(aAnYcst);
        }
    }

    @Override // rsd3jae.AAnYcst
    public void cancelBackProgress() {
        if (rJCQt16() || this.kEFka3 == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.cOkM2.yxejkub();
    }

    public final void ceTXybVl(ViewGroup viewGroup, boolean z10) {
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != this) {
                if (childAt.findViewById(this.vo5p9AUA.getId()) != null) {
                    ceTXybVl((ViewGroup) childAt, z10);
                } else if (z10) {
                    this.hPPIn.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    B7egvu.aB0u11(childAt, 4);
                } else {
                    Map map = this.hPPIn;
                    if (map != null && map.containsKey(childAt)) {
                        B7egvu.aB0u11(childAt, ((Integer) this.hPPIn.get(childAt)).intValue());
                    }
                }
            }
        }
    }

    public final void d3penA(AAnYcst aAnYcst) {
        if (this.kEFka3 == null || !this.ytgMq) {
            return;
        }
        if (aAnYcst.equals(AAnYcst.SHOWN)) {
            this.sRtu3PUY.eLbhX59K();
        } else if (aAnYcst.equals(AAnYcst.HIDDEN)) {
            this.sRtu3PUY.osx7Pl0E();
        }
    }

    public final void eImdmIyv() {
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
    }

    public final void eTQUrp() {
        this.bBHqyf.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.search.U080F
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchView.eLbhX59K(this.njNibPNp, view, motionEvent);
            }
        });
    }

    public void egsKh() {
        if (this.egwiL.equals(AAnYcst.SHOWN) || this.egwiL.equals(AAnYcst.SHOWING)) {
            return;
        }
        this.cOkM2.yiLiUsMh();
    }

    public final void f4bPf() {
        MaterialToolbar materialToolbar = this.vskcqLTQ;
        if (materialToolbar == null || rtsRj(materialToolbar)) {
            return;
        }
        int defaultNavigationIconResource = getDefaultNavigationIconResource();
        if (this.kEFka3 == null) {
            this.vskcqLTQ.setNavigationIcon(defaultNavigationIconResource);
            return;
        }
        Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(epklhjf.MY3jR.aXYSYCVY(getContext(), defaultNavigationIconResource).mutate());
        if (this.vskcqLTQ.getNavigationIconTint() != null) {
            kvnq9ju.MY3jR.uYRSwDm(drawableJAM6dcNA, this.vskcqLTQ.getNavigationIconTint().intValue());
        }
        this.vskcqLTQ.setNavigationIcon(new com.google.android.material.internal.XbU7b(this.kEFka3.getNavigationIcon(), drawableJAM6dcNA));
        myMyVU();
    }

    public final void fk0tr() {
        setUpStatusBarSpacer(getStatusBarHeight());
        B7egvu.oG3PNj(this.zYD7SXW6, new RNKsLmd() { // from class: com.google.android.material.search.Lx1jI
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                return SearchView.oZ7qYn(this.njNibPNp, view, hTDmd);
            }
        });
    }

    public final void gA0EO() {
        this.vo5p9AUA.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.search.SFMiYa
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchView.rjljd6i(view, motionEvent);
            }
        });
    }

    public rsd3jae.GU39Hcg getBackHelper() {
        return this.cOkM2.jAM6dcNA();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    public CoordinatorLayout.Behavior<SearchView> getBehavior() {
        return new Behavior();
    }

    public AAnYcst getCurrentTransitionState() {
        return this.egwiL;
    }

    public int getDefaultNavigationIconResource() {
        return g13xi.XbU7b.ic_arrow_back_black_24;
    }

    public EditText getEditText() {
        return this.i2VlO;
    }

    public CharSequence getHint() {
        return this.i2VlO.getHint();
    }

    public TextView getSearchPrefix() {
        return this.dNE3s;
    }

    public CharSequence getSearchPrefixText() {
        return this.dNE3s.getText();
    }

    public int getSoftInputMode() {
        return this.nhkrxQ;
    }

    public Editable getText() {
        return this.i2VlO.getText();
    }

    public Toolbar getToolbar() {
        return this.vskcqLTQ;
    }

    @Override // rsd3jae.AAnYcst
    public void handleBackInvoked() {
        if (rJCQt16()) {
            return;
        }
        androidx.activity.AAnYcst aAnYcstYdGaB1bU = this.cOkM2.ydGaB1bU();
        if (Build.VERSION.SDK_INT < 34 || this.kEFka3 == null || aAnYcstYdGaB1bU == null) {
            uYRSwDm();
        } else {
            this.cOkM2.mTWLV();
        }
    }

    public boolean jAM6dcNA() {
        return this.aunfN;
    }

    public final void jdF33N() {
        z3luKc();
        nyeBEo();
        fk0tr();
    }

    public final void mK94T() {
        this.zigsCJW.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.osx7Pl0E(this.njNibPNp, view);
            }
        });
        this.i2VlO.addTextChangedListener(new MY3jR());
    }

    public boolean mTWLV() {
        return this.gzG2nSGx;
    }

    public final void myMyVU() {
        ImageButton imageButtonZDWsfFRp = PGzD6265.zDWsfFRp(this.vskcqLTQ);
        if (imageButtonZDWsfFRp == null) {
            return;
        }
        int i10 = this.vo5p9AUA.getVisibility() == 0 ? 1 : 0;
        Drawable drawableRJCQt16 = kvnq9ju.MY3jR.rJCQt16(imageButtonZDWsfFRp.getDrawable());
        if (drawableRJCQt16 instanceof c97kw.AAnYcst) {
            ((c97kw.AAnYcst) drawableRJCQt16).setProgress(i10);
        }
        if (drawableRJCQt16 instanceof com.google.android.material.internal.XbU7b) {
            ((com.google.android.material.internal.XbU7b) drawableRJCQt16).eszJ2B0a(i10);
        }
    }

    public void n84TFkA9() {
        this.i2VlO.postDelayed(new Runnable() { // from class: com.google.android.material.search.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.ivfTYNl(this.njNibPNp);
            }
        }, 100L);
    }

    public final void nyeBEo() {
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ca3iT.getLayoutParams();
        final int i10 = marginLayoutParams.leftMargin;
        final int i11 = marginLayoutParams.rightMargin;
        B7egvu.oG3PNj(this.ca3iT, new RNKsLmd() { // from class: com.google.android.material.search.HicDZW
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                return SearchView.aXYSYCVY(marginLayoutParams, i10, i11, view, hTDmd);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        q2br1ibc.JQAVH.ivfTYNl(this);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        sgXstV();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setText(savedState.njNibPNp);
        setVisible(savedState.vo5p9AUA == 0);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Editable text = getText();
        savedState.njNibPNp = text == null ? null : text.toString();
        savedState.vo5p9AUA = this.vo5p9AUA.getVisibility();
        return savedState;
    }

    public boolean oyaOvpOs() {
        return this.kEFka3 != null;
    }

    public void q1ORKN() {
        this.i2VlO.post(new Runnable() { // from class: com.google.android.material.search.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.zDWsfFRp(this.njNibPNp);
            }
        });
    }

    public void qLLw0g(View view) {
        this.xINpNt2d.addView(view);
        this.xINpNt2d.setVisibility(0);
    }

    public final boolean rJCQt16() {
        return this.egwiL.equals(AAnYcst.HIDDEN) || this.egwiL.equals(AAnYcst.HIDING);
    }

    public final boolean rtsRj(Toolbar toolbar) {
        return kvnq9ju.MY3jR.rJCQt16(toolbar.getNavigationIcon()) instanceof c97kw.AAnYcst;
    }

    public final void sMxPLer(AAnYcst aAnYcst, boolean z10) {
        if (this.egwiL.equals(aAnYcst)) {
            return;
        }
        if (z10) {
            if (aAnYcst == AAnYcst.SHOWN) {
                setModalForAccessibility(true);
            } else if (aAnYcst == AAnYcst.HIDDEN) {
                setModalForAccessibility(false);
            }
        }
        this.egwiL = aAnYcst;
        Iterator it2 = new LinkedHashSet(this.qLTwSRg).iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
        d3penA(aAnYcst);
    }

    public void setAnimatedNavigationIcon(boolean z10) {
        this.gzG2nSGx = z10;
    }

    public void setAutoShowKeyboard(boolean z10) {
        this.lxTJQA = z10;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        setUpBackgroundViewElevationOverlay(f10);
    }

    public void setHint(CharSequence charSequence) {
        this.i2VlO.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z10) {
        this.aunfN = z10;
    }

    public void setModalForAccessibility(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z10) {
            this.hPPIn = new HashMap(viewGroup.getChildCount());
        }
        ceTXybVl(viewGroup, z10);
        if (z10) {
            return;
        }
        this.hPPIn = null;
    }

    public void setOnMenuItemClickListener(Toolbar.W7Cnq5 w7Cnq5) {
        this.vskcqLTQ.setOnMenuItemClickListener(w7Cnq5);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        this.dNE3s.setText(charSequence);
        this.dNE3s.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z10) {
        this.jac3rpKK = true;
        setStatusBarSpacerEnabledInternal(z10);
    }

    public void setText(CharSequence charSequence) {
        this.i2VlO.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z10) {
        this.vskcqLTQ.setTouchscreenBlocksFocus(z10);
    }

    public void setTransitionState(AAnYcst aAnYcst) {
        sMxPLer(aAnYcst, true);
    }

    public void setUseWindowInsetsController(boolean z10) {
        this.unpHX = z10;
    }

    public void setVisible(boolean z10) {
        boolean z11 = this.vo5p9AUA.getVisibility() == 0;
        this.vo5p9AUA.setVisibility(z10 ? 0 : 8);
        myMyVU();
        sMxPLer(z10 ? AAnYcst.SHOWN : AAnYcst.HIDDEN, z11 != z10);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.kEFka3 = searchBar;
        this.cOkM2.rrOpSI(searchBar);
        if (searchBar != null) {
            searchBar.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.Bv3FS
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.egsKh();
                }
            });
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new Runnable() { // from class: com.google.android.material.search.VVpVRy
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.egsKh();
                        }
                    });
                    this.i2VlO.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        f4bPf();
        eImdmIyv();
        d3penA(getCurrentTransitionState());
    }

    public void sgXstV() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.nhkrxQ = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // rsd3jae.AAnYcst
    public void startBackProgress(androidx.activity.AAnYcst aAnYcst) {
        if (rJCQt16() || this.kEFka3 == null) {
            return;
        }
        this.cOkM2.gOqrBax(aAnYcst);
    }

    public void uTIfLNK0() {
        this.i2VlO.setText("");
    }

    public void uYRSwDm() {
        if (this.egwiL.equals(AAnYcst.HIDDEN) || this.egwiL.equals(AAnYcst.HIDING)) {
            return;
        }
        this.cOkM2.sgXstV();
    }

    @Override // rsd3jae.AAnYcst
    public void updateBackProgress(androidx.activity.AAnYcst aAnYcst) {
        if (rJCQt16() || this.kEFka3 == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.cOkM2.akPTh9t(aAnYcst);
    }

    public final void wtGiK9b(int i10, String str, String str2) {
        if (i10 != -1) {
            androidx.core.widget.Lx1jI.mTWLV(this.i2VlO, i10);
        }
        this.i2VlO.setText(str);
        this.i2VlO.setHint(str2);
    }

    public boolean yxejkub() {
        return this.nhkrxQ == 48;
    }

    public final void z3luKc() {
        ZKBAd.osx7Pl0E(this.vskcqLTQ, new ZKBAd.LNd998w() { // from class: com.google.android.material.search.JQAVH
            @Override // com.google.android.material.internal.ZKBAd.LNd998w
            public final HTDmd eszJ2B0a(View view, HTDmd hTDmd, ZKBAd.N1vNRFSd n1vNRFSd) {
                return SearchView.dUI84(this.eszJ2B0a, view, hTDmd, n1vNRFSd);
            }
        });
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.materialSearchViewStyle);
    }

    public void setHint(int i10) {
        this.i2VlO.setHint(i10);
    }

    public void setText(int i10) {
        this.i2VlO.setText(i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        int i11 = tEbMphw;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.sRtu3PUY = new rsd3jae.RFQ3AA8(this);
        this.qLTwSRg = new LinkedHashSet();
        this.nhkrxQ = 16;
        this.egwiL = AAnYcst.HIDDEN;
        Context context2 = getContext();
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, g13xi.VVpVRy.SearchView, i10, i11, new int[0]);
        this.c7YX1WU9 = typedArrayRjljd6i.getColor(g13xi.VVpVRy.SearchView_backgroundTint, 0);
        int resourceId = typedArrayRjljd6i.getResourceId(g13xi.VVpVRy.SearchView_headerLayout, -1);
        int resourceId2 = typedArrayRjljd6i.getResourceId(g13xi.VVpVRy.SearchView_android_textAppearance, -1);
        String string = typedArrayRjljd6i.getString(g13xi.VVpVRy.SearchView_android_text);
        String string2 = typedArrayRjljd6i.getString(g13xi.VVpVRy.SearchView_android_hint);
        String string3 = typedArrayRjljd6i.getString(g13xi.VVpVRy.SearchView_searchPrefixText);
        boolean z10 = typedArrayRjljd6i.getBoolean(g13xi.VVpVRy.SearchView_useDrawerArrowDrawable, false);
        this.gzG2nSGx = typedArrayRjljd6i.getBoolean(g13xi.VVpVRy.SearchView_animateNavigationIcon, true);
        this.aunfN = typedArrayRjljd6i.getBoolean(g13xi.VVpVRy.SearchView_animateMenuItems, true);
        boolean z11 = typedArrayRjljd6i.getBoolean(g13xi.VVpVRy.SearchView_hideNavigationIcon, false);
        this.lxTJQA = typedArrayRjljd6i.getBoolean(g13xi.VVpVRy.SearchView_autoShowKeyboard, true);
        this.ytgMq = typedArrayRjljd6i.getBoolean(g13xi.VVpVRy.SearchView_backHandlingEnabled, true);
        typedArrayRjljd6i.recycle();
        LayoutInflater.from(context2).inflate(g13xi.HicDZW.mtrl_search_view, this);
        this.xnFvJEz = true;
        this.njNibPNp = findViewById(g13xi.W7Cnq5.open_search_view_scrim);
        this.vo5p9AUA = (ClippableRoundedCornerLayout) findViewById(g13xi.W7Cnq5.open_search_view_root);
        this.gmzPK = findViewById(g13xi.W7Cnq5.open_search_view_background);
        this.zYD7SXW6 = findViewById(g13xi.W7Cnq5.open_search_view_status_bar_spacer);
        this.xINpNt2d = (FrameLayout) findViewById(g13xi.W7Cnq5.open_search_view_header_container);
        this.fdmP9GD = (FrameLayout) findViewById(g13xi.W7Cnq5.open_search_view_toolbar_container);
        this.vskcqLTQ = (MaterialToolbar) findViewById(g13xi.W7Cnq5.open_search_view_toolbar);
        this.pz7TsV = (Toolbar) findViewById(g13xi.W7Cnq5.open_search_view_dummy_toolbar);
        this.dNE3s = (TextView) findViewById(g13xi.W7Cnq5.open_search_view_search_prefix);
        this.i2VlO = (EditText) findViewById(g13xi.W7Cnq5.open_search_view_edit_text);
        this.zigsCJW = (ImageButton) findViewById(g13xi.W7Cnq5.open_search_view_clear_button);
        this.ca3iT = findViewById(g13xi.W7Cnq5.open_search_view_divider);
        this.bBHqyf = (TouchObserverFrameLayout) findViewById(g13xi.W7Cnq5.open_search_view_content_container);
        this.cOkM2 = new LksRT6(this);
        this.lw3QOa = new ui02i.MY3jR(context2);
        gA0EO();
        eImdmIyv();
        setUpHeaderLayout(resourceId);
        setSearchPrefixText(string3);
        wtGiK9b(resourceId2, string, string2);
        c1pvtY(z10, z11);
        mK94T();
        eTQUrp();
        jdF33N();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TextWatcher {
        public MY3jR() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.zigsCJW.setVisibility(charSequence.length() > 0 ? 0 : 8);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
