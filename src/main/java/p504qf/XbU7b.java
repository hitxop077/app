package p504qf;

import android.content.Context;
import androidx.lifecycle.RkdvoZ;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.eas.helper.Lx1jI;
import net.one97.paytm.moneytransfer.eas.util.ExpireWork;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b {
    public final Context aXYSYCVY;
    public final Lx1jI eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Lx1jI.MY3jR {
        public final /* synthetic */ Function1 aXYSYCVY;
        public final /* synthetic */ Function0 eszJ2B0a;

        public MY3jR(Function0 function0, Function1 function1) {
            this.eszJ2B0a = function0;
            this.aXYSYCVY = function1;
        }

        @Override // net.one97.paytm.moneytransfer.eas.helper.Lx1jI.MY3jR
        public void aXYSYCVY(long j10) {
            this.aXYSYCVY.invoke(Long.valueOf(j10));
        }

        @Override // net.one97.paytm.moneytransfer.eas.helper.Lx1jI.MY3jR
        public void eszJ2B0a() {
            this.eszJ2B0a.invoke();
        }
    }

    public XbU7b(Lx1jI collectExpireWorker, Context context) {
        Intrinsics.checkNotNullParameter(collectExpireWorker, "collectExpireWorker");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = collectExpireWorker;
        this.aXYSYCVY = context;
    }

    public final Lx1jI eszJ2B0a(int i10, String expiryAfter, RkdvoZ lifecycleOwner, Function0 onExpiredView, Function1 onTimerUpdate) {
        Intrinsics.checkNotNullParameter(expiryAfter, "expiryAfter");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onExpiredView, "onExpiredView");
        Intrinsics.checkNotNullParameter(onTimerUpdate, "onTimerUpdate");
        this.eszJ2B0a.oZ7qYn(this.aXYSYCVY, i10, expiryAfter, ExpireWork.class, 0, lifecycleOwner, new MY3jR(onExpiredView, onTimerUpdate));
        return this.eszJ2B0a;
    }
}
