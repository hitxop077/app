package b9h6jsx2;

import com.google.crypto.tink.shaded.protobuf.QLaNltKD;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;
import p122e.AliKj1I;
import p122e.IMpOqqn;
import p122e.LksRT6;
import p122e.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NUIvmoc {
    public static final Logger eszJ2B0a = Logger.getLogger(NUIvmoc.class.getName());
    public static final ConcurrentMap aXYSYCVY = new ConcurrentHashMap();
    public static final ConcurrentMap eLbhX59K = new ConcurrentHashMap();
    public static final ConcurrentMap zDWsfFRp = new ConcurrentHashMap();
    public static final ConcurrentMap ivfTYNl = new ConcurrentHashMap();
    public static final ConcurrentMap osx7Pl0E = new ConcurrentHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements RFQ3AA8 {
        public final /* synthetic */ GU39Hcg eszJ2B0a;

        public AAnYcst(GU39Hcg gU39Hcg) {
            this.eszJ2B0a = gU39Hcg;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        N1vNRFSd aXYSYCVY(Class cls);

        Set eLbhX59K();

        Class eszJ2B0a();

        N1vNRFSd zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements LNd998w {
        public final /* synthetic */ GU39Hcg eszJ2B0a;

        public MY3jR(GU39Hcg gU39Hcg) {
            this.eszJ2B0a = gU39Hcg;
        }

        @Override // b9h6jsx2.NUIvmoc.LNd998w
        public N1vNRFSd aXYSYCVY(Class cls) throws GeneralSecurityException {
            try {
                return new XbU7b(this.eszJ2B0a, cls);
            } catch (IllegalArgumentException e10) {
                throw new GeneralSecurityException("Primitive type not supported", e10);
            }
        }

        @Override // b9h6jsx2.NUIvmoc.LNd998w
        public Set eLbhX59K() {
            return this.eszJ2B0a.oZ7qYn();
        }

        @Override // b9h6jsx2.NUIvmoc.LNd998w
        public Class eszJ2B0a() {
            return this.eszJ2B0a.getClass();
        }

        @Override // b9h6jsx2.NUIvmoc.LNd998w
        public N1vNRFSd zDWsfFRp() {
            GU39Hcg gU39Hcg = this.eszJ2B0a;
            return new XbU7b(gU39Hcg, gU39Hcg.eszJ2B0a());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
    }

    public static LNd998w aXYSYCVY(GU39Hcg gU39Hcg) {
        return new MY3jR(gU39Hcg);
    }

    public static N1vNRFSd dUI84(String str, Class cls) throws GeneralSecurityException {
        LNd998w lNd998wOsx7Pl0E = osx7Pl0E(str);
        if (cls == null) {
            return lNd998wOsx7Pl0E.zDWsfFRp();
        }
        if (lNd998wOsx7Pl0E.eLbhX59K().contains(cls)) {
            return lNd998wOsx7Pl0E.aXYSYCVY(cls);
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + lNd998wOsx7Pl0E.eszJ2B0a() + ", supported primitives: " + rtsRj(lNd998wOsx7Pl0E.eLbhX59K()));
    }

    public static RFQ3AA8 eLbhX59K(GU39Hcg gU39Hcg) {
        return new AAnYcst(gU39Hcg);
    }

    public static Object eszJ2B0a(Object obj) {
        obj.getClass();
        return obj;
    }

    public static Class ivfTYNl(Class cls) {
        Gyx10a gyx10a = (Gyx10a) osx7Pl0E.get(cls);
        if (gyx10a == null) {
            return null;
        }
        return gyx10a.aXYSYCVY();
    }

    public static synchronized void jAM6dcNA(Gyx10a gyx10a) {
        try {
            if (gyx10a == null) {
                throw new IllegalArgumentException("wrapper must be non-null");
            }
            Class clsELbhX59K = gyx10a.eLbhX59K();
            ConcurrentMap concurrentMap = osx7Pl0E;
            if (concurrentMap.containsKey(clsELbhX59K)) {
                Gyx10a gyx10a2 = (Gyx10a) concurrentMap.get(clsELbhX59K);
                if (!gyx10a.getClass().equals(gyx10a2.getClass())) {
                    eszJ2B0a.warning("Attempted overwrite of a registered SetWrapper for type " + clsELbhX59K);
                    throw new GeneralSecurityException(String.format("SetWrapper for primitive (%s) is already registered to be %s, cannot be re-registered with %s", clsELbhX59K.getName(), gyx10a2.getClass().getName(), gyx10a.getClass().getName()));
                }
            }
            concurrentMap.put(clsELbhX59K, gyx10a);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized LksRT6 mTWLV(IMpOqqn iMpOqqn) {
        N1vNRFSd n1vNRFSdUYRSwDm;
        n1vNRFSdUYRSwDm = uYRSwDm(iMpOqqn.sVizei());
        if (!((Boolean) zDWsfFRp.get(iMpOqqn.sVizei())).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + iMpOqqn.sVizei());
        }
        return n1vNRFSdUYRSwDm.aXYSYCVY(iMpOqqn.m7KrVcu());
    }

    public static Object oZ7qYn(String str, com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW, Class cls) {
        return zPJpxWz(str, hicDZW, (Class) eszJ2B0a(cls));
    }

    public static synchronized LNd998w osx7Pl0E(String str) {
        ConcurrentMap concurrentMap;
        concurrentMap = aXYSYCVY;
        if (!concurrentMap.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (LNd998w) concurrentMap.get(str);
    }

    public static Object oyaOvpOs(VI3TfJlk vI3TfJlk, Class cls) throws GeneralSecurityException {
        Gyx10a gyx10a = (Gyx10a) osx7Pl0E.get(cls);
        if (gyx10a == null) {
            throw new GeneralSecurityException("No wrapper found for " + vI3TfJlk.zDWsfFRp().getName());
        }
        if (gyx10a.aXYSYCVY().equals(vI3TfJlk.zDWsfFRp())) {
            return gyx10a.eszJ2B0a(vI3TfJlk);
        }
        throw new GeneralSecurityException("Wrong input primitive class, expected " + gyx10a.aXYSYCVY() + ", got " + vI3TfJlk.zDWsfFRp());
    }

    public static VI3TfJlk q1ORKN(HicDZW hicDZW, Class cls) {
        return qLLw0g(hicDZW, null, cls);
    }

    public static VI3TfJlk qLLw0g(HicDZW hicDZW, N1vNRFSd n1vNRFSd, Class cls) {
        return uTIfLNK0(hicDZW, n1vNRFSd, (Class) eszJ2B0a(cls));
    }

    public static synchronized void rJCQt16(GU39Hcg gU39Hcg, boolean z10) {
        try {
            if (gU39Hcg == null) {
                throw new IllegalArgumentException("key manager must be non-null.");
            }
            String strELbhX59K = gU39Hcg.eLbhX59K();
            zDWsfFRp(strELbhX59K, gU39Hcg.getClass(), z10);
            ConcurrentMap concurrentMap = aXYSYCVY;
            if (!concurrentMap.containsKey(strELbhX59K)) {
                concurrentMap.put(strELbhX59K, aXYSYCVY(gU39Hcg));
                eLbhX59K.put(strELbhX59K, eLbhX59K(gU39Hcg));
            }
            zDWsfFRp.put(strELbhX59K, Boolean.valueOf(z10));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static Object rjljd6i(String str, byte[] bArr, Class cls) {
        return oZ7qYn(str, com.google.crypto.tink.shaded.protobuf.HicDZW.copyFrom(bArr), cls);
    }

    public static String rtsRj(Set set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = set.iterator();
        boolean z10 = true;
        while (it2.hasNext()) {
            Class cls = (Class) it2.next();
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(cls.getCanonicalName());
            z10 = false;
        }
        return sb2.toString();
    }

    public static VI3TfJlk uTIfLNK0(HicDZW hicDZW, N1vNRFSd n1vNRFSd, Class cls) throws GeneralSecurityException {
        O5Z56VT6.zDWsfFRp(hicDZW.osx7Pl0E());
        VI3TfJlk vI3TfJlkOsx7Pl0E = VI3TfJlk.osx7Pl0E(cls);
        for (AliKj1I.RFQ3AA8 rfq3aa8 : hicDZW.osx7Pl0E().m7KrVcu()) {
            if (rfq3aa8.rrOpSI() == RkdvoZ.ENABLED) {
                VI3TfJlk.AAnYcst aAnYcstEszJ2B0a = vI3TfJlkOsx7Pl0E.eszJ2B0a((n1vNRFSd == null || !n1vNRFSd.eszJ2B0a(rfq3aa8.fIz14cTt().sVizei())) ? zPJpxWz(rfq3aa8.fIz14cTt().sVizei(), rfq3aa8.fIz14cTt().m7KrVcu(), cls) : n1vNRFSd.eLbhX59K(rfq3aa8.fIz14cTt().m7KrVcu()), rfq3aa8);
                if (rfq3aa8.sVizei() == hicDZW.osx7Pl0E().rrOpSI()) {
                    vI3TfJlkOsx7Pl0E.dUI84(aAnYcstEszJ2B0a);
                }
            }
        }
        return vI3TfJlkOsx7Pl0E;
    }

    public static N1vNRFSd uYRSwDm(String str) {
        return osx7Pl0E(str).zDWsfFRp();
    }

    public static synchronized QLaNltKD yxejkub(IMpOqqn iMpOqqn) {
        N1vNRFSd n1vNRFSdUYRSwDm;
        n1vNRFSdUYRSwDm = uYRSwDm(iMpOqqn.sVizei());
        if (!((Boolean) zDWsfFRp.get(iMpOqqn.sVizei())).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + iMpOqqn.sVizei());
        }
        return n1vNRFSdUYRSwDm.zDWsfFRp(iMpOqqn.m7KrVcu());
    }

    public static synchronized void zDWsfFRp(String str, Class cls, boolean z10) {
        ConcurrentMap concurrentMap = aXYSYCVY;
        if (concurrentMap.containsKey(str)) {
            LNd998w lNd998w = (LNd998w) concurrentMap.get(str);
            if (!lNd998w.eszJ2B0a().equals(cls)) {
                eszJ2B0a.warning("Attempted overwrite of a registered key manager for key type " + str);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", str, lNd998w.eszJ2B0a().getName(), cls.getName()));
            }
            if (z10 && !((Boolean) zDWsfFRp.get(str)).booleanValue()) {
                throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
            }
        }
    }

    public static Object zPJpxWz(String str, com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW, Class cls) {
        return dUI84(str, cls).eLbhX59K(hicDZW);
    }
}
