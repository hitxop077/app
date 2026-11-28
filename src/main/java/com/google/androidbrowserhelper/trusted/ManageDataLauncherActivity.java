package com.google.androidbrowserhelper.trusted;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.Toast;
import hirp4pk.PGzD6265;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import jjawpar2.NUIvmoc;
import jjawpar2.O5Z56VT6;
import vtiwnr1.JQAVH;
import vtiwnr1.LNd998w;
import vtiwnr1.Lx1jI;
import vtiwnr1.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ManageDataLauncherActivity extends Activity {
    public String njNibPNp;
    public JQAVH vo5p9AUA;

    public static void aXYSYCVY(Context context, String str) {
        if (Build.VERSION.SDK_INT < 25) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        ShortcutManager shortcutManagerEszJ2B0a = O5Z56VT6.eszJ2B0a(context.getSystemService(NUIvmoc.eszJ2B0a()));
        if (!qLLw0g(str, packageManager)) {
            shortcutManagerEszJ2B0a.removeDynamicShortcuts(Collections.singletonList("android.support.customtabs.action.SITE_SETTINGS_SHORTCUT"));
            packageManager.setComponentEnabledSetting(new ComponentName(context, (Class<?>) ManageDataLauncherActivity.class), 2, 1);
            return;
        }
        packageManager.setComponentEnabledSetting(new ComponentName(context, (Class<?>) ManageDataLauncherActivity.class), 1, 1);
        ShortcutInfo shortcutInfoIvfTYNl = ivfTYNl(context, packageManager);
        if (shortcutInfoIvfTYNl == null) {
            shortcutManagerEszJ2B0a.removeDynamicShortcuts(Collections.singletonList("android.support.customtabs.action.SITE_SETTINGS_SHORTCUT"));
        } else {
            shortcutManagerEszJ2B0a.addDynamicShortcuts(Collections.singletonList(shortcutInfoIvfTYNl));
        }
    }

    public static ShortcutInfo ivfTYNl(Context context, PackageManager packageManager) {
        if (Build.VERSION.SDK_INT < 25) {
            return null;
        }
        Intent intent = new Intent(context, (Class<?>) ManageDataLauncherActivity.class);
        intent.setAction("android.support.customtabs.action.ACTION_MANAGE_TRUSTED_WEB_ACTIVITY_DATA");
        if (packageManager.queryIntentActivities(intent, 65536).size() == 0) {
            return null;
        }
        int identifier = context.getResources().getIdentifier("drawable/override_ic_site_settings", "drawable", context.getPackageName());
        ShortcutInfo.Builder longLabel = jjawpar2.AAnYcst.eszJ2B0a(context, "android.support.customtabs.action.SITE_SETTINGS_SHORTCUT").setShortLabel("Site Settings").setLongLabel("Manage website notifications, permissions, etc.");
        if (identifier == 0) {
            identifier = fnnox.MY3jR.ic_site_settings;
        }
        return longLabel.setIcon(Icon.createWithResource(context, identifier)).setIntent(intent).build();
    }

    public static boolean oZ7qYn(Activity activity, Lx1jI lx1jI, String str, Uri uri) {
        Intent intent = new N1vNRFSd.C2304N1vNRFSd().rjljd6i(lx1jI).eszJ2B0a().eszJ2B0a;
        intent.setAction("android.support.customtabs.action.ACTION_MANAGE_TRUSTED_WEB_ACTIVITY_DATA");
        intent.setPackage(str);
        intent.setData(uri);
        try {
            activity.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    public static boolean qLLw0g(String str, PackageManager packageManager) {
        if (str == null) {
            return false;
        }
        if (hirp4pk.MY3jR.osx7Pl0E(packageManager, str)) {
            return true;
        }
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        intent.addCategory("androidx.browser.trusted.category.LaunchSiteSettings");
        intent.setPackage(str);
        return packageManager.queryIntentServices(intent, 64).size() > 0;
    }

    public void dUI84() {
        Toast.makeText(this, getString(fnnox.AAnYcst.manage_space_no_data_toast), 1).show();
        finish();
    }

    public View eLbhX59K() {
        View progressBar = new ProgressBar(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        progressBar.setLayoutParams(layoutParams);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.addView(progressBar);
        return frameLayout;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String strEszJ2B0a = new PGzD6265(this).eszJ2B0a();
        this.njNibPNp = strEszJ2B0a;
        if (strEszJ2B0a == null) {
            dUI84();
            return;
        }
        if (!q1ORKN(strEszJ2B0a)) {
            osx7Pl0E();
            return;
        }
        View viewELbhX59K = eLbhX59K();
        if (viewELbhX59K != null) {
            setContentView(viewELbhX59K);
        }
        if (hirp4pk.MY3jR.zDWsfFRp(getPackageManager(), this.njNibPNp)) {
            this.vo5p9AUA = new AAnYcst();
        } else {
            this.vo5p9AUA = new RFQ3AA8();
        }
        LNd998w.eszJ2B0a(this, this.njNibPNp, this.vo5p9AUA);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        JQAVH jqavh = this.vo5p9AUA;
        if (jqavh != null) {
            unbindService(jqavh);
        }
        finish();
    }

    public void osx7Pl0E() {
        String string;
        try {
            string = getPackageManager().getApplicationLabel(getPackageManager().getApplicationInfo(this.njNibPNp, 0)).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            string = this.njNibPNp;
        }
        Toast.makeText(this, getString(fnnox.AAnYcst.manage_space_not_supported_toast, string), 1).show();
        finish();
    }

    public final boolean q1ORKN(String str) {
        IntentFilter intentFilter;
        if (hirp4pk.MY3jR.dUI84(getPackageManager(), str)) {
            return true;
        }
        List<ResolveInfo> listQueryIntentServices = getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService").setPackage(str), 64);
        return (listQueryIntentServices.isEmpty() || (intentFilter = listQueryIntentServices.get(0).filter) == null || !intentFilter.hasCategory("androidx.browser.trusted.category.TrustedWebActivities")) ? false : true;
    }

    public final void rjljd6i(Lx1jI lx1jI) {
        if (oZ7qYn(this, lx1jI, this.njNibPNp, zDWsfFRp())) {
            finish();
        } else {
            osx7Pl0E();
        }
    }

    public Uri zDWsfFRp() {
        try {
            ActivityInfo activityInfo = getPackageManager().getActivityInfo(getComponentName(), 128);
            Bundle bundle = activityInfo.metaData;
            if (bundle == null || !bundle.containsKey("android.support.customtabs.trusted.MANAGE_SPACE_URL")) {
                return null;
            }
            Uri uri = Uri.parse(activityInfo.metaData.getString("android.support.customtabs.trusted.MANAGE_SPACE_URL"));
            Objects.toString(uri);
            return uri;
        } catch (PackageManager.NameNotFoundException e10) {
            zPJpxWz(new RuntimeException(e10));
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends JQAVH {
        public AAnYcst() {
        }

        @Override // vtiwnr1.JQAVH
        public void onCustomTabsServiceConnected(ComponentName componentName, LNd998w lNd998w) {
            if (ManageDataLauncherActivity.this.isFinishing()) {
                return;
            }
            ManageDataLauncherActivity.this.rjljd6i(lNd998w.dUI84(null));
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends JQAVH {
        public Lx1jI njNibPNp;
        public vtiwnr1.RFQ3AA8 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends vtiwnr1.RFQ3AA8 {
            public MY3jR() {
            }

            @Override // vtiwnr1.RFQ3AA8
            public void onRelationshipValidationResult(int i10, Uri uri, boolean z10, Bundle bundle) {
                if (ManageDataLauncherActivity.this.isFinishing()) {
                    return;
                }
                if (z10) {
                    RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                    ManageDataLauncherActivity.this.rjljd6i(rfq3aa8.njNibPNp);
                    return;
                }
                ManageDataLauncherActivity.this.zPJpxWz(new RuntimeException("Failed to validate origin " + uri));
                ManageDataLauncherActivity.this.finish();
            }
        }

        public RFQ3AA8() {
            this.vo5p9AUA = new MY3jR();
        }

        @Override // vtiwnr1.JQAVH
        public void onCustomTabsServiceConnected(ComponentName componentName, LNd998w lNd998w) {
            if (ManageDataLauncherActivity.this.isFinishing()) {
                return;
            }
            Uri uriZDWsfFRp = ManageDataLauncherActivity.this.zDWsfFRp();
            if (uriZDWsfFRp == null) {
                ManageDataLauncherActivity.this.zPJpxWz(new RuntimeException("Can't launch settings without an url"));
                ManageDataLauncherActivity.this.finish();
                return;
            }
            this.njNibPNp = lNd998w.dUI84(this.vo5p9AUA);
            if (lNd998w.zPJpxWz(0L)) {
                this.njNibPNp.oZ7qYn(2, uriZDWsfFRp, null);
            } else {
                ManageDataLauncherActivity.this.dUI84();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public void zPJpxWz(RuntimeException runtimeException) {
        throw runtimeException;
    }
}
