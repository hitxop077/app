package Da;

import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class W7Cnq5 extends MY3jR {
    private static final long serialVersionUID = 2799598826487038726L;

    public W7Cnq5(Object obj, Class<?>... clsArr) {
        super(message(obj == null ? SFMiYa.ORDER_SUMMARY_STATUS_NULL : obj.getClass().getName(), clsArr));
    }

    private static String message(String str, Class<?>... clsArr) {
        Class<?> cls;
        StringBuilder sb2 = new StringBuilder(str);
        if (clsArr != null && clsArr.length > 0) {
            sb2.append(" (expected: ");
            sb2.append(clsArr[0].getName());
            for (int i10 = 1; i10 < clsArr.length && (cls = clsArr[i10]) != null; i10++) {
                sb2.append(", ");
                sb2.append(cls.getName());
            }
            sb2.append(')');
        }
        return sb2.toString();
    }

    public W7Cnq5() {
    }

    public W7Cnq5(String str, Throwable th2) {
        super(str, th2);
    }

    public W7Cnq5(String str) {
        super(str);
    }

    public W7Cnq5(Throwable th2) {
        super(th2);
    }
}
