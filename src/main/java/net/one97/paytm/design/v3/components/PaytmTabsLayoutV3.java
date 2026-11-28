package net.one97.paytm.design.v3.components;

import Kc.AAnYcst;
import Kc.GU39Hcg;
import Kc.LNd998w;
import Pc.W7Cnq5;
import Yc.N1vNRFSd;
import Yc.XbU7b;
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
import androidx.core.widget.Lx1jI;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textview.MaterialTextView;
import fc6oya3h.RFQ3AA8;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.v3.components.PaytmTabsLayoutV3;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010#\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ!\u0010\u001b\u001a\u00020\u000b2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J%\u0010\"\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\rJ\u0015\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0014¢\u0006\u0004\b&\u0010'J'\u0010+\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0006H\u0014¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\rJ\u0017\u00106\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\rJ\u0017\u00108\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0014H\u0016¢\u0006\u0004\b8\u0010'J\u0017\u0010:\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0014H\u0016¢\u0006\u0004\b:\u0010'J\u0019\u0010=\u001a\u00020\u000b2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010=\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\rJ\u0017\u0010A\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010\rJ\u0019\u0010D\u001a\u00020\u000b2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u0006H\u0016¢\u0006\u0004\bG\u0010\rJ\u0019\u0010I\u001a\u00020\u000b2\b\u0010H\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bI\u0010>J\u0017\u0010K\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u0006H\u0016¢\u0006\u0004\bK\u0010\rJ\u0017\u0010L\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bL\u0010\rJ\u0019\u0010N\u001a\u00020\u000b2\b\u0010M\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bN\u0010EJ\u001f\u0010N\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\u00062\u0006\u0010P\u001a\u00020\u0006H\u0016¢\u0006\u0004\bN\u00102R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010U\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010W\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010TR\u0014\u0010Y\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010TR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00060Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010`\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R \u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001d0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR \u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010cR \u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010cR$\u0010k\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010j¨\u0006l"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmTabsLayoutV3;", "Lcom/google/android/material/tabs/TabLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "tabIndex", "", "baBvqf", "(I)V", "pXVfQS", "()V", "oFBLnx7", "htsFy", "Lcom/google/android/material/textview/MaterialTextView;", "textView", "", "setSelected", "dhljW", "(Lcom/google/android/material/textview/MaterialTextView;Z)V", "wZvYQ", "Lkotlin/Function1;", "listener", "setOnDisabledTabClickListener", "(Lkotlin/jvm/functions/Function1;)V", "", "count", "setTabBadgeCount", "(ILjava/lang/String;)V", "isMuted", "setTabBadgeStyle", "(IIZ)V", "akPTh9t", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setHighlightEnabled", "(Z)V", "Lcom/google/android/material/tabs/TabLayout$W7Cnq5;", "tab", "position", "zPJpxWz", "(Lcom/google/android/material/tabs/TabLayout$W7Cnq5;IZ)V", "myMyVU", "(Lcom/google/android/material/tabs/TabLayout$W7Cnq5;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "mode", "setTabMode", "gravity", "setTabGravity", "tabIndicatorFullWidth", "setTabIndicatorFullWidth", "unboundedRipple", "setUnboundedRipple", "Landroid/graphics/drawable/Drawable;", "tabSelectedIndicator", "setSelectedTabIndicator", "(Landroid/graphics/drawable/Drawable;)V", "tabSelectedIndicatorResourceId", "indicatorGravity", "setSelectedTabIndicatorGravity", "Landroid/content/res/ColorStateList;", "color", "setTabRippleColor", "(Landroid/content/res/ColorStateList;)V", "tabRippleColorResourceId", "setTabRippleColorResource", "background", "setBackground", "resid", "setBackgroundResource", "setBackgroundColor", "textColor", "setTabTextColors", "normalColor", "selectedColor", "fhDfH", "Landroid/util/AttributeSet;", "xKNXp", "I", "tabHeight", "w8CBmK", "textAppearanceBody", "yTL1Gt", "textAppearanceBodySemiBold", "", "cYUiV", "Ljava/util/Set;", "disabledTabs", "v89owQ", "Z", "isHighlightEnabled", "", "pJRO5", "Ljava/util/Map;", "tabBadgeCounts", "t6vEnjR", "tabBadgeContexts", "gCEutX", "tabBadgeMutedStates", "fuOP47Cb", "Lkotlin/jvm/functions/Function1;", "onDisabledTabClickListener", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmTabsLayoutV3 extends TabLayout {

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public final Set disabledTabs;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public final AttributeSet attrs;

    /* JADX INFO: renamed from: fuOP47Cb, reason: from kotlin metadata */
    public Function1 onDisabledTabClickListener;

    /* JADX INFO: renamed from: gCEutX, reason: from kotlin metadata */
    public final Map tabBadgeMutedStates;

    /* JADX INFO: renamed from: pJRO5, reason: from kotlin metadata */
    public final Map tabBadgeCounts;

    /* JADX INFO: renamed from: t6vEnjR, reason: from kotlin metadata */
    public final Map tabBadgeContexts;

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public boolean isHighlightEnabled;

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
            if (materialTextView == null || PaytmTabsLayoutV3.this.disabledTabs.contains(Integer.valueOf(tab.dUI84()))) {
                return;
            }
            Lx1jI.mTWLV(materialTextView, PaytmTabsLayoutV3.this.textAppearanceBodySemiBold);
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabUnselected(TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            View viewIvfTYNl = tab.ivfTYNl();
            MaterialTextView materialTextView = viewIvfTYNl != null ? (MaterialTextView) viewIvfTYNl.findViewById(R.id.text1) : null;
            if (materialTextView == null || PaytmTabsLayoutV3.this.disabledTabs.contains(Integer.valueOf(tab.dUI84()))) {
                return;
            }
            Lx1jI.mTWLV(materialTextView, PaytmTabsLayoutV3.this.textAppearanceBody);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmTabsLayoutV3(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void dhljW(MaterialTextView textView, boolean setSelected) {
        Lx1jI.mTWLV(textView, setSelected ? this.textAppearanceBodySemiBold : this.textAppearanceBody);
    }

    private final void htsFy() {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        super.setSelectedTabIndicatorColor(xbU7b.eLbhX59K(this, AAnYcst.borderPrimaryStrong));
        super.setSelectedTabIndicatorHeight(W7Cnq5.aXYSYCVY(this, LNd998w.tab_indicator_height));
        setTabMode(0);
        setTabGravity(2);
        setUnboundedRipple(false);
        super.setTabRippleColor(RFQ3AA8.zDWsfFRp(getContext(), Kc.RFQ3AA8.ripple_dark_color_selector));
        super.setTabTextColors(ColorStateList.valueOf(xbU7b.eLbhX59K(this, AAnYcst.textNeutralStrong)));
        setTabIndicatorFullWidth(false);
    }

    private final void oFBLnx7() {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
    }

    public static final void oqgjooY(PaytmTabsLayoutV3 paytmTabsLayoutV3, int i10, View view) {
        paytmTabsLayoutV3.akPTh9t(i10);
    }

    private final void wZvYQ() {
        new Handler(Looper.getMainLooper());
        oZ7qYn(new MY3jR());
    }

    public static final void zlPyDfl(PaytmTabsLayoutV3 paytmTabsLayoutV3, int i10, View view) {
        paytmTabsLayoutV3.akPTh9t(i10);
    }

    public final void akPTh9t(int tabIndex) {
        if (tabIndex < 0 || tabIndex >= getTabCount()) {
            return;
        }
        this.tabBadgeCounts.remove(Integer.valueOf(tabIndex));
        this.tabBadgeContexts.remove(Integer.valueOf(tabIndex));
        this.tabBadgeMutedStates.remove(Integer.valueOf(tabIndex));
        baBvqf(tabIndex);
    }

    public final void baBvqf(final int tabIndex) {
        View viewIvfTYNl;
        PaytmBadgeV3 paytmBadgeV3;
        TabLayout.W7Cnq5 w7Cnq5WtGiK9b = wtGiK9b(tabIndex);
        if (w7Cnq5WtGiK9b == null || (viewIvfTYNl = w7Cnq5WtGiK9b.ivfTYNl()) == null || (paytmBadgeV3 = (PaytmBadgeV3) viewIvfTYNl.findViewById(Kc.W7Cnq5.tab_badge)) == null) {
            return;
        }
        String str = (String) this.tabBadgeCounts.get(Integer.valueOf(tabIndex));
        if (str == null || str.length() <= 0) {
            paytmBadgeV3.setVisibility(8);
            return;
        }
        paytmBadgeV3.setText(str);
        Integer num = (Integer) this.tabBadgeContexts.get(Integer.valueOf(tabIndex));
        Boolean bool = (Boolean) this.tabBadgeMutedStates.get(Integer.valueOf(tabIndex));
        if (num == null || bool == null) {
            PaytmBadgeV3.setBadgeStyle$default(paytmBadgeV3, 0, false, 1, null, 0, 24, null);
        } else {
            PaytmBadgeV3.setBadgeStyle$default(paytmBadgeV3, num.intValue(), bool.booleanValue(), 1, null, 0, 24, null);
        }
        if (this.disabledTabs.contains(Integer.valueOf(tabIndex))) {
            paytmBadgeV3.setDisabled(true);
        } else {
            paytmBadgeV3.setDisabled(false);
        }
        paytmBadgeV3.setOnClickListener(new View.OnClickListener() { // from class: dd.JnxaAci
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmTabsLayoutV3.zlPyDfl(this.njNibPNp, tabIndex, view);
            }
        });
        paytmBadgeV3.setVisibility(0);
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void myMyVU(TabLayout.W7Cnq5 tab) {
        if (tab == null || !this.disabledTabs.contains(Integer.valueOf(tab.dUI84()))) {
            super.myMyVU(tab);
            return;
        }
        Function1 function1 = this.onDisabledTabClickListener;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(tab.dUI84()));
        }
    }

    @Override // com.google.android.material.tabs.TabLayout, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getLayoutParams().height == -2 || getLayoutParams().height < this.tabHeight) {
            getLayoutParams().height = this.tabHeight;
        }
    }

    public final void pXVfQS() {
        if (!this.isHighlightEnabled) {
            super.setSelectedTabIndicatorHeight(0);
        } else {
            super.setSelectedTabIndicatorColor(XbU7b.eszJ2B0a.eLbhX59K(this, AAnYcst.borderPrimaryStrong));
            super.setSelectedTabIndicatorHeight(W7Cnq5.aXYSYCVY(this, LNd998w.tab_indicator_height));
        }
    }

    public final void setHighlightEnabled(boolean enabled) {
        this.isHighlightEnabled = enabled;
        pXVfQS();
    }

    public final void setOnDisabledTabClickListener(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDisabledTabClickListener = listener;
    }

    public final void setTabBadgeCount(int tabIndex, String count) {
        if (tabIndex < 0 || tabIndex >= getTabCount()) {
            return;
        }
        if (count == null || count.length() <= 0) {
            this.tabBadgeCounts.remove(Integer.valueOf(tabIndex));
        } else {
            this.tabBadgeCounts.put(Integer.valueOf(tabIndex), count);
        }
        baBvqf(tabIndex);
    }

    public final void setTabBadgeStyle(final int tabIndex, int context, boolean isMuted) {
        TabLayout.W7Cnq5 w7Cnq5WtGiK9b;
        View viewIvfTYNl;
        PaytmBadgeV3 paytmBadgeV3;
        if (tabIndex < 0 || tabIndex >= getTabCount() || (w7Cnq5WtGiK9b = wtGiK9b(tabIndex)) == null || (viewIvfTYNl = w7Cnq5WtGiK9b.ivfTYNl()) == null || (paytmBadgeV3 = (PaytmBadgeV3) viewIvfTYNl.findViewById(Kc.W7Cnq5.tab_badge)) == null) {
            return;
        }
        this.tabBadgeContexts.put(Integer.valueOf(tabIndex), Integer.valueOf(context));
        this.tabBadgeMutedStates.put(Integer.valueOf(tabIndex), Boolean.valueOf(isMuted));
        PaytmBadgeV3.setBadgeStyle$default(paytmBadgeV3, context, isMuted, 1, null, 0, 24, null);
        if (this.disabledTabs.contains(Integer.valueOf(tabIndex))) {
            paytmBadgeV3.setDisabled(true);
        } else {
            paytmBadgeV3.setDisabled(false);
        }
        paytmBadgeV3.setOnClickListener(new View.OnClickListener() { // from class: dd.DfHk7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmTabsLayoutV3.oqgjooY(this.njNibPNp, tabIndex, view);
            }
        });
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
        View viewInflate = LayoutInflater.from(getContext()).inflate(GU39Hcg.paytmtablayout_custom_view, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.View");
        TabLayout.TabView tabView = tab.rjljd6i;
        int i10 = LNd998w.tab_start_end_padding;
        tabView.setPadding(W7Cnq5.aXYSYCVY(this, i10), 0, W7Cnq5.aXYSYCVY(this, i10), 0);
        tab.rjljd6i.setMinimumWidth(0);
        View viewFindViewById = viewInflate.findViewById(R.id.text1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        MaterialTextView materialTextView = (MaterialTextView) viewFindViewById;
        if (this.disabledTabs.contains(Integer.valueOf(position))) {
            dhljW(materialTextView, false);
            materialTextView.setTextColor(XbU7b.eszJ2B0a.eLbhX59K(this, AAnYcst.textNeutralWeak));
            materialTextView.setEnabled(false);
        } else {
            dhljW(materialTextView, setSelected);
        }
        tab.yxejkub(viewInflate);
        baBvqf(position);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmTabsLayoutV3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setSelectedTabIndicator(Drawable tabSelectedIndicator) {
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabTextColors(ColorStateList textColor) {
    }

    public /* synthetic */ PaytmTabsLayoutV3(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? AAnYcst.tabStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmTabsLayoutV3(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.tabHeight = W7Cnq5.aXYSYCVY(this, LNd998w.tab_height);
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        this.textAppearanceBody = n1vNRFSd.osx7Pl0E(this, AAnYcst.paytmTextAppearanceBody);
        this.textAppearanceBodySemiBold = n1vNRFSd.osx7Pl0E(this, AAnYcst.paytmTextAppearanceBodySemiBold);
        this.disabledTabs = new LinkedHashSet();
        this.isHighlightEnabled = true;
        this.tabBadgeCounts = new LinkedHashMap();
        this.tabBadgeContexts = new LinkedHashMap();
        this.tabBadgeMutedStates = new LinkedHashMap();
        htsFy();
        oFBLnx7();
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
