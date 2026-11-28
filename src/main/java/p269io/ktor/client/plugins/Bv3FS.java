package p269io.ktor.client.plugins;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import p269io.ktor.client.plugins.api.HicDZW;
import p269io.ktor.client.plugins.api.LNd998w;
import p269io.ktor.client.statement.RFQ3AA8;
import p269io.ktor.util.pipeline.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Bv3FS {
    public static final p499qa.MY3jR aXYSYCVY;
    public static final p269io.ktor.client.plugins.api.AAnYcst eLbhX59K;
    public static final p499qa.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        final /* synthetic */ boolean $disabled;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
            this.$disabled = z10;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(N1vNRFSd n1vNRFSd, RFQ3AA8 rfq3aa8, Continuation<? super Unit> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$disabled, continuation);
            aAnYcst.L$0 = n1vNRFSd;
            aAnYcst.L$1 = rfq3aa8;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                N1vNRFSd n1vNRFSd = (N1vNRFSd) this.L$0;
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.L$1;
                if (this.$disabled) {
                    return Unit.INSTANCE;
                }
                if (rfq3aa8.d2pAT().xh7Miikf().eszJ2B0a(Bv3FS.eszJ2B0a)) {
                    return Unit.INSTANCE;
                }
                final p269io.ktor.client.plugins.internal.AAnYcst aAnYcst = new p269io.ktor.client.plugins.internal.AAnYcst(rfq3aa8.aXYSYCVY());
                p269io.ktor.client.call.AAnYcst aAnYcstEszJ2B0a = p256ia.AAnYcst.eszJ2B0a(rfq3aa8.d2pAT(), new Function0() { // from class: io.ktor.client.plugins.VVpVRy
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return aAnYcst.aXYSYCVY();
                    }
                });
                aAnYcstEszJ2B0a.xh7Miikf().eLbhX59K(Bv3FS.aXYSYCVY, Unit.INSTANCE);
                RFQ3AA8 rfq3aa8IvfTYNl = aAnYcstEszJ2B0a.ivfTYNl();
                this.L$0 = null;
                this.label = 1;
                if (n1vNRFSd.ivfTYNl(rfq3aa8IvfTYNl, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0, QLaNltKD.class, "<init>", "<init>()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final QLaNltKD invoke() {
            return new QLaNltKD();
        }
    }

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Unit.class);
        KType kTypeTypeOf2 = null;
        try {
            kTypeTypeOf = Reflection.typeOf(Unit.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        eszJ2B0a = new p499qa.MY3jR("SkipSaveBody", new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf));
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Unit.class);
        try {
            kTypeTypeOf2 = Reflection.typeOf(Unit.class);
        } catch (Throwable unused2) {
        }
        aXYSYCVY = new p499qa.MY3jR("ResponseBodySaved", new p651va.MY3jR(orCreateKotlinClass2, kTypeTypeOf2));
        eLbhX59K = HicDZW.aXYSYCVY("DoubleReceivePlugin", MY3jR.INSTANCE, new Function1() { // from class: io.ktor.client.plugins.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.aXYSYCVY((LNd998w) obj);
            }
        });
    }

    public static final Unit aXYSYCVY(LNd998w createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        createClientPlugin.aXYSYCVY().zPJpxWz().q1ORKN(p269io.ktor.client.statement.AAnYcst.dUI84.aXYSYCVY(), new AAnYcst(((QLaNltKD) createClientPlugin.ivfTYNl()).eszJ2B0a(), null));
        return Unit.INSTANCE;
    }

    public static final void dUI84(p317ka.LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(lNd998w, "<this>");
        lNd998w.zDWsfFRp().eLbhX59K(eszJ2B0a, Unit.INSTANCE);
    }

    public static final p269io.ktor.client.plugins.api.AAnYcst ivfTYNl() {
        return eLbhX59K;
    }

    public static final boolean osx7Pl0E(RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        return rfq3aa8.d2pAT().xh7Miikf().eszJ2B0a(aXYSYCVY);
    }
}
