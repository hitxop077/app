package com.google.firebase.messaging;

import android.os.Bundle;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public static final long eszJ2B0a = TimeUnit.MINUTES.toMillis(3);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR {
        public static androidx.collection.MY3jR eszJ2B0a(Bundle bundle) {
            androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR();
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        mY3jR.put(str, str2);
                    }
                }
            }
            return mY3jR;
        }
    }
}
