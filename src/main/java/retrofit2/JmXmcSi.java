package retrofit2;

import kotlin.KotlinNothingValueException;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class JmXmcSi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements retrofit2.XbU7b {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa njNibPNp;

        public AAnYcst(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        @Override // retrofit2.XbU7b
        public void aXYSYCVY(retrofit2.LNd998w call, Throwable t10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(t10, "t");
            kotlinx.coroutines.SFMiYa sFMiYa = this.njNibPNp;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(t10)));
        }

        @Override // retrofit2.XbU7b
        public void eLbhX59K(retrofit2.LNd998w call, ZKBAd response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            if (!response.zDWsfFRp()) {
                kotlinx.coroutines.SFMiYa sFMiYa = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new NUIvmoc(response))));
                return;
            }
            Object objEszJ2B0a = response.eszJ2B0a();
            if (objEszJ2B0a != null) {
                this.njNibPNp.resumeWith(Result.m429constructorimpl(objEszJ2B0a));
                return;
            }
            Object objTag = call.request().tag((Class<? extends Object>) AXWzg4r.class);
            Intrinsics.checkNotNull(objTag);
            AXWzg4r aXWzg4r = (AXWzg4r) objTag;
            KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException("Response from " + aXWzg4r.aXYSYCVY().getName() + '.' + aXWzg4r.eszJ2B0a().getName() + " was null but response body type was declared as non-null");
            kotlinx.coroutines.SFMiYa sFMiYa2 = this.njNibPNp;
            Result.Companion companion2 = Result.INSTANCE;
            sFMiYa2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(kotlinNullPointerException)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Runnable {
        public final /* synthetic */ Continuation njNibPNp;
        public final /* synthetic */ Throwable vo5p9AUA;

        public GU39Hcg(Continuation continuation, Throwable th2) {
            this.njNibPNp = continuation;
            this.vo5p9AUA = th2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Continuation continuationIntercepted = IntrinsicsKt.intercepted(this.njNibPNp);
            Result.Companion companion = Result.INSTANCE;
            continuationIntercepted.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(this.vo5p9AUA)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements retrofit2.XbU7b {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa njNibPNp;

        public LNd998w(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        @Override // retrofit2.XbU7b
        public void aXYSYCVY(retrofit2.LNd998w call, Throwable t10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(t10, "t");
            kotlinx.coroutines.SFMiYa sFMiYa = this.njNibPNp;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(t10)));
        }

        @Override // retrofit2.XbU7b
        public void eLbhX59K(retrofit2.LNd998w call, ZKBAd response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            if (response.zDWsfFRp()) {
                kotlinx.coroutines.SFMiYa sFMiYa = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(response.eszJ2B0a()));
            } else {
                kotlinx.coroutines.SFMiYa sFMiYa2 = this.njNibPNp;
                Result.Companion companion2 = Result.INSTANCE;
                sFMiYa2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new NUIvmoc(response))));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function1 {
        public final /* synthetic */ retrofit2.LNd998w njNibPNp;

        public MY3jR(retrofit2.LNd998w lNd998w) {
            this.njNibPNp = lNd998w;
        }

        public final void eszJ2B0a(Throwable th2) {
            this.njNibPNp.cancel();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function1 {
        public final /* synthetic */ retrofit2.LNd998w njNibPNp;

        public N1vNRFSd(retrofit2.LNd998w lNd998w) {
            this.njNibPNp = lNd998w;
        }

        public final void eszJ2B0a(Throwable th2) {
            this.njNibPNp.cancel();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function1 {
        public final /* synthetic */ retrofit2.LNd998w njNibPNp;

        public RFQ3AA8(retrofit2.LNd998w lNd998w) {
            this.njNibPNp = lNd998w;
        }

        public final void eszJ2B0a(Throwable th2) {
            this.njNibPNp.cancel();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JmXmcSi.ivfTYNl(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements retrofit2.XbU7b {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa njNibPNp;

        public XbU7b(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        @Override // retrofit2.XbU7b
        public void aXYSYCVY(retrofit2.LNd998w call, Throwable t10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(t10, "t");
            kotlinx.coroutines.SFMiYa sFMiYa = this.njNibPNp;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(t10)));
        }

        @Override // retrofit2.XbU7b
        public void eLbhX59K(retrofit2.LNd998w call, ZKBAd response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            this.njNibPNp.resumeWith(Result.m429constructorimpl(response));
        }
    }

    public static final Object aXYSYCVY(retrofit2.LNd998w lNd998w, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        vI3TfJlk.wtGiK9b(new RFQ3AA8(lNd998w));
        lNd998w.zlPyDfl(new LNd998w(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public static final Object eLbhX59K(retrofit2.LNd998w lNd998w, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        vI3TfJlk.wtGiK9b(new N1vNRFSd(lNd998w));
        lNd998w.zlPyDfl(new XbU7b(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public static final Object eszJ2B0a(retrofit2.LNd998w lNd998w, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        vI3TfJlk.wtGiK9b(new MY3jR(lNd998w));
        lNd998w.zlPyDfl(new AAnYcst(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object ivfTYNl(Throwable th2, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object obj = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            w7Cnq5.L$0 = th2;
            w7Cnq5.label = 1;
            Q5YIo.eszJ2B0a().jAM6dcNA(w7Cnq5.get$context(), new GU39Hcg(w7Cnq5, th2));
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (coroutine_suspended2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(w7Cnq5);
            }
            if (coroutine_suspended2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    public static final Object zDWsfFRp(retrofit2.LNd998w lNd998w, Continuation continuation) {
        Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type retrofit2.Call<kotlin.Unit?>");
        return aXYSYCVY(lNd998w, continuation);
    }
}
