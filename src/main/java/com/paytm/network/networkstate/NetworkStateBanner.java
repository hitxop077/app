package com.paytm.network.networkstate;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.NetworkStateUtils;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u00020*H\u0002J\b\u0010,\u001a\u00020*H\u0002J\u0006\u0010-\u001a\u00020*J\b\u00103\u001a\u00020*H\u0002J\u0006\u00108\u001a\u00020*J\b\u00109\u001a\u00020*H\u0002J\b\u0010:\u001a\u00020*H\u0002J\u0006\u0010;\u001a\u00020*J\u0006\u0010<\u001a\u00020*J\u0006\u0010=\u001a\u00020*J\u0006\u0010>\u001a\u00020\u000fJ\b\u0010?\u001a\u00020\u0014H\u0002J\u0006\u0010@\u001a\u00020*J\u0006\u0010A\u001a\u00020*J\u0006\u0010B\u001a\u00020*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010.\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001b\u00104\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010%\u001a\u0004\b5\u00106¨\u0006C"}, d2 = {"Lcom/paytm/network/networkstate/NetworkStateBanner;", "", "rootView", "Landroid/view/ViewGroup;", "bannerType", "Lcom/paytm/network/networkstate/BannerType;", "actSimpleName", "", "defaultUI", "", "initialDelay", "", "<init>", "(Landroid/view/ViewGroup;Lcom/paytm/network/networkstate/BannerType;Ljava/lang/String;IJ)V", "isHiding", "", "poorNetBannerHeight", "", "bannerStayTime", "contentView", "Landroid/view/View;", "tvCloseSlowNet", "Landroid/widget/TextView;", "ivIconSlowNet", "Landroid/widget/ImageView;", "hideAnimation", "Landroid/view/ViewPropertyAnimator;", "showAnimation", RkpDetection.RKP_TAG, "showDelayHandler", "Landroid/os/Handler;", "pendingShowRunnable", "Ljava/lang/Runnable;", "viewTranslationY", "getViewTranslationY", "()F", "viewTranslationY$delegate", "Lkotlin/Lazy;", "onClickListener", "Landroid/view/View$OnClickListener;", "onClickListenerForNegativeTypes", "show", "", "displayOnlyRedStatusBarStrip", "displayStretchedBannerWithOK", "displayOldBanner", "redBannerDisplayFinish", "getRedBannerDisplayFinish", "()Z", "setRedBannerDisplayFinish", "(Z)V", "showBannerImmediately", "statusBarHeight", "getStatusBarHeight", "()I", "statusBarHeight$delegate", "collapseBannerIfOKPressed", "animateToStatusBarHeight", "cancelPendingShow", "hideBackOnlineText", "hide", DirectFormItemType.CANCEL, "isVisible", "getBannerView", "showBackOnlineUI", "cancelDelayHandler", "enableDelayHandler", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkStateBanner {
    private final String TAG;
    private final String actSimpleName;
    private long bannerStayTime;
    private final BannerType bannerType;
    private View contentView;
    private final int defaultUI;
    private ViewPropertyAnimator hideAnimation;
    private final long initialDelay;
    private boolean isHiding;
    private ImageView ivIconSlowNet;
    private final View.OnClickListener onClickListener;
    private final View.OnClickListener onClickListenerForNegativeTypes;
    private Runnable pendingShowRunnable;
    private final float poorNetBannerHeight;
    private boolean redBannerDisplayFinish;
    private final ViewGroup rootView;
    private ViewPropertyAnimator showAnimation;
    private Handler showDelayHandler;

    /* JADX INFO: renamed from: statusBarHeight$delegate, reason: from kotlin metadata */
    private final Lazy statusBarHeight;
    private TextView tvCloseSlowNet;

    /* JADX INFO: renamed from: viewTranslationY$delegate, reason: from kotlin metadata */
    private final Lazy viewTranslationY;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BannerType.values().length];
            try {
                iArr[BannerType.NO_INTERNET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BannerType.SLOW_INTERNET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.networkstate.NetworkStateBanner$showBackOnlineUI$4, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/paytm/network/networkstate/NetworkStateBanner$showBackOnlineUI$4", "Landroid/animation/Animator$AnimatorListener;", "onAnimationStart", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass4 implements Animator.AnimatorListener {
        public AnonymousClass4() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onAnimationEnd$lambda$0(NetworkStateBanner networkStateBanner) {
            String unused = networkStateBanner.TAG;
            String unused2 = networkStateBanner.actSimpleName;
            networkStateBanner.hideBackOnlineText();
            networkStateBanner.hide();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            Handler handler = new Handler(Looper.getMainLooper());
            final NetworkStateBanner networkStateBanner = NetworkStateBanner.this;
            handler.postDelayed(new Runnable() { // from class: com.paytm.network.networkstate.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    NetworkStateBanner.AnonymousClass4.onAnimationEnd$lambda$0(networkStateBanner);
                }
            }, NetworkStateBanner.this.bannerStayTime);
            NetworkStateBanner.this.showAnimation = null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.networkstate.NetworkStateBanner$showBannerImmediately$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/paytm/network/networkstate/NetworkStateBanner$showBannerImmediately$2", "Landroid/animation/Animator$AnimatorListener;", "onAnimationStart", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C24472 implements Animator.AnimatorListener {
        public C24472() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onAnimationEnd$lambda$0(NetworkStateBanner networkStateBanner) {
            networkStateBanner.animateToStatusBarHeight();
            NetworkStateUtils networkStateUtils = NetworkStateUtils.INSTANCE;
            Boolean bool = networkStateUtils.getActivityStateMap().get(networkStateBanner.actSimpleName);
            boolean z10 = false;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            if (networkStateUtils.getHomeScreenPaused() && networkStateUtils.getCurrentScreenName().length() == 0) {
                z10 = true;
            }
            if (((networkStateBanner.defaultUI == 2 || networkStateBanner.defaultUI == -2) && !zBooleanValue) || z10) {
                NetworkModule.sendNoNetworkEvent(networkStateBanner.actSimpleName, networkStateBanner.defaultUI, "NETWORK_INTERNAL");
                String unused = networkStateBanner.TAG;
                String unused2 = networkStateBanner.actSimpleName;
            } else if (networkStateBanner.defaultUI == 1 || networkStateBanner.defaultUI == -1) {
                NetworkModule.sendNoNetworkEvent(networkStateBanner.actSimpleName, networkStateBanner.defaultUI, "NETWORK_INTERNAL");
                String unused3 = networkStateBanner.TAG;
                String unused4 = networkStateBanner.actSimpleName;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (NetworkStateBanner.this.defaultUI != 0) {
                Handler handler = new Handler(Looper.getMainLooper());
                final NetworkStateBanner networkStateBanner = NetworkStateBanner.this;
                handler.postDelayed(new Runnable() { // from class: com.paytm.network.networkstate.HicDZW
                    @Override // java.lang.Runnable
                    public final void run() {
                        NetworkStateBanner.C24472.onAnimationEnd$lambda$0(networkStateBanner);
                    }
                }, NetworkStateBanner.this.bannerStayTime);
            } else {
                TextView textView = NetworkStateBanner.this.tvCloseSlowNet;
                if (textView != null) {
                    textView.setOnClickListener(NetworkStateBanner.this.onClickListener);
                }
            }
            NetworkStateBanner.this.showAnimation = null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    public NetworkStateBanner(ViewGroup rootView, BannerType bannerType, String str, int i10, long j10) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        this.rootView = rootView;
        this.bannerType = bannerType;
        this.actSimpleName = str;
        this.defaultUI = i10;
        this.initialDelay = j10;
        this.poorNetBannerHeight = p497q7.Lx1jI.bsO5Vo(115);
        this.bannerStayTime = SFConstants.SF_INFO_BAR_SWITCHING_DELAY;
        this.TAG = "NetworkState : NetworkStateBanner";
        this.showDelayHandler = new Handler(Looper.getMainLooper());
        this.viewTranslationY = LazyKt.lazy(new Function0() { // from class: com.paytm.network.networkstate.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(NetworkStateBanner.viewTranslationY_delegate$lambda$0(this.njNibPNp));
            }
        });
        this.onClickListener = new View.OnClickListener() { // from class: com.paytm.network.networkstate.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NetworkStateBanner.onClickListener$lambda$1(this.njNibPNp, view);
            }
        };
        this.onClickListenerForNegativeTypes = new View.OnClickListener() { // from class: com.paytm.network.networkstate.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NetworkStateBanner.onClickListenerForNegativeTypes$lambda$2(this.njNibPNp, view);
            }
        };
        this.statusBarHeight = LazyKt.lazy(new Function0() { // from class: com.paytm.network.networkstate.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(NetworkStateBanner.statusBarHeight_delegate$lambda$13(this.njNibPNp));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateToStatusBarHeight() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator duration;
        TextView textView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration2;
        ImageView imageView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration3;
        TextView textView2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate4;
        ViewPropertyAnimator viewPropertyAnimatorAlpha3;
        ViewPropertyAnimator duration4;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, (int) this.poorNetBannerHeight);
        View view = this.contentView;
        if (view != null && (textView2 = (TextView) view.findViewById(W5.RFQ3AA8.tvTitleSlowNet)) != null && (viewPropertyAnimatorAnimate4 = textView2.animate()) != null && (viewPropertyAnimatorAlpha3 = viewPropertyAnimatorAnimate4.alpha(0.0f)) != null && (duration4 = viewPropertyAnimatorAlpha3.setDuration(NetworkModule.getAnimationDuration() - ((long) 100))) != null) {
            duration4.start();
        }
        View view2 = this.contentView;
        if (view2 != null && (imageView = (ImageView) view2.findViewById(W5.RFQ3AA8.ivIconSlowNet)) != null && (viewPropertyAnimatorAnimate3 = imageView.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate3.alpha(0.0f)) != null && (duration3 = viewPropertyAnimatorAlpha2.setDuration(NetworkModule.getAnimationDuration() - ((long) 100))) != null) {
            duration3.start();
        }
        View view3 = this.contentView;
        if (view3 != null && (textView = (TextView) view3.findViewById(W5.RFQ3AA8.tvCloseSlowNet)) != null && (viewPropertyAnimatorAnimate2 = textView.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(0.0f)) != null && (duration2 = viewPropertyAnimatorAlpha.setDuration(NetworkModule.getAnimationDuration() - ((long) 100))) != null) {
            duration2.start();
        }
        View view4 = this.contentView;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view4 != null ? view4.getHeight() : 0, layoutParams.height);
        long j10 = 100;
        valueAnimatorOfInt.setDuration(NetworkModule.getAnimationDuration() - j10);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.paytm.network.networkstate.XbU7b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                NetworkStateBanner.animateToStatusBarHeight$lambda$16$lambda$15(this.eszJ2B0a, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
        View view5 = this.contentView;
        if (view5 == null || (viewPropertyAnimatorAnimate = view5.animate()) == null || (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(-(this.poorNetBannerHeight - getStatusBarHeight()))) == null || (interpolator = viewPropertyAnimatorTranslationY.setInterpolator(new DecelerateInterpolator())) == null || (duration = interpolator.setDuration(NetworkModule.getAnimationDuration() - j10)) == null) {
            return;
        }
        duration.setListener(new Animator.AnimatorListener() { // from class: com.paytm.network.networkstate.NetworkStateBanner.animateToStatusBarHeight.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                TextView textView3;
                ImageView imageView2;
                TextView textView4;
                Intrinsics.checkNotNullParameter(animation, "animation");
                NetworkStateBanner.this.setRedBannerDisplayFinish(true);
                View view6 = NetworkStateBanner.this.contentView;
                if (view6 != null && (textView4 = (TextView) view6.findViewById(W5.RFQ3AA8.tvTitleSlowNet)) != null) {
                    textView4.setVisibility(8);
                }
                View view7 = NetworkStateBanner.this.contentView;
                if (view7 != null && (imageView2 = (ImageView) view7.findViewById(W5.RFQ3AA8.ivIconSlowNet)) != null) {
                    imageView2.setVisibility(8);
                }
                View view8 = NetworkStateBanner.this.contentView;
                if (view8 != null && (textView3 = (TextView) view8.findViewById(W5.RFQ3AA8.tvCloseSlowNet)) != null) {
                    textView3.setVisibility(8);
                }
                NetworkStateBanner.this.showAnimation = null;
                String unused = NetworkStateBanner.this.TAG;
                String unused2 = NetworkStateBanner.this.actSimpleName;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateToStatusBarHeight$lambda$16$lambda$15(NetworkStateBanner networkStateBanner, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        View view = networkStateBanner.contentView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                Object animatedValue = animator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.height = ((Integer) animatedValue).intValue();
            } else {
                layoutParams = null;
            }
            view.setLayoutParams(layoutParams);
        }
    }

    private final void cancelPendingShow() {
        Runnable runnable;
        int i10 = this.defaultUI;
        if ((i10 >= 1 || i10 == -1 || i10 == -2) && (runnable = this.pendingShowRunnable) != null) {
            Handler handler = this.showDelayHandler;
            if (handler != null) {
                handler.removeCallbacks(runnable);
            }
            this.pendingShowRunnable = null;
        }
    }

    private final void displayOnlyRedStatusBarStrip() {
        TextView textView;
        ImageView imageView;
        TextView textView2;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, (int) this.poorNetBannerHeight);
        if (this.defaultUI != 0) {
            View bannerView = getBannerView();
            this.contentView = bannerView;
            if (bannerView != null) {
                bannerView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(bannerView.getContext(), W5.MY3jR.color_FD5154));
                bannerView.setVisibility(0);
            }
            NetworkStateUtils networkStateUtils = NetworkStateUtils.INSTANCE;
            networkStateUtils.setBannerVisible(true);
            networkStateUtils.setVisibleNWBnrType(this.defaultUI);
            View view = this.contentView;
            if (view != null && (textView2 = (TextView) view.findViewById(W5.RFQ3AA8.tvTitleSlowNet)) != null) {
                textView2.setVisibility(4);
            }
            View view2 = this.contentView;
            if (view2 != null && (imageView = (ImageView) view2.findViewById(W5.RFQ3AA8.ivIconSlowNet)) != null) {
                imageView.setVisibility(4);
            }
            View view3 = this.contentView;
            if (view3 != null && (textView = (TextView) view3.findViewById(W5.RFQ3AA8.tvCloseSlowNet)) != null) {
                textView.setVisibility(4);
            }
            this.rootView.addView(this.contentView, layoutParams);
            View view4 = this.contentView;
            if (view4 != null) {
                ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = getStatusBarHeight();
                } else {
                    layoutParams2 = null;
                }
                view4.setLayoutParams(layoutParams2);
            }
            this.redBannerDisplayFinish = true;
        }
    }

    private final void displayStretchedBannerWithOK() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator duration;
        View bannerView = getBannerView();
        this.contentView = bannerView;
        if (bannerView != null) {
            bannerView.setTranslationY(getViewTranslationY());
            bannerView.setVisibility(0);
        }
        this.rootView.addView(this.contentView, new ViewGroup.LayoutParams(-1, (int) this.poorNetBannerHeight));
        NetworkStateUtils networkStateUtils = NetworkStateUtils.INSTANCE;
        networkStateUtils.setBannerVisible(true);
        networkStateUtils.setVisibleNWBnrType(this.defaultUI);
        View view = this.contentView;
        this.showAnimation = (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) == null || (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAlpha.translationY(0.0f)) == null || (interpolator = viewPropertyAnimatorTranslationY.setInterpolator(new AccelerateDecelerateInterpolator())) == null || (duration = interpolator.setDuration(NetworkModule.getAnimationDuration())) == null) ? null : duration.setListener(new Animator.AnimatorListener() { // from class: com.paytm.network.networkstate.NetworkStateBanner.displayStretchedBannerWithOK.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TextView textView = NetworkStateBanner.this.tvCloseSlowNet;
                if (textView != null) {
                    textView.setOnClickListener(NetworkStateBanner.this.onClickListenerForNegativeTypes);
                }
                NetworkStateBanner.this.showAnimation = null;
                NetworkStateBanner.this.setRedBannerDisplayFinish(true);
                NetworkModule.sendNoNetworkEvent(NetworkStateBanner.this.actSimpleName, NetworkStateBanner.this.defaultUI, "NETWORK_INTERNAL");
                String unused = NetworkStateBanner.this.TAG;
                String unused2 = NetworkStateBanner.this.actSimpleName;
                int unused3 = NetworkStateBanner.this.defaultUI;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
    }

    private final View getBannerView() {
        View viewInflate;
        int i10 = this.defaultUI;
        if (i10 == -1 || i10 == -2) {
            viewInflate = LayoutInflater.from(this.rootView.getContext()).inflate(W5.LNd998w.slow_internet_banner_layout_with_ok, (ViewGroup) null);
        } else {
            viewInflate = i10 < 1 ? LayoutInflater.from(this.rootView.getContext()).inflate(W5.LNd998w.slow_internet_banner_layout, (ViewGroup) null) : LayoutInflater.from(this.rootView.getContext()).inflate(W5.LNd998w.slow_internet_banner_layout_new, (ViewGroup) null);
        }
        Objects.toString(this.bannerType);
        int i11 = this.defaultUI;
        if (i11 == -1 || i11 == -2) {
            ((ImageView) viewInflate.findViewById(W5.RFQ3AA8.ivIconSlowNet)).setImageResource(W5.AAnYcst.ic_nw_no_net);
            int i12 = WhenMappings.$EnumSwitchMapping$0[this.bannerType.ordinal()];
            if (i12 == 1) {
                ((TextView) viewInflate.findViewById(W5.RFQ3AA8.tvTitleSlowNet)).setText(viewInflate.getContext().getResources().getString(W5.N1vNRFSd.nw_text_no_internet_desc));
                viewInflate.setBackgroundResource(W5.MY3jR.color_FD5154);
            } else {
                if (i12 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                ((TextView) viewInflate.findViewById(W5.RFQ3AA8.tvTitleSlowNet)).setText(viewInflate.getContext().getResources().getString(W5.N1vNRFSd.text_slow_internet_desc));
                viewInflate.setBackgroundResource(W5.MY3jR.color_FF9D00);
            }
            TextView textView = (TextView) viewInflate.findViewById(W5.RFQ3AA8.tvCloseSlowNet);
            this.tvCloseSlowNet = textView;
            if (textView != null) {
                textView.setText(viewInflate.getContext().getResources().getString(W5.N1vNRFSd.ok_text));
            }
        } else if (i11 < 1) {
            int i13 = WhenMappings.$EnumSwitchMapping$0[this.bannerType.ordinal()];
            if (i13 == 1) {
                ((TextView) viewInflate.findViewById(W5.RFQ3AA8.tvTitleSlowNet)).setText(viewInflate.getContext().getResources().getString(W5.N1vNRFSd.text_no_internet_desc));
                ((ImageView) viewInflate.findViewById(W5.RFQ3AA8.ivIconSlowNet)).setImageResource(W5.AAnYcst.ic_no_internet);
            } else {
                if (i13 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                ((TextView) viewInflate.findViewById(W5.RFQ3AA8.tvTitleSlowNet)).setText(viewInflate.getContext().getResources().getString(W5.N1vNRFSd.text_slow_internet_desc));
                ((ImageView) viewInflate.findViewById(W5.RFQ3AA8.ivIconSlowNet)).setImageResource(W5.AAnYcst.ic_slow_internet);
            }
            TextView textView2 = (TextView) viewInflate.findViewById(W5.RFQ3AA8.tvCloseSlowNet);
            this.tvCloseSlowNet = textView2;
            if (textView2 != null) {
                textView2.setText(viewInflate.getContext().getResources().getString(W5.N1vNRFSd.ok_text));
            }
        } else {
            int i14 = WhenMappings.$EnumSwitchMapping$0[this.bannerType.ordinal()];
            if (i14 == 1) {
                ((TextView) viewInflate.findViewById(W5.RFQ3AA8.tvTitleSlowNet)).setText(viewInflate.getContext().getResources().getString(W5.N1vNRFSd.nw_text_no_internet_desc));
                viewInflate.setBackgroundResource(W5.MY3jR.color_FD5154);
                TextView textView3 = (TextView) viewInflate.findViewById(W5.RFQ3AA8.tvCloseSlowNet);
                this.tvCloseSlowNet = textView3;
                if (textView3 != null) {
                    textView3.setText(viewInflate.getContext().getResources().getString(W5.N1vNRFSd.ok_text));
                }
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                ((TextView) viewInflate.findViewById(W5.RFQ3AA8.tvTitleSlowNet)).setText(viewInflate.getContext().getResources().getString(W5.N1vNRFSd.text_slow_internet_desc));
                ((ImageView) viewInflate.findViewById(W5.RFQ3AA8.ivIconSlowNet)).setImageResource(W5.AAnYcst.ic_slow_internet);
                viewInflate.setBackgroundResource(W5.MY3jR.color_FF9D00);
                TextView textView4 = (TextView) viewInflate.findViewById(W5.RFQ3AA8.tvCloseSlowNet);
                this.tvCloseSlowNet = textView4;
                if (textView4 != null) {
                    textView4.setText(viewInflate.getContext().getResources().getString(W5.N1vNRFSd.ok_text));
                }
            }
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    private final int getStatusBarHeight() {
        return ((Number) this.statusBarHeight.getValue()).intValue();
    }

    private final float getViewTranslationY() {
        return ((Number) this.viewTranslationY.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClickListener$lambda$1(NetworkStateBanner networkStateBanner, View view) {
        networkStateBanner.hide();
        TextView textView = networkStateBanner.tvCloseSlowNet;
        if (textView != null) {
            textView.setOnClickListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClickListenerForNegativeTypes$lambda$2(NetworkStateBanner networkStateBanner, View view) {
        String str = networkStateBanner.TAG;
        NetworkModule.sendOKClickedEvent(networkStateBanner.actSimpleName, networkStateBanner.defaultUI, "NETWORK_INTERNAL");
        networkStateBanner.animateToStatusBarHeight();
        TextView textView = networkStateBanner.tvCloseSlowNet;
        if (textView != null) {
            textView.setOnClickListener(null);
        }
        NetworkStateUtils.INSTANCE.setOkClicked(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$3(NetworkStateBanner networkStateBanner) {
        networkStateBanner.showBannerImmediately();
        networkStateBanner.pendingShowRunnable = null;
    }

    private final void showBannerImmediately() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator duration;
        this.redBannerDisplayFinish = false;
        View bannerView = getBannerView();
        this.contentView = bannerView;
        if (bannerView != null) {
            bannerView.setTranslationY(getViewTranslationY());
            bannerView.setVisibility(0);
        }
        this.rootView.addView(this.contentView, new ViewGroup.LayoutParams(-1, (int) this.poorNetBannerHeight));
        NetworkStateUtils networkStateUtils = NetworkStateUtils.INSTANCE;
        networkStateUtils.setBannerVisible(true);
        networkStateUtils.setVisibleNWBnrType(this.defaultUI);
        View view = this.contentView;
        this.showAnimation = (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) == null || (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAlpha.translationY(0.0f)) == null || (interpolator = viewPropertyAnimatorTranslationY.setInterpolator(new AccelerateDecelerateInterpolator())) == null || (duration = interpolator.setDuration(NetworkModule.getAnimationDuration() - ((long) 50))) == null) ? null : duration.setListener(new C24472());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int statusBarHeight_delegate$lambda$13(NetworkStateBanner networkStateBanner) {
        int identifier = networkStateBanner.rootView.getContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return networkStateBanner.rootView.getContext().getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float viewTranslationY_delegate$lambda$0(NetworkStateBanner networkStateBanner) {
        return -networkStateBanner.poorNetBannerHeight;
    }

    public final void cancel() {
        int i10 = this.defaultUI;
        if (i10 >= 1 || i10 == -1 || i10 == -2) {
            cancelPendingShow();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.showAnimation;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.hideAnimation;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
    }

    public final void cancelDelayHandler() {
        Handler handler = this.showDelayHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.showDelayHandler = null;
    }

    public final void collapseBannerIfOKPressed() {
        if (this.defaultUI == -2 && NetworkStateUtils.INSTANCE.getOkClicked()) {
            animateToStatusBarHeight();
        }
    }

    public final void displayOldBanner() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator duration;
        View bannerView = getBannerView();
        this.contentView = bannerView;
        if (bannerView != null) {
            bannerView.setTranslationY(getViewTranslationY());
            bannerView.setVisibility(0);
        }
        this.rootView.addView(this.contentView, new ViewGroup.LayoutParams(-1, -2));
        View view = this.contentView;
        this.showAnimation = (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) == null || (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAlpha.translationY(0.0f)) == null || (interpolator = viewPropertyAnimatorTranslationY.setInterpolator(new AccelerateDecelerateInterpolator())) == null || (duration = interpolator.setDuration(NetworkModule.getAnimationDuration())) == null) ? null : duration.setListener(new Animator.AnimatorListener() { // from class: com.paytm.network.networkstate.NetworkStateBanner.displayOldBanner.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TextView textView = NetworkStateBanner.this.tvCloseSlowNet;
                if (textView != null) {
                    textView.setOnClickListener(NetworkStateBanner.this.onClickListener);
                }
                NetworkStateBanner.this.showAnimation = null;
                NetworkStateUtils.INSTANCE.setVisibleNWBnrType(NetworkStateBanner.this.defaultUI);
                NetworkModule.sendNoNetworkEvent(NetworkStateBanner.this.actSimpleName, NetworkStateBanner.this.defaultUI, "NETWORK_INTERNAL");
                String unused = NetworkStateBanner.this.TAG;
                String unused2 = NetworkStateBanner.this.actSimpleName;
                int unused3 = NetworkStateBanner.this.defaultUI;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
    }

    public final void enableDelayHandler() {
        if (this.showDelayHandler == null) {
            this.showDelayHandler = new Handler(Looper.getMainLooper());
        }
    }

    public final boolean getRedBannerDisplayFinish() {
        return this.redBannerDisplayFinish;
    }

    public final void hide() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator duration;
        Animation animation;
        View view = this.contentView;
        if (view != null && (animation = view.getAnimation()) != null) {
            animation.cancel();
        }
        cancelPendingShow();
        if (this.contentView == null || this.isHiding) {
            return;
        }
        TextView textView = this.tvCloseSlowNet;
        ViewPropertyAnimator listener = null;
        if (textView != null) {
            textView.setOnClickListener(null);
        }
        View view2 = this.contentView;
        if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(getViewTranslationY())) != null && (interpolator = viewPropertyAnimatorTranslationY.setInterpolator(new DecelerateInterpolator())) != null && (duration = interpolator.setDuration(NetworkModule.getAnimationDuration() / ((long) 2))) != null) {
            listener = duration.setListener(new Animator.AnimatorListener() { // from class: com.paytm.network.networkstate.NetworkStateBanner.hide.1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation2) {
                    Intrinsics.checkNotNullParameter(animation2, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation2) {
                    Intrinsics.checkNotNullParameter(animation2, "animation");
                    boolean z10 = false;
                    NetworkStateBanner.this.isHiding = false;
                    NetworkStateBanner.this.rootView.removeView(NetworkStateBanner.this.contentView);
                    NetworkStateUtils networkStateUtils = NetworkStateUtils.INSTANCE;
                    networkStateUtils.setBannerVisible(false);
                    networkStateUtils.setVisibleNWBnrType(-100);
                    networkStateUtils.setOkClicked(false);
                    Boolean bool = networkStateUtils.getActivityStateMap().get(NetworkStateBanner.this.actSimpleName);
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    if (networkStateUtils.getHomeScreenPaused() && networkStateUtils.getCurrentScreenName().length() == 0) {
                        z10 = true;
                    }
                    if (((NetworkStateBanner.this.defaultUI == 2 || NetworkStateBanner.this.defaultUI == -2) && (!zBooleanValue || z10)) || NetworkStateBanner.this.defaultUI == 1 || NetworkStateBanner.this.defaultUI == -1) {
                        NetworkModule.sendBackOnlineEvent(NetworkStateBanner.this.actSimpleName, NetworkStateBanner.this.defaultUI, "NETWORK_INTERNAL");
                        String unused = NetworkStateBanner.this.TAG;
                        String unused2 = NetworkStateBanner.this.actSimpleName;
                        int unused3 = NetworkStateBanner.this.defaultUI;
                    }
                    NetworkStateBanner.this.contentView = null;
                    NetworkStateBanner.this.tvCloseSlowNet = null;
                    NetworkStateBanner.this.hideAnimation = null;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation2) {
                    Intrinsics.checkNotNullParameter(animation2, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation2) {
                    Intrinsics.checkNotNullParameter(animation2, "animation");
                    NetworkStateBanner.this.isHiding = true;
                }
            });
        }
        this.hideAnimation = listener;
    }

    public final void hideBackOnlineText() {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        View view = this.contentView;
        final TextView textView = view != null ? (TextView) view.findViewById(W5.RFQ3AA8.tvTitleSlowNet) : null;
        if (textView != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = textView.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            textView.setVisibility(0);
            textView.setAlpha(1.0f);
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = textView.animate();
            if (viewPropertyAnimatorAnimate2 == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(0.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(NetworkModule.getAnimationDuration() / ((long) 2))) == null || (viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: com.paytm.network.networkstate.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    textView.setVisibility(8);
                }
            })) == null) {
                return;
            }
            viewPropertyAnimatorWithEndAction.start();
        }
    }

    public final boolean isVisible() {
        return this.contentView != null;
    }

    public final void setRedBannerDisplayFinish(boolean z10) {
        this.redBannerDisplayFinish = z10;
    }

    public final void show() {
        cancelPendingShow();
        this.redBannerDisplayFinish = false;
        int i10 = this.defaultUI;
        if (i10 == -1 || i10 == -2) {
            if (NetworkStateUtils.INSTANCE.getOkClicked()) {
                displayOnlyRedStatusBarStrip();
                return;
            } else {
                displayStretchedBannerWithOK();
                return;
            }
        }
        if (i10 < 1 || this.bannerType != BannerType.NO_INTERNET) {
            displayOldBanner();
            return;
        }
        if (NetworkStateUtils.INSTANCE.getBannerVisible()) {
            displayOnlyRedStatusBarStrip();
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.paytm.network.networkstate.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                NetworkStateBanner.show$lambda$3(this.njNibPNp);
            }
        };
        this.pendingShowRunnable = runnable;
        Handler handler = this.showDelayHandler;
        if (handler != null) {
            handler.postDelayed(runnable, this.initialDelay);
        }
    }

    public final void showBackOnlineUI() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator duration;
        TextView textView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        ImageView imageView;
        TextView textView2;
        TextView textView3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        Animation animation;
        NetworkStateUtils networkStateUtils = NetworkStateUtils.INSTANCE;
        ViewPropertyAnimator listener = null;
        if (!networkStateUtils.getBannerVisible()) {
            networkStateUtils.getBannerVisible();
            View view = this.contentView;
            if (view != null && (animation = view.getAnimation()) != null) {
                animation.cancel();
            }
            this.rootView.removeView(this.contentView);
            this.contentView = null;
            this.tvCloseSlowNet = null;
            this.hideAnimation = null;
            return;
        }
        View view2 = this.contentView;
        if (view2 != null && (viewPropertyAnimatorAnimate3 = view2.animate()) != null) {
            viewPropertyAnimatorAnimate3.cancel();
        }
        View view3 = this.contentView;
        if (view3 != null) {
            view3.setBackgroundResource(W5.MY3jR.color_21C179);
        }
        View view4 = this.contentView;
        if (view4 != null && (textView3 = (TextView) view4.findViewById(W5.RFQ3AA8.tvTitleSlowNet)) != null) {
            textView3.setVisibility(0);
            textView3.setText(textView3.getContext().getResources().getString(W5.N1vNRFSd.text_back_online_desc));
        }
        View view5 = this.contentView;
        if (view5 != null && (textView2 = (TextView) view5.findViewById(W5.RFQ3AA8.tvCloseSlowNet)) != null) {
            textView2.setVisibility(8);
            textView2.setOnClickListener(null);
        }
        View view6 = this.contentView;
        if (view6 != null && (imageView = (ImageView) view6.findViewById(W5.RFQ3AA8.ivIconSlowNet)) != null) {
            imageView.setVisibility(8);
        }
        View view7 = this.contentView;
        if (view7 != null && (textView = (TextView) view7.findViewById(W5.RFQ3AA8.tvTitleSlowNet)) != null && (viewPropertyAnimatorAnimate2 = textView.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(1.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(NetworkModule.getAnimationDuration())) != null) {
            duration2.start();
        }
        View view8 = this.contentView;
        if (view8 != null && (viewPropertyAnimatorAnimate = view8.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAlpha.translationY(0.0f)) != null && (interpolator = viewPropertyAnimatorTranslationY.setInterpolator(new DecelerateInterpolator())) != null && (duration = interpolator.setDuration(NetworkModule.getAnimationDuration())) != null) {
            listener = duration.setListener(new AnonymousClass4());
        }
        this.showAnimation = listener;
    }
}
