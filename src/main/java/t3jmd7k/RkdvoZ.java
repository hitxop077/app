package t3jmd7k;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RkdvoZ {
    public static RkdvoZ ivfTYNl;
    public final Handler eszJ2B0a = new Handler(Looper.getMainLooper());
    public final CopyOnWriteArrayList aXYSYCVY = new CopyOnWriteArrayList();
    public final Object eLbhX59K = new Object();
    public int zDWsfFRp = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static volatile boolean eszJ2B0a;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends BroadcastReceiver {
        public LNd998w() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iDUI84 = RkdvoZ.dUI84(context);
            int i10 = YcaGN.eszJ2B0a;
            if (i10 >= 29 && !AAnYcst.eszJ2B0a && iDUI84 == 5) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) t3jmd7k.MY3jR.ivfTYNl((TelephonyManager) context.getSystemService(p524r4.HicDZW.KEY_PHONE));
                    N1vNRFSd n1vNRFSd = new N1vNRFSd();
                    if (i10 < 31) {
                        telephonyManager.listen(n1vNRFSd, 1);
                    } else {
                        telephonyManager.listen(n1vNRFSd, 1048576);
                    }
                    telephonyManager.listen(n1vNRFSd, 0);
                    return;
                } catch (RuntimeException unused) {
                }
            }
            RkdvoZ.this.zPJpxWz(iDUI84);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends PhoneStateListener {
        public N1vNRFSd() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
            int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
            RkdvoZ.this.zPJpxWz(overrideNetworkType == 3 || overrideNetworkType == 4 ? 10 : 5);
        }

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(ServiceState serviceState) {
            String string = serviceState == null ? "" : serviceState.toString();
            RkdvoZ.this.zPJpxWz(string.contains("nrState=CONNECTED") || string.contains("nrState=NOT_RESTRICTED") ? 10 : 5);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void eszJ2B0a(int i10);
    }

    public RkdvoZ(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new LNd998w(), intentFilter);
    }

    public static int dUI84(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i10 = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i10 = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return ivfTYNl(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i10;
    }

    public static int ivfTYNl(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return YcaGN.eszJ2B0a >= 29 ? 9 : 0;
        }
    }

    public static synchronized RkdvoZ zDWsfFRp(Context context) {
        try {
            if (ivfTYNl == null) {
                ivfTYNl = new RkdvoZ(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return ivfTYNl;
    }

    public void oZ7qYn(final RFQ3AA8 rfq3aa8) {
        rjljd6i();
        this.aXYSYCVY.add(new WeakReference(rfq3aa8));
        this.eszJ2B0a.post(new Runnable() { // from class: t3jmd7k.LksRT6
            @Override // java.lang.Runnable
            public final void run() {
                rfq3aa8.eszJ2B0a(this.njNibPNp.osx7Pl0E());
            }
        });
    }

    public int osx7Pl0E() {
        int i10;
        synchronized (this.eLbhX59K) {
            i10 = this.zDWsfFRp;
        }
        return i10;
    }

    public final void rjljd6i() {
        for (WeakReference weakReference : this.aXYSYCVY) {
            if (weakReference.get() == null) {
                this.aXYSYCVY.remove(weakReference);
            }
        }
    }

    public final void zPJpxWz(int i10) {
        synchronized (this.eLbhX59K) {
            try {
                if (this.zDWsfFRp == i10) {
                    return;
                }
                this.zDWsfFRp = i10;
                for (WeakReference weakReference : this.aXYSYCVY) {
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) weakReference.get();
                    if (rfq3aa8 != null) {
                        rfq3aa8.eszJ2B0a(i10);
                    } else {
                        this.aXYSYCVY.remove(weakReference);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
