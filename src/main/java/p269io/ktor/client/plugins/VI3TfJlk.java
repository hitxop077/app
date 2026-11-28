package p269io.ktor.client.plugins;

import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import p269io.ktor.client.plugins.api.Bv3FS;
import p269io.ktor.client.plugins.api.HicDZW;
import p269io.ktor.client.plugins.api.LNd998w;
import p269io.ktor.client.plugins.api.Lx1jI;
import p409na.RkdvoZ;
import p409na.TPlO3;
import p409na.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VI3TfJlk {
    public static final p499qa.MY3jR eLbhX59K;
    public static final ku.RFQ3AA8 eszJ2B0a = p621ua.MY3jR.eszJ2B0a("io.ktor.client.plugins.HttpCallValidator");
    public static final p269io.ktor.client.plugins.api.AAnYcst aXYSYCVY = HicDZW.aXYSYCVY("HttpResponseValidator", MY3jR.INSTANCE, new Function1() { // from class: io.ktor.client.plugins.U080F
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return VI3TfJlk.aXYSYCVY((LNd998w) obj);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $expectSuccess;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$expectSuccess = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$expectSuccess, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p499qa.AAnYcst aAnYcstZDWsfFRp = ((p317ka.LNd998w) this.L$0).zDWsfFRp();
            p499qa.MY3jR mY3jRZPJpxWz = VI3TfJlk.zPJpxWz();
            final boolean z10 = this.$expectSuccess;
            aAnYcstZDWsfFRp.dUI84(mY3jRZPJpxWz, new Function0() { // from class: io.ktor.client.plugins.Gyx10a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(VI3TfJlk.AAnYcst.invokeSuspend$lambda$0(z10));
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(p317ka.LNd998w lNd998w, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(lNd998w, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0(boolean z10) {
            return z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements p317ka.AAnYcst {
        public final p499qa.AAnYcst gmzPK;
        public final RkdvoZ njNibPNp;
        public final TPlO3 vo5p9AUA;
        public final /* synthetic */ p317ka.LNd998w xINpNt2d;
        public final U080F zYD7SXW6;

        public GU39Hcg(p317ka.LNd998w lNd998w) {
            this.xINpNt2d = lNd998w;
            this.njNibPNp = lNd998w.rjljd6i();
            this.vo5p9AUA = lNd998w.zPJpxWz().aXYSYCVY();
            this.gmzPK = lNd998w.zDWsfFRp();
            this.zYD7SXW6 = lNd998w.eszJ2B0a().yxejkub();
        }

        @Override // p317ka.AAnYcst
        public p269io.ktor.client.call.AAnYcst d2pAT() {
            throw new IllegalStateException("Call is not initialized");
        }

        @Override // p409na.XR9Xco
        public U080F eszJ2B0a() {
            return this.zYD7SXW6;
        }

        @Override // p317ka.AAnYcst, kotlinx.coroutines.QLaNltKD
        public CoroutineContext getCoroutineContext() {
            return ka.AAnYcst.MY3jR.eszJ2B0a(this);
        }

        @Override // p317ka.AAnYcst
        public RkdvoZ getMethod() {
            return this.njNibPNp;
        }

        @Override // p317ka.AAnYcst
        public TPlO3 getUrl() {
            return this.vo5p9AUA;
        }

        @Override // p317ka.AAnYcst
        public p499qa.AAnYcst xh7Miikf() {
            return this.gmzPK;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function3 {
        final /* synthetic */ List<Object> $callExceptionHandlers;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(List<Object> list, Continuation<? super LNd998w> continuation) {
            super(3, continuation);
            this.$callExceptionHandlers = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Throwable th2 = (Throwable) this.L$0;
                ResultKt.throwOnFailure(obj);
                return th2;
            }
            ResultKt.throwOnFailure(obj);
            p317ka.AAnYcst aAnYcst = (p317ka.AAnYcst) this.L$0;
            Throwable thEszJ2B0a = p348la.RFQ3AA8.eszJ2B0a((Throwable) this.L$1);
            List<Object> list = this.$callExceptionHandlers;
            this.L$0 = thEszJ2B0a;
            this.label = 1;
            return VI3TfJlk.eLbhX59K(list, thEszJ2B0a, aAnYcst, this) == coroutine_suspended ? coroutine_suspended : thEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(p317ka.AAnYcst aAnYcst, Throwable th2, Continuation<? super Throwable> continuation) {
            LNd998w lNd998w = new LNd998w(this.$callExceptionHandlers, continuation);
            lNd998w.L$0 = aAnYcst;
            lNd998w.L$1 = th2;
            return lNd998w.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0, SFMiYa.class, "<init>", "<init>()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SFMiYa invoke() {
            return new SFMiYa();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function3 {
        final /* synthetic */ List<Object> $callExceptionHandlers;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(List<Object> list, Continuation<? super N1vNRFSd> continuation) {
            super(3, continuation);
            this.$callExceptionHandlers = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Throwable th2 = (Throwable) this.L$0;
                ResultKt.throwOnFailure(obj);
                return th2;
            }
            ResultKt.throwOnFailure(obj);
            p317ka.AAnYcst aAnYcst = (p317ka.AAnYcst) this.L$0;
            Throwable thEszJ2B0a = p348la.RFQ3AA8.eszJ2B0a((Throwable) this.L$1);
            List<Object> list = this.$callExceptionHandlers;
            this.L$0 = thEszJ2B0a;
            this.label = 1;
            return VI3TfJlk.eLbhX59K(list, thEszJ2B0a, aAnYcst, this) == coroutine_suspended ? coroutine_suspended : thEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(p317ka.AAnYcst aAnYcst, Throwable th2, Continuation<? super Throwable> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$callExceptionHandlers, continuation);
            n1vNRFSd.L$0 = aAnYcst;
            n1vNRFSd.L$1 = th2;
            return n1vNRFSd.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
        final /* synthetic */ List<Function2<p269io.ktor.client.statement.RFQ3AA8, Continuation<? super Unit>, Object>> $responseValidators;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(List<? extends Function2<? super p269io.ktor.client.statement.RFQ3AA8, ? super Continuation<? super Unit>, ? extends Object>> list, Continuation<? super RFQ3AA8> continuation) {
            super(3, continuation);
            this.$responseValidators = list;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Lx1jI.MY3jR mY3jR, p317ka.LNd998w lNd998w, Continuation<? super p269io.ktor.client.call.AAnYcst> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$responseValidators, continuation);
            rfq3aa8.L$0 = mY3jR;
            rfq3aa8.L$1 = lNd998w;
            return rfq3aa8.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Lx1jI.MY3jR mY3jR = (Lx1jI.MY3jR) this.L$0;
                p317ka.LNd998w lNd998w = (p317ka.LNd998w) this.L$1;
                this.L$0 = null;
                this.label = 1;
                obj = mY3jR.eszJ2B0a(lNd998w, this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p269io.ktor.client.call.AAnYcst aAnYcst = (p269io.ktor.client.call.AAnYcst) this.L$0;
                ResultKt.throwOnFailure(obj);
                return aAnYcst;
            }
            ResultKt.throwOnFailure(obj);
            p269io.ktor.client.call.AAnYcst aAnYcst2 = (p269io.ktor.client.call.AAnYcst) obj;
            List<Function2<p269io.ktor.client.statement.RFQ3AA8, Continuation<? super Unit>, Object>> list = this.$responseValidators;
            p269io.ktor.client.statement.RFQ3AA8 rfq3aa8IvfTYNl = aAnYcst2.ivfTYNl();
            this.L$0 = aAnYcst2;
            this.label = 2;
            return VI3TfJlk.zDWsfFRp(list, rfq3aa8IvfTYNl, this) == coroutine_suspended ? coroutine_suspended : aAnYcst2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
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
            return VI3TfJlk.zDWsfFRp(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VI3TfJlk.eLbhX59K(null, null, null, this);
        }
    }

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        try {
            kTypeTypeOf = Reflection.typeOf(Boolean.TYPE);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        eLbhX59K = new p499qa.MY3jR("ExpectSuccessAttributeKey", new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf));
    }

    public static final Unit aXYSYCVY(p269io.ktor.client.plugins.api.LNd998w createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        List listReversed = CollectionsKt.reversed(((SFMiYa) createClientPlugin.ivfTYNl()).eLbhX59K());
        List listReversed2 = CollectionsKt.reversed(((SFMiYa) createClientPlugin.ivfTYNl()).aXYSYCVY());
        createClientPlugin.osx7Pl0E(Bv3FS.eszJ2B0a, new AAnYcst(((SFMiYa) createClientPlugin.ivfTYNl()).eszJ2B0a(), null));
        createClientPlugin.osx7Pl0E(Lx1jI.eszJ2B0a, new RFQ3AA8(listReversed, null));
        createClientPlugin.osx7Pl0E(UvR31Td.eszJ2B0a, new LNd998w(listReversed2, null));
        createClientPlugin.osx7Pl0E(I1KGSb0S.eszJ2B0a, new N1vNRFSd(listReversed2, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object eLbhX59K(List list, Throwable th2, p317ka.AAnYcst aAnYcst, Continuation continuation) {
        XbU7b xbU7b;
        Iterator it2;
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
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            eszJ2B0a.trace("Processing exception " + th2 + " for request " + aAnYcst.getUrl());
            it2 = list.iterator();
        } else {
            if (i11 != 1 && i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) xbU7b.L$2;
            ResultKt.throwOnFailure(obj);
        }
        if (!it2.hasNext()) {
            return Unit.INSTANCE;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
        throw new NoWhenBranchMatchedException();
    }

    public static final p317ka.AAnYcst ivfTYNl(p317ka.LNd998w lNd998w) {
        return new GU39Hcg(lNd998w);
    }

    public static final void osx7Pl0E(p269io.ktor.client.HicDZW hicDZW, Function1 block) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        hicDZW.q1ORKN(aXYSYCVY, block);
    }

    public static final p269io.ktor.client.plugins.api.AAnYcst qLLw0g() {
        return aXYSYCVY;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object zDWsfFRp(List list, p269io.ktor.client.statement.RFQ3AA8 rfq3aa8, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        Iterator it2;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object obj = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            eszJ2B0a.trace("Validating response for request " + rfq3aa8.d2pAT().zDWsfFRp().getUrl());
            it2 = list.iterator();
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) w7Cnq5.L$1;
            rfq3aa8 = (p269io.ktor.client.statement.RFQ3AA8) w7Cnq5.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (it2.hasNext()) {
            Function2 function2 = (Function2) it2.next();
            w7Cnq5.L$0 = rfq3aa8;
            w7Cnq5.L$1 = it2;
            w7Cnq5.label = 1;
            if (function2.invoke(rfq3aa8, w7Cnq5) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public static final p499qa.MY3jR zPJpxWz() {
        return eLbhX59K;
    }
}
