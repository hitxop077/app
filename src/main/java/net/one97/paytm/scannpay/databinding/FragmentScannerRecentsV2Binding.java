package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.scanner.fastscan.scannerx.ScanAnimationView;
import net.one97.paytm.scannerV2.fastscan.view.CameraPreviewView;
import net.one97.paytm.scannpay.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class FragmentScannerRecentsV2Binding implements MY3jR {
    public final TextView alignQrAlert;
    public final AppCompatImageView backArrowIv;
    public final CameraPreviewView cameraPreviewViewFrame;
    public final ViewStub capturePermissionDeniedLayoutStub;
    public final AppCompatImageView contactIconIv;
    public final TextView enterMobileUpiTv;
    public final AppCompatTextView galleryScanText;
    public final LinearLayoutCompat galleyScan;
    public final AppCompatImageView ivGrowthWidget;
    public final ImageView ivpoweredByLogo;
    public final ScanAnimationView lineAnimationImageView;
    public final LinearLayoutCompat myqrLayout;
    public final ConstraintLayout njNibPNp;
    public final RelativeLayout p2pCpSearchLl;
    public final LinearLayout recentsContainer;
    public final LinearLayout recentsViewStub;
    public final FrameLayout scanAlignRect;
    public final AppCompatTextView scanMyQrText;
    public final ConstraintLayout scanOnlyMainLayout;
    public final View swipeListenerView;
    public final TextView textView5;
    public final AppCompatImageView torchBtn;
    public final View viewScreenCover;
    public final LottieAnimationView walletLoader;
    public final ViewStub zoomLayoutStub;

    public FragmentScannerRecentsV2Binding(ConstraintLayout constraintLayout, TextView textView, AppCompatImageView appCompatImageView, CameraPreviewView cameraPreviewView, ViewStub viewStub, AppCompatImageView appCompatImageView2, TextView textView2, AppCompatTextView appCompatTextView, LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView3, ImageView imageView, ScanAnimationView scanAnimationView, LinearLayoutCompat linearLayoutCompat2, RelativeLayout relativeLayout, LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout, AppCompatTextView appCompatTextView2, ConstraintLayout constraintLayout2, View view, TextView textView3, AppCompatImageView appCompatImageView4, View view2, LottieAnimationView lottieAnimationView, ViewStub viewStub2) {
        this.njNibPNp = constraintLayout;
        this.alignQrAlert = textView;
        this.backArrowIv = appCompatImageView;
        this.cameraPreviewViewFrame = cameraPreviewView;
        this.capturePermissionDeniedLayoutStub = viewStub;
        this.contactIconIv = appCompatImageView2;
        this.enterMobileUpiTv = textView2;
        this.galleryScanText = appCompatTextView;
        this.galleyScan = linearLayoutCompat;
        this.ivGrowthWidget = appCompatImageView3;
        this.ivpoweredByLogo = imageView;
        this.lineAnimationImageView = scanAnimationView;
        this.myqrLayout = linearLayoutCompat2;
        this.p2pCpSearchLl = relativeLayout;
        this.recentsContainer = linearLayout;
        this.recentsViewStub = linearLayout2;
        this.scanAlignRect = frameLayout;
        this.scanMyQrText = appCompatTextView2;
        this.scanOnlyMainLayout = constraintLayout2;
        this.swipeListenerView = view;
        this.textView5 = textView3;
        this.torchBtn = appCompatImageView4;
        this.viewScreenCover = view2;
        this.walletLoader = lottieAnimationView;
        this.zoomLayoutStub = viewStub2;
    }

    public static FragmentScannerRecentsV2Binding bind(View view) {
        View viewEszJ2B0a;
        int i10 = R.id.alignQrAlert;
        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = R.id.back_arrow_iv;
            AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatImageView != null) {
                i10 = R.id.cameraPreviewViewFrame;
                CameraPreviewView cameraPreviewView = (CameraPreviewView) AAnYcst.eszJ2B0a(view, i10);
                if (cameraPreviewView != null) {
                    i10 = R.id.capturePermissionDeniedLayoutStub;
                    ViewStub viewStub = (ViewStub) AAnYcst.eszJ2B0a(view, i10);
                    if (viewStub != null) {
                        i10 = R.id.contact_icon_iv;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatImageView2 != null) {
                            i10 = R.id.enter_mobile_upi_tv;
                            TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                            if (textView2 != null) {
                                i10 = R.id.galleryScanText;
                                AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatTextView != null) {
                                    i10 = R.id.galley_scan;
                                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) AAnYcst.eszJ2B0a(view, i10);
                                    if (linearLayoutCompat != null) {
                                        i10 = R.id.iv_growth_widget;
                                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                                        if (appCompatImageView3 != null) {
                                            i10 = R.id.ivpoweredByLogo;
                                            ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                                            if (imageView != null) {
                                                i10 = R.id.lineAnimationImageView;
                                                ScanAnimationView scanAnimationView = (ScanAnimationView) AAnYcst.eszJ2B0a(view, i10);
                                                if (scanAnimationView != null) {
                                                    i10 = R.id.myqr_layout;
                                                    LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) AAnYcst.eszJ2B0a(view, i10);
                                                    if (linearLayoutCompat2 != null) {
                                                        i10 = R.id.p2p_cp_search_ll;
                                                        RelativeLayout relativeLayout = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
                                                        if (relativeLayout != null) {
                                                            i10 = R.id.recentsContainer;
                                                            LinearLayout linearLayout = (LinearLayout) AAnYcst.eszJ2B0a(view, i10);
                                                            if (linearLayout != null) {
                                                                i10 = R.id.recentsViewStub;
                                                                LinearLayout linearLayout2 = (LinearLayout) AAnYcst.eszJ2B0a(view, i10);
                                                                if (linearLayout2 != null) {
                                                                    i10 = R.id.scan_align_rect;
                                                                    FrameLayout frameLayout = (FrameLayout) AAnYcst.eszJ2B0a(view, i10);
                                                                    if (frameLayout != null) {
                                                                        i10 = R.id.scanMyQrText;
                                                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                                                        if (appCompatTextView2 != null) {
                                                                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                                            i10 = R.id.swipe_listener_view;
                                                                            View viewEszJ2B0a2 = AAnYcst.eszJ2B0a(view, i10);
                                                                            if (viewEszJ2B0a2 != null) {
                                                                                i10 = R.id.textView5;
                                                                                TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                                                                if (textView3 != null) {
                                                                                    i10 = R.id.torch_btn;
                                                                                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                                                                                    if (appCompatImageView4 != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = R.id.viewScreenCover))) != null) {
                                                                                        i10 = R.id.walletLoader;
                                                                                        LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
                                                                                        if (lottieAnimationView != null) {
                                                                                            i10 = R.id.zoomLayoutStub;
                                                                                            ViewStub viewStub2 = (ViewStub) AAnYcst.eszJ2B0a(view, i10);
                                                                                            if (viewStub2 != null) {
                                                                                                return new FragmentScannerRecentsV2Binding(constraintLayout, textView, appCompatImageView, cameraPreviewView, viewStub, appCompatImageView2, textView2, appCompatTextView, linearLayoutCompat, appCompatImageView3, imageView, scanAnimationView, linearLayoutCompat2, relativeLayout, linearLayout, linearLayout2, frameLayout, appCompatTextView2, constraintLayout, viewEszJ2B0a2, textView3, appCompatImageView4, viewEszJ2B0a, lottieAnimationView, viewStub2);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static FragmentScannerRecentsV2Binding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentScannerRecentsV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_scanner_recents_v2, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // qxqs40.MY3jR
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
