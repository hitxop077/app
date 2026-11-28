package ap6shhu;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 extends scaupg1.XbU7b {
    public final /* synthetic */ MY3jR aXYSYCVY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(MY3jR mY3jR, Looper looper) {
        super(looper);
        this.aXYSYCVY = mY3jR;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        MY3jR.dUI84(this.aXYSYCVY, message);
    }
}
