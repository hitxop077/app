package net.one97.paytm.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.viewmodel.SharedHomeVM;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 c2\u00020\u0001:\u0002deB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013JC\u0010\u001b\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010\u001eJ\u0019\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"J'\u0010%\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J/\u0010*\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+JC\u0010/\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u0006\u0010,\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00062\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00192\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J'\u00102\u001a\u00020\r2\u0006\u00101\u001a\u00020#2\u0006\u0010'\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\rH\u0002¢\u0006\u0004\b4\u0010\u001eR\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R$\u0010>\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00107\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010B\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00107\u001a\u0004\b@\u0010;\"\u0004\bA\u0010=R\u0018\u0010E\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010K\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001c\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00060L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010R\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR \u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020 0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR#\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002050S8\u0006¢\u0006\f\n\u0004\bW\u0010U\u001a\u0004\bX\u0010YR\u0016\u0010\\\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010QR\u001b\u0010b\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a¨\u0006f"}, d2 = {"Lnet/one97/paytm/widget/CustomBottomNavigation;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getSelectedTabIndex", "()I", "position", "", "setCurrentIndex", "(I)V", "Lnet/one97/paytm/widget/CustomBottomNavigation$AAnYcst;", "listener", "setOnTabSelectedListener", "(Lnet/one97/paytm/widget/CustomBottomNavigation$AAnYcst;)V", "", "homeTabAccLabel", "tabText", "primaryUrl", "secondaryUrl", "Lkotlin/Pair;", "tabTextColors", "osx7Pl0E", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;)V", "oZ7qYn", "()V", "qLLw0g", "Landroid/graphics/drawable/Drawable;", "rjljd6i", "(I)Landroid/graphics/drawable/Drawable;", "Landroid/widget/ImageView;", "tabIcon", "uYRSwDm", "(Ljava/lang/String;Landroid/widget/ImageView;I)V", "url", "", "isPrimary", "q1ORKN", "(Ljava/lang/String;Landroid/widget/ImageView;IZ)V", "gifUrl", "Landroid/widget/TextView;", "tabTextView", "zPJpxWz", "(Landroid/widget/ImageView;Ljava/lang/String;ILkotlin/Pair;Landroid/widget/TextView;)V", "animatedImageView", "uTIfLNK0", "(Landroid/widget/ImageView;Ljava/lang/String;I)V", "mTWLV", "Landroid/view/View;", "njNibPNp", "Landroid/view/View;", "homeBgGradView", "vo5p9AUA", "getBottomTabsBackground", "()Landroid/view/View;", "setBottomTabsBackground", "(Landroid/view/View;)V", "bottomTabsBackground", "gmzPK", "getIndicator", "setIndicator", "indicator", "zYD7SXW6", "Landroid/widget/ImageView;", "currentTabIcon", "xINpNt2d", "Landroid/graphics/drawable/Drawable;", "gifDrawable", "fdmP9GD", "Lnet/one97/paytm/widget/CustomBottomNavigation$AAnYcst;", "tabSelectedListener", "", "vskcqLTQ", "Ljava/util/List;", "unSelectedTextColor", "pz7TsV", "I", "selectedTabPosition", "", "dNE3s", "Ljava/util/Map;", "secondaryIcons", "i2VlO", "getPosVsViewMap", "()Ljava/util/Map;", "posVsViewMap", "zigsCJW", "tabSize", "Lnet/one97/paytm/homepage/viewmodel/SharedHomeVM;", "ca3iT", "Lkotlin/Lazy;", "getSharedHomeVM", "()Lnet/one97/paytm/homepage/viewmodel/SharedHomeVM;", "sharedHomeVM", "bBHqyf", "MY3jR", "AAnYcst", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomBottomNavigation extends RelativeLayout {
    public static final int xnFvJEz = 8;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy sharedHomeVM;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Map secondaryIcons;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public AAnYcst tabSelectedListener;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public View indicator;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Map posVsViewMap;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public View homeBgGradView;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int selectedTabPosition;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public View bottomTabsBackground;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public List unSelectedTextColor;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Drawable gifDrawable;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ImageView currentTabIcon;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public int tabSize;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY(int i10);

        void eszJ2B0a(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements B7.RFQ3AA8 {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ CustomBottomNavigation eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;
        public final /* synthetic */ ImageView zDWsfFRp;

        public LNd998w(int i10, boolean z10, CustomBottomNavigation customBottomNavigation, ImageView imageView) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = z10;
            this.eLbhX59K = customBottomNavigation;
            this.zDWsfFRp = imageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            Objects.toString(drawable);
            int unused = this.eLbhX59K.selectedTabPosition;
            if (!this.aXYSYCVY) {
                if (this.eLbhX59K.selectedTabPosition != this.eszJ2B0a) {
                    this.zDWsfFRp.setImageDrawable(drawable);
                }
                if (drawable != null) {
                    CustomBottomNavigation customBottomNavigation = this.eLbhX59K;
                    customBottomNavigation.secondaryIcons.put(Integer.valueOf(this.eszJ2B0a), drawable);
                    return;
                }
                return;
            }
            if (this.eLbhX59K.selectedTabPosition == this.eszJ2B0a) {
                if (drawable instanceof ufnph8.RFQ3AA8) {
                    ufnph8.RFQ3AA8 rfq3aa8 = (ufnph8.RFQ3AA8) drawable;
                    rfq3aa8.stop();
                    rfq3aa8.uYRSwDm(1);
                    this.zDWsfFRp.setImageDrawable(drawable);
                    rfq3aa8.yxejkub();
                    this.eLbhX59K.gifDrawable = drawable;
                    return;
                }
                if (drawable instanceof ffhdx.Lx1jI) {
                    ffhdx.Lx1jI lx1jI = (ffhdx.Lx1jI) drawable;
                    if (SFUtils.INSTANCE.isGif(lx1jI)) {
                        lx1jI.stop();
                        lx1jI.yxejkub(1);
                        this.zDWsfFRp.setImageDrawable(drawable);
                        lx1jI.mTWLV();
                        this.eLbhX59K.gifDrawable = drawable;
                        return;
                    }
                }
                this.zDWsfFRp.setImageDrawable(drawable);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            if (exc != null) {
                exc.getMessage();
            }
            int unused = this.eLbhX59K.selectedTabPosition;
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this.eLbhX59K.getContext(), p229he.XbU7b.default_tab_icon);
            if (drawableOsx7Pl0E != null) {
                boolean z10 = this.aXYSYCVY;
                CustomBottomNavigation customBottomNavigation = this.eLbhX59K;
                int i10 = this.eszJ2B0a;
                ImageView imageView = this.zDWsfFRp;
                if (z10) {
                    if (customBottomNavigation.selectedTabPosition == i10) {
                        imageView.setImageDrawable(drawableOsx7Pl0E);
                    }
                } else {
                    if (customBottomNavigation.selectedTabPosition != i10) {
                        imageView.setImageDrawable(drawableOsx7Pl0E);
                    }
                    customBottomNavigation.secondaryIcons.put(Integer.valueOf(i10), drawableOsx7Pl0E);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends androidx.core.view.MY3jR {
        public final /* synthetic */ String eszJ2B0a;

        public RFQ3AA8(String str) {
            this.eszJ2B0a = str;
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View host, n61oxo9k.LksRT6 info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(16, this.eszJ2B0a));
            host.setClickable(true);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomBottomNavigation(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void dUI84(CustomBottomNavigation customBottomNavigation, int i10, ImageView imageView, String str, Pair pair, TextView textView, View view) {
        if (!customBottomNavigation.getSharedHomeVM().getEnableTabClick() || i10 >= net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.ceTXybVl().size()) {
            return;
        }
        Intrinsics.checkNotNull(imageView);
        Intrinsics.checkNotNull(textView);
        customBottomNavigation.zPJpxWz(imageView, str, i10, pair, textView);
    }

    private final SharedHomeVM getSharedHomeVM() {
        return (SharedHomeVM) this.sharedHomeVM.getValue();
    }

    public static final SharedHomeVM yxejkub(Context context) {
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (SharedHomeVM) new KpPYc30((FragmentActivity) context).eszJ2B0a(SharedHomeVM.class);
    }

    public final View getBottomTabsBackground() {
        return this.bottomTabsBackground;
    }

    public final View getIndicator() {
        return this.indicator;
    }

    public final Map<Integer, View> getPosVsViewMap() {
        return this.posVsViewMap;
    }

    /* JADX INFO: renamed from: getSelectedTabIndex, reason: from getter */
    public final int getSelectedTabPosition() {
        return this.selectedTabPosition;
    }

    public final void mTWLV() {
        Drawable drawable = this.gifDrawable;
        if (drawable instanceof ufnph8.RFQ3AA8) {
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
            if (((ufnph8.RFQ3AA8) drawable).isRunning()) {
                Drawable drawable2 = this.gifDrawable;
                Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type com.bumptech.glide.load.resource.gif.GifDrawable");
                ((ufnph8.RFQ3AA8) drawable2).stop();
            }
        } else if (drawable instanceof ffhdx.Lx1jI) {
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type com.bumptech.glide.integration.webp.decoder.WebpDrawable");
            if (((ffhdx.Lx1jI) drawable).isRunning()) {
                Drawable drawable3 = this.gifDrawable;
                Intrinsics.checkNotNull(drawable3, "null cannot be cast to non-null type com.bumptech.glide.integration.webp.decoder.WebpDrawable");
                ((ffhdx.Lx1jI) drawable3).stop();
            }
        }
        this.gifDrawable = null;
    }

    public final void oZ7qYn() {
        removeAllViews();
        p740yc.RFQ3AA8.aXYSYCVY().qLLw0g();
        this.tabSize = 0;
        this.selectedTabPosition = -1;
        this.secondaryIcons.clear();
    }

    public final synchronized void osx7Pl0E(String homeTabAccLabel, String tabText, final String primaryUrl, String secondaryUrl, final Pair tabTextColors) throws Throwable {
        try {
            try {
                Intrinsics.checkNotNullParameter(tabText, "tabText");
                Intrinsics.checkNotNullParameter(primaryUrl, "primaryUrl");
                Intrinsics.checkNotNullParameter(secondaryUrl, "secondaryUrl");
                Intrinsics.checkNotNullParameter(tabTextColors, "tabTextColors");
                View viewInflate = LayoutInflater.from(getContext()).inflate(p229he.GU39Hcg.tab_item_layout, (ViewGroup) this, false);
                viewInflate.setId(View.generateViewId());
                final ImageView imageView = (ImageView) viewInflate.findViewById(p229he.W7Cnq5.tab_icon);
                final TextView textView = (TextView) viewInflate.findViewById(p229he.W7Cnq5.tab_text);
                Intrinsics.checkNotNull(imageView);
                uYRSwDm(secondaryUrl, imageView, this.tabSize);
                imageView.setTag(secondaryUrl);
                textView.setText(tabText);
                textView.setTextColor(((Number) tabTextColors.getSecond()).intValue());
                this.unSelectedTextColor.add(tabTextColors.getSecond());
                final int i10 = this.tabSize;
                this.posVsViewMap.put(Integer.valueOf(i10), viewInflate);
                viewInflate.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.widget.AXWzg4r
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CustomBottomNavigation.dUI84(this.njNibPNp, i10, imageView, primaryUrl, tabTextColors, textView, view);
                    }
                });
                if (homeTabAccLabel == null || homeTabAccLabel.length() == 0) {
                    homeTabAccLabel = tabText;
                }
                net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
                viewInflate.setContentDescription(homeTabAccLabel + " tab " + (i10 + 1) + " of " + jg4Z0Io9.ceTXybVl().size());
                B7egvu.iQPti(viewInflate, new RFQ3AA8("select"));
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, -2);
                layoutParams.width = getContext().getResources().getDisplayMetrics().widthPixels / jg4Z0Io9.ceTXybVl().size();
                layoutParams.addRule(15);
                if (i10 == 0) {
                    layoutParams.addRule(20);
                } else {
                    View view = (View) this.posVsViewMap.get(Integer.valueOf(i10 - 1));
                    if (view != null) {
                        layoutParams.addRule(1, view.getId());
                    }
                }
                viewInflate.setLayoutParams(layoutParams);
                addView(viewInflate);
                this.tabSize++;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    public final void q1ORKN(String url, ImageView tabIcon, int position, boolean isPrimary) {
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null).gbFHS2(null, new LNd998w(position, isPrimary, this, tabIcon));
    }

    public final void qLLw0g() {
        View view = new View(getContext());
        this.homeBgGradView = view;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, p497q7.LNd998w.osx7Pl0E(35));
        layoutParams.bottomMargin = p497q7.LNd998w.osx7Pl0E(37);
        layoutParams.addRule(10);
        layoutParams.addRule(20);
        layoutParams.addRule(21);
        view.setLayoutParams(layoutParams);
        view.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(view.getContext(), p229he.XbU7b.home_background_with_gradient));
        view.setId(View.generateViewId());
        addView(this.homeBgGradView);
        View view2 = new View(getContext());
        this.bottomTabsBackground = view2;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, p497q7.LNd998w.osx7Pl0E(70));
        layoutParams2.topMargin = p497q7.LNd998w.osx7Pl0E(5);
        layoutParams2.addRule(6);
        view2.setLayoutParams(layoutParams2);
        view2.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(view2.getContext(), p229he.LNd998w.white));
        view2.setId(View.generateViewId());
        addView(this.bottomTabsBackground);
        View view3 = new View(getContext());
        this.indicator = view3;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(p497q7.LNd998w.osx7Pl0E(58), p497q7.LNd998w.osx7Pl0E(32));
        layoutParams3.topMargin = p497q7.LNd998w.osx7Pl0E(26);
        view3.setLayoutParams(layoutParams3);
        view3.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(view3.getContext(), p229he.XbU7b.oval_indicator));
        view3.setId(View.generateViewId());
        view3.setVisibility(4);
        addView(this.indicator);
    }

    public final Drawable rjljd6i(int position) {
        if (position < 0 || position >= this.secondaryIcons.size()) {
            return null;
        }
        return (Drawable) this.secondaryIcons.get(Integer.valueOf(position));
    }

    public final void setBottomTabsBackground(View view) {
        this.bottomTabsBackground = view;
    }

    public final void setCurrentIndex(int position) {
        Item.LayoutData layout;
        Item.LayoutData layout2;
        if (position >= 0 && position < this.tabSize) {
            View view = (View) this.posVsViewMap.get(Integer.valueOf(position));
            String textColor = null;
            ImageView imageView = view != null ? (ImageView) view.findViewById(p229he.W7Cnq5.tab_icon) : null;
            View view2 = (View) this.posVsViewMap.get(Integer.valueOf(position));
            TextView textView = view2 != null ? (TextView) view2.findViewById(p229he.W7Cnq5.tab_text) : null;
            net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
            List listCeTXybVl = jg4Z0Io9.ceTXybVl();
            if (imageView == null || textView == null || position >= listCeTXybVl.size()) {
                return;
            }
            String altImageUrl = ((Nd.N1vNRFSd) listCeTXybVl.get(position)).getAltImageUrl();
            Item item = ((Nd.N1vNRFSd) jg4Z0Io9.ceTXybVl().get(position)).getItem();
            String labelColor = (item == null || (layout2 = item.getLayout()) == null) ? null : layout2.getLabelColor();
            Context context = getContext();
            int i10 = p229he.LNd998w.black;
            Integer numValueOf = Integer.valueOf(SFSColorUtils.getParsedColor(labelColor, context, i10));
            Item item2 = ((Nd.N1vNRFSd) jg4Z0Io9.ceTXybVl().get(position)).getItem();
            if (item2 != null && (layout = item2.getLayout()) != null) {
                textColor = layout.getTextColor();
            }
            zPJpxWz(imageView, altImageUrl, position, new Pair(numValueOf, Integer.valueOf(SFSColorUtils.getParsedColor(textColor, getContext(), i10))), textView);
            this.selectedTabPosition = position;
        }
    }

    public final void setIndicator(View view) {
        this.indicator = view;
    }

    public final void setOnTabSelectedListener(AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.tabSelectedListener = listener;
    }

    public final void uTIfLNK0(ImageView animatedImageView, String url, int position) {
        if (Intrinsics.areEqual(animatedImageView, this.currentTabIcon)) {
            return;
        }
        mTWLV();
        ImageView imageView = this.currentTabIcon;
        if (imageView != null ? Intrinsics.areEqual(imageView.getTag(), Integer.valueOf(this.selectedTabPosition)) : false) {
            ImageView imageView2 = this.currentTabIcon;
            if (imageView2 != null) {
                imageView2.setImageDrawable(rjljd6i(this.selectedTabPosition));
            }
        } else {
            ImageView imageView3 = this.currentTabIcon;
            if (imageView3 != null) {
                Object tag = imageView3 != null ? imageView3.getTag() : null;
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                imageView3.setImageDrawable(num != null ? rjljd6i(num.intValue()) : null);
            }
        }
        this.currentTabIcon = animatedImageView;
        if (animatedImageView != null) {
            animatedImageView.setTag(Integer.valueOf(position));
        }
        q1ORKN(url, animatedImageView, position, true);
    }

    public final void uYRSwDm(String secondaryUrl, ImageView tabIcon, int position) {
        q1ORKN(secondaryUrl, tabIcon, position, false);
    }

    public final void zPJpxWz(ImageView tabIcon, String gifUrl, int position, Pair tabTextColors, TextView tabTextView) {
        if (position == this.selectedTabPosition) {
            AAnYcst aAnYcst = this.tabSelectedListener;
            if (aAnYcst != null) {
                aAnYcst.aXYSYCVY(position);
                return;
            }
            return;
        }
        uTIfLNK0(tabIcon, gifUrl, position);
        AAnYcst aAnYcst2 = this.tabSelectedListener;
        if (aAnYcst2 != null) {
            aAnYcst2.eszJ2B0a(position);
        }
        this.selectedTabPosition = position;
        tabTextView.setTextColor(((Number) tabTextColors.getFirst()).intValue());
        ExtensionUtils.INSTANCE.setCustomFont(tabTextView, getContext(), SFConstants.INTER_SEMIBOLD);
        int i10 = this.tabSize;
        for (int i11 = 0; i11 < i10; i11++) {
            View view = (View) this.posVsViewMap.get(Integer.valueOf(i11));
            TextView textView = view != null ? (TextView) view.findViewById(p229he.W7Cnq5.tab_text) : null;
            if (i11 != position) {
                if (textView != null) {
                    textView.setTextColor(((Number) this.unSelectedTextColor.get(i11)).intValue());
                }
                if (textView != null) {
                    ExtensionUtils.INSTANCE.setCustomFont(textView, getContext(), SFConstants.INTER_MEDIUM);
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomBottomNavigation(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CustomBottomNavigation(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomBottomNavigation(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.unSelectedTextColor = new ArrayList();
        this.selectedTabPosition = -1;
        this.secondaryIcons = new LinkedHashMap();
        this.posVsViewMap = new LinkedHashMap();
        this.sharedHomeVM = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.widget.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CustomBottomNavigation.yxejkub(context);
            }
        });
    }
}
