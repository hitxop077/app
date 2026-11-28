package com.google.firebase.sessions.settings;

import androidx.datastore.core.HicDZW;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JQAVH;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 {
    public N1vNRFSd aXYSYCVY;
    public final HicDZW eszJ2B0a;
    public static final AAnYcst eLbhX59K = new AAnYcst(null);
    public static final androidx.datastore.preferences.core.XbU7b.MY3jR zDWsfFRp = androidx.datastore.preferences.core.HicDZW.eszJ2B0a("firebase_sessions_enabled");
    public static final androidx.datastore.preferences.core.XbU7b.MY3jR ivfTYNl = androidx.datastore.preferences.core.HicDZW.eLbhX59K("firebase_sessions_sampling_rate");
    public static final androidx.datastore.preferences.core.XbU7b.MY3jR osx7Pl0E = androidx.datastore.preferences.core.HicDZW.ivfTYNl("firebase_sessions_restart_timeout");
    public static final androidx.datastore.preferences.core.XbU7b.MY3jR dUI84 = androidx.datastore.preferences.core.HicDZW.ivfTYNl("firebase_sessions_cache_duration");
    public static final androidx.datastore.preferences.core.XbU7b.MY3jR oZ7qYn = androidx.datastore.preferences.core.HicDZW.osx7Pl0E("firebase_sessions_cache_updated_time");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.datastore.preferences.core.XbU7b.MY3jR $key;
        final /* synthetic */ Object $value;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ W7Cnq5 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Object obj, androidx.datastore.preferences.core.XbU7b.MY3jR mY3jR, W7Cnq5 w7Cnq5, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$value = obj;
            this.$key = mY3jR;
            this.this$0 = w7Cnq5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = new LNd998w(this.$value, this.$key, this.this$0, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.datastore.preferences.core.RFQ3AA8 rfq3aa8, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(rfq3aa8, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            androidx.datastore.preferences.core.RFQ3AA8 rfq3aa8 = (androidx.datastore.preferences.core.RFQ3AA8) this.L$0;
            Object obj2 = this.$value;
            if (obj2 != null) {
                rfq3aa8.zPJpxWz(this.$key, obj2);
            } else {
                rfq3aa8.rjljd6i(this.$key);
            }
            this.this$0.q1ORKN(rfq3aa8);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return W7Cnq5.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            W7Cnq5 w7Cnq5;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                W7Cnq5 w7Cnq6 = W7Cnq5.this;
                kotlinx.coroutines.flow.HicDZW data = w7Cnq6.eszJ2B0a.getData();
                this.L$0 = w7Cnq6;
                this.label = 1;
                Object objMK94T = Lx1jI.mK94T(data, this);
                if (objMK94T == coroutine_suspended) {
                    return coroutine_suspended;
                }
                w7Cnq5 = w7Cnq6;
                obj = objMK94T;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                w7Cnq5 = (W7Cnq5) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            w7Cnq5.q1ORKN(((androidx.datastore.preferences.core.XbU7b) obj).zDWsfFRp());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return W7Cnq5.this.oZ7qYn(null, null, this);
        }
    }

    public W7Cnq5(HicDZW dataStore) {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.eszJ2B0a = dataStore;
        JQAVH.aXYSYCVY(null, new MY3jR(null), 1, null);
    }

    public final Boolean dUI84() {
        N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionConfigs");
            n1vNRFSd = null;
        }
        return n1vNRFSd.eLbhX59K();
    }

    public final Integer ivfTYNl() {
        N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionConfigs");
            n1vNRFSd = null;
        }
        return n1vNRFSd.zDWsfFRp();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oZ7qYn(androidx.datastore.preferences.core.XbU7b.MY3jR mY3jR, Object obj, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object obj2 = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj2);
                HicDZW hicDZW = this.eszJ2B0a;
                LNd998w lNd998w = new LNd998w(obj, mY3jR, this, null);
                rfq3aa8.label = 1;
                if (androidx.datastore.preferences.core.JQAVH.eszJ2B0a(hicDZW, lNd998w, rfq3aa8) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj2);
            }
        } catch (IOException e10) {
            e10.toString();
        }
        return Unit.INSTANCE;
    }

    public final Double osx7Pl0E() {
        N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionConfigs");
            n1vNRFSd = null;
        }
        return n1vNRFSd.ivfTYNl();
    }

    public final void q1ORKN(androidx.datastore.preferences.core.XbU7b xbU7b) {
        this.aXYSYCVY = new N1vNRFSd((Boolean) xbU7b.aXYSYCVY(zDWsfFRp), (Double) xbU7b.aXYSYCVY(ivfTYNl), (Integer) xbU7b.aXYSYCVY(osx7Pl0E), (Integer) xbU7b.aXYSYCVY(dUI84), (Long) xbU7b.aXYSYCVY(oZ7qYn));
    }

    public final Object qLLw0g(Long l10, Continuation continuation) {
        Object objOZ7qYn = oZ7qYn(oZ7qYn, l10, continuation);
        return objOZ7qYn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOZ7qYn : Unit.INSTANCE;
    }

    public final Object rjljd6i(Double d10, Continuation continuation) {
        Object objOZ7qYn = oZ7qYn(ivfTYNl, d10, continuation);
        return objOZ7qYn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOZ7qYn : Unit.INSTANCE;
    }

    public final Object uTIfLNK0(Integer num, Continuation continuation) {
        Object objOZ7qYn = oZ7qYn(osx7Pl0E, num, continuation);
        return objOZ7qYn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOZ7qYn : Unit.INSTANCE;
    }

    public final Object uYRSwDm(Boolean bool, Continuation continuation) {
        Object objOZ7qYn = oZ7qYn(zDWsfFRp, bool, continuation);
        return objOZ7qYn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOZ7qYn : Unit.INSTANCE;
    }

    public final boolean zDWsfFRp() {
        N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        N1vNRFSd n1vNRFSd2 = null;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionConfigs");
            n1vNRFSd = null;
        }
        Long lAXYSYCVY = n1vNRFSd.aXYSYCVY();
        N1vNRFSd n1vNRFSd3 = this.aXYSYCVY;
        if (n1vNRFSd3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionConfigs");
        } else {
            n1vNRFSd2 = n1vNRFSd3;
        }
        Integer numEszJ2B0a = n1vNRFSd2.eszJ2B0a();
        return lAXYSYCVY == null || numEszJ2B0a == null || (System.currentTimeMillis() - lAXYSYCVY.longValue()) / ((long) 1000) >= ((long) numEszJ2B0a.intValue());
    }

    public final Object zPJpxWz(Integer num, Continuation continuation) {
        Object objOZ7qYn = oZ7qYn(dUI84, num, continuation);
        return objOZ7qYn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOZ7qYn : Unit.INSTANCE;
    }
}
