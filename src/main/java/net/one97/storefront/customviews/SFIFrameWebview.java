package net.one97.storefront.customviews;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.ads.AdsSDK;
import net.one97.storefront.ads.utils.OmSessionUtil;
import net.one97.storefront.client.internal.SFIFrameWebViewInterface;
import net.one97.storefront.common.NetworkUtils;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.UrlUtils;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0007J\b\u0010$\u001a\u00020\"H\u0002J(\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0014J\b\u0010*\u001a\u00020\"H\u0002J\u000e\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u0011J\b\u0010-\u001a\u00020\"H\u0014J\b\u0010.\u001a\u00020\"H\u0014J\b\u0010/\u001a\u00020\"H\u0002J\b\u00100\u001a\u00020\"H\u0002J\u0016\u00101\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\r2\u0006\u00102\u001a\u00020\u0007J\u0018\u00103\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\r2\u0006\u00102\u001a\u00020\u0007H\u0002J\u0010\u00104\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\rH\u0002J\b\u00105\u001a\u00020\u000bH\u0002J\b\u00106\u001a\u00020\"H\u0002J\u0018\u00107\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\r2\u0006\u00102\u001a\u00020\u0007H\u0002J\b\u00108\u001a\u00020\"H\u0002J\b\u00109\u001a\u00020\"H\u0002J\u0006\u0010:\u001a\u00020\u000bJ\u0010\u0010;\u001a\u00020\"2\u0006\u0010<\u001a\u00020\u000bH\u0002J\b\u0010=\u001a\u00020\"H\u0002J\b\u0010>\u001a\u00020\"H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lnet/one97/storefront/customviews/SFIFrameWebview;", "Landroid/webkit/WebView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isFirstLoad", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "webViewState", "Landroid/os/Bundle;", "webViewClickListener", "Lnet/one97/storefront/client/internal/SFIFrameWebViewInterface;", RkpDetection.RKP_TAG, "", "cornerRadius", "", "hasErrorOccurred", "initialTouchX", "initialTouchY", "lastTouchX", "lastTouchY", "isScrollDirectionDetermined", "isVerticalScroll", "totalDeltaX", "totalDeltaY", "scrollInterceptionListener", "Landroid/view/View$OnTouchListener;", "setCornerRadius", "", "radiusDp", "applyCornerRadius", "onSizeChanged", "w", "h", "oldw", "oldh", "setupWebView", "setWebViewClickListener", "listener", "onAttachedToWindow", "onDetachedFromWindow", "saveState", "restoreState", "loadContent", "pos", "handleFirstTimeRendering", "handleSecondTimeRendering", "hasWebViewCache", "resetWebViewCache", "loadWebViewContent", "setupScrollInterception", "removeScrollInterception", "isScrollInterceptionActive", "intercept", "flag", "clearWebView", "destroy", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFIFrameWebview extends WebView {
    public static final int $stable = 8;
    private final String TAG;
    private float cornerRadius;
    private boolean hasErrorOccurred;
    private float initialTouchX;
    private float initialTouchY;
    private boolean isFirstLoad;
    private boolean isScrollDirectionDetermined;
    private boolean isVerticalScroll;
    private Item item;
    private float lastTouchX;
    private float lastTouchY;
    private View.OnTouchListener scrollInterceptionListener;
    private float totalDeltaX;
    private float totalDeltaY;
    private SFIFrameWebViewInterface webViewClickListener;
    private Bundle webViewState;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFIFrameWebview(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void applyCornerRadius() {
        if (this.cornerRadius > 0.0f) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: net.one97.storefront.customviews.SFIFrameWebview.applyCornerRadius.1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), SFIFrameWebview.this.cornerRadius);
                }
            });
            setClipToOutline(true);
        } else {
            setOutlineProvider(null);
            setClipToOutline(false);
        }
    }

    private final void clearWebView() {
        clearHistory();
        clearCache(true);
        clearFormData();
        this.webViewState = null;
        this.isFirstLoad = true;
        this.hasErrorOccurred = false;
        LogUtils.e("RecyclerWebView", "WebView cleared");
    }

    private final void handleFirstTimeRendering(Item item, int pos) {
        LogUtils.e(this.TAG, "First time rendering for item: " + item.getmId());
        if (NetworkUtils.isNetworkAvailable(getContext())) {
            loadWebViewContent(item, pos);
            return;
        }
        SFIFrameWebViewInterface sFIFrameWebViewInterface = this.webViewClickListener;
        SFIFrameWebViewInterface sFIFrameWebViewInterface2 = null;
        if (sFIFrameWebViewInterface == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewClickListener");
            sFIFrameWebViewInterface = null;
        }
        sFIFrameWebViewInterface.onWebViewReceivedError();
        SFIFrameWebViewInterface sFIFrameWebViewInterface3 = this.webViewClickListener;
        if (sFIFrameWebViewInterface3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewClickListener");
        } else {
            sFIFrameWebViewInterface2 = sFIFrameWebViewInterface3;
        }
        sFIFrameWebViewInterface2.onWebViewStateChanged(item, false);
    }

    private final void handleSecondTimeRendering(Item item) {
        LogUtils.e(this.TAG, "Second time rendering for item: " + item.getmId());
        if (hasWebViewCache()) {
            return;
        }
        SFIFrameWebViewInterface sFIFrameWebViewInterface = this.webViewClickListener;
        if (sFIFrameWebViewInterface == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewClickListener");
            sFIFrameWebViewInterface = null;
        }
        sFIFrameWebViewInterface.onWebViewStateChanged(item, false);
    }

    private final boolean hasWebViewCache() {
        return (this.webViewState == null || this.isFirstLoad) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void intercept(boolean flag) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(flag);
        }
        if (flag) {
            SFIFrameWebViewInterface sFIFrameWebViewInterface = this.webViewClickListener;
            if (sFIFrameWebViewInterface == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webViewClickListener");
                sFIFrameWebViewInterface = null;
            }
            sFIFrameWebViewInterface.onWebViewTouchIntercepted();
        }
    }

    private final void loadWebViewContent(Item item, int pos) {
        String iframe = item.getIframe();
        if (iframe != null) {
            this.item = item;
            HashMap<Object, Object> stateMap = item.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(SFConstants.VIEW_POSITION, Integer.valueOf(pos));
            OmSessionUtil instanceSfOMHandler = AdsSDK.INSTANCE.getInstanceSfOMHandler();
            loadDataWithBaseURL(null, B1.AAnYcst.eszJ2B0a(instanceSfOMHandler != null ? instanceSfOMHandler.getJsData() : null, iframe), SFConstants.MIME_TYPE_HTML, "UTF-8", null);
        }
    }

    private final void removeScrollInterception() {
        if (this.scrollInterceptionListener != null) {
            setOnTouchListener(null);
            this.scrollInterceptionListener = null;
            this.isScrollDirectionDetermined = false;
            this.isVerticalScroll = false;
            this.totalDeltaX = 0.0f;
            this.totalDeltaY = 0.0f;
            intercept(false);
            LogUtils.d(this.TAG, "Scroll interception listener removed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetWebViewCache() {
        this.webViewState = null;
        this.isFirstLoad = false;
    }

    private final void restoreState() {
        Bundle bundle = this.webViewState;
        if (bundle != null) {
            restoreState(bundle);
            LogUtils.e(this.TAG, "State restored");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveState() {
        Bundle bundle = new Bundle();
        this.webViewState = bundle;
        Intrinsics.checkNotNull(bundle);
        saveState(bundle);
        LogUtils.e(this.TAG, "State saved");
    }

    private final void setupScrollInterception() {
        View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: net.one97.storefront.customviews.SFIFrameWebview.setupScrollInterception.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v10, MotionEvent event) {
                if (event != null) {
                    SFIFrameWebview sFIFrameWebview = SFIFrameWebview.this;
                    int action = event.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            if (action == 2) {
                                float x10 = event.getX() - sFIFrameWebview.lastTouchX;
                                float y10 = event.getY() - sFIFrameWebview.lastTouchY;
                                sFIFrameWebview.totalDeltaX += Math.abs(x10);
                                sFIFrameWebview.totalDeltaY += Math.abs(y10);
                                if (!sFIFrameWebview.isScrollDirectionDetermined) {
                                    float unused = sFIFrameWebview.totalDeltaY;
                                    float unused2 = sFIFrameWebview.totalDeltaX;
                                    if (sFIFrameWebview.totalDeltaY > sFIFrameWebview.totalDeltaX) {
                                        sFIFrameWebview.isVerticalScroll = true;
                                        sFIFrameWebview.isScrollDirectionDetermined = true;
                                        float unused3 = sFIFrameWebview.totalDeltaY;
                                        float unused4 = sFIFrameWebview.totalDeltaX;
                                    } else if (sFIFrameWebview.totalDeltaX > sFIFrameWebview.totalDeltaY) {
                                        sFIFrameWebview.isVerticalScroll = false;
                                        sFIFrameWebview.isScrollDirectionDetermined = true;
                                        float unused5 = sFIFrameWebview.totalDeltaX;
                                        float unused6 = sFIFrameWebview.totalDeltaY;
                                    }
                                }
                                if (sFIFrameWebview.isScrollDirectionDetermined) {
                                    if (sFIFrameWebview.isVerticalScroll) {
                                        sFIFrameWebview.intercept(true);
                                    } else {
                                        sFIFrameWebview.intercept(false);
                                    }
                                }
                                sFIFrameWebview.lastTouchX = event.getX();
                                sFIFrameWebview.lastTouchY = event.getY();
                                return false;
                            }
                            if (action != 3) {
                                return false;
                            }
                        }
                        sFIFrameWebview.intercept(false);
                        sFIFrameWebview.isScrollDirectionDetermined = false;
                        sFIFrameWebview.isVerticalScroll = false;
                        sFIFrameWebview.totalDeltaX = 0.0f;
                        sFIFrameWebview.totalDeltaY = 0.0f;
                        return false;
                    }
                    sFIFrameWebview.initialTouchX = event.getX();
                    sFIFrameWebview.initialTouchY = event.getY();
                    sFIFrameWebview.lastTouchX = event.getX();
                    sFIFrameWebview.lastTouchY = event.getY();
                    sFIFrameWebview.totalDeltaX = 0.0f;
                    sFIFrameWebview.totalDeltaY = 0.0f;
                    sFIFrameWebview.isScrollDirectionDetermined = false;
                    sFIFrameWebview.isVerticalScroll = false;
                }
                return false;
            }
        };
        this.scrollInterceptionListener = onTouchListener;
        setOnTouchListener(onTouchListener);
    }

    private final void setupWebView() {
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        setWebChromeClient(new WebChromeClient() { // from class: net.one97.storefront.customviews.SFIFrameWebview$setupWebView$1$1
        });
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setEnableSmoothTransition(false);
        settings.setCacheMode(1);
        settings.setLoadsImagesAutomatically(true);
        settings.setBlockNetworkImage(false);
        settings.setMixedContentMode(0);
        requestFocus(130);
        setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.storefront.customviews.VI3TfJlk
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SFIFrameWebview.setupWebView$lambda$1(view, motionEvent);
            }
        });
        setWebViewClient(new WebViewClient() { // from class: net.one97.storefront.customviews.SFIFrameWebview.setupWebView.3
            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                LogUtils.e(SFIFrameWebview.this.TAG, "onLoadResource: " + url);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                LogUtils.e(SFIFrameWebview.this.TAG, "onPageFinished: " + url + " || " + SFIFrameWebview.this.hasErrorOccurred);
                if (SFIFrameWebview.this.hasErrorOccurred) {
                    LogUtils.e(SFIFrameWebview.this.TAG, "onPageFinished called but error occurred, skipping success callbacks");
                    return;
                }
                SFIFrameWebViewInterface sFIFrameWebViewInterface = SFIFrameWebview.this.webViewClickListener;
                if (sFIFrameWebViewInterface == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webViewClickListener");
                    sFIFrameWebViewInterface = null;
                }
                sFIFrameWebViewInterface.onWebViewPageFinished();
                if (SFIFrameWebview.this.isFirstLoad) {
                    SFIFrameWebview.this.isFirstLoad = false;
                    SFIFrameWebview.this.saveState();
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                LogUtils.e(SFIFrameWebview.this.TAG, "onPageStarted: " + url);
                SFIFrameWebview.this.hasErrorOccurred = false;
                SFIFrameWebViewInterface sFIFrameWebViewInterface = SFIFrameWebview.this.webViewClickListener;
                SFIFrameWebViewInterface sFIFrameWebViewInterface2 = null;
                if (sFIFrameWebViewInterface == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webViewClickListener");
                    sFIFrameWebViewInterface = null;
                }
                sFIFrameWebViewInterface.onWebViewStateChanged(SFIFrameWebview.this.item, true);
                SFIFrameWebViewInterface sFIFrameWebViewInterface3 = SFIFrameWebview.this.webViewClickListener;
                if (sFIFrameWebViewInterface3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webViewClickListener");
                } else {
                    sFIFrameWebViewInterface2 = sFIFrameWebViewInterface3;
                }
                sFIFrameWebViewInterface2.onWebViewPageStarted();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                super.onReceivedError(view, request, error);
                String str = SFIFrameWebview.this.TAG;
                SFIFrameWebViewInterface sFIFrameWebViewInterface = null;
                CharSequence description = error != null ? error.getDescription() : null;
                Item item = SFIFrameWebview.this.item;
                LogUtils.e(str, "onReceivedError: " + ((Object) description) + " || " + (item != null ? item.getmId() : null) + " || mainFrame " + (request != null ? Boolean.valueOf(request.isForMainFrame()) : null));
                if (request == null || !request.isForMainFrame()) {
                    return;
                }
                SFIFrameWebview.this.hasErrorOccurred = true;
                SFIFrameWebViewInterface sFIFrameWebViewInterface2 = SFIFrameWebview.this.webViewClickListener;
                if (sFIFrameWebViewInterface2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webViewClickListener");
                    sFIFrameWebViewInterface2 = null;
                }
                sFIFrameWebViewInterface2.onWebViewReceivedError();
                SFIFrameWebViewInterface sFIFrameWebViewInterface3 = SFIFrameWebview.this.webViewClickListener;
                if (sFIFrameWebViewInterface3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webViewClickListener");
                } else {
                    sFIFrameWebViewInterface = sFIFrameWebViewInterface3;
                }
                sFIFrameWebViewInterface.onWebViewStateChanged(SFIFrameWebview.this.item, false);
                SFIFrameWebview.this.resetWebViewCache();
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri url;
                String string;
                ArrayList arrayList;
                HashMap<Object, Object> stateMap;
                HashMap<Object, Object> stateMap2;
                SFIFrameWebViewInterface sFIFrameWebViewInterface = null;
                LogUtils.e(SFIFrameWebview.this.TAG, "shouldOverrideUrlLoading: " + (request != null ? request.getUrl() : null));
                if (request != null && (url = request.getUrl()) != null && (string = url.toString()) != null) {
                    SFIFrameWebview sFIFrameWebview = SFIFrameWebview.this;
                    Item item = sFIFrameWebview.item;
                    Object obj = (item == null || (stateMap2 = item.getStateMap()) == null) ? null : stateMap2.get(SFConstants.NO_INTERCEPT_URLS);
                    List list = obj instanceof List ? (List) obj : null;
                    if (list != null) {
                        arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            if (obj2 instanceof String) {
                                arrayList.add(obj2);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (UrlUtils.shouldInterceptUrl(string, arrayList)) {
                        LogUtils.e(sFIFrameWebview.TAG, "shouldOverrideUrlLoading: Intercepting URL - " + string);
                        if (sFIFrameWebview.webViewClickListener == null) {
                            return true;
                        }
                        Item item2 = sFIFrameWebview.item;
                        Object orDefault = (item2 == null || (stateMap = item2.getStateMap()) == null) ? null : stateMap.getOrDefault(SFConstants.VIEW_POSITION, 0);
                        Integer num = orDefault instanceof Integer ? (Integer) orDefault : null;
                        int iIntValue = num != null ? num.intValue() : 0;
                        SFIFrameWebViewInterface sFIFrameWebViewInterface2 = sFIFrameWebview.webViewClickListener;
                        if (sFIFrameWebViewInterface2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("webViewClickListener");
                        } else {
                            sFIFrameWebViewInterface = sFIFrameWebViewInterface2;
                        }
                        sFIFrameWebViewInterface.onWebViewLinkClicked(sFIFrameWebview.item, iIntValue, string);
                        return true;
                    }
                    LogUtils.e(sFIFrameWebview.TAG, "shouldOverrideUrlLoading: Allowing URL to load - " + string);
                }
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupWebView$lambda$1(View view, MotionEvent motionEvent) {
        if (view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        super.destroy();
        clearWebView();
        LogUtils.e(this.TAG, "onDestroy");
    }

    public final boolean isScrollInterceptionActive() {
        return this.scrollInterceptionListener != null;
    }

    public final void loadContent(Item item, int pos) {
        Intrinsics.checkNotNullParameter(item, "item");
        SFUtils sFUtils = SFUtils.INSTANCE;
        SFJsonObject mdisplaymetadata = item.getMdisplaymetadata();
        if (sFUtils.parseObject(mdisplaymetadata != null ? mdisplaymetadata.getOrDefault(SFConstants.ENABLE_KEYBOARD, Boolean.FALSE) : null)) {
            LogUtils.d(this.TAG, "Keyboard enabled for item: " + item.getmId());
            setFocusable(true);
            setFocusableInTouchMode(true);
        } else {
            LogUtils.d(this.TAG, "Keyboard disabled for item: " + item.getmId());
            setFocusable(false);
            setFocusableInTouchMode(false);
        }
        SFJsonObject mdisplaymetadata2 = item.getMdisplaymetadata();
        if (sFUtils.parseObject(mdisplaymetadata2 != null ? mdisplaymetadata2.getOrDefault(SFConstants.ENABLE_VERTICAL_SCROLL_INTERCEPT, Boolean.FALSE) : null)) {
            setupScrollInterception();
        } else {
            removeScrollInterception();
        }
        Item item2 = this.item;
        if (item2 != null) {
            if (Intrinsics.areEqual(item2 != null ? item2.getmId() : null, item.getmId())) {
                Item item3 = this.item;
                if (Intrinsics.areEqual(item3 != null ? item3.getmId() : null, item.getmId())) {
                    LogUtils.e(this.TAG, "Content already loaded, restoring state");
                    handleSecondTimeRendering(item);
                    return;
                }
                return;
            }
        }
        handleFirstTimeRendering(item, pos);
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        LogUtils.e(this.TAG, "onAttachedToWindow called");
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        LogUtils.e(this.TAG, "onDetachedFromWindow called");
        super.onDetachedFromWindow();
    }

    @Override // android.webkit.WebView, android.view.View
    public void onSizeChanged(int w10, int h10, int oldw, int oldh) {
        super.onSizeChanged(w10, h10, oldw, oldh);
        if (this.cornerRadius > 0.0f) {
            applyCornerRadius();
        }
    }

    public final void setCornerRadius(int radiusDp) {
        this.cornerRadius = radiusDp;
        applyCornerRadius();
    }

    public final void setWebViewClickListener(SFIFrameWebViewInterface listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.webViewClickListener = listener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFIFrameWebview(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SFIFrameWebview(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFIFrameWebview(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isFirstLoad = true;
        this.TAG = "SFIFrameWebview";
        LogUtils.e("SFIFrameWebview", "init");
        setupWebView();
    }
}
