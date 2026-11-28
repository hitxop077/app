package tf9n8a5;

import android.os.SystemClock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QwG7ExJ extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ long zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QwG7ExJ(long j10, Continuation continuation) {
        super(2, continuation);
        this.zhrt = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QwG7ExJ(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new QwG7ExJ(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jElapsedRealtime;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            long j10 = this.zhrt;
            this.ihueSqAL = 1;
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (O5Z56VT6.osx7Pl0E && !O5Z56VT6.mTWLV) {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            RkdvoZ rkdvoZZPJpxWz = N5ObrQe.y6h7upOh ? O5Z56VT6.zPJpxWz() : null;
            if (rkdvoZZPJpxWz == RkdvoZ.NOT_VALIDATED) {
                jElapsedRealtime = ((O5Z56VT6.oZ7qYn != null ? O5Z56VT6.rjljd6i : O5Z56VT6.rJCQt16) + 10000) - SystemClock.elapsedRealtime();
            } else {
                jElapsedRealtime = 0;
            }
            if (rkdvoZZPJpxWz == null) {
                O5Z56VT6.rtsRj = true;
                O5Z56VT6.jAM6dcNA = true;
                LogUtil.INSTANCE.getClass();
            } else if (rkdvoZZPJpxWz.yDLVZ || rkdvoZZPJpxWz == RkdvoZ.UNREADABLE) {
                O5Z56VT6.mTWLV = true;
                O5Z56VT6.rtsRj = false;
                kotlinx.coroutines.IDClkQ0 iDClkQ0 = O5Z56VT6.sMxPLer;
                if (iDClkQ0 != null) {
                    kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
            } else if (jElapsedRealtime > 0) {
                O5Z56VT6.zDWsfFRp(jElapsedRealtime);
            } else {
                O5Z56VT6.mTWLV = true;
                O5Z56VT6.rtsRj = false;
                kotlinx.coroutines.IDClkQ0 iDClkQ1 = O5Z56VT6.sMxPLer;
                if (iDClkQ1 != null) {
                    kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
                }
                O5Z56VT6.oyaOvpOs = true;
                O5Z56VT6.dUI84(new AAnYcst(rkdvoZZPJpxWz, SystemClock.elapsedRealtime() - O5Z56VT6.rJCQt16, O5Z56VT6.jAM6dcNA, O5Z56VT6.dUI84));
            }
        }
        return Unit.INSTANCE;
    }
}
