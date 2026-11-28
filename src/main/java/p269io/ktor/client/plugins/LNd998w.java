package p269io.ktor.client.plugins;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import p269io.ktor.client.plugins.api.HicDZW;
import p269io.ktor.client.plugins.api.LNd998w;
import p269io.ktor.client.statement.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {
    public static final p499qa.MY3jR aXYSYCVY;
    public static final p269io.ktor.client.plugins.api.AAnYcst eLbhX59K;
    public static final p499qa.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RFQ3AA8 rfq3aa8, Continuation<? super RFQ3AA8> continuation) {
            return ((AAnYcst) create(rfq3aa8, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            android.support.v4.media.MY3jR.eszJ2B0a(((RFQ3AA8) this.L$0).d2pAT().zDWsfFRp().xh7Miikf().osx7Pl0E(LNd998w.aXYSYCVY));
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p317ka.LNd998w lNd998w = (p317ka.LNd998w) this.L$0;
            android.support.v4.media.MY3jR.eszJ2B0a(lNd998w.zDWsfFRp().osx7Pl0E(LNd998w.eszJ2B0a));
            return null;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(p317ka.LNd998w lNd998w, p469pa.RFQ3AA8 rfq3aa8, Continuation<? super p469pa.RFQ3AA8> continuation) {
            MY3jR mY3jR = new MY3jR(continuation);
            mY3jR.L$0 = lNd998w;
            mY3jR.L$1 = rfq3aa8;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(p194ga.MY3jR.class);
        KType kTypeTypeOf2 = null;
        try {
            kTypeTypeOf = Reflection.typeOf(p194ga.MY3jR.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        eszJ2B0a = new p499qa.MY3jR("UploadProgressListenerAttributeKey", new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf));
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(p194ga.MY3jR.class);
        try {
            kTypeTypeOf2 = Reflection.typeOf(p194ga.MY3jR.class);
        } catch (Throwable unused2) {
        }
        aXYSYCVY = new p499qa.MY3jR("DownloadProgressListenerAttributeKey", new p651va.MY3jR(orCreateKotlinClass2, kTypeTypeOf2));
        eLbhX59K = HicDZW.eLbhX59K("BodyProgress", new Function1() { // from class: io.ktor.client.plugins.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LNd998w.aXYSYCVY((LNd998w) obj);
            }
        });
    }

    public static final Unit aXYSYCVY(p269io.ktor.client.plugins.api.LNd998w createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        createClientPlugin.osx7Pl0E(p269io.ktor.client.plugins.AAnYcst.eszJ2B0a, new MY3jR(null));
        createClientPlugin.osx7Pl0E(p269io.ktor.client.plugins.MY3jR.eszJ2B0a, new AAnYcst(null));
        return Unit.INSTANCE;
    }

    public static final p269io.ktor.client.plugins.api.AAnYcst ivfTYNl() {
        return eLbhX59K;
    }
}
