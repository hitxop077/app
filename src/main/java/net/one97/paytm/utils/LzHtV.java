package net.one97.paytm.utils;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LzHtV {
    public static LzHtV aXYSYCVY;
    public WeakReference eszJ2B0a;

    public static LzHtV eLbhX59K() {
        if (aXYSYCVY == null) {
            aXYSYCVY = new LzHtV();
        }
        return aXYSYCVY;
    }

    public void aXYSYCVY() {
        WeakReference weakReference = this.eszJ2B0a;
        if (weakReference != null && !((Activity) weakReference.get()).getClass().getName().equals("net.one97.paytm.landingpage.activity.AJRMainActivity")) {
            ((Activity) this.eszJ2B0a.get()).finish();
        }
        eszJ2B0a();
    }

    public void eszJ2B0a() {
        this.eszJ2B0a = null;
    }

    public void ivfTYNl(Activity activity) {
        this.eszJ2B0a = new WeakReference(activity);
    }

    public Activity zDWsfFRp() {
        WeakReference weakReference = this.eszJ2B0a;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }
}
