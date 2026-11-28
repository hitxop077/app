package a9xhjro;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AliKj1I implements ServiceConnection {
    public final /* synthetic */ ItX6BnZf njNibPNp;

    public /* synthetic */ AliKj1I(ItX6BnZf itX6BnZf, PGzD6265 pGzD6265) {
        this.njNibPNp = itX6BnZf;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.njNibPNp.aXYSYCVY.zDWsfFRp("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        ItX6BnZf itX6BnZf = this.njNibPNp;
        itX6BnZf.eLbhX59K().post(new RkdvoZ(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.njNibPNp.aXYSYCVY.zDWsfFRp("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        ItX6BnZf itX6BnZf = this.njNibPNp;
        itX6BnZf.eLbhX59K().post(new IMpOqqn(this));
    }
}
