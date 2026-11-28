package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.Bv3FS;
import androidx.work.H8UuVVi;
import androidx.work.impl.ZQB7k;
import androidx.work.impl.constraints.HicDZW;
import androidx.work.impl.constraints.JQAVH;
import androidx.work.impl.constraints.XbU7b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlinx.coroutines.IDClkQ0;
import weea2.JmXmcSi;
import weea2.RkdvoZ;
import weea2.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR implements XbU7b, androidx.work.impl.XbU7b {
    public static final String zigsCJW = H8UuVVi.rjljd6i("SystemFgDispatcher");
    public final HicDZW dNE3s;
    public final Map fdmP9GD;
    public final k5en3m.AAnYcst gmzPK;
    public AAnYcst i2VlO;
    public Context njNibPNp;
    public final Map pz7TsV;
    public ZQB7k vo5p9AUA;
    public final Map vskcqLTQ;
    public VVpVRy xINpNt2d;
    public final Object zYD7SXW6 = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eLbhX59K(int i10, int i11, Notification notification);

        void eszJ2B0a(int i10, Notification notification);

        void stop();

        void zDWsfFRp(int i10);
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class RunnableC0740MY3jR implements Runnable {
        public final /* synthetic */ String njNibPNp;

        public RunnableC0740MY3jR(String str) {
            this.njNibPNp = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            JmXmcSi jmXmcSiDUI84 = MY3jR.this.vo5p9AUA.eTQUrp().dUI84(this.njNibPNp);
            if (jmXmcSiDUI84 == null || !jmXmcSiDUI84.q1ORKN()) {
                return;
            }
            synchronized (MY3jR.this.zYD7SXW6) {
                MY3jR.this.vskcqLTQ.put(RkdvoZ.eszJ2B0a(jmXmcSiDUI84), jmXmcSiDUI84);
                MY3jR mY3jR = MY3jR.this;
                MY3jR.this.pz7TsV.put(RkdvoZ.eszJ2B0a(jmXmcSiDUI84), JQAVH.eLbhX59K(mY3jR.dNE3s, jmXmcSiDUI84, mY3jR.gmzPK.eszJ2B0a(), MY3jR.this));
            }
        }
    }

    public MY3jR(Context context) {
        this.njNibPNp = context;
        ZQB7k zQB7kEImdmIyv = ZQB7k.eImdmIyv(context);
        this.vo5p9AUA = zQB7kEImdmIyv;
        this.gmzPK = zQB7kEImdmIyv.gA0EO();
        this.xINpNt2d = null;
        this.fdmP9GD = new LinkedHashMap();
        this.pz7TsV = new HashMap();
        this.vskcqLTQ = new HashMap();
        this.dNE3s = new HicDZW(this.vo5p9AUA.wtGiK9b());
        this.vo5p9AUA.eTQUrp().ivfTYNl(this);
    }

    public static Intent dUI84(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    public static Intent ivfTYNl(Context context, VVpVRy vVpVRy, Bv3FS bv3FS) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", bv3FS.eLbhX59K());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", bv3FS.eszJ2B0a());
        intent.putExtra("KEY_NOTIFICATION", bv3FS.aXYSYCVY());
        intent.putExtra("KEY_WORKSPEC_ID", vVpVRy.aXYSYCVY());
        intent.putExtra("KEY_GENERATION", vVpVRy.eszJ2B0a());
        return intent;
    }

    public static Intent osx7Pl0E(Context context, VVpVRy vVpVRy, Bv3FS bv3FS) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", vVpVRy.aXYSYCVY());
        intent.putExtra("KEY_GENERATION", vVpVRy.eszJ2B0a());
        intent.putExtra("KEY_NOTIFICATION_ID", bv3FS.eLbhX59K());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", bv3FS.eszJ2B0a());
        intent.putExtra("KEY_NOTIFICATION", bv3FS.aXYSYCVY());
        return intent;
    }

    @Override // androidx.work.impl.constraints.XbU7b
    public void eLbhX59K(JmXmcSi jmXmcSi, androidx.work.impl.constraints.AAnYcst aAnYcst) {
        if (aAnYcst instanceof androidx.work.impl.constraints.AAnYcst.C0733AAnYcst) {
            String str = jmXmcSi.eszJ2B0a;
            H8UuVVi.ivfTYNl().eszJ2B0a(zigsCJW, "Constraints unmet for WorkSpec " + str);
            this.vo5p9AUA.ceTXybVl(RkdvoZ.eszJ2B0a(jmXmcSi), ((androidx.work.impl.constraints.AAnYcst.C0733AAnYcst) aAnYcst).eszJ2B0a());
        }
    }

    @Override // androidx.work.impl.XbU7b
    public void eszJ2B0a(VVpVRy vVpVRy, boolean z10) {
        Map.Entry entry;
        synchronized (this.zYD7SXW6) {
            try {
                IDClkQ0 iDClkQ0 = ((JmXmcSi) this.vskcqLTQ.remove(vVpVRy)) != null ? (IDClkQ0) this.pz7TsV.remove(vVpVRy) : null;
                if (iDClkQ0 != null) {
                    iDClkQ0.dUI84(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Bv3FS bv3FS = (Bv3FS) this.fdmP9GD.remove(vVpVRy);
        if (vVpVRy.equals(this.xINpNt2d)) {
            if (this.fdmP9GD.size() > 0) {
                Iterator it2 = this.fdmP9GD.entrySet().iterator();
                Object next = it2.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it2.hasNext()) {
                        break;
                    } else {
                        next = it2.next();
                    }
                }
                this.xINpNt2d = (VVpVRy) entry.getKey();
                if (this.i2VlO != null) {
                    Bv3FS bv3FS2 = (Bv3FS) entry.getValue();
                    this.i2VlO.eLbhX59K(bv3FS2.eLbhX59K(), bv3FS2.eszJ2B0a(), bv3FS2.aXYSYCVY());
                    this.i2VlO.zDWsfFRp(bv3FS2.eLbhX59K());
                }
            } else {
                this.xINpNt2d = null;
            }
        }
        AAnYcst aAnYcst = this.i2VlO;
        if (bv3FS == null || aAnYcst == null) {
            return;
        }
        H8UuVVi.ivfTYNl().eszJ2B0a(zigsCJW, "Removing Notification (id: " + bv3FS.eLbhX59K() + ", workSpecId: " + vVpVRy + ", notificationType: " + bv3FS.eszJ2B0a());
        aAnYcst.zDWsfFRp(bv3FS.eLbhX59K());
    }

    public final void oZ7qYn(Intent intent) {
        H8UuVVi.ivfTYNl().osx7Pl0E(zigsCJW, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.vo5p9AUA.oZ7qYn(UUID.fromString(stringExtra));
    }

    public void q1ORKN() {
        this.i2VlO = null;
        synchronized (this.zYD7SXW6) {
            try {
                Iterator it2 = this.pz7TsV.values().iterator();
                while (it2.hasNext()) {
                    ((IDClkQ0) it2.next()).dUI84(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.vo5p9AUA.eTQUrp().uTIfLNK0(this);
    }

    public void qLLw0g(Intent intent) {
        H8UuVVi.ivfTYNl().osx7Pl0E(zigsCJW, "Stopping foreground service");
        AAnYcst aAnYcst = this.i2VlO;
        if (aAnYcst != null) {
            aAnYcst.stop();
        }
    }

    public final void rjljd6i(Intent intent) {
        if (this.i2VlO == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int iEszJ2B0a = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        VVpVRy vVpVRy = new VVpVRy(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        H8UuVVi.ivfTYNl().eszJ2B0a(zigsCJW, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        Bv3FS bv3FS = new Bv3FS(intExtra, notification, intExtra2);
        this.fdmP9GD.put(vVpVRy, bv3FS);
        Bv3FS bv3FS2 = (Bv3FS) this.fdmP9GD.get(this.xINpNt2d);
        if (bv3FS2 == null) {
            this.xINpNt2d = vVpVRy;
        } else {
            this.i2VlO.eszJ2B0a(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator it2 = this.fdmP9GD.entrySet().iterator();
                while (it2.hasNext()) {
                    iEszJ2B0a |= ((Bv3FS) ((Map.Entry) it2.next()).getValue()).eszJ2B0a();
                }
                bv3FS = new Bv3FS(bv3FS2.eLbhX59K(), bv3FS2.aXYSYCVY(), iEszJ2B0a);
            } else {
                bv3FS = bv3FS2;
            }
        }
        this.i2VlO.eLbhX59K(bv3FS.eLbhX59K(), bv3FS.eszJ2B0a(), bv3FS.aXYSYCVY());
    }

    public void uTIfLNK0(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            zPJpxWz(intent);
            rjljd6i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            rjljd6i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            oZ7qYn(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            qLLw0g(intent);
        }
    }

    public void uYRSwDm(int i10, int i11) {
        H8UuVVi.ivfTYNl().osx7Pl0E(zigsCJW, "Foreground service timed out, FGS type: " + i11);
        for (Map.Entry entry : this.fdmP9GD.entrySet()) {
            if (((Bv3FS) entry.getValue()).eszJ2B0a() == i11) {
                this.vo5p9AUA.ceTXybVl((VVpVRy) entry.getKey(), -128);
            }
        }
        AAnYcst aAnYcst = this.i2VlO;
        if (aAnYcst != null) {
            aAnYcst.stop();
        }
    }

    public void yxejkub(AAnYcst aAnYcst) {
        if (this.i2VlO != null) {
            H8UuVVi.ivfTYNl().eLbhX59K(zigsCJW, "A callback already exists.");
        } else {
            this.i2VlO = aAnYcst;
        }
    }

    public final void zPJpxWz(Intent intent) {
        H8UuVVi.ivfTYNl().osx7Pl0E(zigsCJW, "Started foreground service " + intent);
        this.gmzPK.aXYSYCVY(new RunnableC0740MY3jR(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }
}
