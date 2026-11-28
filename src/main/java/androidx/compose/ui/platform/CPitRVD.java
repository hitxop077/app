package androidx.compose.ui.platform;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CPitRVD {
    public static final CPitRVD eszJ2B0a = new CPitRVD();
    public static final AtomicBoolean aXYSYCVY = new AtomicBoolean(false);
    public static final AtomicBoolean eLbhX59K = new AtomicBoolean(false);
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ kotlinx.coroutines.channels.W7Cnq5 $channel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(kotlinx.coroutines.channels.W7Cnq5 w7Cnq5) {
            super(1);
            this.$channel = w7Cnq5;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m236invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m236invoke(Object obj) {
            if (CPitRVD.eLbhX59K.compareAndSet(false, true)) {
                this.$channel.eLbhX59K(Unit.INSTANCE);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ kotlinx.coroutines.channels.W7Cnq5 $channel;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(kotlinx.coroutines.channels.W7Cnq5 w7Cnq5, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$channel = w7Cnq5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$channel, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0037 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0040 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0013, B:17:0x0038, B:19:0x0040, B:14:0x002b, B:20:0x0054, B:13:0x0026), top: B:27:0x0007 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0035 -> B:17:0x0038). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L21
                if (r1 != r2) goto L19
                java.lang.Object r1 = r5.L$1
                kotlinx.coroutines.channels.HicDZW r1 = (kotlinx.coroutines.channels.HicDZW) r1
                java.lang.Object r3 = r5.L$0
                kotlinx.coroutines.channels.XR9Xco r3 = (kotlinx.coroutines.channels.XR9Xco) r3
                kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L17
                goto L38
            L17:
                r6 = move-exception
                goto L5d
            L19:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L21:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.channels.W7Cnq5 r3 = r5.$channel
                kotlinx.coroutines.channels.HicDZW r6 = r3.iterator()     // Catch: java.lang.Throwable -> L17
                r1 = r6
            L2b:
                r5.L$0 = r3     // Catch: java.lang.Throwable -> L17
                r5.L$1 = r1     // Catch: java.lang.Throwable -> L17
                r5.label = r2     // Catch: java.lang.Throwable -> L17
                java.lang.Object r6 = r1.eszJ2B0a(r5)     // Catch: java.lang.Throwable -> L17
                if (r6 != r0) goto L38
                return r0
            L38:
                java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L17
                boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L17
                if (r6 == 0) goto L54
                java.lang.Object r6 = r1.next()     // Catch: java.lang.Throwable -> L17
                kotlin.Unit r6 = (kotlin.Unit) r6     // Catch: java.lang.Throwable -> L17
                java.util.concurrent.atomic.AtomicBoolean r6 = androidx.compose.ui.platform.CPitRVD.eszJ2B0a()     // Catch: java.lang.Throwable -> L17
                r4 = 0
                r6.set(r4)     // Catch: java.lang.Throwable -> L17
                androidx.compose.runtime.snapshots.Lx1jI$MY3jR r6 = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl     // Catch: java.lang.Throwable -> L17
                r6.uYRSwDm()     // Catch: java.lang.Throwable -> L17
                goto L2b
            L54:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L17
                r6 = 0
                kotlinx.coroutines.channels.VVpVRy.eszJ2B0a(r3, r6)
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L5d:
                throw r6     // Catch: java.lang.Throwable -> L5e
            L5e:
                r0 = move-exception
                kotlinx.coroutines.channels.VVpVRy.eszJ2B0a(r3, r6)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.CPitRVD.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void aXYSYCVY() {
        if (aXYSYCVY.compareAndSet(false, true)) {
            kotlinx.coroutines.channels.W7Cnq5 w7Cnq5AXYSYCVY = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(1, null, null, 6, null);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(YcaGN.ca3iT.aXYSYCVY()), null, null, new MY3jR(w7Cnq5AXYSYCVY, null), 3, null);
            androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.qLLw0g(new AAnYcst(w7Cnq5AXYSYCVY));
        }
    }
}
