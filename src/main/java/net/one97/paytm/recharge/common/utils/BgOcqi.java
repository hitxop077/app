package net.one97.paytm.recharge.common.utils;

import com.paytm.network.utils.ErrorUtility;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.MNBnd;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class BgOcqi {
    public static boolean aXYSYCVY;
    public static final BgOcqi eszJ2B0a = new BgOcqi();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Function0<Unit> function0, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$block.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Function0<Unit> function0, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$block.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void ivfTYNl(boolean z10) {
        aXYSYCVY = z10;
    }

    public final void eLbhX59K(Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        MNBnd mNBndELbhX59K = kotlinx.coroutines.Q5YIo.eLbhX59K();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(mNBndELbhX59K), mNBndELbhX59K, null, new AAnYcst(block, null), 2, null);
    }

    public final void eszJ2B0a(String tag, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (obj instanceof p451om.AAnYcst) {
            p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
            p451om.LNd998w lNd998wRjljd6i = aAnYcst.rjljd6i();
            if (lNd998wRjljd6i == null) {
                lNd998wRjljd6i = new p451om.LNd998w(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
            }
            aAnYcst.n84TFkA9(lNd998wRjljd6i);
            p451om.LNd998w lNd998wRjljd6i2 = aAnYcst.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.oyaOvpOs(tag);
            }
        }
    }

    public final void zDWsfFRp(int i10) {
        p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        aAnYcstRtsRj.rtsRj(p451om.N1vNRFSd.AUTH);
        p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.q1ORKN(ErrorUtility.AUTH);
        }
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.oyaOvpOs(String.valueOf(i10));
        }
        if (aXYSYCVY) {
            p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.zPJpxWz("LOGIN_FAILED_AFTER_AUTH_FAILED");
            }
        } else {
            p451om.LNd998w lNd998wRjljd6i4 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i4 != null) {
                lNd998wRjljd6i4.zPJpxWz("LOGIN_FAILED");
            }
        }
        aXYSYCVY = false;
        ZQB7k.eszJ2B0a.eTQUrp(aAnYcstRtsRj);
    }

    public final void aXYSYCVY(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, lqJkkIVotwJU.ghpjHwJSnFAcY);
        kotlinx.coroutines.UjGBKKw ujGBKKwAXYSYCVY = kotlinx.coroutines.Q5YIo.aXYSYCVY();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(ujGBKKwAXYSYCVY), ujGBKKwAXYSYCVY, null, new MY3jR(function0, null), 2, null);
    }
}
