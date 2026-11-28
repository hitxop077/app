package androidx.compose.ui.platform;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FgkUs1 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ androidx.lifecycle.VI3TfJlk $lifecycle;
        final /* synthetic */ androidx.lifecycle.XR9Xco $observer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.lifecycle.VI3TfJlk vI3TfJlk, androidx.lifecycle.XR9Xco xR9Xco) {
            super(0);
            this.$lifecycle = vI3TfJlk;
            this.$observer = xR9Xco;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m237invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m237invoke() {
            this.$lifecycle.zDWsfFRp(this.$observer);
        }
    }

    public static final Function0 eLbhX59K(final AbstractComposeView abstractComposeView, androidx.lifecycle.VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk.aXYSYCVY().compareTo(androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED) > 0) {
            androidx.lifecycle.XR9Xco xR9Xco = new androidx.lifecycle.XR9Xco() { // from class: androidx.compose.ui.platform.XVd5q
                @Override // androidx.lifecycle.XR9Xco
                public final void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
                    FgkUs1.zDWsfFRp(abstractComposeView, rkdvoZ, mY3jR);
                }
            };
            vI3TfJlk.eszJ2B0a(xR9Xco);
            return new MY3jR(vI3TfJlk, xR9Xco);
        }
        throw new IllegalStateException(("Cannot configure " + abstractComposeView + " to disposeComposition at Lifecycle ON_DESTROY: " + vI3TfJlk + "is already destroyed").toString());
    }

    public static final void zDWsfFRp(AbstractComposeView abstractComposeView, androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
        if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY) {
            abstractComposeView.disposeComposition();
        }
    }
}
