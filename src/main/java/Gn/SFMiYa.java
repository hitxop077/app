package Gn;

import En.JmXmcSi;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface SFMiYa {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static List aXYSYCVY(SFMiYa sFMiYa, List items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return items;
        }

        public static boolean eLbhX59K(SFMiYa sFMiYa, JmXmcSi view) {
            Intrinsics.checkNotNullParameter(view, "view");
            return false;
        }

        public static List eszJ2B0a(SFMiYa sFMiYa, List items, JsonElement jsonElement) {
            Intrinsics.checkNotNullParameter(items, "items");
            return items;
        }
    }

    boolean aXYSYCVY(JmXmcSi jmXmcSi);

    List eLbhX59K(List list, JsonElement jsonElement);

    List eszJ2B0a(List list);
}
