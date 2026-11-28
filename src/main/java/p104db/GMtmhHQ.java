package p104db;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GMtmhHQ {
    public static final Set aXYSYCVY;
    public static final ArrayList eszJ2B0a = new ArrayList();

    static {
        new ArrayList();
        aXYSYCVY = SetsKt.setOf((Object[]) new String[]{"io.chaldeaprjkt.gamespace", "powersaver.pro"});
    }

    public static void aXYSYCVY(String str) {
        ArrayList arrayList = eszJ2B0a;
        if (arrayList.contains(str)) {
            return;
        }
        arrayList.add(str);
    }

    public static boolean eLbhX59K(ApplicationInfo applicationInfo, List list) {
        String str = applicationInfo.packageName;
        if (list != null && !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(str2);
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) StringsKt.trim((CharSequence) str2).toString(), false, 2, (Object) null)) {
                    LogUtil.INSTANCE.getClass();
                    return false;
                }
            }
        }
        if (aXYSYCVY.contains(str)) {
            Intrinsics.checkNotNull(str);
            aXYSYCVY(str);
            return true;
        }
        String source = applicationInfo.sourceDir;
        Intrinsics.checkNotNullExpressionValue(source, "sourceDir");
        String[] targets = {"_lineage", "lineage_"};
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(targets, "targets");
        source.length();
        for (int i10 = 0; i10 < 2; i10++) {
            if (StringsKt.contains$default((CharSequence) source, (CharSequence) targets[i10], false, 2, (Object) null)) {
                Intrinsics.checkNotNull(str);
                aXYSYCVY(str);
                return true;
            }
        }
        Intrinsics.checkNotNull(str);
        if (Qq2TyU2J.aXYSYCVY(str, "lineageos.", "org.lineageos.")) {
            aXYSYCVY(str);
            return true;
        }
        if (StringsKt.startsWith$default(str, "org.calyxos.", false, 2, (Object) null)) {
            aXYSYCVY(str);
            return true;
        }
        if (StringsKt.startsWith$default(str, "co.aospa.", false, 2, (Object) null)) {
            aXYSYCVY(str);
            return true;
        }
        if (StringsKt.startsWith$default(str, "org.omnirom.", false, 2, (Object) null)) {
            aXYSYCVY(str);
            return true;
        }
        if (StringsKt.startsWith$default(str, "org.protonaosp.", false, 2, (Object) null)) {
            aXYSYCVY(str);
            return true;
        }
        if (Qq2TyU2J.aXYSYCVY(str, "org.evolution.", "org.evolutionx.") || Qq2TyU2J.eszJ2B0a(str, ".evolution", ".evolutionx")) {
            aXYSYCVY(str);
            return true;
        }
        if (Qq2TyU2J.aXYSYCVY(str, "com.android.system.switch.", "com.accents.", "com.alpha.", "com.bootleggers.", "com.custom.overlay.", "com.gnonymous.gvisualmod.", "com.libremobileos.", "com.nikgapps.", "com.potato.")) {
            aXYSYCVY(str);
            return true;
        }
        if (Qq2TyU2J.eszJ2B0a(str, ".overlay.fog")) {
            aXYSYCVY(str);
            return true;
        }
        if (!StringsKt.startsWith$default(str, "eu.xiaomi.", false, 2, (Object) null)) {
            return false;
        }
        aXYSYCVY(str);
        return true;
    }

    public static void eszJ2B0a(Context context, Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(context, "context");
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new LksRT6(rule, context, null), 2, null);
    }
}
