package p381mc;

import android.app.Activity;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import fe6rs.LNd998w;
import fe6rs.N1vNRFSd;
import fe6rs.RFQ3AA8;
import fe6rs.XbU7b;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NUIvmoc {
    public static volatile WeakReference ivfTYNl;
    public static fe6rs.AAnYcst osx7Pl0E;
    public static volatile boolean zDWsfFRp;
    public static final NUIvmoc eszJ2B0a = new NUIvmoc();
    public static final CopyOnWriteArrayList aXYSYCVY = new CopyOnWriteArrayList();
    public static volatile int eLbhX59K = -1;
    public static final Lazy dUI84 = LazyKt.lazy(new Function0() { // from class: mc.VVpVRy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NUIvmoc.oZ7qYn();
        }
    });
    public static final XbU7b oZ7qYn = new XbU7b() { // from class: mc.SFMiYa
        @Override // nmla0hp.MY3jR
        public final void eszJ2B0a(Object obj) {
            NUIvmoc.rtsRj((N1vNRFSd) obj);
        }
    };
    public static final int rjljd6i = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public final /* synthetic */ MY3jR eszJ2B0a;

        public AAnYcst(MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // mc.NUIvmoc.MY3jR
        public void aXYSYCVY(int i10) {
            NUIvmoc.eszJ2B0a.oyaOvpOs(this);
            this.eszJ2B0a.aXYSYCVY(i10);
        }

        @Override // mc.NUIvmoc.MY3jR
        public void eLbhX59K() {
            this.eszJ2B0a.eLbhX59K();
        }

        @Override // mc.NUIvmoc.MY3jR
        public void eszJ2B0a() {
            NUIvmoc.eszJ2B0a.oyaOvpOs(this);
            this.eszJ2B0a.eszJ2B0a();
        }

        @Override // mc.NUIvmoc.MY3jR
        public void onCancelled() {
            NUIvmoc.eszJ2B0a.oyaOvpOs(this);
            this.eszJ2B0a.onCancelled();
        }

        @Override // mc.NUIvmoc.MY3jR
        public void zDWsfFRp(int i10) {
            this.eszJ2B0a.zDWsfFRp(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(int i10);

        void eLbhX59K();

        void eszJ2B0a();

        void onCancelled();

        void zDWsfFRp(int i10);
    }

    public static final fe6rs.AAnYcst oZ7qYn() {
        fe6rs.AAnYcst aAnYcstEszJ2B0a = RFQ3AA8.eszJ2B0a(CJRJarvisApplication.INSTANCE.aXYSYCVY());
        Intrinsics.checkNotNullExpressionValue(aAnYcstEszJ2B0a, "create(...)");
        return aAnYcstEszJ2B0a;
    }

    public static final void q1ORKN(MY3jR mY3jR, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        fe6rs.MY3jR mY3jR2 = exception instanceof fe6rs.MY3jR ? (fe6rs.MY3jR) exception : null;
        int errorCode = mY3jR2 != null ? mY3jR2.getErrorCode() : -100;
        AXWzg4r.eszJ2B0a.aXYSYCVY("CallingFeatureManager", "startInstall failed (code " + errorCode + "): " + exception.getMessage());
        eszJ2B0a.dUI84();
        mY3jR.aXYSYCVY(errorCode);
    }

    public static final void qLLw0g(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static final void rtsRj(N1vNRFSd state) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.osx7Pl0E().contains("calling_core_dynamic")) {
            eLbhX59K = state.oZ7qYn();
            int iRjljd6i = state.rjljd6i();
            if (iRjljd6i == 1) {
                Iterator it2 = aXYSYCVY.iterator();
                while (it2.hasNext()) {
                    ((MY3jR) it2.next()).zDWsfFRp(0);
                }
                return;
            }
            if (iRjljd6i == 2) {
                int iCoerceAtMost = state.zPJpxWz() > 0 ? RangesKt.coerceAtMost((int) ((state.eszJ2B0a() * 100.0f) / state.zPJpxWz()), 100) : 0;
                Iterator it3 = aXYSYCVY.iterator();
                while (it3.hasNext()) {
                    ((MY3jR) it3.next()).zDWsfFRp(iCoerceAtMost);
                }
                return;
            }
            if (iRjljd6i == 5) {
                AXWzg4r.eszJ2B0a.eszJ2B0a("CallingFeatureManager", "calling_core_dynamic install session " + state.oZ7qYn() + " INSTALLED");
                eLbhX59K = -1;
                eszJ2B0a.dUI84();
                Iterator it4 = aXYSYCVY.iterator();
                while (it4.hasNext()) {
                    ((MY3jR) it4.next()).eszJ2B0a();
                }
                return;
            }
            if (iRjljd6i == 6) {
                AXWzg4r.eszJ2B0a.aXYSYCVY("CallingFeatureManager", "calling_core_dynamic install FAILED with error code " + state.eLbhX59K());
                eLbhX59K = -1;
                eszJ2B0a.dUI84();
                Iterator it5 = aXYSYCVY.iterator();
                while (it5.hasNext()) {
                    ((MY3jR) it5.next()).aXYSYCVY(state.eLbhX59K());
                }
                return;
            }
            if (iRjljd6i == 7) {
                AXWzg4r.eszJ2B0a.eszJ2B0a("CallingFeatureManager", "calling_core_dynamic install CANCELED");
                eLbhX59K = -1;
                eszJ2B0a.dUI84();
                Iterator it6 = aXYSYCVY.iterator();
                while (it6.hasNext()) {
                    ((MY3jR) it6.next()).onCancelled();
                }
                return;
            }
            if (iRjljd6i != 8) {
                return;
            }
            AXWzg4r.eszJ2B0a.eszJ2B0a("CallingFeatureManager", "calling_core_dynamic REQUIRES_USER_CONFIRMATION - showing Play's dialog");
            NUIvmoc nUIvmoc = eszJ2B0a;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(nUIvmoc.jAM6dcNA(state)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                AXWzg4r.eszJ2B0a.aXYSYCVY("CallingFeatureManager", "could not show Play's confirmation dialog: " + thM432exceptionOrNullimpl.getClass().getSimpleName() + ": " + thM432exceptionOrNullimpl.getMessage());
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = bool;
            }
            if (((Boolean) objM429constructorimpl).booleanValue()) {
                Iterator it7 = aXYSYCVY.iterator();
                while (it7.hasNext()) {
                    ((MY3jR) it7.next()).eLbhX59K();
                }
            } else {
                AXWzg4r.eszJ2B0a.aXYSYCVY("CallingFeatureManager", "calling_core_dynamic needs user confirmation but no dialog could be shown - failing the parked session");
                eLbhX59K = -1;
                eszJ2B0a.dUI84();
                Iterator it8 = aXYSYCVY.iterator();
                while (it8.hasNext()) {
                    ((MY3jR) it8.next()).aXYSYCVY(-2147483647);
                }
            }
        }
    }

    public static final Unit zPJpxWz(Integer num) {
        if (eLbhX59K == -1) {
            eLbhX59K = num.intValue();
        }
        AXWzg4r.eszJ2B0a.eszJ2B0a("CallingFeatureManager", "startInstall accepted - sessionId=" + num);
        return Unit.INSTANCE;
    }

    public final void dUI84() {
        ivfTYNl = null;
    }

    public final boolean jAM6dcNA(N1vNRFSd n1vNRFSd) {
        WeakReference weakReference = ivfTYNl;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            return uYRSwDm().dUI84(n1vNRFSd, activity, 46027);
        }
        AXWzg4r.eszJ2B0a.aXYSYCVY("CallingFeatureManager", "no live Activity to host Play's confirmation dialog");
        return false;
    }

    public final MY3jR mTWLV(MY3jR mY3jR) {
        return new AAnYcst(mY3jR);
    }

    public final boolean osx7Pl0E() {
        int i10 = eLbhX59K;
        if (i10 == -1) {
            AXWzg4r.eszJ2B0a.eszJ2B0a("CallingFeatureManager", "cancelInstall - no active session");
            return false;
        }
        AXWzg4r.eszJ2B0a.eszJ2B0a("CallingFeatureManager", "cancelInstall - session " + i10);
        uYRSwDm().zDWsfFRp(i10);
        return true;
    }

    public final void oyaOvpOs(MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        aXYSYCVY.remove(listener);
    }

    public final void rJCQt16(MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList copyOnWriteArrayList = aXYSYCVY;
        if (!copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.add(listener);
        }
        if (zDWsfFRp) {
            return;
        }
        uYRSwDm().eszJ2B0a(oZ7qYn);
        zDWsfFRp = true;
    }

    public final fe6rs.AAnYcst uTIfLNK0() {
        return (fe6rs.AAnYcst) dUI84.getValue();
    }

    public final fe6rs.AAnYcst uYRSwDm() {
        fe6rs.AAnYcst aAnYcst = osx7Pl0E;
        return aAnYcst == null ? uTIfLNK0() : aAnYcst;
    }

    public final boolean yxejkub() {
        return uYRSwDm().oZ7qYn().contains("calling_core_dynamic");
    }

    public final void rjljd6i(Activity activity, MY3jR listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (yxejkub()) {
            AXWzg4r.eszJ2B0a.eszJ2B0a("CallingFeatureManager", pdEt.ELnvdkflYyZMgfP);
            listener.eszJ2B0a();
            return;
        }
        AXWzg4r.eszJ2B0a.eszJ2B0a("CallingFeatureManager", "calling_core_dynamic not installed (installed modules: " + uYRSwDm().oZ7qYn() + ") - requesting install");
        ivfTYNl = new WeakReference(activity);
        final MY3jR mY3jRMTWLV = mTWLV(listener);
        rJCQt16(mY3jRMTWLV);
        LNd998w lNd998wAXYSYCVY = LNd998w.eLbhX59K().eszJ2B0a("calling_core_dynamic").aXYSYCVY();
        Intrinsics.checkNotNullExpressionValue(lNd998wAXYSYCVY, "build(...)");
        Task taskOsx7Pl0E = uYRSwDm().osx7Pl0E(lNd998wAXYSYCVY);
        final Function1 function1 = new Function1() { // from class: mc.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NUIvmoc.zPJpxWz((Integer) obj);
            }
        };
        taskOsx7Pl0E.oZ7qYn(new OnSuccessListener() { // from class: mc.VI3TfJlk
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                NUIvmoc.qLLw0g(function1, obj);
            }
        }).ivfTYNl(new OnFailureListener() { // from class: mc.Gyx10a
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                NUIvmoc.q1ORKN(mY3jRMTWLV, exc);
            }
        });
    }
}
