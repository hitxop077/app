package N5;

import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Gyx10a {
    public static O5.XbU7b aXYSYCVY;
    public static Boolean eLbhX59K;
    public static final LinkedHashSet eszJ2B0a = new LinkedHashSet();

    public static boolean aXYSYCVY() {
        List<String> extendedKeyUsage;
        boolean z10;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            keyStore.load(null, null);
            Enumeration<String> enumerationAliases = keyStore.aliases();
            Intrinsics.checkNotNullExpressionValue(enumerationAliases, "aliases(...)");
            ArrayList list = Collections.list(enumerationAliases);
            Intrinsics.checkNotNullExpressionValue(list, "list(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                String str = (String) obj;
                Intrinsics.checkNotNull(str);
                if (StringsKt.startsWith$default(str, PaytmDbTables$ContactLogColumns.USER, false, 2, (Object) null)) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                try {
                    Certificate certificate = keyStore.getCertificate((String) it2.next());
                    if (certificate != null && (certificate instanceof X509Certificate)) {
                        boolean z11 = ((X509Certificate) certificate).getBasicConstraints() >= 0;
                        boolean[] keyUsage = ((X509Certificate) certificate).getKeyUsage();
                        boolean z12 = keyUsage != null ? keyUsage[5] : false;
                        try {
                            extendedKeyUsage = ((X509Certificate) certificate).getExtendedKeyUsage();
                        } catch (Exception unused) {
                            extendedKeyUsage = null;
                        }
                        if (extendedKeyUsage == null || extendedKeyUsage.isEmpty()) {
                            z10 = false;
                        } else {
                            Iterator<T> it3 = extendedKeyUsage.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    String str2 = (String) it3.next();
                                    if (Intrinsics.areEqual(str2, "1.3.6.1.5.5.7.3.1") || Intrinsics.areEqual(str2, "1.3.6.1.5.5.7.3.2") || Intrinsics.areEqual(str2, "2.5.29.37")) {
                                        z10 = true;
                                    }
                                } else {
                                    z10 = false;
                                }
                            }
                        }
                        if (z11 && (z12 || z10)) {
                            p585t5.AAnYcst.nyeBEo(p585t5.AAnYcst.eszJ2B0a, "networkSecurity", "userCertificate", null, 4, null);
                            return true;
                        }
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        } catch (Exception e11) {
            e11.getMessage();
        }
        return false;
    }

    public static void eLbhX59K() {
        O5.XbU7b xbU7b;
        LinkedHashSet linkedHashSet = eszJ2B0a;
        if (linkedHashSet.size() <= 0) {
            return;
        }
        try {
            boolean zAXYSYCVY = aXYSYCVY();
            Boolean bool = eLbhX59K;
            if ((bool == null || !Intrinsics.areEqual(bool, Boolean.valueOf(zAXYSYCVY))) && (xbU7b = aXYSYCVY) != null) {
                xbU7b.eszJ2B0a(zAXYSYCVY);
            }
            eLbhX59K = Boolean.valueOf(zAXYSYCVY);
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                ((O5.XbU7b) it2.next()).eszJ2B0a(zAXYSYCVY);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void eszJ2B0a(O5.XbU7b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        aXYSYCVY = listener;
    }

    public static void ivfTYNl(O5.XbU7b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LinkedHashSet linkedHashSet = eszJ2B0a;
        linkedHashSet.remove(listener);
        if (linkedHashSet.size() > 0 || aXYSYCVY != null) {
            return;
        }
        eLbhX59K = null;
    }

    public static void zDWsfFRp(O5.XbU7b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        eszJ2B0a.add(listener);
    }
}
