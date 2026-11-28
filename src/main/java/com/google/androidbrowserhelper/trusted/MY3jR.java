package com.google.androidbrowserhelper.trusted;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import hirp4pk.XbU7b;
import java.util.List;
import phbrmr.HicDZW;
import vtiwnr1.JQAVH;
import vtiwnr1.LNd998w;
import vtiwnr1.Lx1jI;
import vtiwnr1.N1vNRFSd;
import y2bg43qq.Gyx10a;
import y2bg43qq.VI3TfJlk;
import y2bg43qq.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public final String aXYSYCVY;
    public final VVpVRy dUI84;
    public final int eLbhX59K;
    public Context eszJ2B0a;
    public RFQ3AA8 ivfTYNl;
    public boolean oZ7qYn;
    public Lx1jI osx7Pl0E;
    public long rjljd6i;
    public final int zDWsfFRp;
    public static InterfaceC0864MY3jR zPJpxWz = new InterfaceC0864MY3jR() { // from class: hirp4pk.AXWzg4r
        @Override // com.google.androidbrowserhelper.trusted.MY3jR.InterfaceC0864MY3jR
        public final void eszJ2B0a(Activity activity, boolean z10, String str) {
            com.google.androidbrowserhelper.trusted.MY3jR.sMxPLer(activity, z10, str);
        }
    };
    public static final AAnYcst qLLw0g = new AAnYcst() { // from class: hirp4pk.JmXmcSi
        @Override // com.google.androidbrowserhelper.trusted.MY3jR.AAnYcst
        public final void eszJ2B0a(Context context, y2bg43qq.Gyx10a gyx10a, String str, Runnable runnable) {
            com.google.androidbrowserhelper.trusted.MY3jR.ivfTYNl(context, gyx10a, str, runnable);
        }
    };
    public static final AAnYcst q1ORKN = new AAnYcst() { // from class: hirp4pk.Jg4Z0Io9
        @Override // com.google.androidbrowserhelper.trusted.MY3jR.AAnYcst
        public final void eszJ2B0a(Context context, y2bg43qq.Gyx10a gyx10a, String str, Runnable runnable) {
            com.google.androidbrowserhelper.trusted.MY3jR.dUI84(context, gyx10a, str, runnable);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(Context context, Gyx10a gyx10a, String str, Runnable runnable);
    }

    /* JADX INFO: renamed from: com.google.androidbrowserhelper.trusted.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0864MY3jR {
        void eszJ2B0a(Activity activity, boolean z10, String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends JQAVH {
        public final vtiwnr1.RFQ3AA8 gmzPK;
        public Runnable njNibPNp;
        public Runnable vo5p9AUA;

        public RFQ3AA8(vtiwnr1.RFQ3AA8 rfq3aa8) {
            this.gmzPK = rfq3aa8;
        }

        public final void aXYSYCVY(Runnable runnable, Runnable runnable2) {
            this.njNibPNp = runnable;
            this.vo5p9AUA = runnable2;
        }

        @Override // vtiwnr1.JQAVH
        public void onCustomTabsServiceConnected(ComponentName componentName, LNd998w lNd998w) {
            Runnable runnable;
            Runnable runnable2;
            if (!hirp4pk.MY3jR.eLbhX59K(MY3jR.this.eszJ2B0a.getPackageManager(), MY3jR.this.aXYSYCVY)) {
                lNd998w.zPJpxWz(0L);
            }
            try {
                MY3jR mY3jR = MY3jR.this;
                mY3jR.osx7Pl0E = lNd998w.oZ7qYn(this.gmzPK, mY3jR.zDWsfFRp);
                if (MY3jR.this.osx7Pl0E != null && (runnable2 = this.njNibPNp) != null) {
                    runnable2.run();
                } else if (MY3jR.this.osx7Pl0E == null && (runnable = this.vo5p9AUA) != null) {
                    runnable.run();
                }
            } catch (RuntimeException unused) {
                this.vo5p9AUA.run();
            }
            this.njNibPNp = null;
            this.vo5p9AUA = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            MY3jR.this.osx7Pl0E = null;
        }
    }

    public MY3jR(Context context, String str, Integer num, VVpVRy vVpVRy) {
        this.eszJ2B0a = context;
        this.zDWsfFRp = num.intValue();
        this.dUI84 = vVpVRy;
        if (str != null) {
            this.aXYSYCVY = str;
            this.eLbhX59K = 0;
        } else {
            com.google.androidbrowserhelper.trusted.AAnYcst.MY3jR mY3jRAXYSYCVY = com.google.androidbrowserhelper.trusted.AAnYcst.aXYSYCVY(context.getPackageManager());
            this.aXYSYCVY = mY3jRAXYSYCVY.aXYSYCVY;
            this.eLbhX59K = mY3jRAXYSYCVY.eszJ2B0a;
        }
    }

    public static /* synthetic */ void dUI84(Context context, Gyx10a gyx10a, String str, Runnable runnable) {
        context.startActivity(WebViewFallbackActivity.oZ7qYn(context, gyx10a.eLbhX59K(), XbU7b.ivfTYNl(context)));
        if (runnable != null) {
            runnable.run();
        }
    }

    public static /* synthetic */ void eLbhX59K(String str, Context context, Gyx10a gyx10a, String str2, Runnable runnable) {
        if (context instanceof Activity) {
            zPJpxWz.eszJ2B0a((Activity) context, false, str);
        }
    }

    public static /* synthetic */ void ivfTYNl(Context context, Gyx10a gyx10a, String str, Runnable runnable) {
        if (str == null) {
            str = LNd998w.ivfTYNl(context, null);
        }
        if (str == null) {
            if (context instanceof Activity) {
                zPJpxWz.eszJ2B0a((Activity) context, true, null);
                return;
            }
            return;
        }
        N1vNRFSd n1vNRFSdAXYSYCVY = gyx10a.aXYSYCVY();
        n1vNRFSdAXYSYCVY.eszJ2B0a.setPackage(str);
        if (hirp4pk.AAnYcst.eszJ2B0a(context.getPackageManager())) {
            n1vNRFSdAXYSYCVY.eszJ2B0a.putExtra("android.support.customtabs.extra.LAUNCH_AS_TRUSTED_WEB_ACTIVITY", true);
        }
        n1vNRFSdAXYSYCVY.eLbhX59K(context, gyx10a.eLbhX59K());
        if (runnable != null) {
            runnable.run();
        }
    }

    public static AAnYcst mTWLV(final String str) {
        return new AAnYcst() { // from class: hirp4pk.O5Z56VT6
            @Override // com.google.androidbrowserhelper.trusted.MY3jR.AAnYcst
            public final void eszJ2B0a(Context context, y2bg43qq.Gyx10a gyx10a, String str2, Runnable runnable) {
                com.google.androidbrowserhelper.trusted.MY3jR.eLbhX59K(str, context, gyx10a, str2, runnable);
            }
        };
    }

    public static void sMxPLer(final Activity activity, boolean z10, String str) {
        if (z10) {
            PackageManager packageManager = activity.getPackageManager();
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(new Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").setData(Uri.fromParts("http", "", null)), 73728);
            str = !listQueryIntentActivities.isEmpty() ? listQueryIntentActivities.get(0).loadLabel(packageManager).toString() : activity.getString(fnnox.AAnYcst.provider_unavailable_default_browser);
        }
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(new nozcevf.LNd998w(activity, HicDZW.Theme_AppCompat_DayNight_Dialog_Alert));
        mY3jR.uTIfLNK0(fnnox.AAnYcst.provider_unavailable_title);
        if (TextUtils.isEmpty(str)) {
            mY3jR.osx7Pl0E(activity.getString(fnnox.AAnYcst.provider_unavailable_fallback_message));
        } else {
            mY3jR.osx7Pl0E(activity.getString(fnnox.AAnYcst.provider_unavailable_message, str));
        }
        mY3jR.setPositiveButton(fnnox.AAnYcst.provider_unavailable_button_ok, new DialogInterface.OnClickListener() { // from class: hirp4pk.LksRT6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        }).aXYSYCVY(true);
        mY3jR.rjljd6i(new DialogInterface.OnDismissListener() { // from class: hirp4pk.RkdvoZ
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                activity.finish();
            }
        });
        mY3jR.uYRSwDm();
    }

    public void bsO5Vo(long j10) {
        this.rjljd6i = j10;
    }

    public void jAM6dcNA(Gyx10a gyx10a, vtiwnr1.RFQ3AA8 rfq3aa8, cyb88c.XbU7b xbU7b, Runnable runnable, AAnYcst aAnYcst) {
        MY3jR mY3jR;
        String str;
        if (this.oZ7qYn) {
            throw new IllegalStateException("TwaLauncher already destroyed");
        }
        if (this.eLbhX59K == 0) {
            rtsRj(gyx10a, rfq3aa8, xbU7b, runnable, aAnYcst);
            mY3jR = this;
        } else {
            mY3jR = this;
            aAnYcst.eszJ2B0a(mY3jR.eszJ2B0a, gyx10a, mY3jR.aXYSYCVY, runnable);
        }
        if (hirp4pk.AAnYcst.eszJ2B0a(mY3jR.eszJ2B0a.getPackageManager()) || (str = mY3jR.aXYSYCVY) == null) {
            return;
        }
        mY3jR.dUI84.aXYSYCVY(y2bg43qq.JQAVH.eszJ2B0a(str, mY3jR.eszJ2B0a.getPackageManager()));
    }

    public final void n84TFkA9(Gyx10a gyx10a, Runnable runnable) {
        Lx1jI lx1jI;
        if (this.oZ7qYn || (lx1jI = this.osx7Pl0E) == null) {
            return;
        }
        VI3TfJlk vI3TfJlkEszJ2B0a = gyx10a.eszJ2B0a(lx1jI);
        if (this.rjljd6i != 0) {
            vI3TfJlkEszJ2B0a.eszJ2B0a().putExtra("org.chromium.chrome.browser.customtabs.trusted.STARTUP_UPTIME_MILLIS", this.rjljd6i);
        }
        vI3TfJlkEszJ2B0a.eszJ2B0a().putExtra("org.chromium.chrome.browser.ANDROID_BROWSER_HELPER_VERSION", 7);
        FocusActivity.eszJ2B0a(vI3TfJlkEszJ2B0a.eszJ2B0a(), this.eszJ2B0a);
        vI3TfJlkEszJ2B0a.eLbhX59K(this.eszJ2B0a);
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void oyaOvpOs(final Gyx10a gyx10a, cyb88c.XbU7b xbU7b, final Runnable runnable) {
        Lx1jI lx1jI = this.osx7Pl0E;
        if (lx1jI == null) {
            throw new IllegalStateException("mSession is null in launchWhenSessionEstablished");
        }
        if (xbU7b != null) {
            xbU7b.aXYSYCVY(gyx10a, lx1jI, new Runnable() { // from class: hirp4pk.IMpOqqn
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.n84TFkA9(gyx10a, runnable);
                }
            });
        } else {
            n84TFkA9(gyx10a, runnable);
        }
    }

    public String rJCQt16() {
        return this.aXYSYCVY;
    }

    public final void rtsRj(final Gyx10a gyx10a, vtiwnr1.RFQ3AA8 rfq3aa8, final cyb88c.XbU7b xbU7b, final Runnable runnable, final AAnYcst aAnYcst) {
        if (xbU7b != null) {
            xbU7b.eszJ2B0a(this.aXYSYCVY, gyx10a);
        }
        Runnable runnable2 = new Runnable() { // from class: hirp4pk.XR9Xco
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.oyaOvpOs(gyx10a, xbU7b, runnable);
            }
        };
        if (this.osx7Pl0E != null) {
            runnable2.run();
            return;
        }
        Runnable runnable3 = new Runnable() { // from class: hirp4pk.H8UuVVi
            @Override // java.lang.Runnable
            public final void run() {
                com.google.androidbrowserhelper.trusted.MY3jR mY3jR = this.njNibPNp;
                aAnYcst.eszJ2B0a(mY3jR.eszJ2B0a, gyx10a, mY3jR.aXYSYCVY, runnable);
            }
        };
        if (this.ivfTYNl == null) {
            this.ivfTYNl = new RFQ3AA8(rfq3aa8);
        }
        this.ivfTYNl.aXYSYCVY(runnable2, runnable3);
        if (LNd998w.aXYSYCVY(this.eszJ2B0a, this.aXYSYCVY, this.ivfTYNl)) {
            return;
        }
        runnable3.run();
    }

    public void yxejkub() {
        if (this.oZ7qYn) {
            return;
        }
        RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 != null) {
            this.eszJ2B0a.unbindService(rfq3aa8);
        }
        this.eszJ2B0a = null;
        this.oZ7qYn = true;
    }
}
