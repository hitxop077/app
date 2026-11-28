package arfdww15;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b implements ServiceConnection {
    public final /* synthetic */ W7Cnq5 njNibPNp;

    public /* synthetic */ XbU7b(W7Cnq5 w7Cnq5, N1vNRFSd n1vNRFSd) {
        this.njNibPNp = w7Cnq5;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.njNibPNp.aXYSYCVY.zDWsfFRp("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        W7Cnq5 w7Cnq5 = this.njNibPNp;
        w7Cnq5.eLbhX59K().post(new RFQ3AA8(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.njNibPNp.aXYSYCVY.zDWsfFRp("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        W7Cnq5 w7Cnq5 = this.njNibPNp;
        w7Cnq5.eLbhX59K().post(new LNd998w(this));
    }
}
