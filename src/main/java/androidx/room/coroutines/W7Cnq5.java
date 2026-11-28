package androidx.room.coroutines;

import android.database.SQLException;
import androidx.room.B7egvu;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ExceptionsKt;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 implements androidx.room.coroutines.AAnYcst {
    public long fdmP9GD;
    public final Lx1jI gmzPK;
    public final subv8.RFQ3AA8 njNibPNp;
    public final Lx1jI vo5p9AUA;
    public boolean vskcqLTQ;
    public final AtomicBoolean xINpNt2d;
    public final ThreadLocal zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<B7egvu, Continuation<Object>, Object> $block;
        final /* synthetic */ Bv3FS $confinedConnection;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function2<? super B7egvu, ? super Continuation<Object>, ? extends Object> function2, Bv3FS bv3FS, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$confinedConnection = bv3FS;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$block, this.$confinedConnection, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function2<B7egvu, Continuation<Object>, Object> function2 = this.$block;
            Bv3FS bv3FS = this.$confinedConnection;
            this.label = 1;
            Object objInvoke = function2.invoke(bv3FS, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return W7Cnq5.this.iH2Sq1o7(false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<B7egvu, Continuation<Object>, Object> $block;
        final /* synthetic */ Ref.ObjectRef<Bv3FS> $connection;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function2<? super B7egvu, ? super Continuation<Object>, ? extends Object> function2, Ref.ObjectRef<Bv3FS> objectRef, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$connection = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$block, this.$connection, continuation);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.room.coroutines.W7Cnq5$RFQ3AA8 for r3v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r4)
                return r4
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L17:
                kotlin.ResultKt.throwOnFailure(r4)
                kotlin.jvm.functions.Function2<androidx.room.B7egvu, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> r4 = r3.$block
                kotlin.jvm.internal.Ref$ObjectRef<androidx.room.coroutines.Bv3FS> r1 = r3.$connection
                T r1 = r1.element
                r3.label = r2
                java.lang.Object r4 = r4.invoke(r1, r3)
                if (r4 != r0) goto L29
                return r0
            L29:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.W7Cnq5.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public W7Cnq5(final subv8.RFQ3AA8 driver, final String fileName) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.zYD7SXW6 = new ThreadLocal();
        this.xINpNt2d = new AtomicBoolean(false);
        Duration.Companion companion = Duration.INSTANCE;
        this.fdmP9GD = DurationKt.toDuration(30, DurationUnit.SECONDS);
        this.njNibPNp = driver;
        Lx1jI lx1jI = new Lx1jI(1, new Function0() { // from class: androidx.room.coroutines.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return W7Cnq5.oZ7qYn(driver, fileName);
            }
        });
        this.vo5p9AUA = lx1jI;
        this.gmzPK = lx1jI;
    }

    public static final subv8.AAnYcst oZ7qYn(subv8.RFQ3AA8 rfq3aa8, String str) {
        return rfq3aa8.eszJ2B0a(str);
    }

    public static final subv8.AAnYcst rjljd6i(subv8.RFQ3AA8 rfq3aa8, String str) {
        subv8.AAnYcst aAnYcstEszJ2B0a = rfq3aa8.eszJ2B0a(str);
        subv8.MY3jR.eszJ2B0a(aAnYcstEszJ2B0a, "PRAGMA query_only = 1");
        return aAnYcstEszJ2B0a;
    }

    public static final Unit uTIfLNK0(W7Cnq5 w7Cnq5, boolean z10) {
        w7Cnq5.q1ORKN(z10);
        return Unit.INSTANCE;
    }

    public static final subv8.AAnYcst zPJpxWz(subv8.RFQ3AA8 rfq3aa8, String str) {
        return rfq3aa8.eszJ2B0a(str);
    }

    @Override // androidx.room.coroutines.AAnYcst, java.lang.AutoCloseable
    public void close() {
        if (this.xINpNt2d.compareAndSet(false, true)) {
            this.vo5p9AUA.eLbhX59K();
            this.gmzPK.eLbhX59K();
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x013d A[Catch: all -> 0x0177, TRY_LEAVE, TryCatch #3 {all -> 0x0177, blocks: (B:64:0x0123, B:68:0x0132, B:70:0x013d, B:80:0x017b, B:81:0x0182), top: B:103:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x015d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0165 A[Catch: all -> 0x0176, TRY_LEAVE, TryCatch #2 {all -> 0x0176, blocks: (B:74:0x015f, B:76:0x0165), top: B:101:0x015f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x017b A[Catch: all -> 0x0177, TRY_ENTER, TryCatch #3 {all -> 0x0177, blocks: (B:64:0x0123, B:68:0x0132, B:70:0x013d, B:80:0x017b, B:81:0x0182), top: B:103:0x0123 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, androidx.room.coroutines.Bv3FS] */
    @Override // androidx.room.coroutines.AAnYcst
    public Object iH2Sq1o7(boolean z10, Function2 function2, Continuation continuation) {
        MY3jR mY3jR;
        Ref.ObjectRef objectRef;
        Throwable th2;
        Lx1jI lx1jI;
        Lx1jI lx1jI2;
        CoroutineContext coroutineContext;
        W7Cnq5 w7Cnq5;
        Function2 function3;
        Ref.ObjectRef objectRef2;
        T t10;
        Ref.ObjectRef objectRef3;
        Bv3FS bv3FS;
        final boolean z11 = z10;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object objDUI84 = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        boolean z12 = false;
        if (i11 != 0) {
            if (i11 == 1) {
                ResultKt.throwOnFailure(objDUI84);
                return objDUI84;
            }
            if (i11 == 2) {
                ResultKt.throwOnFailure(objDUI84);
                return objDUI84;
            }
            if (i11 == 3) {
                z11 = mY3jR.Z$0;
                objectRef2 = (Ref.ObjectRef) mY3jR.L$5;
                CoroutineContext coroutineContext2 = (CoroutineContext) mY3jR.L$4;
                Ref.ObjectRef objectRef4 = (Ref.ObjectRef) mY3jR.L$3;
                lx1jI2 = (Lx1jI) mY3jR.L$2;
                function3 = (Function2) mY3jR.L$1;
                w7Cnq5 = (W7Cnq5) mY3jR.L$0;
                try {
                    ResultKt.throwOnFailure(objDUI84);
                    coroutineContext = coroutineContext2;
                    objectRef = objectRef4;
                    try {
                        HicDZW hicDZWRjljd6i = ((HicDZW) objDUI84).rjljd6i(coroutineContext);
                        if (w7Cnq5.vo5p9AUA != w7Cnq5.gmzPK && z11) {
                            z12 = true;
                        }
                        objectRef2.element = new Bv3FS(hicDZWRjljd6i, z12);
                        t10 = objectRef.element;
                        if (t10 != 0) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        CoroutineContext coroutineContextQLLw0g = w7Cnq5.qLLw0g((Bv3FS) t10);
                        RFQ3AA8 rfq3aa8 = new RFQ3AA8(function3, objectRef, null);
                        mY3jR.L$0 = lx1jI2;
                        mY3jR.L$1 = objectRef;
                        mY3jR.L$2 = null;
                        mY3jR.L$3 = null;
                        mY3jR.L$4 = null;
                        mY3jR.L$5 = null;
                        mY3jR.label = 4;
                        objDUI84 = kotlinx.coroutines.HicDZW.dUI84(coroutineContextQLLw0g, rfq3aa8, mY3jR);
                        if (objDUI84 != coroutine_suspended) {
                            objectRef3 = objectRef;
                            lx1jI = lx1jI2;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th2 = th3;
                        lx1jI = lx1jI2;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    objectRef = objectRef4;
                    lx1jI = lx1jI2;
                    throw th2;
                }
            }
            if (i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef3 = (Ref.ObjectRef) mY3jR.L$1;
            lx1jI = (Lx1jI) mY3jR.L$0;
            try {
                ResultKt.throwOnFailure(objDUI84);
            } catch (Throwable th5) {
                objectRef = objectRef3;
                th2 = th5;
            }
            try {
                bv3FS = (Bv3FS) objectRef3.element;
                if (bv3FS != null) {
                    bv3FS.uYRSwDm();
                    bv3FS.qLLw0g().zPJpxWz();
                    lx1jI.ivfTYNl(bv3FS.qLLw0g());
                }
            } catch (Throwable unused) {
            }
            return objDUI84;
        }
        ResultKt.throwOnFailure(objDUI84);
        if (isClosed()) {
            subv8.MY3jR.aXYSYCVY(21, "Connection pool is closed");
            throw new KotlinNothingValueException();
        }
        Bv3FS bv3FSAXYSYCVY = (Bv3FS) this.zYD7SXW6.get();
        if (bv3FSAXYSYCVY == null) {
            androidx.room.coroutines.MY3jR mY3jR2 = (androidx.room.coroutines.MY3jR) mY3jR.getContext().get(androidx.room.coroutines.MY3jR.vo5p9AUA);
            bv3FSAXYSYCVY = mY3jR2 != null ? mY3jR2.aXYSYCVY() : null;
        }
        if (bv3FSAXYSYCVY == null) {
            Lx1jI lx1jI3 = z11 ? this.vo5p9AUA : this.gmzPK;
            objectRef = new Ref.ObjectRef();
            try {
                CoroutineContext context = mY3jR.getContext();
                long j10 = this.fdmP9GD;
                Function0 function0 = new Function0() { // from class: androidx.room.coroutines.XbU7b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return W7Cnq5.uTIfLNK0(this.njNibPNp, z11);
                    }
                };
                mY3jR.L$0 = this;
                mY3jR.L$1 = function2;
                mY3jR.L$2 = lx1jI3;
                mY3jR.L$3 = objectRef;
                mY3jR.L$4 = context;
                mY3jR.L$5 = objectRef;
                mY3jR.Z$0 = z11;
                mY3jR.label = 3;
                Object objAXYSYCVY = lx1jI3.aXYSYCVY(j10, function0, mY3jR);
                if (objAXYSYCVY != coroutine_suspended) {
                    lx1jI2 = lx1jI3;
                    objDUI84 = objAXYSYCVY;
                    coroutineContext = context;
                    w7Cnq5 = this;
                    function3 = function2;
                    objectRef2 = objectRef;
                    HicDZW hicDZWRjljd6i2 = ((HicDZW) objDUI84).rjljd6i(coroutineContext);
                    if (w7Cnq5.vo5p9AUA != w7Cnq5.gmzPK) {
                        z12 = true;
                    }
                    objectRef2.element = new Bv3FS(hicDZWRjljd6i2, z12);
                    t10 = objectRef.element;
                    if (t10 != 0) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    CoroutineContext coroutineContextQLLw0g2 = w7Cnq5.qLLw0g((Bv3FS) t10);
                    RFQ3AA8 rfq3aa9 = new RFQ3AA8(function3, objectRef, null);
                    mY3jR.L$0 = lx1jI2;
                    mY3jR.L$1 = objectRef;
                    mY3jR.L$2 = null;
                    mY3jR.L$3 = null;
                    mY3jR.L$4 = null;
                    mY3jR.L$5 = null;
                    mY3jR.label = 4;
                    objDUI84 = kotlinx.coroutines.HicDZW.dUI84(coroutineContextQLLw0g2, rfq3aa9, mY3jR);
                    if (objDUI84 != coroutine_suspended) {
                        objectRef3 = objectRef;
                        lx1jI = lx1jI2;
                        bv3FS = (Bv3FS) objectRef3.element;
                        if (bv3FS != null) {
                            bv3FS.uYRSwDm();
                            bv3FS.qLLw0g().zPJpxWz();
                            lx1jI.ivfTYNl(bv3FS.qLLw0g());
                        }
                        return objDUI84;
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
                lx1jI = lx1jI3;
            }
        } else {
            if (!z11 && bv3FSAXYSYCVY.q1ORKN()) {
                subv8.MY3jR.aXYSYCVY(1, "Cannot upgrade connection from reader to writer");
                throw new KotlinNothingValueException();
            }
            if (mY3jR.getContext().get(androidx.room.coroutines.MY3jR.vo5p9AUA) == null) {
                CoroutineContext coroutineContextQLLw0g3 = qLLw0g(bv3FSAXYSYCVY);
                AAnYcst aAnYcst = new AAnYcst(function2, bv3FSAXYSYCVY, null);
                mY3jR.label = 1;
                Object objDUI85 = kotlinx.coroutines.HicDZW.dUI84(coroutineContextQLLw0g3, aAnYcst, mY3jR);
                if (objDUI85 != coroutine_suspended) {
                    return objDUI85;
                }
            } else {
                mY3jR.label = 2;
                Object objInvoke = function2.invoke(bv3FSAXYSYCVY, mY3jR);
                if (objInvoke != coroutine_suspended) {
                    return objInvoke;
                }
            }
        }
        return coroutine_suspended;
        try {
            throw th2;
        } catch (Throwable th7) {
            try {
                Bv3FS bv3FS2 = (Bv3FS) objectRef.element;
                if (bv3FS2 == null) {
                    throw th7;
                }
                bv3FS2.uYRSwDm();
                bv3FS2.qLLw0g().zPJpxWz();
                lx1jI.ivfTYNl(bv3FS2.qLLw0g());
                throw th7;
            } catch (Throwable th8) {
                ExceptionsKt.addSuppressed(th2, th8);
                throw th7;
            }
        }
    }

    public final boolean isClosed() {
        return this.xINpNt2d.get();
    }

    public final void q1ORKN(boolean z10) {
        String str = z10 ? "reader" : "writer";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Timed out attempting to acquire a " + str + " connection.");
        sb2.append('\n');
        sb2.append('\n');
        sb2.append("Writer pool:");
        sb2.append('\n');
        this.gmzPK.zDWsfFRp(sb2);
        sb2.append("Reader pool:");
        sb2.append('\n');
        this.vo5p9AUA.zDWsfFRp(sb2);
        try {
            subv8.MY3jR.aXYSYCVY(5, sb2.toString());
            throw new KotlinNothingValueException();
        } catch (SQLException e10) {
            if (this.vskcqLTQ) {
                throw e10;
            }
            e10.printStackTrace();
        }
    }

    public final CoroutineContext qLLw0g(Bv3FS bv3FS) {
        return new androidx.room.coroutines.MY3jR(bv3FS).plus(rw06e.LNd998w.eszJ2B0a(this.zYD7SXW6, bv3FS));
    }

    public W7Cnq5(final subv8.RFQ3AA8 driver, final String fileName, int i10, int i11) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.zYD7SXW6 = new ThreadLocal();
        this.xINpNt2d = new AtomicBoolean(false);
        Duration.Companion companion = Duration.INSTANCE;
        this.fdmP9GD = DurationKt.toDuration(30, DurationUnit.SECONDS);
        if (i10 <= 0) {
            throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
        }
        if (i11 > 0) {
            this.njNibPNp = driver;
            this.vo5p9AUA = new Lx1jI(i10, new Function0() { // from class: androidx.room.coroutines.RFQ3AA8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return W7Cnq5.rjljd6i(driver, fileName);
                }
            });
            this.gmzPK = new Lx1jI(i11, new Function0() { // from class: androidx.room.coroutines.LNd998w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return W7Cnq5.zPJpxWz(driver, fileName);
                }
            });
            return;
        }
        throw new IllegalArgumentException("Maximum number of writers must be greater than 0");
    }
}
