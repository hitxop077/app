package net.one97.paytm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.R;
import net.one97.paytm.common.views.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class ActivityThreepwebViewBinding extends VI3TfJlk {
    public final ImageView arrowButton;
    public final ImageView backButton;
    public final ConstraintLayout bottomSheetContent;
    public final ImageView brandLogo;
    public final LinearLayout chromeColumn;
    public final ImageView closeButton;
    public final ImageView copyButton;
    public final LinearLayout copyCodeCta;
    public final ImageView copyCodeCtaIcon;
    public final TextView copyCodeCtaLabel;
    public final LinearLayout couponCodell;
    public final ConstraintLayout footerHeader;
    public final ShimmerFrameLayout footerShimmer;
    public final ImageView forwardButton;
    public final ConstraintLayout headerBar;
    public final LinearLayout headerTextColumn;
    public final ImageView howToRedeemCloseIv;
    public final ConstraintLayout howToRedeemHeaderCl;
    public final TextView howToRedeemHeadingTv;
    public final LinearLayout howToRedeemStepsContainer;
    public final TextView howToRedeemTv;
    public final LinearLayout howToRedeemTvll;
    public final View overlayView;
    public final TextView productName;
    public final ImageView refreshButton;
    public final LinearLayout sheetBody;
    public final LinearLayout sheetPanel;
    public final NestedScrollView sheetScrollView;
    public final LinearLayout shimmerLl;
    public final ConstraintLayout termsAndConditionsCl;
    public final ImageView termsAndConditionsCloseIv;
    public final TextView termsAndConditionsHeadingTv;
    public final LinearLayout termsAndConditionsLL;
    public final TextView termsAndConditionsTv;
    public final TextView urlPlaceholder;
    public final TextView voucherCode;
    public final WebView webView;

    public ActivityThreepwebViewBinding(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, ImageView imageView3, LinearLayout linearLayout, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout2, ImageView imageView6, TextView textView, LinearLayout linearLayout3, ConstraintLayout constraintLayout2, ShimmerFrameLayout shimmerFrameLayout, ImageView imageView7, ConstraintLayout constraintLayout3, LinearLayout linearLayout4, ImageView imageView8, ConstraintLayout constraintLayout4, TextView textView2, LinearLayout linearLayout5, TextView textView3, LinearLayout linearLayout6, View view2, TextView textView4, ImageView imageView9, LinearLayout linearLayout7, LinearLayout linearLayout8, NestedScrollView nestedScrollView, LinearLayout linearLayout9, ConstraintLayout constraintLayout5, ImageView imageView10, TextView textView5, LinearLayout linearLayout10, TextView textView6, TextView textView7, TextView textView8, WebView webView) {
        super(obj, view, i10);
        this.arrowButton = imageView;
        this.backButton = imageView2;
        this.bottomSheetContent = constraintLayout;
        this.brandLogo = imageView3;
        this.chromeColumn = linearLayout;
        this.closeButton = imageView4;
        this.copyButton = imageView5;
        this.copyCodeCta = linearLayout2;
        this.copyCodeCtaIcon = imageView6;
        this.copyCodeCtaLabel = textView;
        this.couponCodell = linearLayout3;
        this.footerHeader = constraintLayout2;
        this.footerShimmer = shimmerFrameLayout;
        this.forwardButton = imageView7;
        this.headerBar = constraintLayout3;
        this.headerTextColumn = linearLayout4;
        this.howToRedeemCloseIv = imageView8;
        this.howToRedeemHeaderCl = constraintLayout4;
        this.howToRedeemHeadingTv = textView2;
        this.howToRedeemStepsContainer = linearLayout5;
        this.howToRedeemTv = textView3;
        this.howToRedeemTvll = linearLayout6;
        this.overlayView = view2;
        this.productName = textView4;
        this.refreshButton = imageView9;
        this.sheetBody = linearLayout7;
        this.sheetPanel = linearLayout8;
        this.sheetScrollView = nestedScrollView;
        this.shimmerLl = linearLayout9;
        this.termsAndConditionsCl = constraintLayout5;
        this.termsAndConditionsCloseIv = imageView10;
        this.termsAndConditionsHeadingTv = textView5;
        this.termsAndConditionsLL = linearLayout10;
        this.termsAndConditionsTv = textView6;
        this.urlPlaceholder = textView7;
        this.voucherCode = textView8;
        this.webView = webView;
    }

    public static ActivityThreepwebViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ActivityThreepwebViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ActivityThreepwebViewBinding bind(View view, Object obj) {
        return (ActivityThreepwebViewBinding) VI3TfJlk.bind(obj, view, R.layout.activity_threepweb_view);
    }

    @Deprecated
    public static ActivityThreepwebViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ActivityThreepwebViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_threepweb_view, viewGroup, z10, obj);
    }

    public static ActivityThreepwebViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ActivityThreepwebViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityThreepwebViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_threepweb_view, null, false, obj);
    }
}
