package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ExceptionsKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MNBnd extends O5Z56VT6 {
    public final androidx.compose.runtime.HicDZW aXYSYCVY;
    public final kotlinx.coroutines.IMpOqqn bsO5Vo;
    public final RFQ3AA8 c1pvtY;
    public List dUI84;
    public final Object eLbhX59K;
    public long eszJ2B0a;
    public Throwable ivfTYNl;
    public boolean jAM6dcNA;
    public kotlinx.coroutines.SFMiYa mTWLV;
    public final kotlinx.coroutines.flow.ItX6BnZf n84TFkA9;
    public androidx.collection.UjGBKKw oZ7qYn;
    public final List osx7Pl0E;
    public boolean oyaOvpOs;
    public final Map q1ORKN;
    public final List qLLw0g;
    public int rJCQt16;
    public final androidx.compose.runtime.collection.AAnYcst rjljd6i;
    public AAnYcst rtsRj;
    public final CoroutineContext sMxPLer;
    public final Map uTIfLNK0;
    public List uYRSwDm;
    public Set yxejkub;
    public kotlinx.coroutines.IDClkQ0 zDWsfFRp;
    public final List zPJpxWz;
    public static final MY3jR eImdmIyv = new MY3jR(null);
    public static final int mK94T = 8;
    public static final kotlinx.coroutines.flow.ItX6BnZf eTQUrp = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(ltl6b3m.MY3jR.eLbhX59K());
    public static final AtomicReference nyeBEo = new AtomicReference(Boolean.FALSE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Exception aXYSYCVY;
        public final boolean eszJ2B0a;

        public AAnYcst(boolean z10, Exception exc) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = exc;
        }

        public Exception eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends Lambda implements Function1 {
        final /* synthetic */ EY5bX $composition;
        final /* synthetic */ androidx.collection.UjGBKKw $modifiedValues;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(EY5bX eY5bX, androidx.collection.UjGBKKw ujGBKKw) {
            super(1);
            this.$composition = eY5bX;
            this.$modifiedValues = ujGBKKw;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m175invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m175invoke(Object obj) {
            this.$composition.jAM6dcNA(obj);
            androidx.collection.UjGBKKw ujGBKKw = this.$modifiedValues;
            if (ujGBKKw != null) {
                ujGBKKw.oZ7qYn(obj);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function0 {
        final /* synthetic */ EY5bX $composition;
        final /* synthetic */ androidx.collection.UjGBKKw $modifiedValues;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(androidx.collection.UjGBKKw ujGBKKw, EY5bX eY5bX) {
            super(0);
            this.$modifiedValues = ujGBKKw;
            this.$composition = eY5bX;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m176invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m176invoke() {
            androidx.collection.UjGBKKw ujGBKKw = this.$modifiedValues;
            EY5bX eY5bX = this.$composition;
            Object[] objArr = ujGBKKw.aXYSYCVY;
            long[] jArr = ujGBKKw.eszJ2B0a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            eY5bX.jAM6dcNA(objArr[(i10 << 3) + i12]);
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        return;
                    }
                }
                if (i10 == length) {
                    return;
                } else {
                    i10++;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function1 {
        final /* synthetic */ EY5bX $composition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(EY5bX eY5bX) {
            super(1);
            this.$composition = eY5bX;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m177invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m177invoke(Object obj) {
            this.$composition.eszJ2B0a(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ Function3<kotlinx.coroutines.QLaNltKD, D4KLUvX, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ D4KLUvX $parentFrameClock;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function2 {
            final /* synthetic */ MNBnd this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(MNBnd mNBnd) {
                super(2);
                this.this$0 = mNBnd;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Set<? extends Object>) obj, (androidx.compose.runtime.snapshots.Lx1jI) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(Set<? extends Object> set, androidx.compose.runtime.snapshots.Lx1jI lx1jI) {
                kotlinx.coroutines.SFMiYa sFMiYaAkPTh9t;
                Object obj = this.this$0.eLbhX59K;
                MNBnd mNBnd = this.this$0;
                synchronized (obj) {
                    try {
                        if (((LNd998w) mNBnd.n84TFkA9.getValue()).compareTo(LNd998w.Idle) >= 0) {
                            androidx.collection.UjGBKKw ujGBKKw = mNBnd.oZ7qYn;
                            if (set instanceof androidx.compose.runtime.collection.LNd998w) {
                                androidx.collection.ECK8f eCK8fELbhX59K = ((androidx.compose.runtime.collection.LNd998w) set).eLbhX59K();
                                Object[] objArr = eCK8fELbhX59K.aXYSYCVY;
                                long[] jArr = eCK8fELbhX59K.eszJ2B0a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j10 = jArr[i10];
                                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                                            for (int i12 = 0; i12 < i11; i12++) {
                                                if ((255 & j10) < 128) {
                                                    Object obj2 = objArr[(i10 << 3) + i12];
                                                    if (!(obj2 instanceof androidx.compose.runtime.snapshots.Qq2TyU2J) || ((androidx.compose.runtime.snapshots.Qq2TyU2J) obj2).jdF33N(androidx.compose.runtime.snapshots.W7Cnq5.eszJ2B0a(1))) {
                                                        ujGBKKw.oZ7qYn(obj2);
                                                    }
                                                }
                                                j10 >>= 8;
                                            }
                                            if (i11 != 8) {
                                                break;
                                            }
                                        }
                                        if (i10 == length) {
                                            break;
                                        } else {
                                            i10++;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj3 : set) {
                                    if (!(obj3 instanceof androidx.compose.runtime.snapshots.Qq2TyU2J) || ((androidx.compose.runtime.snapshots.Qq2TyU2J) obj3).jdF33N(androidx.compose.runtime.snapshots.W7Cnq5.eszJ2B0a(1))) {
                                        ujGBKKw.oZ7qYn(obj3);
                                    }
                                }
                            }
                            sFMiYaAkPTh9t = mNBnd.akPTh9t();
                        } else {
                            sFMiYaAkPTh9t = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (sFMiYaAkPTh9t != null) {
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYaAkPTh9t.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function3<kotlinx.coroutines.QLaNltKD, D4KLUvX, Continuation<? super Unit>, Object> $block;
            final /* synthetic */ D4KLUvX $parentFrameClock;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(Function3<? super kotlinx.coroutines.QLaNltKD, ? super D4KLUvX, ? super Continuation<? super Unit>, ? extends Object> function3, D4KLUvX d4KLUvX, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$block = function3;
                this.$parentFrameClock = d4KLUvX;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$block, this.$parentFrameClock, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    Function3<kotlinx.coroutines.QLaNltKD, D4KLUvX, Continuation<? super Unit>, Object> function3 = this.$block;
                    D4KLUvX d4KLUvX = this.$parentFrameClock;
                    this.label = 1;
                    if (function3.invoke(qLaNltKD, d4KLUvX, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public JQAVH(Function3<? super kotlinx.coroutines.QLaNltKD, ? super D4KLUvX, ? super Continuation<? super Unit>, ? extends Object> function3, D4KLUvX d4KLUvX, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$block = function3;
            this.$parentFrameClock = d4KLUvX;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            JQAVH jqavh = MNBnd.this.new JQAVH(this.$block, this.$parentFrameClock, continuation);
            jqavh.L$0 = obj;
            return jqavh;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x009f A[Catch: all -> 0x00a3, TryCatch #2 {all -> 0x00a3, blocks: (B:28:0x0099, B:30:0x009f, B:33:0x00a5), top: B:58:0x0099 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x00ce A[Catch: all -> 0x00d2, TryCatch #1 {all -> 0x00d2, blocks: (B:44:0x00c8, B:46:0x00ce, B:49:0x00d4), top: B:56:0x00c8 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.IDClkQ0 iDClkQ0Yxejkub;
            androidx.compose.runtime.snapshots.XbU7b xbU7b;
            Throwable th2;
            List listGbFHS2;
            Object obj2;
            MNBnd mNBnd;
            Object obj3;
            MNBnd mNBnd2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xbU7b = (androidx.compose.runtime.snapshots.XbU7b) this.L$1;
                iDClkQ0Yxejkub = (kotlinx.coroutines.IDClkQ0) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    xbU7b.dispose();
                    obj3 = MNBnd.this.eLbhX59K;
                    mNBnd2 = MNBnd.this;
                    synchronized (obj3) {
                        try {
                            if (mNBnd2.zDWsfFRp == iDClkQ0Yxejkub) {
                                mNBnd2.zDWsfFRp = null;
                            }
                            mNBnd2.akPTh9t();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    MNBnd.eImdmIyv.zDWsfFRp(MNBnd.this.c1pvtY);
                    return Unit.INSTANCE;
                } catch (Throwable th4) {
                    th2 = th4;
                    xbU7b.dispose();
                    obj2 = MNBnd.this.eLbhX59K;
                    mNBnd = MNBnd.this;
                    synchronized (obj2) {
                        try {
                            if (mNBnd.zDWsfFRp == iDClkQ0Yxejkub) {
                                mNBnd.zDWsfFRp = null;
                            }
                            mNBnd.akPTh9t();
                            MNBnd.eImdmIyv.zDWsfFRp(MNBnd.this.c1pvtY);
                            throw th2;
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
            }
            ResultKt.throwOnFailure(obj);
            iDClkQ0Yxejkub = kotlinx.coroutines.FtzTzIH2.yxejkub(((kotlinx.coroutines.QLaNltKD) this.L$0).getCoroutineContext());
            MNBnd.this.pIeOLUO0(iDClkQ0Yxejkub);
            androidx.compose.runtime.snapshots.XbU7b xbU7bRjljd6i = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.rjljd6i(new AAnYcst(MNBnd.this));
            MNBnd.eImdmIyv.eLbhX59K(MNBnd.this.c1pvtY);
            try {
                Object obj4 = MNBnd.this.eLbhX59K;
                MNBnd mNBnd3 = MNBnd.this;
                synchronized (obj4) {
                    listGbFHS2 = mNBnd3.gbFHS2();
                }
                int size = listGbFHS2.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((EY5bX) listGbFHS2.get(i11)).n84TFkA9();
                }
                MY3jR mY3jR = new MY3jR(this.$block, this.$parentFrameClock, null);
                this.L$0 = iDClkQ0Yxejkub;
                this.L$1 = xbU7bRjljd6i;
                this.label = 1;
                if (kotlinx.coroutines.YcaGN.dUI84(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                xbU7b = xbU7bRjljd6i;
                xbU7b.dispose();
                obj3 = MNBnd.this.eLbhX59K;
                mNBnd2 = MNBnd.this;
                synchronized (obj3) {
                    if (mNBnd2.zDWsfFRp == iDClkQ0Yxejkub) {
                        mNBnd2.zDWsfFRp = null;
                    }
                    mNBnd2.akPTh9t();
                    MNBnd.eImdmIyv.zDWsfFRp(MNBnd.this.c1pvtY);
                    return Unit.INSTANCE;
                }
            } catch (Throwable th6) {
                xbU7b = xbU7bRjljd6i;
                th2 = th6;
                xbU7b.dispose();
                obj2 = MNBnd.this.eLbhX59K;
                mNBnd = MNBnd.this;
                synchronized (obj2) {
                    if (mNBnd.zDWsfFRp == iDClkQ0Yxejkub) {
                        mNBnd.zDWsfFRp = null;
                    }
                    mNBnd.akPTh9t();
                }
                MNBnd.eImdmIyv.zDWsfFRp(MNBnd.this.c1pvtY);
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        ShutDown,
        ShuttingDown,
        Inactive,
        InactivePendingWork,
        Idle,
        PendingWork
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.collection.UjGBKKw $alreadyComposed;
            final /* synthetic */ androidx.collection.UjGBKKw $modifiedValues;
            final /* synthetic */ Set<Object> $modifiedValuesSet;
            final /* synthetic */ List<EY5bX> $toApply;
            final /* synthetic */ androidx.collection.UjGBKKw $toComplete;
            final /* synthetic */ List<ROakya> $toInsert;
            final /* synthetic */ androidx.collection.UjGBKKw $toLateApply;
            final /* synthetic */ List<EY5bX> $toRecompose;
            final /* synthetic */ MNBnd this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(MNBnd mNBnd, androidx.collection.UjGBKKw ujGBKKw, androidx.collection.UjGBKKw ujGBKKw2, List<EY5bX> list, List<ROakya> list2, androidx.collection.UjGBKKw ujGBKKw3, List<EY5bX> list3, androidx.collection.UjGBKKw ujGBKKw4, Set<? extends Object> set) {
                super(1);
                this.this$0 = mNBnd;
                this.$modifiedValues = ujGBKKw;
                this.$alreadyComposed = ujGBKKw2;
                this.$toRecompose = list;
                this.$toInsert = list2;
                this.$toLateApply = ujGBKKw3;
                this.$toApply = list3;
                this.$toComplete = ujGBKKw4;
                this.$modifiedValuesSet = set;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:101:0x018f  */
            /* JADX WARN: Code duplicated, block: B:106:0x01a2  */
            /* JADX WARN: Code duplicated, block: B:109:0x01b1 A[Catch: all -> 0x01d3, Exception -> 0x01d5, TryCatch #10 {Exception -> 0x01d5, blocks: (B:104:0x0199, B:107:0x01a3, B:109:0x01b1, B:111:0x01bd, B:113:0x01c3), top: B:231:0x0199, outer: #2 }] */
            /* JADX WARN: Code duplicated, block: B:111:0x01bd A[Catch: all -> 0x01d3, Exception -> 0x01d5, TryCatch #10 {Exception -> 0x01d5, blocks: (B:104:0x0199, B:107:0x01a3, B:109:0x01b1, B:111:0x01bd, B:113:0x01c3), top: B:231:0x0199, outer: #2 }] */
            /* JADX WARN: Code duplicated, block: B:113:0x01c3 A[Catch: all -> 0x01d3, Exception -> 0x01d5, TRY_LEAVE, TryCatch #10 {Exception -> 0x01d5, blocks: (B:104:0x0199, B:107:0x01a3, B:109:0x01b1, B:111:0x01bd, B:113:0x01c3), top: B:231:0x0199, outer: #2 }] */
            /* JADX WARN: Code duplicated, block: B:123:0x01e3  */
            /* JADX WARN: Code duplicated, block: B:125:0x01e7 A[LOOP:4: B:107:0x01a3->B:125:0x01e7, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:138:0x020d A[Catch: all -> 0x00e1, TryCatch #2 {all -> 0x00e1, blocks: (B:11:0x0049, B:12:0x0050, B:23:0x0082, B:24:0x0083, B:25:0x0089, B:27:0x0092, B:30:0x009d, B:32:0x00a6, B:44:0x00dd, B:58:0x00ff, B:59:0x0102, B:53:0x00f4, B:60:0x0103, B:96:0x0184, B:99:0x018b, B:100:0x018e, B:89:0x016c, B:102:0x0193, B:126:0x01ee, B:138:0x020d, B:139:0x0211, B:141:0x0215, B:142:0x0216, B:144:0x022a, B:145:0x022b, B:136:0x0209, B:137:0x020c, B:133:0x0202, B:157:0x0256, B:159:0x025f, B:188:0x02f1, B:190:0x02f7, B:191:0x02fa, B:193:0x0303, B:199:0x031d, B:163:0x026e, B:164:0x0272, B:187:0x02f0, B:200:0x032a, B:201:0x032b, B:208:0x0341, B:209:0x0344, B:206:0x033b, B:210:0x0345, B:211:0x0346, B:146:0x022c, B:148:0x0233, B:150:0x023f, B:155:0x0250, B:140:0x0212, B:104:0x0199, B:107:0x01a3, B:109:0x01b1, B:111:0x01bd, B:113:0x01c3, B:13:0x0051, B:15:0x005b, B:16:0x0060, B:22:0x0079, B:165:0x0273, B:167:0x027e, B:169:0x028a, B:171:0x0290, B:174:0x029a, B:175:0x029d, B:177:0x02a9, B:179:0x02b7, B:181:0x02bd, B:185:0x02da, B:184:0x02cc, B:186:0x02df, B:33:0x00b1, B:35:0x00b8, B:40:0x00ca, B:42:0x00d1), top: B:218:0x0049, inners: #1, #3, #8, #10, #14, #15, #16 }] */
            /* JADX WARN: Code duplicated, block: B:227:0x0212 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:231:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:235:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:252:0x01ee A[EDGE_INSN: B:252:0x01ee->B:126:0x01ee BREAK  A[LOOP:4: B:107:0x01a3->B:125:0x01e7], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:253:0x01ee A[EDGE_INSN: B:253:0x01ee->B:126:0x01ee BREAK  A[LOOP:4: B:107:0x01a3->B:125:0x01e7], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:255:0x016c A[EDGE_INSN: B:255:0x016c->B:89:0x016c BREAK  A[LOOP:6: B:66:0x0121->B:85:0x0161], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:256:0x016c A[EDGE_INSN: B:256:0x016c->B:89:0x016c BREAK  A[LOOP:6: B:66:0x0121->B:85:0x0161], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:258:0x0154 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:65:0x0120  */
            /* JADX WARN: Code duplicated, block: B:69:0x0133  */
            /* JADX WARN: Code duplicated, block: B:71:0x013d  */
            /* JADX WARN: Code duplicated, block: B:73:0x0143  */
            /* JADX WARN: Code duplicated, block: B:83:0x015d  */
            /* JADX WARN: Code duplicated, block: B:85:0x0161 A[LOOP:6: B:66:0x0121->B:85:0x0161, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:88:0x016a  */
            public final void invoke(long j10) {
                List<EY5bX> list;
                Set<Object> set;
                Set<Object> set2;
                androidx.collection.UjGBKKw ujGBKKw;
                Object[] objArr;
                char c10;
                long[] jArr;
                long j11;
                int length;
                int i10;
                int i11;
                long j12;
                int i12;
                int i13;
                Object[] objArr2;
                long[] jArr2;
                int length2;
                int i14;
                long j13;
                Object[] objArr3;
                int i15;
                int i16;
                List<EY5bX> list2;
                if (this.this$0.pXVfQS()) {
                    MNBnd mNBnd = this.this$0;
                    Uax1Qkb uax1Qkb = Uax1Qkb.eszJ2B0a;
                    Object objEszJ2B0a = uax1Qkb.eszJ2B0a("Recomposer:animation");
                    try {
                        mNBnd.aXYSYCVY.n84TFkA9(j10);
                        androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.uYRSwDm();
                        Unit unit = Unit.INSTANCE;
                        uax1Qkb.aXYSYCVY(objEszJ2B0a);
                    } catch (Throwable th2) {
                        Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a);
                        throw th2;
                    }
                }
                MNBnd mNBnd2 = this.this$0;
                androidx.collection.UjGBKKw ujGBKKw2 = this.$modifiedValues;
                androidx.collection.UjGBKKw ujGBKKw3 = this.$alreadyComposed;
                List<EY5bX> list3 = this.$toRecompose;
                List<ROakya> list4 = this.$toInsert;
                androidx.collection.UjGBKKw ujGBKKw4 = this.$toLateApply;
                List<EY5bX> list5 = this.$toApply;
                androidx.collection.UjGBKKw ujGBKKw5 = this.$toComplete;
                Set<Object> set3 = this.$modifiedValuesSet;
                Object objEszJ2B0a2 = Uax1Qkb.eszJ2B0a.eszJ2B0a("Recomposer:recompose");
                try {
                    mNBnd2.asrpyB();
                    synchronized (mNBnd2.eLbhX59K) {
                        try {
                            androidx.compose.runtime.collection.AAnYcst aAnYcst = mNBnd2.rjljd6i;
                            int iBsO5Vo = aAnYcst.bsO5Vo();
                            if (iBsO5Vo > 0) {
                                Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
                                int i17 = 0;
                                while (true) {
                                    Object[] objArr4 = objArrOyaOvpOs;
                                    list3.add((EY5bX) objArrOyaOvpOs[i17]);
                                    i17++;
                                    if (i17 >= iBsO5Vo) {
                                        break;
                                    } else {
                                        objArrOyaOvpOs = objArr4;
                                    }
                                }
                            }
                            mNBnd2.rjljd6i.q1ORKN();
                            Unit unit2 = Unit.INSTANCE;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    ujGBKKw2.uTIfLNK0();
                    ujGBKKw3.uTIfLNK0();
                    while (true) {
                        if (list3.isEmpty() && list4.isEmpty()) {
                            break;
                        }
                        try {
                            try {
                                int size = list3.size();
                                for (int i18 = 0; i18 < size; i18++) {
                                    EY5bX eY5bX = list3.get(i18);
                                    EY5bX eY5bXIQPti = mNBnd2.iQPti(eY5bX, ujGBKKw2);
                                    if (eY5bXIQPti != null) {
                                        list5.add(eY5bXIQPti);
                                        Unit unit3 = Unit.INSTANCE;
                                    }
                                    ujGBKKw3.oZ7qYn(eY5bX);
                                }
                                list3.clear();
                                if (ujGBKKw2.ivfTYNl() || mNBnd2.rjljd6i.eImdmIyv()) {
                                    synchronized (mNBnd2.eLbhX59K) {
                                        try {
                                            List listGbFHS2 = mNBnd2.gbFHS2();
                                            int size2 = listGbFHS2.size();
                                            for (int i19 = 0; i19 < size2; i19++) {
                                                EY5bX eY5bX2 = (EY5bX) listGbFHS2.get(i19);
                                                if (!ujGBKKw3.eszJ2B0a(eY5bX2) && eY5bX2.osx7Pl0E(set3)) {
                                                    list3.add(eY5bX2);
                                                }
                                            }
                                            androidx.compose.runtime.collection.AAnYcst aAnYcst2 = mNBnd2.rjljd6i;
                                            int iBsO5Vo2 = aAnYcst2.bsO5Vo();
                                            int i20 = 0;
                                            int i21 = 0;
                                            while (i20 < iBsO5Vo2) {
                                                EY5bX eY5bX3 = (EY5bX) aAnYcst2.oyaOvpOs()[i20];
                                                if (ujGBKKw3.eszJ2B0a(eY5bX3) || list3.contains(eY5bX3)) {
                                                    set2 = set3;
                                                    if (i21 > 0) {
                                                        aAnYcst2.oyaOvpOs()[i20 - i21] = aAnYcst2.oyaOvpOs()[i20];
                                                    }
                                                } else {
                                                    set2 = set3;
                                                    list3.add(eY5bX3);
                                                    i21++;
                                                }
                                                i20++;
                                                set3 = set2;
                                            }
                                            set = set3;
                                            int i22 = iBsO5Vo2 - i21;
                                            ArraysKt.fill(aAnYcst2.oyaOvpOs(), (Object) null, i22, iBsO5Vo2);
                                            aAnYcst2.egsKh(i22);
                                            Unit unit4 = Unit.INSTANCE;
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    }
                                } else {
                                    set = set3;
                                }
                                if (list3.isEmpty()) {
                                    try {
                                        Lx1jI.invokeSuspend$fillToInsert(list4, mNBnd2);
                                        while (!list4.isEmpty()) {
                                            ujGBKKw4.bsO5Vo(mNBnd2.yRhi0ouT(list4, ujGBKKw2));
                                            Lx1jI.invokeSuspend$fillToInsert(list4, mNBnd2);
                                        }
                                    } catch (Exception e10) {
                                        MNBnd.pGHyP(mNBnd2, e10, null, true, 2, null);
                                        Lx1jI.invokeSuspend$clearRecompositionState(mNBnd2, list3, list4, list5, ujGBKKw4, ujGBKKw5, ujGBKKw2, ujGBKKw3);
                                    }
                                }
                                set3 = set;
                            } catch (Throwable th5) {
                                th = th5;
                                list = list3;
                                list.clear();
                                throw th;
                            }
                        } catch (Exception e11) {
                            MNBnd.pGHyP(mNBnd2, e11, null, true, 2, null);
                            list = list3;
                            try {
                                Lx1jI.invokeSuspend$clearRecompositionState(mNBnd2, list, list4, list5, ujGBKKw4, ujGBKKw5, ujGBKKw2, ujGBKKw3);
                                list.clear();
                            } catch (Throwable th6) {
                                th = th6;
                                list.clear();
                                throw th;
                            }
                        }
                        Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a2);
                    }
                    if (list5.isEmpty()) {
                        if (ujGBKKw4.ivfTYNl()) {
                            ujGBKKw5.n84TFkA9(ujGBKKw4);
                            objArr = ujGBKKw4.aXYSYCVY;
                            c10 = 7;
                            jArr = ujGBKKw4.eszJ2B0a;
                            j11 = 128;
                            length = jArr.length - 2;
                            if (length >= 0) {
                                i10 = 0;
                                while (true) {
                                    i11 = length;
                                    j12 = jArr[i10];
                                    ujGBKKw = ujGBKKw2;
                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        length = i11;
                                        if (i10 != length) {
                                            break;
                                            break;
                                        } else {
                                            i10++;
                                            ujGBKKw2 = ujGBKKw;
                                        }
                                    } else {
                                        i12 = 8 - ((~(i10 - i11)) >>> 31);
                                        for (i13 = 0; i13 < i12; i13++) {
                                            if ((j12 & 255) < 128) {
                                                ((EY5bX) objArr[(i10 << 3) + i13]).zPJpxWz();
                                            }
                                            j12 >>= 8;
                                        }
                                        if (i12 == 8) {
                                            break;
                                            break;
                                        }
                                        length = i11;
                                        if (i10 != length) {
                                            break;
                                            break;
                                        } else {
                                            i10++;
                                            ujGBKKw2 = ujGBKKw;
                                        }
                                    }
                                }
                            } else {
                                ujGBKKw = ujGBKKw2;
                            }
                            ujGBKKw4.uTIfLNK0();
                            ujGBKKw2 = ujGBKKw;
                        } else {
                            c10 = 7;
                            j11 = 128;
                        }
                        if (ujGBKKw5.ivfTYNl()) {
                            objArr2 = ujGBKKw5.aXYSYCVY;
                            jArr2 = ujGBKKw5.eszJ2B0a;
                            length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                i14 = 0;
                                while (true) {
                                    j13 = jArr2[i14];
                                    objArr3 = objArr2;
                                    if ((((~j13) << c10) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        i15 = 8 - ((~(i14 - length2)) >>> 31);
                                        for (i16 = 0; i16 < i15; i16++) {
                                            if ((j13 & 255) < j11) {
                                                ((EY5bX) objArr3[(i14 << 3) + i16]).oZ7qYn();
                                            }
                                            j13 >>= 8;
                                        }
                                        if (i15 == 8) {
                                            break;
                                            break;
                                        }
                                    }
                                    if (i14 != length2) {
                                        break;
                                        break;
                                    } else {
                                        i14++;
                                        objArr2 = objArr3;
                                    }
                                }
                            }
                            ujGBKKw5.uTIfLNK0();
                            synchronized (mNBnd2.eLbhX59K) {
                                mNBnd2.akPTh9t();
                                androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.dUI84();
                                ujGBKKw3.uTIfLNK0();
                                ujGBKKw2.uTIfLNK0();
                                mNBnd2.yxejkub = null;
                                Unit unit5 = Unit.INSTANCE;
                            }
                        } else {
                            synchronized (mNBnd2.eLbhX59K) {
                                mNBnd2.akPTh9t();
                                androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.dUI84();
                                ujGBKKw3.uTIfLNK0();
                                ujGBKKw2.uTIfLNK0();
                                mNBnd2.yxejkub = null;
                                Unit unit6 = Unit.INSTANCE;
                            }
                        }
                    } else {
                        mNBnd2.eszJ2B0a = mNBnd2.htsFy() + 1;
                        try {
                            try {
                                int size3 = list5.size();
                                for (int i23 = 0; i23 < size3; i23++) {
                                    ujGBKKw5.oZ7qYn(list5.get(i23));
                                }
                                int size4 = list5.size();
                                for (int i24 = 0; i24 < size4; i24++) {
                                    list5.get(i24).mTWLV();
                                }
                                list5.clear();
                                if (ujGBKKw4.ivfTYNl()) {
                                    try {
                                        try {
                                            ujGBKKw5.n84TFkA9(ujGBKKw4);
                                            objArr = ujGBKKw4.aXYSYCVY;
                                            c10 = 7;
                                            jArr = ujGBKKw4.eszJ2B0a;
                                            j11 = 128;
                                            length = jArr.length - 2;
                                            if (length >= 0) {
                                                i10 = 0;
                                                while (true) {
                                                    i11 = length;
                                                    j12 = jArr[i10];
                                                    ujGBKKw = ujGBKKw2;
                                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        length = i11;
                                                        if (i10 != length) {
                                                            break;
                                                            break;
                                                        } else {
                                                            i10++;
                                                            ujGBKKw2 = ujGBKKw;
                                                        }
                                                    } else {
                                                        i12 = 8 - ((~(i10 - i11)) >>> 31);
                                                        while (i13 < i12) {
                                                            if ((j12 & 255) < 128) {
                                                                try {
                                                                    ((EY5bX) objArr[(i10 << 3) + i13]).zPJpxWz();
                                                                } catch (Exception e12) {
                                                                    e = e12;
                                                                    MNBnd.pGHyP(mNBnd2, e, null, false, 6, null);
                                                                    try {
                                                                        Lx1jI.invokeSuspend$clearRecompositionState(mNBnd2, list3, list4, list5, ujGBKKw4, ujGBKKw5, ujGBKKw, ujGBKKw3);
                                                                        ujGBKKw4.uTIfLNK0();
                                                                        Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a2);
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                        ujGBKKw4 = ujGBKKw4;
                                                                        ujGBKKw4.uTIfLNK0();
                                                                        throw th;
                                                                    }
                                                                }
                                                            }
                                                            j12 >>= 8;
                                                        }
                                                        if (i12 == 8) {
                                                            break;
                                                        }
                                                        length = i11;
                                                        if (i10 != length) {
                                                            break;
                                                        }
                                                        i10++;
                                                        ujGBKKw2 = ujGBKKw;
                                                    }
                                                }
                                            } else {
                                                ujGBKKw = ujGBKKw2;
                                            }
                                            ujGBKKw4.uTIfLNK0();
                                            ujGBKKw2 = ujGBKKw;
                                        } catch (Exception e13) {
                                            e = e13;
                                            ujGBKKw = ujGBKKw2;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        ujGBKKw4.uTIfLNK0();
                                        throw th;
                                    }
                                } else {
                                    c10 = 7;
                                    j11 = 128;
                                }
                                if (ujGBKKw5.ivfTYNl()) {
                                    try {
                                        try {
                                            objArr2 = ujGBKKw5.aXYSYCVY;
                                            jArr2 = ujGBKKw5.eszJ2B0a;
                                            length2 = jArr2.length - 2;
                                            if (length2 >= 0) {
                                                i14 = 0;
                                                while (true) {
                                                    j13 = jArr2[i14];
                                                    objArr3 = objArr2;
                                                    if ((((~j13) << c10) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        i15 = 8 - ((~(i14 - length2)) >>> 31);
                                                        while (i16 < i15) {
                                                            if ((j13 & 255) < j11) {
                                                                ((EY5bX) objArr3[(i14 << 3) + i16]).oZ7qYn();
                                                            }
                                                            j13 >>= 8;
                                                        }
                                                        if (i15 == 8) {
                                                            break;
                                                        }
                                                    }
                                                    if (i14 != length2) {
                                                        break;
                                                    }
                                                    i14++;
                                                    objArr2 = objArr3;
                                                }
                                            }
                                            ujGBKKw5.uTIfLNK0();
                                            synchronized (mNBnd2.eLbhX59K) {
                                                mNBnd2.akPTh9t();
                                            }
                                            androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.dUI84();
                                            ujGBKKw3.uTIfLNK0();
                                            ujGBKKw2.uTIfLNK0();
                                            mNBnd2.yxejkub = null;
                                            Unit unit7 = Unit.INSTANCE;
                                        } catch (Throwable th9) {
                                            th = th9;
                                            ujGBKKw5.uTIfLNK0();
                                            throw th;
                                        }
                                    } catch (Exception e14) {
                                        MNBnd.pGHyP(mNBnd2, e14, null, false, 6, null);
                                        try {
                                            Lx1jI.invokeSuspend$clearRecompositionState(mNBnd2, list3, list4, list5, ujGBKKw4, ujGBKKw5, ujGBKKw2, ujGBKKw3);
                                            ujGBKKw5.uTIfLNK0();
                                        } catch (Throwable th10) {
                                            th = th10;
                                            ujGBKKw5 = ujGBKKw5;
                                            ujGBKKw5.uTIfLNK0();
                                            throw th;
                                        }
                                    }
                                } else {
                                    synchronized (mNBnd2.eLbhX59K) {
                                        mNBnd2.akPTh9t();
                                        androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.dUI84();
                                        ujGBKKw3.uTIfLNK0();
                                        ujGBKKw2.uTIfLNK0();
                                        mNBnd2.yxejkub = null;
                                        Unit unit8 = Unit.INSTANCE;
                                    }
                                }
                            } catch (Exception e15) {
                                MNBnd.pGHyP(mNBnd2, e15, null, false, 6, null);
                                try {
                                    Lx1jI.invokeSuspend$clearRecompositionState(mNBnd2, list3, list4, list5, ujGBKKw4, ujGBKKw5, ujGBKKw2, ujGBKKw3);
                                    list5.clear();
                                } catch (Throwable th11) {
                                    th = th11;
                                    list2 = list5;
                                    list2.clear();
                                    throw th;
                                }
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            list2 = list5;
                            list2.clear();
                            throw th;
                        }
                    }
                    Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a2);
                } catch (Throwable th13) {
                    Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a2);
                    throw th13;
                }
            }
        }

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:21:0x0077 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:22:0x0079 A[Catch: all -> 0x002b, LOOP:1: B:12:0x0043->B:22:0x0079, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000d, B:6:0x001a, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0071, B:24:0x0084, B:27:0x0091, B:29:0x009c, B:31:0x00a6, B:33:0x00ac, B:34:0x00b6, B:37:0x00be, B:38:0x00c1, B:41:0x00d1, B:43:0x00dc, B:45:0x00e6, B:47:0x00ec, B:48:0x00f9, B:51:0x0101, B:52:0x0104, B:22:0x0079), top: B:57:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00bc A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:37:0x00be A[Catch: all -> 0x002b, LOOP:3: B:27:0x0091->B:37:0x00be, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000d, B:6:0x001a, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0071, B:24:0x0084, B:27:0x0091, B:29:0x009c, B:31:0x00a6, B:33:0x00ac, B:34:0x00b6, B:37:0x00be, B:38:0x00c1, B:41:0x00d1, B:43:0x00dc, B:45:0x00e6, B:47:0x00ec, B:48:0x00f9, B:51:0x0101, B:52:0x0104, B:22:0x0079), top: B:57:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:50:0x00ff A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:51:0x0101 A[Catch: all -> 0x002b, LOOP:5: B:41:0x00d1->B:51:0x0101, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000d, B:6:0x001a, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0071, B:24:0x0084, B:27:0x0091, B:29:0x009c, B:31:0x00a6, B:33:0x00ac, B:34:0x00b6, B:37:0x00be, B:38:0x00c1, B:41:0x00d1, B:43:0x00dc, B:45:0x00e6, B:47:0x00ec, B:48:0x00f9, B:51:0x0101, B:52:0x0104, B:22:0x0079), top: B:57:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:61:0x0084 A[EDGE_INSN: B:61:0x0084->B:24:0x0084 BREAK  A[LOOP:1: B:12:0x0043->B:22:0x0079], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:66:0x00c1 A[EDGE_INSN: B:66:0x00c1->B:38:0x00c1 BREAK  A[LOOP:3: B:27:0x0091->B:37:0x00be], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:71:0x0104 A[EDGE_INSN: B:71:0x0104->B:52:0x0104 BREAK  A[LOOP:5: B:41:0x00d1->B:51:0x0101], SYNTHETIC] */
        public static final void invokeSuspend$clearRecompositionState(MNBnd mNBnd, List<EY5bX> list, List<ROakya> list2, List<EY5bX> list3, androidx.collection.UjGBKKw ujGBKKw, androidx.collection.UjGBKKw ujGBKKw2, androidx.collection.UjGBKKw ujGBKKw3, androidx.collection.UjGBKKw ujGBKKw4) {
            char c10;
            long j10;
            long j11;
            synchronized (mNBnd.eLbhX59K) {
                try {
                    list.clear();
                    list2.clear();
                    int size = list3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        EY5bX eY5bX = list3.get(i10);
                        eY5bX.oyaOvpOs();
                        mNBnd.k1RnCK1W(eY5bX);
                    }
                    list3.clear();
                    Object[] objArr = ujGBKKw.aXYSYCVY;
                    long[] jArr = ujGBKKw.eszJ2B0a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i11 = 0;
                        j10 = 255;
                        while (true) {
                            long j12 = jArr[i11];
                            c10 = 7;
                            j11 = -9187201950435737472L;
                            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i11 != length) {
                                    break;
                                    break;
                                }
                                i11++;
                            } else {
                                int i12 = 8 - ((~(i11 - length)) >>> 31);
                                for (int i13 = 0; i13 < i12; i13++) {
                                    if ((j12 & 255) < 128) {
                                        EY5bX eY5bX2 = (EY5bX) objArr[(i11 << 3) + i13];
                                        eY5bX2.oyaOvpOs();
                                        mNBnd.k1RnCK1W(eY5bX2);
                                    }
                                    j12 >>= 8;
                                }
                                if (i12 != 8) {
                                    break;
                                } else if (i11 != length) {
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                        }
                    } else {
                        c10 = 7;
                        j10 = 255;
                        j11 = -9187201950435737472L;
                    }
                    ujGBKKw.uTIfLNK0();
                    Object[] objArr2 = ujGBKKw2.aXYSYCVY;
                    long[] jArr2 = ujGBKKw2.eszJ2B0a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i14 = 0;
                        while (true) {
                            long j13 = jArr2[i14];
                            if ((((~j13) << c10) & j13 & j11) == j11) {
                                if (i14 != length2) {
                                    break;
                                    break;
                                }
                                i14++;
                            } else {
                                int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                for (int i16 = 0; i16 < i15; i16++) {
                                    if ((j13 & j10) < 128) {
                                        ((EY5bX) objArr2[(i14 << 3) + i16]).oZ7qYn();
                                    }
                                    j13 >>= 8;
                                }
                                if (i15 != 8) {
                                    break;
                                } else if (i14 != length2) {
                                    break;
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    ujGBKKw2.uTIfLNK0();
                    ujGBKKw3.uTIfLNK0();
                    Object[] objArr3 = ujGBKKw4.aXYSYCVY;
                    long[] jArr3 = ujGBKKw4.eszJ2B0a;
                    int length3 = jArr3.length - 2;
                    if (length3 >= 0) {
                        int i17 = 0;
                        while (true) {
                            long j14 = jArr3[i17];
                            if ((((~j14) << c10) & j14 & j11) == j11) {
                                if (i17 != length3) {
                                    break;
                                    break;
                                }
                                i17++;
                            } else {
                                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                                for (int i19 = 0; i19 < i18; i19++) {
                                    if ((j14 & j10) < 128) {
                                        EY5bX eY5bX3 = (EY5bX) objArr3[(i17 << 3) + i19];
                                        eY5bX3.oyaOvpOs();
                                        mNBnd.k1RnCK1W(eY5bX3);
                                    }
                                    j14 >>= 8;
                                }
                                if (i18 != 8) {
                                    break;
                                } else if (i17 != length3) {
                                    break;
                                } else {
                                    i17++;
                                }
                            }
                        }
                    }
                    ujGBKKw4.uTIfLNK0();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$fillToInsert(List<ROakya> list, MNBnd mNBnd) {
            list.clear();
            synchronized (mNBnd.eLbhX59K) {
                try {
                    List list2 = mNBnd.qLLw0g;
                    int size = list2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        list.add((ROakya) list2.get(i10));
                    }
                    mNBnd.qLLw0g.clear();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:14:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:17:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:20:0x00df  */
        /* JADX WARN: Code duplicated, block: B:23:0x0101  */
        /* JADX WARN: Code duplicated, block: B:25:0x010f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0101 -> B:24:0x0109). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x010f -> B:12:0x00ac). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 283
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.MNBnd.Lx1jI.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, D4KLUvX d4KLUvX, Continuation<? super Unit> continuation) {
            Lx1jI lx1jI = MNBnd.this.new Lx1jI(continuation);
            lx1jI.L$0 = d4KLUvX;
            return lx1jI.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eLbhX59K(RFQ3AA8 rfq3aa8) {
            ltl6b3m.W7Cnq5 w7Cnq5;
            ltl6b3m.W7Cnq5 w7Cnq5Add;
            do {
                w7Cnq5 = (ltl6b3m.W7Cnq5) MNBnd.eTQUrp.getValue();
                w7Cnq5Add = w7Cnq5.add((Object) rfq3aa8);
                if (w7Cnq5 == w7Cnq5Add) {
                    return;
                }
            } while (!MNBnd.eTQUrp.compareAndSet(w7Cnq5, w7Cnq5Add));
        }

        public final void zDWsfFRp(RFQ3AA8 rfq3aa8) {
            ltl6b3m.W7Cnq5 w7Cnq5;
            ltl6b3m.W7Cnq5 w7Cnq5Remove;
            do {
                w7Cnq5 = (ltl6b3m.W7Cnq5) MNBnd.eTQUrp.getValue();
                w7Cnq5Remove = w7Cnq5.remove((Object) rfq3aa8);
                if (w7Cnq5 == w7Cnq5Remove) {
                    return;
                }
            } while (!MNBnd.eTQUrp.compareAndSet(w7Cnq5, w7Cnq5Remove));
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        public N1vNRFSd() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m178invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m178invoke() {
            kotlinx.coroutines.SFMiYa sFMiYaAkPTh9t;
            Object obj = MNBnd.this.eLbhX59K;
            MNBnd mNBnd = MNBnd.this;
            synchronized (obj) {
                sFMiYaAkPTh9t = mNBnd.akPTh9t();
                if (((LNd998w) mNBnd.n84TFkA9.getValue()).compareTo(LNd998w.ShuttingDown) <= 0) {
                    throw kotlinx.coroutines.AjKBk.eszJ2B0a("Recomposer shutdown; frame clock awaiter will never resume", mNBnd.ivfTYNl);
                }
            }
            if (sFMiYaAkPTh9t != null) {
                Result.Companion companion = Result.INSTANCE;
                sFMiYaAkPTh9t.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 {
        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            W7Cnq5 w7Cnq5 = new W7Cnq5(continuation);
            w7Cnq5.L$0 = obj;
            return w7Cnq5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(LNd998w lNd998w, Continuation<? super Boolean> continuation) {
            return ((W7Cnq5) create(lNd998w, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((LNd998w) this.L$0) == LNd998w.ShutDown);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ Throwable $throwable;
            final /* synthetic */ MNBnd this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(MNBnd mNBnd, Throwable th2) {
                super(1);
                this.this$0 = mNBnd;
                this.$throwable = th2;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th2) {
                Object obj = this.this$0.eLbhX59K;
                MNBnd mNBnd = this.this$0;
                Throwable th3 = this.$throwable;
                synchronized (obj) {
                    if (th3 == null) {
                        th3 = null;
                    } else if (th2 != null) {
                        try {
                            if (th2 instanceof CancellationException) {
                                th2 = null;
                            }
                            if (th2 != null) {
                                ExceptionsKt.addSuppressed(th3, th2);
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    mNBnd.ivfTYNl = th3;
                    mNBnd.n84TFkA9.setValue(LNd998w.ShutDown);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        public XbU7b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            kotlinx.coroutines.SFMiYa sFMiYa;
            kotlinx.coroutines.SFMiYa sFMiYa2;
            CancellationException cancellationExceptionEszJ2B0a = kotlinx.coroutines.AjKBk.eszJ2B0a("Recomposer effect job completed", th2);
            Object obj = MNBnd.this.eLbhX59K;
            MNBnd mNBnd = MNBnd.this;
            synchronized (obj) {
                try {
                    kotlinx.coroutines.IDClkQ0 iDClkQ0 = mNBnd.zDWsfFRp;
                    sFMiYa = null;
                    if (iDClkQ0 != null) {
                        mNBnd.n84TFkA9.setValue(LNd998w.ShuttingDown);
                        if (mNBnd.jAM6dcNA) {
                            if (mNBnd.mTWLV != null) {
                                sFMiYa2 = mNBnd.mTWLV;
                            }
                            mNBnd.mTWLV = null;
                            iDClkQ0.q1ORKN(new MY3jR(mNBnd, th2));
                            sFMiYa = sFMiYa2;
                        } else {
                            iDClkQ0.dUI84(cancellationExceptionEszJ2B0a);
                        }
                        sFMiYa2 = null;
                        mNBnd.mTWLV = null;
                        iDClkQ0.q1ORKN(new MY3jR(mNBnd, th2));
                        sFMiYa = sFMiYa2;
                    } else {
                        mNBnd.ivfTYNl = cancellationExceptionEszJ2B0a;
                        mNBnd.n84TFkA9.setValue(LNd998w.ShutDown);
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (sFMiYa != null) {
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
            }
        }
    }

    public MNBnd(CoroutineContext coroutineContext) {
        androidx.compose.runtime.HicDZW hicDZW = new androidx.compose.runtime.HicDZW(new N1vNRFSd());
        this.aXYSYCVY = hicDZW;
        this.eLbhX59K = new Object();
        this.osx7Pl0E = new ArrayList();
        this.oZ7qYn = new androidx.collection.UjGBKKw(0, 1, null);
        this.rjljd6i = new androidx.compose.runtime.collection.AAnYcst(new EY5bX[16], 0);
        this.zPJpxWz = new ArrayList();
        this.qLLw0g = new ArrayList();
        this.q1ORKN = new LinkedHashMap();
        this.uTIfLNK0 = new LinkedHashMap();
        this.n84TFkA9 = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(LNd998w.Inactive);
        kotlinx.coroutines.IMpOqqn iMpOqqnEszJ2B0a = kotlinx.coroutines.FtzTzIH2.eszJ2B0a((kotlinx.coroutines.IDClkQ0) coroutineContext.get(kotlinx.coroutines.IDClkQ0.eTQUrp));
        iMpOqqnEszJ2B0a.q1ORKN(new XbU7b());
        this.bsO5Vo = iMpOqqnEszJ2B0a;
        this.sMxPLer = coroutineContext.plus(hicDZW).plus(iMpOqqnEszJ2B0a);
        this.c1pvtY = new RFQ3AA8();
    }

    public static final void ajI4U(List list, MNBnd mNBnd, EY5bX eY5bX) {
        list.clear();
        synchronized (mNBnd.eLbhX59K) {
            try {
                Iterator it2 = mNBnd.qLLw0g.iterator();
                while (it2.hasNext()) {
                    ROakya rOakya = (ROakya) it2.next();
                    if (Intrinsics.areEqual(rOakya.aXYSYCVY(), eY5bX)) {
                        list.add(rOakya);
                        it2.remove();
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ void pGHyP(MNBnd mNBnd, Exception exc, EY5bX eY5bX, boolean z10, int i10, Object obj) throws Exception {
        if ((i10 & 2) != 0) {
            eY5bX = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        mNBnd.rCZ0V(exc, eY5bX, z10);
    }

    public final Object aB0u11(Continuation continuation) {
        Object objAx4dV = ax4dV(new Lx1jI(null), continuation);
        return objAx4dV == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAx4dV : Unit.INSTANCE;
    }

    public final kotlinx.coroutines.SFMiYa akPTh9t() {
        LNd998w lNd998w;
        int i10 = 0;
        int i11 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (((LNd998w) this.n84TFkA9.getValue()).compareTo(LNd998w.ShuttingDown) <= 0) {
            wZvYQ();
            this.oZ7qYn = new androidx.collection.UjGBKKw(i10, i11, defaultConstructorMarker);
            this.rjljd6i.q1ORKN();
            this.zPJpxWz.clear();
            this.qLLw0g.clear();
            this.uYRSwDm = null;
            kotlinx.coroutines.SFMiYa sFMiYa = this.mTWLV;
            if (sFMiYa != null) {
                kotlinx.coroutines.SFMiYa.MY3jR.eszJ2B0a(sFMiYa, null, 1, null);
            }
            this.mTWLV = null;
            this.rtsRj = null;
            return null;
        }
        if (this.rtsRj != null) {
            lNd998w = LNd998w.Inactive;
        } else if (this.zDWsfFRp == null) {
            this.oZ7qYn = new androidx.collection.UjGBKKw(i10, i11, defaultConstructorMarker);
            this.rjljd6i.q1ORKN();
            lNd998w = baBvqf() ? LNd998w.InactivePendingWork : LNd998w.Inactive;
        } else {
            lNd998w = (this.rjljd6i.eImdmIyv() || this.oZ7qYn.ivfTYNl() || !this.zPJpxWz.isEmpty() || !this.qLLw0g.isEmpty() || this.rJCQt16 > 0 || baBvqf()) ? LNd998w.PendingWork : LNd998w.Idle;
        }
        this.n84TFkA9.setValue(lNd998w);
        if (lNd998w != LNd998w.PendingWork) {
            return null;
        }
        kotlinx.coroutines.SFMiYa sFMiYa2 = this.mTWLV;
        this.mTWLV = null;
        return sFMiYa2;
    }

    public final boolean asrpyB() {
        List listGbFHS2;
        boolean zZlPyDfl;
        int i10 = 1;
        synchronized (this.eLbhX59K) {
            if (this.oZ7qYn.zDWsfFRp()) {
                return zlPyDfl();
            }
            Set setEszJ2B0a = androidx.compose.runtime.collection.N1vNRFSd.eszJ2B0a(this.oZ7qYn);
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i11 = 0;
            this.oZ7qYn = new androidx.collection.UjGBKKw(i11, i10, defaultConstructorMarker);
            synchronized (this.eLbhX59K) {
                listGbFHS2 = gbFHS2();
            }
            try {
                int size = listGbFHS2.size();
                for (int i12 = 0; i12 < size; i12++) {
                    ((EY5bX) listGbFHS2.get(i12)).yxejkub(setEszJ2B0a);
                    if (((LNd998w) this.n84TFkA9.getValue()).compareTo(LNd998w.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (this.eLbhX59K) {
                    this.oZ7qYn = new androidx.collection.UjGBKKw(i11, i10, defaultConstructorMarker);
                    Unit unit = Unit.INSTANCE;
                }
                synchronized (this.eLbhX59K) {
                    if (akPTh9t() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zZlPyDfl = zlPyDfl();
                }
                return zZlPyDfl;
            } catch (Throwable th2) {
                synchronized (this.eLbhX59K) {
                    this.oZ7qYn.zPJpxWz(setEszJ2B0a);
                    throw th2;
                }
            }
        }
    }

    public final Object ax4dV(Function3 function3, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.aXYSYCVY, new JQAVH(function3, FtRxP0tp.eszJ2B0a(continuation.get$context()), null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final boolean baBvqf() {
        return !this.oyaOvpOs && this.aXYSYCVY.oyaOvpOs();
    }

    public final void bzHsCEa(androidx.compose.runtime.snapshots.RFQ3AA8 rfq3aa8) {
        try {
            if (rfq3aa8.wtGiK9b() instanceof androidx.compose.runtime.snapshots.Bv3FS.MY3jR) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            rfq3aa8.zDWsfFRp();
        } catch (Throwable th2) {
            rfq3aa8.zDWsfFRp();
            throw th2;
        }
    }

    public final void cNOKsX(EY5bX eY5bX) {
        this.osx7Pl0E.remove(eY5bX);
        this.dUI84 = null;
    }

    public final Object cn2fu(Continuation continuation) {
        Object objETQUrp = kotlinx.coroutines.flow.Lx1jI.eTQUrp(dhljW(), new W7Cnq5(null), continuation);
        return objETQUrp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objETQUrp : Unit.INSTANCE;
    }

    @Override // androidx.compose.runtime.O5Z56VT6
    public int dUI84() {
        return 1000;
    }

    public final kotlinx.coroutines.flow.CWlPQz9u dhljW() {
        return this.n84TFkA9;
    }

    public final void e13FQ6(EY5bX eY5bX) {
        synchronized (this.eLbhX59K) {
            List list = this.qLLw0g;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (Intrinsics.areEqual(((ROakya) list.get(i10)).aXYSYCVY(), eY5bX)) {
                    Unit unit = Unit.INSTANCE;
                    ArrayList arrayList = new ArrayList();
                    ajI4U(arrayList, this, eY5bX);
                    while (!arrayList.isEmpty()) {
                        yRhi0ouT(arrayList, null);
                        ajI4U(arrayList, this, eY5bX);
                    }
                    return;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.O5Z56VT6
    public boolean eLbhX59K() {
        return ((Boolean) nyeBEo.get()).booleanValue();
    }

    @Override // androidx.compose.runtime.O5Z56VT6
    public void eszJ2B0a(EY5bX eY5bX, Function2 function2) throws Exception {
        Throwable th2;
        boolean zRJCQt16 = eY5bX.rJCQt16();
        try {
            androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
            androidx.compose.runtime.snapshots.RFQ3AA8 rfq3aa8Yxejkub = mY3jR.yxejkub(zgyCN88q(eY5bX), sgCXktTD(eY5bX, null));
            try {
                androidx.compose.runtime.snapshots.Lx1jI lx1jIQ1ORKN = rfq3aa8Yxejkub.q1ORKN();
                try {
                    eY5bX.rjljd6i(function2);
                    Unit unit = Unit.INSTANCE;
                    rfq3aa8Yxejkub.rtsRj(lx1jIQ1ORKN);
                    bzHsCEa(rfq3aa8Yxejkub);
                    if (!zRJCQt16) {
                        mY3jR.dUI84();
                    }
                    synchronized (this.eLbhX59K) {
                        try {
                            if (((LNd998w) this.n84TFkA9.getValue()).compareTo(LNd998w.ShuttingDown) > 0) {
                                try {
                                    if (!gbFHS2().contains(eY5bX)) {
                                        gOqrBax(eY5bX);
                                    }
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    throw th2;
                                }
                            }
                            try {
                                e13FQ6(eY5bX);
                                try {
                                    eY5bX.mTWLV();
                                    eY5bX.zPJpxWz();
                                    if (zRJCQt16) {
                                        return;
                                    }
                                    mY3jR.dUI84();
                                } catch (Exception e10) {
                                    pGHyP(this, e10, null, false, 6, null);
                                }
                            } catch (Exception e11) {
                                rCZ0V(e11, eY5bX, true);
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        rfq3aa8Yxejkub.rtsRj(lx1jIQ1ORKN);
                        throw th5;
                    } catch (Throwable th6) {
                        th = th6;
                        Throwable th7 = th;
                        try {
                            bzHsCEa(rfq3aa8Yxejkub);
                            throw th7;
                        } catch (Exception e12) {
                            e = e12;
                            rCZ0V(e, eY5bX, true);
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Exception e13) {
            e = e13;
        }
    }

    public final void gOqrBax(EY5bX eY5bX) {
        this.osx7Pl0E.add(eY5bX);
        this.dUI84 = null;
    }

    public final List gbFHS2() {
        List listEmptyList = this.dUI84;
        if (listEmptyList == null) {
            List list = this.osx7Pl0E;
            listEmptyList = list.isEmpty() ? CollectionsKt.emptyList() : new ArrayList(list);
            this.dUI84 = listEmptyList;
        }
        return listEmptyList;
    }

    public final long htsFy() {
        return this.eszJ2B0a;
    }

    public final EY5bX iQPti(EY5bX eY5bX, androidx.collection.UjGBKKw ujGBKKw) {
        Set set;
        if (eY5bX.rJCQt16() || eY5bX.isDisposed() || ((set = this.yxejkub) != null && set.contains(eY5bX))) {
            return null;
        }
        androidx.compose.runtime.snapshots.RFQ3AA8 rfq3aa8Yxejkub = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.yxejkub(zgyCN88q(eY5bX), sgCXktTD(eY5bX, ujGBKKw));
        try {
            androidx.compose.runtime.snapshots.Lx1jI lx1jIQ1ORKN = rfq3aa8Yxejkub.q1ORKN();
            if (ujGBKKw != null) {
                try {
                    if (ujGBKKw.ivfTYNl()) {
                        eY5bX.uYRSwDm(new GU39Hcg(ujGBKKw, eY5bX));
                    }
                } catch (Throwable th2) {
                    rfq3aa8Yxejkub.rtsRj(lx1jIQ1ORKN);
                    throw th2;
                }
            }
            boolean zUTIfLNK0 = eY5bX.uTIfLNK0();
            rfq3aa8Yxejkub.rtsRj(lx1jIQ1ORKN);
            bzHsCEa(rfq3aa8Yxejkub);
            if (zUTIfLNK0) {
                return eY5bX;
            }
            return null;
        } catch (Throwable th3) {
            bzHsCEa(rfq3aa8Yxejkub);
            throw th3;
        }
    }

    @Override // androidx.compose.runtime.O5Z56VT6
    public boolean ivfTYNl() {
        return false;
    }

    @Override // androidx.compose.runtime.O5Z56VT6
    public void jAM6dcNA(EY5bX eY5bX) {
        synchronized (this.eLbhX59K) {
            cNOKsX(eY5bX);
            this.rjljd6i.nyeBEo(eY5bX);
            this.zPJpxWz.remove(eY5bX);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Object jNLC3lHE(Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk;
        if (oFBLnx7()) {
            return Unit.INSTANCE;
        }
        kotlinx.coroutines.VI3TfJlk vI3TfJlk2 = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk2.z3luKc();
        synchronized (this.eLbhX59K) {
            if (oFBLnx7()) {
                vI3TfJlk = vI3TfJlk2;
            } else {
                this.mTWLV = vI3TfJlk2;
                vI3TfJlk = null;
            }
        }
        if (vI3TfJlk != null) {
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
        }
        Object objSMxPLer = vI3TfJlk2.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
    }

    public final void k1RnCK1W(EY5bX eY5bX) {
        List arrayList = this.uYRSwDm;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.uYRSwDm = arrayList;
        }
        if (!arrayList.contains(eY5bX)) {
            arrayList.add(eY5bX);
        }
        cNOKsX(eY5bX);
    }

    public final void kOOHmYh() {
        synchronized (this.eLbhX59K) {
            try {
                if (((LNd998w) this.n84TFkA9.getValue()).compareTo(LNd998w.Idle) >= 0) {
                    this.n84TFkA9.setValue(LNd998w.ShuttingDown);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(this.bsO5Vo, null, 1, null);
    }

    public final boolean oFBLnx7() {
        boolean z10;
        synchronized (this.eLbhX59K) {
            z10 = this.oZ7qYn.ivfTYNl() || this.rjljd6i.eImdmIyv() || baBvqf();
        }
        return z10;
    }

    @Override // androidx.compose.runtime.O5Z56VT6
    public CoroutineContext oZ7qYn() {
        return this.sMxPLer;
    }

    public final void oqgjooY() {
        int i10;
        List listEmptyList;
        synchronized (this.eLbhX59K) {
            try {
                if (this.q1ORKN.isEmpty()) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    List listFlatten = CollectionsKt.flatten(this.q1ORKN.values());
                    this.q1ORKN.clear();
                    listEmptyList = new ArrayList(listFlatten.size());
                    int size = listFlatten.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        ROakya rOakya = (ROakya) listFlatten.get(i11);
                        listEmptyList.add(TuplesKt.to(rOakya, this.uTIfLNK0.get(rOakya)));
                    }
                    this.uTIfLNK0.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int size2 = listEmptyList.size();
        for (i10 = 0; i10 < size2; i10++) {
            Pair pair = (Pair) listEmptyList.get(i10);
        }
    }

    public final void pIeOLUO0(kotlinx.coroutines.IDClkQ0 iDClkQ0) {
        synchronized (this.eLbhX59K) {
            Throwable th2 = this.ivfTYNl;
            if (th2 != null) {
                throw th2;
            }
            if (((LNd998w) this.n84TFkA9.getValue()).compareTo(LNd998w.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (this.zDWsfFRp != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            this.zDWsfFRp = iDClkQ0;
            akPTh9t();
        }
    }

    public final boolean pXVfQS() {
        boolean zBaBvqf;
        synchronized (this.eLbhX59K) {
            zBaBvqf = baBvqf();
        }
        return zBaBvqf;
    }

    @Override // androidx.compose.runtime.O5Z56VT6
    public VaiTyLF q1ORKN(ROakya rOakya) {
        VaiTyLF vaiTyLF;
        synchronized (this.eLbhX59K) {
            vaiTyLF = (VaiTyLF) this.uTIfLNK0.remove(rOakya);
        }
        return vaiTyLF;
    }

    public final void qCP0O() {
        synchronized (this.eLbhX59K) {
            this.oyaOvpOs = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.runtime.O5Z56VT6
    public void qLLw0g(EY5bX eY5bX) {
        kotlinx.coroutines.SFMiYa sFMiYaAkPTh9t;
        synchronized (this.eLbhX59K) {
            if (this.rjljd6i.uYRSwDm(eY5bX)) {
                sFMiYaAkPTh9t = null;
            } else {
                this.rjljd6i.eLbhX59K(eY5bX);
                sFMiYaAkPTh9t = akPTh9t();
            }
        }
        if (sFMiYaAkPTh9t != null) {
            Result.Companion companion = Result.INSTANCE;
            sFMiYaAkPTh9t.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
        }
    }

    public final void rCZ0V(Exception exc, EY5bX eY5bX, boolean z10) throws Exception {
        int i10 = 0;
        if (!((Boolean) nyeBEo.get()).booleanValue() || (exc instanceof VVpVRy)) {
            synchronized (this.eLbhX59K) {
                AAnYcst aAnYcst = this.rtsRj;
                if (aAnYcst != null) {
                    throw aAnYcst.eszJ2B0a();
                }
                this.rtsRj = new AAnYcst(false, exc);
                Unit unit = Unit.INSTANCE;
            }
            throw exc;
        }
        synchronized (this.eLbhX59K) {
            try {
                androidx.compose.runtime.AAnYcst.osx7Pl0E("Error was captured in composition while live edit was enabled.", exc);
                this.zPJpxWz.clear();
                this.rjljd6i.q1ORKN();
                this.oZ7qYn = new androidx.collection.UjGBKKw(i10, 1, null);
                this.qLLw0g.clear();
                this.q1ORKN.clear();
                this.uTIfLNK0.clear();
                this.rtsRj = new AAnYcst(z10, exc);
                if (eY5bX != null) {
                    k1RnCK1W(eY5bX);
                }
                akPTh9t();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Function1 sgCXktTD(EY5bX eY5bX, androidx.collection.UjGBKKw ujGBKKw) {
        return new Bv3FS(eY5bX, ujGBKKw);
    }

    public final boolean supclA() {
        boolean z10;
        synchronized (this.eLbhX59K) {
            z10 = this.jAM6dcNA;
        }
        if (!z10) {
            return true;
        }
        Iterator it2 = this.bsO5Vo.getChildren().iterator();
        while (it2.hasNext()) {
            if (((kotlinx.coroutines.IDClkQ0) it2.next()).isActive()) {
                return true;
            }
        }
        return false;
    }

    public final void u4hrVG5i() {
        kotlinx.coroutines.SFMiYa sFMiYaAkPTh9t;
        synchronized (this.eLbhX59K) {
            if (this.oyaOvpOs) {
                this.oyaOvpOs = false;
                sFMiYaAkPTh9t = akPTh9t();
            } else {
                sFMiYaAkPTh9t = null;
            }
        }
        if (sFMiYaAkPTh9t != null) {
            Result.Companion companion = Result.INSTANCE;
            sFMiYaAkPTh9t.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
        }
    }

    public final void wZvYQ() {
        this.osx7Pl0E.clear();
        this.dUI84 = CollectionsKt.emptyList();
    }

    public final List yRhi0ouT(List list, androidx.collection.UjGBKKw ujGBKKw) {
        ArrayList arrayList;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            EY5bX eY5bXAXYSYCVY = ((ROakya) obj).aXYSYCVY();
            Object arrayList2 = map.get(eY5bXAXYSYCVY);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(eY5bXAXYSYCVY, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            EY5bX eY5bX = (EY5bX) entry.getKey();
            List list2 = (List) entry.getValue();
            Gyx10a.sVizei(!eY5bX.rJCQt16());
            androidx.compose.runtime.snapshots.RFQ3AA8 rfq3aa8Yxejkub = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.yxejkub(zgyCN88q(eY5bX), sgCXktTD(eY5bX, ujGBKKw));
            try {
                androidx.compose.runtime.snapshots.Lx1jI lx1jIQ1ORKN = rfq3aa8Yxejkub.q1ORKN();
                try {
                    synchronized (this.eLbhX59K) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            ROakya rOakya = (ROakya) list2.get(i11);
                            Map map2 = this.q1ORKN;
                            rOakya.eLbhX59K();
                            arrayList.add(TuplesKt.to(rOakya, XaeRKn.eszJ2B0a(map2, null)));
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i12 = 0; i12 < size3; i12++) {
                        if (((Pair) arrayList.get(i12)).getSecond() != null) {
                            int size4 = arrayList.size();
                            for (int i13 = 0; i13 < size4; i13++) {
                                if (((Pair) arrayList.get(i13)).getSecond() == null) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size5 = arrayList.size();
                                    for (int i14 = 0; i14 < size5; i14++) {
                                        Pair pair = (Pair) arrayList.get(i14);
                                        ROakya rOakya2 = pair.getSecond() == null ? (ROakya) pair.getFirst() : null;
                                        if (rOakya2 != null) {
                                            arrayList3.add(rOakya2);
                                        }
                                    }
                                    synchronized (this.eLbhX59K) {
                                        CollectionsKt.addAll(this.qLLw0g, arrayList3);
                                        Unit unit = Unit.INSTANCE;
                                    }
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i15 = 0; i15 < size6; i15++) {
                                        Object obj2 = arrayList.get(i15);
                                        if (((Pair) obj2).getSecond() != null) {
                                            arrayList4.add(obj2);
                                        }
                                    }
                                    arrayList = arrayList4;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    eY5bX.qLLw0g(arrayList);
                    Unit unit2 = Unit.INSTANCE;
                    rfq3aa8Yxejkub.rtsRj(lx1jIQ1ORKN);
                    bzHsCEa(rfq3aa8Yxejkub);
                } catch (Throwable th2) {
                    rfq3aa8Yxejkub.rtsRj(lx1jIQ1ORKN);
                    throw th2;
                }
            } catch (Throwable th3) {
                bzHsCEa(rfq3aa8Yxejkub);
                throw th3;
            }
        }
        return CollectionsKt.toList(map.keySet());
    }

    @Override // androidx.compose.runtime.O5Z56VT6
    public void yxejkub(EY5bX eY5bX) {
        synchronized (this.eLbhX59K) {
            try {
                Set linkedHashSet = this.yxejkub;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.yxejkub = linkedHashSet;
                }
                linkedHashSet.add(eY5bX);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.compose.runtime.O5Z56VT6
    public boolean zDWsfFRp() {
        return false;
    }

    @Override // androidx.compose.runtime.O5Z56VT6
    public void zPJpxWz(ROakya rOakya) {
        kotlinx.coroutines.SFMiYa sFMiYaAkPTh9t;
        synchronized (this.eLbhX59K) {
            this.qLLw0g.add(rOakya);
            sFMiYaAkPTh9t = akPTh9t();
        }
        if (sFMiYaAkPTh9t != null) {
            Result.Companion companion = Result.INSTANCE;
            sFMiYaAkPTh9t.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
        }
    }

    public final Function1 zgyCN88q(EY5bX eY5bX) {
        return new HicDZW(eY5bX);
    }

    public final boolean zlPyDfl() {
        return this.rjljd6i.eImdmIyv() || baBvqf();
    }

    @Override // androidx.compose.runtime.O5Z56VT6
    public void uTIfLNK0(Set set) {
    }
}
