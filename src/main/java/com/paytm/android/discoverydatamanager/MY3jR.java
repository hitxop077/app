package com.paytm.android.discoverydatamanager;

import com.paytm.android.pd.db.DiscoveryDB;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public final K3.MY3jR aXYSYCVY;
    public final UjGBKKw eLbhX59K;
    public final DiscoveryDB eszJ2B0a;
    public final QLaNltKD zDWsfFRp;

    /* JADX INFO: renamed from: com.paytm.android.discoverydatamanager.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1068MY3jR extends SuspendLambda implements Function2 {
        int label;

        public C1068MY3jR(Continuation<? super C1068MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new C1068MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                K3.MY3jR mY3jRELbhX59K = MY3jR.this.eLbhX59K();
                this.label = 1;
                if (mY3jRELbhX59K.jAM6dcNA(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MY3jR.this.aXYSYCVY().clearAllTables();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1068MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(DiscoveryDB db2, K3.MY3jR prefs, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = db2;
        this.aXYSYCVY = prefs;
        this.eLbhX59K = ioDispatcher;
        this.zDWsfFRp = YcaGN.eszJ2B0a(ioDispatcher);
    }

    public final DiscoveryDB aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final K3.MY3jR eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final void eszJ2B0a() {
        Lx1jI.zDWsfFRp(this.zDWsfFRp, null, null, new C1068MY3jR(null), 3, null);
    }
}
