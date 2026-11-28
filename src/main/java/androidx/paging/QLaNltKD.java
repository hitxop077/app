package androidx.paging;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QLaNltKD {
    public final kotlinx.coroutines.flow.HicDZW eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function1 {
        final /* synthetic */ Function0<ECK8f> $pagingSourceFactory;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function0<? extends ECK8f> function0, Continuation<? super AAnYcst> continuation) {
            super(1, continuation);
            this.$pagingSourceFactory = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AAnYcst(this.$pagingSourceFactory, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$pagingSourceFactory.invoke();
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ECK8f> continuation) {
            return ((AAnYcst) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1, SuspendFunction {
        public MY3jR(Object obj) {
            super(1, obj, D4KLUvX.class, "create", "create(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ECK8f> continuation) {
            android.support.v4.media.MY3jR.eszJ2B0a(this.receiver);
            throw null;
        }
    }

    public QLaNltKD(YcaGN config, Object obj, ZQB7k zQB7k, Function0 pagingSourceFactory) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(pagingSourceFactory, "pagingSourceFactory");
        this.eszJ2B0a = new I1KGSb0S(pagingSourceFactory instanceof D4KLUvX ? new MY3jR(pagingSourceFactory) : new AAnYcst(pagingSourceFactory, null), obj, config, zQB7k).rjljd6i();
    }

    public final kotlinx.coroutines.flow.HicDZW eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ QLaNltKD(YcaGN ycaGN, Object obj, ZQB7k zQB7k, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(ycaGN, (i10 & 2) != 0 ? null : obj, zQB7k, function0);
    }

    public /* synthetic */ QLaNltKD(YcaGN ycaGN, Object obj, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(ycaGN, (i10 & 2) != 0 ? null : obj, function0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QLaNltKD(YcaGN config, Object obj, Function0 pagingSourceFactory) {
        this(config, obj, null, pagingSourceFactory);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(pagingSourceFactory, "pagingSourceFactory");
    }
}
