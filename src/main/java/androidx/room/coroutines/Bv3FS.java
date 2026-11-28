package androidx.room.coroutines;

import android.database.SQLException;
import androidx.room.B7egvu;
import androidx.room.DrXCNOo9;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS implements B7egvu, VVpVRy {
    public final boolean aXYSYCVY;
    public final ArrayDeque eLbhX59K;
    public final HicDZW eszJ2B0a;
    public final AtomicBoolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements DrXCNOo9, VVpVRy {
        public AAnYcst() {
        }

        @Override // androidx.room.XR9Xco
        public Object aXYSYCVY(String str, Function1 function1, Continuation continuation) {
            return Bv3FS.this.aXYSYCVY(str, function1, continuation);
        }

        @Override // androidx.room.coroutines.VVpVRy
        public subv8.AAnYcst eszJ2B0a() {
            return Bv3FS.this.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Bv3FS.this.aXYSYCVY(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class LNd998w {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[B7egvu.MY3jR.values().length];
            try {
                iArr[B7egvu.MY3jR.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[B7egvu.MY3jR.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[B7egvu.MY3jR.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements subv8.LNd998w {
        public final /* synthetic */ Bv3FS gmzPK;
        public final subv8.LNd998w njNibPNp;
        public final long vo5p9AUA;

        public MY3jR(Bv3FS bv3FS, subv8.LNd998w delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.gmzPK = bv3FS;
            this.njNibPNp = delegate;
            this.vo5p9AUA = rw06e.LNd998w.aXYSYCVY();
        }

        @Override // subv8.LNd998w
        public void c1pvtY(int i10, byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                this.njNibPNp.c1pvtY(i10, value);
            } else {
                subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // subv8.LNd998w, java.lang.AutoCloseable
        public void close() {
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                this.njNibPNp.close();
            } else {
                subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // subv8.LNd998w
        public void eImdmIyv(int i10) {
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                this.njNibPNp.eImdmIyv(i10);
            } else {
                subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // subv8.LNd998w
        public void fk0tr(int i10, double d10) {
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                this.njNibPNp.fk0tr(i10, d10);
            } else {
                subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // subv8.LNd998w
        public byte[] getBlob(int i10) {
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                return this.njNibPNp.getBlob(i10);
            }
            subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // subv8.LNd998w
        public int getColumnCount() {
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                return this.njNibPNp.getColumnCount();
            }
            subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // subv8.LNd998w
        public String getColumnName(int i10) {
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                return this.njNibPNp.getColumnName(i10);
            }
            subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // subv8.LNd998w
        public double getDouble(int i10) {
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                return this.njNibPNp.getDouble(i10);
            }
            subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // subv8.LNd998w
        public long getLong(int i10) {
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                return this.njNibPNp.getLong(i10);
            }
            subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // subv8.LNd998w
        public boolean iQJlO() {
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                return this.njNibPNp.iQJlO();
            }
            subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // subv8.LNd998w
        public boolean isNull(int i10) {
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                return this.njNibPNp.isNull(i10);
            }
            subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // subv8.LNd998w
        public void mdZSo(int i10, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                this.njNibPNp.mdZSo(i10, value);
            } else {
                subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // subv8.LNd998w
        public void reset() {
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                this.njNibPNp.reset();
            } else {
                subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // subv8.LNd998w
        public void sMxPLer(int i10, long j10) {
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                this.njNibPNp.sMxPLer(i10, j10);
            } else {
                subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // subv8.LNd998w
        public String xtQACAHT(int i10) {
            if (this.gmzPK.uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.vo5p9AUA == rw06e.LNd998w.aXYSYCVY()) {
                return this.njNibPNp.xtQACAHT(i10);
            }
            subv8.MY3jR.aXYSYCVY(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Bv3FS.this.rjljd6i(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public boolean aXYSYCVY;
        public final int eszJ2B0a;

        public RFQ3AA8(int i10, boolean z10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = z10;
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Bv3FS.this.yxejkub(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Bv3FS.this.zPJpxWz(false, this);
        }
    }

    public Bv3FS(HicDZW delegate, boolean z10) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.eszJ2B0a = delegate;
        this.aXYSYCVY = z10;
        this.eLbhX59K = new ArrayDeque();
        this.zDWsfFRp = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b2 A[Catch: all -> 0x00c6, TRY_LEAVE, TryCatch #3 {all -> 0x00c6, blocks: (B:51:0x00ae, B:53:0x00b2), top: B:78:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d6, code lost:
    
        if (r13.zPJpxWz(false, r0) == r1) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object yxejkub(androidx.room.B7egvu.MY3jR r12, kotlin.jvm.functions.Function2 r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.Bv3FS.yxejkub(androidx.room.B7egvu$MY3jR, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.room.XR9Xco
    public Object aXYSYCVY(String str, Function1 function1, Continuation continuation) {
        GU39Hcg gU39Hcg;
        p349lb.MY3jR mY3jR;
        Bv3FS bv3FS;
        if (continuation instanceof GU39Hcg) {
            gU39Hcg = (GU39Hcg) continuation;
            int i10 = gU39Hcg.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gU39Hcg.label = i10 - Integer.MIN_VALUE;
            } else {
                gU39Hcg = new GU39Hcg(continuation);
            }
        } else {
            gU39Hcg = new GU39Hcg(continuation);
        }
        Object obj = gU39Hcg.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (uTIfLNK0()) {
                subv8.MY3jR.aXYSYCVY(21, "Connection is recycled");
                throw new KotlinNothingValueException();
            }
            androidx.room.coroutines.MY3jR mY3jR2 = (androidx.room.coroutines.MY3jR) gU39Hcg.getContext().get(androidx.room.coroutines.MY3jR.vo5p9AUA);
            if (mY3jR2 == null || mY3jR2.aXYSYCVY() != this) {
                subv8.MY3jR.aXYSYCVY(21, "Attempted to use connection on a different coroutine");
                throw new KotlinNothingValueException();
            }
            mY3jR = this.eszJ2B0a;
            gU39Hcg.L$0 = this;
            gU39Hcg.L$1 = str;
            gU39Hcg.L$2 = function1;
            gU39Hcg.L$3 = mY3jR;
            gU39Hcg.label = 1;
            if (mY3jR.osx7Pl0E(null, gU39Hcg) == coroutine_suspended) {
                return coroutine_suspended;
            }
            bv3FS = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) gU39Hcg.L$3;
            function1 = (Function1) gU39Hcg.L$2;
            String str2 = (String) gU39Hcg.L$1;
            bv3FS = (Bv3FS) gU39Hcg.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR3;
            str = str2;
        }
        try {
            MY3jR mY3jR4 = new MY3jR(bv3FS, bv3FS.eszJ2B0a.iqeJCB(str));
            try {
                Object objInvoke = function1.invoke(mY3jR4);
                AutoCloseableKt.closeFinally(mY3jR4, null);
                mY3jR.dUI84(null);
                return objInvoke;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AutoCloseableKt.closeFinally(mY3jR4, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            mY3jR.dUI84(null);
            throw th4;
        }
    }

    @Override // androidx.room.B7egvu
    public Object eLbhX59K(B7egvu.MY3jR mY3jR, Function2 function2, Continuation continuation) {
        if (uTIfLNK0()) {
            subv8.MY3jR.aXYSYCVY(21, "Connection is recycled");
            throw new KotlinNothingValueException();
        }
        androidx.room.coroutines.MY3jR mY3jR2 = (androidx.room.coroutines.MY3jR) continuation.getContext().get(androidx.room.coroutines.MY3jR.vo5p9AUA);
        if (mY3jR2 != null && mY3jR2.aXYSYCVY() == this) {
            return yxejkub(mY3jR, function2, continuation);
        }
        subv8.MY3jR.aXYSYCVY(21, "Attempted to use connection on a different coroutine");
        throw new KotlinNothingValueException();
    }

    @Override // androidx.room.coroutines.VVpVRy
    public subv8.AAnYcst eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final boolean q1ORKN() {
        return this.aXYSYCVY;
    }

    public final HicDZW qLLw0g() {
        return this.eszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rjljd6i(B7egvu.MY3jR mY3jR, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        p349lb.MY3jR mY3jR2;
        Bv3FS bv3FS;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object obj = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            mY3jR2 = this.eszJ2B0a;
            n1vNRFSd.L$0 = this;
            n1vNRFSd.L$1 = mY3jR;
            n1vNRFSd.L$2 = mY3jR2;
            n1vNRFSd.label = 1;
            if (mY3jR2.osx7Pl0E(null, n1vNRFSd) == coroutine_suspended) {
                return coroutine_suspended;
            }
            bv3FS = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) n1vNRFSd.L$2;
            B7egvu.MY3jR mY3jR4 = (B7egvu.MY3jR) n1vNRFSd.L$1;
            bv3FS = (Bv3FS) n1vNRFSd.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR2 = mY3jR3;
            mY3jR = mY3jR4;
        }
        try {
            int size = bv3FS.eLbhX59K.size();
            if (bv3FS.eLbhX59K.isEmpty()) {
                int i12 = LNd998w.eszJ2B0a[mY3jR.ordinal()];
                if (i12 == 1) {
                    subv8.MY3jR.eszJ2B0a(bv3FS.eszJ2B0a, "BEGIN DEFERRED TRANSACTION");
                } else if (i12 == 2) {
                    subv8.MY3jR.eszJ2B0a(bv3FS.eszJ2B0a, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i12 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    subv8.MY3jR.eszJ2B0a(bv3FS.eszJ2B0a, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                subv8.MY3jR.eszJ2B0a(bv3FS.eszJ2B0a, "SAVEPOINT '" + size + '\'');
            }
            bv3FS.eLbhX59K.addLast(new RFQ3AA8(size, false));
            Unit unit = Unit.INSTANCE;
            mY3jR2.dUI84(null);
            return unit;
        } catch (Throwable th2) {
            mY3jR2.dUI84(null);
            throw th2;
        }
    }

    public final boolean uTIfLNK0() {
        return this.zDWsfFRp.get();
    }

    public final void uYRSwDm() {
        if (this.zDWsfFRp.compareAndSet(false, true)) {
            try {
                subv8.MY3jR.eszJ2B0a(this.eszJ2B0a, "ROLLBACK TRANSACTION");
            } catch (SQLException unused) {
            }
        }
    }

    @Override // androidx.room.B7egvu
    public Object zDWsfFRp(Continuation continuation) {
        if (uTIfLNK0()) {
            subv8.MY3jR.aXYSYCVY(21, "Connection is recycled");
            throw new KotlinNothingValueException();
        }
        androidx.room.coroutines.MY3jR mY3jR = (androidx.room.coroutines.MY3jR) continuation.getContext().get(androidx.room.coroutines.MY3jR.vo5p9AUA);
        if (mY3jR != null && mY3jR.aXYSYCVY() == this) {
            return Boxing.boxBoolean(!this.eLbhX59K.isEmpty());
        }
        subv8.MY3jR.aXYSYCVY(21, "Attempted to use connection on a different coroutine");
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zPJpxWz(boolean z10, Continuation continuation) {
        XbU7b xbU7b;
        Bv3FS bv3FS;
        p349lb.MY3jR mY3jR;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i10 = xbU7b.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(continuation);
            }
        } else {
            xbU7b = new XbU7b(continuation);
        }
        Object obj = xbU7b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            HicDZW hicDZW = this.eszJ2B0a;
            xbU7b.L$0 = this;
            xbU7b.L$1 = hicDZW;
            xbU7b.Z$0 = z10;
            xbU7b.label = 1;
            if (hicDZW.osx7Pl0E(null, xbU7b) == coroutine_suspended) {
                return coroutine_suspended;
            }
            bv3FS = this;
            mY3jR = hicDZW;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = xbU7b.Z$0;
            mY3jR = (p349lb.MY3jR) xbU7b.L$1;
            bv3FS = (Bv3FS) xbU7b.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            if (bv3FS.eLbhX59K.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) CollectionsKt.removeLast(bv3FS.eLbhX59K);
            if (!z10 || rfq3aa8.aXYSYCVY()) {
                if (bv3FS.eLbhX59K.isEmpty()) {
                    subv8.MY3jR.eszJ2B0a(bv3FS.eszJ2B0a, "ROLLBACK TRANSACTION");
                } else {
                    subv8.MY3jR.eszJ2B0a(bv3FS.eszJ2B0a, "ROLLBACK TRANSACTION TO SAVEPOINT '" + rfq3aa8.eszJ2B0a() + '\'');
                }
            } else if (bv3FS.eLbhX59K.isEmpty()) {
                subv8.MY3jR.eszJ2B0a(bv3FS.eszJ2B0a, "END TRANSACTION");
            } else {
                subv8.MY3jR.eszJ2B0a(bv3FS.eszJ2B0a, "RELEASE SAVEPOINT '" + rfq3aa8.eszJ2B0a() + '\'');
            }
            Unit unit = Unit.INSTANCE;
            mY3jR.dUI84(null);
            return unit;
        } catch (Throwable th2) {
            mY3jR.dUI84(null);
            throw th2;
        }
    }
}
