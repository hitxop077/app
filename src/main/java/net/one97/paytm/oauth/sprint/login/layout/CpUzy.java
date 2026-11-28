package net.one97.paytm.oauth.sprint.login.layout;

import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.theme.SprintFonts;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class CpUzy {
    public static final CpUzy eszJ2B0a = new CpUzy();

    /* JADX WARN: Code duplicated, block: B:6:0x0018  */
    public final androidx.compose.ui.text.font.VI3TfJlk eLbhX59K(String str) {
        String string;
        int iHashCode;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                string = StringsKt.trim((CharSequence) lowerCase).toString();
            } else {
                string = null;
            }
        } else {
            string = null;
        }
        if (string == null || ((iHashCode = string.hashCode()) == -1536685117 ? string.equals("sans-serif") : !(iHashCode == -925703355 ? !string.equals("roboto") : !(iHashCode == 0 && string.equals(""))))) {
            return p714xg.N1vNRFSd.eszJ2B0a.eszJ2B0a();
        }
        androidx.compose.ui.text.font.VI3TfJlk fontFamily = SprintFonts.INSTANCE.getFontFamily(str);
        return fontFamily == null ? p714xg.N1vNRFSd.eszJ2B0a.eszJ2B0a() : fontFamily;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        if (r3.equals("semibold") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (r3.equals(com.paytm.sprint.sdk.sdui.theme.FontDefaults.DEFAULT_FONT_WEIGHT) == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r3.equals("bold") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        if (r3.equals(p497q7.SFMiYa.NETWORK_ERROR_CODE) == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        return androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
    
        if (r3.equals("600") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
    
        return androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005c, code lost:
    
        if (r3.equals(p497q7.SFMiYa.SERVER_ERROR_500) == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
    
        if (r3.equals("400") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006e, code lost:
    
        if (r3.equals("normal") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0077, code lost:
    
        return androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007e, code lost:
    
        if (r3.equals("medium") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0087, code lost:
    
        return androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E();
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.ui.text.font.ZKBAd eszJ2B0a(java.lang.String r3) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto Lf
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            goto L10
        Lf:
            r3 = r0
        L10:
            if (r3 == 0) goto L88
            int r1 = r3.hashCode()
            switch(r1) {
                case -1078030475: goto L78;
                case -1039745817: goto L68;
                case 51508: goto L5f;
                case 52469: goto L56;
                case 53430: goto L46;
                case 54391: goto L36;
                case 3029637: goto L2d;
                case 1086463900: goto L24;
                case 1223860979: goto L1b;
                default: goto L19;
            }
        L19:
            goto L88
        L1b:
            java.lang.String r1 = "semibold"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L4f
            goto L88
        L24:
            java.lang.String r1 = "regular"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L71
            goto L88
        L2d:
            java.lang.String r1 = "bold"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L3f
            goto L88
        L36:
            java.lang.String r1 = "700"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L3f
            goto L88
        L3f:
            androidx.compose.ui.text.font.ZKBAd$MY3jR r3 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA
            androidx.compose.ui.text.font.ZKBAd r3 = r3.aXYSYCVY()
            return r3
        L46:
            java.lang.String r1 = "600"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L4f
            goto L88
        L4f:
            androidx.compose.ui.text.font.ZKBAd$MY3jR r3 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA
            androidx.compose.ui.text.font.ZKBAd r3 = r3.oZ7qYn()
            return r3
        L56:
            java.lang.String r1 = "500"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L81
            goto L88
        L5f:
            java.lang.String r1 = "400"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L71
            goto L88
        L68:
            java.lang.String r1 = "normal"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L71
            goto L88
        L71:
            androidx.compose.ui.text.font.ZKBAd$MY3jR r3 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA
            androidx.compose.ui.text.font.ZKBAd r3 = r3.dUI84()
            return r3
        L78:
            java.lang.String r1 = "medium"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L81
            goto L88
        L81:
            androidx.compose.ui.text.font.ZKBAd$MY3jR r3 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA
            androidx.compose.ui.text.font.ZKBAd r3 = r3.osx7Pl0E()
            return r3
        L88:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.oauth.sprint.login.layout.CpUzy.eszJ2B0a(java.lang.String):androidx.compose.ui.text.font.ZKBAd");
    }

    public final androidx.compose.ui.text.ZTkvew3 aXYSYCVY(BindsValue bindsValue, String str, Integer num, Integer num2, String str2, String str3, Float f10, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bindsValue, "bindsValue");
        sFMiYa.rJCQt16(95006634);
        String str4 = (i11 & 2) != 0 ? gVZkz.hYPtKoMVEQWcvRK : str;
        String str5 = (i11 & 16) != 0 ? null : str2;
        String str6 = (i11 & 32) != 0 ? null : str3;
        Float f11 = (i11 & 64) == 0 ? f10 : null;
        androidx.compose.ui.text.ZTkvew3 zTkvew3Osx7Pl0E = (i11 & 128) != 0 ? p714xg.XbU7b.eszJ2B0a.osx7Pl0E() : zTkvew3;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(95006634, i10, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintLayoutFontResolver.resolve (LoginSprintLayoutFontResolver.kt:29)");
        }
        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Osx7Pl0E, 0L, 0L, null, null, null, eLbhX59K(str4), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null);
        sFMiYa.rJCQt16(2106746159);
        if (num != null) {
            zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3IvfTYNl, 0L, p714xg.RFQ3AA8.eszJ2B0a.aXYSYCVY(num.intValue(), sFMiYa, ((i10 >> 6) & 14) | 48), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null);
        }
        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl2 = zTkvew3IvfTYNl;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(2106750325);
        if (num2 != null) {
            zTkvew3IvfTYNl2 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3IvfTYNl2, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, p714xg.RFQ3AA8.eszJ2B0a.aXYSYCVY(num2.intValue(), sFMiYa, ((i10 >> 9) & 14) | 48), null, null, null, 0, 0, null, 16646143, null);
        }
        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl3 = zTkvew3IvfTYNl2;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(2106754812);
        if (f11 != null && num != null) {
            zTkvew3IvfTYNl3 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3IvfTYNl3, 0L, 0L, null, null, null, null, null, p714xg.RFQ3AA8.eszJ2B0a.eszJ2B0a(f11.floatValue(), num.intValue(), sFMiYa, ((i10 >> 18) & 14) | 384 | ((i10 >> 3) & 112)), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777087, null);
        }
        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl4 = zTkvew3IvfTYNl3;
        sFMiYa.uYRSwDm();
        androidx.compose.ui.text.font.ZKBAd zKBAdEszJ2B0a = eszJ2B0a(str5);
        if (zKBAdEszJ2B0a != null) {
            zTkvew3IvfTYNl4 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3IvfTYNl4, 0L, 0L, zKBAdEszJ2B0a, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null);
        }
        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl5 = zTkvew3IvfTYNl4;
        if (str6 != null && !StringsKt.isBlank(str6)) {
            long jAXYSYCVY = p714xg.MY3jR.eszJ2B0a.aXYSYCVY(bindsValue, str6, 0L, sFMiYa, BindsValue.$stable | 3072 | (i10 & 14) | ((i10 >> 12) & 112), 4);
            if (!androidx.compose.ui.graphics.ANa7XE.yxejkub(jAXYSYCVY, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E())) {
                zTkvew3IvfTYNl5 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3IvfTYNl5, jAXYSYCVY, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            }
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return zTkvew3IvfTYNl5;
    }
}
