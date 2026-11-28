package com.google.android.play.integrity.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements ServiceConnection {
    public final /* synthetic */ XbU7b njNibPNp;

    public /* synthetic */ LNd998w(XbU7b xbU7b, N1vNRFSd n1vNRFSd) {
        Objects.requireNonNull(xbU7b);
        this.njNibPNp = xbU7b;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        XbU7b xbU7b = this.njNibPNp;
        xbU7b.aXYSYCVY.zDWsfFRp("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        xbU7b.eLbhX59K().post(new AAnYcst(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        XbU7b xbU7b = this.njNibPNp;
        xbU7b.aXYSYCVY.zDWsfFRp("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        xbU7b.eLbhX59K().post(new RFQ3AA8(this));
    }
}
