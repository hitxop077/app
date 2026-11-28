package net.one97.paytm.nativesdk.common.theme;

import android.content.Context;
import android.graphics.Outline;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u001a\u0010\u000e\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000bH\u0007J \u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000bH\u0007J\u001a\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\tH\u0002J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/nativesdk/common/theme/PgItineraryWebViewTheme;", "", "<init>", "()V", "apply", "", "webView", "Landroid/webkit/WebView;", "container", "Landroid/view/View;", "parentSheetColor", "", "context", "Landroid/content/Context;", "applyContentHeight", "maxHeightPx", "resolveBannerHeightPx", "contentHeight", "scale", "", "disableForcedDarkening", "clipToRoundedRect", SFConstants.VIEW, "webViewScale", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PgItineraryWebViewTheme {
    public static final int $stable = 0;
    public static final PgItineraryWebViewTheme INSTANCE = new PgItineraryWebViewTheme();

    private PgItineraryWebViewTheme() {
    }

    @JvmStatic
    public static final void apply(WebView webView) {
        apply$default(webView, null, 2, null);
    }

    public static /* synthetic */ void apply$default(WebView webView, View view, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            view = null;
        }
        apply(webView, view);
    }

    @JvmStatic
    public static final void applyContentHeight(WebView webView, int maxHeightPx) {
        ViewGroup.LayoutParams layoutParams;
        if (webView == null || maxHeightPx <= 0 || (layoutParams = webView.getLayoutParams()) == null) {
            return;
        }
        int iResolveBannerHeightPx = resolveBannerHeightPx(webView.getContentHeight(), INSTANCE.webViewScale(webView), maxHeightPx);
        if (iResolveBannerHeightPx > 0) {
            maxHeightPx = iResolveBannerHeightPx;
        }
        layoutParams.height = maxHeightPx;
        webView.setLayoutParams(layoutParams);
        webView.invalidateOutline();
    }

    private final void clipToRoundedRect(View view) {
        final float dimension = view.getResources().getDimension(R.dimen.dimen_8dp);
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: net.one97.paytm.nativesdk.common.theme.PgItineraryWebViewTheme.clipToRoundedRect.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View target, Outline outline) {
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, target.getWidth(), target.getHeight(), dimension);
            }
        });
        view.setClipToOutline(true);
    }

    private final void disableForcedDarkening(WebView webView, View container) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            webView.setForceDarkAllowed(false);
            if (container != null) {
                container.setForceDarkAllowed(false);
            }
            webView.getSettings().setForceDark(0);
        }
        if (i10 >= 33) {
            webView.getSettings().setAlgorithmicDarkeningAllowed(false);
        }
    }

    @JvmStatic
    public static final int parentSheetColor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SafeColors.color(SdkThemeUtils.wrapWithTheme(context), Kc.AAnYcst.surface4, R.color.pg_surface_4);
    }

    @JvmStatic
    public static final int resolveBannerHeightPx(int contentHeight, float scale, int maxHeightPx) {
        int i10;
        if (contentHeight <= 0 || maxHeightPx <= 0 || scale <= 0.0f || (i10 = (int) (contentHeight * scale)) <= 0) {
            return 0;
        }
        return RangesKt.coerceAtMost(i10, maxHeightPx);
    }

    private final float webViewScale(WebView webView) {
        try {
            float scale = webView.getScale();
            if (scale > 0.0f) {
                return scale;
            }
            return 1.0f;
        } catch (Exception unused) {
        }
    }

    @JvmStatic
    public static final void apply(WebView webView, View container) {
        if (webView == null) {
            return;
        }
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setOverScrollMode(2);
        webView.setBackgroundColor(0);
        PgItineraryWebViewTheme pgItineraryWebViewTheme = INSTANCE;
        pgItineraryWebViewTheme.clipToRoundedRect(webView);
        if (container != null) {
            container.setBackgroundColor(0);
        }
        if (container != null) {
            container.setClipToOutline(false);
        }
        pgItineraryWebViewTheme.disableForcedDarkening(webView, container);
    }
}
