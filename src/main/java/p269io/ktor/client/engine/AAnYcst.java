package p269io.ktor.client.engine;

import java.io.Closeable;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.ZTkvew3;
import p269io.ktor.client.RFQ3AA8;
import p317ka.GU39Hcg;
import p317ka.HicDZW;
import p317ka.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface AAnYcst extends QLaNltKD, Closeable {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: io.ktor.client.engine.AAnYcst$MY3jR$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1417AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ N1vNRFSd $requestData;
            int label;
            final /* synthetic */ AAnYcst this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1417AAnYcst(AAnYcst aAnYcst, N1vNRFSd n1vNRFSd, Continuation<? super C1417AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = aAnYcst;
                this.$requestData = n1vNRFSd;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1417AAnYcst(this.this$0, this.$requestData, continuation);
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
                if (MY3jR.osx7Pl0E(this.this$0)) {
                    throw new p269io.ktor.client.engine.MY3jR(null, 1, null);
                }
                AAnYcst aAnYcst = this.this$0;
                N1vNRFSd n1vNRFSd = this.$requestData;
                this.label = 1;
                Object objFuOP47Cb = aAnYcst.fuOP47Cb(n1vNRFSd, this);
                return objFuOP47Cb == coroutine_suspended ? coroutine_suspended : objFuOP47Cb;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super GU39Hcg> continuation) {
                return ((C1417AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: io.ktor.client.engine.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1418MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public C1418MY3jR(Continuation<? super C1418MY3jR> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return MY3jR.ivfTYNl(null, null, this);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
            final /* synthetic */ p269io.ktor.client.RFQ3AA8 $client;
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;
            final /* synthetic */ AAnYcst this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(p269io.ktor.client.RFQ3AA8 rfq3aa8, AAnYcst aAnYcst, Continuation<? super RFQ3AA8> continuation) {
                super(3, continuation);
                this.$client = rfq3aa8;
                this.this$0 = aAnYcst;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$2(p269io.ktor.client.RFQ3AA8 rfq3aa8, p269io.ktor.client.statement.RFQ3AA8 rfq3aa9, Throwable th2) {
                if (th2 != null) {
                    rfq3aa8.rjljd6i().eszJ2B0a(p348la.MY3jR.eLbhX59K(), rfq3aa9);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(p269io.ktor.util.pipeline.N1vNRFSd n1vNRFSd, Object obj, Continuation<? super Unit> continuation) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$client, this.this$0, continuation);
                rfq3aa8.L$0 = n1vNRFSd;
                rfq3aa8.L$1 = obj;
                return rfq3aa8.invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x00ee, code lost:
            
                if (r3.ivfTYNl(r5, r9) == r0) goto L31;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    Method dump skipped, instruction units count: 244
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.AAnYcst.MY3jR.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public static Set dUI84(AAnYcst aAnYcst) {
            return SetsKt.emptySet();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static Object ivfTYNl(AAnYcst aAnYcst, N1vNRFSd n1vNRFSd, Continuation continuation) {
            C1418MY3jR c1418MY3jR;
            if (continuation instanceof C1418MY3jR) {
                c1418MY3jR = (C1418MY3jR) continuation;
                int i10 = c1418MY3jR.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c1418MY3jR.label = i10 - Integer.MIN_VALUE;
                } else {
                    c1418MY3jR = new C1418MY3jR(continuation);
                }
            } else {
                c1418MY3jR = new C1418MY3jR(continuation);
            }
            Object objAXYSYCVY = c1418MY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = c1418MY3jR.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(objAXYSYCVY);
                IDClkQ0 iDClkQ0ZDWsfFRp = n1vNRFSd.zDWsfFRp();
                c1418MY3jR.L$0 = aAnYcst;
                c1418MY3jR.L$1 = n1vNRFSd;
                c1418MY3jR.label = 1;
                objAXYSYCVY = Bv3FS.aXYSYCVY(aAnYcst, iDClkQ0ZDWsfFRp, c1418MY3jR);
                if (objAXYSYCVY != coroutine_suspended) {
                }
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAXYSYCVY);
                return objAXYSYCVY;
            }
            n1vNRFSd = (N1vNRFSd) c1418MY3jR.L$1;
            aAnYcst = (AAnYcst) c1418MY3jR.L$0;
            ResultKt.throwOnFailure(objAXYSYCVY);
            AAnYcst aAnYcst2 = aAnYcst;
            CoroutineContext coroutineContext = (CoroutineContext) objAXYSYCVY;
            ZTkvew3 zTkvew3AXYSYCVY = Lx1jI.aXYSYCVY(aAnYcst2, coroutineContext.plus(new VVpVRy(coroutineContext)), null, new C1417AAnYcst(aAnYcst2, n1vNRFSd, null), 2, null);
            c1418MY3jR.L$0 = null;
            c1418MY3jR.L$1 = null;
            c1418MY3jR.label = 2;
            Object objRjljd6i = zTkvew3AXYSYCVY.rjljd6i(c1418MY3jR);
            return objRjljd6i == coroutine_suspended ? coroutine_suspended : objRjljd6i;
        }

        public static void oZ7qYn(AAnYcst aAnYcst, p269io.ktor.client.RFQ3AA8 client) {
            Intrinsics.checkNotNullParameter(client, "client");
            client.uTIfLNK0().q1ORKN(HicDZW.dUI84.eszJ2B0a(), new RFQ3AA8(client, aAnYcst, null));
        }

        public static boolean osx7Pl0E(AAnYcst aAnYcst) {
            IDClkQ0 iDClkQ0 = (IDClkQ0) aAnYcst.getCoroutineContext().get(IDClkQ0.eTQUrp);
            return !(iDClkQ0 != null ? iDClkQ0.isActive() : false);
        }

        public static void zDWsfFRp(AAnYcst aAnYcst, N1vNRFSd n1vNRFSd) {
            for (GU39Hcg gU39Hcg : n1vNRFSd.dUI84()) {
                if (!aAnYcst.kwniG().contains(gU39Hcg)) {
                    throw new IllegalArgumentException(("Engine doesn't support " + gU39Hcg).toString());
                }
            }
        }
    }

    void eeLOeo0r(RFQ3AA8 rfq3aa8);

    Object fuOP47Cb(N1vNRFSd n1vNRFSd, Continuation continuation);

    JQAVH getConfig();

    Set kwniG();
}
