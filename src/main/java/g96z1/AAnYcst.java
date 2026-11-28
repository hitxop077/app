package g96z1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static Object eszJ2B0a(int i10, Object obj, MY3jR mY3jR, RFQ3AA8 rfq3aa8) {
        Object objApply;
        if (i10 < 1) {
            return mY3jR.apply(obj);
        }
        do {
            objApply = mY3jR.apply(obj);
            obj = rfq3aa8.eszJ2B0a(obj, objApply);
            if (obj == null) {
                break;
            }
            i10--;
        } while (i10 >= 1);
        return objApply;
    }
}
