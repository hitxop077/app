package p4g65ppv;

import android.content.Context;
import android.os.UserManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Gyx10a {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static boolean eszJ2B0a(Context context) {
            return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        }
    }

    public static boolean eszJ2B0a(Context context) {
        return MY3jR.eszJ2B0a(context);
    }
}
