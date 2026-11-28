package androidx.datastore.core;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ExceptionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VI3TfJlk implements ZKBAd {
    public final IMpOqqn aXYSYCVY;
    public final AXWzg4r eLbhX59K;
    public final File eszJ2B0a;
    public final AtomicBoolean ivfTYNl;
    public final p349lb.MY3jR osx7Pl0E;
    public final Function0 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VI3TfJlk.this.aXYSYCVY(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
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
            return VI3TfJlk.this.ivfTYNl(null, this);
        }
    }

    public VI3TfJlk(File file, IMpOqqn serializer, AXWzg4r coordinator, Function0 onClose) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        this.eszJ2B0a = file;
        this.aXYSYCVY = serializer;
        this.eLbhX59K = coordinator;
        this.zDWsfFRp = onClose;
        this.ivfTYNl = new AtomicBoolean(false);
        this.osx7Pl0E = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    }

    private final void osx7Pl0E() {
        if (this.ivfTYNl.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bb A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TryCatch #0 {all -> 0x00f0, blocks: (B:35:0x00bb, B:37:0x00c1, B:40:0x00ca, B:41:0x00ef, B:46:0x00f5, B:49:0x00fd, B:58:0x010c, B:60:0x0112, B:61:0x0115, B:56:0x010a, B:55:0x0107, B:24:0x007a, B:25:0x0096), top: B:64:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00f0, blocks: (B:35:0x00bb, B:37:0x00c1, B:40:0x00ca, B:41:0x00ef, B:46:0x00f5, B:49:0x00fd, B:58:0x010c, B:60:0x0112, B:61:0x0115, B:56:0x010a, B:55:0x0107, B:24:0x007a, B:25:0x0096), top: B:64:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, lb.MY3jR] */
    @Override // androidx.datastore.core.ZKBAd
    public Object aXYSYCVY(Function2 function2, Continuation continuation) throws IOException {
        AAnYcst aAnYcst;
        File file;
        VI3TfJlk vI3TfJlk;
        p349lb.MY3jR mY3jR;
        Gyx10a gyx10a;
        Throwable th2;
        RFQ3AA8 rfq3aa8;
        File file2;
        VI3TfJlk vI3TfJlk2;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r10 = aAnYcst.label;
        try {
            try {
                try {
                    try {
                        if (r10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            osx7Pl0E();
                            dUI84(this.eszJ2B0a);
                            p349lb.MY3jR mY3jR2 = this.osx7Pl0E;
                            aAnYcst.L$0 = this;
                            aAnYcst.L$1 = function2;
                            aAnYcst.L$2 = mY3jR2;
                            aAnYcst.label = 1;
                            if (mY3jR2.osx7Pl0E(null, aAnYcst) != coroutine_suspended) {
                                vI3TfJlk = this;
                                mY3jR = mY3jR2;
                            }
                            return coroutine_suspended;
                        }
                        if (r10 != 1) {
                            if (r10 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            rfq3aa8 = (RFQ3AA8) aAnYcst.L$3;
                            File file3 = (File) aAnYcst.L$2;
                            mY3jR = (p349lb.MY3jR) aAnYcst.L$1;
                            vI3TfJlk2 = (VI3TfJlk) aAnYcst.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                file2 = file3;
                                Unit unit = Unit.INSTANCE;
                                try {
                                    rfq3aa8.close();
                                    th = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                if (th == null) {
                                    throw th;
                                }
                                if (file2.exists() && !VVpVRy.eszJ2B0a(file2, vI3TfJlk2.eszJ2B0a)) {
                                    throw new IOException("Unable to rename " + file2 + " to " + vI3TfJlk2.eszJ2B0a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                }
                                Unit unit2 = Unit.INSTANCE;
                                mY3jR.dUI84(null);
                                return Unit.INSTANCE;
                            } catch (Throwable th4) {
                                th2 = th4;
                                try {
                                    rfq3aa8.close();
                                } catch (Throwable th5) {
                                    ExceptionsKt.addSuppressed(th2, th5);
                                }
                                throw th2;
                            }
                        }
                        p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) aAnYcst.L$2;
                        Function2 function3 = (Function2) aAnYcst.L$1;
                        vI3TfJlk = (VI3TfJlk) aAnYcst.L$0;
                        ResultKt.throwOnFailure(obj);
                        mY3jR = mY3jR3;
                        function2 = function3;
                        aAnYcst.L$0 = vI3TfJlk;
                        aAnYcst.L$1 = mY3jR;
                        aAnYcst.L$2 = file;
                        aAnYcst.L$3 = gyx10a;
                        aAnYcst.label = 2;
                        if (function2.invoke(gyx10a, aAnYcst) != coroutine_suspended) {
                            file2 = file;
                            vI3TfJlk2 = vI3TfJlk;
                            rfq3aa8 = gyx10a;
                            Unit unit3 = Unit.INSTANCE;
                            rfq3aa8.close();
                            th = null;
                            if (th == null) {
                                throw th;
                            }
                            if (file2.exists()) {
                                throw new IOException("Unable to rename " + file2 + " to " + vI3TfJlk2.eszJ2B0a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                            }
                            Unit unit4 = Unit.INSTANCE;
                            mY3jR.dUI84(null);
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th6) {
                        th2 = th6;
                        rfq3aa8 = gyx10a;
                        rfq3aa8.close();
                        throw th2;
                    }
                    gyx10a = new Gyx10a(file, vI3TfJlk.aXYSYCVY);
                } catch (IOException e10) {
                    e = e10;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(vI3TfJlk.eszJ2B0a.getAbsolutePath() + ".tmp");
            } catch (IOException e11) {
                e = e11;
                file = coroutine_suspended;
            }
        } catch (Throwable th7) {
            r10.dUI84(null);
            throw th7;
        }
    }

    @Override // androidx.datastore.core.RFQ3AA8
    public void close() {
        this.ivfTYNl.set(true);
        this.zDWsfFRp.invoke();
    }

    public final void dUI84(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IOException("Unable to create parent directories of " + file);
        }
    }

    @Override // androidx.datastore.core.ZKBAd
    public AXWzg4r eLbhX59K() {
        return this.eLbhX59K;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b A[Catch: all -> 0x007c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x007c, blocks: (B:31:0x007b, B:40:0x008c, B:39:0x0089, B:36:0x0084), top: B:52:0x0022, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [androidx.datastore.core.VI3TfJlk] */
    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.datastore.core.VI3TfJlk] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.datastore.core.VI3TfJlk$MY3jR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.datastore.core.VI3TfJlk] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.jvm.functions.Function3] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // androidx.datastore.core.ZKBAd
    public Object ivfTYNl(Function3 function3, Continuation continuation) throws Throwable {
        ?? mY3jR;
        Throwable th2;
        RFQ3AA8 rfq3aa8;
        ?? r10;
        ?? r11;
        if (continuation instanceof MY3jR) {
            MY3jR mY3jR2 = (MY3jR) continuation;
            int i10 = mY3jR2.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR2.label = i10 - Integer.MIN_VALUE;
                mY3jR = mY3jR2;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function3 = mY3jR.Z$0;
                rfq3aa8 = (RFQ3AA8) mY3jR.L$1;
                mY3jR = (VI3TfJlk) mY3jR.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    r11 = mY3jR;
                    r10 = function3;
                    try {
                        rfq3aa8.close();
                        th = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r10 != 0) {
                        p349lb.MY3jR.C1543MY3jR.eLbhX59K(r11.osx7Pl0E, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th4) {
                    th2 = th4;
                    try {
                        rfq3aa8.close();
                    } catch (Throwable th5) {
                        ExceptionsKt.addSuppressed(th2, th5);
                    }
                    throw th2;
                }
            }
            ResultKt.throwOnFailure(obj);
            osx7Pl0E();
            boolean zAXYSYCVY = p349lb.MY3jR.C1543MY3jR.aXYSYCVY(this.osx7Pl0E, null, 1, null);
            try {
                SFMiYa sFMiYa = new SFMiYa(this.eszJ2B0a, this.aXYSYCVY);
                try {
                    Boolean boolBoxBoolean = Boxing.boxBoolean(zAXYSYCVY);
                    mY3jR.L$0 = this;
                    mY3jR.L$1 = sFMiYa;
                    mY3jR.Z$0 = zAXYSYCVY;
                    mY3jR.label = 1;
                    Object objInvoke = function3.invoke(sFMiYa, boolBoxBoolean, mY3jR);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objInvoke;
                    r10 = zAXYSYCVY;
                    r11 = this;
                    rfq3aa8 = sFMiYa;
                    rfq3aa8.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r10 != 0) {
                        p349lb.MY3jR.C1543MY3jR.eLbhX59K(r11.osx7Pl0E, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th6) {
                    th2 = th6;
                    function3 = zAXYSYCVY;
                    mY3jR = this;
                    rfq3aa8 = sFMiYa;
                    rfq3aa8.close();
                    throw th2;
                }
            } catch (Throwable th7) {
                th = th7;
                function3 = zAXYSYCVY;
                mY3jR = this;
                if (function3 != 0) {
                    p349lb.MY3jR.C1543MY3jR.eLbhX59K(mY3jR.osx7Pl0E, null, 1, null);
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            if (function3 != 0) {
                p349lb.MY3jR.C1543MY3jR.eLbhX59K(mY3jR.osx7Pl0E, null, 1, null);
            }
            throw th;
        }
    }
}
