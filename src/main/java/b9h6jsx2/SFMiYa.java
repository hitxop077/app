package b9h6jsx2;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SFMiYa {
    public static final CopyOnWriteArrayList eszJ2B0a = new CopyOnWriteArrayList();

    public static VVpVRy eszJ2B0a(String str) throws GeneralSecurityException {
        for (VVpVRy vVpVRy : eszJ2B0a) {
            if (vVpVRy.eszJ2B0a(str)) {
                return vVpVRy;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: " + str);
    }
}
