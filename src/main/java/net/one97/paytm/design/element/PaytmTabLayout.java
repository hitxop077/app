package net.one97.paytm.design.element;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ'\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\"\u0010 J\u0019\u0010%\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010%\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\u001bJ\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u001bJ\u0019\u0010,\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u001bJ\u0019\u00101\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b1\u0010&J\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u001bJ\u0017\u00104\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\u001bJ\u0019\u00106\u001a\u00020\n2\b\u00105\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b6\u0010-J\u001f\u00106\u001a\u00020\n2\u0006\u00107\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0018J\u000f\u00109\u001a\u00020\nH\u0002¢\u0006\u0004\b9\u0010\fJ\u001f\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020:2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b<\u0010=R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010D\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010AR\u0014\u0010F\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010A¨\u0006G"}, d2 = {"Lnet/one97/paytm/design/element/PaytmTabLayout;", "Lcom/google/android/material/tabs/TabLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "wZvYQ", "()V", "bzHsCEa", "Lcom/google/android/material/tabs/TabLayout$W7Cnq5;", "tab", "position", "", "setSelected", "zPJpxWz", "(Lcom/google/android/material/tabs/TabLayout$W7Cnq5;IZ)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "mode", "setTabMode", "(I)V", "gravity", "setTabGravity", "tabIndicatorFullWidth", "setTabIndicatorFullWidth", "(Z)V", "unboundedRipple", "setUnboundedRipple", "Landroid/graphics/drawable/Drawable;", "tabSelectedIndicator", "setSelectedTabIndicator", "(Landroid/graphics/drawable/Drawable;)V", "tabSelectedIndicatorResourceId", "indicatorGravity", "setSelectedTabIndicatorGravity", "Landroid/content/res/ColorStateList;", "color", "setTabRippleColor", "(Landroid/content/res/ColorStateList;)V", "tabRippleColorResourceId", "setTabRippleColorResource", "background", "setBackground", "resid", "setBackgroundResource", "setBackgroundColor", "textColor", "setTabTextColors", "normalColor", "selectedColor", "jNLC3lHE", "Lcom/google/android/material/textview/MaterialTextView;", "textView", "kOOHmYh", "(Lcom/google/android/material/textview/MaterialTextView;Z)V", "fhDfH", "Landroid/util/AttributeSet;", "xKNXp", "I", "tabHeight", "w8CBmK", "textAppearanceBody", "yTL1Gt", "textAppearanceBodySemiBold", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmTabLayout extends TabLayout {

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public final AttributeSet attrs;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public final int textAppearanceBody;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public final int tabHeight;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public final int textAppearanceBodySemiBold;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements TabLayout.LNd998w {
        public MY3jR() {
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabReselected(TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabSelected(TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            View viewIvfTYNl = tab.ivfTYNl();
            MaterialTextView materialTextView = viewIvfTYNl != null ? (MaterialTextView) viewIvfTYNl.findViewById(R.id.text1) : null;
            if (materialTextView != null) {
                androidx.core.widget.Lx1jI.mTWLV(materialTextView, PaytmTabLayout.this.textAppearanceBodySemiBold);
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabUnselected(TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            View viewIvfTYNl = tab.ivfTYNl();
            MaterialTextView materialTextView = viewIvfTYNl != null ? (MaterialTextView) viewIvfTYNl.findViewById(R.id.text1) : null;
            if (materialTextView != null) {
                androidx.core.widget.Lx1jI.mTWLV(materialTextView, PaytmTabLayout.this.textAppearanceBody);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmTabLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void bzHsCEa() {
        new Handler(Looper.getMainLooper());
        oZ7qYn(new MY3jR());
    }

    private final void wZvYQ() {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
    }

    public final void jNLC3lHE() {
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        super.setSelectedTabIndicatorColor(xbU7b.eLbhX59K(this, Kc.AAnYcst.borderPrimaryStrong));
        super.setSelectedTabIndicatorHeight(Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.tab_indicator_height));
        setTabMode(0);
        setTabGravity(2);
        setUnboundedRipple(false);
        super.setTabRippleColor(fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), Kc.RFQ3AA8.ripple_dark_color_selector));
        super.setTabTextColors(ColorStateList.valueOf(xbU7b.eLbhX59K(this, Kc.AAnYcst.textNeutralStrong)));
        setTabIndicatorFullWidth(false);
    }

    public final void kOOHmYh(MaterialTextView textView, boolean setSelected) {
        androidx.core.widget.Lx1jI.mTWLV(textView, setSelected ? this.textAppearanceBodySemiBold : this.textAppearanceBody);
    }

    @Override // com.google.android.material.tabs.TabLayout, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getLayoutParams().height == -2 || getLayoutParams().height < this.tabHeight) {
            getLayoutParams().height = this.tabHeight;
        }
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabGravity(int gravity) {
        super.setTabGravity(2);
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabIndicatorFullWidth(boolean tabIndicatorFullWidth) {
        super.setTabIndicatorFullWidth(false);
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabMode(int mode) {
        super.setTabMode(0);
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setUnboundedRipple(boolean unboundedRipple) {
        super.setUnboundedRipple(false);
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void zPJpxWz(TabLayout.W7Cnq5 tab, int position, boolean setSelected) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        super.zPJpxWz(tab, position, setSelected);
        if (tab.ivfTYNl() != null) {
            throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("Does not support customized tab view");
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(Kc.GU39Hcg.paytmtablayout_custom_view, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.View");
        TabLayout.TabView tabView = tab.rjljd6i;
        int i10 = Kc.LNd998w.tab_start_end_padding;
        tabView.setPadding(Pc.W7Cnq5.aXYSYCVY(this, i10), 0, Pc.W7Cnq5.aXYSYCVY(this, i10), 0);
        tab.rjljd6i.setMinimumWidth(0);
        View viewFindViewById = viewInflate.findViewById(R.id.text1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        kOOHmYh((MaterialTextView) viewFindViewById, setSelected);
        tab.yxejkub(viewInflate);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setSelectedTabIndicator(Drawable tabSelectedIndicator) {
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabTextColors(ColorStateList textColor) {
    }

    public /* synthetic */ PaytmTabLayout(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? Kc.AAnYcst.tabStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmTabLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.tabHeight = Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.tab_height);
        Yc.N1vNRFSd n1vNRFSd = Yc.N1vNRFSd.eszJ2B0a;
        this.textAppearanceBody = n1vNRFSd.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceBody);
        this.textAppearanceBodySemiBold = n1vNRFSd.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceBodySemiBold);
        jNLC3lHE();
        wZvYQ();
        bzHsCEa();
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int resid) {
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setSelectedTabIndicator(int tabSelectedIndicatorResourceId) {
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setSelectedTabIndicatorGravity(int indicatorGravity) {
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabRippleColor(ColorStateList color) {
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabRippleColorResource(int tabRippleColorResourceId) {
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabTextColors(int normalColor, int selectedColor) {
    }
}
