package androidx.paging;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AL02fFI implements VX4rr {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public final ZQB7k aXYSYCVY;
    public final androidx.paging.AAnYcst eLbhX59K;
    public final kotlinx.coroutines.QLaNltKD eszJ2B0a;
    public final IJQvNt zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RkdvoZ.values().length];
            try {
                iArr[RkdvoZ.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function1 {
        final /* synthetic */ RkdvoZ $loadType;
        final /* synthetic */ ZTkvew3 $pagingState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(RkdvoZ rkdvoZ, ZTkvew3 zTkvew3) {
            super(1);
            this.$loadType = rkdvoZ;
            this.$pagingState = zTkvew3;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(androidx.paging.MY3jR it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return Boolean.valueOf(it2.eszJ2B0a(this.$loadType, this.$pagingState));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function1 {
        final /* synthetic */ ZTkvew3 $pagingState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(ZTkvew3 zTkvew3) {
            super(1);
            this.$pagingState = zTkvew3;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.paging.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.paging.MY3jR it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (it2.rjljd6i()) {
                it2.q1ORKN(false);
                AL02fFI aL02fFI = AL02fFI.this;
                aL02fFI.uTIfLNK0(aL02fFI.eLbhX59K, RkdvoZ.REFRESH, this.$pagingState);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function1 {
        final /* synthetic */ List<RkdvoZ> $toBeStarted;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(List<RkdvoZ> list) {
            super(1);
            this.$toBeStarted = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.paging.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.paging.MY3jR accessorState) {
            Intrinsics.checkNotNullParameter(accessorState, "accessorState");
            LksRT6 lksRT6IvfTYNl = accessorState.ivfTYNl();
            boolean z10 = lksRT6IvfTYNl.osx7Pl0E() instanceof H8UuVVi.MY3jR;
            accessorState.aXYSYCVY();
            if (z10) {
                List<RkdvoZ> list = this.$toBeStarted;
                RkdvoZ rkdvoZ = RkdvoZ.REFRESH;
                list.add(rkdvoZ);
                accessorState.zPJpxWz(rkdvoZ, androidx.paging.MY3jR.EnumC0655MY3jR.UNBLOCKED);
            }
            if (lksRT6IvfTYNl.zDWsfFRp() instanceof H8UuVVi.MY3jR) {
                if (!z10) {
                    this.$toBeStarted.add(RkdvoZ.APPEND);
                }
                accessorState.eLbhX59K(RkdvoZ.APPEND);
            }
            if (lksRT6IvfTYNl.ivfTYNl() instanceof H8UuVVi.MY3jR) {
                if (!z10) {
                    this.$toBeStarted.add(RkdvoZ.PREPEND);
                }
                accessorState.eLbhX59K(RkdvoZ.PREPEND);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AL02fFI.this.eszJ2B0a(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.paging.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.paging.MY3jR it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            RkdvoZ rkdvoZ = RkdvoZ.APPEND;
            androidx.paging.MY3jR.EnumC0655MY3jR enumC0655MY3jR = androidx.paging.MY3jR.EnumC0655MY3jR.REQUIRES_REFRESH;
            it2.zPJpxWz(rkdvoZ, enumC0655MY3jR);
            it2.zPJpxWz(RkdvoZ.PREPEND, enumC0655MY3jR);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.paging.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.paging.MY3jR it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            it2.q1ORKN(true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function1 {
            final /* synthetic */ Ref.BooleanRef $launchAppendPrepend;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ AL02fFI this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends Lambda implements Function1 {
                final /* synthetic */ ZQB7k.AAnYcst $loadResult;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AAnYcst(ZQB7k.AAnYcst aAnYcst) {
                    super(1);
                    this.$loadResult = aAnYcst;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(androidx.paging.MY3jR it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    RkdvoZ rkdvoZ = RkdvoZ.REFRESH;
                    it2.eLbhX59K(rkdvoZ);
                    it2.qLLw0g(rkdvoZ, new H8UuVVi.MY3jR(((ZQB7k.AAnYcst.MY3jR) this.$loadResult).eszJ2B0a()));
                    return Boolean.valueOf(it2.dUI84() != null);
                }
            }

            /* JADX INFO: renamed from: androidx.paging.AL02fFI$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0634MY3jR extends Lambda implements Function1 {
                final /* synthetic */ ZQB7k.AAnYcst $loadResult;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0634MY3jR(ZQB7k.AAnYcst aAnYcst) {
                    super(1);
                    this.$loadResult = aAnYcst;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(androidx.paging.MY3jR it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    RkdvoZ rkdvoZ = RkdvoZ.REFRESH;
                    it2.eLbhX59K(rkdvoZ);
                    if (((ZQB7k.AAnYcst.C0671AAnYcst) this.$loadResult).eszJ2B0a()) {
                        androidx.paging.MY3jR.EnumC0655MY3jR enumC0655MY3jR = androidx.paging.MY3jR.EnumC0655MY3jR.COMPLETED;
                        it2.zPJpxWz(rkdvoZ, enumC0655MY3jR);
                        it2.zPJpxWz(RkdvoZ.PREPEND, enumC0655MY3jR);
                        it2.zPJpxWz(RkdvoZ.APPEND, enumC0655MY3jR);
                        it2.zDWsfFRp();
                    } else {
                        RkdvoZ rkdvoZ2 = RkdvoZ.PREPEND;
                        androidx.paging.MY3jR.EnumC0655MY3jR enumC0655MY3jR2 = androidx.paging.MY3jR.EnumC0655MY3jR.UNBLOCKED;
                        it2.zPJpxWz(rkdvoZ2, enumC0655MY3jR2);
                        it2.zPJpxWz(RkdvoZ.APPEND, enumC0655MY3jR2);
                    }
                    it2.qLLw0g(RkdvoZ.PREPEND, null);
                    it2.qLLw0g(RkdvoZ.APPEND, null);
                    return Boolean.valueOf(it2.dUI84() != null);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class RFQ3AA8 extends Lambda implements Function1 {
                public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

                public RFQ3AA8() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final ZTkvew3 invoke(androidx.paging.MY3jR it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    return it2.oZ7qYn();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AL02fFI aL02fFI, Ref.BooleanRef booleanRef, Continuation<? super MY3jR> continuation) {
                super(1, continuation);
                this.this$0 = aL02fFI;
                this.$launchAppendPrepend = booleanRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$launchAppendPrepend, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AL02fFI aL02fFI;
                Ref.BooleanRef booleanRef;
                boolean zBooleanValue;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    ZTkvew3 zTkvew3 = (ZTkvew3) this.this$0.eLbhX59K.aXYSYCVY(RFQ3AA8.INSTANCE);
                    if (zTkvew3 != null) {
                        aL02fFI = this.this$0;
                        Ref.BooleanRef booleanRef2 = this.$launchAppendPrepend;
                        ZQB7k zQB7k = aL02fFI.aXYSYCVY;
                        RkdvoZ rkdvoZ = RkdvoZ.REFRESH;
                        this.L$0 = aL02fFI;
                        this.L$1 = booleanRef2;
                        this.label = 1;
                        obj = zQB7k.aXYSYCVY(rkdvoZ, zTkvew3, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        booleanRef = booleanRef2;
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) this.L$1;
                aL02fFI = (AL02fFI) this.L$0;
                ResultKt.throwOnFailure(obj);
                ZQB7k.AAnYcst aAnYcst = (ZQB7k.AAnYcst) obj;
                if (aAnYcst instanceof ZQB7k.AAnYcst.C0671AAnYcst) {
                    zBooleanValue = ((Boolean) aL02fFI.eLbhX59K.aXYSYCVY(new C0634MY3jR(aAnYcst))).booleanValue();
                } else {
                    if (!(aAnYcst instanceof ZQB7k.AAnYcst.MY3jR)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    zBooleanValue = ((Boolean) aL02fFI.eLbhX59K.aXYSYCVY(new AAnYcst(aAnYcst))).booleanValue();
                }
                booleanRef.element = zBooleanValue;
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AL02fFI.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.BooleanRef booleanRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                IJQvNt iJQvNt = AL02fFI.this.zDWsfFRp;
                MY3jR mY3jR = new MY3jR(AL02fFI.this, booleanRef2, null);
                this.L$0 = booleanRef2;
                this.label = 1;
                if (iJQvNt.aXYSYCVY(2, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                booleanRef = booleanRef2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (booleanRef.element) {
                AL02fFI.this.qLLw0g();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function1 {
            Object L$0;
            int label;
            final /* synthetic */ AL02fFI this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends Lambda implements Function1 {
                final /* synthetic */ ZQB7k.AAnYcst $loadResult;
                final /* synthetic */ RkdvoZ $loadType;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AAnYcst(RkdvoZ rkdvoZ, ZQB7k.AAnYcst aAnYcst) {
                    super(1);
                    this.$loadType = rkdvoZ;
                    this.$loadResult = aAnYcst;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.paging.MY3jR) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.paging.MY3jR it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    it2.eLbhX59K(this.$loadType);
                    if (((ZQB7k.AAnYcst.C0671AAnYcst) this.$loadResult).eszJ2B0a()) {
                        it2.zPJpxWz(this.$loadType, androidx.paging.MY3jR.EnumC0655MY3jR.COMPLETED);
                    }
                }
            }

            /* JADX INFO: renamed from: androidx.paging.AL02fFI$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0635MY3jR extends Lambda implements Function1 {
                public static final C0635MY3jR INSTANCE = new C0635MY3jR();

                public C0635MY3jR() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Pair<RkdvoZ, ZTkvew3> invoke(androidx.paging.MY3jR it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    return it2.dUI84();
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class RFQ3AA8 extends Lambda implements Function1 {
                final /* synthetic */ ZQB7k.AAnYcst $loadResult;
                final /* synthetic */ RkdvoZ $loadType;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public RFQ3AA8(RkdvoZ rkdvoZ, ZQB7k.AAnYcst aAnYcst) {
                    super(1);
                    this.$loadType = rkdvoZ;
                    this.$loadResult = aAnYcst;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.paging.MY3jR) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.paging.MY3jR it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    it2.eLbhX59K(this.$loadType);
                    it2.qLLw0g(this.$loadType, new H8UuVVi.MY3jR(((ZQB7k.AAnYcst.MY3jR) this.$loadResult).eszJ2B0a()));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AL02fFI aL02fFI, Continuation<? super MY3jR> continuation) {
                super(1, continuation);
                this.this$0 = aL02fFI;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002e  */
            /* JADX WARN: Code duplicated, block: B:13:0x0031  */
            /* JADX WARN: Code duplicated, block: B:15:0x004d A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:18:0x0054  */
            /* JADX WARN: Code duplicated, block: B:19:0x0063  */
            /* JADX WARN: Code duplicated, block: B:21:0x0067  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x004b -> B:16:0x004e). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x0054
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
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r5.L$0
                    androidx.paging.RkdvoZ r1 = (androidx.paging.RkdvoZ) r1
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L4e
                L13:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L1b:
                    kotlin.ResultKt.throwOnFailure(r6)
                L1e:
                    androidx.paging.AL02fFI r6 = r5.this$0
                    androidx.paging.AAnYcst r6 = androidx.paging.AL02fFI.osx7Pl0E(r6)
                    androidx.paging.AL02fFI$XbU7b$MY3jR$MY3jR r1 = androidx.paging.AL02fFI.XbU7b.MY3jR.C0635MY3jR.INSTANCE
                    java.lang.Object r6 = r6.aXYSYCVY(r1)
                    kotlin.Pair r6 = (kotlin.Pair) r6
                    if (r6 != 0) goto L31
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                L31:
                    java.lang.Object r1 = r6.component1()
                    androidx.paging.RkdvoZ r1 = (androidx.paging.RkdvoZ) r1
                    java.lang.Object r6 = r6.component2()
                    androidx.paging.ZTkvew3 r6 = (androidx.paging.ZTkvew3) r6
                    androidx.paging.AL02fFI r3 = r5.this$0
                    androidx.paging.ZQB7k r3 = androidx.paging.AL02fFI.oZ7qYn(r3)
                    r5.L$0 = r1
                    r5.label = r2
                    java.lang.Object r6 = r3.aXYSYCVY(r1, r6, r5)
                    if (r6 != r0) goto L4e
                    return r0
                L4e:
                    androidx.paging.ZQB7k$AAnYcst r6 = (androidx.paging.ZQB7k.AAnYcst) r6
                    boolean r3 = r6 instanceof androidx.paging.ZQB7k.AAnYcst.C0671AAnYcst
                    if (r3 == 0) goto L63
                    androidx.paging.AL02fFI r3 = r5.this$0
                    androidx.paging.AAnYcst r3 = androidx.paging.AL02fFI.osx7Pl0E(r3)
                    androidx.paging.AL02fFI$XbU7b$MY3jR$AAnYcst r4 = new androidx.paging.AL02fFI$XbU7b$MY3jR$AAnYcst
                    r4.<init>(r1, r6)
                    r3.aXYSYCVY(r4)
                    goto L1e
                L63:
                    boolean r3 = r6 instanceof androidx.paging.ZQB7k.AAnYcst.MY3jR
                    if (r3 == 0) goto L1e
                    androidx.paging.AL02fFI r3 = r5.this$0
                    androidx.paging.AAnYcst r3 = androidx.paging.AL02fFI.osx7Pl0E(r3)
                    androidx.paging.AL02fFI$XbU7b$MY3jR$RFQ3AA8 r4 = new androidx.paging.AL02fFI$XbU7b$MY3jR$RFQ3AA8
                    r4.<init>(r1, r6)
                    r3.aXYSYCVY(r4)
                    goto L1e
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.AL02fFI.XbU7b.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AL02fFI.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IJQvNt iJQvNt = AL02fFI.this.zDWsfFRp;
                MY3jR mY3jR = new MY3jR(AL02fFI.this, null);
                this.label = 1;
                if (iJQvNt.aXYSYCVY(1, mY3jR, this) == coroutine_suspended) {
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
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AL02fFI(kotlinx.coroutines.QLaNltKD scope, ZQB7k remoteMediator) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(remoteMediator, "remoteMediator");
        this.eszJ2B0a = scope;
        this.aXYSYCVY = remoteMediator;
        this.eLbhX59K = new androidx.paging.AAnYcst();
        this.zDWsfFRp = new IJQvNt(false);
    }

    @Override // androidx.paging.DrXCNOo9
    public void aXYSYCVY() {
        this.eLbhX59K.aXYSYCVY(RFQ3AA8.INSTANCE);
    }

    @Override // androidx.paging.DrXCNOo9
    public void eLbhX59K(ZTkvew3 pagingState) {
        Intrinsics.checkNotNullParameter(pagingState, "pagingState");
        ArrayList arrayList = new ArrayList();
        this.eLbhX59K.aXYSYCVY(new JQAVH(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ivfTYNl((RkdvoZ) it2.next(), pagingState);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.paging.VX4rr
    public Object eszJ2B0a(Continuation continuation) {
        LNd998w lNd998w;
        AL02fFI aL02fFI;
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
        Object objEszJ2B0a = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            ZQB7k zQB7k = this.aXYSYCVY;
            lNd998w.L$0 = this;
            lNd998w.label = 1;
            objEszJ2B0a = zQB7k.eszJ2B0a(lNd998w);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
            aL02fFI = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aL02fFI = (AL02fFI) lNd998w.L$0;
            ResultKt.throwOnFailure(objEszJ2B0a);
        }
        if (((ZQB7k.MY3jR) objEszJ2B0a) == ZQB7k.MY3jR.LAUNCH_INITIAL_REFRESH) {
            aL02fFI.eLbhX59K.aXYSYCVY(N1vNRFSd.INSTANCE);
        }
        return objEszJ2B0a;
    }

    @Override // androidx.paging.VX4rr
    public kotlinx.coroutines.flow.CWlPQz9u getState() {
        return this.eLbhX59K.eszJ2B0a();
    }

    @Override // androidx.paging.DrXCNOo9
    public void ivfTYNl(RkdvoZ loadType, ZTkvew3 pagingState) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(pagingState, "pagingState");
        uTIfLNK0(this.eLbhX59K, loadType, pagingState);
    }

    public final void q1ORKN() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new W7Cnq5(null), 3, null);
    }

    public final void qLLw0g() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new XbU7b(null), 3, null);
    }

    public final void uTIfLNK0(androidx.paging.AAnYcst aAnYcst, RkdvoZ rkdvoZ, ZTkvew3 zTkvew3) {
        if (((Boolean) aAnYcst.aXYSYCVY(new GU39Hcg(rkdvoZ, zTkvew3))).booleanValue()) {
            if (AAnYcst.eszJ2B0a[rkdvoZ.ordinal()] == 1) {
                q1ORKN();
            } else {
                qLLw0g();
            }
        }
    }

    @Override // androidx.paging.DrXCNOo9
    public void zDWsfFRp(ZTkvew3 pagingState) {
        Intrinsics.checkNotNullParameter(pagingState, "pagingState");
        this.eLbhX59K.aXYSYCVY(new HicDZW(pagingState));
    }
}
