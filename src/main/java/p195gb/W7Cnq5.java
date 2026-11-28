package p195gb;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class W7Cnq5 {
    private static volatile Choreographer choreographer;
    public static final N1vNRFSd eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements Runnable {
        public final /* synthetic */ SFMiYa njNibPNp;

        public MY3jR(SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        @Override // java.lang.Runnable
        public final void run() {
            W7Cnq5.qLLw0g(this.njNibPNp);
        }
    }

    static {
        Object objM429constructorimpl;
        byte b10 = 0;
        byte b11 = 0;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(new LNd998w(zDWsfFRp(Looper.getMainLooper(), true), b11 == true ? 1 : 0, 2, b10 == true ? 1 : 0));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        eszJ2B0a = (N1vNRFSd) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    public static final N1vNRFSd dUI84(Handler handler, String str) {
        return new LNd998w(handler, str);
    }

    public static final Object ivfTYNl(Continuation continuation) throws Throwable {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            return osx7Pl0E(continuation);
        }
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        rjljd6i(choreographer2, vI3TfJlk);
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public static /* synthetic */ N1vNRFSd oZ7qYn(Handler handler, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return dUI84(handler, str);
    }

    public static final Object osx7Pl0E(Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            qLLw0g(vI3TfJlk);
        } else {
            Q5YIo.eLbhX59K().jAM6dcNA(vI3TfJlk.get$context(), new MY3jR(vI3TfJlk));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public static final void qLLw0g(SFMiYa sFMiYa) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            choreographer2 = Choreographer.getInstance();
            Intrinsics.checkNotNull(choreographer2);
            choreographer = choreographer2;
        }
        rjljd6i(choreographer2, sFMiYa);
    }

    public static final void rjljd6i(Choreographer choreographer2, final SFMiYa sFMiYa) {
        choreographer2.postFrameCallback(new Choreographer.FrameCallback() { // from class: gb.XbU7b
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                W7Cnq5.zPJpxWz(sFMiYa, j10);
            }
        });
    }

    public static final Handler zDWsfFRp(Looper looper, boolean z10) throws IllegalAccessException, InvocationTargetException {
        if (!z10) {
            return new Handler(looper);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.os.Handler");
            return (Handler) objInvoke;
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }

    public static final void zPJpxWz(SFMiYa sFMiYa, long j10) {
        sFMiYa.fk0tr(Q5YIo.eLbhX59K(), Long.valueOf(j10));
    }
}
