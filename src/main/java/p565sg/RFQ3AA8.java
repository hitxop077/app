package p565sg;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p497q7.BgOcqi;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final List aXYSYCVY = CollectionsKt.listOf((Object[]) new String[]{"English", "हिंदी", "বাংলা", "ଓଡ଼ିଆ", "मराठी", "മലയാളം", "ಕನ್ನಡ", "தமிழ்", "తెలుగు", "ગુજરાતી", "ਪੰਜਾਬੀ", "Hinglish"});
    public static final int eLbhX59K = 8;

    public final String eszJ2B0a(Context context) {
        Integer num;
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        String strELbhX59K = BgOcqi.eLbhX59K(context.getApplicationContext());
        if (strELbhX59K != null && (num = SFMiYa.LANGUAGE_MAP_ID.get(strELbhX59K)) != null && (iIntValue = num.intValue() - 1) >= 0) {
            List list = aXYSYCVY;
            if (iIntValue < list.size()) {
                return (String) list.get(iIntValue);
            }
        }
        return null;
    }
}
