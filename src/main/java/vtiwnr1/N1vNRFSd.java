package vtiwnr1;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public final Bundle aXYSYCVY;
    public final Intent eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static String eszJ2B0a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public static void eszJ2B0a(ActivityOptions activityOptions, boolean z10) {
            activityOptions.setAllowPassThroughOnTouchOutside(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static ActivityOptions eszJ2B0a() {
            return ActivityOptions.makeBasic();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static void eszJ2B0a(ActivityOptions activityOptions, boolean z10) {
            activityOptions.setShareIdentityEnabled(z10);
        }
    }

    public N1vNRFSd(Intent intent, Bundle bundle) {
        this.eszJ2B0a = intent;
        this.aXYSYCVY = bundle;
    }

    public static boolean aXYSYCVY(Intent intent) {
        return !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false);
    }

    public static vtiwnr1.AAnYcst eszJ2B0a(Intent intent, int i10) {
        Bundle bundle;
        if (i10 < 0 || i10 > 2 || i10 == 0) {
            throw new IllegalArgumentException("Invalid colorScheme: " + i10);
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return vtiwnr1.AAnYcst.eszJ2B0a(null);
        }
        vtiwnr1.AAnYcst aAnYcstEszJ2B0a = vtiwnr1.AAnYcst.eszJ2B0a(extras);
        SparseArray sparseParcelableArray = extras.getSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS");
        return (sparseParcelableArray == null || (bundle = (Bundle) sparseParcelableArray.get(i10)) == null) ? aAnYcstEszJ2B0a : vtiwnr1.AAnYcst.eszJ2B0a(bundle).eLbhX59K(aAnYcstEszJ2B0a);
    }

    public void eLbhX59K(Context context, Uri uri) {
        this.eszJ2B0a.setData(uri);
        fc6oya3h.RFQ3AA8.rJCQt16(context, this.eszJ2B0a, this.aXYSYCVY);
    }

    /* JADX INFO: renamed from: vtiwnr1.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2304N1vNRFSd {
        public Bundle dUI84;
        public ArrayList eLbhX59K;
        public ArrayList ivfTYNl;
        public SparseArray osx7Pl0E;
        public ArrayList qLLw0g;
        public ActivityOptions zDWsfFRp;
        public boolean zPJpxWz;
        public final Intent eszJ2B0a = new Intent("android.intent.action.VIEW");
        public final vtiwnr1.AAnYcst.MY3jR aXYSYCVY = new vtiwnr1.AAnYcst.MY3jR();
        public int oZ7qYn = 0;
        public boolean rjljd6i = true;

        public C2304N1vNRFSd() {
        }

        public final void aXYSYCVY() {
            if (this.zDWsfFRp == null) {
                this.zDWsfFRp = MY3jR.eszJ2B0a();
            }
            LNd998w.eszJ2B0a(this.zDWsfFRp, N1vNRFSd.aXYSYCVY(this.eszJ2B0a));
        }

        public C2304N1vNRFSd dUI84(Context context, int i10, int i11) {
            this.eszJ2B0a.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", ypmo8tp.N1vNRFSd.eszJ2B0a(context, i10, i11).eLbhX59K());
            return this;
        }

        public C2304N1vNRFSd eLbhX59K(int i10) {
            if (i10 < 0 || i10 > 2) {
                throw new IllegalArgumentException("Invalid value for the colorScheme argument");
            }
            this.eszJ2B0a.putExtra("androidx.browser.customtabs.extra.COLOR_SCHEME", i10);
            return this;
        }

        public N1vNRFSd eszJ2B0a() {
            if (!this.eszJ2B0a.hasExtra("android.support.customtabs.extra.SESSION")) {
                zPJpxWz(null, null);
            }
            ArrayList<? extends Parcelable> arrayList = this.eLbhX59K;
            if (arrayList != null) {
                this.eszJ2B0a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<? extends Parcelable> arrayList2 = this.ivfTYNl;
            if (arrayList2 != null) {
                this.eszJ2B0a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.eszJ2B0a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.rjljd6i);
            this.eszJ2B0a.putExtras(this.aXYSYCVY.eszJ2B0a().aXYSYCVY());
            Bundle bundle = this.dUI84;
            if (bundle != null) {
                this.eszJ2B0a.putExtras(bundle);
            }
            if (this.osx7Pl0E != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.osx7Pl0E);
                this.eszJ2B0a.putExtras(bundle2);
            }
            this.eszJ2B0a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.oZ7qYn);
            ArrayList arrayList3 = this.qLLw0g;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                this.eszJ2B0a.putParcelableArrayListExtra("androidx.browser.customtabs.extra.CUSTOM_CONTENT_ACTIONS", this.qLLw0g);
            }
            int i10 = Build.VERSION.SDK_INT;
            ivfTYNl();
            if (i10 >= 34) {
                qLLw0g();
            }
            if (i10 >= 36) {
                aXYSYCVY();
            }
            ActivityOptions activityOptions = this.zDWsfFRp;
            return new N1vNRFSd(this.eszJ2B0a, activityOptions != null ? activityOptions.toBundle() : null);
        }

        public final void ivfTYNl() {
            String strEszJ2B0a = AAnYcst.eszJ2B0a();
            if (TextUtils.isEmpty(strEszJ2B0a)) {
                return;
            }
            Bundle bundleExtra = this.eszJ2B0a.hasExtra("com.android.browser.headers") ? this.eszJ2B0a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey("Accept-Language")) {
                return;
            }
            bundleExtra.putString("Accept-Language", strEszJ2B0a);
            this.eszJ2B0a.putExtra("com.android.browser.headers", bundleExtra);
        }

        public C2304N1vNRFSd oZ7qYn(boolean z10) {
            this.eszJ2B0a.putExtra("android.support.customtabs.extra.SEND_TO_EXTERNAL_HANDLER", z10);
            return this;
        }

        public C2304N1vNRFSd osx7Pl0E(vtiwnr1.AAnYcst aAnYcst) {
            this.dUI84 = aAnYcst.aXYSYCVY();
            return this;
        }

        public C2304N1vNRFSd q1ORKN(boolean z10) {
            this.eszJ2B0a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z10 ? 1 : 0);
            return this;
        }

        public final void qLLw0g() {
            if (this.zDWsfFRp == null) {
                this.zDWsfFRp = MY3jR.eszJ2B0a();
            }
            RFQ3AA8.eszJ2B0a(this.zDWsfFRp, this.zPJpxWz);
        }

        public C2304N1vNRFSd rjljd6i(Lx1jI lx1jI) {
            this.eszJ2B0a.setPackage(lx1jI.zDWsfFRp().getPackageName());
            zPJpxWz(lx1jI.eLbhX59K(), lx1jI.ivfTYNl());
            return this;
        }

        public C2304N1vNRFSd uTIfLNK0(Context context, int i10, int i11) {
            this.zDWsfFRp = ActivityOptions.makeCustomAnimation(context, i10, i11);
            return this;
        }

        public C2304N1vNRFSd uYRSwDm(int i10) {
            this.aXYSYCVY.zDWsfFRp(i10);
            return this;
        }

        public C2304N1vNRFSd yxejkub(boolean z10) {
            this.eszJ2B0a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", z10);
            return this;
        }

        public C2304N1vNRFSd zDWsfFRp(int i10, vtiwnr1.AAnYcst aAnYcst) {
            if (i10 < 0 || i10 > 2 || i10 == 0) {
                throw new IllegalArgumentException("Invalid colorScheme: " + i10);
            }
            if (this.osx7Pl0E == null) {
                this.osx7Pl0E = new SparseArray();
            }
            this.osx7Pl0E.put(i10, aAnYcst.aXYSYCVY());
            return this;
        }

        public final void zPJpxWz(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.eszJ2B0a.putExtras(bundle);
        }

        public C2304N1vNRFSd(Lx1jI lx1jI) {
            if (lx1jI != null) {
                rjljd6i(lx1jI);
            }
        }
    }
}
