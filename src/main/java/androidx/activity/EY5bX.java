package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class EY5bX {
    public final wodoxfe.MY3jR aXYSYCVY;
    public boolean dUI84;
    public final ArrayDeque eLbhX59K;
    public final Runnable eszJ2B0a;
    public OnBackInvokedCallback ivfTYNl;
    public boolean oZ7qYn;
    public OnBackInvokedDispatcher osx7Pl0E;
    public ZKBAd zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.activity.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.activity.AAnYcst backEvent) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            EY5bX.this.uTIfLNK0(backEvent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class GU39Hcg implements androidx.lifecycle.XR9Xco, androidx.activity.RFQ3AA8 {
        public androidx.activity.RFQ3AA8 gmzPK;
        public final androidx.lifecycle.VI3TfJlk njNibPNp;
        public final ZKBAd vo5p9AUA;
        public final /* synthetic */ EY5bX zYD7SXW6;

        public GU39Hcg(EY5bX eY5bX, androidx.lifecycle.VI3TfJlk lifecycle, ZKBAd onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.zYD7SXW6 = eY5bX;
            this.njNibPNp = lifecycle;
            this.vo5p9AUA = onBackPressedCallback;
            lifecycle.eszJ2B0a(this);
        }

        @Override // androidx.activity.RFQ3AA8
        public void cancel() {
            this.njNibPNp.zDWsfFRp(this);
            this.vo5p9AUA.removeCancellable(this);
            androidx.activity.RFQ3AA8 rfq3aa8 = this.gmzPK;
            if (rfq3aa8 != null) {
                rfq3aa8.cancel();
            }
            this.gmzPK = null;
        }

        @Override // androidx.lifecycle.XR9Xco
        public void onStateChanged(androidx.lifecycle.RkdvoZ source, androidx.lifecycle.VI3TfJlk.MY3jR event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == androidx.lifecycle.VI3TfJlk.MY3jR.ON_START) {
                this.gmzPK = this.zYD7SXW6.zPJpxWz(this.vo5p9AUA);
                return;
            }
            if (event != androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP) {
                if (event == androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.RFQ3AA8 rfq3aa8 = this.gmzPK;
                if (rfq3aa8 != null) {
                    rfq3aa8.cancel();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class HicDZW implements androidx.activity.RFQ3AA8 {
        public final ZKBAd njNibPNp;
        public final /* synthetic */ EY5bX vo5p9AUA;

        public HicDZW(EY5bX eY5bX, ZKBAd onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.vo5p9AUA = eY5bX;
            this.njNibPNp = onBackPressedCallback;
        }

        @Override // androidx.activity.RFQ3AA8
        public void cancel() {
            this.vo5p9AUA.eLbhX59K.remove(this.njNibPNp);
            if (Intrinsics.areEqual(this.vo5p9AUA.zDWsfFRp, this.njNibPNp)) {
                this.njNibPNp.handleOnBackCancelled();
                this.vo5p9AUA.zDWsfFRp = null;
            }
            this.njNibPNp.removeCancellable(this);
            Function0<Unit> enabledChangedCallback$activity_release = this.njNibPNp.getEnabledChangedCallback$activity_release();
            if (enabledChangedCallback$activity_release != null) {
                enabledChangedCallback$activity_release.invoke();
            }
            this.njNibPNp.setEnabledChangedCallback$activity_release(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class JQAVH extends FunctionReferenceImpl implements Function0 {
        public JQAVH(Object obj) {
            super(0, obj, EY5bX.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m3invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m3invoke() {
            ((EY5bX) this.receiver).rJCQt16();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        public LNd998w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m4invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m4invoke() {
            EY5bX.this.qLLw0g();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class Lx1jI extends FunctionReferenceImpl implements Function0 {
        public Lx1jI(Object obj) {
            super(0, obj, EY5bX.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m5invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m5invoke() {
            ((EY5bX) this.receiver).rJCQt16();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.activity.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.activity.AAnYcst backEvent) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            EY5bX.this.uYRSwDm(backEvent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        public N1vNRFSd() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m6invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m6invoke() {
            EY5bX.this.q1ORKN();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m7invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m7invoke() {
            EY5bX.this.q1ORKN();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 {
        public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements OnBackAnimationCallback {
            public final /* synthetic */ Function1 aXYSYCVY;
            public final /* synthetic */ Function0 eLbhX59K;
            public final /* synthetic */ Function1 eszJ2B0a;
            public final /* synthetic */ Function0 zDWsfFRp;

            public MY3jR(Function1 function1, Function1 function2, Function0 function0, Function0 function3) {
                this.eszJ2B0a = function1;
                this.aXYSYCVY = function2;
                this.eLbhX59K = function0;
                this.zDWsfFRp = function3;
            }

            public void onBackCancelled() {
                this.zDWsfFRp.invoke();
            }

            public void onBackInvoked() {
                this.eLbhX59K.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                this.aXYSYCVY.invoke(new androidx.activity.AAnYcst(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                this.eszJ2B0a.invoke(new androidx.activity.AAnYcst(backEvent));
            }
        }

        public final OnBackInvokedCallback eszJ2B0a(Function1 onBackStarted, Function1 onBackProgressed, Function0 onBackInvoked, Function0 onBackCancelled) {
            Intrinsics.checkNotNullParameter(onBackStarted, "onBackStarted");
            Intrinsics.checkNotNullParameter(onBackProgressed, "onBackProgressed");
            Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
            Intrinsics.checkNotNullParameter(onBackCancelled, "onBackCancelled");
            return new MY3jR(onBackStarted, onBackProgressed, onBackInvoked, onBackCancelled);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
        public static final XbU7b eszJ2B0a = new XbU7b();

        public static final void eLbhX59K(Function0 function0) {
            function0.invoke();
        }

        public final OnBackInvokedCallback aXYSYCVY(final Function0 onBackInvoked) {
            Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.Qq2TyU2J
                public final void onBackInvoked() {
                    EY5bX.XbU7b.eLbhX59K(onBackInvoked);
                }
            };
        }

        public final void ivfTYNl(Object dispatcher, Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }

        public final void zDWsfFRp(Object dispatcher, int i10, Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) callback);
        }
    }

    public EY5bX(Runnable runnable, wodoxfe.MY3jR mY3jR) {
        this.eszJ2B0a = runnable;
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = new ArrayDeque();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            this.ivfTYNl = i10 >= 34 ? W7Cnq5.eszJ2B0a.eszJ2B0a(new MY3jR(), new AAnYcst(), new RFQ3AA8(), new LNd998w()) : XbU7b.eszJ2B0a.aXYSYCVY(new N1vNRFSd());
        }
    }

    public final void mTWLV(boolean z10) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.osx7Pl0E;
        OnBackInvokedCallback onBackInvokedCallback = this.ivfTYNl;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z10 && !this.dUI84) {
            XbU7b.eszJ2B0a.zDWsfFRp(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.dUI84 = true;
        } else {
            if (z10 || !this.dUI84) {
                return;
            }
            XbU7b.eszJ2B0a.ivfTYNl(onBackInvokedDispatcher, onBackInvokedCallback);
            this.dUI84 = false;
        }
    }

    public final void oZ7qYn(ZKBAd onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        zPJpxWz(onBackPressedCallback);
    }

    public final void q1ORKN() {
        Object objPrevious;
        ZKBAd zKBAd = this.zDWsfFRp;
        if (zKBAd == null) {
            ArrayDeque arrayDeque = this.eLbhX59K;
            ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((ZKBAd) objPrevious).isEnabled());
            zKBAd = (ZKBAd) objPrevious;
        }
        this.zDWsfFRp = null;
        if (zKBAd != null) {
            zKBAd.handleOnBackPressed();
            return;
        }
        Runnable runnable = this.eszJ2B0a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void qLLw0g() {
        Object objPrevious;
        ZKBAd zKBAd = this.zDWsfFRp;
        if (zKBAd == null) {
            ArrayDeque arrayDeque = this.eLbhX59K;
            ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((ZKBAd) objPrevious).isEnabled());
            zKBAd = (ZKBAd) objPrevious;
        }
        this.zDWsfFRp = null;
        if (zKBAd != null) {
            zKBAd.handleOnBackCancelled();
        }
    }

    public final void rJCQt16() {
        boolean z10 = this.oZ7qYn;
        ArrayDeque arrayDeque = this.eLbhX59K;
        boolean z11 = false;
        if (arrayDeque == null || !arrayDeque.isEmpty()) {
            Iterator<E> it2 = arrayDeque.iterator();
            while (it2.hasNext()) {
                if (((ZKBAd) it2.next()).isEnabled()) {
                    z11 = true;
                    break;
                }
            }
        }
        this.oZ7qYn = z11;
        if (z11 != z10) {
            wodoxfe.MY3jR mY3jR = this.aXYSYCVY;
            if (mY3jR != null) {
                mY3jR.accept(Boolean.valueOf(z11));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                mTWLV(z11);
            }
        }
    }

    public final void rjljd6i(androidx.lifecycle.RkdvoZ owner, ZKBAd onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        androidx.lifecycle.VI3TfJlk lifecycle = owner.getLifecycle();
        if (lifecycle.aXYSYCVY() == androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED) {
            return;
        }
        onBackPressedCallback.addCancellable(new GU39Hcg(this, lifecycle, onBackPressedCallback));
        rJCQt16();
        onBackPressedCallback.setEnabledChangedCallback$activity_release(new JQAVH(this));
    }

    public final void uTIfLNK0(androidx.activity.AAnYcst aAnYcst) {
        Object objPrevious;
        ZKBAd zKBAd = this.zDWsfFRp;
        if (zKBAd == null) {
            ArrayDeque arrayDeque = this.eLbhX59K;
            ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((ZKBAd) objPrevious).isEnabled());
            zKBAd = (ZKBAd) objPrevious;
        }
        if (zKBAd != null) {
            zKBAd.handleOnBackProgressed(aAnYcst);
        }
    }

    public final void uYRSwDm(androidx.activity.AAnYcst aAnYcst) {
        Object objPrevious;
        ArrayDeque arrayDeque = this.eLbhX59K;
        ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((ZKBAd) objPrevious).isEnabled());
        ZKBAd zKBAd = (ZKBAd) objPrevious;
        if (this.zDWsfFRp != null) {
            qLLw0g();
        }
        this.zDWsfFRp = zKBAd;
        if (zKBAd != null) {
            zKBAd.handleOnBackStarted(aAnYcst);
        }
    }

    public final void yxejkub(OnBackInvokedDispatcher invoker) {
        Intrinsics.checkNotNullParameter(invoker, "invoker");
        this.osx7Pl0E = invoker;
        mTWLV(this.oZ7qYn);
    }

    public final androidx.activity.RFQ3AA8 zPJpxWz(ZKBAd onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        this.eLbhX59K.add(onBackPressedCallback);
        HicDZW hicDZW = new HicDZW(this, onBackPressedCallback);
        onBackPressedCallback.addCancellable(hicDZW);
        rJCQt16();
        onBackPressedCallback.setEnabledChangedCallback$activity_release(new Lx1jI(this));
        return hicDZW;
    }

    public EY5bX(Runnable runnable) {
        this(runnable, null);
    }

    public /* synthetic */ EY5bX(Runnable runnable, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : runnable);
    }
}
