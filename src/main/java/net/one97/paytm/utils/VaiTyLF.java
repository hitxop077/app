package net.one97.paytm.utils;

import android.content.Context;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class VaiTyLF {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void aXYSYCVY(MY3jR mY3jR, Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, Object obj) {
            if ((i10 & 64) != 0) {
                str6 = null;
            }
            if ((i10 & 128) != 0) {
                str7 = null;
            }
            if ((i10 & 256) != 0) {
                str8 = null;
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                str9 = null;
            }
            if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                str10 = null;
            }
            mY3jR.eszJ2B0a(context, str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
        }

        public final void eszJ2B0a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
            if (context != null) {
                HashMap map = new HashMap();
                if (str != null) {
                    map.put("event_action", str);
                }
                if (str2 != null) {
                    map.put("vertical_name", str2);
                }
                if (str3 != null) {
                    map.put("event_label", str3);
                }
                if (str8 != null) {
                    map.put("event_label2", str8);
                }
                if (str9 != null) {
                    map.put("event_label3", str9);
                }
                if (str10 != null) {
                    map.put("event_value", str10);
                }
                if (str6 != null) {
                    map.put("item_id", str6);
                }
                if (str7 != null) {
                    map.put("item_type", str7);
                }
                if (str4 != null) {
                    map.put("screenName", str4);
                }
                if (str5 != null) {
                    map.put("event_category", str5);
                }
                map.put("is_dark", Boolean.valueOf(p740yc.RFQ3AA8.aXYSYCVY().isDarkThemeEnabled(context)));
                p740yc.RFQ3AA8.aXYSYCVY().sendCustomEventWithMap("custom_event", map, context);
            }
        }

        public MY3jR() {
        }
    }
}
