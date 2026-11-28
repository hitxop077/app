package p269io.ktor.client.plugins.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.H8UuVVi;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.RkdvoZ;
import p269io.ktor.utils.io.AliKj1I;
import p269io.ktor.utils.io.ItX6BnZf;
import p269io.ktor.utils.io.LNd998w;
import p269io.ktor.utils.io.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst {
    public static final /* synthetic */ AtomicReferenceFieldUpdater aXYSYCVY = AtomicReferenceFieldUpdater.newUpdater(AAnYcst.class, Object.class, "content");
    private volatile /* synthetic */ Object content;
    public final LNd998w eszJ2B0a;

    /* JADX INFO: renamed from: io.ktor.client.plugins.internal.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1422AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.ObjectRef<MY3jR> $copyTask;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1422AAnYcst(Ref.ObjectRef<MY3jR> objectRef, Continuation<? super C1422AAnYcst> continuation) {
            super(2, continuation);
            this.$copyTask = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C1422AAnYcst c1422AAnYcst = new C1422AAnYcst(this.$copyTask, continuation);
            c1422AAnYcst.L$0 = obj;
            return c1422AAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ItX6BnZf itX6BnZf, Continuation<? super Unit> continuation) {
            return ((C1422AAnYcst) create(itX6BnZf, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            if (p269io.ktor.utils.io.VVpVRy.zPJpxWz(r3, (byte[]) r11, 0, 0, r10, 6, null) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r11)
                goto L53
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1a:
                java.lang.Object r1 = r10.L$0
                io.ktor.utils.io.ItX6BnZf r1 = (p269io.ktor.utils.io.ItX6BnZf) r1
                kotlin.ResultKt.throwOnFailure(r11)
                goto L3b
            L22:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                r1 = r11
                io.ktor.utils.io.ItX6BnZf r1 = (p269io.ktor.utils.io.ItX6BnZf) r1
                kotlin.jvm.internal.Ref$ObjectRef<io.ktor.client.plugins.internal.AAnYcst$MY3jR> r11 = r10.$copyTask
                T r11 = r11.element
                io.ktor.client.plugins.internal.AAnYcst$MY3jR r11 = (io.ktor.client.plugins.internal.AAnYcst.MY3jR) r11
                r10.L$0 = r1
                r10.label = r3
                java.lang.Object r11 = r11.aXYSYCVY(r10)
                if (r11 != r0) goto L3b
                goto L52
            L3b:
                r4 = r11
                byte[] r4 = (byte[]) r4
                io.ktor.utils.io.HicDZW r3 = r1.eszJ2B0a()
                r11 = 0
                r10.L$0 = r11
                r10.label = r2
                r5 = 0
                r6 = 0
                r8 = 6
                r9 = 0
                r7 = r10
                java.lang.Object r11 = p269io.ktor.utils.io.VVpVRy.zPJpxWz(r3, r4, r5, r6, r7, r8, r9)
                if (r11 != r0) goto L53
            L52:
                return r0
            L53:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: p269io.ktor.client.plugins.internal.AAnYcst.C1422AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public AAnYcst(LNd998w origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.eszJ2B0a = origin;
        this.content = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, io.ktor.client.plugins.internal.AAnYcst$MY3jR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object] */
    public final LNd998w aXYSYCVY() throws Throwable {
        if (this.eszJ2B0a.dUI84() != null) {
            Throwable thDUI84 = this.eszJ2B0a.dUI84();
            Intrinsics.checkNotNull(thDUI84);
            throw thDUI84;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r10 = this.content;
        objectRef.element = r10;
        H8UuVVi h8UuVVi = null;
        byte b10 = 0;
        if (r10 == 0) {
            ?? mY3jR = new MY3jR(this, h8UuVVi, 1, b10 == true ? 1 : 0);
            objectRef.element = mY3jR;
            if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(aXYSYCVY, this, null, mY3jR)) {
                return ((MY3jR) objectRef.element).osx7Pl0E();
            }
            ?? r11 = this.content;
            Intrinsics.checkNotNull(r11);
            objectRef.element = r11;
        }
        return VVpVRy.uYRSwDm(OhhnIqrf.njNibPNp, null, false, new C1422AAnYcst(objectRef, null), 3, null).aXYSYCVY();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR {
        public final Lazy aXYSYCVY;
        public final /* synthetic */ AAnYcst eLbhX59K;
        public final H8UuVVi eszJ2B0a;

        /* JADX INFO: renamed from: io.ktor.client.plugins.internal.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1423MY3jR extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ AAnYcst this$0;
            final /* synthetic */ MY3jR this$1;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1423MY3jR(AAnYcst aAnYcst, MY3jR mY3jR, Continuation<? super C1423MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = aAnYcst;
                this.this$1 = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1423MY3jR c1423MY3jR = new C1423MY3jR(this.this$0, this.this$1, continuation);
                c1423MY3jR.L$0 = obj;
                return c1423MY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ItX6BnZf itX6BnZf, Continuation<? super Unit> continuation) {
                return ((C1423MY3jR) create(itX6BnZf, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x004e A[PHI: r1 r7 r11
  0x004e: PHI (r1v2 io.ktor.utils.io.ItX6BnZf) = (r1v5 io.ktor.utils.io.ItX6BnZf), (r1v16 io.ktor.utils.io.ItX6BnZf) binds: [B:33:0x00b4, B:19:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x004e: PHI (r7v2 tb.VI3TfJlk) = (r7v3 tb.VI3TfJlk), (r7v10 tb.VI3TfJlk) binds: [B:33:0x00b4, B:19:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x004e: PHI (r11v4 java.lang.Object) = (r11v11 java.lang.Object), (r11v0 java.lang.Object) binds: [B:33:0x00b4, B:19:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:27:0x0076 A[Catch: all -> 0x0026, TryCatch #1 {all -> 0x0026, blocks: (B:9:0x0021, B:44:0x00ee, B:25:0x006a, B:27:0x0076, B:29:0x0082, B:32:0x0098, B:35:0x00b7, B:36:0x00ba, B:38:0x00c4, B:41:0x00db, B:45:0x00f4, B:47:0x0100, B:50:0x0114, B:16:0x003d, B:19:0x004b, B:22:0x0059), top: B:54:0x000b }] */
            /* JADX WARN: Code duplicated, block: B:29:0x0082 A[Catch: all -> 0x0026, TryCatch #1 {all -> 0x0026, blocks: (B:9:0x0021, B:44:0x00ee, B:25:0x006a, B:27:0x0076, B:29:0x0082, B:32:0x0098, B:35:0x00b7, B:36:0x00ba, B:38:0x00c4, B:41:0x00db, B:45:0x00f4, B:47:0x0100, B:50:0x0114, B:16:0x003d, B:19:0x004b, B:22:0x0059), top: B:54:0x000b }] */
            /* JADX WARN: Code duplicated, block: B:31:0x0097  */
            /* JADX WARN: Code duplicated, block: B:32:0x0098 A[Catch: all -> 0x0026, PHI: r1 r7
  0x0098: PHI (r1v5 io.ktor.utils.io.ItX6BnZf) = (r1v6 io.ktor.utils.io.ItX6BnZf), (r1v6 io.ktor.utils.io.ItX6BnZf), (r1v13 io.ktor.utils.io.ItX6BnZf) binds: [B:28:0x0080, B:30:0x0095, B:22:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x0098: PHI (r7v3 tb.VI3TfJlk) = (r7v4 tb.VI3TfJlk), (r7v4 tb.VI3TfJlk), (r7v8 tb.VI3TfJlk) binds: [B:28:0x0080, B:30:0x0095, B:22:0x0059] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0026, blocks: (B:9:0x0021, B:44:0x00ee, B:25:0x006a, B:27:0x0076, B:29:0x0082, B:32:0x0098, B:35:0x00b7, B:36:0x00ba, B:38:0x00c4, B:41:0x00db, B:45:0x00f4, B:47:0x0100, B:50:0x0114, B:16:0x003d, B:19:0x004b, B:22:0x0059), top: B:54:0x000b }] */
            /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
            /* JADX WARN: Code duplicated, block: B:38:0x00c4 A[Catch: all -> 0x0026, Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:9:0x0021, B:36:0x00ba, B:38:0x00c4, B:41:0x00db, B:16:0x003d), top: B:54:0x000b }] */
            /* JADX WARN: Code duplicated, block: B:40:0x00da  */
            /* JADX WARN: Code duplicated, block: B:41:0x00db A[Catch: all -> 0x0026, Exception -> 0x00ee, PHI: r1 r7 r8
  0x00db: PHI (r1v1 ??) = (r1v21 ??), (r1v22 ??) binds: [B:39:0x00d8, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x00db: PHI (r7v1 tb.VI3TfJlk) = (r7v2 tb.VI3TfJlk), (r7v12 tb.VI3TfJlk) binds: [B:39:0x00d8, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x00db: PHI (r8v0 io.ktor.utils.io.ItX6BnZf) = (r8v1 io.ktor.utils.io.ItX6BnZf), (r8v8 io.ktor.utils.io.ItX6BnZf) binds: [B:39:0x00d8, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x00ee, blocks: (B:9:0x0021, B:36:0x00ba, B:38:0x00c4, B:41:0x00db, B:16:0x003d), top: B:54:0x000b }] */
            /* JADX WARN: Code duplicated, block: B:44:0x00ee A[Catch: all -> 0x0026, PHI: r1 r7 r8
  0x00ee: PHI (r1v7 ??) = (r1v0 ??), (r1v1 ??), (r1v4 ??), (r1v4 ??), (r1v20 ??) binds: [B:56:0x00ee, B:42:0x00eb, B:53:0x00ee, B:37:0x00c2, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x00ee: PHI (r7v5 tb.VI3TfJlk) = (r7v1 tb.VI3TfJlk), (r7v2 tb.VI3TfJlk), (r7v2 tb.VI3TfJlk), (r7v14 tb.VI3TfJlk) binds: [B:42:0x00eb, B:53:0x00ee, B:37:0x00c2, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x00ee: PHI (r8v6 io.ktor.utils.io.ItX6BnZf) = 
  (r8v0 io.ktor.utils.io.ItX6BnZf)
  (r8v1 io.ktor.utils.io.ItX6BnZf)
  (r8v1 io.ktor.utils.io.ItX6BnZf)
  (r8v10 io.ktor.utils.io.ItX6BnZf)
 binds: [B:42:0x00eb, B:53:0x00ee, B:37:0x00c2, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x0026, blocks: (B:9:0x0021, B:44:0x00ee, B:25:0x006a, B:27:0x0076, B:29:0x0082, B:32:0x0098, B:35:0x00b7, B:36:0x00ba, B:38:0x00c4, B:41:0x00db, B:45:0x00f4, B:47:0x0100, B:50:0x0114, B:16:0x003d, B:19:0x004b, B:22:0x0059), top: B:54:0x000b }] */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Not initialized variable reg: 7, insn: 0x0115: INVOKE (r7 I:tb.GU39Hcg) INTERFACE call: tb.GU39Hcg.close():void A[MD:():void (m)] (LINE:278), block:B:51:0x0115 */
            /* JADX WARN: Type inference failed for: r1v0, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v20, types: [tb.Gyx10a] */
            /* JADX WARN: Type inference failed for: r1v21 */
            /* JADX WARN: Type inference failed for: r1v22 */
            /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, tb.Gyx10a] */
            /* JADX WARN: Type inference failed for: r1v7, types: [tb.Gyx10a] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00c2 -> B:44:0x00ee). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00eb -> B:44:0x00ee). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    Method dump skipped, instruction units count: 290
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.internal.AAnYcst.MY3jR.C1423MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public MY3jR(AAnYcst aAnYcst, H8UuVVi savedResponse) {
            Intrinsics.checkNotNullParameter(savedResponse, "savedResponse");
            this.eLbhX59K = aAnYcst;
            this.eszJ2B0a = savedResponse;
            this.aXYSYCVY = LazyKt.lazy(new Function0() { // from class: io.ktor.client.plugins.internal.MY3jR
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AAnYcst.MY3jR.dUI84(this.njNibPNp);
                }
            });
        }

        public static final AliKj1I dUI84(MY3jR mY3jR) {
            return mY3jR.ivfTYNl();
        }

        public final Object aXYSYCVY(Continuation continuation) {
            if (!VVpVRy.dUI84(zDWsfFRp())) {
                zDWsfFRp().aXYSYCVY().osx7Pl0E(new RFQ3AA8());
            }
            return this.eszJ2B0a.rjljd6i(continuation);
        }

        public final H8UuVVi eLbhX59K() {
            return this.eszJ2B0a;
        }

        public final AliKj1I ivfTYNl() {
            return VVpVRy.uYRSwDm(OhhnIqrf.njNibPNp, Q5YIo.zDWsfFRp(), false, new C1423MY3jR(this.eLbhX59K, this, null), 2, null);
        }

        public final LNd998w osx7Pl0E() {
            return zDWsfFRp().aXYSYCVY();
        }

        public final AliKj1I zDWsfFRp() {
            return (AliKj1I) this.aXYSYCVY.getValue();
        }

        public /* synthetic */ MY3jR(AAnYcst aAnYcst, H8UuVVi h8UuVVi, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(aAnYcst, (i10 & 1) != 0 ? RkdvoZ.aXYSYCVY(null, 1, null) : h8UuVVi);
        }
    }
}
