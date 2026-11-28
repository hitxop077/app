package b8fb4bsn;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 implements ServiceConnection {
    public final /* synthetic */ AXWzg4r njNibPNp;

    public /* synthetic */ O5Z56VT6(AXWzg4r aXWzg4r, NUIvmoc nUIvmoc) {
        this.njNibPNp = aXWzg4r;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.njNibPNp.aXYSYCVY.zDWsfFRp("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        AXWzg4r aXWzg4r = this.njNibPNp;
        aXWzg4r.eLbhX59K().post(new VI3TfJlk(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.njNibPNp.aXYSYCVY.zDWsfFRp("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        AXWzg4r aXWzg4r = this.njNibPNp;
        aXWzg4r.eLbhX59K().post(new Gyx10a(this));
    }
}
