package p641v0;

import com.google.gsonhtcfix.internal.AAnYcst;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public final Type aXYSYCVY;
    public final int eLbhX59K;
    public final Class eszJ2B0a;

    public MY3jR(Type type) {
        Type typeZDWsfFRp = AAnYcst.zDWsfFRp((Type) com.google.gsonhtcfix.internal.MY3jR.aXYSYCVY(type));
        this.aXYSYCVY = typeZDWsfFRp;
        this.eszJ2B0a = AAnYcst.uTIfLNK0(typeZDWsfFRp);
        this.eLbhX59K = typeZDWsfFRp.hashCode();
    }

    public static MY3jR aXYSYCVY(Type type) {
        return new MY3jR(type);
    }

    public static MY3jR eszJ2B0a(Class cls) {
        return new MY3jR(cls);
    }

    public final Class eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof MY3jR) && AAnYcst.oZ7qYn(this.aXYSYCVY, ((MY3jR) obj).aXYSYCVY);
    }

    public final int hashCode() {
        return this.eLbhX59K;
    }

    public final String toString() {
        return AAnYcst.bsO5Vo(this.aXYSYCVY);
    }

    public final Type zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
