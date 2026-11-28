package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import androidx.work.H8UuVVi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements androidx.work.impl.constraints.controllers.LNd998w {
    public final long aXYSYCVY;
    public final ConnectivityManager eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.work.N1vNRFSd $constraints;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ LNd998w this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ JmXmcSi $$this$callbackFlow;
            final /* synthetic */ IDClkQ0 $timeoutJob;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(IDClkQ0 iDClkQ0, JmXmcSi jmXmcSi) {
                super(1);
                this.$timeoutJob = iDClkQ0;
                this.$$this$callbackFlow = jmXmcSi;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.work.impl.constraints.AAnYcst) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.work.impl.constraints.AAnYcst it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                IDClkQ0.MY3jR.eszJ2B0a(this.$timeoutJob, null, 1, null);
                this.$$this$callbackFlow.eLbhX59K(it2);
            }
        }

        /* JADX INFO: renamed from: androidx.work.impl.constraints.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0736MY3jR extends Lambda implements Function0 {
            final /* synthetic */ Function0<Unit> $tryUnregister;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0736MY3jR(Function0<Unit> function0) {
                super(0);
                this.$tryUnregister = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m308invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m308invoke() {
                this.$tryUnregister.invoke();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ JmXmcSi $$this$callbackFlow;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(LNd998w lNd998w, JmXmcSi jmXmcSi, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.this$0 = lNd998w;
                this.$$this$callbackFlow = jmXmcSi;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RFQ3AA8(this.this$0, this.$$this$callbackFlow, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j10 = this.this$0.aXYSYCVY;
                    this.label = 1;
                    if (VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "NetworkRequestConstraintController didn't receive neither onCapabilitiesChanged/onLost callback, sending `ConstraintsNotMet` after " + this.this$0.aXYSYCVY + " ms");
                this.$$this$callbackFlow.eLbhX59K(new androidx.work.impl.constraints.AAnYcst.C0733AAnYcst(7));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.work.N1vNRFSd n1vNRFSd, LNd998w lNd998w, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$constraints = n1vNRFSd;
            this.this$0 = lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$constraints, this.this$0, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                NetworkRequest networkRequestZDWsfFRp = this.$constraints.zDWsfFRp();
                if (networkRequestZDWsfFRp == null) {
                    kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi.getChannel(), null, 1, null);
                    return Unit.INSTANCE;
                }
                AAnYcst aAnYcst = new AAnYcst(Lx1jI.zDWsfFRp(jmXmcSi, null, null, new RFQ3AA8(this.this$0, jmXmcSi, null), 3, null), jmXmcSi);
                C0736MY3jR c0736MY3jR = new C0736MY3jR(Build.VERSION.SDK_INT >= 30 ? GU39Hcg.eszJ2B0a.eLbhX59K(this.this$0.eszJ2B0a, networkRequestZDWsfFRp, aAnYcst) : androidx.work.impl.constraints.RFQ3AA8.aXYSYCVY.eszJ2B0a(this.this$0.eszJ2B0a, networkRequestZDWsfFRp, aAnYcst));
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, c0736MY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LNd998w(ConnectivityManager connManager, long j10) {
        Intrinsics.checkNotNullParameter(connManager, "connManager");
        this.eszJ2B0a = connManager;
        this.aXYSYCVY = j10;
    }

    @Override // androidx.work.impl.constraints.controllers.LNd998w
    public boolean aXYSYCVY(weea2.JmXmcSi workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        if (eLbhX59K(workSpec)) {
            throw new IllegalStateException("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        }
        return false;
    }

    @Override // androidx.work.impl.constraints.controllers.LNd998w
    public boolean eLbhX59K(weea2.JmXmcSi workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return workSpec.zPJpxWz.zDWsfFRp() != null;
    }

    @Override // androidx.work.impl.constraints.controllers.LNd998w
    public kotlinx.coroutines.flow.HicDZW eszJ2B0a(androidx.work.N1vNRFSd constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new MY3jR(constraints, this, null));
    }

    public /* synthetic */ LNd998w(ConnectivityManager connectivityManager, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(connectivityManager, (i10 & 2) != 0 ? 1000L : j10);
    }
}
