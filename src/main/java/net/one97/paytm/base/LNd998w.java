package net.one97.paytm.base;

import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static long aXYSYCVY = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: net.one97.paytm.base.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1593MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ int $level;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1593MY3jR(int i10, Continuation<? super C1593MY3jR> continuation) {
                super(2, continuation);
                this.$level = i10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1593MY3jR(this.$level, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.$level >= 10 && p454op.AAnYcst.zDWsfFRp().getBooleanFromGTM(ScanPayGtmKeys.KEY_IS_SYSTEM_GC_ENABLED, true)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long minutes = TimeUnit.MILLISECONDS.toMinutes(jCurrentTimeMillis - LNd998w.aXYSYCVY);
                    if (LNd998w.aXYSYCVY == -1 || minutes >= 10) {
                        LNd998w.aXYSYCVY = jCurrentTimeMillis;
                        System.gc();
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1593MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(int i10, QLaNltKD coroutineScope) {
            Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
            Lx1jI.zDWsfFRp(coroutineScope, Q5YIo.aXYSYCVY(), null, new C1593MY3jR(i10, null), 2, null);
        }

        public MY3jR() {
        }
    }
}
