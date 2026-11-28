package net.one97.paytm.nativesdk;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Lnet/one97/paytm/nativesdk/FetchAuthCodeFragment;", "Lsd/W7Cnq5;", "<init>", "()V", "", "initView", "Landroid/content/Context;", "context", "show", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "kotlin.jvm.PlatformType", RkpDetection.RKP_TAG, "Ljava/lang/String;", "mView", "Landroid/view/View;", "Landroid/widget/TextView;", "loadingTv", "Landroid/widget/TextView;", "getLoadingTv", "()Landroid/widget/TextView;", "setLoadingTv", "(Landroid/widget/TextView;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieProgressBar", "Lcom/airbnb/lottie/LottieAnimationView;", "getLottieProgressBar", "()Lcom/airbnb/lottie/LottieAnimationView;", "setLottieProgressBar", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "Landroid/widget/ImageView;", "ivCloseArrow", "Landroid/widget/ImageView;", "getIvCloseArrow", "()Landroid/widget/ImageView;", "setIvCloseArrow", "(Landroid/widget/ImageView;)V", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FetchAuthCodeFragment extends p562sd.W7Cnq5 {
    public static final int $stable = 8;
    private final String TAG = FetchAuthCodeFragment.class.getSimpleName();
    private ImageView ivCloseArrow;
    private TextView loadingTv;
    private LottieAnimationView lottieProgressBar;
    private View mView;

    private final void initView() {
        if (p497q7.LNd998w.d3penA(getContext()) != null) {
            TextView textView = this.loadingTv;
            if (textView != null) {
                Context context = getContext();
                textView.setText(context != null ? context.getString(net.one97.paytm.R.string.custom_sdk_fetch_auth_msg) : null);
            }
            LottieAnimationView lottieAnimationView = this.lottieProgressBar;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setAnimation("Payments-Loader.json");
                lottieAnimationView.setRepeatCount(-1);
                lottieAnimationView.playAnimation();
            }
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.Lx1jI
                @Override // java.lang.Runnable
                public final void run() {
                    FetchAuthCodeFragment.initView$lambda$1(this.njNibPNp);
                }
            }, p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY);
        } else {
            TextView textView2 = this.loadingTv;
            if (textView2 != null) {
                Context context2 = getContext();
                textView2.setText(context2 != null ? context2.getString(net.one97.paytm.R.string.custom_sdk_fetch_auth_logged_out_msg) : null);
            }
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.Bv3FS
                @Override // java.lang.Runnable
                public final void run() {
                    FetchAuthCodeFragment.initView$lambda$2(this.njNibPNp);
                }
            }, 2000L);
        }
        ImageView imageView = this.ivCloseArrow;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.VVpVRy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FetchAuthCodeFragment.initView$lambda$3(this.njNibPNp, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(FetchAuthCodeFragment fetchAuthCodeFragment) {
        if (fetchAuthCodeFragment.isAdded()) {
            fetchAuthCodeFragment.dismissAllowingStateLoss();
            FragmentActivity activity = fetchAuthCodeFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(FetchAuthCodeFragment fetchAuthCodeFragment) {
        if (fetchAuthCodeFragment.isAdded()) {
            fetchAuthCodeFragment.dismissAllowingStateLoss();
            FragmentActivity activity = fetchAuthCodeFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(FetchAuthCodeFragment fetchAuthCodeFragment, View view) {
        if (fetchAuthCodeFragment.isAdded()) {
            fetchAuthCodeFragment.dismissAllowingStateLoss();
            FragmentActivity activity = fetchAuthCodeFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    public final ImageView getIvCloseArrow() {
        return this.ivCloseArrow;
    }

    public final TextView getLoadingTv() {
        return this.loadingTv;
    }

    public final LottieAnimationView getLottieProgressBar() {
        return this.lottieProgressBar;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(net.one97.paytm.R.layout.bs_fragment_fetch_auth_code, container, false);
        this.mView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            viewInflate = null;
        }
        this.loadingTv = (TextView) viewInflate.findViewById(net.one97.paytm.R.id.loading_tv);
        View view = this.mView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view = null;
        }
        this.lottieProgressBar = (LottieAnimationView) view.findViewById(net.one97.paytm.R.id.lottie_progress_bar);
        View view2 = this.mView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view2 = null;
        }
        this.ivCloseArrow = (ImageView) view2.findViewById(net.one97.paytm.R.id.iv_close_arrow);
        setCancelable(false);
        View view3 = this.mView;
        if (view3 != null) {
            return view3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    public final void setIvCloseArrow(ImageView imageView) {
        this.ivCloseArrow = imageView;
    }

    public final void setLoadingTv(TextView textView) {
        this.loadingTv = textView;
    }

    public final void setLottieProgressBar(LottieAnimationView lottieAnimationView) {
        this.lottieProgressBar = lottieAnimationView;
    }

    public final void show(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof AppCompatActivity) {
            show(((AppCompatActivity) context).getSupportFragmentManager(), this.TAG);
        } else if (context instanceof FragmentActivity) {
            show(((FragmentActivity) context).getSupportFragmentManager(), this.TAG);
        }
    }
}
