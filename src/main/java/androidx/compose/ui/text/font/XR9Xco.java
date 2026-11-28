package androidx.compose.ui.text.font;

import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XR9Xco {
    public kotlinx.coroutines.QLaNltKD aXYSYCVY;
    public final HicDZW eszJ2B0a;
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public static final RkdvoZ ivfTYNl = new RkdvoZ();
    public static final kotlinx.coroutines.QChIE25g osx7Pl0E = new RFQ3AA8(kotlinx.coroutines.QChIE25g.mK94T);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ GU39Hcg $asyncLoader;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(GU39Hcg gU39Hcg, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$asyncLoader = gU39Hcg;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$asyncLoader, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                GU39Hcg gU39Hcg = this.$asyncLoader;
                this.label = 1;
                if (gU39Hcg.sMxPLer(this) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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

    public XR9Xco(HicDZW hicDZW, CoroutineContext coroutineContext) {
        this.eszJ2B0a = hicDZW;
        this.aXYSYCVY = kotlinx.coroutines.YcaGN.eszJ2B0a(osx7Pl0E.plus(androidx.compose.ui.text.platform.SFMiYa.eszJ2B0a()).plus(coroutineContext).plus(S104V.eszJ2B0a((IDClkQ0) coroutineContext.get(IDClkQ0.eTQUrp))));
    }

    public B7egvu eszJ2B0a(ZnYtB8l znYtB8l, UvR31Td uvR31Td, Function1 function1, Function1 function2) {
        if (!(znYtB8l.eLbhX59K() instanceof Jg4Z0Io9)) {
            return null;
        }
        Pair pairAXYSYCVY = H8UuVVi.aXYSYCVY(ivfTYNl.eszJ2B0a(((Jg4Z0Io9) znYtB8l.eLbhX59K()).sMxPLer(), znYtB8l.osx7Pl0E(), znYtB8l.zDWsfFRp()), znYtB8l, this.eszJ2B0a, uvR31Td, function2);
        List list = (List) pairAXYSYCVY.component1();
        Object objComponent2 = pairAXYSYCVY.component2();
        if (list == null) {
            return new B7egvu.AAnYcst(objComponent2, false, 2, null);
        }
        GU39Hcg gU39Hcg = new GU39Hcg(list, objComponent2, znYtB8l, this.eszJ2B0a, function1, uvR31Td);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.aXYSYCVY, null, kotlinx.coroutines.CWlPQz9u.UNDISPATCHED, new AAnYcst(gU39Hcg, null), 1, null);
        return new B7egvu.MY3jR(gU39Hcg);
    }

    public /* synthetic */ XR9Xco(HicDZW hicDZW, CoroutineContext coroutineContext, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new HicDZW() : hicDZW, (i10 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
        public RFQ3AA8(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
        }
    }
}
