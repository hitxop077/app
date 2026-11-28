package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.IvVqPzQ;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F {
    public AtomicReference eszJ2B0a = new AtomicReference(null);
    public final androidx.compose.runtime.BcXKTU aXYSYCVY = IvVqPzQ.eszJ2B0a(0.0f);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.U080F$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0417MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ IDClkQ0 $oldJob;
            int label;
            final /* synthetic */ U080F this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0417MY3jR(IDClkQ0 iDClkQ0, U080F u080f, Continuation<? super C0417MY3jR> continuation) {
                super(2, continuation);
                this.$oldJob = iDClkQ0;
                this.this$0 = u080f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0417MY3jR(this.$oldJob, this.this$0, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:21:0x003a A[Catch: all -> 0x0018, TRY_ENTER, TryCatch #0 {all -> 0x0018, blocks: (B:7:0x0014, B:21:0x003a, B:24:0x004a, B:13:0x0022), top: B:29:0x000c }] */
            /* JADX WARN: Code duplicated, block: B:23:0x0049  */
            /* JADX WARN: Code duplicated, block: B:24:0x004a A[Catch: all -> 0x0018, TRY_LEAVE, TryCatch #0 {all -> 0x0018, blocks: (B:7:0x0014, B:21:0x003a, B:24:0x004a, B:13:0x0022), top: B:29:0x000c }] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0055 -> B:21:0x003a). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r8.label
                    r2 = 0
                    r3 = 500(0x1f4, double:2.47E-321)
                    r5 = 3
                    r6 = 2
                    r7 = 1
                    if (r1 == 0) goto L2a
                    if (r1 == r7) goto L26
                    if (r1 == r6) goto L22
                    if (r1 != r5) goto L1a
                    kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L18
                    goto L3a
                L18:
                    r9 = move-exception
                    goto L58
                L1a:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L22:
                    kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L18
                    goto L4a
                L26:
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L3a
                L2a:
                    kotlin.ResultKt.throwOnFailure(r9)
                    kotlinx.coroutines.IDClkQ0 r9 = r8.$oldJob
                    if (r9 == 0) goto L3a
                    r8.label = r7
                    java.lang.Object r9 = kotlinx.coroutines.FtzTzIH2.dUI84(r9, r8)
                    if (r9 != r0) goto L3a
                    goto L57
                L3a:
                    androidx.compose.foundation.text.input.internal.U080F r9 = r8.this$0     // Catch: java.lang.Throwable -> L18
                    r1 = 1065353216(0x3f800000, float:1.0)
                    androidx.compose.foundation.text.input.internal.U080F.aXYSYCVY(r9, r1)     // Catch: java.lang.Throwable -> L18
                    r8.label = r6     // Catch: java.lang.Throwable -> L18
                    java.lang.Object r9 = kotlinx.coroutines.VX4rr.aXYSYCVY(r3, r8)     // Catch: java.lang.Throwable -> L18
                    if (r9 != r0) goto L4a
                    goto L57
                L4a:
                    androidx.compose.foundation.text.input.internal.U080F r9 = r8.this$0     // Catch: java.lang.Throwable -> L18
                    androidx.compose.foundation.text.input.internal.U080F.aXYSYCVY(r9, r2)     // Catch: java.lang.Throwable -> L18
                    r8.label = r5     // Catch: java.lang.Throwable -> L18
                    java.lang.Object r9 = kotlinx.coroutines.VX4rr.aXYSYCVY(r3, r8)     // Catch: java.lang.Throwable -> L18
                    if (r9 != r0) goto L3a
                L57:
                    return r0
                L58:
                    androidx.compose.foundation.text.input.internal.U080F r0 = r8.this$0
                    androidx.compose.foundation.text.input.internal.U080F.aXYSYCVY(r0, r2)
                    throw r9
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.U080F.MY3jR.C0417MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0417MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = U080F.this.new MY3jR(continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(androidx.camera.view.H8UuVVi.eszJ2B0a(U080F.this.eszJ2B0a, null, kotlinx.coroutines.Lx1jI.zDWsfFRp((kotlinx.coroutines.QLaNltKD) this.L$0, null, null, new C0417MY3jR((IDClkQ0) U080F.this.eszJ2B0a.getAndSet(null), U080F.this, null), 3, null)));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final float eLbhX59K() {
        return this.aXYSYCVY.eszJ2B0a();
    }

    public final Object ivfTYNl(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.YcaGN.dUI84(new MY3jR(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void zDWsfFRp(float f10) {
        this.aXYSYCVY.mTWLV(f10);
    }
}
