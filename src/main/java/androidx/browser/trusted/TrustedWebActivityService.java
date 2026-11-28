package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import java.util.Locale;
import pvmlih.AAnYcst;
import y2bg43qq.GU39Hcg;
import y2bg43qq.JQAVH;
import y2bg43qq.SFMiYa;
import y2bg43qq.VVpVRy;
import ypmo8tp.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class TrustedWebActivityService extends Service {
    public NotificationManager njNibPNp;
    public int vo5p9AUA = -1;
    public final AAnYcst.MY3jR gmzPK = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AAnYcst.MY3jR {
        public MY3jR() {
        }

        @Override // pvmlih.AAnYcst
        public Bundle aaT6EaG(Bundle bundle) {
            m8rcW6();
            return new androidx.browser.trusted.MY3jR.N1vNRFSd(TrustedWebActivityService.this.zDWsfFRp(androidx.browser.trusted.MY3jR.RFQ3AA8.eszJ2B0a(bundle).eszJ2B0a)).eszJ2B0a();
        }

        @Override // pvmlih.AAnYcst
        public Bundle bzHsCEa(Bundle bundle) {
            m8rcW6();
            androidx.browser.trusted.MY3jR.LNd998w lNd998wEszJ2B0a = androidx.browser.trusted.MY3jR.LNd998w.eszJ2B0a(bundle);
            return new androidx.browser.trusted.MY3jR.N1vNRFSd(TrustedWebActivityService.this.zPJpxWz(lNd998wEszJ2B0a.eszJ2B0a, lNd998wEszJ2B0a.aXYSYCVY, lNd998wEszJ2B0a.eLbhX59K, lNd998wEszJ2B0a.zDWsfFRp)).eszJ2B0a();
        }

        @Override // pvmlih.AAnYcst
        public int dQccS3() {
            m8rcW6();
            return TrustedWebActivityService.this.rjljd6i();
        }

        @Override // pvmlih.AAnYcst
        public void hOufK(Bundle bundle) {
            m8rcW6();
            androidx.browser.trusted.MY3jR.AAnYcst aAnYcstEszJ2B0a = androidx.browser.trusted.MY3jR.AAnYcst.eszJ2B0a(bundle);
            TrustedWebActivityService.this.ivfTYNl(aAnYcstEszJ2B0a.eszJ2B0a, aAnYcstEszJ2B0a.aXYSYCVY);
        }

        public final void m8rcW6() {
            TrustedWebActivityService trustedWebActivityService = TrustedWebActivityService.this;
            if (trustedWebActivityService.vo5p9AUA == -1) {
                String[] packagesForUid = trustedWebActivityService.getPackageManager().getPackagesForUid(Binder.getCallingUid());
                if (packagesForUid == null) {
                    packagesForUid = new String[0];
                }
                JQAVH jqavhEszJ2B0a = TrustedWebActivityService.this.eLbhX59K().eszJ2B0a();
                PackageManager packageManager = TrustedWebActivityService.this.getPackageManager();
                if (jqavhEszJ2B0a != null) {
                    for (String str : packagesForUid) {
                        if (jqavhEszJ2B0a.eLbhX59K(str, packageManager)) {
                            TrustedWebActivityService.this.vo5p9AUA = Binder.getCallingUid();
                            break;
                        }
                    }
                }
            }
            if (TrustedWebActivityService.this.vo5p9AUA != Binder.getCallingUid()) {
                throw new SecurityException("Caller is not verified as Trusted Web Activity provider.");
            }
        }

        @Override // pvmlih.AAnYcst
        public Bundle nCkWf(String str, Bundle bundle, IBinder iBinder) {
            m8rcW6();
            return TrustedWebActivityService.this.osx7Pl0E(str, bundle, SFMiYa.eszJ2B0a(iBinder));
        }

        @Override // pvmlih.AAnYcst
        public int osx7Pl0E() {
            return 1;
        }

        @Override // pvmlih.AAnYcst
        public Bundle ueK9oLv() {
            m8rcW6();
            return new androidx.browser.trusted.MY3jR.C0295MY3jR(TrustedWebActivityService.this.dUI84()).eszJ2B0a();
        }

        @Override // pvmlih.AAnYcst
        public Bundle xtDvlagA() {
            m8rcW6();
            return TrustedWebActivityService.this.oZ7qYn();
        }
    }

    public static String eszJ2B0a(String str) {
        return str.toLowerCase(Locale.ROOT).replace(' ', '_') + "_channel_id";
    }

    public final void aXYSYCVY() {
        if (this.njNibPNp == null) {
            throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
        }
    }

    public Parcelable[] dUI84() {
        aXYSYCVY();
        return y2bg43qq.AAnYcst.eszJ2B0a(this.njNibPNp);
    }

    public abstract VVpVRy eLbhX59K();

    public void ivfTYNl(String str, int i10) {
        aXYSYCVY();
        this.njNibPNp.cancel(str, i10);
    }

    public Bundle oZ7qYn() {
        int iRjljd6i = rjljd6i();
        Bundle bundle = new Bundle();
        if (iRjljd6i == -1) {
            return bundle;
        }
        bundle.putParcelable("android.support.customtabs.trusted.SMALL_ICON_BITMAP", BitmapFactory.decodeResource(getResources(), iRjljd6i));
        return bundle;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.gmzPK;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.njNibPNp = (NotificationManager) getSystemService("notification");
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        this.vo5p9AUA = -1;
        return super.onUnbind(intent);
    }

    public Bundle osx7Pl0E(String str, Bundle bundle, SFMiYa sFMiYa) {
        return null;
    }

    public int rjljd6i() {
        try {
            Bundle bundle = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), 128).metaData;
            if (bundle == null) {
                return -1;
            }
            return bundle.getInt("android.support.customtabs.trusted.SMALL_ICON", -1);
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    public boolean zDWsfFRp(String str) {
        aXYSYCVY();
        if (!Jg4Z0Io9.osx7Pl0E(this).eszJ2B0a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        return GU39Hcg.aXYSYCVY(this.njNibPNp, eszJ2B0a(str));
    }

    public boolean zPJpxWz(String str, int i10, Notification notification, String str2) {
        aXYSYCVY();
        if (!Jg4Z0Io9.osx7Pl0E(this).eszJ2B0a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            String strEszJ2B0a = eszJ2B0a(str2);
            notification = GU39Hcg.eszJ2B0a(this, this.njNibPNp, notification, strEszJ2B0a, str2);
            if (!GU39Hcg.aXYSYCVY(this.njNibPNp, strEszJ2B0a)) {
                return false;
            }
        }
        this.njNibPNp.notify(str, i10, notification);
        return true;
    }
}
