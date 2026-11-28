package Eq;

import Z9.Ncz6mJ;
import easypay.manager.Constants;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class JQAVH {
    public static void aXYSYCVY(StringBuilder sb2, String str, XbU7b xbU7b) {
        String str2;
        String str3;
        if (xbU7b.eszJ2B0a) {
            str2 = "DETECTED [" + xbU7b.aXYSYCVY + "]";
        } else {
            str2 = Constants.NOT_DETECTED;
        }
        if (xbU7b.eszJ2B0a) {
            str3 = " (" + xbU7b.eLbhX59K.size() + " region(s))";
        } else {
            str3 = "";
        }
        String str4 = String.format("%-5s: " + str2 + str3, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        sb2.append(str4);
        Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
        sb2.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
        Iterator it2 = xbU7b.eLbhX59K.iterator();
        while (it2.hasNext()) {
            sb2.append("                     → " + ((String) it2.next()));
            Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            sb2.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
        }
    }

    public static boolean eLbhX59K(XbU7b xbU7b) {
        return xbU7b.eszJ2B0a && SetsKt.setOf((Object[]) new LNd998w[]{LNd998w.HIGH, LNd998w.CRITICAL}).contains(xbU7b.aXYSYCVY);
    }

    public static void eszJ2B0a(GU39Hcg gU39Hcg, Rule rule) {
        if (!eLbhX59K(gU39Hcg.aXYSYCVY) && !eLbhX59K(gU39Hcg.eLbhX59K) && !eLbhX59K(gU39Hcg.zDWsfFRp) && !eLbhX59K(gU39Hcg.osx7Pl0E) && !eLbhX59K(gU39Hcg.ivfTYNl)) {
            LogUtil.INSTANCE.getClass();
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        aXYSYCVY(sb2, "gotPltHook", gU39Hcg.aXYSYCVY);
        aXYSYCVY(sb2, "inlineHook", gU39Hcg.eLbhX59K);
        aXYSYCVY(sb2, "prologueModified", gU39Hcg.zDWsfFRp);
        aXYSYCVY(sb2, "trampoline", gU39Hcg.ivfTYNl);
        aXYSYCVY(sb2, "suspiciousJump", gU39Hcg.osx7Pl0E);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LogUtil.INSTANCE.getClass();
        Ncz6mJ.xAepMXB(rule, string);
    }
}
