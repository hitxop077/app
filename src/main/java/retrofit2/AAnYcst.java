package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Unit;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst extends GU39Hcg.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements GU39Hcg {
        public static final LNd998w eszJ2B0a = new LNd998w();

        @Override // retrofit2.GU39Hcg
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public String eszJ2B0a(Object obj) {
            return obj.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements GU39Hcg {
        public static final MY3jR eszJ2B0a = new MY3jR();

        @Override // retrofit2.GU39Hcg
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public ResponseBody eszJ2B0a(ResponseBody responseBody) {
            try {
                return I1KGSb0S.eszJ2B0a(responseBody);
            } finally {
                responseBody.close();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements GU39Hcg {
        public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

        @Override // retrofit2.GU39Hcg
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Unit eszJ2B0a(ResponseBody responseBody) {
            responseBody.close();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements GU39Hcg {
        public static final XbU7b eszJ2B0a = new XbU7b();

        @Override // retrofit2.GU39Hcg
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Void eszJ2B0a(ResponseBody responseBody) {
            responseBody.close();
            return null;
        }
    }

    @Override // retrofit2.GU39Hcg.MY3jR
    public GU39Hcg eLbhX59K(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, EY5bX eY5bX) {
        if (RequestBody.class.isAssignableFrom(I1KGSb0S.oZ7qYn(type))) {
            return C2219AAnYcst.eszJ2B0a;
        }
        return null;
    }

    @Override // retrofit2.GU39Hcg.MY3jR
    public GU39Hcg zDWsfFRp(Type type, Annotation[] annotationArr, EY5bX eY5bX) {
        if (type == ResponseBody.class) {
            return I1KGSb0S.q1ORKN(annotationArr, uu.XR9Xco.class) ? RFQ3AA8.eszJ2B0a : MY3jR.eszJ2B0a;
        }
        if (type == Void.class) {
            return XbU7b.eszJ2B0a;
        }
        if (I1KGSb0S.uTIfLNK0(type)) {
            return N1vNRFSd.eszJ2B0a;
        }
        return null;
    }

    /* JADX INFO: renamed from: retrofit2.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2219AAnYcst implements GU39Hcg {
        public static final C2219AAnYcst eszJ2B0a = new C2219AAnYcst();

        @Override // retrofit2.GU39Hcg
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public RequestBody eszJ2B0a(RequestBody requestBody) {
            return requestBody;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements GU39Hcg {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        @Override // retrofit2.GU39Hcg
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public ResponseBody eszJ2B0a(ResponseBody responseBody) {
            return responseBody;
        }
    }
}
