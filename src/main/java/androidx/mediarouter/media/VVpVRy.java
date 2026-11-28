package androidx.mediarouter.media;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy {
    public final RFQ3AA8 aXYSYCVY;
    public final Context eszJ2B0a;
    public boolean osx7Pl0E;
    public final PackageManager zDWsfFRp;
    public final ArrayList ivfTYNl = new ArrayList();
    public final BroadcastReceiver dUI84 = new MY3jR();
    public final Runnable oZ7qYn = new AAnYcst();
    public final Handler eLbhX59K = new Handler();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VVpVRy.this.osx7Pl0E();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends BroadcastReceiver {
        public MY3jR() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            VVpVRy.this.osx7Pl0E();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY(LNd998w lNd998w);

        void eszJ2B0a(LNd998w lNd998w);

        void zDWsfFRp(Bv3FS bv3FS, LNd998w.N1vNRFSd n1vNRFSd);
    }

    public VVpVRy(Context context, RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = rfq3aa8;
        this.zDWsfFRp = context.getPackageManager();
    }

    public static boolean ivfTYNl(List list, ServiceInfo serviceInfo) {
        if (serviceInfo != null && list != null && !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ServiceInfo serviceInfo2 = (ServiceInfo) it2.next();
                if (serviceInfo.packageName.equals(serviceInfo2.packageName) && serviceInfo.name.equals(serviceInfo2.name)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void dUI84() {
        if (this.osx7Pl0E) {
            return;
        }
        this.osx7Pl0E = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
        intentFilter.addDataScheme(p497q7.SFMiYa.KEY_PACKAGE);
        this.eszJ2B0a.registerReceiver(this.dUI84, intentFilter, null, this.eLbhX59K);
        this.eLbhX59K.post(this.oZ7qYn);
    }

    public final int eLbhX59K(String str, String str2) {
        int size = this.ivfTYNl.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((Bv3FS) this.ivfTYNl.get(i10)).z3luKc(str, str2)) {
                return i10;
            }
        }
        return -1;
    }

    public void osx7Pl0E() {
        int i10;
        if (this.osx7Pl0E) {
            List arrayList = new ArrayList();
            if (Build.VERSION.SDK_INT >= 30) {
                arrayList = zDWsfFRp();
            }
            int i11 = 0;
            Iterator<ResolveInfo> it2 = this.zDWsfFRp.queryIntentServices(new Intent("android.media.MediaRouteProviderService"), 0).iterator();
            while (it2.hasNext()) {
                ServiceInfo serviceInfo = it2.next().serviceInfo;
                if (serviceInfo != null && (!W7Cnq5.uTIfLNK0() || !ivfTYNl(arrayList, serviceInfo))) {
                    int iELbhX59K = eLbhX59K(serviceInfo.packageName, serviceInfo.name);
                    if (iELbhX59K < 0) {
                        final Bv3FS bv3FS = new Bv3FS(this.eszJ2B0a, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        bv3FS.fIz14cTt(new Bv3FS.AAnYcst() { // from class: jjxrs.OTtpwH
                            @Override // androidx.mediarouter.media.Bv3FS.AAnYcst
                            public final void eszJ2B0a(androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd) {
                                this.eszJ2B0a.aXYSYCVY.zDWsfFRp(bv3FS, n1vNRFSd);
                            }
                        });
                        bv3FS.m7KrVcu();
                        i10 = i11 + 1;
                        this.ivfTYNl.add(i11, bv3FS);
                        this.aXYSYCVY.eszJ2B0a(bv3FS);
                    } else if (iELbhX59K >= i11) {
                        Bv3FS bv3FS2 = (Bv3FS) this.ivfTYNl.get(iELbhX59K);
                        bv3FS2.m7KrVcu();
                        bv3FS2.aNB31q();
                        i10 = i11 + 1;
                        Collections.swap(this.ivfTYNl, iELbhX59K, i11);
                    }
                    i11 = i10;
                }
            }
            if (i11 < this.ivfTYNl.size()) {
                for (int size = this.ivfTYNl.size() - 1; size >= i11; size--) {
                    Bv3FS bv3FS3 = (Bv3FS) this.ivfTYNl.get(size);
                    this.aXYSYCVY.aXYSYCVY(bv3FS3);
                    this.ivfTYNl.remove(bv3FS3);
                    bv3FS3.fIz14cTt(null);
                    bv3FS3.rrOpSI();
                }
            }
        }
    }

    public List zDWsfFRp() {
        return (List) this.zDWsfFRp.queryIntentServices(new Intent("android.media.MediaRoute2ProviderService"), 0).stream().map(new Function() { // from class: jjxrs.QeEV5ji
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ResolveInfo) obj).serviceInfo;
            }
        }).collect(Collectors.toList());
    }
}
