package L;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg {
    public final Map aXYSYCVY;
    public final I.N1vNRFSd eLbhX59K;
    public final Map eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements J.AAnYcst {
        public static final I.N1vNRFSd zDWsfFRp = new I.N1vNRFSd() { // from class: L.W7Cnq5
            @Override // I.AAnYcst
            public final void eszJ2B0a(Object obj, Object obj2) {
                GU39Hcg.MY3jR.aXYSYCVY(obj, (I.XbU7b) obj2);
            }
        };
        public final Map eszJ2B0a = new HashMap();
        public final Map aXYSYCVY = new HashMap();
        public I.N1vNRFSd eLbhX59K = zDWsfFRp;

        public static /* synthetic */ void aXYSYCVY(Object obj, I.XbU7b xbU7b) {
            throw new I.RFQ3AA8("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public GU39Hcg eLbhX59K() {
            return new GU39Hcg(new HashMap(this.eszJ2B0a), new HashMap(this.aXYSYCVY), this.eLbhX59K);
        }

        @Override // J.AAnYcst
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public MY3jR eszJ2B0a(Class cls, I.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.put(cls, n1vNRFSd);
            this.aXYSYCVY.remove(cls);
            return this;
        }

        public MY3jR zDWsfFRp(J.MY3jR mY3jR) {
            mY3jR.eszJ2B0a(this);
            return this;
        }
    }

    public GU39Hcg(Map map, Map map2, I.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = map;
        this.aXYSYCVY = map2;
        this.eLbhX59K = n1vNRFSd;
    }

    public static MY3jR eszJ2B0a() {
        return new MY3jR();
    }

    public void aXYSYCVY(Object obj, OutputStream outputStream) {
        new XbU7b(outputStream, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K).oyaOvpOs(obj);
    }

    public byte[] eLbhX59K(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            aXYSYCVY(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
