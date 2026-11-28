package net.one97.storefront.widgets.component.interstitial;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.N1vNRFSd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ%\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0003R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lnet/one97/storefront/widgets/component/interstitial/InterstitialRenderDelay;", "", "<init>", "()V", "", "clearObserver", "", "isPending", "()Z", "isCancelled", "Landroidx/fragment/app/FragmentActivity;", "activity", "", "delayMs", "Ljava/lang/Runnable;", "onShow", "schedule", "(Landroidx/fragment/app/FragmentActivity;JLjava/lang/Runnable;)Z", DirectFormItemType.CANCEL, "complete", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "pendingRunnable", "Ljava/lang/Runnable;", "Landroidx/lifecycle/N1vNRFSd;", "lifecycleObserver", "Landroidx/lifecycle/N1vNRFSd;", "boundActivity", "Landroidx/fragment/app/FragmentActivity;", "pending", "Z", "cancelled", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InterstitialRenderDelay {
    public static final int $stable = 8;
    private FragmentActivity boundActivity;
    private boolean cancelled;
    private N1vNRFSd lifecycleObserver;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private boolean pending;
    private Runnable pendingRunnable;

    private final void clearObserver() {
        FragmentActivity fragmentActivity;
        VI3TfJlk lifecycle;
        N1vNRFSd n1vNRFSd = this.lifecycleObserver;
        if (n1vNRFSd != null && (fragmentActivity = this.boundActivity) != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.zDWsfFRp(n1vNRFSd);
        }
        this.lifecycleObserver = null;
        this.boundActivity = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void schedule$lambda$0(InterstitialRenderDelay interstitialRenderDelay, FragmentActivity fragmentActivity, Runnable runnable) {
        interstitialRenderDelay.pendingRunnable = null;
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            interstitialRenderDelay.cancel();
        } else if (fragmentActivity.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.RESUMED)) {
            runnable.run();
        } else {
            interstitialRenderDelay.cancel();
        }
    }

    public final void cancel() {
        boolean z10 = this.pending;
        Runnable runnable = this.pendingRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        this.pendingRunnable = null;
        this.pending = false;
        if (z10) {
            this.cancelled = true;
        }
        clearObserver();
    }

    public final void complete() {
        Runnable runnable = this.pendingRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        this.pendingRunnable = null;
        this.pending = false;
        clearObserver();
    }

    /* JADX INFO: renamed from: isCancelled, reason: from getter */
    public final boolean getCancelled() {
        return this.cancelled;
    }

    /* JADX INFO: renamed from: isPending, reason: from getter */
    public final boolean getPending() {
        return this.pending;
    }

    public final boolean schedule(final FragmentActivity activity, long delayMs, final Runnable onShow) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        if (this.pending) {
            return false;
        }
        this.cancelled = false;
        this.pending = true;
        this.boundActivity = activity;
        N1vNRFSd n1vNRFSd = new N1vNRFSd() { // from class: net.one97.storefront.widgets.component.interstitial.InterstitialRenderDelay$schedule$observer$1
            @Override // androidx.lifecycle.N1vNRFSd
            public /* bridge */ /* synthetic */ void onCreate(RkdvoZ rkdvoZ) {
                super.onCreate(rkdvoZ);
            }

            @Override // androidx.lifecycle.N1vNRFSd
            public void onDestroy(RkdvoZ owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.this$0.cancel();
            }

            @Override // androidx.lifecycle.N1vNRFSd
            public void onPause(RkdvoZ owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.this$0.cancel();
            }

            @Override // androidx.lifecycle.N1vNRFSd
            public /* bridge */ /* synthetic */ void onResume(RkdvoZ rkdvoZ) {
                super.onResume(rkdvoZ);
            }

            @Override // androidx.lifecycle.N1vNRFSd
            public /* bridge */ /* synthetic */ void onStart(RkdvoZ rkdvoZ) {
                super.onStart(rkdvoZ);
            }

            @Override // androidx.lifecycle.N1vNRFSd
            public /* bridge */ /* synthetic */ void onStop(RkdvoZ rkdvoZ) {
                super.onStop(rkdvoZ);
            }
        };
        this.lifecycleObserver = n1vNRFSd;
        activity.getLifecycle().eszJ2B0a(n1vNRFSd);
        Runnable runnable = new Runnable() { // from class: net.one97.storefront.widgets.component.interstitial.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                InterstitialRenderDelay.schedule$lambda$0(this.njNibPNp, activity, onShow);
            }
        };
        this.pendingRunnable = runnable;
        this.mainHandler.postDelayed(runnable, delayMs);
        return true;
    }
}
