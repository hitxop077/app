package ap6shhu;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.google.android.gms.cloudmessaging.zzd;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Jg4Z0Io9 {
    public final zzd aXYSYCVY;
    public final Messenger eszJ2B0a;

    public Jg4Z0Io9(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.eszJ2B0a = new Messenger(iBinder);
            this.aXYSYCVY = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor));
                throw new RemoteException();
            }
            this.aXYSYCVY = new zzd(iBinder);
            this.eszJ2B0a = null;
        }
    }

    public final void eszJ2B0a(Message message) throws RemoteException {
        Messenger messenger = this.eszJ2B0a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        zzd zzdVar = this.aXYSYCVY;
        if (zzdVar == null) {
            throw new IllegalStateException("Both messengers are null");
        }
        zzdVar.aXYSYCVY(message);
    }
}
