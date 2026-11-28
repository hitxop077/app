package sxxw5s3z;

import android.os.Build;
import android.os.ext.SdkExtensions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: sxxw5s3z.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2252MY3jR {
        public static final C2252MY3jR eszJ2B0a = new C2252MY3jR();

        public final int eszJ2B0a() {
            return SdkExtensions.getExtensionVersion(1000000);
        }
    }

    public final int eszJ2B0a() {
        if (Build.VERSION.SDK_INT >= 30) {
            return C2252MY3jR.eszJ2B0a.eszJ2B0a();
        }
        return 0;
    }
}
