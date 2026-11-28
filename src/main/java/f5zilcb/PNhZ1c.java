package f5zilcb;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import java.util.Objects;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class PNhZ1c implements Handler.Callback {
    public final /* synthetic */ VaiTyLF njNibPNp;

    public /* synthetic */ PNhZ1c(VaiTyLF vaiTyLF, byte[] bArr) {
        Objects.requireNonNull(vaiTyLF);
        this.njNibPNp = vaiTyLF;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            VaiTyLF vaiTyLF = this.njNibPNp;
            synchronized (vaiTyLF.osx7Pl0E()) {
                try {
                    KpPYc30 kpPYc30 = (KpPYc30) message.obj;
                    FtRxP0tp ftRxP0tp = (FtRxP0tp) vaiTyLF.osx7Pl0E().get(kpPYc30);
                    if (ftRxP0tp != null && ftRxP0tp.dUI84()) {
                        if (ftRxP0tp.zDWsfFRp()) {
                            ftRxP0tp.eszJ2B0a("GmsClientSupervisor");
                        }
                        vaiTyLF.osx7Pl0E().remove(kpPYc30);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        VaiTyLF vaiTyLF2 = this.njNibPNp;
        synchronized (vaiTyLF2.osx7Pl0E()) {
            try {
                KpPYc30 kpPYc31 = (KpPYc30) message.obj;
                FtRxP0tp ftRxP0tp2 = (FtRxP0tp) vaiTyLF2.osx7Pl0E().get(kpPYc31);
                if (ftRxP0tp2 != null && ftRxP0tp2.ivfTYNl() == 3) {
                    new StringBuilder(String.valueOf(kpPYc31).length() + 47);
                    new Exception();
                    ComponentName componentNameRjljd6i = ftRxP0tp2.rjljd6i();
                    if (componentNameRjljd6i == null) {
                        componentNameRjljd6i = kpPYc31.eLbhX59K();
                    }
                    if (componentNameRjljd6i == null) {
                        String strAXYSYCVY = kpPYc31.aXYSYCVY();
                        VVpVRy.uTIfLNK0(strAXYSYCVY);
                        componentNameRjljd6i = new ComponentName(strAXYSYCVY, SDKConstants.UNKNOWN);
                    }
                    ftRxP0tp2.onServiceDisconnected(componentNameRjljd6i);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }
}
