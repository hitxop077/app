package kotlinx.coroutines.flow;

import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class BgOcqi extends kotlinx.coroutines.flow.internal.AAnYcst implements ItX6BnZf, RFQ3AA8, kotlinx.coroutines.flow.internal.NUIvmoc {
    public static final /* synthetic */ AtomicReferenceFieldUpdater fdmP9GD = AtomicReferenceFieldUpdater.newUpdater(BgOcqi.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;
    public int xINpNt2d;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BgOcqi.this.collect(null, this);
        }
    }

    public BgOcqi(Object obj) {
        this._state$volatile = obj;
    }

    @Override // kotlinx.coroutines.flow.AliKj1I
    public void aXYSYCVY() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ac A[Catch: all -> 0x0043, PHI: r2 r6 r7 r8 r11
  0x00ac: PHI (r2v8 kotlinx.coroutines.IDClkQ0) = 
  (r2v6 kotlinx.coroutines.IDClkQ0)
  (r2v7 kotlinx.coroutines.IDClkQ0)
  (r2v7 kotlinx.coroutines.IDClkQ0)
  (r2v13 kotlinx.coroutines.IDClkQ0)
 binds: [B:35:0x009d, B:51:0x00e0, B:53:0x00f2, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x00ac: PHI (r6v7 ??) = (r6v14 ??), (r6v15 ??), (r6v16 ??), (r6v17 ??) binds: [B:35:0x009d, B:51:0x00e0, B:53:0x00f2, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x00ac: PHI (r7v2 kotlinx.coroutines.flow.JQAVH) = 
  (r7v0 kotlinx.coroutines.flow.JQAVH)
  (r7v1 kotlinx.coroutines.flow.JQAVH)
  (r7v1 kotlinx.coroutines.flow.JQAVH)
  (r7v6 kotlinx.coroutines.flow.JQAVH)
 binds: [B:35:0x009d, B:51:0x00e0, B:53:0x00f2, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x00ac: PHI (r8v6 ??) = (r8v13 ??), (r8v14 ??), (r8v15 ??), (r8v16 ??) binds: [B:35:0x009d, B:51:0x00e0, B:53:0x00f2, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x00ac: PHI (r11v7 java.lang.Object) = (r11v5 java.lang.Object), (r11v6 java.lang.Object), (r11v6 java.lang.Object), (r11v19 java.lang.Object) binds: [B:35:0x009d, B:51:0x00e0, B:53:0x00f2, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ac, B:38:0x00b6, B:40:0x00bb, B:50:0x00dc, B:52:0x00e2, B:42:0x00c1, B:46:0x00c8, B:21:0x0060, B:24:0x0073, B:35:0x009d), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ac, B:38:0x00b6, B:40:0x00bb, B:50:0x00dc, B:52:0x00e2, B:42:0x00c1, B:46:0x00c8, B:21:0x0060, B:24:0x0073, B:35:0x009d), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ac, B:38:0x00b6, B:40:0x00bb, B:50:0x00dc, B:52:0x00e2, B:42:0x00c1, B:46:0x00c8, B:21:0x0060, B:24:0x0073, B:35:0x009d), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ac, B:38:0x00b6, B:40:0x00bb, B:50:0x00dc, B:52:0x00e2, B:42:0x00c1, B:46:0x00c8, B:21:0x0060, B:24:0x0073, B:35:0x009d), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    /* JADX WARN: Code duplicated, block: B:49:0x00db  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e2 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ac, B:38:0x00b6, B:40:0x00bb, B:50:0x00dc, B:52:0x00e2, B:42:0x00c1, B:46:0x00c8, B:21:0x0060, B:24:0x0073, B:35:0x009d), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [kotlinx.coroutines.flow.internal.LNd998w] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, kotlinx.coroutines.flow.Kuh1mAB7] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [kotlinx.coroutines.flow.internal.AAnYcst] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00e0 -> B:36:0x00ac). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00f2 -> B:36:0x00ac). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlinx.coroutines.flow.Qq2TyU2J, kotlinx.coroutines.flow.HicDZW
    public java.lang.Object collect(kotlinx.coroutines.flow.JQAVH r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.BgOcqi.collect(kotlinx.coroutines.flow.JQAVH, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.ItX6BnZf
    public boolean compareAndSet(Object obj, Object obj2) {
        if (obj == null) {
            obj = kotlinx.coroutines.flow.internal.JmXmcSi.eszJ2B0a;
        }
        if (obj2 == null) {
            obj2 = kotlinx.coroutines.flow.internal.JmXmcSi.eszJ2B0a;
        }
        return rJCQt16(obj, obj2);
    }

    @Override // kotlinx.coroutines.flow.AliKj1I
    public boolean eLbhX59K(Object obj) {
        setValue(obj);
        return true;
    }

    @Override // kotlinx.coroutines.flow.AliKj1I, kotlinx.coroutines.flow.JQAVH
    public Object emit(Object obj, Continuation continuation) {
        setValue(obj);
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.Qq2TyU2J
    public List eszJ2B0a() {
        return CollectionsKt.listOf(getValue());
    }

    @Override // kotlinx.coroutines.flow.ItX6BnZf, kotlinx.coroutines.flow.CWlPQz9u
    public Object getValue() {
        p257ib.EY5bX eY5bX = kotlinx.coroutines.flow.internal.JmXmcSi.eszJ2B0a;
        Object obj = fdmP9GD.get(this);
        if (obj == eY5bX) {
            return null;
        }
        return obj;
    }

    @Override // kotlinx.coroutines.flow.internal.NUIvmoc
    public HicDZW ivfTYNl(CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        return FsJiNjAN.zDWsfFRp(this, coroutineContext, i10, mY3jR);
    }

    public final boolean rJCQt16(Object obj, Object obj2) {
        int i10;
        kotlinx.coroutines.flow.internal.LNd998w[] lNd998wArrUTIfLNK0;
        synchronized (this) {
            Object obj3 = fdmP9GD.get(this);
            if (obj != null && !Intrinsics.areEqual(obj3, obj)) {
                return false;
            }
            if (Intrinsics.areEqual(obj3, obj2)) {
                return true;
            }
            fdmP9GD.set(this, obj2);
            int i11 = this.xINpNt2d;
            if ((i11 & 1) != 0) {
                this.xINpNt2d = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.xINpNt2d = i12;
            kotlinx.coroutines.flow.internal.LNd998w[] lNd998wArrUTIfLNK1 = uTIfLNK0();
            Unit unit = Unit.INSTANCE;
            while (true) {
                Kuh1mAB7[] kuh1mAB7Arr = (Kuh1mAB7[]) lNd998wArrUTIfLNK1;
                if (kuh1mAB7Arr != null) {
                    for (Kuh1mAB7 kuh1mAB7 : kuh1mAB7Arr) {
                        if (kuh1mAB7 != null) {
                            kuh1mAB7.dUI84();
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.xINpNt2d;
                    if (i10 == i12) {
                        this.xINpNt2d = i12 + 1;
                        return true;
                    }
                    lNd998wArrUTIfLNK0 = uTIfLNK0();
                    Unit unit2 = Unit.INSTANCE;
                }
                lNd998wArrUTIfLNK1 = lNd998wArrUTIfLNK0;
                i12 = i10;
            }
        }
    }

    @Override // kotlinx.coroutines.flow.ItX6BnZf
    public void setValue(Object obj) {
        if (obj == null) {
            obj = kotlinx.coroutines.flow.internal.JmXmcSi.eszJ2B0a;
        }
        rJCQt16(null, obj);
    }

    @Override // kotlinx.coroutines.flow.internal.AAnYcst
    /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
    public Kuh1mAB7 rjljd6i() {
        return new Kuh1mAB7();
    }

    @Override // kotlinx.coroutines.flow.internal.AAnYcst
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public Kuh1mAB7[] zPJpxWz(int i10) {
        return new Kuh1mAB7[i10];
    }
}
