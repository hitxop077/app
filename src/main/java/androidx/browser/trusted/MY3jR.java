package androidx.browser.trusted;

import android.app.Notification;
import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final int aXYSYCVY;
        public final String eszJ2B0a;

        public AAnYcst(String str, int i10) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = i10;
        }

        public static AAnYcst eszJ2B0a(Bundle bundle) {
            MY3jR.eszJ2B0a(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
            MY3jR.eszJ2B0a(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
            return new AAnYcst(bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG"), bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID"));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public final int aXYSYCVY;
        public final Notification eLbhX59K;
        public final String eszJ2B0a;
        public final String zDWsfFRp;

        public LNd998w(String str, int i10, Notification notification, String str2) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = i10;
            this.eLbhX59K = notification;
            this.zDWsfFRp = str2;
        }

        public static LNd998w eszJ2B0a(Bundle bundle) {
            MY3jR.eszJ2B0a(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
            MY3jR.eszJ2B0a(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
            MY3jR.eszJ2B0a(bundle, "android.support.customtabs.trusted.NOTIFICATION");
            MY3jR.eszJ2B0a(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
            return new LNd998w(bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG"), bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID"), (Notification) bundle.getParcelable("android.support.customtabs.trusted.NOTIFICATION"), bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
        }
    }

    /* JADX INFO: renamed from: androidx.browser.trusted.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0295MY3jR {
        public final Parcelable[] eszJ2B0a;

        public C0295MY3jR(Parcelable[] parcelableArr) {
            this.eszJ2B0a = parcelableArr;
        }

        public Bundle eszJ2B0a() {
            Bundle bundle = new Bundle();
            bundle.putParcelableArray("android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS", this.eszJ2B0a);
            return bundle;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public final boolean eszJ2B0a;

        public N1vNRFSd(boolean z10) {
            this.eszJ2B0a = z10;
        }

        public Bundle eszJ2B0a() {
            Bundle bundle = new Bundle();
            bundle.putBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS", this.eszJ2B0a);
            return bundle;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public final String eszJ2B0a;

        public RFQ3AA8(String str) {
            this.eszJ2B0a = str;
        }

        public static RFQ3AA8 eszJ2B0a(Bundle bundle) {
            MY3jR.eszJ2B0a(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
            return new RFQ3AA8(bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
        }
    }

    public static void eszJ2B0a(Bundle bundle, String str) {
        if (bundle.containsKey(str)) {
            return;
        }
        throw new IllegalArgumentException("Bundle must contain " + str);
    }
}
