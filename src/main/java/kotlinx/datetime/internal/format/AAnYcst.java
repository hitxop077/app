package kotlinx.datetime.internal.format;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface AAnYcst extends kotlinx.datetime.internal.format.parser.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static Object eszJ2B0a(AAnYcst aAnYcst, Object obj) {
            Object objEszJ2B0a = aAnYcst.eszJ2B0a(obj);
            if (objEszJ2B0a != null) {
                return objEszJ2B0a;
            }
            throw new IllegalStateException("Field " + aAnYcst.getName() + " is not set");
        }
    }

    Object aXYSYCVY(Object obj);

    Object eszJ2B0a(Object obj);
}
