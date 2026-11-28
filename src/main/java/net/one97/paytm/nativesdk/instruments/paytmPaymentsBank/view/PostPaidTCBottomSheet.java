package net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.databinding.W7Cnq5;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.model.TermsAndConditionModel;
import net.one97.paytm.nativesdk.common.view.fragment.CustomBottomSheetDialogFragment;
import net.one97.paytm.nativesdk.databinding.LayoutPostpaidTermsBinding;
import net.one97.paytm.nativesdk.network.GenericApiContinuationHandlingCallback;
import net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack;
import net.one97.paytm.nativesdk.paymethods.datasource.GenericApiCall;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PostPaidTCBottomSheet extends CustomBottomSheetDialogFragment {
    private static final Set<String> DISALLOWED_POSTPAID_WEB_SCHEMES = new HashSet(Arrays.asList("file", "content", "javascript", "jar", "vbscript"));
    private LayoutPostpaidTermsBinding binding;
    private boolean isApiCall;
    private String linkToLoad;
    private Context mContext;
    private String termsTitle = "";

    /* JADX INFO: Access modifiers changed from: private */
    public static void applyPostpaidWebViewFileAccessLocks(WebSettings webSettings) {
        webSettings.setAllowFileAccess(false);
        webSettings.setAllowContentAccess(false);
        if (Build.VERSION.SDK_INT < 30) {
            webSettings.setAllowFileAccessFromFileURLs(false);
            webSettings.setAllowUniversalAccessFromFileURLs(false);
        }
    }

    public static PostPaidTCBottomSheet getInstance(String str, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString("LINK_TO_LOAD_TERMS_N_CONDITION", str);
        bundle.putBoolean("IS_API_CALL", z10);
        PostPaidTCBottomSheet postPaidTCBottomSheet = new PostPaidTCBottomSheet();
        postPaidTCBottomSheet.setArguments(bundle);
        return postPaidTCBottomSheet;
    }

    private void getTermsAndCondition() {
        this.binding.pbProgress.setVisibility(0);
        GenericApiCall.INSTANCE.genericApiCall(this.linkToLoad, null, new TermsAndConditionModel(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.PostPaidTCBottomSheet.3
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError volleyError, IJRPaytmDataModel iJRPaytmDataModel) {
                PostPaidTCBottomSheet.this.processResponse("");
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel iJRPaytmDataModel) {
                PostPaidTCBottomSheet.this.processResponse(iJRPaytmDataModel instanceof TermsAndConditionModel ? ((TermsAndConditionModel) iJRPaytmDataModel).getTerms() : "");
            }
        }, this.linkToLoad), null, false, 2500, 2, CJRCommonNetworkCall.MethodType.GET, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAllowedPostpaidWebViewUrl(String str) {
        Uri uri;
        String scheme;
        String host;
        if (TextUtils.isEmpty(str) || (scheme = (uri = Uri.parse(str.trim())).getScheme()) == null) {
            return false;
        }
        String lowerCase = scheme.toLowerCase(Locale.ROOT);
        if (DISALLOWED_POSTPAID_WEB_SCHEMES.contains(lowerCase)) {
            return false;
        }
        if ("about".equals(lowerCase) && "blank".equalsIgnoreCase(uri.getSchemeSpecificPart())) {
            return true;
        }
        return ((!"https".equals(lowerCase) && !"http".equals(lowerCase)) || (host = uri.getHost()) == null || host.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processResponse(final String str) {
        this.binding.wvTermsNCondition.post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.PostPaidTCBottomSheet.4
            @Override // java.lang.Runnable
            public void run() {
                String string = str;
                if (TextUtils.isEmpty(string)) {
                    string = PostPaidTCBottomSheet.this.mContext != null ? PostPaidTCBottomSheet.this.mContext.getString(R.string.pg_no_terms_and_conditions_found) : "";
                }
                String str2 = string;
                PostPaidTCBottomSheet.applyPostpaidWebViewFileAccessLocks(PostPaidTCBottomSheet.this.binding.wvTermsNCondition.getSettings());
                PostPaidTCBottomSheet.this.binding.wvTermsNCondition.loadDataWithBaseURL(null, str2, SFConstants.MIME_TYPE_HTML, "UTF-8", null);
            }
        });
        this.binding.pbProgress.post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.PostPaidTCBottomSheet.5
            @Override // java.lang.Runnable
            public void run() {
                PostPaidTCBottomSheet.this.binding.pbProgress.setVisibility(8);
            }
        });
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.linkToLoad = arguments.getString("LINK_TO_LOAD_TERMS_N_CONDITION");
            this.isApiCall = arguments.getBoolean("IS_API_CALL", false);
            this.termsTitle = arguments.getString("TERMS_TITLE", "");
            if (this.isApiCall) {
                setFullScreen(true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LayoutPostpaidTermsBinding layoutPostpaidTermsBinding = (LayoutPostpaidTermsBinding) W7Cnq5.oZ7qYn(layoutInflater, R.layout.layout_postpaid_terms, viewGroup, false);
        this.binding = layoutPostpaidTermsBinding;
        layoutPostpaidTermsBinding.crossIcon.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.PostPaidTCBottomSheet.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PostPaidTCBottomSheet.this.dismiss();
            }
        });
        if (this.isApiCall) {
            getTermsAndCondition();
        } else {
            this.binding.wvTermsNCondition.setWebChromeClient(new WebChromeClient());
            this.binding.wvTermsNCondition.setWebViewClient(new WebViewClient() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.PostPaidTCBottomSheet.2
                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                    return !PostPaidTCBottomSheet.this.isAllowedPostpaidWebViewUrl(webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : null);
                }
            });
            WebSettings settings = this.binding.wvTermsNCondition.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            applyPostpaidWebViewFileAccessLocks(settings);
            if (isAllowedPostpaidWebViewUrl(this.linkToLoad)) {
                this.binding.wvTermsNCondition.loadUrl(this.linkToLoad);
            }
        }
        if (!TextUtils.isEmpty(this.termsTitle)) {
            this.binding.tvUpiHelpTitle.setText(this.termsTitle);
        }
        return this.binding.getRoot();
    }

    public static PostPaidTCBottomSheet getInstance(String str, String str2, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString("LINK_TO_LOAD_TERMS_N_CONDITION", str);
        bundle.putBoolean("IS_API_CALL", z10);
        bundle.putString("TERMS_TITLE", str2);
        PostPaidTCBottomSheet postPaidTCBottomSheet = new PostPaidTCBottomSheet();
        postPaidTCBottomSheet.setArguments(bundle);
        return postPaidTCBottomSheet;
    }
}
