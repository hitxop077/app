package net.one97.paytm.design.element;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010#J'\u0010%\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0014¢\u0006\u0004\b'\u0010\fJ\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0010H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010-\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010#J\u0017\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010#J\u0019\u00104\u001a\u00020\n2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\n2\u0006\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010#J\u0019\u00109\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b9\u0010.J\u0017\u0010;\u001a\u00020\n2\u0006\u0010:\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010#J\u0017\u0010<\u001a\u00020\n2\u0006\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010#J\u0019\u0010>\u001a\u00020\n2\b\u0010=\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b>\u00105J\u001f\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\u00062\u0006\u0010@\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u001eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010F\u001a\u00020C8\u0002X\u0082D¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001b\u0010O\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0014\u0010R\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010T\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010Q¨\u0006U"}, d2 = {"Lnet/one97/paytm/design/element/PaytmSegmentedControl;", "Lcom/google/android/material/tabs/TabLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "baBvqf", "()V", "dhljW", "Lcom/google/android/material/tabs/TabLayout$W7Cnq5;", "tab", "", "setSelected", "oqgjooY", "(Lcom/google/android/material/tabs/TabLayout$W7Cnq5;Z)V", "Lcom/google/android/material/textview/MaterialTextView;", "customFontTextView", "akPTh9t", "(Lcom/google/android/material/textview/MaterialTextView;Z)V", "htsFy", "()Lcom/google/android/material/textview/MaterialTextView;", "wZvYQ", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "rjljd6i", "(Lcom/google/android/material/tabs/TabLayout$W7Cnq5;)V", "mode", "setTabMode", "(I)V", "position", "zPJpxWz", "(Lcom/google/android/material/tabs/TabLayout$W7Cnq5;IZ)V", "onDetachedFromWindow", "tabIndicatorFullWidth", "setTabIndicatorFullWidth", "(Z)V", "Landroid/graphics/drawable/Drawable;", "tabSelectedIndicator", "setSelectedTabIndicator", "(Landroid/graphics/drawable/Drawable;)V", "tabSelectedIndicatorResourceId", "indicatorGravity", "setSelectedTabIndicatorGravity", "Landroid/content/res/ColorStateList;", "color", "setTabRippleColor", "(Landroid/content/res/ColorStateList;)V", "tabRippleColorResourceId", "setTabRippleColorResource", "background", "setBackground", "resid", "setBackgroundResource", "setBackgroundColor", "textColor", "setTabTextColors", "normalColor", "selectedColor", "fhDfH", "Landroid/util/AttributeSet;", "", "xKNXp", "J", "updateTextAppearanceDelay", "Landroid/os/Handler;", "w8CBmK", "Landroid/os/Handler;", "mainHandler", "yTL1Gt", "Lkotlin/Lazy;", "getTabHeight", "()I", "tabHeight", "cYUiV", "I", "textAppearanceSubText", "v89owQ", "textAppearanceSubTextBold", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmSegmentedControl extends TabLayout {

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public final int textAppearanceSubText;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public final AttributeSet attrs;

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public final int textAppearanceSubTextBold;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public final Handler mainHandler;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public final long updateTextAppearanceDelay;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public final Lazy tabHeight;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements TabLayout.LNd998w {
        public MY3jR() {
        }

        public static final void eLbhX59K(View view, PaytmSegmentedControl paytmSegmentedControl) {
            if (view instanceof MaterialTextView) {
                androidx.core.widget.Lx1jI.mTWLV((TextView) view, paytmSegmentedControl.textAppearanceSubTextBold);
            }
        }

        public static final void zDWsfFRp(View view, PaytmSegmentedControl paytmSegmentedControl) {
            if (view instanceof MaterialTextView) {
                androidx.core.widget.Lx1jI.mTWLV((TextView) view, paytmSegmentedControl.textAppearanceSubText);
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabReselected(TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabSelected(TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            final View viewIvfTYNl = tab.ivfTYNl();
            Handler handler = PaytmSegmentedControl.this.mainHandler;
            final PaytmSegmentedControl paytmSegmentedControl = PaytmSegmentedControl.this;
            handler.postDelayed(new Runnable() { // from class: net.one97.paytm.design.element.FjpcyPCD
                @Override // java.lang.Runnable
                public final void run() {
                    PaytmSegmentedControl.MY3jR.eLbhX59K(viewIvfTYNl, paytmSegmentedControl);
                }
            }, PaytmSegmentedControl.this.updateTextAppearanceDelay);
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabUnselected(TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            final View viewIvfTYNl = tab.ivfTYNl();
            Handler handler = PaytmSegmentedControl.this.mainHandler;
            final PaytmSegmentedControl paytmSegmentedControl = PaytmSegmentedControl.this;
            handler.postDelayed(new Runnable() { // from class: net.one97.paytm.design.element.Jgaqro
                @Override // java.lang.Runnable
                public final void run() {
                    PaytmSegmentedControl.MY3jR.zDWsfFRp(viewIvfTYNl, paytmSegmentedControl);
                }
            }, PaytmSegmentedControl.this.updateTextAppearanceDelay);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmSegmentedControl(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getTabHeight() {
        return ((Number) this.tabHeight.getValue()).intValue();
    }

    public static final int pXVfQS(PaytmSegmentedControl paytmSegmentedControl) {
        return Pc.W7Cnq5.aXYSYCVY(paytmSegmentedControl, Kc.LNd998w.segmented_tab_height);
    }

    public final void akPTh9t(MaterialTextView customFontTextView, boolean setSelected) {
        androidx.core.widget.Lx1jI.mTWLV(customFontTextView, setSelected ? this.textAppearanceSubTextBold : this.textAppearanceSubText);
    }

    public final void baBvqf() {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
    }

    public final void dhljW() {
        super.setSelectedTabIndicatorGravity(1);
        super.setSelectedTabIndicator(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Kc.N1vNRFSd.segmented_selected_tab_background));
        super.setSelectedTabIndicatorHeight(getTabHeight());
        super.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Kc.N1vNRFSd.segmented_control_background));
        super.setTabRippleColor(null);
        super.setTabTextColors(ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(this, Kc.AAnYcst.textNeutralStrong)));
        super.setSelectedTabIndicatorColor(0);
    }

    public final MaterialTextView htsFy() {
        MaterialTextView materialTextView = new MaterialTextView(getContext());
        materialTextView.setId(R.id.text1);
        materialTextView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        materialTextView.setGravity(17);
        return materialTextView;
    }

    @Override // com.google.android.material.tabs.TabLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.mainHandler.removeCallbacksAndMessages(null);
        super.onDetachedFromWindow();
    }

    @Override // com.google.android.material.tabs.TabLayout, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getLayoutParams().height == -2 || getLayoutParams().height < getTabHeight()) {
            getLayoutParams().height = getTabHeight();
        }
    }

    public final void oqgjooY(TabLayout.W7Cnq5 tab, boolean setSelected) {
        MaterialTextView materialTextViewHtsFy = htsFy();
        materialTextViewHtsFy.setText(tab.rjljd6i());
        akPTh9t(materialTextViewHtsFy, setSelected);
        tab.yxejkub(materialTextViewHtsFy);
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void rjljd6i(TabLayout.W7Cnq5 tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (getTabCount() >= 3) {
            return;
        }
        super.rjljd6i(tab);
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabIndicatorFullWidth(boolean tabIndicatorFullWidth) {
        super.setTabIndicatorFullWidth(true);
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabMode(int mode) {
        super.setTabMode(1);
    }

    public final void wZvYQ() {
        oZ7qYn(new MY3jR());
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void zPJpxWz(TabLayout.W7Cnq5 tab, int position, boolean setSelected) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        super.zPJpxWz(tab, position, setSelected);
        View viewIvfTYNl = tab.ivfTYNl();
        if (viewIvfTYNl == null) {
            oqgjooY(tab, setSelected);
        } else {
            if (!(viewIvfTYNl instanceof MaterialTextView)) {
                throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("Does not support customized tab view");
            }
            akPTh9t((MaterialTextView) viewIvfTYNl, setSelected);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmSegmentedControl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setSelectedTabIndicator(Drawable tabSelectedIndicator) {
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabTextColors(ColorStateList textColor) {
    }

    public /* synthetic */ PaytmSegmentedControl(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? Kc.AAnYcst.tabStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmSegmentedControl(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.updateTextAppearanceDelay = 200L;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.tabHeight = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.PEHS84h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmSegmentedControl.pXVfQS(this.njNibPNp));
            }
        });
        Yc.N1vNRFSd n1vNRFSd = Yc.N1vNRFSd.eszJ2B0a;
        this.textAppearanceSubText = n1vNRFSd.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceSubText);
        this.textAppearanceSubTextBold = n1vNRFSd.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceSubTextBold);
        dhljW();
        baBvqf();
        wZvYQ();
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
