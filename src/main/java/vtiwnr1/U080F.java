package vtiwnr1;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F {
    public final Uri aXYSYCVY;
    public final boolean eszJ2B0a;

    public U080F(boolean z10, Uri uri) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = uri;
    }

    public static U080F eszJ2B0a(Bundle bundle) {
        return new U080F(bundle.getBoolean("androidx.browser.customtabs.PrefetchOptions.KEY_REQUIRES_ANONYMOUS_IP_WHEN_CROSS_ORIGIN"), Build.VERSION.SDK_INT >= 33 ? (Uri) MY3jR.eszJ2B0a(bundle, "androidx.browser.customtabs.PrefetchOptions.KEY_SOURCE_ORIGIN", Uri.class) : (Uri) bundle.getParcelable("androidx.browser.customtabs.PrefetchOptions.KEY_SOURCE_ORIGIN"));
    }
}
