package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class XR9Xco extends GU39Hcg.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements GU39Hcg {
        public final GU39Hcg eszJ2B0a;

        public MY3jR(GU39Hcg gU39Hcg) {
            this.eszJ2B0a = gU39Hcg;
        }

        @Override // retrofit2.GU39Hcg
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Optional eszJ2B0a(ResponseBody responseBody) {
            return Optional.ofNullable(this.eszJ2B0a.eszJ2B0a(responseBody));
        }
    }

    @Override // retrofit2.GU39Hcg.MY3jR
    public GU39Hcg zDWsfFRp(Type type, Annotation[] annotationArr, EY5bX eY5bX) {
        if (GU39Hcg.MY3jR.aXYSYCVY(type) != Optional.class) {
            return null;
        }
        return new MY3jR(eY5bX.oZ7qYn(GU39Hcg.MY3jR.eszJ2B0a(0, (ParameterizedType) type), annotationArr));
    }
}
