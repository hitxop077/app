package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RkdvoZ {
    public final CopyOnWriteArrayList aXYSYCVY;
    public final FragmentManager eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final boolean aXYSYCVY;
        public final FragmentManager.Bv3FS eszJ2B0a;

        public MY3jR(FragmentManager.Bv3FS callback, boolean z10) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.eszJ2B0a = callback;
            this.aXYSYCVY = z10;
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final FragmentManager.Bv3FS eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public RkdvoZ(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.eszJ2B0a = fragmentManager;
        this.aXYSYCVY = new CopyOnWriteArrayList();
    }

    public final void aXYSYCVY(Fragment f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Context contextOsx7Pl0E = this.eszJ2B0a.gGesuy64().osx7Pl0E();
        Fragment fragmentPfHToxF = this.eszJ2B0a.pfHToxF();
        if (fragmentPfHToxF != null) {
            FragmentManager parentFragmentManager = fragmentPfHToxF.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.r5PETn().aXYSYCVY(f10, true);
        }
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (!z10 || mY3jR.aXYSYCVY()) {
                mY3jR.eszJ2B0a().onFragmentAttached(this.eszJ2B0a, f10, contextOsx7Pl0E);
            }
        }
    }

    public final void dUI84(Fragment f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Context contextOsx7Pl0E = this.eszJ2B0a.gGesuy64().osx7Pl0E();
        Fragment fragmentPfHToxF = this.eszJ2B0a.pfHToxF();
        if (fragmentPfHToxF != null) {
            FragmentManager parentFragmentManager = fragmentPfHToxF.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.r5PETn().dUI84(f10, true);
        }
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (!z10 || mY3jR.aXYSYCVY()) {
                mY3jR.eszJ2B0a().onFragmentPreAttached(this.eszJ2B0a, f10, contextOsx7Pl0E);
            }
        }
    }

    public final void eLbhX59K(Fragment f10, Bundle bundle, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Fragment fragmentPfHToxF = this.eszJ2B0a.pfHToxF();
        if (fragmentPfHToxF != null) {
            FragmentManager parentFragmentManager = fragmentPfHToxF.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.r5PETn().eLbhX59K(f10, bundle, true);
        }
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (!z10 || mY3jR.aXYSYCVY()) {
                mY3jR.eszJ2B0a().onFragmentCreated(this.eszJ2B0a, f10, bundle);
            }
        }
    }

    public final void eszJ2B0a(Fragment f10, Bundle bundle, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Fragment fragmentPfHToxF = this.eszJ2B0a.pfHToxF();
        if (fragmentPfHToxF != null) {
            FragmentManager parentFragmentManager = fragmentPfHToxF.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.r5PETn().eszJ2B0a(f10, bundle, true);
        }
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (!z10 || mY3jR.aXYSYCVY()) {
                mY3jR.eszJ2B0a().onFragmentActivityCreated(this.eszJ2B0a, f10, bundle);
            }
        }
    }

    public final void ivfTYNl(Fragment f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Fragment fragmentPfHToxF = this.eszJ2B0a.pfHToxF();
        if (fragmentPfHToxF != null) {
            FragmentManager parentFragmentManager = fragmentPfHToxF.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.r5PETn().ivfTYNl(f10, true);
        }
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (!z10 || mY3jR.aXYSYCVY()) {
                mY3jR.eszJ2B0a().onFragmentDetached(this.eszJ2B0a, f10);
            }
        }
    }

    public final void mTWLV(FragmentManager.Bv3FS cb2) {
        Intrinsics.checkNotNullParameter(cb2, "cb");
        synchronized (this.aXYSYCVY) {
            try {
                int size = this.aXYSYCVY.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (((MY3jR) this.aXYSYCVY.get(i10)).eszJ2B0a() == cb2) {
                        this.aXYSYCVY.remove(i10);
                        break;
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void oZ7qYn(Fragment f10, Bundle bundle, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Fragment fragmentPfHToxF = this.eszJ2B0a.pfHToxF();
        if (fragmentPfHToxF != null) {
            FragmentManager parentFragmentManager = fragmentPfHToxF.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.r5PETn().oZ7qYn(f10, bundle, true);
        }
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (!z10 || mY3jR.aXYSYCVY()) {
                mY3jR.eszJ2B0a().onFragmentPreCreated(this.eszJ2B0a, f10, bundle);
            }
        }
    }

    public final void osx7Pl0E(Fragment f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Fragment fragmentPfHToxF = this.eszJ2B0a.pfHToxF();
        if (fragmentPfHToxF != null) {
            FragmentManager parentFragmentManager = fragmentPfHToxF.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.r5PETn().osx7Pl0E(f10, true);
        }
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (!z10 || mY3jR.aXYSYCVY()) {
                mY3jR.eszJ2B0a().onFragmentPaused(this.eszJ2B0a, f10);
            }
        }
    }

    public final void q1ORKN(Fragment f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Fragment fragmentPfHToxF = this.eszJ2B0a.pfHToxF();
        if (fragmentPfHToxF != null) {
            FragmentManager parentFragmentManager = fragmentPfHToxF.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.r5PETn().q1ORKN(f10, true);
        }
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (!z10 || mY3jR.aXYSYCVY()) {
                mY3jR.eszJ2B0a().onFragmentStopped(this.eszJ2B0a, f10);
            }
        }
    }

    public final void qLLw0g(Fragment f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Fragment fragmentPfHToxF = this.eszJ2B0a.pfHToxF();
        if (fragmentPfHToxF != null) {
            FragmentManager parentFragmentManager = fragmentPfHToxF.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.r5PETn().qLLw0g(f10, true);
        }
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (!z10 || mY3jR.aXYSYCVY()) {
                mY3jR.eszJ2B0a().onFragmentStarted(this.eszJ2B0a, f10);
            }
        }
    }

    public final void rjljd6i(Fragment f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Fragment fragmentPfHToxF = this.eszJ2B0a.pfHToxF();
        if (fragmentPfHToxF != null) {
            FragmentManager parentFragmentManager = fragmentPfHToxF.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.r5PETn().rjljd6i(f10, true);
        }
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (!z10 || mY3jR.aXYSYCVY()) {
                mY3jR.eszJ2B0a().onFragmentResumed(this.eszJ2B0a, f10);
            }
        }
    }

    public final void uTIfLNK0(Fragment f10, View v10, Bundle bundle, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Intrinsics.checkNotNullParameter(v10, "v");
        Fragment fragmentPfHToxF = this.eszJ2B0a.pfHToxF();
        if (fragmentPfHToxF != null) {
            FragmentManager parentFragmentManager = fragmentPfHToxF.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.r5PETn().uTIfLNK0(f10, v10, bundle, true);
        }
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (!z10 || mY3jR.aXYSYCVY()) {
                mY3jR.eszJ2B0a().onFragmentViewCreated(this.eszJ2B0a, f10, v10, bundle);
            }
        }
    }

    public final void uYRSwDm(Fragment f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Fragment fragmentPfHToxF = this.eszJ2B0a.pfHToxF();
        if (fragmentPfHToxF != null) {
            FragmentManager parentFragmentManager = fragmentPfHToxF.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.r5PETn().uYRSwDm(f10, true);
        }
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (!z10 || mY3jR.aXYSYCVY()) {
                mY3jR.eszJ2B0a().onFragmentViewDestroyed(this.eszJ2B0a, f10);
            }
        }
    }

    public final void yxejkub(FragmentManager.Bv3FS cb2, boolean z10) {
        Intrinsics.checkNotNullParameter(cb2, "cb");
        this.aXYSYCVY.add(new MY3jR(cb2, z10));
    }

    public final void zDWsfFRp(Fragment f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Fragment fragmentPfHToxF = this.eszJ2B0a.pfHToxF();
        if (fragmentPfHToxF != null) {
            FragmentManager parentFragmentManager = fragmentPfHToxF.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.r5PETn().zDWsfFRp(f10, true);
        }
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (!z10 || mY3jR.aXYSYCVY()) {
                mY3jR.eszJ2B0a().onFragmentDestroyed(this.eszJ2B0a, f10);
            }
        }
    }

    public final void zPJpxWz(Fragment f10, Bundle outState, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Intrinsics.checkNotNullParameter(outState, "outState");
        Fragment fragmentPfHToxF = this.eszJ2B0a.pfHToxF();
        if (fragmentPfHToxF != null) {
            FragmentManager parentFragmentManager = fragmentPfHToxF.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.r5PETn().zPJpxWz(f10, outState, true);
        }
        for (MY3jR mY3jR : this.aXYSYCVY) {
            if (!z10 || mY3jR.aXYSYCVY()) {
                mY3jR.eszJ2B0a().onFragmentSaveInstanceState(this.eszJ2B0a, f10, outState);
            }
        }
    }
}
