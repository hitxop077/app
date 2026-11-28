package C8;

import android.os.CountDownTimer;
import com.paytmbank.oauth.viewmodel.VerificationTimerViewModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public CountDownTimer aXYSYCVY;
    public final VerificationTimerViewModel eszJ2B0a;

    /* JADX INFO: renamed from: C8.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class CountDownTimerC0016MY3jR extends CountDownTimer {
        public final /* synthetic */ MY3jR eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CountDownTimerC0016MY3jR(long j10, long j11, MY3jR mY3jR) {
            super(j10, j11);
            this.eszJ2B0a = mY3jR;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.eszJ2B0a.eszJ2B0a.hdY4U1I();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            this.eszJ2B0a.eszJ2B0a.mdZSo(j10);
        }
    }

    public MY3jR(VerificationTimerViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.eszJ2B0a = viewModel;
    }

    public final void aXYSYCVY(long j10, long j11) {
        this.aXYSYCVY = new CountDownTimerC0016MY3jR(j10, j11, this).start();
    }

    public final void eLbhX59K() {
        CountDownTimer countDownTimer = this.aXYSYCVY;
        if (countDownTimer != null) {
            if (countDownTimer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timer");
                countDownTimer = null;
            }
            countDownTimer.cancel();
        }
    }
}
