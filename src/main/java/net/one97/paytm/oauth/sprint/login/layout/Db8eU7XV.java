package net.one97.paytm.oauth.sprint.login.layout;

import android.content.Context;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintDataType;
import com.paytm.sprint.sdk.SprintModel;
import com.paytm.sprint.sdk.sdui.dependencies.SprintScreenDependencies;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Db8eU7XV {
    public static final Db8eU7XV eszJ2B0a = new Db8eU7XV();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function1 {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ kotlinx.coroutines.UjGBKKw $ioDispatcher;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $appContext;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Context context, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$appContext = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$appContext, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Qq2TyU2J qq2TyU2J = Qq2TyU2J.eszJ2B0a;
                Context context = this.$appContext;
                Intrinsics.checkNotNull(context);
                return qq2TyU2J.eszJ2B0a(context, "sprint-auth/oauth_login_country_picker.layout.json");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(kotlinx.coroutines.UjGBKKw ujGBKKw, Context context, Continuation<? super AAnYcst> continuation) {
            super(1, continuation);
            this.$ioDispatcher = ujGBKKw;
            this.$appContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AAnYcst(this.$ioDispatcher, this.$appContext, continuation);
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
            kotlinx.coroutines.UjGBKKw ujGBKKw = this.$ioDispatcher;
            MY3jR mY3jR = new MY3jR(this.$appContext, null);
            this.label = 1;
            Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, mY3jR, this);
            return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((AAnYcst) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class GU39Hcg extends FunctionReferenceImpl implements Function1 {
        public GU39Hcg(Object obj) {
            super(1, obj, ZKBAd.class, "evaluate", "evaluate(Ljava/lang/String;)Lnet/one97/paytm/oauth/sprint/login/layout/LayoutSchemaVerdict;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Gyx10a invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((ZKBAd) this.receiver).eszJ2B0a(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class HicDZW extends FunctionReferenceImpl implements Function1 {
        public HicDZW(Object obj) {
            super(1, obj, ZKBAd.class, "evaluate", "evaluate(Ljava/lang/String;)Lnet/one97/paytm/oauth/sprint/login/layout/LayoutSchemaVerdict;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Gyx10a invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((ZKBAd) this.receiver).eszJ2B0a(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements Function0 {
        public static final JQAVH njNibPNp = new JQAVH();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function1 {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ kotlinx.coroutines.UjGBKKw $ioDispatcher;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $appContext;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Context context, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$appContext = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$appContext, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Qq2TyU2J qq2TyU2J = Qq2TyU2J.eszJ2B0a;
                Context context = this.$appContext;
                Intrinsics.checkNotNull(context);
                return qq2TyU2J.eszJ2B0a(context, "sprint-auth/oauth_login.layout.json");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(kotlinx.coroutines.UjGBKKw ujGBKKw, Context context, Continuation<? super LNd998w> continuation) {
            super(1, continuation);
            this.$ioDispatcher = ujGBKKw;
            this.$appContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new LNd998w(this.$ioDispatcher, this.$appContext, continuation);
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
            kotlinx.coroutines.UjGBKKw ujGBKKw = this.$ioDispatcher;
            MY3jR mY3jR = new MY3jR(this.$appContext, null);
            this.label = 1;
            Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, mY3jR, this);
            return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((LNd998w) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function1 {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ kotlinx.coroutines.UjGBKKw $ioDispatcher;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.layout.Db8eU7XV$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1710MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $appContext;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1710MY3jR(Context context, Continuation<? super C1710MY3jR> continuation) {
                super(2, continuation);
                this.$appContext = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1710MY3jR(this.$appContext, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Qq2TyU2J qq2TyU2J = Qq2TyU2J.eszJ2B0a;
                Context context = this.$appContext;
                Intrinsics.checkNotNull(context);
                return qq2TyU2J.eszJ2B0a(context, "sprint-auth/oauth_login_country_picker.data.json");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
                return ((C1710MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(kotlinx.coroutines.UjGBKKw ujGBKKw, Context context, Continuation<? super MY3jR> continuation) {
            super(1, continuation);
            this.$ioDispatcher = ujGBKKw;
            this.$appContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new MY3jR(this.$ioDispatcher, this.$appContext, continuation);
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
            kotlinx.coroutines.UjGBKKw ujGBKKw = this.$ioDispatcher;
            C1710MY3jR c1710MY3jR = new C1710MY3jR(this.$appContext, null);
            this.label = 1;
            Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, c1710MY3jR, this);
            return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function1 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new IllegalStateException("readBundledData required when data is remote");
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<?> continuation) {
            return ((N1vNRFSd) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function1 {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ kotlinx.coroutines.UjGBKKw $ioDispatcher;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $appContext;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Context context, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$appContext = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$appContext, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Qq2TyU2J qq2TyU2J = Qq2TyU2J.eszJ2B0a;
                Context context = this.$appContext;
                Intrinsics.checkNotNull(context);
                return qq2TyU2J.eszJ2B0a(context, "sprint-auth/oauth_login.data.json");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(kotlinx.coroutines.UjGBKKw ujGBKKw, Context context, Continuation<? super RFQ3AA8> continuation) {
            super(1, continuation);
            this.$ioDispatcher = ujGBKKw;
            this.$appContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new RFQ3AA8(this.$ioDispatcher, this.$appContext, continuation);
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
            kotlinx.coroutines.UjGBKKw ujGBKKw = this.$ioDispatcher;
            MY3jR mY3jR = new MY3jR(this.$appContext, null);
            this.label = 1;
            Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, mY3jR, this);
            return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((RFQ3AA8) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class W7Cnq5 extends FunctionReferenceImpl implements Function1 {
        public W7Cnq5(Object obj) {
            super(1, obj, U080F.class, pJAFbdR.VmElGgNxHEej, "evaluate(Ljava/lang/String;)Lnet/one97/paytm/oauth/sprint/login/layout/LayoutSchemaVerdict;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Gyx10a invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((U080F) this.receiver).eszJ2B0a(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class XbU7b extends FunctionReferenceImpl implements Function1 {
        public XbU7b(Object obj) {
            super(1, obj, U080F.class, "evaluate", "evaluate(Ljava/lang/String;)Lnet/one97/paytm/oauth/sprint/login/layout/LayoutSchemaVerdict;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Gyx10a invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((U080F) this.receiver).eszJ2B0a(p10);
        }
    }

    public static /* synthetic */ Function1 aXYSYCVY(Db8eU7XV db8eU7XV, Context context, kotlinx.coroutines.UjGBKKw ujGBKKw, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            ujGBKKw = kotlinx.coroutines.Q5YIo.aXYSYCVY();
        }
        return db8eU7XV.eszJ2B0a(context, ujGBKKw);
    }

    public static /* synthetic */ Function1 oZ7qYn(Db8eU7XV db8eU7XV, Context context, kotlinx.coroutines.UjGBKKw ujGBKKw, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            ujGBKKw = kotlinx.coroutines.Q5YIo.aXYSYCVY();
        }
        return db8eU7XV.dUI84(context, ujGBKKw);
    }

    public static /* synthetic */ Function1 osx7Pl0E(Db8eU7XV db8eU7XV, Context context, kotlinx.coroutines.UjGBKKw ujGBKKw, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            ujGBKKw = kotlinx.coroutines.Q5YIo.aXYSYCVY();
        }
        return db8eU7XV.ivfTYNl(context, ujGBKKw);
    }

    public static /* synthetic */ SprintScreenDependencies q1ORKN(Db8eU7XV db8eU7XV, Context context, Function0 function0, SprintScreenDependencies sprintScreenDependencies, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function0 = JQAVH.njNibPNp;
        }
        if ((i10 & 4) != 0) {
            sprintScreenDependencies = SprintScreenDependencies.INSTANCE.m357default();
        }
        return db8eU7XV.qLLw0g(context, function0, sprintScreenDependencies);
    }

    public static /* synthetic */ Function1 zDWsfFRp(Db8eU7XV db8eU7XV, Context context, kotlinx.coroutines.UjGBKKw ujGBKKw, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            ujGBKKw = kotlinx.coroutines.Q5YIo.aXYSYCVY();
        }
        return db8eU7XV.eLbhX59K(context, ujGBKKw);
    }

    public static /* synthetic */ SprintScreenDependencies zPJpxWz(Db8eU7XV db8eU7XV, SprintModel sprintModel, SprintScreenDependencies sprintScreenDependencies, VVpVRy vVpVRy, Function1 function1, Function1 function2, U080F u080f, ZKBAd zKBAd, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            function2 = new N1vNRFSd(null);
        }
        return db8eU7XV.rjljd6i(sprintModel, sprintScreenDependencies, vVpVRy, function1, function2, (i10 & 32) != 0 ? new U080F() : u080f, (i10 & 64) != 0 ? new ZKBAd(null, 1, null) : zKBAd);
    }

    public final Function1 dUI84(Context context, kotlinx.coroutines.UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        return new LNd998w(ioDispatcher, context.getApplicationContext(), null);
    }

    public final Function1 eLbhX59K(Context context, kotlinx.coroutines.UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        return new AAnYcst(ioDispatcher, context.getApplicationContext(), null);
    }

    public final Function1 eszJ2B0a(Context context, kotlinx.coroutines.UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        return new MY3jR(ioDispatcher, context.getApplicationContext(), null);
    }

    public final Function1 ivfTYNl(Context context, kotlinx.coroutines.UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        return new RFQ3AA8(ioDispatcher, context.getApplicationContext(), null);
    }

    public final SprintScreenDependencies qLLw0g(Context context, Function0 hostActivityProvider, SprintScreenDependencies base) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostActivityProvider, "hostActivityProvider");
        Intrinsics.checkNotNullParameter(base, "base");
        SprintConfig config = base.getConfig();
        String defaultPageBackground = config.getDefaultPageBackground();
        if (defaultPageBackground == null) {
            defaultPageBackground = "token:background.surface4";
        }
        return SprintScreenDependencies.copy$default(base, SprintConfig.copy$default(config, null, null, false, null, null, null, null, null, null, null, null, null, null, null, new net.one97.paytm.oauth.sprint.login.host.ZKBAd(hostActivityProvider), null, null, null, defaultPageBackground, false, false, null, false, 0L, 0L, 0L, 0, null, null, null, false, 2147205119, null), null, null, null, null, false, null, 126, null);
    }

    public final SprintScreenDependencies rjljd6i(SprintModel model, SprintScreenDependencies base, VVpVRy reporter, Function1 readBundledLayout, Function1 readBundledData, U080F layoutGate, ZKBAd dataGate) {
        VVpVRy vVpVRy;
        SprintScreenDependencies sprintScreenDependenciesCopy$default;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        Intrinsics.checkNotNullParameter(readBundledLayout, "readBundledLayout");
        Intrinsics.checkNotNullParameter(readBundledData, "readBundledData");
        Intrinsics.checkNotNullParameter(layoutGate, "layoutGate");
        Intrinsics.checkNotNullParameter(dataGate, "dataGate");
        SprintDataType resolvedLayoutType = model.getResolvedLayoutType();
        SprintDataType sprintDataType = SprintDataType.NETWORK;
        if (resolvedLayoutType == sprintDataType) {
            String layoutUrl = model.getLayout().getLayoutUrl();
            vVpVRy = reporter;
            sprintScreenDependenciesCopy$default = SprintScreenDependencies.copy$default(base, null, new net.one97.paytm.oauth.sprint.login.layout.MY3jR(base.getCacheService(), layoutUrl, new W7Cnq5(layoutGate), reporter, readBundledLayout), null, new IGWlX(base.getHttpClient(), layoutUrl, new XbU7b(layoutGate), reporter), null, false, null, 117, null);
        } else {
            vVpVRy = reporter;
            sprintScreenDependenciesCopy$default = base;
        }
        if (model.getResolvedDataType() == sprintDataType) {
            String dataUrl = model.getData().getDataUrl();
            sprintScreenDependenciesCopy$default = SprintScreenDependencies.copy$default(sprintScreenDependenciesCopy$default, null, new net.one97.paytm.oauth.sprint.login.layout.MY3jR(sprintScreenDependenciesCopy$default.getCacheService(), dataUrl, new HicDZW(dataGate), vVpVRy, readBundledData), null, new IGWlX(sprintScreenDependenciesCopy$default.getHttpClient(), dataUrl, new GU39Hcg(dataGate), vVpVRy), null, false, null, 117, null);
        }
        return (model.getResolvedLayoutType() == sprintDataType || model.getResolvedDataType() == sprintDataType) ? sprintScreenDependenciesCopy$default : base;
    }
}
