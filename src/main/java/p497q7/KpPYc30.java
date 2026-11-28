package p497q7;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface KpPYc30 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ void eszJ2B0a(KpPYc30 kpPYc30, Context context, String str, String str2, String str3, ArrayList arrayList, String str4, String str5, ArrayList arrayList2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendGAMultipleLabelEvent");
            }
            kpPYc30.aXYSYCVY(context, str, str2, str3, arrayList, str4, str5, (i10 & 128) != 0 ? null : arrayList2);
        }
    }

    void aXYSYCVY(Context context, String str, String str2, String str3, ArrayList arrayList, String str4, String str5, ArrayList arrayList2);

    boolean dUI84(String str);

    String eLbhX59K(String str, String str2);

    String eszJ2B0a();

    Context getApplicationContext();

    int getGTMInt(String str, int i10);

    void ivfTYNl(Context context, String str, String str2, String str3);

    void oZ7qYn(Context context, String str, List list, String str2, String str3);

    Long osx7Pl0E();

    boolean rjljd6i();

    void sendCustomEventWithMap(String str, Map map, Context context);

    void sendOpenScreenWithDeviceInfo(String str, String str2, Context context);

    boolean zDWsfFRp();
}
