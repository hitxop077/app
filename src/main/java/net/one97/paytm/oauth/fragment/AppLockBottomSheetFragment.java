package net.one97.paytm.oauth.fragment;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.activity.OauthWebViewActivity;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.oauth.utils.VaiTyLF;
import net.one97.paytm.oauth.view.ProgressViewButton;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0091\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0007*\u0001R\b\u0007\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0002VWB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J;\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0018\b\u0002\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0019j\b\u0012\u0004\u0012\u00020\u0017`\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u0017\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020'2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b(\u0010)J-\u0010.\u001a\u0004\u0018\u00010\f2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\t2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b4\u0010&J\r\u00105\u001a\u00020\t¢\u0006\u0004\b5\u0010\u0004J\r\u00106\u001a\u00020\t¢\u0006\u0004\b6\u0010\u0004J\u0019\u00108\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\tH\u0016¢\u0006\u0004\b:\u0010\u0004J\u0017\u0010=\u001a\u00020\t2\b\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\tH\u0016¢\u0006\u0004\b?\u0010\u0004R\u0016\u0010@\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010B\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010D\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010F\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010ER\u0018\u0010G\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001c\u0010K\u001a\b\u0012\u0002\b\u0003\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010AR\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006X"}, d2 = {"Lnet/one97/paytm/oauth/fragment/AppLockBottomSheetFragment;", "Lnet/one97/paytm/oauth/fragment/BaseBottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "bottomSheetDialog", "", "newHeight", "", "setupFullHeight", "(Lcom/google/android/material/bottomsheet/BottomSheetDialog;I)V", "Landroid/view/View;", SFConstants.VIEW, "currentHeight", "slideView", "(Landroid/view/View;II)V", "", "end", "", "isCollapsing", "guidelineAnimator", "(FZ)V", "", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "screenName", "sendGAEvent", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "openReadMoreLink", "bottomSheetHeight", "getGuidelinePercentAccordingToScreen", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "onActivityCreated", "initViews", "setListeners", "v", "onClick", "(Landroid/view/View;)V", "onDestroy", "Lnet/one97/paytm/oauth/fragment/AppLockBottomSheetFragment$MY3jR;", "listener", "setDialogListener", "(Lnet/one97/paytm/oauth/fragment/AppLockBottomSheetFragment$MY3jR;)V", "onDestroyView", "isDeviceLockSet", "Z", "previousScreen", "Ljava/lang/String;", "isNewSignup", "Ljava/lang/Boolean;", "isFragmentNotSkippable", "sourceNthAppLaunchOrAppLogin", "bottomSheetPreviousHeight", "Ljava/lang/Integer;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehaviour", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "sendOnDismissEvent", "Lnet/one97/paytm/oauth/fragment/AppLockBottomSheetFragment$MY3jR;", "Lmg/XbU7b;", "binding", "Lmg/XbU7b;", "net/one97/paytm/oauth/fragment/AppLockBottomSheetFragment$RFQ3AA8", "behaviourCallback", "Lnet/one97/paytm/oauth/fragment/AppLockBottomSheetFragment$RFQ3AA8;", "Companion", "AAnYcst", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppLockBottomSheetFragment extends BaseBottomSheetDialogFragment implements View.OnClickListener {
    private final RFQ3AA8 behaviourCallback;
    private p385mg.XbU7b binding;
    private BottomSheetBehavior<?> bottomSheetBehaviour;
    private Integer bottomSheetPreviousHeight;
    private boolean isDeviceLockSet;
    private Boolean isFragmentNotSkippable;
    private Boolean isNewSignup;
    private MY3jR listener;
    private String previousScreen = "";
    private boolean sendOnDismissEvent;
    private String sourceNthAppLaunchOrAppLogin;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: net.one97.paytm.oauth.fragment.AppLockBottomSheetFragment$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AppLockBottomSheetFragment eszJ2B0a(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            AppLockBottomSheetFragment appLockBottomSheetFragment = new AppLockBottomSheetFragment();
            appLockBottomSheetFragment.setArguments(bundle);
            return appLockBottomSheetFragment;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends BottomSheetBehavior.W7Cnq5 {
        public RFQ3AA8() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (AppLockBottomSheetFragment.this.bottomSheetPreviousHeight == null) {
                AppLockBottomSheetFragment.this.bottomSheetPreviousHeight = Integer.valueOf(bottomSheet.getHeight());
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            View viewFindViewById;
            View decorView;
            View viewFindViewById2;
            View decorView2;
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (i10 == 3) {
                Dialog dialog = AppLockBottomSheetFragment.this.getDialog();
                if (dialog != null) {
                    Window window = dialog.getWindow();
                    if (window != null) {
                        window.setStatusBarColor(0);
                    }
                    Window window2 = dialog.getWindow();
                    if (window2 != null) {
                        window2.addFlags(Integer.MIN_VALUE);
                    }
                    Window window3 = dialog.getWindow();
                    if (window3 != null && (decorView = window3.getDecorView()) != null) {
                        decorView.setSystemUiVisibility(VaiTyLF.eszJ2B0a.eszJ2B0a() ? 0 : 8192);
                    }
                    Window window4 = dialog.getWindow();
                    if (window4 != null && (viewFindViewById = window4.findViewById(g13xi.W7Cnq5.design_bottom_sheet)) != null) {
                        viewFindViewById.setBackgroundResource(R.color.transparent);
                    }
                }
                if (Resources.getSystem().getDisplayMetrics().densityDpi > 320) {
                    AppLockBottomSheetFragment.this.getGuidelinePercentAccordingToScreen(bottomSheet.getHeight());
                }
                AppLockBottomSheetFragment appLockBottomSheetFragment = AppLockBottomSheetFragment.this;
                Dialog dialog2 = appLockBottomSheetFragment.getDialog();
                Intrinsics.checkNotNull(dialog2, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                appLockBottomSheetFragment.setupFullHeight((BottomSheetDialog) dialog2, Resources.getSystem().getDisplayMetrics().heightPixels);
                return;
            }
            if (i10 != 4) {
                return;
            }
            Dialog dialog3 = AppLockBottomSheetFragment.this.getDialog();
            if (dialog3 != null) {
                Window window5 = dialog3.getWindow();
                if (window5 != null) {
                    window5.setStatusBarColor(0);
                }
                Window window6 = dialog3.getWindow();
                if (window6 != null) {
                    window6.addFlags(Integer.MIN_VALUE);
                }
                Window window7 = dialog3.getWindow();
                if (window7 != null && (decorView2 = window7.getDecorView()) != null) {
                    decorView2.setSystemUiVisibility(VaiTyLF.eszJ2B0a.eszJ2B0a() ? 0 : 8192);
                }
                Window window8 = dialog3.getWindow();
                if (window8 != null && (viewFindViewById2 = window8.findViewById(g13xi.W7Cnq5.design_bottom_sheet)) != null) {
                    viewFindViewById2.setBackgroundResource(R.color.transparent);
                }
            }
            if (AppLockBottomSheetFragment.this.bottomSheetPreviousHeight != null) {
                AppLockBottomSheetFragment appLockBottomSheetFragment2 = AppLockBottomSheetFragment.this;
                Dialog dialog4 = appLockBottomSheetFragment2.getDialog();
                Intrinsics.checkNotNull(dialog4, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialog4;
                Integer num = AppLockBottomSheetFragment.this.bottomSheetPreviousHeight;
                appLockBottomSheetFragment2.setupFullHeight(bottomSheetDialog, num != null ? num.intValue() : 0);
                AppLockBottomSheetFragment.this.guidelineAnimator(0.02f, true);
            }
        }
    }

    public AppLockBottomSheetFragment() {
        Boolean bool = Boolean.FALSE;
        this.isNewSignup = bool;
        this.isFragmentNotSkippable = bool;
        this.sendOnDismissEvent = true;
        this.behaviourCallback = new RFQ3AA8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getGuidelinePercentAccordingToScreen(int bottomSheetHeight) {
        float f10 = (Resources.getSystem().getDisplayMetrics().heightPixels - bottomSheetHeight) / Resources.getSystem().getDisplayMetrics().heightPixels;
        if (f10 >= 0.15f || f10 == 0.0f) {
            f10 = 0.15f;
        }
        guidelineAnimator$default(this, f10, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void guidelineAnimator(float end, boolean isCollapsing) {
        ValueAnimator valueAnimatorOfFloat = isCollapsing ? ValueAnimator.ofFloat(0.15f, end) : ValueAnimator.ofFloat(0.0f, end);
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(1000L);
        }
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.oauth.fragment.RFQ3AA8
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    AppLockBottomSheetFragment.guidelineAnimator$lambda$3(this.eszJ2B0a, valueAnimator);
                }
            });
        }
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.start();
        }
    }

    public static /* synthetic */ void guidelineAnimator$default(AppLockBottomSheetFragment appLockBottomSheetFragment, float f10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        appLockBottomSheetFragment.guidelineAnimator(f10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void guidelineAnimator$lambda$3(AppLockBottomSheetFragment appLockBottomSheetFragment, ValueAnimator valueAnimator) {
        Guideline guideline;
        Guideline guideline2;
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        p385mg.XbU7b xbU7b = appLockBottomSheetFragment.binding;
        ViewGroup.LayoutParams layoutParams = (xbU7b == null || (guideline2 = xbU7b.pz7TsV) == null) ? null : guideline2.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            layoutParams2.eLbhX59K = ((Float) animatedValue).floatValue();
        }
        p385mg.XbU7b xbU7b2 = appLockBottomSheetFragment.binding;
        if (xbU7b2 == null || (guideline = xbU7b2.pz7TsV) == null) {
            return;
        }
        guideline.setLayoutParams(layoutParams2);
    }

    @JvmStatic
    public static final AppLockBottomSheetFragment newInstance(Bundle bundle) {
        return INSTANCE.eszJ2B0a(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    public static final void onCreateDialog$lambda$0(BottomSheetDialog bottomSheetDialog, AppLockBottomSheetFragment appLockBottomSheetFragment, DialogInterface dialogInterface) {
        boolean z10;
        Boolean bool = appLockBottomSheetFragment.isFragmentNotSkippable;
        if (bool != null ? bool.booleanValue() : false) {
            z10 = false;
        } else {
            Boolean bool2 = appLockBottomSheetFragment.isNewSignup;
            if (bool2 != null ? bool2.booleanValue() : false) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        bottomSheetDialog.setCanceledOnTouchOutside(z10);
        Window window = bottomSheetDialog.getWindow();
        View viewFindViewById = window != null ? window.findViewById(g13xi.W7Cnq5.design_bottom_sheet) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
        }
        BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog.getBehavior();
        appLockBottomSheetFragment.bottomSheetBehaviour = behavior;
        if (behavior != null) {
            behavior.setHideable(false);
        }
        BottomSheetBehavior<?> bottomSheetBehavior = appLockBottomSheetFragment.bottomSheetBehaviour;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setPeekHeight((viewFindViewById != null ? viewFindViewById.getHeight() : 0) - ((int) (((double) (viewFindViewById != null ? viewFindViewById.getHeight() : 0)) * 0.01d)));
        }
        BottomSheetBehavior<?> bottomSheetBehavior2 = appLockBottomSheetFragment.bottomSheetBehaviour;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.setHalfExpandedRatio(0.7f);
        }
        BottomSheetBehavior<?> bottomSheetBehavior3 = appLockBottomSheetFragment.bottomSheetBehaviour;
        if (bottomSheetBehavior3 != null) {
            bottomSheetBehavior3.setDraggable(true);
        }
        BottomSheetBehavior<?> bottomSheetBehavior4 = appLockBottomSheetFragment.bottomSheetBehaviour;
        if (bottomSheetBehavior4 != null) {
            bottomSheetBehavior4.addBottomSheetCallback(appLockBottomSheetFragment.behaviourCallback);
        }
    }

    private final void openReadMoreLink() {
        boolean z10 = this.isDeviceLockSet;
        sendGAEvent$default(this, z10 ? "activate_app_lock_readmore_clicked" : "set_app_lock_readmore_clicked", null, z10 ? "/activate_app_lock" : "/set_app_lock", 2, null);
        Context context = getContext();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) OauthWebViewActivity.class);
            intent.putExtra("webview_url", "https://paytm.com/blog/paytm-help/enable-paytm-app-security-shield/");
            intent.putExtra("webview_title", getResources().getString(p261ig.NUIvmoc.lbl_read_more));
            context.startActivity(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendGAEvent$default(AppLockBottomSheetFragment appLockBottomSheetFragment, String str, ArrayList arrayList, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            String str3 = appLockBottomSheetFragment.previousScreen;
            if (str3 == null) {
                str3 = "";
            }
            arrayList = CollectionsKt.arrayListOf(str3);
        }
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        appLockBottomSheetFragment.sendGAEvent(str, arrayList, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupFullHeight(BottomSheetDialog bottomSheetDialog, int newHeight) {
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (frameLayout != null) {
            slideView(frameLayout, frameLayout.getHeight(), newHeight);
        }
    }

    private final void slideView(final View view, int currentHeight, int newHeight) {
        ValueAnimator duration = ValueAnimator.ofInt(currentHeight, newHeight).setDuration(500L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.oauth.fragment.AAnYcst
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppLockBottomSheetFragment.slideView$lambda$2(view, valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.play(duration);
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void slideView$lambda$2(View view, ValueAnimator it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Object animatedValue = it2.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        view.getLayoutParams().height = ((Integer) animatedValue).intValue();
        view.requestLayout();
    }

    public final void initViews() {
        ProgressViewButton progressViewButton;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        ProgressViewButton progressViewButton2;
        TextView textView5;
        if (this.isDeviceLockSet) {
            p385mg.XbU7b xbU7b = this.binding;
            if (xbU7b != null && (textView5 = xbU7b.dNE3s) != null) {
                textView5.setText(getString(p261ig.NUIvmoc.lbl_secure_paytm_using_existing_phone_lock));
            }
            p385mg.XbU7b xbU7b2 = this.binding;
            if (xbU7b2 != null && (progressViewButton2 = xbU7b2.zYD7SXW6) != null) {
                progressViewButton2.setButtonText(getString(p261ig.NUIvmoc.enable_paytm_security_shield));
            }
            p385mg.XbU7b xbU7b3 = this.binding;
            if (xbU7b3 != null && (textView4 = xbU7b3.i2VlO) != null) {
                textView4.setText(getString(p261ig.NUIvmoc.lbl_secure_paytm_with_screen_lock));
            }
        } else {
            p385mg.XbU7b xbU7b4 = this.binding;
            if (xbU7b4 != null && (progressViewButton = xbU7b4.zYD7SXW6) != null) {
                progressViewButton.setButtonText(getString(p261ig.NUIvmoc.lbl_enable_device_lock));
            }
        }
        p385mg.XbU7b xbU7b5 = this.binding;
        int i10 = 8;
        boolean z10 = false;
        if (xbU7b5 != null && (textView3 = xbU7b5.zigsCJW) != null) {
            textView3.setVisibility(p261ig.LNd998w.bsO5Vo().k3b39g5() ? 0 : 8);
        }
        p385mg.XbU7b xbU7b6 = this.binding;
        if (xbU7b6 != null && (textView2 = xbU7b6.dNE3s) != null) {
            textView2.setMovementMethod(new ScrollingMovementMethod());
        }
        p385mg.XbU7b xbU7b7 = this.binding;
        if (xbU7b7 != null && (textView = xbU7b7.ca3iT) != null) {
            Boolean bool = this.isNewSignup;
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2) && !Intrinsics.areEqual(this.isFragmentNotSkippable, bool2)) {
                i10 = 0;
            }
            textView.setVisibility(i10);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            Boolean bool3 = this.isFragmentNotSkippable;
            if (!(bool3 != null ? bool3.booleanValue() : false)) {
                Boolean bool4 = this.isNewSignup;
                if (!(bool4 != null ? bool4.booleanValue() : false)) {
                    z10 = true;
                }
            }
            dialog.setCancelable(z10);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        TextView textView;
        TextView textView2;
        Bundle arguments = getArguments();
        int i10 = arguments != null ? arguments.getInt("request_code") : 0;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i11 = p261ig.VI3TfJlk.btnActivate;
        if (numValueOf == null || numValueOf.intValue() != i11) {
            int i12 = p261ig.VI3TfJlk.tvSkip;
            if (numValueOf == null || numValueOf.intValue() != i12) {
                int i13 = p261ig.VI3TfJlk.tvReadMore;
                if (numValueOf != null && numValueOf.intValue() == i13) {
                    openReadMoreLink();
                    return;
                }
                return;
            }
            OAuthPreferenceHelper.eszJ2B0a.gOqrBax(false);
            MY3jR mY3jR = this.listener;
            if (mY3jR != null) {
                mY3jR.eszJ2B0a();
            }
            sendGAEvent$default(this, "do_later_clicked", null, this.isDeviceLockSet ? "/activate_app_lock" : "/set_app_lock", 2, null);
            net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.yiLiUsMh(false, true, true);
            if (i10 > 0) {
                aedbszp.MY3jR.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).zDWsfFRp(new Intent("net.one97.paytm.action.APP_LOCK_DISCARD"));
            }
            this.sendOnDismissEvent = false;
            dismissAllowingStateLoss();
            return;
        }
        if (this.isDeviceLockSet) {
            sendGAEvent$default(this, "activate_app_lock_clicked", null, "/activate_app_lock", 2, null);
            net.one97.paytm.oauth.utils.HicDZW hicDZW = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a;
            FragmentActivity activity = getActivity();
            if (i10 == 0) {
                i10 = 2002;
            }
            int i14 = i10;
            String string = getString(p261ig.NUIvmoc.enable_paytm_security_shield);
            String str = this.sourceNthAppLaunchOrAppLogin;
            String str2 = str == null ? "" : str;
            p385mg.XbU7b xbU7b = this.binding;
            net.one97.paytm.oauth.utils.HicDZW.rtsRj(hicDZW, activity, i14, "activate", false, false, null, true, string, null, str2, Boolean.valueOf((xbU7b == null || (textView2 = xbU7b.ca3iT) == null || textView2.getVisibility() != 0) ? false : true), null, null, null, 14648, null);
        } else {
            sendGAEvent$default(this, "set_app_lock_clicked", null, "/set_app_lock", 2, null);
            net.one97.paytm.oauth.utils.HicDZW hicDZW2 = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a;
            FragmentActivity activity2 = getActivity();
            if (i10 == 0) {
                i10 = 2003;
            }
            int i15 = i10;
            String str3 = this.sourceNthAppLaunchOrAppLogin;
            String str4 = str3 == null ? "" : str3;
            p385mg.XbU7b xbU7b2 = this.binding;
            net.one97.paytm.oauth.utils.HicDZW.rtsRj(hicDZW2, activity2, i15, CJRConstants.KEY_ACTION_SET, false, false, null, true, null, null, str4, Boolean.valueOf((xbU7b2 == null || (textView = xbU7b2.ca3iT) == null || textView.getVisibility() != 0) ? false : true), null, null, null, 14776, null);
        }
        this.sendOnDismissEvent = false;
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, VaiTyLF.eszJ2B0a.eLbhX59K());
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        final BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.oauth.fragment.MY3jR
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppLockBottomSheetFragment.onCreateDialog$lambda$0(bottomSheetDialog, this, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        p385mg.XbU7b xbU7bELbhX59K = p385mg.XbU7b.eLbhX59K(inflater, container, false);
        this.binding = xbU7bELbhX59K;
        if (xbU7bELbhX59K != null) {
            return xbU7bELbhX59K.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        M7.U080F.eszJ2B0a.n84TFkA9();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (this.sendOnDismissEvent) {
            MY3jR mY3jR = this.listener;
            if (mY3jR != null) {
                mY3jR.eszJ2B0a();
            }
            boolean z10 = this.isDeviceLockSet;
            sendGAEvent$default(this, z10 ? "activate_app_lock_homescreen_clicked" : "set_app_lock_homescreen_clicked", null, z10 ? "/activate_app_lock" : "/set_app_lock", 2, null);
        }
        super.onDismiss(dialog);
    }

    public final void setDialogListener(MY3jR listener) {
        this.listener = listener;
    }

    public final void setListeners() {
        TextView textView;
        TextView textView2;
        ProgressViewButton progressViewButton;
        p385mg.XbU7b xbU7b = this.binding;
        if (xbU7b != null && (progressViewButton = xbU7b.zYD7SXW6) != null) {
            progressViewButton.setOnClickListener(this);
        }
        p385mg.XbU7b xbU7b2 = this.binding;
        if (xbU7b2 != null && (textView2 = xbU7b2.ca3iT) != null) {
            textView2.setOnClickListener(this);
        }
        p385mg.XbU7b xbU7b3 = this.binding;
        if (xbU7b3 == null || (textView = xbU7b3.zigsCJW) == null) {
            return;
        }
        textView.setOnClickListener(this);
    }

    private final void sendGAEvent(String action, ArrayList<String> labels, String screenName) {
        TextView textView;
        String str = this.isDeviceLockSet ? "activate_app_lock" : "set_app_lock";
        if (!StringsKt.equals(action, "do_later_clicked", true)) {
            String str2 = this.sourceNthAppLaunchOrAppLogin;
            if (str2 == null) {
                str2 = "";
            }
            labels.add(str2);
            p385mg.XbU7b xbU7b = this.binding;
            labels.add((xbU7b == null || (textView = xbU7b.ca3iT) == null || textView.getVisibility() != 0) ? "mandatory" : "skippable");
        }
        p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), getContext(), str, action, labels, null, screenName, jGfEYZZVjlBl.bTIkiXhNS, null, 128, null);
    }

    @Override // net.one97.paytm.oauth.fragment.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        String string;
        Boolean boolValueOf;
        String string2;
        super.onActivityCreated(savedInstanceState);
        net.one97.paytm.oauth.utils.HicDZW hicDZW = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.isDeviceLockSet = hicDZW.mK94T(contextRequireContext);
        Bundle arguments = getArguments();
        Boolean boolValueOf2 = null;
        if (arguments != null) {
            string = arguments.getString("previous_screen");
        } else {
            string = null;
        }
        this.previousScreen = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            boolValueOf = Boolean.valueOf(arguments2.getBoolean(tqdchUKWAvwgVj.IFKWEFg));
        } else {
            boolValueOf = null;
        }
        this.isNewSignup = boolValueOf;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            boolValueOf2 = Boolean.valueOf(arguments3.getBoolean("is_security_shield_dialog_not_skippable"));
        }
        this.isFragmentNotSkippable = boolValueOf2;
        if (Intrinsics.areEqual(this.isNewSignup, Boolean.TRUE)) {
            string2 = "signup";
        } else {
            Bundle arguments4 = getArguments();
            if (arguments4 == null || (string2 = arguments4.getString("dialog_source_nth_app_launch_or_login")) == null) {
                string2 = "login";
            }
        }
        this.sourceNthAppLaunchOrAppLogin = string2;
        initViews();
        setListeners();
        if (this.isDeviceLockSet) {
            sendGAEvent$default(this, "activate_app_lock_popup_loaded", null, "/activate_app_lock", 2, null);
        } else {
            sendGAEvent$default(this, "set_app_lock_popup_loaded", null, "/set_app_lock", 2, null);
        }
    }
}
