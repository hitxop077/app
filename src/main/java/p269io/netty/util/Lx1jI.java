package p269io.netty.util;

import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import p269io.netty.util.internal.U080F;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Lx1jI {
    public final ConcurrentMap eszJ2B0a = U080F.e13FQ6();
    public final AtomicInteger aXYSYCVY = new AtomicInteger(1);

    public final JQAVH aXYSYCVY(String str) {
        JQAVH jqavh = (JQAVH) this.eszJ2B0a.get(str);
        if (jqavh != null) {
            return jqavh;
        }
        JQAVH jqavhELbhX59K = eLbhX59K(ivfTYNl(), str);
        JQAVH jqavh2 = (JQAVH) this.eszJ2B0a.putIfAbsent(str, jqavhELbhX59K);
        return jqavh2 == null ? jqavhELbhX59K : jqavh2;
    }

    public JQAVH dUI84(String str) {
        return aXYSYCVY(VVpVRy.eszJ2B0a(str, "name"));
    }

    public abstract JQAVH eLbhX59K(int i10, String str);

    public final JQAVH eszJ2B0a(String str) {
        if (((JQAVH) this.eszJ2B0a.get(str)) == null) {
            JQAVH jqavhELbhX59K = eLbhX59K(ivfTYNl(), str);
            if (((JQAVH) this.eszJ2B0a.putIfAbsent(str, jqavhELbhX59K)) == null) {
                return jqavhELbhX59K;
            }
        }
        throw new IllegalArgumentException(String.format("'%s' is already in use", str));
    }

    public final int ivfTYNl() {
        return this.aXYSYCVY.getAndIncrement();
    }

    public JQAVH osx7Pl0E(Class cls, String str) {
        return dUI84(((Class) VVpVRy.eLbhX59K(cls, "firstNameComponent")).getName() + '#' + ((String) VVpVRy.eLbhX59K(str, "secondNameComponent")));
    }

    public JQAVH zDWsfFRp(String str) {
        return eszJ2B0a(VVpVRy.eszJ2B0a(str, "name"));
    }
}
