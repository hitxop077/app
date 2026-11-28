package Ei;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.paytm.phoenix.util.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006\""}, d2 = {"LEi/H8UuVVi;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getTheme", "()I", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "", "njNibPNp", "Ljava/lang/String;", "tncUrl", "vo5p9AUA", "appName", "gmzPK", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H8UuVVi extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String tncUrl = "";

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String appName = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends WebViewClient {
        public final /* synthetic */ RelativeLayout eszJ2B0a;

        public AAnYcst(RelativeLayout relativeLayout) {
            this.eszJ2B0a = relativeLayout;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            this.eszJ2B0a.setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int i10, String description, String failingUrl) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
            this.eszJ2B0a.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: Ei.H8UuVVi$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final H8UuVVi eszJ2B0a(String tncUrl, String appName) {
            Intrinsics.checkNotNullParameter(tncUrl, "tncUrl");
            Intrinsics.checkNotNullParameter(appName, "appName");
            H8UuVVi h8UuVVi = new H8UuVVi();
            Bundle bundle = new Bundle();
            bundle.putString("tnc_url", tncUrl);
            bundle.putString("app_name", appName);
            h8UuVVi.setArguments(bundle);
            return h8UuVVi;
        }

        public Companion() {
        }
    }

    public static final void wPmIc(H8UuVVi h8UuVVi, View view) {
        h8UuVVi.dismiss();
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return R.style.AppBottomSheetDialogTheme;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("tnc_url");
            if (string == null) {
                string = "";
            }
            this.tncUrl = string;
            String string2 = arguments.getString("app_name");
            this.appName = string2 != null ? string2 : "";
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        QChIE25g.eszJ2B0a.uYRSwDm(bottomSheetDialog);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_terms_conditions, container, false);
        WebView webView = (WebView) viewInflate.findViewById(R.id.webview);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.rlLottieLoader);
        webView.getSettings().setJavaScriptEnabled(true);
        relativeLayout.setVisibility(0);
        webView.loadUrl(this.tncUrl);
        ((ImageView) viewInflate.findViewById(R.id.ivCross)).setOnClickListener(new View.OnClickListener() { // from class: Ei.XR9Xco
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                H8UuVVi.wPmIc(this.njNibPNp, view);
            }
        });
        webView.setWebViewClient(new AAnYcst(relativeLayout));
        ((TextView) viewInflate.findViewById(R.id.tvAppName)).setText(getResources().getString(R.string.jr_h5_TermsAndConditions));
        return viewInflate;
    }
}
