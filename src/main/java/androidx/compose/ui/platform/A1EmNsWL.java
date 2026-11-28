package androidx.compose.ui.platform;

import android.view.View;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface A1EmNsWL {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();

        public final A1EmNsWL eszJ2B0a() {
            return RFQ3AA8.aXYSYCVY;
        }
    }

    Function0 eszJ2B0a(AbstractComposeView abstractComposeView);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class LNd998w implements A1EmNsWL {
        public final androidx.lifecycle.VI3TfJlk aXYSYCVY;

        public LNd998w(androidx.lifecycle.VI3TfJlk vI3TfJlk) {
            this.aXYSYCVY = vI3TfJlk;
        }

        @Override // androidx.compose.ui.platform.A1EmNsWL
        public Function0 eszJ2B0a(AbstractComposeView abstractComposeView) {
            return FgkUs1.eLbhX59K(abstractComposeView, this.aXYSYCVY);
        }

        public LNd998w(androidx.lifecycle.RkdvoZ rkdvoZ) {
            this(rkdvoZ.getLifecycle());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst implements A1EmNsWL {
        public static final AAnYcst aXYSYCVY = new AAnYcst();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ ViewOnAttachStateChangeListenerC0528AAnYcst $listener;
            final /* synthetic */ AbstractComposeView $view;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AbstractComposeView abstractComposeView, ViewOnAttachStateChangeListenerC0528AAnYcst viewOnAttachStateChangeListenerC0528AAnYcst) {
                super(0);
                this.$view = abstractComposeView;
                this.$listener = viewOnAttachStateChangeListenerC0528AAnYcst;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m224invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m224invoke() {
                this.$view.removeOnAttachStateChangeListener(this.$listener);
            }
        }

        @Override // androidx.compose.ui.platform.A1EmNsWL
        public Function0 eszJ2B0a(AbstractComposeView abstractComposeView) {
            ViewOnAttachStateChangeListenerC0528AAnYcst viewOnAttachStateChangeListenerC0528AAnYcst = new ViewOnAttachStateChangeListenerC0528AAnYcst(abstractComposeView);
            abstractComposeView.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0528AAnYcst);
            return new MY3jR(abstractComposeView, viewOnAttachStateChangeListenerC0528AAnYcst);
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.A1EmNsWL$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class ViewOnAttachStateChangeListenerC0528AAnYcst implements View.OnAttachStateChangeListener {
            public final /* synthetic */ AbstractComposeView njNibPNp;

            public ViewOnAttachStateChangeListenerC0528AAnYcst(AbstractComposeView abstractComposeView) {
                this.njNibPNp = abstractComposeView;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                this.njNibPNp.disposeComposition();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class N1vNRFSd implements A1EmNsWL {
        public static final N1vNRFSd aXYSYCVY = new N1vNRFSd();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function0 {
            final /* synthetic */ Ref.ObjectRef<Function0<Unit>> $disposer;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(Ref.ObjectRef<Function0<Unit>> objectRef) {
                super(0);
                this.$disposer = objectRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m225invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m225invoke() {
                this.$disposer.element.invoke();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ RFQ3AA8 $listener;
            final /* synthetic */ AbstractComposeView $view;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AbstractComposeView abstractComposeView, RFQ3AA8 rfq3aa8) {
                super(0);
                this.$view = abstractComposeView;
                this.$listener = rfq3aa8;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m226invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m226invoke() {
                this.$view.removeOnAttachStateChangeListener(this.$listener);
            }
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [T, androidx.compose.ui.platform.A1EmNsWL$N1vNRFSd$MY3jR] */
        @Override // androidx.compose.ui.platform.A1EmNsWL
        public Function0 eszJ2B0a(AbstractComposeView abstractComposeView) {
            if (!abstractComposeView.isAttachedToWindow()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(abstractComposeView, objectRef);
                abstractComposeView.addOnAttachStateChangeListener(rfq3aa8);
                objectRef.element = new MY3jR(abstractComposeView, rfq3aa8);
                return new AAnYcst(objectRef);
            }
            androidx.lifecycle.RkdvoZ rkdvoZEszJ2B0a = androidx.lifecycle.ROakya.eszJ2B0a(abstractComposeView);
            if (rkdvoZEszJ2B0a != null) {
                return FgkUs1.eLbhX59K(abstractComposeView, rkdvoZEszJ2B0a.getLifecycle());
            }
            hery3p.MY3jR.eLbhX59K("View tree for " + abstractComposeView + " has no ViewTreeLifecycleOwner");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements View.OnAttachStateChangeListener {
            public final /* synthetic */ AbstractComposeView njNibPNp;
            public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

            public RFQ3AA8(AbstractComposeView abstractComposeView, Ref.ObjectRef objectRef) {
                this.njNibPNp = abstractComposeView;
                this.vo5p9AUA = objectRef;
            }

            /* JADX WARN: Type inference failed for: r3v7, types: [T, kotlin.jvm.functions.Function0] */
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                androidx.lifecycle.RkdvoZ rkdvoZEszJ2B0a = androidx.lifecycle.ROakya.eszJ2B0a(this.njNibPNp);
                AbstractComposeView abstractComposeView = this.njNibPNp;
                if (rkdvoZEszJ2B0a != null) {
                    this.vo5p9AUA.element = FgkUs1.eLbhX59K(abstractComposeView, rkdvoZEszJ2B0a.getLifecycle());
                    this.njNibPNp.removeOnAttachStateChangeListener(this);
                } else {
                    hery3p.MY3jR.eLbhX59K("View tree for " + abstractComposeView + " has no ViewTreeLifecycleOwner");
                    throw new KotlinNothingValueException();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements A1EmNsWL {
        public static final RFQ3AA8 aXYSYCVY = new RFQ3AA8();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ AAnYcst $listener;
            final /* synthetic */ mz672.AAnYcst $poolingContainerListener;
            final /* synthetic */ AbstractComposeView $view;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AbstractComposeView abstractComposeView, AAnYcst aAnYcst, mz672.AAnYcst aAnYcst2) {
                super(0);
                this.$view = abstractComposeView;
                this.$listener = aAnYcst;
                this.$poolingContainerListener = aAnYcst2;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m227invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m227invoke() {
                this.$view.removeOnAttachStateChangeListener(this.$listener);
                mz672.MY3jR.dUI84(this.$view, this.$poolingContainerListener);
            }
        }

        public static final void eLbhX59K(AbstractComposeView abstractComposeView) {
            abstractComposeView.disposeComposition();
        }

        @Override // androidx.compose.ui.platform.A1EmNsWL
        public Function0 eszJ2B0a(final AbstractComposeView abstractComposeView) {
            AAnYcst aAnYcst = new AAnYcst(abstractComposeView);
            abstractComposeView.addOnAttachStateChangeListener(aAnYcst);
            mz672.AAnYcst aAnYcst2 = new mz672.AAnYcst() { // from class: androidx.compose.ui.platform.AWBQ0Hz
                @Override // mz672.AAnYcst
                public final void eszJ2B0a() {
                    A1EmNsWL.RFQ3AA8.eLbhX59K(abstractComposeView);
                }
            };
            mz672.MY3jR.eszJ2B0a(abstractComposeView, aAnYcst2);
            return new MY3jR(abstractComposeView, aAnYcst, aAnYcst2);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements View.OnAttachStateChangeListener {
            public final /* synthetic */ AbstractComposeView njNibPNp;

            public AAnYcst(AbstractComposeView abstractComposeView) {
                this.njNibPNp = abstractComposeView;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (mz672.MY3jR.osx7Pl0E(this.njNibPNp)) {
                    return;
                }
                this.njNibPNp.disposeComposition();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }
        }
    }
}
