package net.one97.paytm.design.element;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.controllers.RiveFileController;
import app.rive.runtime.kotlin.core.Alignment;
import app.rive.runtime.kotlin.core.Fit;
import app.rive.runtime.kotlin.core.Loop;
import app.rive.runtime.kotlin.core.PlayableInstance;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007*\u0001E\b\u0007\u0018\u0000 I2\u00020\u0001:\u0001JB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJq\u0010\u001c\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\r2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\rH\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010\u001fJ\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\u001fJ\u000f\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010\u001fJ\u000f\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010\u001fR\u0018\u0010+\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00107\u001a\u0002028\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u00104R\u001e\u0010<\u001a\n\u0012\u0004\u0012\u000209\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006K"}, d2 = {"Lnet/one97/paytm/design/element/PaytmRiveAnimationView;", "Lapp/rive/runtime/kotlin/RiveAnimationView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lapp/rive/runtime/kotlin/controllers/RiveFileController$Listener;", "listener", "", "registerListener", "(Lapp/rive/runtime/kotlin/controllers/RiveFileController$Listener;)V", "", "highResId", "lowResId", "", "artboardName", "animationName", "stateMachineName", "", SFConstants.AUTO_PLAY, "Lapp/rive/runtime/kotlin/core/Fit;", "fit", "Lapp/rive/runtime/kotlin/core/Alignment;", "alignment", "Lapp/rive/runtime/kotlin/core/Loop;", SFConstants.LOOP, "setRiveResourceId", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLapp/rive/runtime/kotlin/core/Fit;Lapp/rive/runtime/kotlin/core/Alignment;Lapp/rive/runtime/kotlin/core/Loop;)V", "onDetachedFromWindow", "()V", "Landroid/view/View;", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "zPJpxWz", "qLLw0g", "q1ORKN", "uTIfLNK0", "njNibPNp", "Lapp/rive/runtime/kotlin/controllers/RiveFileController$Listener;", "riveAnimationListener", "vo5p9AUA", "Ljava/lang/String;", "animFileName", "gmzPK", "Z", "isJankTraceStarted", "", "zYD7SXW6", "J", "lastJankStatsTime", "xINpNt2d", "debounceInterval", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "fdmP9GD", "Ljava/lang/ref/WeakReference;", "activityRef", "LE7/MY3jR;", "vskcqLTQ", "LE7/MY3jR;", "jankTrace", "LE7/MY3jR$RFQ3AA8;", "pz7TsV", "LE7/MY3jR$RFQ3AA8;", "jankTracker", "net/one97/paytm/design/element/PaytmRiveAnimationView$RFQ3AA8", "dNE3s", "Lnet/one97/paytm/design/element/PaytmRiveAnimationView$RFQ3AA8;", "internalListener", "i2VlO", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmRiveAnimationView extends RiveAnimationView {
    public static final int zigsCJW = 8;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final RFQ3AA8 internalListener;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public WeakReference activityRef;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isJankTraceStarted;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RiveFileController.Listener riveAnimationListener;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public E7.MY3jR.RFQ3AA8 jankTracker;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String animFileName;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public E7.MY3jR jankTrace;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final long debounceInterval;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public long lastJankStatsTime;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements H7.MY3jR {
        public AAnYcst() {
        }

        @Override // H7.MY3jR
        public void eszJ2B0a(String componentId, I7.MY3jR jankData) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(jankData, "jankData");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - PaytmRiveAnimationView.this.lastJankStatsTime < PaytmRiveAnimationView.this.debounceInterval) {
                return;
            }
            PaytmRiveAnimationView.this.lastJankStatsTime = jCurrentTimeMillis;
            if (jankData.eLbhX59K() > 0) {
                int iAXYSYCVY = (jankData.aXYSYCVY() / jankData.eLbhX59K()) * 100;
                Tc.MY3jR.C0190MY3jR c0190MY3jRIvfTYNl = Tc.MY3jR.qLLw0g.eszJ2B0a("jank_stats").ivfTYNl("RIVE");
                String str = PaytmRiveAnimationView.this.animFileName;
                if (str == null) {
                    str = "";
                }
                Tc.MY3jR mY3jREszJ2B0a = c0190MY3jRIvfTYNl.aXYSYCVY(str).eLbhX59K(jankData.eLbhX59K()).zDWsfFRp(jankData.aXYSYCVY()).osx7Pl0E(jankData.eszJ2B0a()).dUI84(iAXYSYCVY).eszJ2B0a();
                Tc.AAnYcst aAnYcstEszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                if (aAnYcstEszJ2B0a != null) {
                    aAnYcstEszJ2B0a.ivfTYNl(mY3jREszJ2B0a);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RiveFileController.Listener {
        public RFQ3AA8() {
        }

        @Override // app.rive.runtime.kotlin.controllers.RiveFileController.Listener
        public void notifyAdvance(float f10) {
            RiveFileController.Listener.DefaultImpls.notifyAdvance(this, f10);
        }

        @Override // app.rive.runtime.kotlin.controllers.RiveFileController.Listener
        public void notifyLoop(PlayableInstance animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            PaytmRiveAnimationView.this.q1ORKN();
            RiveFileController.Listener listener = PaytmRiveAnimationView.this.riveAnimationListener;
            if (listener != null) {
                listener.notifyLoop(animation);
            }
        }

        @Override // app.rive.runtime.kotlin.controllers.RiveFileController.Listener
        public void notifyPause(PlayableInstance animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            PaytmRiveAnimationView.this.uTIfLNK0();
            RiveFileController.Listener listener = PaytmRiveAnimationView.this.riveAnimationListener;
            if (listener != null) {
                listener.notifyPause(animation);
            }
        }

        @Override // app.rive.runtime.kotlin.controllers.RiveFileController.Listener
        public void notifyPlay(PlayableInstance animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            PaytmRiveAnimationView.this.q1ORKN();
            RiveFileController.Listener listener = PaytmRiveAnimationView.this.riveAnimationListener;
            if (listener != null) {
                listener.notifyPlay(animation);
            }
        }

        @Override // app.rive.runtime.kotlin.controllers.RiveFileController.Listener
        public void notifyStateChanged(String stateMachineName, String stateName) {
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateName, "stateName");
            RiveFileController.Listener listener = PaytmRiveAnimationView.this.riveAnimationListener;
            if (listener != null) {
                listener.notifyStateChanged(stateMachineName, stateName);
            }
        }

        @Override // app.rive.runtime.kotlin.controllers.RiveFileController.Listener
        public void notifyStop(PlayableInstance animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            PaytmRiveAnimationView.this.uTIfLNK0();
            RiveFileController.Listener listener = PaytmRiveAnimationView.this.riveAnimationListener;
            if (listener != null) {
                listener.notifyStop(animation);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmRiveAnimationView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void setRiveResourceId$default(PaytmRiveAnimationView paytmRiveAnimationView, int i10, Integer num, String str, String str2, String str3, boolean z10, Fit fit, Alignment alignment, Loop loop, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            num = null;
        }
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        if ((i11 & 16) != 0) {
            str3 = null;
        }
        if ((i11 & 32) != 0) {
            z10 = false;
        }
        if ((i11 & 64) != 0) {
            fit = Fit.CONTAIN;
        }
        if ((i11 & 128) != 0) {
            alignment = Alignment.CENTER;
        }
        if ((i11 & 256) != 0) {
            loop = Loop.AUTO;
        }
        paytmRiveAnimationView.setRiveResourceId(i10, num, str, str2, str3, z10, fit, alignment, loop);
    }

    @Override // app.rive.runtime.kotlin.RiveAnimationView, app.rive.runtime.kotlin.RiveTextureView, android.view.View
    public void onDetachedFromWindow() {
        zPJpxWz();
        super.onDetachedFromWindow();
    }

    @Override // app.rive.runtime.kotlin.RiveTextureView, android.view.TextureView, android.view.View
    public void onVisibilityChanged(View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (visibility == 4 || visibility == 8) {
            uTIfLNK0();
        }
    }

    public final void q1ORKN() {
        if (this.isJankTraceStarted) {
            return;
        }
        this.isJankTraceStarted = true;
        E7.MY3jR.RFQ3AA8 rfq3aa8 = this.jankTracker;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a();
        }
    }

    public final void qLLw0g() {
        Activity activity;
        WeakReference weakReference = this.activityRef;
        if (weakReference == null || (activity = (Activity) weakReference.get()) == null) {
            return;
        }
        E7.MY3jR mY3jREszJ2B0a = E7.MY3jR.eszJ2B0a.eszJ2B0a().aXYSYCVY(activity).zDWsfFRp(new AAnYcst()).eLbhX59K(true).eszJ2B0a();
        this.jankTrace = mY3jREszJ2B0a;
        if (mY3jREszJ2B0a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jankTrace");
            mY3jREszJ2B0a = null;
        }
        this.jankTracker = mY3jREszJ2B0a.aXYSYCVY(RiveAnimationView.TAG);
    }

    public final void setRiveResourceId(int i10) {
        setRiveResourceId$default(this, i10, null, null, null, null, false, null, null, null, 510, null);
    }

    public final void uTIfLNK0() {
        E7.MY3jR.RFQ3AA8 rfq3aa8;
        if (this.isJankTraceStarted && (rfq3aa8 = this.jankTracker) != null) {
            rfq3aa8.aXYSYCVY();
        }
        this.isJankTraceStarted = false;
    }

    public final void zPJpxWz() {
        E7.MY3jR mY3jR = null;
        this.riveAnimationListener = null;
        WeakReference weakReference = this.activityRef;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.activityRef = null;
        E7.MY3jR mY3jR2 = this.jankTrace;
        if (mY3jR2 != null) {
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jankTrace");
            } else {
                mY3jR = mY3jR2;
            }
            mY3jR.eszJ2B0a();
        }
    }

    public /* synthetic */ PaytmRiveAnimationView(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // app.rive.runtime.kotlin.RiveAnimationView, app.rive.runtime.kotlin.Observable
    public void registerListener(RiveFileController.Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.riveAnimationListener = listener;
    }

    public final void setRiveResourceId(int i10, Integer num) {
        setRiveResourceId$default(this, i10, num, null, null, null, false, null, null, null, 508, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmRiveAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.debounceInterval = 100L;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        this.internalListener = rfq3aa8;
        super.registerListener((RiveFileController.Listener) rfq3aa8);
        if (context instanceof Activity) {
            this.activityRef = new WeakReference(context);
        }
        Tc.AAnYcst aAnYcstEszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
        if (aAnYcstEszJ2B0a == null || !aAnYcstEszJ2B0a.eszJ2B0a("isRiveJankEnabled", false)) {
            return;
        }
        qLLw0g();
    }

    public final void setRiveResourceId(int i10, Integer num, String str) {
        setRiveResourceId$default(this, i10, num, str, null, null, false, null, null, null, 504, null);
    }

    public final void setRiveResourceId(int i10, Integer num, String str, String str2) {
        setRiveResourceId$default(this, i10, num, str, str2, null, false, null, null, null, 496, null);
    }

    public final void setRiveResourceId(int i10, Integer num, String str, String str2, String str3) {
        setRiveResourceId$default(this, i10, num, str, str2, str3, false, null, null, null, 480, null);
    }

    public final void setRiveResourceId(int i10, Integer num, String str, String str2, String str3, boolean z10) {
        setRiveResourceId$default(this, i10, num, str, str2, str3, z10, null, null, null, 448, null);
    }

    public final void setRiveResourceId(int i10, Integer num, String str, String str2, String str3, boolean z10, Fit fit) {
        Intrinsics.checkNotNullParameter(fit, "fit");
        setRiveResourceId$default(this, i10, num, str, str2, str3, z10, fit, null, null, 384, null);
    }

    public final void setRiveResourceId(int i10, Integer num, String str, String str2, String str3, boolean z10, Fit fit, Alignment alignment) {
        Intrinsics.checkNotNullParameter(fit, "fit");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        setRiveResourceId$default(this, i10, num, str, str2, str3, z10, fit, alignment, null, 256, null);
    }

    public final void setRiveResourceId(int highResId, Integer lowResId, String artboardName, String animationName, String stateMachineName, boolean autoplay, Fit fit, Alignment alignment, Loop loop) {
        Intrinsics.checkNotNullParameter(fit, "fit");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(loop, "loop");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iIntValue = (lowResId == null || p763z6.AAnYcst.Provider.eszJ2B0a() != p763z6.AAnYcst.LOW) ? highResId : lowResId.intValue();
        setRiveResource(iIntValue, artboardName, animationName, stateMachineName, autoplay, false, fit, alignment, loop);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        String resourceEntryName = getResources().getResourceEntryName(iIntValue);
        Intrinsics.checkNotNullExpressionValue(resourceEntryName, "getResourceEntryName(...)");
        this.animFileName = StringsKt.replace$default(resourceEntryName, "R.raw.", "", false, 4, (Object) null);
        Tc.MY3jR.C0190MY3jR c0190MY3jRIvfTYNl = Tc.MY3jR.qLLw0g.eszJ2B0a("load_time").ivfTYNl("RIVE");
        String str = this.animFileName;
        if (str == null) {
            str = "";
        }
        Tc.MY3jR mY3jREszJ2B0a = c0190MY3jRIvfTYNl.aXYSYCVY(str).dUI84(jCurrentTimeMillis2).eszJ2B0a();
        Tc.AAnYcst aAnYcstEszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
        if (aAnYcstEszJ2B0a != null) {
            aAnYcstEszJ2B0a.ivfTYNl(mY3jREszJ2B0a);
        }
    }
}
