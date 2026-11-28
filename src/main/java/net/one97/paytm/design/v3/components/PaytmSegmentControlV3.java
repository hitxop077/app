package net.one97.paytm.design.v3.components;

import Kc.LNd998w;
import Kc.N1vNRFSd;
import Pc.W7Cnq5;
import Yc.XbU7b;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.widget.Lx1jI;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textview.MaterialTextView;
import fc6oya3h.RFQ3AA8;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.v3.components.PaytmSegmentControlV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001vB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\fJ\u001f\u0010#\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010'J\u0017\u0010*\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010'J\u001f\u0010-\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0014¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b1\u00100J\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010'J'\u00105\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\nH\u0014¢\u0006\u0004\b7\u0010\fJ;\u0010<\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u00062\u0006\u00109\u001a\u0002082\b\b\u0002\u0010\u0003\u001a\u00020\u00062\b\b\u0002\u0010:\u001a\u00020\u00102\b\b\u0002\u0010;\u001a\u00020\u0010¢\u0006\u0004\b<\u0010=J\u001d\u0010?\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u0010¢\u0006\u0004\b?\u0010$J\u0017\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010E\u001a\u00020\n2\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010E\u001a\u00020\n2\u0006\u0010G\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010'J\u0017\u0010I\u001a\u00020\n2\u0006\u0010H\u001a\u00020\u0006H\u0016¢\u0006\u0004\bI\u0010'J\u0019\u0010L\u001a\u00020\n2\b\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\n2\u0006\u0010N\u001a\u00020\u0006H\u0016¢\u0006\u0004\bO\u0010'J\u0019\u0010Q\u001a\u00020\n2\b\u0010P\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bQ\u0010FJ\u0017\u0010S\u001a\u00020\n2\u0006\u0010R\u001a\u00020\u0006H\u0016¢\u0006\u0004\bS\u0010'J\u0017\u0010T\u001a\u00020\n2\u0006\u0010K\u001a\u00020\u0006H\u0016¢\u0006\u0004\bT\u0010'J\u0019\u0010V\u001a\u00020\n2\b\u0010U\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bV\u0010MJ\u001f\u0010V\u001a\u00020\n2\u0006\u0010W\u001a\u00020\u00062\u0006\u0010X\u001a\u00020\u0006H\u0016¢\u0006\u0004\bV\u0010.R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010^\u001a\u00020[8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0014\u0010j\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010iR \u0010q\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020n0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00060r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010t¨\u0006w"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmSegmentControlV3;", "Lcom/google/android/material/tabs/TabLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "asrpyB", "()V", "ajI4U", "Lcom/google/android/material/tabs/TabLayout$W7Cnq5;", "tab", "", "setSelected", "oFBLnx7", "(Lcom/google/android/material/tabs/TabLayout$W7Cnq5;Z)V", "Landroid/widget/LinearLayout;", "cn2fu", "()Landroid/widget/LinearLayout;", "Lcom/google/android/material/textview/MaterialTextView;", "customFontTextView", "zlPyDfl", "(Lcom/google/android/material/textview/MaterialTextView;Z)V", "supclA", "()Lcom/google/android/material/textview/MaterialTextView;", "Lnet/one97/paytm/design/v3/components/PaytmBadgeV3;", "gbFHS2", "()Lnet/one97/paytm/design/v3/components/PaytmBadgeV3;", "baBvqf", "tabPosition", "isSelected", "pGHyP", "(IZ)V", "currentTabIndex", "e13FQ6", "(I)V", "tabIndex", "ax4dV", "qCP0O", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "rjljd6i", "(Lcom/google/android/material/tabs/TabLayout$W7Cnq5;)V", "myMyVU", "mode", "setTabMode", "position", "zPJpxWz", "(Lcom/google/android/material/tabs/TabLayout$W7Cnq5;IZ)V", "onDetachedFromWindow", "", "count", "isMuted", "isDisabled", "setTabBadge", "(ILjava/lang/String;IZZ)V", "disabled", "setTabDisabled", "tabIndicatorFullWidth", "setTabIndicatorFullWidth", "(Z)V", "Landroid/graphics/drawable/Drawable;", "tabSelectedIndicator", "setSelectedTabIndicator", "(Landroid/graphics/drawable/Drawable;)V", "tabSelectedIndicatorResourceId", "indicatorGravity", "setSelectedTabIndicatorGravity", "Landroid/content/res/ColorStateList;", "color", "setTabRippleColor", "(Landroid/content/res/ColorStateList;)V", "tabRippleColorResourceId", "setTabRippleColorResource", "background", "setBackground", "resid", "setBackgroundResource", "setBackgroundColor", "textColor", "setTabTextColors", "normalColor", "selectedColor", "fhDfH", "Landroid/util/AttributeSet;", "", "xKNXp", "J", "updateTextAppearanceDelay", "Landroid/os/Handler;", "w8CBmK", "Landroid/os/Handler;", "mainHandler", "yTL1Gt", "Lkotlin/Lazy;", "getTabHeight", "()I", "tabHeight", "cYUiV", "I", "textAppearanceSubText", "v89owQ", "textAppearanceSubTextBold", "", "Lnet/one97/paytm/design/v3/components/PaytmSegmentControlV3$MY3jR;", "pJRO5", "Ljava/util/Map;", "tabBadges", "", "t6vEnjR", "Ljava/util/Set;", "disabledTabs", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmSegmentControlV3 extends TabLayout {

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public final int textAppearanceSubText;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public final AttributeSet attrs;

    /* JADX INFO: renamed from: pJRO5, reason: from kotlin metadata */
    public final Map tabBadges;

    /* JADX INFO: renamed from: t6vEnjR, reason: from kotlin metadata */
    public final Set disabledTabs;

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public final int textAppearanceSubTextBold;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public final Handler mainHandler;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public final long updateTextAppearanceDelay;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public final Lazy tabHeight;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TabLayout.LNd998w {
        public AAnYcst() {
        }

        public static final void eLbhX59K(View view, PaytmSegmentControlV3 paytmSegmentControlV3, TabLayout.W7Cnq5 w7Cnq5) {
            if (view instanceof LinearLayout) {
                View childAt = ((LinearLayout) view).getChildAt(0);
                MaterialTextView materialTextView = childAt instanceof MaterialTextView ? (MaterialTextView) childAt : null;
                if (materialTextView != null) {
                    Lx1jI.mTWLV(materialTextView, paytmSegmentControlV3.textAppearanceSubTextBold);
                }
                paytmSegmentControlV3.pGHyP(w7Cnq5.dUI84(), true);
            }
        }

        public static final void zDWsfFRp(View view, PaytmSegmentControlV3 paytmSegmentControlV3, TabLayout.W7Cnq5 w7Cnq5) {
            if (view instanceof LinearLayout) {
                View childAt = ((LinearLayout) view).getChildAt(0);
                MaterialTextView materialTextView = childAt instanceof MaterialTextView ? (MaterialTextView) childAt : null;
                if (materialTextView != null) {
                    Lx1jI.mTWLV(materialTextView, paytmSegmentControlV3.textAppearanceSubText);
                }
                paytmSegmentControlV3.pGHyP(w7Cnq5.dUI84(), false);
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabReselected(TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabSelected(final TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            if (PaytmSegmentControlV3.this.disabledTabs.contains(Integer.valueOf(tab.dUI84()))) {
                PaytmSegmentControlV3.this.e13FQ6(tab.dUI84());
                return;
            }
            final View viewIvfTYNl = tab.ivfTYNl();
            Handler handler = PaytmSegmentControlV3.this.mainHandler;
            final PaytmSegmentControlV3 paytmSegmentControlV3 = PaytmSegmentControlV3.this;
            handler.postDelayed(new Runnable() { // from class: dd.KeEzd6Yp
                @Override // java.lang.Runnable
                public final void run() {
                    PaytmSegmentControlV3.AAnYcst.eLbhX59K(viewIvfTYNl, paytmSegmentControlV3, tab);
                }
            }, PaytmSegmentControlV3.this.updateTextAppearanceDelay);
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabUnselected(final TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            final View viewIvfTYNl = tab.ivfTYNl();
            Handler handler = PaytmSegmentControlV3.this.mainHandler;
            final PaytmSegmentControlV3 paytmSegmentControlV3 = PaytmSegmentControlV3.this;
            handler.postDelayed(new Runnable() { // from class: dd.S9Hj6Bxi
                @Override // java.lang.Runnable
                public final void run() {
                    PaytmSegmentControlV3.AAnYcst.zDWsfFRp(viewIvfTYNl, paytmSegmentControlV3, tab);
                }
            }, PaytmSegmentControlV3.this.updateTextAppearanceDelay);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;
        public final boolean zDWsfFRp;

        public MY3jR(String count, int i10, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(count, "count");
            this.eszJ2B0a = count;
            this.aXYSYCVY = i10;
            this.eLbhX59K = z10;
            this.zDWsfFRp = z11;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final boolean eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K && this.zDWsfFRp == mY3jR.zDWsfFRp;
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (((((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp);
        }

        public String toString() {
            return "TabBadgeData(count=" + this.eszJ2B0a + ", context=" + this.aXYSYCVY + ", isMuted=" + this.eLbhX59K + ", isDisabled=" + this.zDWsfFRp + ")";
        }

        public final boolean zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmSegmentControlV3(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void ajI4U() {
        super.setSelectedTabIndicatorGravity(1);
        super.setSelectedTabIndicator(RFQ3AA8.osx7Pl0E(getContext(), N1vNRFSd.segmented_selected_tab_background));
        super.setSelectedTabIndicatorHeight(getTabHeight());
        super.setBackground(RFQ3AA8.osx7Pl0E(getContext(), N1vNRFSd.segmented_control_background));
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        setBackgroundTintList(ColorStateList.valueOf(xbU7b.eLbhX59K(this, Kc.AAnYcst.backgroundSegmentedControl)));
        super.setTabRippleColor(null);
        super.setTabTextColors(ColorStateList.valueOf(xbU7b.eLbhX59K(this, Kc.AAnYcst.textNeutralStrong)));
        super.setSelectedTabIndicatorColor(0);
    }

    private final void asrpyB() {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
    }

    private final void baBvqf() {
        oZ7qYn(new AAnYcst());
    }

    private final int getTabHeight() {
        return ((Number) this.tabHeight.getValue()).intValue();
    }

    public static final void iQPti(PaytmSegmentControlV3 paytmSegmentControlV3, int i10) {
        paytmSegmentControlV3.pGHyP(i10, paytmSegmentControlV3.getSelectedTabPosition() == i10);
    }

    private final void oFBLnx7(TabLayout.W7Cnq5 tab, boolean setSelected) {
        LinearLayout linearLayoutCn2fu = cn2fu();
        MaterialTextView materialTextViewSupclA = supclA();
        PaytmBadgeV3 paytmBadgeV3GbFHS2 = gbFHS2();
        materialTextViewSupclA.setText(tab.rjljd6i());
        zlPyDfl(materialTextViewSupclA, setSelected);
        linearLayoutCn2fu.addView(materialTextViewSupclA);
        linearLayoutCn2fu.addView(paytmBadgeV3GbFHS2);
        tab.yxejkub(linearLayoutCn2fu);
    }

    public static final int rCZ0V(PaytmSegmentControlV3 paytmSegmentControlV3) {
        return W7Cnq5.aXYSYCVY(paytmSegmentControlV3, LNd998w.segmented_tab_height);
    }

    public static /* synthetic */ void setTabBadge$default(PaytmSegmentControlV3 paytmSegmentControlV3, int i10, String str, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        if ((i12 & 8) != 0) {
            z10 = false;
        }
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        paytmSegmentControlV3.setTabBadge(i10, str, i11, z10, z11);
    }

    private final MaterialTextView supclA() {
        MaterialTextView materialTextView = new MaterialTextView(getContext());
        materialTextView.setId(R.id.text1);
        materialTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        materialTextView.setGravity(17);
        return materialTextView;
    }

    public static final void yRhi0ouT(PaytmSegmentControlV3 paytmSegmentControlV3, int i10) {
        paytmSegmentControlV3.qCP0O(i10);
    }

    public static final void zgyCN88q(PaytmBadgeV3 paytmBadgeV3, MY3jR mY3jR, boolean z10) {
        PaytmBadgeV3.setBadgeStyle$default(paytmBadgeV3, mY3jR.eszJ2B0a(), mY3jR.zDWsfFRp(), 1, null, 0, 24, null);
        paytmBadgeV3.setDisabled(z10);
        paytmBadgeV3.invalidate();
    }

    private final void zlPyDfl(MaterialTextView customFontTextView, boolean setSelected) {
        Lx1jI.mTWLV(customFontTextView, setSelected ? this.textAppearanceSubTextBold : this.textAppearanceSubText);
    }

    public final void ax4dV(int tabIndex) {
        TabLayout.W7Cnq5 w7Cnq5WtGiK9b = wtGiK9b(tabIndex);
        if (w7Cnq5WtGiK9b == null) {
            return;
        }
        View viewIvfTYNl = w7Cnq5WtGiK9b.ivfTYNl();
        LinearLayout linearLayout = viewIvfTYNl instanceof LinearLayout ? (LinearLayout) viewIvfTYNl : null;
        if (linearLayout == null) {
            return;
        }
        View childAt = linearLayout.getChildAt(0);
        MaterialTextView materialTextView = childAt instanceof MaterialTextView ? (MaterialTextView) childAt : null;
        if (materialTextView == null) {
            return;
        }
        if (this.disabledTabs.contains(Integer.valueOf(tabIndex))) {
            materialTextView.setAlpha(0.5f);
            materialTextView.setEnabled(false);
            w7Cnq5WtGiK9b.rjljd6i.setEnabled(false);
        } else {
            materialTextView.setAlpha(1.0f);
            materialTextView.setEnabled(true);
            w7Cnq5WtGiK9b.rjljd6i.setEnabled(true);
        }
        pGHyP(tabIndex, getSelectedTabPosition() == tabIndex);
    }

    public final LinearLayout cn2fu() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    public final void e13FQ6(int currentTabIndex) {
        int tabCount = getTabCount();
        for (int i10 = currentTabIndex + 1; i10 < tabCount; i10++) {
            if (!this.disabledTabs.contains(Integer.valueOf(i10))) {
                TabLayout.W7Cnq5 w7Cnq5WtGiK9b = wtGiK9b(i10);
                if (w7Cnq5WtGiK9b != null) {
                    w7Cnq5WtGiK9b.q1ORKN();
                    return;
                }
                return;
            }
        }
        do {
            currentTabIndex--;
            if (-1 >= currentTabIndex) {
                return;
            }
        } while (this.disabledTabs.contains(Integer.valueOf(currentTabIndex)));
        TabLayout.W7Cnq5 w7Cnq5WtGiK9b2 = wtGiK9b(currentTabIndex);
        if (w7Cnq5WtGiK9b2 != null) {
            w7Cnq5WtGiK9b2.q1ORKN();
        }
    }

    public final PaytmBadgeV3 gbFHS2() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PaytmBadgeV3 paytmBadgeV3 = new PaytmBadgeV3(context, null, 0, 0, 14, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart((int) getContext().getResources().getDimension(LNd998w.dimen_04));
        paytmBadgeV3.setLayoutParams(layoutParams);
        paytmBadgeV3.setVisibility(8);
        return paytmBadgeV3;
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void myMyVU(TabLayout.W7Cnq5 tab) {
        if (tab != null) {
            if (this.disabledTabs.contains(Integer.valueOf(tab.dUI84()))) {
                return;
            }
        }
        super.myMyVU(tab);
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

    public final void pGHyP(int tabPosition, boolean isSelected) {
        TabLayout.W7Cnq5 w7Cnq5WtGiK9b = wtGiK9b(tabPosition);
        if (w7Cnq5WtGiK9b == null) {
            return;
        }
        View viewIvfTYNl = w7Cnq5WtGiK9b.ivfTYNl();
        LinearLayout linearLayout = viewIvfTYNl instanceof LinearLayout ? (LinearLayout) viewIvfTYNl : null;
        if (linearLayout == null) {
            return;
        }
        final boolean z10 = true;
        View childAt = linearLayout.getChildAt(1);
        final PaytmBadgeV3 paytmBadgeV3 = childAt instanceof PaytmBadgeV3 ? (PaytmBadgeV3) childAt : null;
        if (paytmBadgeV3 == null) {
            return;
        }
        final MY3jR mY3jR = (MY3jR) this.tabBadges.get(Integer.valueOf(tabPosition));
        if (mY3jR == null) {
            paytmBadgeV3.setVisibility(8);
            return;
        }
        paytmBadgeV3.setVisibility(0);
        paytmBadgeV3.setText(mY3jR.aXYSYCVY());
        boolean zContains = this.disabledTabs.contains(Integer.valueOf(tabPosition));
        if (!mY3jR.eLbhX59K() && !zContains) {
            z10 = false;
        }
        PaytmBadgeV3.setBadgeStyle$default(paytmBadgeV3, mY3jR.eszJ2B0a(), mY3jR.zDWsfFRp(), 1, null, 0, 24, null);
        paytmBadgeV3.setDisabled(z10);
        paytmBadgeV3.invalidate();
        paytmBadgeV3.requestLayout();
        paytmBadgeV3.post(new Runnable() { // from class: dd.KPH7ZX6
            @Override // java.lang.Runnable
            public final void run() {
                PaytmSegmentControlV3.zgyCN88q(paytmBadgeV3, mY3jR, z10);
            }
        });
    }

    public final void qCP0O(int tabIndex) {
        MY3jR mY3jR;
        TabLayout.W7Cnq5 w7Cnq5WtGiK9b = wtGiK9b(tabIndex);
        if (w7Cnq5WtGiK9b == null) {
            return;
        }
        View viewIvfTYNl = w7Cnq5WtGiK9b.ivfTYNl();
        LinearLayout linearLayout = viewIvfTYNl instanceof LinearLayout ? (LinearLayout) viewIvfTYNl : null;
        if (linearLayout == null) {
            return;
        }
        boolean z10 = true;
        View childAt = linearLayout.getChildAt(1);
        PaytmBadgeV3 paytmBadgeV3 = childAt instanceof PaytmBadgeV3 ? (PaytmBadgeV3) childAt : null;
        if (paytmBadgeV3 == null || (mY3jR = (MY3jR) this.tabBadges.get(Integer.valueOf(tabIndex))) == null) {
            return;
        }
        linearLayout.removeView(paytmBadgeV3);
        PaytmBadgeV3 paytmBadgeV3GbFHS2 = gbFHS2();
        linearLayout.addView(paytmBadgeV3GbFHS2);
        paytmBadgeV3GbFHS2.setVisibility(0);
        paytmBadgeV3GbFHS2.setText(mY3jR.aXYSYCVY());
        PaytmBadgeV3.setBadgeStyle$default(paytmBadgeV3GbFHS2, mY3jR.eszJ2B0a(), mY3jR.zDWsfFRp(), 1, null, 0, 24, null);
        boolean zContains = this.disabledTabs.contains(Integer.valueOf(tabIndex));
        if (!mY3jR.eLbhX59K() && !zContains) {
            z10 = false;
        }
        paytmBadgeV3GbFHS2.setDisabled(z10);
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void rjljd6i(TabLayout.W7Cnq5 tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (getTabCount() >= 3) {
            return;
        }
        super.rjljd6i(tab);
    }

    public final void setTabBadge(int tabIndex, String count, int context, boolean isMuted, boolean isDisabled) {
        Intrinsics.checkNotNullParameter(count, "count");
        if (tabIndex < 0 || tabIndex >= getTabCount()) {
            throw new IllegalArgumentException("Tab index must be between 0 and " + (getTabCount() - 1));
        }
        if (!CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 2, 3, 4, -100}).contains(Integer.valueOf(context))) {
            throw new IllegalArgumentException("Invalid badge context");
        }
        this.tabBadges.put(Integer.valueOf(tabIndex), new MY3jR(count, context, isMuted, isDisabled));
        pGHyP(tabIndex, getSelectedTabPosition() == tabIndex);
    }

    public final void setTabDisabled(final int tabIndex, boolean disabled) {
        if (tabIndex < 0 || tabIndex >= getTabCount()) {
            throw new IllegalArgumentException("Tab index must be between 0 and " + (getTabCount() - 1));
        }
        if (disabled) {
            this.disabledTabs.add(Integer.valueOf(tabIndex));
            if (getSelectedTabPosition() == tabIndex) {
                e13FQ6(tabIndex);
            }
        } else {
            this.disabledTabs.remove(Integer.valueOf(tabIndex));
        }
        ax4dV(tabIndex);
        TabLayout.W7Cnq5 w7Cnq5WtGiK9b = wtGiK9b(tabIndex);
        View viewIvfTYNl = w7Cnq5WtGiK9b != null ? w7Cnq5WtGiK9b.ivfTYNl() : null;
        LinearLayout linearLayout = viewIvfTYNl instanceof LinearLayout ? (LinearLayout) viewIvfTYNl : null;
        View childAt = linearLayout != null ? linearLayout.getChildAt(1) : null;
        PaytmBadgeV3 paytmBadgeV3 = childAt instanceof PaytmBadgeV3 ? (PaytmBadgeV3) childAt : null;
        if (paytmBadgeV3 != null) {
            paytmBadgeV3.invalidate();
            paytmBadgeV3.requestLayout();
            if (disabled) {
                paytmBadgeV3.post(new Runnable() { // from class: dd.PxxW8Q1
                    @Override // java.lang.Runnable
                    public final void run() {
                        PaytmSegmentControlV3.iQPti(this.njNibPNp, tabIndex);
                    }
                });
            } else {
                post(new Runnable() { // from class: dd.GAJbYy
                    @Override // java.lang.Runnable
                    public final void run() {
                        PaytmSegmentControlV3.yRhi0ouT(this.njNibPNp, tabIndex);
                    }
                });
            }
        }
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabIndicatorFullWidth(boolean tabIndicatorFullWidth) {
        super.setTabIndicatorFullWidth(true);
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabMode(int mode) {
        super.setTabMode(1);
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void zPJpxWz(TabLayout.W7Cnq5 tab, int position, boolean setSelected) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        super.zPJpxWz(tab, position, setSelected);
        View viewIvfTYNl = tab.ivfTYNl();
        if (viewIvfTYNl == null) {
            oFBLnx7(tab, setSelected);
            return;
        }
        if (!(viewIvfTYNl instanceof LinearLayout)) {
            throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("Does not support customized tab view");
        }
        View childAt = ((LinearLayout) viewIvfTYNl).getChildAt(0);
        MaterialTextView materialTextView = childAt instanceof MaterialTextView ? (MaterialTextView) childAt : null;
        if (materialTextView != null) {
            zlPyDfl(materialTextView, setSelected);
        }
        pGHyP(position, setSelected);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmSegmentControlV3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setSelectedTabIndicator(Drawable tabSelectedIndicator) {
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabTextColors(ColorStateList textColor) {
    }

    public /* synthetic */ PaytmSegmentControlV3(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? Kc.AAnYcst.tabStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmSegmentControlV3(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.updateTextAppearanceDelay = 200L;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.tabHeight = LazyKt.lazy(new Function0() { // from class: dd.LV4CzgpJ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmSegmentControlV3.rCZ0V(this.njNibPNp));
            }
        });
        Yc.N1vNRFSd n1vNRFSd = Yc.N1vNRFSd.eszJ2B0a;
        this.textAppearanceSubText = n1vNRFSd.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceSubText);
        this.textAppearanceSubTextBold = n1vNRFSd.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceSubTextBold);
        this.tabBadges = new LinkedHashMap();
        this.disabledTabs = new LinkedHashSet();
        ajI4U();
        asrpyB();
        baBvqf();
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
