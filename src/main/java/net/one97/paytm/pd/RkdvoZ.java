package net.one97.paytm.pd;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlin.time.TimedValue;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RkdvoZ {
    public static com.paytm.android.pd.databinding.RFQ3AA8 aXYSYCVY;
    public static final RkdvoZ eszJ2B0a = new RkdvoZ();
    public static long eLbhX59K = -1;
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ AppCompatActivity $activity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(AppCompatActivity appCompatActivity, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$activity = appCompatActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RkdvoZ.aXYSYCVY = RkdvoZ.eszJ2B0a.zDWsfFRp(this.$activity);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void dUI84(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.eLbhX59K(), null, new MY3jR(activity, null), 2, null);
    }

    public final void eLbhX59K() {
        aXYSYCVY = null;
    }

    public final com.paytm.android.pd.databinding.RFQ3AA8 ivfTYNl(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        com.paytm.android.pd.databinding.RFQ3AA8 rfq3aa8 = aXYSYCVY;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        com.paytm.android.pd.databinding.RFQ3AA8 rfq3aa8ZDWsfFRp = zDWsfFRp(activity);
        aXYSYCVY = rfq3aa8ZDWsfFRp;
        return rfq3aa8ZDWsfFRp;
    }

    public final long osx7Pl0E() {
        return eLbhX59K;
    }

    public final com.paytm.android.pd.databinding.RFQ3AA8 zDWsfFRp(AppCompatActivity appCompatActivity) {
        long jM1921markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m1921markNowz9LOYto();
        TimedValue timedValue = new TimedValue(com.paytm.android.pd.databinding.RFQ3AA8.eLbhX59K(appCompatActivity.getLayoutInflater().cloneInContext(new nozcevf.LNd998w(appCompatActivity, R.style.Theme_Paytm_ScanPayUI_Light))), TimeSource.Monotonic.ValueTimeMark.m1926elapsedNowUwyO8pc(jM1921markNowz9LOYto), null);
        Object objComponent1 = timedValue.component1();
        Intrinsics.checkNotNullExpressionValue(objComponent1, "component1(...)");
        com.paytm.android.pd.databinding.RFQ3AA8 rfq3aa8 = (com.paytm.android.pd.databinding.RFQ3AA8) objComponent1;
        eLbhX59K = Duration.m1820getInWholeMillisecondsimpl(timedValue.getDuration());
        return rfq3aa8;
    }
}
