package p269io.ktor.client.plugins;

import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.plugins.api.HicDZW;
import p269io.ktor.client.plugins.api.LNd998w;
import p269io.ktor.client.plugins.api.Lx1jI;
import p409na.PGzD6265;
import p409na.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LksRT6 {
    public static final ku.RFQ3AA8 aXYSYCVY;
    public static final p379ma.MY3jR eLbhX59K;
    public static final Set eszJ2B0a;
    public static final p269io.ktor.client.plugins.api.AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        final /* synthetic */ boolean $allowHttpsDowngrade;
        final /* synthetic */ boolean $checkHttpMethod;
        final /* synthetic */ LNd998w $this_createClientPlugin;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, boolean z11, LNd998w lNd998w, Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
            this.$checkHttpMethod = z10;
            this.$allowHttpsDowngrade = z11;
            this.$this_createClientPlugin = lNd998w;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Lx1jI.MY3jR mY3jR, p317ka.LNd998w lNd998w, Continuation<? super p269io.ktor.client.call.AAnYcst> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$checkHttpMethod, this.$allowHttpsDowngrade, this.$this_createClientPlugin, continuation);
            aAnYcst.L$0 = mY3jR;
            aAnYcst.L$1 = lNd998w;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p317ka.LNd998w lNd998w;
            Lx1jI.MY3jR mY3jR;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Lx1jI.MY3jR mY3jR2 = (Lx1jI.MY3jR) this.L$0;
                lNd998w = (p317ka.LNd998w) this.L$1;
                this.L$0 = mY3jR2;
                this.L$1 = lNd998w;
                this.label = 1;
                Object objEszJ2B0a = mY3jR2.eszJ2B0a(lNd998w, this);
                if (objEszJ2B0a != coroutine_suspended) {
                    mY3jR = mY3jR2;
                    obj = objEszJ2B0a;
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            lNd998w = (p317ka.LNd998w) this.L$1;
            mY3jR = (Lx1jI.MY3jR) this.L$0;
            ResultKt.throwOnFailure(obj);
            p317ka.LNd998w lNd998w2 = lNd998w;
            p269io.ktor.client.call.AAnYcst aAnYcst = (p269io.ktor.client.call.AAnYcst) obj;
            if (this.$checkHttpMethod && !LksRT6.eszJ2B0a.contains(aAnYcst.zDWsfFRp().getMethod())) {
                return aAnYcst;
            }
            boolean z10 = this.$allowHttpsDowngrade;
            p269io.ktor.client.RFQ3AA8 rfq3aa8AXYSYCVY = this.$this_createClientPlugin.aXYSYCVY();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            Object objELbhX59K = LksRT6.eLbhX59K(mY3jR, lNd998w2, aAnYcst, z10, rfq3aa8AXYSYCVY, this);
            return objELbhX59K == coroutine_suspended ? coroutine_suspended : objELbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0, XR9Xco.class, "<init>", "<init>()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final XR9Xco invoke() {
            return new XR9Xco();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LksRT6.eLbhX59K(null, null, null, false, null, this);
        }
    }

    static {
        RkdvoZ.MY3jR mY3jR = RkdvoZ.aXYSYCVY;
        eszJ2B0a = SetsKt.setOf((Object[]) new RkdvoZ[]{mY3jR.eLbhX59K(), mY3jR.zDWsfFRp()});
        aXYSYCVY = p621ua.MY3jR.eszJ2B0a("io.ktor.client.plugins.HttpRedirect");
        eLbhX59K = new p379ma.MY3jR();
        zDWsfFRp = HicDZW.aXYSYCVY("HttpRedirect", MY3jR.INSTANCE, new Function1() { // from class: io.ktor.client.plugins.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LksRT6.aXYSYCVY((LNd998w) obj);
            }
        });
    }

    public static final Unit aXYSYCVY(LNd998w createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        createClientPlugin.osx7Pl0E(Lx1jI.eszJ2B0a, new AAnYcst(((XR9Xco) createClientPlugin.ivfTYNl()).aXYSYCVY(), ((XR9Xco) createClientPlugin.ivfTYNl()).eszJ2B0a(), createClientPlugin, null));
        return Unit.INSTANCE;
    }

    public static final boolean dUI84(PGzD6265 pGzD6265) {
        int iCn2fu = pGzD6265.cn2fu();
        PGzD6265.MY3jR mY3jR = PGzD6265.gmzPK;
        return iCn2fu == mY3jR.rtsRj().cn2fu() || iCn2fu == mY3jR.qLLw0g().cn2fu() || iCn2fu == mY3jR.rrOpSI().cn2fu() || iCn2fu == mY3jR.fk0tr().cn2fu() || iCn2fu == mY3jR.aNB31q().cn2fu();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x010c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0115  */
    /* JADX WARN: Code duplicated, block: B:30:0x0157  */
    /* JADX WARN: Code duplicated, block: B:33:0x0196 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0197  */
    /* JADX WARN: Code duplicated, block: B:37:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:39:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [io.ktor.client.plugins.api.Lx1jI$MY3jR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r14v2, types: [T, ka.LNd998w] */
    /* JADX WARN: Type inference failed for: r19v0, types: [T, io.ktor.client.call.AAnYcst, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12, types: [T] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r6v0, types: [T] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, ka.LNd998w] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0197 -> B:35:0x019e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object eLbhX59K(io.ktor.client.plugins.api.Lx1jI.MY3jR r17, p317ka.LNd998w r18, p269io.ktor.client.call.AAnYcst r19, boolean r20, p269io.ktor.client.RFQ3AA8 r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p269io.ktor.client.plugins.LksRT6.eLbhX59K(io.ktor.client.plugins.api.Lx1jI$MY3jR, ka.LNd998w, io.ktor.client.call.AAnYcst, boolean, io.ktor.client.RFQ3AA8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final p269io.ktor.client.plugins.api.AAnYcst osx7Pl0E() {
        return zDWsfFRp;
    }
}
