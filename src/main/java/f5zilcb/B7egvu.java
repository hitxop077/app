package f5zilcb;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class B7egvu implements ServiceConnection {
    public final int njNibPNp;
    public final /* synthetic */ RFQ3AA8 vo5p9AUA;

    public B7egvu(RFQ3AA8 rfq3aa8, int i10) {
        Objects.requireNonNull(rfq3aa8);
        this.vo5p9AUA = rfq3aa8;
        this.njNibPNp = i10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
        if (iBinder == null) {
            rfq3aa8.dhljW(16);
            return;
        }
        synchronized (rfq3aa8.baBvqf()) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                rfq3aa8.zlPyDfl((iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof HicDZW)) ? new YcaGN(iBinder) : (HicDZW) iInterfaceQueryLocalInterface);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.vo5p9AUA.wZvYQ(0, null, this.njNibPNp);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
        synchronized (rfq3aa8.baBvqf()) {
            rfq3aa8.zlPyDfl(null);
        }
        RFQ3AA8 rfq3aa9 = this.vo5p9AUA;
        int i10 = this.njNibPNp;
        Handler handler = rfq3aa9.ca3iT;
        handler.sendMessage(handler.obtainMessage(6, i10, 1));
    }
}
