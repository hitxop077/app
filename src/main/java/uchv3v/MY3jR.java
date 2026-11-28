package uchv3v;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements ServiceConnection {
    public boolean njNibPNp = false;
    public final BlockingQueue vo5p9AUA = new LinkedBlockingQueue();

    public IBinder eszJ2B0a(long j10, TimeUnit timeUnit) throws TimeoutException {
        f5zilcb.VVpVRy.q1ORKN("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.njNibPNp) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.njNibPNp = true;
        IBinder iBinder = (IBinder) this.vo5p9AUA.poll(j10, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.vo5p9AUA.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
