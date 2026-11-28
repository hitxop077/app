package fe6rs;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import arfdww15.Ctz0A;
import arfdww15.ZIAa4n;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class TPlO3 extends ZIAa4n {
    public static TPlO3 zPJpxWz;
    public final Handler dUI84;
    public final UvR31Td oZ7qYn;
    public final Set rjljd6i;

    public TPlO3(Context context, UvR31Td uvR31Td) {
        super(new Ctz0A("SplitInstallListenerRegistry"), new IntentFilter("com.google.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService"), context);
        this.dUI84 = new Handler(Looper.getMainLooper());
        this.rjljd6i = new LinkedHashSet();
        this.oZ7qYn = uvR31Td;
    }

    public static synchronized TPlO3 dUI84(Context context) {
        try {
            if (zPJpxWz == null) {
                zPJpxWz = new TPlO3(context, ECK8f.INSTANCE);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return zPJpxWz;
    }

    @Override // arfdww15.ZIAa4n
    public final void eszJ2B0a(Context context, Intent intent) {
        Bundle bundleExtra = intent.getBundleExtra("session_state");
        if (bundleExtra == null) {
            return;
        }
        N1vNRFSd n1vNRFSdUYRSwDm = N1vNRFSd.uYRSwDm(bundleExtra);
        this.eszJ2B0a.eszJ2B0a("ListenerRegistryBroadcastReceiver.onReceive: %s", n1vNRFSdUYRSwDm);
        O0DWnU o0DWnUZza = this.oZ7qYn.zza();
        if (n1vNRFSdUYRSwDm.rjljd6i() != 3 || o0DWnUZza == null) {
            rjljd6i(n1vNRFSdUYRSwDm);
        } else {
            o0DWnUZza.eszJ2B0a(n1vNRFSdUYRSwDm.uTIfLNK0(), new B7egvu(this, n1vNRFSdUYRSwDm, intent, context));
        }
    }

    public final synchronized void rjljd6i(N1vNRFSd n1vNRFSd) {
        try {
            Iterator it2 = new LinkedHashSet(this.rjljd6i).iterator();
            while (it2.hasNext()) {
                ((XbU7b) it2.next()).eszJ2B0a(n1vNRFSd);
            }
            super.zDWsfFRp(n1vNRFSd);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
