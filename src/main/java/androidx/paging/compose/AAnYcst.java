package androidx.paging.compose;

import android.util.Log;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.platform.YcaGN;
import androidx.paging.Bv3FS;
import androidx.paging.CWlPQz9u;
import androidx.paging.EY5bX;
import androidx.paging.FsJiNjAN;
import androidx.paging.IMpOqqn;
import androidx.paging.PGzD6265;
import androidx.paging.XR9Xco;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public static final C0672AAnYcst dUI84 = new C0672AAnYcst(null);
    public static final int oZ7qYn = 8;
    public final CoroutineContext aXYSYCVY;
    public final Bv3FS eLbhX59K;
    public final HicDZW eszJ2B0a;
    public final FjjWA4N ivfTYNl;
    public final FjjWA4N osx7Pl0E;
    public final XbU7b zDWsfFRp;

    /* JADX INFO: renamed from: androidx.paging.compose.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0672AAnYcst {
        public /* synthetic */ C0672AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0672AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = AAnYcst.this.new LNd998w(continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CWlPQz9u cWlPQz9u, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(cWlPQz9u, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                CWlPQz9u cWlPQz9u = (CWlPQz9u) this.L$0;
                XbU7b xbU7b = AAnYcst.this.zDWsfFRp;
                this.label = 1;
                if (xbU7b.jAM6dcNA(cWlPQz9u, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements IMpOqqn {
        @Override // androidx.paging.IMpOqqn
        public void eszJ2B0a(int i10, String message, Throwable th2) {
            Intrinsics.checkNotNullParameter(message, "message");
            if (th2 == null || i10 != 3) {
                if ((th2 != null && i10 == 2) || i10 == 3 || i10 == 2) {
                    return;
                }
                throw new IllegalArgumentException("debug level " + i10 + " is requested but Paging only supports default logging for level 2 (DEBUG) or level 3 (VERBOSE)");
            }
        }

        @Override // androidx.paging.IMpOqqn
        public boolean isLoggable(int i10) {
            return Log.isLoggable("Paging", i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Bv3FS {
        public N1vNRFSd() {
        }

        @Override // androidx.paging.Bv3FS
        public void aXYSYCVY(int i10, int i11) {
            if (i11 > 0) {
                AAnYcst.this.uTIfLNK0();
            }
        }

        @Override // androidx.paging.Bv3FS
        public void eLbhX59K(int i10, int i11) {
            if (i11 > 0) {
                AAnYcst.this.uTIfLNK0();
            }
        }

        @Override // androidx.paging.Bv3FS
        public void eszJ2B0a(int i10, int i11) {
            if (i11 > 0) {
                AAnYcst.this.uTIfLNK0();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements JQAVH {
        public RFQ3AA8() {
        }

        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Object emit(androidx.paging.JQAVH jqavh, Continuation continuation) {
            AAnYcst.this.q1ORKN(jqavh);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends FsJiNjAN {
        public XbU7b(Bv3FS bv3FS, CoroutineContext coroutineContext, CWlPQz9u cWlPQz9u) {
            super(bv3FS, coroutineContext, cWlPQz9u);
        }

        @Override // androidx.paging.FsJiNjAN
        public Object eImdmIyv(EY5bX eY5bX, EY5bX eY5bX2, int i10, Function0 function0, Continuation continuation) {
            function0.invoke();
            AAnYcst.this.uTIfLNK0();
            return null;
        }
    }

    static {
        IMpOqqn iMpOqqnEszJ2B0a = PGzD6265.eszJ2B0a();
        if (iMpOqqnEszJ2B0a == null) {
            iMpOqqnEszJ2B0a = new MY3jR();
        }
        PGzD6265.aXYSYCVY(iMpOqqnEszJ2B0a);
    }

    public AAnYcst(HicDZW flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.eszJ2B0a = flow;
        CoroutineContext coroutineContextAXYSYCVY = YcaGN.ca3iT.aXYSYCVY();
        this.aXYSYCVY = coroutineContextAXYSYCVY;
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        this.eLbhX59K = n1vNRFSd;
        XbU7b xbU7b = new XbU7b(n1vNRFSd, coroutineContextAXYSYCVY, flow instanceof Qq2TyU2J ? (CWlPQz9u) CollectionsKt.firstOrNull(((Qq2TyU2J) flow).eszJ2B0a()) : null);
        this.zDWsfFRp = xbU7b;
        this.ivfTYNl = AWBQ0Hz.ivfTYNl(xbU7b.nyeBEo(), null, 2, null);
        androidx.paging.JQAVH jqavh = (androidx.paging.JQAVH) xbU7b.n84TFkA9().getValue();
        this.osx7Pl0E = AWBQ0Hz.ivfTYNl(jqavh == null ? new androidx.paging.JQAVH(androidx.paging.compose.RFQ3AA8.aXYSYCVY.osx7Pl0E(), androidx.paging.compose.RFQ3AA8.aXYSYCVY.ivfTYNl(), androidx.paging.compose.RFQ3AA8.aXYSYCVY.zDWsfFRp(), androidx.paging.compose.RFQ3AA8.aXYSYCVY, null, 16, null) : jqavh, null, 2, null);
    }

    public final int dUI84() {
        return oZ7qYn().size();
    }

    public final Object ivfTYNl(Continuation continuation) {
        Object objQLLw0g = Lx1jI.qLLw0g(this.eszJ2B0a, new LNd998w(null), continuation);
        return objQLLw0g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQLLw0g : Unit.INSTANCE;
    }

    public final XR9Xco oZ7qYn() {
        return (XR9Xco) this.ivfTYNl.getValue();
    }

    public final Object osx7Pl0E(int i10) {
        this.zDWsfFRp.oyaOvpOs(i10);
        return oZ7qYn().get(i10);
    }

    public final void q1ORKN(androidx.paging.JQAVH jqavh) {
        this.osx7Pl0E.setValue(jqavh);
    }

    public final void qLLw0g(XR9Xco xR9Xco) {
        this.ivfTYNl.setValue(xR9Xco);
    }

    public final androidx.paging.JQAVH rjljd6i() {
        return (androidx.paging.JQAVH) this.osx7Pl0E.getValue();
    }

    public final void uTIfLNK0() {
        qLLw0g(this.zDWsfFRp.nyeBEo());
    }

    public final Object zDWsfFRp(Continuation continuation) {
        Object objCollect = Lx1jI.eImdmIyv(this.zDWsfFRp.n84TFkA9()).collect(new RFQ3AA8(), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final Object zPJpxWz(int i10) {
        return oZ7qYn().get(i10);
    }
}
