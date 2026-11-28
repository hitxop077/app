package androidx.room;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IJQvNt {
    public static final MY3jR q1ORKN = new MY3jR(null);
    public static final String[] uTIfLNK0 = {"INSERT", "UPDATE", "DELETE"};
    public final Map aXYSYCVY;
    public final String[] dUI84;
    public final Map eLbhX59K;
    public final Qq2TyU2J eszJ2B0a;
    public final Function1 ivfTYNl;
    public final AXWzg4r oZ7qYn;
    public final Map osx7Pl0E;
    public Function0 qLLw0g;
    public final JmXmcSi rjljd6i;
    public final boolean zDWsfFRp;
    public final AtomicBoolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IJQvNt.this.zPJpxWz(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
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
            return IJQvNt.this.sMxPLer(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class HicDZW extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IJQvNt.this.c1pvtY(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IJQvNt.this.eImdmIyv(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IJQvNt.this.uYRSwDm(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ B7egvu $connection;
            final /* synthetic */ AXWzg4r.MY3jR[] $tablesToSync;
            int I$0;
            int I$1;
            int I$2;
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ IJQvNt this$0;

            /* JADX INFO: renamed from: androidx.room.IJQvNt$Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C0688MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[AXWzg4r.MY3jR.values().length];
                    try {
                        iArr[AXWzg4r.MY3jR.NO_OP.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[AXWzg4r.MY3jR.ADD.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[AXWzg4r.MY3jR.REMOVE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AXWzg4r.MY3jR[] mY3jRArr, IJQvNt iJQvNt, B7egvu b7egvu, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$tablesToSync = mY3jRArr;
                this.this$0 = iJQvNt;
                this.$connection = b7egvu;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$tablesToSync, this.this$0, this.$connection, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(DrXCNOo9 drXCNOo9, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(drXCNOo9, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x003e  */
            /* JADX WARN: Code duplicated, block: B:26:0x0086  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0086 -> B:27:0x0087). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r11.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L2c
                    if (r1 == r3) goto Le
                    if (r1 != r2) goto L24
                Le:
                    int r1 = r11.I$2
                    int r4 = r11.I$1
                    int r5 = r11.I$0
                    java.lang.Object r6 = r11.L$2
                    androidx.room.B7egvu r6 = (androidx.room.B7egvu) r6
                    java.lang.Object r7 = r11.L$1
                    androidx.room.IJQvNt r7 = (androidx.room.IJQvNt) r7
                    java.lang.Object r8 = r11.L$0
                    androidx.room.AXWzg4r$MY3jR[] r8 = (androidx.room.AXWzg4r.MY3jR[]) r8
                    kotlin.ResultKt.throwOnFailure(r12)
                    goto L68
                L24:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r0)
                    throw r12
                L2c:
                    kotlin.ResultKt.throwOnFailure(r12)
                    androidx.room.AXWzg4r$MY3jR[] r12 = r11.$tablesToSync
                    androidx.room.IJQvNt r1 = r11.this$0
                    androidx.room.B7egvu r4 = r11.$connection
                    int r5 = r12.length
                    r6 = 0
                    r8 = r12
                    r7 = r1
                    r12 = r4
                    r1 = r5
                    r4 = r6
                L3c:
                    if (r4 >= r1) goto L89
                    r5 = r8[r4]
                    int r9 = r6 + 1
                    int[] r10 = androidx.room.IJQvNt.Lx1jI.MY3jR.C0688MY3jR.eszJ2B0a
                    int r5 = r5.ordinal()
                    r5 = r10[r5]
                    if (r5 == r3) goto L86
                    if (r5 == r2) goto L71
                    r10 = 3
                    if (r5 != r10) goto L6b
                    r11.L$0 = r8
                    r11.L$1 = r7
                    r11.L$2 = r12
                    r11.I$0 = r9
                    r11.I$1 = r4
                    r11.I$2 = r1
                    r11.label = r2
                    java.lang.Object r5 = androidx.room.IJQvNt.rjljd6i(r7, r12, r6, r11)
                    if (r5 != r0) goto L66
                    goto L85
                L66:
                    r6 = r12
                    r5 = r9
                L68:
                    r12 = r6
                    r6 = r5
                    goto L87
                L6b:
                    kotlin.NoWhenBranchMatchedException r12 = new kotlin.NoWhenBranchMatchedException
                    r12.<init>()
                    throw r12
                L71:
                    r11.L$0 = r8
                    r11.L$1 = r7
                    r11.L$2 = r12
                    r11.I$0 = r9
                    r11.I$1 = r4
                    r11.I$2 = r1
                    r11.label = r3
                    java.lang.Object r5 = androidx.room.IJQvNt.oZ7qYn(r7, r12, r6, r11)
                    if (r5 != r0) goto L66
                L85:
                    return r0
                L86:
                    r6 = r9
                L87:
                    int r4 = r4 + r3
                    goto L3c
                L89:
                    kotlin.Unit r12 = kotlin.Unit.INSTANCE
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.room.IJQvNt.Lx1jI.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Lx1jI lx1jI = IJQvNt.this.new Lx1jI(continuation);
            lx1jI.L$0 = obj;
            return lx1jI;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B7egvu b7egvu, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(b7egvu, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
        
            if (r1.eLbhX59K(r3, r4, r7) == r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r8)
                goto L61
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                java.lang.Object r1 = r7.L$0
                androidx.room.B7egvu r1 = (androidx.room.B7egvu) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L35
            L22:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                r1 = r8
                androidx.room.B7egvu r1 = (androidx.room.B7egvu) r1
                r7.L$0 = r1
                r7.label = r3
                java.lang.Object r8 = r1.zDWsfFRp(r7)
                if (r8 != r0) goto L35
                goto L60
            L35:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 == 0) goto L40
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L40:
                androidx.room.IJQvNt r8 = androidx.room.IJQvNt.this
                androidx.room.AXWzg4r r8 = androidx.room.IJQvNt.ivfTYNl(r8)
                androidx.room.AXWzg4r$MY3jR[] r8 = r8.aXYSYCVY()
                if (r8 == 0) goto L61
                androidx.room.B7egvu$MY3jR r3 = androidx.room.B7egvu.MY3jR.IMMEDIATE
                androidx.room.IJQvNt$Lx1jI$MY3jR r4 = new androidx.room.IJQvNt$Lx1jI$MY3jR
                androidx.room.IJQvNt r5 = androidx.room.IJQvNt.this
                r6 = 0
                r4.<init>(r8, r5, r1, r6)
                r7.L$0 = r6
                r7.label = r2
                java.lang.Object r8 = r1.eLbhX59K(r3, r4, r7)
                if (r8 != r0) goto L61
            L60:
                return r0
            L61:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.IJQvNt.Lx1jI.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(String str, String str2) {
            return "room_table_modification_trigger_" + str + '_' + str2;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ IJQvNt this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(IJQvNt iJQvNt, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = iJQvNt;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(DrXCNOo9 drXCNOo9, Continuation<? super Set<Integer>> continuation) {
                return ((MY3jR) create(drXCNOo9, continuation)).invokeSuspend(Unit.INSTANCE);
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
                DrXCNOo9 drXCNOo9 = (DrXCNOo9) this.L$0;
                IJQvNt iJQvNt = this.this$0;
                this.label = 1;
                Object objZPJpxWz = iJQvNt.zPJpxWz(drXCNOo9, this);
                return objZPJpxWz == coroutine_suspended ? coroutine_suspended : objZPJpxWz;
            }
        }

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = IJQvNt.this.new N1vNRFSd(continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B7egvu b7egvu, Continuation<? super Set<Integer>> continuation) {
            return ((N1vNRFSd) create(b7egvu, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
        
            if (r7 == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: android.database.SQLException -> L5a
                goto L57
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.L$0
                androidx.room.B7egvu r1 = (androidx.room.B7egvu) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L35
            L22:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                r1 = r7
                androidx.room.B7egvu r1 = (androidx.room.B7egvu) r1
                r6.L$0 = r1
                r6.label = r3
                java.lang.Object r7 = r1.zDWsfFRp(r6)
                if (r7 != r0) goto L35
                goto L56
            L35:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L42
                java.util.Set r7 = kotlin.collections.SetsKt.emptySet()
                return r7
            L42:
                androidx.room.B7egvu$MY3jR r7 = androidx.room.B7egvu.MY3jR.IMMEDIATE     // Catch: android.database.SQLException -> L5a
                androidx.room.IJQvNt$N1vNRFSd$MY3jR r3 = new androidx.room.IJQvNt$N1vNRFSd$MY3jR     // Catch: android.database.SQLException -> L5a
                androidx.room.IJQvNt r4 = androidx.room.IJQvNt.this     // Catch: android.database.SQLException -> L5a
                r5 = 0
                r3.<init>(r4, r5)     // Catch: android.database.SQLException -> L5a
                r6.L$0 = r5     // Catch: android.database.SQLException -> L5a
                r6.label = r2     // Catch: android.database.SQLException -> L5a
                java.lang.Object r7 = r1.eLbhX59K(r7, r3, r6)     // Catch: android.database.SQLException -> L5a
                if (r7 != r0) goto L57
            L56:
                return r0
            L57:
                java.util.Set r7 = (java.util.Set) r7     // Catch: android.database.SQLException -> L5a
                return r7
            L5a:
                java.util.Set r7 = kotlin.collections.SetsKt.emptySet()
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.IJQvNt.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $emitInitialState;
        final /* synthetic */ String[] $resolvedTableNames;
        final /* synthetic */ int[] $tableIds;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH gmzPK;
            public final /* synthetic */ Ref.ObjectRef njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;
            public final /* synthetic */ int[] xINpNt2d;
            public final /* synthetic */ String[] zYD7SXW6;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public MY3jR(Continuation<? super MY3jR> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return AAnYcst.this.emit(null, this);
                }
            }

            public AAnYcst(Ref.ObjectRef objectRef, boolean z10, kotlinx.coroutines.flow.JQAVH jqavh, String[] strArr, int[] iArr) {
                this.njNibPNp = objectRef;
                this.vo5p9AUA = z10;
                this.gmzPK = jqavh;
                this.zYD7SXW6 = strArr;
                this.xINpNt2d = iArr;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
            
                if (r14.emit(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
            
                if (r14.emit(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x00a7, code lost:
            
                return r1;
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(int[] r13, kotlin.coroutines.Continuation r14) {
                /*
                    r12 = this;
                    boolean r0 = r14 instanceof androidx.room.IJQvNt.RFQ3AA8.AAnYcst.MY3jR
                    if (r0 == 0) goto L13
                    r0 = r14
                    androidx.room.IJQvNt$RFQ3AA8$AAnYcst$MY3jR r0 = (androidx.room.IJQvNt.RFQ3AA8.AAnYcst.MY3jR) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    androidx.room.IJQvNt$RFQ3AA8$AAnYcst$MY3jR r0 = new androidx.room.IJQvNt$RFQ3AA8$AAnYcst$MY3jR
                    r0.<init>(r14)
                L18:
                    java.lang.Object r14 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3e
                    if (r2 == r4) goto L31
                    if (r2 != r3) goto L29
                    goto L31
                L29:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r14)
                    throw r13
                L31:
                    java.lang.Object r13 = r0.L$1
                    int[] r13 = (int[]) r13
                    java.lang.Object r0 = r0.L$0
                    androidx.room.IJQvNt$RFQ3AA8$AAnYcst r0 = (androidx.room.IJQvNt.RFQ3AA8.AAnYcst) r0
                    kotlin.ResultKt.throwOnFailure(r14)
                    goto La9
                L3e:
                    kotlin.ResultKt.throwOnFailure(r14)
                    kotlin.jvm.internal.Ref$ObjectRef r14 = r12.njNibPNp
                    T r2 = r14.element
                    if (r2 != 0) goto L60
                    boolean r14 = r12.vo5p9AUA
                    if (r14 == 0) goto La8
                    kotlinx.coroutines.flow.JQAVH r14 = r12.gmzPK
                    java.lang.String[] r2 = r12.zYD7SXW6
                    java.util.Set r2 = kotlin.collections.ArraysKt.toSet(r2)
                    r0.L$0 = r12
                    r0.L$1 = r13
                    r0.label = r4
                    java.lang.Object r14 = r14.emit(r2, r0)
                    if (r14 != r1) goto La8
                    goto La7
                L60:
                    java.lang.String[] r2 = r12.zYD7SXW6
                    int[] r4 = r12.xINpNt2d
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r5.<init>()
                    int r6 = r2.length
                    r7 = 0
                    r8 = r7
                L6c:
                    if (r7 >= r6) goto L8f
                    r9 = r2[r7]
                    int r10 = r8 + 1
                    T r11 = r14.element
                    if (r11 == 0) goto L87
                    int[] r11 = (int[]) r11
                    r8 = r4[r8]
                    r11 = r11[r8]
                    r8 = r13[r8]
                    if (r11 == r8) goto L83
                    r5.add(r9)
                L83:
                    int r7 = r7 + 1
                    r8 = r10
                    goto L6c
                L87:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "Required value was null."
                    r13.<init>(r14)
                    throw r13
                L8f:
                    boolean r14 = r5.isEmpty()
                    if (r14 != 0) goto La8
                    kotlinx.coroutines.flow.JQAVH r14 = r12.gmzPK
                    java.util.Set r2 = kotlin.collections.CollectionsKt.toSet(r5)
                    r0.L$0 = r12
                    r0.L$1 = r13
                    r0.label = r3
                    java.lang.Object r14 = r14.emit(r2, r0)
                    if (r14 != r1) goto La8
                La7:
                    return r1
                La8:
                    r0 = r12
                La9:
                    kotlin.jvm.internal.Ref$ObjectRef r14 = r0.njNibPNp
                    r14.element = r13
                    kotlin.Unit r13 = kotlin.Unit.INSTANCE
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.room.IJQvNt.RFQ3AA8.AAnYcst.emit(int[], kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ IJQvNt this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(IJQvNt iJQvNt, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = iJQvNt;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    IJQvNt iJQvNt = this.this$0;
                    this.label = 1;
                    if (iJQvNt.eImdmIyv(this) == coroutine_suspended) {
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
        public RFQ3AA8(int[] iArr, boolean z10, String[] strArr, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$tableIds = iArr;
            this.$emitInitialState = z10;
            this.$resolvedTableNames = strArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = IJQvNt.this.new RFQ3AA8(this.$tableIds, this.$emitInitialState, this.$resolvedTableNames, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84((kotlin.coroutines.CoroutineContext) r12, r5, r11) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
        
            if (r12.eszJ2B0a(r4, r11) == r0) goto L28;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L33
                if (r1 == r5) goto L2b
                if (r1 == r4) goto L23
                if (r1 == r3) goto L1a
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1a:
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L1f
                goto L95
            L1f:
                r0 = move-exception
                r12 = r0
                goto L9b
            L23:
                java.lang.Object r1 = r11.L$0
                kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                kotlin.ResultKt.throwOnFailure(r12)
                goto L71
            L2b:
                java.lang.Object r1 = r11.L$0
                kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                kotlin.ResultKt.throwOnFailure(r12)
                goto L5d
            L33:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.L$0
                kotlinx.coroutines.flow.JQAVH r12 = (kotlinx.coroutines.flow.JQAVH) r12
                androidx.room.IJQvNt r1 = androidx.room.IJQvNt.this
                androidx.room.AXWzg4r r1 = androidx.room.IJQvNt.ivfTYNl(r1)
                int[] r6 = r11.$tableIds
                boolean r1 = r1.eLbhX59K(r6)
                if (r1 == 0) goto L73
                androidx.room.IJQvNt r1 = androidx.room.IJQvNt.this
                androidx.room.Qq2TyU2J r1 = androidx.room.IJQvNt.zDWsfFRp(r1)
                r11.L$0 = r12
                r11.label = r5
                r5 = 0
                java.lang.Object r1 = androidx.room.util.AAnYcst.eLbhX59K(r1, r5, r11)
                if (r1 != r0) goto L5a
                goto L94
            L5a:
                r10 = r1
                r1 = r12
                r12 = r10
            L5d:
                kotlin.coroutines.CoroutineContext r12 = (kotlin.coroutines.CoroutineContext) r12
                androidx.room.IJQvNt$RFQ3AA8$MY3jR r5 = new androidx.room.IJQvNt$RFQ3AA8$MY3jR
                androidx.room.IJQvNt r6 = androidx.room.IJQvNt.this
                r5.<init>(r6, r2)
                r11.L$0 = r1
                r11.label = r4
                java.lang.Object r12 = kotlinx.coroutines.HicDZW.dUI84(r12, r5, r11)
                if (r12 != r0) goto L71
                goto L94
            L71:
                r7 = r1
                goto L74
            L73:
                r7 = r12
            L74:
                kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> L1f
                r5.<init>()     // Catch: java.lang.Throwable -> L1f
                androidx.room.IJQvNt r12 = androidx.room.IJQvNt.this     // Catch: java.lang.Throwable -> L1f
                androidx.room.JmXmcSi r12 = androidx.room.IJQvNt.osx7Pl0E(r12)     // Catch: java.lang.Throwable -> L1f
                androidx.room.IJQvNt$RFQ3AA8$AAnYcst r4 = new androidx.room.IJQvNt$RFQ3AA8$AAnYcst     // Catch: java.lang.Throwable -> L1f
                boolean r6 = r11.$emitInitialState     // Catch: java.lang.Throwable -> L1f
                java.lang.String[] r8 = r11.$resolvedTableNames     // Catch: java.lang.Throwable -> L1f
                int[] r9 = r11.$tableIds     // Catch: java.lang.Throwable -> L1f
                r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L1f
                r11.L$0 = r2     // Catch: java.lang.Throwable -> L1f
                r11.label = r3     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r12 = r12.eszJ2B0a(r4, r11)     // Catch: java.lang.Throwable -> L1f
                if (r12 != r0) goto L95
            L94:
                return r0
            L95:
                kotlin.KotlinNothingValueException r12 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L1f
                r12.<init>()     // Catch: java.lang.Throwable -> L1f
                throw r12     // Catch: java.lang.Throwable -> L1f
            L9b:
                androidx.room.IJQvNt r0 = androidx.room.IJQvNt.this
                androidx.room.AXWzg4r r0 = androidx.room.IJQvNt.ivfTYNl(r0)
                int[] r1 = r11.$tableIds
                r0.zDWsfFRp(r1)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.IJQvNt.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $onRefreshCompleted;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Function0<Unit> function0, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$onRefreshCompleted = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IJQvNt.this.new W7Cnq5(this.$onRefreshCompleted, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    IJQvNt iJQvNt = IJQvNt.this;
                    this.label = 1;
                    obj = iJQvNt.uYRSwDm(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$onRefreshCompleted.invoke();
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                this.$onRefreshCompleted.invoke();
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IJQvNt.this.jAM6dcNA(null, null, null, this);
        }
    }

    public IJQvNt(Qq2TyU2J database, Map shadowTablesMap, Map viewTables, String[] tableNames, boolean z10, Function1 onInvalidatedTablesIds) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(shadowTablesMap, "shadowTablesMap");
        Intrinsics.checkNotNullParameter(viewTables, "viewTables");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(onInvalidatedTablesIds, "onInvalidatedTablesIds");
        this.eszJ2B0a = database;
        this.aXYSYCVY = shadowTablesMap;
        this.eLbhX59K = viewTables;
        this.zDWsfFRp = z10;
        this.ivfTYNl = onInvalidatedTablesIds;
        this.zPJpxWz = new AtomicBoolean(false);
        this.qLLw0g = new Function0() { // from class: androidx.room.CuakH3s9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(IJQvNt.yxejkub());
            }
        };
        this.osx7Pl0E = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = tableNames[i10];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            this.osx7Pl0E.put(lowerCase2, Integer.valueOf(i10));
            String str2 = (String) this.aXYSYCVY.get(tableNames[i10]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr[i10] = lowerCase2;
        }
        this.dUI84 = strArr;
        for (Map.Entry entry : this.aXYSYCVY.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            if (this.osx7Pl0E.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                Map map = this.osx7Pl0E;
                map.put(lowerCase4, MapsKt.getValue(map, lowerCase3));
            }
        }
        this.oZ7qYn = new AXWzg4r(this.dUI84.length);
        this.rjljd6i = new JmXmcSi(this.dUI84.length);
    }

    public static final Set qLLw0g(subv8.LNd998w statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        while (statement.iQJlO()) {
            setCreateSetBuilder.add(Integer.valueOf((int) statement.getLong(0)));
        }
        return SetsKt.build(setCreateSetBuilder);
    }

    public static final boolean yxejkub() {
        return true;
    }

    public final void bsO5Vo(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.qLLw0g = function0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0085 -> B:20:0x0087). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c1pvtY(androidx.room.XR9Xco r10, int r11, kotlin.coroutines.Continuation r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof androidx.room.IJQvNt.HicDZW
            if (r0 == 0) goto L13
            r0 = r12
            androidx.room.IJQvNt$HicDZW r0 = (androidx.room.IJQvNt.HicDZW) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.room.IJQvNt$HicDZW r0 = new androidx.room.IJQvNt$HicDZW
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            int r10 = r0.I$1
            int r11 = r0.I$0
            java.lang.Object r2 = r0.L$2
            java.lang.String[] r2 = (java.lang.String[]) r2
            java.lang.Object r4 = r0.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r0.L$0
            androidx.room.XR9Xco r5 = (androidx.room.XR9Xco) r5
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = r4
            goto L87
        L3a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L42:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.String[] r12 = r9.dUI84
            r11 = r12[r11]
            java.lang.String[] r12 = androidx.room.IJQvNt.uTIfLNK0
            int r2 = r12.length
            r4 = 0
            r8 = r11
            r11 = r10
            r10 = r2
            r2 = r12
            r12 = r8
        L52:
            if (r4 >= r10) goto L8b
            r5 = r2[r4]
            androidx.room.IJQvNt$MY3jR r6 = androidx.room.IJQvNt.q1ORKN
            java.lang.String r5 = androidx.room.IJQvNt.MY3jR.eszJ2B0a(r6, r12, r5)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "DROP TRIGGER IF EXISTS `"
            r6.append(r7)
            r6.append(r5)
            r5 = 96
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r0.L$0 = r11
            r0.L$1 = r12
            r0.L$2 = r2
            r0.I$0 = r4
            r0.I$1 = r10
            r0.label = r3
            java.lang.Object r5 = androidx.room.TPlO3.aXYSYCVY(r11, r5, r0)
            if (r5 != r1) goto L85
            return r1
        L85:
            r5 = r11
            r11 = r4
        L87:
            int r4 = r11 + 1
            r11 = r5
            goto L52
        L8b:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.IJQvNt.c1pvtY(androidx.room.XR9Xco, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eImdmIyv(Continuation continuation) {
        JQAVH jqavh;
        rw06e.MY3jR mY3jR;
        Throwable th2;
        if (continuation instanceof JQAVH) {
            jqavh = (JQAVH) continuation;
            int i10 = jqavh.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jqavh.label = i10 - Integer.MIN_VALUE;
            } else {
                jqavh = new JQAVH(continuation);
            }
        } else {
            jqavh = new JQAVH(continuation);
        }
        Object obj = jqavh.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = jqavh.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            rw06e.MY3jR closeBarrier$room_runtime_release = this.eszJ2B0a.getCloseBarrier$room_runtime_release();
            if (closeBarrier$room_runtime_release.eszJ2B0a()) {
                try {
                    Qq2TyU2J qq2TyU2J = this.eszJ2B0a;
                    Lx1jI lx1jI = new Lx1jI(null);
                    jqavh.L$0 = closeBarrier$room_runtime_release;
                    jqavh.label = 1;
                    if (qq2TyU2J.useConnection$room_runtime_release(false, lx1jI, jqavh) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mY3jR = closeBarrier$room_runtime_release;
                    mY3jR.zDWsfFRp();
                } catch (Throwable th3) {
                    mY3jR = closeBarrier$room_runtime_release;
                    th2 = th3;
                    mY3jR.zDWsfFRp();
                    throw th2;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (rw06e.MY3jR) jqavh.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                mY3jR.zDWsfFRp();
            } catch (Throwable th4) {
                th2 = th4;
                mY3jR.zDWsfFRp();
                throw th2;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object jAM6dcNA(String[] strArr, Function0 function0, Function0 function1, Continuation continuation) {
        XbU7b xbU7b;
        int[] iArr;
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
        Object objUYRSwDm = xbU7b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.label;
        boolean z10 = true;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objUYRSwDm);
                iArr = (int[]) mK94T(strArr).component2();
                function0.invoke();
                xbU7b.L$0 = function1;
                xbU7b.L$1 = iArr;
                xbU7b.label = 1;
                objUYRSwDm = uYRSwDm(xbU7b);
                if (objUYRSwDm == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iArr = (int[]) xbU7b.L$1;
                function1 = (Function0) xbU7b.L$0;
                ResultKt.throwOnFailure(objUYRSwDm);
            }
            Set set = (Set) objUYRSwDm;
            if (!(iArr.length == 0)) {
                int length = iArr.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        z10 = false;
                        break;
                    }
                    if (set.contains(Boxing.boxInt(iArr[i12]))) {
                        break;
                    }
                    i12++;
                }
            } else if (set.isEmpty()) {
                z10 = false;
                break;
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(z10);
            function1.invoke();
            return boolBoxBoolean;
        } catch (Throwable th2) {
            function1.invoke();
            throw th2;
        }
    }

    public final Pair mK94T(String[] names) {
        Intrinsics.checkNotNullParameter(names, "names");
        String[] strArrN84TFkA9 = n84TFkA9(names);
        int length = strArrN84TFkA9.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArrN84TFkA9[i10];
            Map map = this.osx7Pl0E;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Integer num = (Integer) map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            iArr[i10] = num.intValue();
        }
        return TuplesKt.to(strArrN84TFkA9, iArr);
    }

    public final boolean mTWLV(int[] tableIds) {
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        return this.oZ7qYn.eLbhX59K(tableIds);
    }

    public final String[] n84TFkA9(String[] strArr) {
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        for (String str : strArr) {
            Map map = this.eLbhX59K;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Set set = (Set) map.get(lowerCase);
            if (set != null) {
                setCreateSetBuilder.addAll(set);
            } else {
                setCreateSetBuilder.add(str);
            }
        }
        return (String[]) SetsKt.build(setCreateSetBuilder).toArray(new String[0]);
    }

    public final void oyaOvpOs() {
        this.oZ7qYn.ivfTYNl();
    }

    public final void q1ORKN(subv8.AAnYcst connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        subv8.LNd998w lNd998wIqeJCB = connection.iqeJCB("PRAGMA query_only");
        try {
            lNd998wIqeJCB.iQJlO();
            boolean zKYt7w = lNd998wIqeJCB.kYt7w(0);
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            if (zKYt7w) {
                return;
            }
            subv8.MY3jR.eszJ2B0a(connection, "PRAGMA temp_store = MEMORY");
            subv8.MY3jR.eszJ2B0a(connection, "PRAGMA recursive_triggers = 1");
            subv8.MY3jR.eszJ2B0a(connection, "DROP TABLE IF EXISTS room_table_modification_log");
            if (this.zDWsfFRp) {
                subv8.MY3jR.eszJ2B0a(connection, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            } else {
                subv8.MY3jR.eszJ2B0a(connection, StringsKt.replace$default("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", "", false, 4, (Object) null));
            }
            this.oZ7qYn.eszJ2B0a();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public final boolean rJCQt16(int[] tableIds) {
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        return this.oZ7qYn.zDWsfFRp(tableIds);
    }

    public final void rtsRj(Function0 onRefreshScheduled, Function0 onRefreshCompleted) {
        Intrinsics.checkNotNullParameter(onRefreshScheduled, "onRefreshScheduled");
        Intrinsics.checkNotNullParameter(onRefreshCompleted, "onRefreshCompleted");
        if (this.zPJpxWz.compareAndSet(false, true)) {
            onRefreshScheduled.invoke();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a.getCoroutineScope(), new kotlinx.coroutines.O0DWnU("Room Invalidation Tracker Refresh"), null, new W7Cnq5(onRefreshCompleted, null), 2, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:30:0x0107  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ff, code lost:
    
        if (androidx.room.TPlO3.aXYSYCVY(r11, r3, r4) == r5) goto L28;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00ff -> B:29:0x0102). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object sMxPLer(androidx.room.XR9Xco r18, int r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.IJQvNt.sMxPLer(androidx.room.XR9Xco, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final kotlinx.coroutines.flow.HicDZW uTIfLNK0(String[] resolvedTableNames, int[] tableIds, boolean z10) {
        Intrinsics.checkNotNullParameter(resolvedTableNames, "resolvedTableNames");
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        return kotlinx.coroutines.flow.Lx1jI.egsKh(new RFQ3AA8(tableIds, z10, resolvedTableNames, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uYRSwDm(Continuation continuation) throws Throwable {
        LNd998w lNd998w;
        rw06e.MY3jR mY3jR;
        Throwable th2;
        IJQvNt iJQvNt;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object obj = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            rw06e.MY3jR closeBarrier$room_runtime_release = this.eszJ2B0a.getCloseBarrier$room_runtime_release();
            if (!closeBarrier$room_runtime_release.eszJ2B0a()) {
                return SetsKt.emptySet();
            }
            try {
                if (!this.zPJpxWz.compareAndSet(true, false)) {
                    Set setEmptySet = SetsKt.emptySet();
                    closeBarrier$room_runtime_release.zDWsfFRp();
                    return setEmptySet;
                }
                if (!((Boolean) this.qLLw0g.invoke()).booleanValue()) {
                    Set setEmptySet2 = SetsKt.emptySet();
                    closeBarrier$room_runtime_release.zDWsfFRp();
                    return setEmptySet2;
                }
                Qq2TyU2J qq2TyU2J = this.eszJ2B0a;
                N1vNRFSd n1vNRFSd = new N1vNRFSd(null);
                lNd998w.L$0 = this;
                lNd998w.L$1 = closeBarrier$room_runtime_release;
                lNd998w.label = 1;
                Object objUseConnection$room_runtime_release = qq2TyU2J.useConnection$room_runtime_release(false, n1vNRFSd, lNd998w);
                if (objUseConnection$room_runtime_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mY3jR = closeBarrier$room_runtime_release;
                obj = objUseConnection$room_runtime_release;
                iJQvNt = this;
            } catch (Throwable th3) {
                mY3jR = closeBarrier$room_runtime_release;
                th2 = th3;
                mY3jR.zDWsfFRp();
                throw th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (rw06e.MY3jR) lNd998w.L$1;
            iJQvNt = (IJQvNt) lNd998w.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th4) {
                th2 = th4;
                mY3jR.zDWsfFRp();
                throw th2;
            }
        }
        Set set = (Set) obj;
        if (!set.isEmpty()) {
            iJQvNt.rjljd6i.aXYSYCVY(set);
            iJQvNt.ivfTYNl.invoke(set);
        }
        mY3jR.zDWsfFRp();
        return set;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zPJpxWz(XR9Xco xR9Xco, Continuation continuation) {
        AAnYcst aAnYcst;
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
        Object objAXYSYCVY = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            Function1 function1 = new Function1() { // from class: androidx.room.Q5YIo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return IJQvNt.qLLw0g((subv8.LNd998w) obj);
                }
            };
            aAnYcst.L$0 = xR9Xco;
            aAnYcst.label = 1;
            objAXYSYCVY = xR9Xco.aXYSYCVY("SELECT * FROM room_table_modification_log WHERE invalidated = 1", function1, aAnYcst);
            if (objAXYSYCVY != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Set set = (Set) aAnYcst.L$0;
            ResultKt.throwOnFailure(objAXYSYCVY);
            return set;
        }
        xR9Xco = (XR9Xco) aAnYcst.L$0;
        ResultKt.throwOnFailure(objAXYSYCVY);
        Set set2 = (Set) objAXYSYCVY;
        if (!set2.isEmpty()) {
            aAnYcst.L$0 = set2;
            aAnYcst.label = 2;
            if (TPlO3.aXYSYCVY(xR9Xco, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", aAnYcst) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return set2;
    }
}
