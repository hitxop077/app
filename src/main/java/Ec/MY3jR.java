package Ec;

import net.one97.paytm.wallet.communicator.ScanNPayCommunicator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public static volatile AAnYcst eszJ2B0a;

    public static void aXYSYCVY() {
        eLbhX59K(false);
    }

    public static void eLbhX59K(boolean z10) {
        Class cls;
        if (eszJ2B0a == null) {
            if (z10) {
                try {
                    cls = Class.forName("net.one97.paytm_wallet.wallet.communicator.ScanNPayCommunicator");
                } catch (Exception e10) {
                    e10.toString();
                    return;
                } catch (Throwable th2) {
                    th2.toString();
                    return;
                }
            } else {
                cls = ScanNPayCommunicator.class;
            }
            eszJ2B0a = (AAnYcst) cls.newInstance();
        }
    }

    public static AAnYcst eszJ2B0a() {
        if (eszJ2B0a == null) {
            synchronized (MY3jR.class) {
                try {
                    if (eszJ2B0a == null) {
                        eLbhX59K(false);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eszJ2B0a;
    }
}
