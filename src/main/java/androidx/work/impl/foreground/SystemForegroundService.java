package androidx.work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import androidx.lifecycle.LifecycleService;
import androidx.work.H8UuVVi;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class SystemForegroundService extends LifecycleService implements androidx.work.impl.foreground.MY3jR.AAnYcst {
    public androidx.work.impl.foreground.MY3jR gmzPK;
    public boolean vo5p9AUA;
    public NotificationManager zYD7SXW6;
    public static final String xINpNt2d = H8UuVVi.rjljd6i("SystemFgService");
    public static SystemForegroundService fdmP9GD = null;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static void eszJ2B0a(Service service, int i10, Notification notification, int i11) {
            try {
                service.startForeground(i10, notification, i11);
            } catch (ForegroundServiceStartNotAllowedException e10) {
                H8UuVVi.ivfTYNl().q1ORKN(SystemForegroundService.xINpNt2d, "Unable to start foreground service", e10);
            } catch (SecurityException e11) {
                H8UuVVi.ivfTYNl().q1ORKN(SystemForegroundService.xINpNt2d, "Unable to start foreground service", e11);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static void eszJ2B0a(Service service, int i10, Notification notification, int i11) {
            service.startForeground(i10, notification, i11);
        }
    }

    private void osx7Pl0E() {
        this.zYD7SXW6 = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.MY3jR mY3jR = new androidx.work.impl.foreground.MY3jR(getApplicationContext());
        this.gmzPK = mY3jR;
        mY3jR.yxejkub(this);
    }

    @Override // androidx.work.impl.foreground.MY3jR.AAnYcst
    public void eLbhX59K(int i10, int i11, Notification notification) {
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 31) {
            AAnYcst.eszJ2B0a(this, i10, notification, i11);
        } else if (i12 >= 29) {
            MY3jR.eszJ2B0a(this, i10, notification, i11);
        } else {
            startForeground(i10, notification);
        }
    }

    @Override // androidx.work.impl.foreground.MY3jR.AAnYcst
    public void eszJ2B0a(int i10, Notification notification) {
        this.zYD7SXW6.notify(i10, notification);
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        fdmP9GD = this;
        osx7Pl0E();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.gmzPK.q1ORKN();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.vo5p9AUA) {
            H8UuVVi.ivfTYNl().osx7Pl0E(xINpNt2d, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.gmzPK.q1ORKN();
            osx7Pl0E();
            this.vo5p9AUA = false;
        }
        if (intent == null) {
            return 3;
        }
        this.gmzPK.uTIfLNK0(intent);
        return 3;
    }

    @Override // android.app.Service
    public void onTimeout(int i10) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.gmzPK.uYRSwDm(i10, EmiUtil.EMI_PLAN_REQUEST_CODE);
    }

    @Override // androidx.work.impl.foreground.MY3jR.AAnYcst
    public void stop() {
        this.vo5p9AUA = true;
        H8UuVVi.ivfTYNl().eszJ2B0a(xINpNt2d, "Shutting down.");
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        fdmP9GD = null;
        stopSelf();
    }

    @Override // androidx.work.impl.foreground.MY3jR.AAnYcst
    public void zDWsfFRp(int i10) {
        this.zYD7SXW6.cancel(i10);
    }

    public void onTimeout(int i10, int i11) {
        this.gmzPK.uYRSwDm(i10, i11);
    }
}
