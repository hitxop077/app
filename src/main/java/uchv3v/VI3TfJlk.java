package uchv3v;

import android.content.Context;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk extends ir9vwy.VVpVRy {
    public final Context aXYSYCVY;
    public final /* synthetic */ N1vNRFSd eLbhX59K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VI3TfJlk(N1vNRFSd n1vNRFSd, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.eLbhX59K = n1vNRFSd;
        this.aXYSYCVY = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        N1vNRFSd n1vNRFSd = this.eLbhX59K;
        int iRjljd6i = n1vNRFSd.rjljd6i(this.aXYSYCVY);
        if (n1vNRFSd.uTIfLNK0(iRjljd6i)) {
            this.eLbhX59K.oyaOvpOs(this.aXYSYCVY, iRjljd6i);
        }
    }
}
