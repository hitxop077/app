package net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.UvR31Td;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.databinding.BsH5UserDetailBinding;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiItemWiseDetailsModel;
import net.one97.paytm.nativesdk.emiSubvention.views.EmiItemWiseSubventionDetailsFragment;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u001f\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J&\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 ¨\u0006#"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/view/H5BottomSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "onCloseListener", "Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/view/H5BottomSheet$OnCloseListener;", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/view/H5BottomSheet$OnCloseListener;)V", "disallowedWebViewSchemes", "", "", "binding", "Lnet/one97/paytm/nativesdk/databinding/BsH5UserDetailBinding;", "getLayoutId", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initView", "", "applyH5WebViewFileAccessLocks", "settings", "Landroid/webkit/WebSettings;", "isAllowedH5WebViewUrl", "", "urlString", "setValues", "webViewClient", "net/one97/paytm/nativesdk/instruments/paytmPaymentsBank/view/H5BottomSheet$webViewClient$1", "Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/view/H5BottomSheet$webViewClient$1;", "OnCloseListener", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H5BottomSheet extends BaseBottomSheetDialogFragment {
    private static final String KEY_EFFECTIVE_PRICE = "effectivePrice";
    private static final String KEY_ITEMS_LIST = "itemsList";
    private static final String KEY_SHOW_ITEMS_LIST = "showItemsDetailsList";
    private static final String KEY_TOTAL_PAYABLE_AMOUNT = "totalPayableAmount";
    private BsH5UserDetailBinding binding;
    private final Set<String> disallowedWebViewSchemes;
    private final OnCloseListener onCloseListener;
    private final H5BottomSheet$webViewClient$1 webViewClient;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u000f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/view/H5BottomSheet$Companion;", "", "<init>", "()V", "newInstanceForItemsDetailsList", "Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/view/H5BottomSheet;", H5BottomSheet.KEY_ITEMS_LIST, "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiItemWiseDetailsModel;", "Lkotlin/collections/ArrayList;", H5BottomSheet.KEY_TOTAL_PAYABLE_AMOUNT, "", "effectivePrice", "closeListener", "Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/view/H5BottomSheet$OnCloseListener;", "KEY_ITEMS_LIST", "KEY_TOTAL_PAYABLE_AMOUNT", "KEY_EFFECTIVE_PRICE", "KEY_SHOW_ITEMS_LIST", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ H5BottomSheet newInstanceForItemsDetailsList$default(Companion companion, ArrayList arrayList, String str, String str2, OnCloseListener onCloseListener, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            return companion.newInstanceForItemsDetailsList(arrayList, str, str2, onCloseListener);
        }

        public final H5BottomSheet newInstanceForItemsDetailsList(ArrayList<EmiItemWiseDetailsModel> itemsList, String totalPayableAmount, String effectivePrice, OnCloseListener closeListener) {
            Intrinsics.checkNotNullParameter(itemsList, "itemsList");
            Intrinsics.checkNotNullParameter(totalPayableAmount, "totalPayableAmount");
            Intrinsics.checkNotNullParameter(closeListener, "closeListener");
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(H5BottomSheet.KEY_ITEMS_LIST, itemsList);
            bundle.putString(H5BottomSheet.KEY_TOTAL_PAYABLE_AMOUNT, totalPayableAmount);
            bundle.putString("effectivePrice", effectivePrice);
            bundle.putBoolean(H5BottomSheet.KEY_SHOW_ITEMS_LIST, true);
            H5BottomSheet h5BottomSheet = new H5BottomSheet(closeListener);
            h5BottomSheet.setArguments(bundle);
            return h5BottomSheet;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/view/H5BottomSheet$OnCloseListener;", "", "onClosed", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnCloseListener {
        void onClosed();
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.H5BottomSheet$webViewClient$1] */
    public H5BottomSheet(OnCloseListener onCloseListener) {
        Intrinsics.checkNotNullParameter(onCloseListener, "onCloseListener");
        this.onCloseListener = onCloseListener;
        this.disallowedWebViewSchemes = SetsKt.setOf((Object[]) new String[]{"file", "content", "javascript", "jar", "vbscript"});
        this.webViewClient = new WebViewClient() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.H5BottomSheet$webViewClient$1
            private long loadingStartTime;

            public final long getLoadingStartTime() {
                return this.loadingStartTime;
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) throws InterruptedException {
                super.onPageFinished(view, url);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.loadingStartTime;
                if (jCurrentTimeMillis < 500) {
                    Thread.sleep(((long) 500) - jCurrentTimeMillis);
                }
                BsH5UserDetailBinding bsH5UserDetailBinding = this.this$0.binding;
                BsH5UserDetailBinding bsH5UserDetailBinding2 = null;
                if (bsH5UserDetailBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsH5UserDetailBinding = null;
                }
                ProgressBar progressBar = bsH5UserDetailBinding.webviewLoadIndicator;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                BsH5UserDetailBinding bsH5UserDetailBinding3 = this.this$0.binding;
                if (bsH5UserDetailBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    bsH5UserDetailBinding2 = bsH5UserDetailBinding3;
                }
                WebView webView = bsH5UserDetailBinding2.h5WebView;
                if (webView != null) {
                    webView.setVisibility(0);
                    webView.requestFocus(130);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                this.loadingStartTime = System.currentTimeMillis();
            }

            public final void setLoadingStartTime(long j10) {
                this.loadingStartTime = j10;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri url;
                return !this.this$0.isAllowedH5WebViewUrl((request == null || (url = request.getUrl()) == null) ? null : url.toString());
            }
        };
    }

    private final void applyH5WebViewFileAccessLocks(WebSettings settings) {
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        if (Build.VERSION.SDK_INT < 30) {
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(H5BottomSheet h5BottomSheet, View view) {
        h5BottomSheet.onCloseListener.onClosed();
        h5BottomSheet.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAllowedH5WebViewUrl(String urlString) {
        Uri uri;
        String scheme;
        String host;
        if (urlString != null && !StringsKt.isBlank(urlString) && (scheme = (uri = Uri.parse(StringsKt.trim((CharSequence) urlString).toString())).getScheme()) != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = scheme.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null || this.disallowedWebViewSchemes.contains(lowerCase)) {
                return false;
            }
            if (Intrinsics.areEqual(lowerCase, "about") && StringsKt.equals("blank", uri.getSchemeSpecificPart(), true)) {
                return true;
            }
            if ((Intrinsics.areEqual(lowerCase, "https") || Intrinsics.areEqual(lowerCase, "http")) && (host = uri.getHost()) != null) {
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase2 = host.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (lowerCase2 != null && lowerCase2.length() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void setValues() {
        String string;
        String string2;
        String str = "";
        BsH5UserDetailBinding bsH5UserDetailBinding = null;
        if (getArguments() != null && requireArguments().containsKey(KEY_SHOW_ITEMS_LIST) && requireArguments().getBoolean(KEY_SHOW_ITEMS_LIST)) {
            BsH5UserDetailBinding bsH5UserDetailBinding2 = this.binding;
            if (bsH5UserDetailBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bsH5UserDetailBinding2 = null;
            }
            TextView textView = bsH5UserDetailBinding2.tvH5BottomSheetTitle;
            Context context = getContext();
            if (context == null || (string2 = context.getString(R.string.pg_item_wise_offer_details)) == null) {
                string2 = "";
            }
            textView.setText(string2);
            BsH5UserDetailBinding bsH5UserDetailBinding3 = this.binding;
            if (bsH5UserDetailBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bsH5UserDetailBinding3 = null;
            }
            WebView h5WebView = bsH5UserDetailBinding3.h5WebView;
            Intrinsics.checkNotNullExpressionValue(h5WebView, "h5WebView");
            ExtensionsKt.gone(h5WebView);
            BsH5UserDetailBinding bsH5UserDetailBinding4 = this.binding;
            if (bsH5UserDetailBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bsH5UserDetailBinding4 = null;
            }
            ProgressBar webviewLoadIndicator = bsH5UserDetailBinding4.webviewLoadIndicator;
            Intrinsics.checkNotNullExpressionValue(webviewLoadIndicator, "webviewLoadIndicator");
            ExtensionsKt.gone(webviewLoadIndicator);
            BsH5UserDetailBinding bsH5UserDetailBinding5 = this.binding;
            if (bsH5UserDetailBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                bsH5UserDetailBinding = bsH5UserDetailBinding5;
            }
            FrameLayout itemsListContainer = bsH5UserDetailBinding.itemsListContainer;
            Intrinsics.checkNotNullExpressionValue(itemsListContainer, "itemsListContainer");
            ExtensionsKt.visible(itemsListContainer);
            Bundle bundleRequireArguments = requireArguments();
            Intrinsics.checkNotNullExpressionValue(bundleRequireArguments, "requireArguments(...)");
            ArrayList<EmiItemWiseDetailsModel> parcelableArrayList = Build.VERSION.SDK_INT >= 33 ? bundleRequireArguments.getParcelableArrayList(KEY_ITEMS_LIST, EmiItemWiseDetailsModel.class) : bundleRequireArguments.getParcelableArrayList(KEY_ITEMS_LIST);
            String string3 = requireArguments().getString(KEY_TOTAL_PAYABLE_AMOUNT, "");
            String string4 = requireArguments().getString("effectivePrice", "");
            if (ExtensionsKt.isNotNullNotEmpty(parcelableArrayList)) {
                EmiItemWiseSubventionDetailsFragment.Companion companion = EmiItemWiseSubventionDetailsFragment.INSTANCE;
                Intrinsics.checkNotNull(parcelableArrayList);
                Intrinsics.checkNotNull(string3);
                Intrinsics.checkNotNull(string4);
                EmiItemWiseSubventionDetailsFragment emiItemWiseSubventionDetailsFragmentNewInstance = companion.newInstance(parcelableArrayList, string3, string4);
                UvR31Td uvR31TdRtsRj = getChildFragmentManager().rtsRj();
                Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
                uvR31TdRtsRj.oyaOvpOs(R.id.itemsListContainer, emiItemWiseSubventionDetailsFragmentNewInstance);
                uvR31TdRtsRj.qLLw0g();
                return;
            }
            return;
        }
        BsH5UserDetailBinding bsH5UserDetailBinding6 = this.binding;
        if (bsH5UserDetailBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsH5UserDetailBinding6 = null;
        }
        TextView textView2 = bsH5UserDetailBinding6.tvH5BottomSheetTitle;
        Context context2 = getContext();
        if (context2 != null && (string = context2.getString(R.string.pg_terms_n_conditions_text)) != null) {
            str = string;
        }
        textView2.setText(str);
        BsH5UserDetailBinding bsH5UserDetailBinding7 = this.binding;
        if (bsH5UserDetailBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsH5UserDetailBinding7 = null;
        }
        WebView h5WebView2 = bsH5UserDetailBinding7.h5WebView;
        Intrinsics.checkNotNullExpressionValue(h5WebView2, "h5WebView");
        ExtensionsKt.visible(h5WebView2);
        BsH5UserDetailBinding bsH5UserDetailBinding8 = this.binding;
        if (bsH5UserDetailBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsH5UserDetailBinding8 = null;
        }
        FrameLayout itemsListContainer2 = bsH5UserDetailBinding8.itemsListContainer;
        Intrinsics.checkNotNullExpressionValue(itemsListContainer2, "itemsListContainer");
        ExtensionsKt.gone(itemsListContainer2);
        BsH5UserDetailBinding bsH5UserDetailBinding9 = this.binding;
        if (bsH5UserDetailBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsH5UserDetailBinding9 = null;
        }
        bsH5UserDetailBinding9.h5WebView.setWebViewClient(this.webViewClient);
        BsH5UserDetailBinding bsH5UserDetailBinding10 = this.binding;
        if (bsH5UserDetailBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsH5UserDetailBinding10 = null;
        }
        WebSettings settings = bsH5UserDetailBinding10.h5WebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        BsH5UserDetailBinding bsH5UserDetailBinding11 = this.binding;
        if (bsH5UserDetailBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsH5UserDetailBinding11 = null;
        }
        WebSettings settings2 = bsH5UserDetailBinding11.h5WebView.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings2, "getSettings(...)");
        applyH5WebViewFileAccessLocks(settings2);
        BsH5UserDetailBinding bsH5UserDetailBinding12 = this.binding;
        if (bsH5UserDetailBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsH5UserDetailBinding12 = null;
        }
        bsH5UserDetailBinding12.h5WebView.setHorizontalScrollBarEnabled(false);
        BsH5UserDetailBinding bsH5UserDetailBinding13 = this.binding;
        if (bsH5UserDetailBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsH5UserDetailBinding13 = null;
        }
        bsH5UserDetailBinding13.h5WebView.getSettings().setMixedContentMode(0);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Boolean boolValueOf = arguments != null ? Boolean.valueOf(arguments.containsKey(SDKConstants.WEB_VIEW_URL)) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                Bundle arguments2 = getArguments();
                String string5 = arguments2 != null ? arguments2.getString(SDKConstants.WEB_VIEW_URL) : null;
                if (string5 == null || !isAllowedH5WebViewUrl(string5)) {
                    return;
                }
                BsH5UserDetailBinding bsH5UserDetailBinding14 = this.binding;
                if (bsH5UserDetailBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    bsH5UserDetailBinding = bsH5UserDetailBinding14;
                }
                bsH5UserDetailBinding.h5WebView.loadUrl(string5);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.bs_h5_user_detail;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        final BottomSheetBehavior<FrameLayout> behavior;
        Object parent = getMView().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ViewGroup.LayoutParams layoutParams = ((View) parent).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        setCancelable(false);
        ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
        Dialog dialog = getDialog();
        BsH5UserDetailBinding bsH5UserDetailBinding = null;
        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? (BottomSheetDialog) dialog : null;
        if (bottomSheetDialog != null && (behavior = bottomSheetDialog.getBehavior()) != null) {
            behavior.setFitToContents(true);
            behavior.setState(3);
            behavior.setHideable(behavior.isHideable());
            behavior.setBottomSheetCallback(new BottomSheetBehavior.W7Cnq5() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.H5BottomSheet$initView$1$1
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
                public void onSlide(View bottomSheet, float slideOffset) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    behavior.setState(3);
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
                public void onStateChanged(View bottomSheet, int newState) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (newState == 1) {
                        behavior.setState(3);
                    }
                }
            });
        }
        setValues();
        BsH5UserDetailBinding bsH5UserDetailBinding2 = this.binding;
        if (bsH5UserDetailBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            bsH5UserDetailBinding = bsH5UserDetailBinding2;
        }
        bsH5UserDetailBinding.cancelImg.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                H5BottomSheet.initView$lambda$1(this.njNibPNp, view);
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        BsH5UserDetailBinding bsH5UserDetailBindingInflate = BsH5UserDetailBinding.inflate(inflater);
        this.binding = bsH5UserDetailBindingInflate;
        if (bsH5UserDetailBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsH5UserDetailBindingInflate = null;
        }
        setMView(bsH5UserDetailBindingInflate.getRoot());
        return getMView();
    }
}
