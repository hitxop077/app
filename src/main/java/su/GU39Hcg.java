package su;

import Qa.Bv3FS;
import Qa.Gyx10a;
import Qa.HicDZW;
import Qa.NUIvmoc;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import retrofit2.EY5bX;
import retrofit2.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class GU39Hcg extends retrofit2.N1vNRFSd.MY3jR {
    public final boolean aXYSYCVY;
    public final Gyx10a eszJ2B0a;

    public GU39Hcg(Gyx10a gyx10a, boolean z10) {
        this.eszJ2B0a = gyx10a;
        this.aXYSYCVY = z10;
    }

    public static GU39Hcg zDWsfFRp() {
        return new GU39Hcg(null, true);
    }

    @Override // retrofit2.N1vNRFSd.MY3jR
    public retrofit2.N1vNRFSd eszJ2B0a(Type type, Annotation[] annotationArr, EY5bX eY5bX) {
        Type typeAXYSYCVY;
        boolean z10;
        boolean z11;
        String str;
        Class clsELbhX59K = retrofit2.N1vNRFSd.MY3jR.eLbhX59K(type);
        if (clsELbhX59K == Qa.AAnYcst.class) {
            return new W7Cnq5(Void.class, this.eszJ2B0a, this.aXYSYCVY, false, true, false, false, false, true);
        }
        boolean z12 = clsELbhX59K == Qa.N1vNRFSd.class;
        boolean z13 = clsELbhX59K == NUIvmoc.class;
        boolean z14 = clsELbhX59K == HicDZW.class;
        if (clsELbhX59K != Bv3FS.class && !z12 && !z13 && !z14) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            if (z12) {
                str = "Flowable";
            } else if (z13) {
                str = "Single";
            } else {
                str = z14 ? "Maybe" : "Observable";
            }
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type typeAXYSYCVY2 = retrofit2.N1vNRFSd.MY3jR.aXYSYCVY(0, (ParameterizedType) type);
        Class clsELbhX59K2 = retrofit2.N1vNRFSd.MY3jR.eLbhX59K(typeAXYSYCVY2);
        if (clsELbhX59K2 == ZKBAd.class) {
            if (!(typeAXYSYCVY2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
            typeAXYSYCVY = retrofit2.N1vNRFSd.MY3jR.aXYSYCVY(0, (ParameterizedType) typeAXYSYCVY2);
            z11 = false;
            z10 = false;
        } else if (clsELbhX59K2 != N1vNRFSd.class) {
            typeAXYSYCVY = typeAXYSYCVY2;
            z10 = true;
            z11 = false;
        } else {
            if (!(typeAXYSYCVY2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
            }
            typeAXYSYCVY = retrofit2.N1vNRFSd.MY3jR.aXYSYCVY(0, (ParameterizedType) typeAXYSYCVY2);
            z11 = true;
            z10 = false;
        }
        return new W7Cnq5(typeAXYSYCVY, this.eszJ2B0a, this.aXYSYCVY, z11, z10, z12, z13, z14, false);
    }
}
