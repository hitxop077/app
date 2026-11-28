package p269io.ktor.client.plugins;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.coroutines.YcaGN;
import p269io.ktor.util.pipeline.N1vNRFSd;
import p317ka.HicDZW;
import p317ka.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GMtmhHQ {
    public static final LNd998w eLbhX59K = new LNd998w(0 == true ? 1 : 0);
    public static final p499qa.MY3jR zDWsfFRp;
    public final List aXYSYCVY;
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements CWlPQz9u {
        public final p269io.ktor.client.RFQ3AA8 aXYSYCVY;
        public int eLbhX59K;
        public final int eszJ2B0a;
        public p269io.ktor.client.call.AAnYcst zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends ContinuationImpl {
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AAnYcst.this.eszJ2B0a(null, this);
            }
        }

        public AAnYcst(int i10, p269io.ktor.client.RFQ3AA8 client) {
            Intrinsics.checkNotNullParameter(client, "client");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = client;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p269io.ktor.client.plugins.CWlPQz9u
        public Object eszJ2B0a(p317ka.LNd998w lNd998w, Continuation continuation) {
            MY3jR mY3jR;
            if (continuation instanceof MY3jR) {
                mY3jR = (MY3jR) continuation;
                int i10 = mY3jR.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    mY3jR.label = i10 - Integer.MIN_VALUE;
                } else {
                    mY3jR = new MY3jR(continuation);
                }
            } else {
                mY3jR = new MY3jR(continuation);
            }
            Object objZDWsfFRp = mY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = mY3jR.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(objZDWsfFRp);
                p269io.ktor.client.call.AAnYcst aAnYcst = this.zDWsfFRp;
                if (aAnYcst != null) {
                    YcaGN.osx7Pl0E(aAnYcst, null, 1, null);
                }
                int i12 = this.eLbhX59K;
                if (i12 >= this.eszJ2B0a) {
                    throw new YcaGN("Max send count " + this.eszJ2B0a + " exceeded. Consider increasing the property maxSendCount if more is required.");
                }
                this.eLbhX59K = i12 + 1;
                HicDZW hicDZWUTIfLNK0 = this.aXYSYCVY.uTIfLNK0();
                Object objIvfTYNl = lNd998w.ivfTYNl();
                mY3jR.label = 1;
                objZDWsfFRp = hicDZWUTIfLNK0.zDWsfFRp(lNd998w, objIvfTYNl, mY3jR);
                if (objZDWsfFRp == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objZDWsfFRp);
            }
            p269io.ktor.client.call.AAnYcst aAnYcst2 = objZDWsfFRp instanceof p269io.ktor.client.call.AAnYcst ? (p269io.ktor.client.call.AAnYcst) objZDWsfFRp : null;
            if (aAnYcst2 != null) {
                this.zDWsfFRp = aAnYcst2;
                return aAnYcst2;
            }
            throw new IllegalStateException(("Failed to execute send pipeline. Expected [HttpClientCall], but received " + objZDWsfFRp).toString());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements NUIvmoc {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function3 {
            final /* synthetic */ GMtmhHQ $plugin;
            final /* synthetic */ p269io.ktor.client.RFQ3AA8 $scope;
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(GMtmhHQ gMtmhHQ, p269io.ktor.client.RFQ3AA8 rfq3aa8, Continuation<? super MY3jR> continuation) {
                super(3, continuation);
                this.$plugin = gMtmhHQ;
                this.$scope = rfq3aa8;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(N1vNRFSd n1vNRFSd, Object obj, Continuation<? super Unit> continuation) {
                MY3jR mY3jR = new MY3jR(this.$plugin, this.$scope, continuation);
                mY3jR.L$0 = n1vNRFSd;
                mY3jR.L$1 = obj;
                return mY3jR.invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:34:0x00be, code lost:
            
                if (r1.ivfTYNl((p269io.ktor.client.call.AAnYcst) r9, r8) == r0) goto L35;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    Method dump skipped, instruction units count: 258
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.GMtmhHQ.LNd998w.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p269io.ktor.client.plugins.NUIvmoc
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(GMtmhHQ plugin, p269io.ktor.client.RFQ3AA8 scope) {
            Intrinsics.checkNotNullParameter(plugin, "plugin");
            Intrinsics.checkNotNullParameter(scope, "scope");
            scope.qLLw0g().q1ORKN(W7Cnq5.dUI84.eLbhX59K(), new MY3jR(plugin, scope, null));
        }

        @Override // p269io.ktor.client.plugins.NUIvmoc
        public p499qa.MY3jR getKey() {
            return GMtmhHQ.zDWsfFRp;
        }

        @Override // p269io.ktor.client.plugins.NUIvmoc
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public GMtmhHQ eszJ2B0a(Function1 block) {
            Intrinsics.checkNotNullParameter(block, "block");
            MY3jR mY3jR = new MY3jR();
            block.invoke(mY3jR);
            return new GMtmhHQ(mY3jR.eszJ2B0a(), null);
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public int eszJ2B0a = 20;

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements CWlPQz9u {
        public final CWlPQz9u aXYSYCVY;
        public final Function3 eszJ2B0a;

        public RFQ3AA8(Function3 interceptor, CWlPQz9u nextSender) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            Intrinsics.checkNotNullParameter(nextSender, "nextSender");
            this.eszJ2B0a = interceptor;
            this.aXYSYCVY = nextSender;
        }

        @Override // p269io.ktor.client.plugins.CWlPQz9u
        public Object eszJ2B0a(p317ka.LNd998w lNd998w, Continuation continuation) {
            return this.eszJ2B0a.invoke(this.aXYSYCVY, lNd998w, continuation);
        }
    }

    static {
        KType kTypeTypeOf = null;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GMtmhHQ.class);
        try {
            kTypeTypeOf = Reflection.typeOf(GMtmhHQ.class);
        } catch (Throwable unused) {
        }
        zDWsfFRp = new p499qa.MY3jR("HttpSend", new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf));
    }

    public /* synthetic */ GMtmhHQ(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public final void zDWsfFRp(Function3 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.aXYSYCVY.add(block);
    }

    public GMtmhHQ(int i10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = new ArrayList();
    }
}
