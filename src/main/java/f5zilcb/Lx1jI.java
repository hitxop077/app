package f5zilcb;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Object aXYSYCVY;
        public final List eszJ2B0a;

        public /* synthetic */ MY3jR(Object obj, byte[] bArr) {
            VVpVRy.uTIfLNK0(obj);
            this.aXYSYCVY = obj;
            this.eszJ2B0a = new ArrayList();
        }

        public MY3jR eszJ2B0a(String str, Object obj) {
            VVpVRy.uTIfLNK0(str);
            int length = str.length();
            String strValueOf = String.valueOf(obj);
            StringBuilder sb2 = new StringBuilder(length + 1 + strValueOf.length());
            sb2.append(str);
            sb2.append(p497q7.SFMiYa.EQUAL_TO);
            sb2.append(strValueOf);
            this.eszJ2B0a.add(sb2.toString());
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.aXYSYCVY.getClass().getSimpleName());
            sb2.append('{');
            List list = this.eszJ2B0a;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append((String) list.get(i10));
                if (i10 < size - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    public static int aXYSYCVY(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static MY3jR eLbhX59K(Object obj) {
        return new MY3jR(obj, null);
    }

    public static boolean eszJ2B0a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
