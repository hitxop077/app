package com.paytm.utility.imagelib.compose.core;

import com.paytm.utility.imagelib.VVpVRy;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JQAVH jqavh = (JQAVH) this.L$0;
                Throwable th2 = (Throwable) this.L$1;
                th2.getMessage();
                RFQ3AA8.MY3jR mY3jR = new RFQ3AA8.MY3jR(th2);
                this.L$0 = null;
                this.label = 1;
                if (jqavh.emit(mY3jR, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            AAnYcst aAnYcst = new AAnYcst(continuation);
            aAnYcst.L$0 = jqavh;
            aAnYcst.L$1 = th2;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ VVpVRy.MY3jR.C1237MY3jR $request;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements B7.RFQ3AA8 {
            public final /* synthetic */ AtomicBoolean aXYSYCVY;
            public final /* synthetic */ SFMiYa eszJ2B0a;

            public AAnYcst(SFMiYa sFMiYa, AtomicBoolean atomicBoolean) {
                this.eszJ2B0a = sFMiYa;
                this.aXYSYCVY = atomicBoolean;
            }

            private final void eszJ2B0a(Exception exc) {
                SFMiYa sFMiYa = this.eszJ2B0a;
                Result.Companion companion = Result.INSTANCE;
                if (exc == null) {
                    exc = new IllegalStateException("Error occurred while loading image");
                }
                sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(exc)));
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
                if (this.eszJ2B0a.isActive() && this.aXYSYCVY.compareAndSet(false, true)) {
                    eszJ2B0a(exc);
                }
            }

            @Override // B7.RFQ3AA8
            public void onSuccess(Object obj, B7.LNd998w lNd998w) {
                if (this.eszJ2B0a.isActive()) {
                    if (obj == null || !this.aXYSYCVY.compareAndSet(false, true)) {
                        eszJ2B0a(new IllegalStateException("Image received is null"));
                    } else {
                        this.eszJ2B0a.resumeWith(Result.m429constructorimpl(obj));
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.paytm.utility.imagelib.compose.core.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1242MY3jR implements B7.RFQ3AA8 {
            public final /* synthetic */ AtomicBoolean aXYSYCVY;
            public final /* synthetic */ SFMiYa eszJ2B0a;

            public C1242MY3jR(SFMiYa sFMiYa, AtomicBoolean atomicBoolean) {
                this.eszJ2B0a = sFMiYa;
                this.aXYSYCVY = atomicBoolean;
            }

            public final void eszJ2B0a(Exception exc) {
                SFMiYa sFMiYa = this.eszJ2B0a;
                Result.Companion companion = Result.INSTANCE;
                if (exc == null) {
                    exc = new IllegalStateException("Error occurred while loading image");
                }
                sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(exc)));
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
                if (this.eszJ2B0a.isActive() && this.aXYSYCVY.compareAndSet(false, true)) {
                    eszJ2B0a(exc);
                }
            }

            @Override // B7.RFQ3AA8
            public void onSuccess(Object obj, B7.LNd998w lNd998w) {
                if (this.eszJ2B0a.isActive()) {
                    if (obj == null || !this.aXYSYCVY.compareAndSet(false, true)) {
                        eszJ2B0a(new IllegalStateException("Image received is null"));
                    } else {
                        this.eszJ2B0a.resumeWith(Result.m429constructorimpl(obj));
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(VVpVRy.MY3jR.C1237MY3jR c1237MY3jR, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$request = c1237MY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$request, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00b1, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00fb, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L37;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 257
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.utility.imagelib.compose.core.N1vNRFSd.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final HicDZW eszJ2B0a(VVpVRy.MY3jR.C1237MY3jR request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return Lx1jI.dUI84(Lx1jI.egsKh(new MY3jR(request, null)), new AAnYcst(null));
    }
}
