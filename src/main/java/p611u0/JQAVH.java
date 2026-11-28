package p611u0;

import com.google.gsonhtcfix.LNd998w;
import com.google.gsonhtcfix.U080F;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import p670w0.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH extends U080F {
    public final U080F aXYSYCVY;
    public final Type eLbhX59K;
    public final LNd998w eszJ2B0a;

    public JQAVH(LNd998w lNd998w, U080F u080f, Type type) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = u080f;
        this.eLbhX59K = type;
    }

    @Override // com.google.gsonhtcfix.U080F
    public void aXYSYCVY(MY3jR mY3jR, Object obj) {
        U080F u080fOsx7Pl0E = this.aXYSYCVY;
        Type typeELbhX59K = eLbhX59K(this.eLbhX59K, obj);
        if (typeELbhX59K != this.eLbhX59K) {
            u080fOsx7Pl0E = this.eszJ2B0a.osx7Pl0E(p641v0.MY3jR.aXYSYCVY(typeELbhX59K));
            if (u080fOsx7Pl0E instanceof W7Cnq5.AAnYcst) {
                U080F u080f = this.aXYSYCVY;
                if (!(u080f instanceof W7Cnq5.AAnYcst)) {
                    u080fOsx7Pl0E = u080f;
                }
            }
        }
        u080fOsx7Pl0E.aXYSYCVY(mY3jR, obj);
    }

    public final Type eLbhX59K(Type type, Object obj) {
        if (obj != null) {
            return (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type;
        }
        return type;
    }
}
