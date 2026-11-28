package net.one97.paytm.nativesdk.linkPayments.view;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.instruments.InstrumentActivityViewModel;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\fR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Lnet/one97/paytm/nativesdk/linkPayments/view/LinkBasedPaymentWarningBottomSheet;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/webkit/WebSettings;", "settings", "", "applyLinkWarningWebViewFileAccessLocks", "(Landroid/webkit/WebSettings;)V", "Landroid/view/View;", "mRoot", "init", "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/view/View;", "getMRoot", "()Landroid/view/View;", "setMRoot", "", "warningMessage", "Ljava/lang/String;", "getWarningMessage", "()Ljava/lang/String;", "setWarningMessage", "(Ljava/lang/String;)V", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LinkBasedPaymentWarningBottomSheet extends p562sd.W7Cnq5 {
    private View mRoot;
    private String warningMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0007¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/linkPayments/view/LinkBasedPaymentWarningBottomSheet$Companion;", "", "<init>", "()V", "newInstance", "Lnet/one97/paytm/nativesdk/linkPayments/view/LinkBasedPaymentWarningBottomSheet;", "param1", "", "param2", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final LinkBasedPaymentWarningBottomSheet newInstance(String param1, String param2) {
            Intrinsics.checkNotNullParameter(param1, "param1");
            Intrinsics.checkNotNullParameter(param2, "param2");
            LinkBasedPaymentWarningBottomSheet linkBasedPaymentWarningBottomSheet = new LinkBasedPaymentWarningBottomSheet();
            Bundle bundle = new Bundle();
            bundle.putString("warning_msg", param1);
            linkBasedPaymentWarningBottomSheet.setArguments(bundle);
            return linkBasedPaymentWarningBottomSheet;
        }

        private Companion() {
        }
    }

    private final void applyLinkWarningWebViewFileAccessLocks(WebSettings settings) {
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        if (Build.VERSION.SDK_INT < 30) {
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.webkit.WebView, java.lang.Object] */
    private final void init(View mRoot) {
        Bundle arguments;
        if (getArguments() == null || (arguments = getArguments()) == null || !arguments.containsKey("warning_msg")) {
            RelativeLayout relativeLayout = mRoot != null ? (RelativeLayout) mRoot.findViewById(R.id.webview_container) : null;
            Intrinsics.checkNotNull(relativeLayout, "null cannot be cast to non-null type android.widget.RelativeLayout");
            relativeLayout.setVisibility(8);
            RelativeLayout relativeLayout2 = mRoot != null ? (RelativeLayout) mRoot.findViewById(R.id.cl_root_view) : null;
            Intrinsics.checkNotNull(relativeLayout2, "null cannot be cast to non-null type android.widget.RelativeLayout");
            relativeLayout2.setVisibility(0);
            View view = mRoot != null ? (ImageView) mRoot.findViewById(R.id.img_cancel) : null;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.ImageView");
            view.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.linkPayments.view.W7Cnq5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LinkBasedPaymentWarningBottomSheet.init$lambda$1(this.njNibPNp, view2);
                }
            });
            return;
        }
        RelativeLayout relativeLayout3 = mRoot != null ? (RelativeLayout) mRoot.findViewById(R.id.cl_root_view) : null;
        Intrinsics.checkNotNull(relativeLayout3, "null cannot be cast to non-null type android.widget.RelativeLayout");
        relativeLayout3.setVisibility(8);
        RelativeLayout relativeLayout4 = mRoot != null ? (RelativeLayout) mRoot.findViewById(R.id.webview_container) : null;
        Intrinsics.checkNotNull(relativeLayout4, "null cannot be cast to non-null type android.widget.RelativeLayout");
        relativeLayout4.setVisibility(0);
        Bundle arguments2 = getArguments();
        Intrinsics.checkNotNull(arguments2);
        this.warningMessage = arguments2.getString("warning_msg", "");
        ?? r10 = mRoot != null ? (WebView) mRoot.findViewById(R.id.wv_termsNCondition) : null;
        Intrinsics.checkNotNull(r10, "null cannot be cast to non-null type android.webkit.WebView");
        String str = this.warningMessage;
        Intrinsics.checkNotNull(str);
        r10.loadDataWithBaseURL(null, str, SFConstants.MIME_TYPE_HTML, Constants.PROTOCOL_CHARSET, null);
        r10.getSettings().setJavaScriptEnabled(true);
        WebSettings settings = r10.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        applyLinkWarningWebViewFileAccessLocks(settings);
        r10.setWebViewClient(new WebViewClient() { // from class: net.one97.paytm.nativesdk.linkPayments.view.LinkBasedPaymentWarningBottomSheet.init.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view2, String url) {
                PaytmSDK.getCallbackListener().openScreenViaDeeplink(LinkBasedPaymentWarningBottomSheet.this.getContext(), GTMLoader.getString("linkBasedWarningRedirectionURL"));
                return true;
            }
        });
        View viewFindViewById = mRoot.findViewById(R.id.ll_proceed);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.linkPayments.view.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$1(LinkBasedPaymentWarningBottomSheet linkBasedPaymentWarningBottomSheet, View view) {
        InstrumentActivityViewModel.INSTANCE.getInstance().updateButtonState();
        linkBasedPaymentWarningBottomSheet.dismiss();
    }

    @JvmStatic
    public static final LinkBasedPaymentWarningBottomSheet newInstance(String str, String str2) {
        return INSTANCE.newInstance(str, str2);
    }

    public final View getMRoot() {
        return this.mRoot;
    }

    public final String getWarningMessage() {
        return this.warningMessage;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_link_based_payment_warning_bottom_sheet, container, false);
        init(viewInflate);
        return viewInflate;
    }

    public final void setMRoot(View view) {
        this.mRoot = view;
    }

    public final void setWarningMessage(String str) {
        this.warningMessage = str;
    }
}
