package net.one97.storefront.utils;

import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5BroadcastPlugin;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.SFYouTubeVideoWidgetViewHolder;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J\u001a\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bH\u0007J\b\u0010\u0018\u001a\u00020\u0012H\u0007J\b\u0010\u0019\u001a\u00020\u0012H\u0007J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bH\u0007J\u0018\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J\b\u0010\u001e\u001a\u00020\u0012H\u0007J\b\u0010\u001f\u001a\u00020\u0012H\u0007J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\"H\u0007R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lnet/one97/storefront/utils/SFYouTubeJSInterface;", "", "webView", "Landroid/webkit/WebView;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "callback", "Lnet/one97/storefront/utils/SFYouTubeJSInterfaceCallback;", "<init>", "(Landroid/webkit/WebView;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/utils/SFYouTubeJSInterfaceCallback;)V", RkpDetection.RKP_TAG, "", "isLoaded", "", "getItem", "Lnet/one97/storefront/modal/sfcommon/Item;", "getView", "resetLoaded", "", "sanitizeVideoId", "videoId", "onYouTubeEvent", "eventType", H5BroadcastPlugin.KEY_EVENT_DATA, "pauseVideo", "playVideo", "cueById", "cueByIdWithStartTime", "startSeconds", "", "resetVideoToBeginning", "showPlayButton", "getCurrentVideoTime", "runnable", "Ljava/lang/Runnable;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFYouTubeJSInterface {
    public static final int $stable = 8;
    private final String TAG;
    private final SFYouTubeJSInterfaceCallback callback;
    private boolean isLoaded;
    private final View view;
    private final WebView webView;

    public SFYouTubeJSInterface(WebView webView, View view, SFYouTubeJSInterfaceCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.webView = webView;
        this.view = view;
        this.callback = callback;
        this.TAG = "YouTubeJSInterface";
        this.isLoaded = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cueById$lambda$2(SFYouTubeJSInterface sFYouTubeJSInterface, String str) {
        WebView webView = sFYouTubeJSInterface.webView;
        if (webView != null) {
            webView.evaluateJavascript("javascript:cueById('" + str + "')", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cueByIdWithStartTime$lambda$3(SFYouTubeJSInterface sFYouTubeJSInterface, String str, int i10) {
        WebView webView = sFYouTubeJSInterface.webView;
        if (webView != null) {
            webView.evaluateJavascript("javascript:cueByIdWithStartTime('" + str + "','" + i10 + "')", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrentVideoTime$lambda$8(final SFYouTubeJSInterface sFYouTubeJSInterface, final Runnable runnable) {
        sFYouTubeJSInterface.webView.evaluateJavascript("javascript:getCurrentVideoTime()", new ValueCallback() { // from class: net.one97.storefront.utils.Ctz0A
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                SFYouTubeJSInterface.getCurrentVideoTime$lambda$8$lambda$7(this.eszJ2B0a, runnable, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrentVideoTime$lambda$8$lambda$7(final SFYouTubeJSInterface sFYouTubeJSInterface, final Runnable runnable, String str) {
        String str2 = sFYouTubeJSInterface.TAG;
        sFYouTubeJSInterface.callback.onYouTubeEvent(SFYouTubeVideoWidgetViewHolder.VIDEO_CURRENT_TIME, str.toString());
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.storefront.utils.AjKBk
            @Override // java.lang.Runnable
            public final void run() {
                SFYouTubeJSInterface.getCurrentVideoTime$lambda$8$lambda$7$lambda$6(this.njNibPNp, runnable);
            }
        }, 10L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrentVideoTime$lambda$8$lambda$7$lambda$6(SFYouTubeJSInterface sFYouTubeJSInterface, Runnable runnable) {
        String str = sFYouTubeJSInterface.TAG;
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pauseVideo$lambda$0(SFYouTubeJSInterface sFYouTubeJSInterface) {
        WebView webView = sFYouTubeJSInterface.webView;
        if (webView != null) {
            webView.evaluateJavascript("javascript:pauseVideo()", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playVideo$lambda$1(SFYouTubeJSInterface sFYouTubeJSInterface) {
        WebView webView = sFYouTubeJSInterface.webView;
        if (webView != null) {
            webView.evaluateJavascript("javascript:playVideo()", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resetVideoToBeginning$lambda$4(SFYouTubeJSInterface sFYouTubeJSInterface) {
        WebView webView = sFYouTubeJSInterface.webView;
        if (webView != null) {
            webView.evaluateJavascript("javascript:resetVideoToBeginning()", null);
        }
    }

    private final String sanitizeVideoId(String videoId) {
        return new Regex("[^a-zA-Z0-9_-]").replace(videoId, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPlayButton$lambda$5(SFYouTubeJSInterface sFYouTubeJSInterface) {
        WebView webView = sFYouTubeJSInterface.webView;
        if (webView != null) {
            webView.evaluateJavascript("javascript:showPlayButton()", null);
        }
    }

    @JavascriptInterface
    public final void cueById(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        final String strSanitizeVideoId = sanitizeVideoId(videoId);
        WebView webView = this.webView;
        if (webView != null) {
            webView.post(new Runnable() { // from class: net.one97.storefront.utils.OhhnIqrf
                @Override // java.lang.Runnable
                public final void run() {
                    SFYouTubeJSInterface.cueById$lambda$2(this.njNibPNp, strSanitizeVideoId);
                }
            });
        }
    }

    @JavascriptInterface
    public final void cueByIdWithStartTime(String videoId, int startSeconds) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        final String strSanitizeVideoId = sanitizeVideoId(videoId);
        final int iCoerceAtLeast = RangesKt.coerceAtLeast(startSeconds, 0);
        WebView webView = this.webView;
        if (webView != null) {
            webView.post(new Runnable() { // from class: net.one97.storefront.utils.Wg91SLQ
                @Override // java.lang.Runnable
                public final void run() {
                    SFYouTubeJSInterface.cueByIdWithStartTime$lambda$3(this.njNibPNp, strSanitizeVideoId, iCoerceAtLeast);
                }
            });
        }
    }

    @JavascriptInterface
    public final void getCurrentVideoTime(final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        WebView webView = this.webView;
        if (webView != null) {
            webView.post(new Runnable() { // from class: net.one97.storefront.utils.ZIAa4n
                @Override // java.lang.Runnable
                public final void run() {
                    SFYouTubeJSInterface.getCurrentVideoTime$lambda$8(this.njNibPNp, runnable);
                }
            });
        }
    }

    public final Item getItem() {
        List<Item> items;
        View view = this.view;
        if (view == null || (items = view.getItems()) == null) {
            return null;
        }
        return items.get(0);
    }

    public final View getView() {
        return this.view;
    }

    /* JADX INFO: renamed from: isLoaded, reason: from getter */
    public final boolean getIsLoaded() {
        return this.isLoaded;
    }

    @JavascriptInterface
    public final void onYouTubeEvent(String eventType, String eventData) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.callback.onYouTubeEvent(eventType, eventData);
    }

    @JavascriptInterface
    public final void pauseVideo() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.post(new Runnable() { // from class: net.one97.storefront.utils.HUwff
                @Override // java.lang.Runnable
                public final void run() {
                    SFYouTubeJSInterface.pauseVideo$lambda$0(this.njNibPNp);
                }
            });
        }
    }

    @JavascriptInterface
    public final void playVideo() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.post(new Runnable() { // from class: net.one97.storefront.utils.LzHtV
                @Override // java.lang.Runnable
                public final void run() {
                    SFYouTubeJSInterface.playVideo$lambda$1(this.njNibPNp);
                }
            });
        }
    }

    public final void resetLoaded() {
        this.isLoaded = false;
    }

    @JavascriptInterface
    public final void resetVideoToBeginning() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.post(new Runnable() { // from class: net.one97.storefront.utils.FjjWA4N
                @Override // java.lang.Runnable
                public final void run() {
                    SFYouTubeJSInterface.resetVideoToBeginning$lambda$4(this.njNibPNp);
                }
            });
        }
    }

    @JavascriptInterface
    public final void showPlayButton() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.post(new Runnable() { // from class: net.one97.storefront.utils.MCUSO
                @Override // java.lang.Runnable
                public final void run() {
                    SFYouTubeJSInterface.showPlayButton$lambda$5(this.njNibPNp);
                }
            });
        }
    }
}
