package retrofit2;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AXWzg4r {
    public final Object aXYSYCVY;
    public final Method eLbhX59K;
    public final Class eszJ2B0a;
    public final List zDWsfFRp;

    public AXWzg4r(Class cls, Object obj, Method method, List list) {
        this.eszJ2B0a = cls;
        this.aXYSYCVY = obj;
        this.eLbhX59K = method;
        this.zDWsfFRp = Collections.unmodifiableList(list);
    }

    public Class aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public Method eszJ2B0a() {
        return this.eLbhX59K;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.eszJ2B0a.getName(), this.eLbhX59K.getName(), this.zDWsfFRp);
    }
}
