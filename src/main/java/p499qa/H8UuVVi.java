package p499qa;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface H8UuVVi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static String aXYSYCVY(H8UuVVi h8UuVVi, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            List listEszJ2B0a = h8UuVVi.eszJ2B0a(name);
            if (listEszJ2B0a != null) {
                return (String) CollectionsKt.firstOrNull(listEszJ2B0a);
            }
            return null;
        }

        public static void eszJ2B0a(H8UuVVi h8UuVVi, Function2 body) {
            Intrinsics.checkNotNullParameter(body, "body");
            for (Map.Entry entry : h8UuVVi.entries()) {
                body.invoke((String) entry.getKey(), (List) entry.getValue());
            }
        }
    }

    boolean aXYSYCVY();

    void eLbhX59K(Function2 function2);

    Set entries();

    List eszJ2B0a(String str);

    String get(String str);

    boolean isEmpty();

    Set names();
}
