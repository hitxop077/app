package Cd;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final Map eszJ2B0a(String verticalName, String pageId) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        return MapsKt.mapOf(TuplesKt.to("event_action", "home_reset"), TuplesKt.to("event_label", "user_action"), TuplesKt.to("vertical_name", verticalName), TuplesKt.to(GAUtil.STOREFRONT_ID, pageId));
    }
}
