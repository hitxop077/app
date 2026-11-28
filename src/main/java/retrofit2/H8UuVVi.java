package retrofit2;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class H8UuVVi {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends H8UuVVi {
        public AAnYcst() {
        }

        @Override // retrofit2.H8UuVVi
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Object obj) {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i10 = 0; i10 < length; i10++) {
                H8UuVVi.this.eszJ2B0a(itX6BnZf, Array.get(obj, i10));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends H8UuVVi {
        public final retrofit2.GU39Hcg aXYSYCVY;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;

        public Bv3FS(String str, retrofit2.GU39Hcg gU39Hcg, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.eszJ2B0a = str;
            this.aXYSYCVY = gU39Hcg;
            this.eLbhX59K = z10;
        }

        @Override // retrofit2.H8UuVVi
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Object obj) {
            String str;
            if (obj == null || (str = (String) this.aXYSYCVY.eszJ2B0a(obj)) == null) {
                return;
            }
            itX6BnZf.dUI84(this.eszJ2B0a, str, this.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends H8UuVVi {
        public final int aXYSYCVY;
        public final Method eszJ2B0a;

        public GU39Hcg(Method method, int i10) {
            this.eszJ2B0a = method;
            this.aXYSYCVY = i10;
        }

        @Override // retrofit2.H8UuVVi
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Headers headers) {
            if (headers == null) {
                throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Headers parameter must not be null.", new Object[0]);
            }
            itX6BnZf.eLbhX59K(headers);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends H8UuVVi {
        public final Class eszJ2B0a;

        public Gyx10a(Class cls) {
            this.eszJ2B0a = cls;
        }

        @Override // retrofit2.H8UuVVi
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Object obj) {
            itX6BnZf.oZ7qYn(this.eszJ2B0a, obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends H8UuVVi {
        public final int aXYSYCVY;
        public final Headers eLbhX59K;
        public final Method eszJ2B0a;
        public final retrofit2.GU39Hcg zDWsfFRp;

        public HicDZW(Method method, int i10, Headers headers, retrofit2.GU39Hcg gU39Hcg) {
            this.eszJ2B0a = method;
            this.aXYSYCVY = i10;
            this.eLbhX59K = headers;
            this.zDWsfFRp = gU39Hcg;
        }

        @Override // retrofit2.H8UuVVi
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Object obj) {
            if (obj == null) {
                return;
            }
            try {
                itX6BnZf.zDWsfFRp(this.eLbhX59K, (RequestBody) this.zDWsfFRp.eszJ2B0a(obj));
            } catch (IOException e10) {
                throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Unable to convert " + obj + " to RequestBody", e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends H8UuVVi {
        public final int aXYSYCVY;
        public final retrofit2.GU39Hcg eLbhX59K;
        public final Method eszJ2B0a;
        public final String zDWsfFRp;

        public JQAVH(Method method, int i10, retrofit2.GU39Hcg gU39Hcg, String str) {
            this.eszJ2B0a = method;
            this.aXYSYCVY = i10;
            this.eLbhX59K = gU39Hcg;
            this.zDWsfFRp = str;
        }

        @Override // retrofit2.H8UuVVi
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Map map) {
            if (map == null) {
                throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Part map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Part map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Part map contained null value for key '" + str + "'.", new Object[0]);
                }
                itX6BnZf.zDWsfFRp(Headers.of("Content-Disposition", "form-data; name=\"" + str + "\"", "Content-Transfer-Encoding", this.zDWsfFRp), (RequestBody) this.eLbhX59K.eszJ2B0a(value));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends H8UuVVi {
        public final retrofit2.GU39Hcg aXYSYCVY;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;

        public LNd998w(String str, retrofit2.GU39Hcg gU39Hcg, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.eszJ2B0a = str;
            this.aXYSYCVY = gU39Hcg;
            this.eLbhX59K = z10;
        }

        @Override // retrofit2.H8UuVVi
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Object obj) {
            String str;
            if (obj == null || (str = (String) this.aXYSYCVY.eszJ2B0a(obj)) == null) {
                return;
            }
            itX6BnZf.eszJ2B0a(this.eszJ2B0a, str, this.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends H8UuVVi {
        public final int aXYSYCVY;
        public final String eLbhX59K;
        public final Method eszJ2B0a;
        public final boolean ivfTYNl;
        public final retrofit2.GU39Hcg zDWsfFRp;

        public Lx1jI(Method method, int i10, String str, retrofit2.GU39Hcg gU39Hcg, boolean z10) {
            this.eszJ2B0a = method;
            this.aXYSYCVY = i10;
            Objects.requireNonNull(str, "name == null");
            this.eLbhX59K = str;
            this.zDWsfFRp = gU39Hcg;
            this.ivfTYNl = z10;
        }

        @Override // retrofit2.H8UuVVi
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Object obj) {
            if (obj != null) {
                itX6BnZf.osx7Pl0E(this.eLbhX59K, (String) this.zDWsfFRp.eszJ2B0a(obj), this.ivfTYNl);
                return;
            }
            throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Path parameter \"" + this.eLbhX59K + "\" value must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends H8UuVVi {
        public MY3jR() {
        }

        @Override // retrofit2.H8UuVVi
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Iterable iterable) {
            if (iterable == null) {
                return;
            }
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                H8UuVVi.this.eszJ2B0a(itX6BnZf, it2.next());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends H8UuVVi {
        public final int aXYSYCVY;
        public final retrofit2.GU39Hcg eLbhX59K;
        public final Method eszJ2B0a;
        public final boolean zDWsfFRp;

        public N1vNRFSd(Method method, int i10, retrofit2.GU39Hcg gU39Hcg, boolean z10) {
            this.eszJ2B0a = method;
            this.aXYSYCVY = i10;
            this.eLbhX59K = gU39Hcg;
            this.zDWsfFRp = z10;
        }

        @Override // retrofit2.H8UuVVi
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Map map) {
            if (map == null) {
                throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Field map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Field map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Field map contained null value for key '" + str + "'.", new Object[0]);
                }
                String str2 = (String) this.eLbhX59K.eszJ2B0a(value);
                if (str2 == null) {
                    throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Field map value '" + value + "' converted to null by " + this.eLbhX59K.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                }
                itX6BnZf.eszJ2B0a(str, str2, this.zDWsfFRp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends H8UuVVi {
        public final int aXYSYCVY;
        public final retrofit2.GU39Hcg eLbhX59K;
        public final Method eszJ2B0a;

        public RFQ3AA8(Method method, int i10, retrofit2.GU39Hcg gU39Hcg) {
            this.eszJ2B0a = method;
            this.aXYSYCVY = i10;
            this.eLbhX59K = gU39Hcg;
        }

        @Override // retrofit2.H8UuVVi
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Object obj) {
            if (obj == null) {
                throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                itX6BnZf.q1ORKN((RequestBody) this.eLbhX59K.eszJ2B0a(obj));
            } catch (IOException e10) {
                throw I1KGSb0S.rJCQt16(this.eszJ2B0a, e10, this.aXYSYCVY, "Unable to convert " + obj + " to RequestBody", new Object[0]);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends H8UuVVi {
        public final boolean aXYSYCVY;
        public final retrofit2.GU39Hcg eszJ2B0a;

        public SFMiYa(retrofit2.GU39Hcg gU39Hcg, boolean z10) {
            this.eszJ2B0a = gU39Hcg;
            this.aXYSYCVY = z10;
        }

        @Override // retrofit2.H8UuVVi
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Object obj) {
            if (obj == null) {
                return;
            }
            itX6BnZf.dUI84((String) this.eszJ2B0a.eszJ2B0a(obj), null, this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends H8UuVVi {
        public static final U080F eszJ2B0a = new U080F();

        @Override // retrofit2.H8UuVVi
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(ItX6BnZf itX6BnZf, MultipartBody.Part part) {
            if (part != null) {
                itX6BnZf.ivfTYNl(part);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends H8UuVVi {
        public final int aXYSYCVY;
        public final Method eszJ2B0a;

        public VI3TfJlk(Method method, int i10) {
            this.eszJ2B0a = method;
            this.aXYSYCVY = i10;
        }

        @Override // retrofit2.H8UuVVi
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Object obj) {
            if (obj == null) {
                throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "@Url parameter is null.", new Object[0]);
            }
            itX6BnZf.uTIfLNK0(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends H8UuVVi {
        public final int aXYSYCVY;
        public final retrofit2.GU39Hcg eLbhX59K;
        public final Method eszJ2B0a;
        public final boolean zDWsfFRp;

        public VVpVRy(Method method, int i10, retrofit2.GU39Hcg gU39Hcg, boolean z10) {
            this.eszJ2B0a = method;
            this.aXYSYCVY = i10;
            this.eLbhX59K = gU39Hcg;
            this.zDWsfFRp = z10;
        }

        @Override // retrofit2.H8UuVVi
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Map map) {
            if (map == null) {
                throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Query map was null", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Query map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Query map contained null value for key '" + str + "'.", new Object[0]);
                }
                String str2 = (String) this.eLbhX59K.eszJ2B0a(value);
                if (str2 == null) {
                    throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Query map value '" + value + "' converted to null by " + this.eLbhX59K.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                }
                itX6BnZf.dUI84(str, str2, this.zDWsfFRp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends H8UuVVi {
        public final int aXYSYCVY;
        public final retrofit2.GU39Hcg eLbhX59K;
        public final Method eszJ2B0a;
        public final boolean zDWsfFRp;

        public W7Cnq5(Method method, int i10, retrofit2.GU39Hcg gU39Hcg, boolean z10) {
            this.eszJ2B0a = method;
            this.aXYSYCVY = i10;
            this.eLbhX59K = gU39Hcg;
            this.zDWsfFRp = z10;
        }

        @Override // retrofit2.H8UuVVi
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Map map) {
            if (map == null) {
                throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Header map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Header map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw I1KGSb0S.mTWLV(this.eszJ2B0a, this.aXYSYCVY, "Header map contained null value for key '" + str + "'.", new Object[0]);
                }
                itX6BnZf.aXYSYCVY(str, (String) this.eLbhX59K.eszJ2B0a(value), this.zDWsfFRp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends H8UuVVi {
        public final retrofit2.GU39Hcg aXYSYCVY;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;

        public XbU7b(String str, retrofit2.GU39Hcg gU39Hcg, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.eszJ2B0a = str;
            this.aXYSYCVY = gU39Hcg;
            this.eLbhX59K = z10;
        }

        @Override // retrofit2.H8UuVVi
        public void eszJ2B0a(ItX6BnZf itX6BnZf, Object obj) {
            String str;
            if (obj == null || (str = (String) this.aXYSYCVY.eszJ2B0a(obj)) == null) {
                return;
            }
            itX6BnZf.aXYSYCVY(this.eszJ2B0a, str, this.eLbhX59K);
        }
    }

    public final H8UuVVi aXYSYCVY() {
        return new AAnYcst();
    }

    public final H8UuVVi eLbhX59K() {
        return new MY3jR();
    }

    public abstract void eszJ2B0a(ItX6BnZf itX6BnZf, Object obj);
}
