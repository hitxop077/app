package tu;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import retrofit2.EY5bX;
import retrofit2.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR extends GU39Hcg.MY3jR {
    public final Gson eszJ2B0a;

    public MY3jR(Gson gson) {
        this.eszJ2B0a = gson;
    }

    public static MY3jR dUI84(Gson gson) {
        if (gson != null) {
            return new MY3jR(gson);
        }
        throw new NullPointerException("gson == null");
    }

    public static MY3jR osx7Pl0E() {
        return dUI84(new Gson());
    }

    @Override // retrofit2.GU39Hcg.MY3jR
    public GU39Hcg eLbhX59K(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, EY5bX eY5bX) {
        return new AAnYcst(this.eszJ2B0a, this.eszJ2B0a.getAdapter(TypeToken.get(type)));
    }

    @Override // retrofit2.GU39Hcg.MY3jR
    public GU39Hcg zDWsfFRp(Type type, Annotation[] annotationArr, EY5bX eY5bX) {
        return new RFQ3AA8(this.eszJ2B0a, this.eszJ2B0a.getAdapter(TypeToken.get(type)));
    }
}
