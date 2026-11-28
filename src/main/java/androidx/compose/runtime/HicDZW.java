package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW implements D4KLUvX {
    public Throwable gmzPK;
    public final Function0 njNibPNp;
    public final Object vo5p9AUA = new Object();
    public List zYD7SXW6 = new ArrayList();
    public List xINpNt2d = new ArrayList();
    public final W7Cnq5 fdmP9GD = new W7Cnq5(0);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ MY3jR $awaiter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(MY3jR mY3jR) {
            super(1);
            this.$awaiter = mY3jR;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            Object obj = HicDZW.this.vo5p9AUA;
            HicDZW hicDZW = HicDZW.this;
            MY3jR mY3jR = this.$awaiter;
            synchronized (obj) {
                try {
                    hicDZW.zYD7SXW6.remove(mY3jR);
                    if (hicDZW.zYD7SXW6.isEmpty()) {
                        hicDZW.fdmP9GD.set(0);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Continuation aXYSYCVY;
        public final Function1 eszJ2B0a;

        public MY3jR(Function1 function1, Continuation continuation) {
            this.eszJ2B0a = function1;
            this.aXYSYCVY = continuation;
        }

        public final void aXYSYCVY(long j10) {
            Object objM429constructorimpl;
            Continuation continuation = this.aXYSYCVY;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(this.eszJ2B0a.invoke(Long.valueOf(j10)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            continuation.resumeWith(objM429constructorimpl);
        }

        public final Continuation eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    public HicDZW(Function0 function0) {
        this.njNibPNp = function0;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return D4KLUvX.MY3jR.eszJ2B0a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return D4KLUvX.MY3jR.aXYSYCVY(this, key);
    }

    public final void jAM6dcNA(Throwable th2) {
        synchronized (this.vo5p9AUA) {
            try {
                if (this.gmzPK != null) {
                    return;
                }
                this.gmzPK = th2;
                List list = this.zYD7SXW6;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Continuation continuationEszJ2B0a = ((MY3jR) list.get(i10)).eszJ2B0a();
                    Result.Companion companion = Result.INSTANCE;
                    continuationEszJ2B0a.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(th2)));
                }
                this.zYD7SXW6.clear();
                this.fdmP9GD.set(0);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return D4KLUvX.MY3jR.eLbhX59K(this, key);
    }

    public final void n84TFkA9(long j10) {
        synchronized (this.vo5p9AUA) {
            try {
                List list = this.zYD7SXW6;
                this.zYD7SXW6 = this.xINpNt2d;
                this.xINpNt2d = list;
                this.fdmP9GD.set(0);
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((MY3jR) list.get(i10)).aXYSYCVY(j10);
                }
                list.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean oyaOvpOs() {
        return this.fdmP9GD.get() != 0;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return D4KLUvX.MY3jR.zDWsfFRp(this, coroutineContext);
    }

    @Override // androidx.compose.runtime.D4KLUvX
    public Object qLLw0g(Function1 function1, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        MY3jR mY3jR = new MY3jR(function1, vI3TfJlk);
        synchronized (this.vo5p9AUA) {
            Throwable th2 = this.gmzPK;
            if (th2 != null) {
                Result.Companion companion = Result.INSTANCE;
                vI3TfJlk.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(th2)));
            } else {
                boolean zIsEmpty = this.zYD7SXW6.isEmpty();
                this.zYD7SXW6.add(mY3jR);
                if (zIsEmpty) {
                    this.fdmP9GD.set(1);
                }
                vI3TfJlk.wtGiK9b(new AAnYcst(mY3jR));
                if (zIsEmpty && this.njNibPNp != null) {
                    try {
                        this.njNibPNp.invoke();
                    } catch (Throwable th3) {
                        jAM6dcNA(th3);
                    }
                }
            }
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }
}
