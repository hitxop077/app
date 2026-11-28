package coil3.compose;

import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface GU39Hcg {
    public static final AAnYcst eszJ2B0a = AAnYcst.eszJ2B0a;
    public static final GU39Hcg aXYSYCVY = MY3jR.eLbhX59K;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final /* synthetic */ AAnYcst eszJ2B0a = new AAnYcst();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements GU39Hcg {
        public static final MY3jR eLbhX59K = new MY3jR();

        /* JADX INFO: renamed from: coil3.compose.GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0810MY3jR extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;

            public C0810MY3jR(Continuation<? super C0810MY3jR> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return MY3jR.this.eszJ2B0a(null, null, this);
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // coil3.compose.GU39Hcg
        public final Object eszJ2B0a(coil3.NUIvmoc nUIvmoc, aa9a0.XbU7b xbU7b, Continuation continuation) {
            C0810MY3jR c0810MY3jR;
            if (continuation instanceof C0810MY3jR) {
                c0810MY3jR = (C0810MY3jR) continuation;
                int i10 = c0810MY3jR.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0810MY3jR.label = i10 - Integer.MIN_VALUE;
                } else {
                    c0810MY3jR = new C0810MY3jR(continuation);
                }
            } else {
                c0810MY3jR = new C0810MY3jR(continuation);
            }
            Object objZDWsfFRp = c0810MY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = c0810MY3jR.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(objZDWsfFRp);
                c0810MY3jR.L$0 = xbU7b;
                c0810MY3jR.label = 1;
                objZDWsfFRp = nUIvmoc.zDWsfFRp(xbU7b, c0810MY3jR);
                if (objZDWsfFRp == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xbU7b = (aa9a0.XbU7b) c0810MY3jR.L$0;
                ResultKt.throwOnFailure(objZDWsfFRp);
            }
            aa9a0.HicDZW hicDZW = (aa9a0.HicDZW) objZDWsfFRp;
            if (hicDZW instanceof aa9a0.NUIvmoc) {
                aa9a0.NUIvmoc nUIvmoc2 = (aa9a0.NUIvmoc) hicDZW;
                return new N1vNRFSd.RFQ3AA8.LNd998w(VVpVRy.aXYSYCVY(nUIvmoc2.sgXstV(), xbU7b.eLbhX59K(), 0, 2, null), nUIvmoc2);
            }
            if (!(hicDZW instanceof aa9a0.N1vNRFSd)) {
                throw new NoWhenBranchMatchedException();
            }
            aa9a0.N1vNRFSd n1vNRFSd = (aa9a0.N1vNRFSd) hicDZW;
            coil3.SFMiYa sFMiYaSgXstV = n1vNRFSd.sgXstV();
            return new N1vNRFSd.RFQ3AA8.AAnYcst(sFMiYaSgXstV != null ? VVpVRy.aXYSYCVY(sFMiYaSgXstV, xbU7b.eLbhX59K(), 0, 2, null) : null, n1vNRFSd);
        }
    }

    Object eszJ2B0a(coil3.NUIvmoc nUIvmoc, aa9a0.XbU7b xbU7b, Continuation continuation);
}
