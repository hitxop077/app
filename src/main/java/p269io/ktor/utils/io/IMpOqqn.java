package p269io.ktor.utils.io;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IMpOqqn {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final List dUI84;
    public static final int eLbhX59K;
    public static final int ivfTYNl;
    public static final int osx7Pl0E;
    public static final int zDWsfFRp;
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return IMpOqqn.ivfTYNl;
        }

        public final int eLbhX59K() {
            return IMpOqqn.zDWsfFRp;
        }

        public final int eszJ2B0a() {
            return IMpOqqn.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    static {
        int iIvfTYNl = ivfTYNl(1);
        eLbhX59K = iIvfTYNl;
        int iIvfTYNl2 = ivfTYNl(2);
        zDWsfFRp = iIvfTYNl2;
        int iIvfTYNl3 = ivfTYNl(4);
        ivfTYNl = iIvfTYNl3;
        osx7Pl0E = ivfTYNl(7);
        dUI84 = CollectionsKt.listOf((Object[]) new IMpOqqn[]{zDWsfFRp(iIvfTYNl), zDWsfFRp(iIvfTYNl2), zDWsfFRp(iIvfTYNl3)});
    }

    public /* synthetic */ IMpOqqn(int i10) {
        this.eszJ2B0a = i10;
    }

    public static boolean dUI84(int i10, Object obj) {
        return (obj instanceof IMpOqqn) && i10 == ((IMpOqqn) obj).q1ORKN();
    }

    public static final boolean oZ7qYn(int i10, int i11) {
        return i10 == i11;
    }

    public static final boolean osx7Pl0E(int i10, int i11) {
        return (i11 | i10) == i10;
    }

    public static String qLLw0g(int i10) {
        if (oZ7qYn(i10, eLbhX59K)) {
            return "CR";
        }
        if (oZ7qYn(i10, zDWsfFRp)) {
            return "LF";
        }
        if (oZ7qYn(i10, ivfTYNl)) {
            return "CRLF";
        }
        List list = dUI84;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (osx7Pl0E(i10, ((IMpOqqn) obj).q1ORKN())) {
                arrayList.add(obj);
            }
        }
        return arrayList.toString();
    }

    public static int rjljd6i(int i10) {
        return Integer.hashCode(i10);
    }

    public static final /* synthetic */ IMpOqqn zDWsfFRp(int i10) {
        return new IMpOqqn(i10);
    }

    public static final int zPJpxWz(int i10, int i11) {
        return ivfTYNl(i10 | i11);
    }

    public boolean equals(Object obj) {
        return dUI84(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return rjljd6i(this.eszJ2B0a);
    }

    public final /* synthetic */ int q1ORKN() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return qLLw0g(this.eszJ2B0a);
    }

    public static int ivfTYNl(int i10) {
        return i10;
    }
}
