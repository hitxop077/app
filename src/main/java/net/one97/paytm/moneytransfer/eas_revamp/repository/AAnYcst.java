package net.one97.paytm.moneytransfer.eas_revamp.repository;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst implements net.one97.paytm.moneytransfer.eas_revamp.repository.MY3jR {
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.repository.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1661AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $vpa;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1661AAnYcst(String str, Continuation<? super C1661AAnYcst> continuation) {
            super(2, continuation);
            this.$vpa = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new C1661AAnYcst(this.$vpa, continuation);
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
            net.one97.paytm.moneytransfer.eas.cache.utility.AAnYcst aAnYcst = net.one97.paytm.moneytransfer.eas.cache.utility.AAnYcst.eszJ2B0a;
            Context context = AAnYcst.this.eszJ2B0a;
            String str = this.$vpa;
            this.label = 1;
            Object objOsx7Pl0E = aAnYcst.osx7Pl0E(context, str, this);
            return objOsx7Pl0E == coroutine_suspended ? coroutine_suspended : objOsx7Pl0E;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Te.MY3jR> continuation) {
            return ((C1661AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $mid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$mid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new MY3jR(this.$mid, continuation);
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
            net.one97.paytm.moneytransfer.eas.cache.utility.AAnYcst aAnYcst = net.one97.paytm.moneytransfer.eas.cache.utility.AAnYcst.eszJ2B0a;
            Context context = AAnYcst.this.eszJ2B0a;
            String str = this.$mid;
            this.label = 1;
            Object objIvfTYNl = aAnYcst.ivfTYNl(context, str, this);
            return objIvfTYNl == coroutine_suspended ? coroutine_suspended : objIvfTYNl;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Te.MY3jR> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    @Override // net.one97.paytm.moneytransfer.eas_revamp.repository.MY3jR
    public Object aXYSYCVY(String str, Continuation continuation) {
        return HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C1661AAnYcst(str, null), continuation);
    }

    @Override // net.one97.paytm.moneytransfer.eas_revamp.repository.MY3jR
    public Object eszJ2B0a(String str, Continuation continuation) {
        return HicDZW.dUI84(Q5YIo.aXYSYCVY(), new MY3jR(str, null), continuation);
    }
}
