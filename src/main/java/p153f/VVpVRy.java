package p153f;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy {
    public static final VVpVRy dUI84;
    public static final List ivfTYNl;
    public static final VVpVRy oZ7qYn;
    public static final VVpVRy osx7Pl0E;
    public static final VVpVRy q1ORKN;
    public static final VVpVRy qLLw0g;
    public static final VVpVRy rjljd6i;
    public static final Logger zDWsfFRp = Logger.getLogger(VVpVRy.class.getName());
    public static final VVpVRy zPJpxWz;
    public List aXYSYCVY = ivfTYNl;
    public boolean eLbhX59K = true;
    public SFMiYa eszJ2B0a;

    static {
        if (Jg4Z0Io9.aXYSYCVY()) {
            ivfTYNl = aXYSYCVY("GmsCore_OpenSSL", "AndroidOpenSSL");
        } else {
            ivfTYNl = new ArrayList();
        }
        osx7Pl0E = new VVpVRy(new SFMiYa.MY3jR());
        dUI84 = new VVpVRy(new SFMiYa.N1vNRFSd());
        oZ7qYn = new VVpVRy(new SFMiYa.W7Cnq5());
        rjljd6i = new VVpVRy(new SFMiYa.XbU7b());
        zPJpxWz = new VVpVRy(new SFMiYa.AAnYcst());
        qLLw0g = new VVpVRy(new SFMiYa.LNd998w());
        q1ORKN = new VVpVRy(new SFMiYa.RFQ3AA8());
    }

    public VVpVRy(SFMiYa sFMiYa) {
        this.eszJ2B0a = sFMiYa;
    }

    public static List aXYSYCVY(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            } else {
                zDWsfFRp.info(String.format("Provider %s not available", str));
            }
        }
        return arrayList;
    }

    public Object eszJ2B0a(String str) throws GeneralSecurityException {
        Iterator it2 = this.aXYSYCVY.iterator();
        Exception exc = null;
        while (it2.hasNext()) {
            try {
                return this.eszJ2B0a.eszJ2B0a(str, (Provider) it2.next());
            } catch (Exception e10) {
                if (exc == null) {
                    exc = e10;
                }
            }
        }
        if (this.eLbhX59K) {
            return this.eszJ2B0a.eszJ2B0a(str, null);
        }
        throw new GeneralSecurityException("No good Provider found.", exc);
    }
}
