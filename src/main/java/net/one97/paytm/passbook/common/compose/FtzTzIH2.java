package net.one97.paytm.passbook.common.compose;

import androidx.compose.runtime.AWBQ0Hz;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class FtzTzIH2 {
    public final Map aXYSYCVY;
    public final Map eLbhX59K;
    public final kotlinx.coroutines.QLaNltKD eszJ2B0a;
    public final androidx.compose.runtime.FjjWA4N ivfTYNl;
    public final Set zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $onComplete;
        final /* synthetic */ androidx.compose.foundation.gestures.N1vNRFSd $state;
        final /* synthetic */ FjjWA4N $target;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.passbook.common.compose.FtzTzIH2$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1735MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.foundation.gestures.N1vNRFSd $state;
            final /* synthetic */ FjjWA4N $target;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1735MY3jR(androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd, FjjWA4N fjjWA4N, Continuation<? super C1735MY3jR> continuation) {
                super(2, continuation);
                this.$state = n1vNRFSd;
                this.$target = fjjWA4N;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1735MY3jR(this.$state, this.$target, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd = this.$state;
                    FjjWA4N fjjWA4N = this.$target;
                    this.label = 1;
                    if (androidx.compose.foundation.gestures.RFQ3AA8.q1ORKN(n1vNRFSd, fjjWA4N, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1735MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Function0<Unit> function0, androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd, FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$onComplete = function0;
            this.$state = n1vNRFSd;
            this.$target = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$onComplete, this.$state, this.$target, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineContext coroutineContextAXYSYCVY = androidx.compose.ui.platform.YcaGN.ca3iT.aXYSYCVY();
                    C1735MY3jR c1735MY3jR = new C1735MY3jR(this.$state, this.$target, null);
                    this.label = 1;
                    if (kotlinx.coroutines.HicDZW.dUI84(coroutineContextAXYSYCVY, c1735MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Function0<Unit> function0 = this.$onComplete;
                if (function0 != null) {
                    function0.invoke();
                }
            } catch (CancellationException unused) {
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public FtzTzIH2(kotlinx.coroutines.QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.eszJ2B0a = scope;
        this.aXYSYCVY = new LinkedHashMap();
        this.eLbhX59K = new LinkedHashMap();
        this.zDWsfFRp = new LinkedHashSet();
        this.ivfTYNl = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    }

    public static /* synthetic */ void aXYSYCVY(FtzTzIH2 ftzTzIH2, String str, FjjWA4N fjjWA4N, Function0 function0, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function0 = null;
        }
        ftzTzIH2.eszJ2B0a(str, fjjWA4N, function0);
    }

    public final boolean dUI84(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return Intrinsics.areEqual(ivfTYNl(), id2);
    }

    public final void eLbhX59K() {
        String strIvfTYNl = ivfTYNl();
        if (strIvfTYNl == null) {
            return;
        }
        q1ORKN(null);
        this.zDWsfFRp.remove(strIvfTYNl);
        aXYSYCVY(this, strIvfTYNl, FjjWA4N.Closed, null, 4, null);
    }

    public final void eszJ2B0a(String str, FjjWA4N fjjWA4N, Function0 function0) {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = (kotlinx.coroutines.IDClkQ0) this.eLbhX59K.get(str);
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd = (androidx.compose.foundation.gestures.N1vNRFSd) this.aXYSYCVY.get(str);
        if (n1vNRFSd == null) {
            return;
        }
        this.eLbhX59K.put(str, kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new MY3jR(function0, n1vNRFSd, fjjWA4N, null), 3, null));
    }

    public final String ivfTYNl() {
        return (String) this.ivfTYNl.getValue();
    }

    public final void oZ7qYn(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        String strIvfTYNl = ivfTYNl();
        if (strIvfTYNl == null || Intrinsics.areEqual(strIvfTYNl, id2)) {
            return;
        }
        q1ORKN(null);
        this.zDWsfFRp.remove(strIvfTYNl);
        aXYSYCVY(this, strIvfTYNl, FjjWA4N.Closed, null, 4, null);
    }

    public final void osx7Pl0E(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.zDWsfFRp.remove(id2);
    }

    public final void q1ORKN(String str) {
        this.ivfTYNl.setValue(str);
    }

    public final void qLLw0g(String id2, androidx.compose.foundation.gestures.N1vNRFSd state) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        this.aXYSYCVY.put(id2, state);
    }

    public final void rjljd6i(String id2, boolean z10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        if (z10) {
            q1ORKN(id2);
        } else if (Intrinsics.areEqual(ivfTYNl(), id2)) {
            q1ORKN(null);
        }
    }

    public final void uTIfLNK0(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.aXYSYCVY.remove(id2);
        this.zDWsfFRp.remove(id2);
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = (kotlinx.coroutines.IDClkQ0) this.eLbhX59K.remove(id2);
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
    }

    public final boolean zDWsfFRp(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return this.zDWsfFRp.remove(id2);
    }

    public final void zPJpxWz(String id2, Function0 function0) {
        FtzTzIH2 ftzTzIH2;
        Intrinsics.checkNotNullParameter(id2, "id");
        String strIvfTYNl = ivfTYNl();
        if (strIvfTYNl == null || Intrinsics.areEqual(strIvfTYNl, id2)) {
            ftzTzIH2 = this;
        } else {
            this.zDWsfFRp.remove(strIvfTYNl);
            ftzTzIH2 = this;
            aXYSYCVY(ftzTzIH2, strIvfTYNl, FjjWA4N.Closed, null, 4, null);
        }
        q1ORKN(id2);
        ftzTzIH2.zDWsfFRp.add(id2);
        eszJ2B0a(id2, FjjWA4N.Open, function0);
    }
}
