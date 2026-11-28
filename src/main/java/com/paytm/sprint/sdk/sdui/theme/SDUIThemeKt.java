package com.paytm.sprint.sdk.sdui.theme;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.HUx1xD;
import androidx.compose.runtime.LksRT6;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.text.font.ZKBAd;
import fxz8mb.Jg4Z0Io9;
import fxz8mb.XR9Xco;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0011\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\"\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/theme/SDUIThemeData;", "Lcom/paytm/sprint/sdk/sdui/theme/SDUIThemeComposeBundle;", "toComposeBundle", "(Lcom/paytm/sprint/sdk/sdui/theme/SDUIThemeData;)Lcom/paytm/sprint/sdk/sdui/theme/SDUIThemeComposeBundle;", "Lcom/paytm/sprint/sdk/sdui/theme/SDUITextStyleJson;", "Lcom/paytm/sprint/sdk/sdui/theme/SDUITextStyleCompose;", "toCompose", "(Lcom/paytm/sprint/sdk/sdui/theme/SDUITextStyleJson;)Lcom/paytm/sprint/sdk/sdui/theme/SDUITextStyleCompose;", "", "hex", "Landroidx/compose/ui/graphics/ANa7XE;", "parseHexColor", "(Ljava/lang/String;)J", "weight", "Landroidx/compose/ui/text/font/ZKBAd;", "parseFontWeight", "(Ljava/lang/String;)Landroidx/compose/ui/text/font/ZKBAd;", "theme", "Lkotlin/Function0;", "", "content", "SDUITheme", "(Lcom/paytm/sprint/sdk/sdui/theme/SDUIThemeData;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/SFMiYa;II)V", "Landroidx/compose/runtime/HUx1xD;", "LocalSDUITheme", "Landroidx/compose/runtime/HUx1xD;", "getLocalSDUITheme", "()Landroidx/compose/runtime/HUx1xD;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SDUIThemeKt {
    private static final HUx1xD LocalSDUITheme = LksRT6.osx7Pl0E(new Function0() { // from class: com.paytm.sprint.sdk.sdui.theme.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SDUIThemeKt.LocalSDUITheme$lambda$1();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final SDUIThemeComposeBundle LocalSDUITheme$lambda$1() {
        return new SDUIThemeComposeBundle(null, null, null, null, 15, null);
    }

    public static final void SDUITheme(final SDUIThemeData sDUIThemeData, final Function2<? super SFMiYa, ? super Integer, Unit> content, SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Intrinsics.checkNotNullParameter(content, "content");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-728820315);
        if ((i10 & 6) == 0) {
            i12 = (((i11 & 1) == 0 && sFMiYaMK94T.mTWLV(sDUIThemeData)) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(content) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0 && !sFMiYaMK94T.q1ORKN()) {
                sFMiYaMK94T.qLLw0g();
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                }
            } else if ((i11 & 1) != 0) {
                i12 &= -15;
                sDUIThemeData = new SDUIThemeData(null, null, null, null, 15, null);
            }
            sFMiYaMK94T.egsKh();
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-728820315, i12, -1, "com.paytm.sprint.sdk.sdui.theme.SDUITheme (SDUITheme.kt:132)");
            }
            LksRT6.eszJ2B0a(LocalSDUITheme.zDWsfFRp(toComposeBundle(sDUIThemeData)), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1314178843, true, new Function2<SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.theme.SDUIThemeKt.SDUITheme.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(SFMiYa sFMiYa2, Integer num) {
                    invoke(sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(SFMiYa sFMiYa2, int i13) {
                    if ((i13 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
                        sFMiYa2.qLLw0g();
                        return;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1314178843, i13, -1, "com.paytm.sprint.sdk.sdui.theme.SDUITheme.<anonymous> (SDUITheme.kt:134)");
                    }
                    content.invoke(sFMiYa2, 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, HTDmd.rjljd6i | 48);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.sdui.theme.MY3jR
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SDUIThemeKt.SDUITheme$lambda$2(sDUIThemeData, content, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SDUITheme$lambda$2(SDUIThemeData sDUIThemeData, Function2 function2, int i10, int i11, SFMiYa sFMiYa, int i12) {
        SDUITheme(sDUIThemeData, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final HUx1xD getLocalSDUITheme() {
        return LocalSDUITheme;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (r1.equals("extralight") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if (r1.equals("light") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        if (r1.equals("black") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        if (r1.equals("thin") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        if (r1.equals("bold") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        if (r1.equals("900") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        return androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.eszJ2B0a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0071, code lost:
    
        if (r1.equals("800") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        if (r1.equals(p497q7.SFMiYa.NETWORK_ERROR_CODE) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0085, code lost:
    
        return androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
    
        if (r1.equals("600") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        return androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009d, code lost:
    
        if (r1.equals(p497q7.SFMiYa.SERVER_ERROR_500) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a6, code lost:
    
        if (r1.equals("400") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00af, code lost:
    
        if (r1.equals("300") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b8, code lost:
    
        return androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.ivfTYNl();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00bf, code lost:
    
        if (r1.equals("200") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c8, code lost:
    
        return androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.zDWsfFRp();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00cf, code lost:
    
        if (r1.equals("100") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d8, code lost:
    
        return androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.rjljd6i();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00df, code lost:
    
        if (r1.equals("extrabold") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e8, code lost:
    
        return androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.eLbhX59K();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001a, code lost:
    
        if (r1.equals("semibold") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00ef, code lost:
    
        if (r1.equals("normal") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f8, code lost:
    
        return androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00ff, code lost:
    
        if (r1.equals("medium") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x010e, code lost:
    
        return androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        if (r1.equals(com.paytm.sprint.sdk.sdui.theme.FontDefaults.DEFAULT_FONT_WEIGHT) == false) goto L77;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final androidx.compose.ui.text.font.ZKBAd parseFontWeight(java.lang.String r1) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.theme.SDUIThemeKt.parseFontWeight(java.lang.String):androidx.compose.ui.text.font.ZKBAd");
    }

    private static final long parseHexColor(String str) {
        try {
            String strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "#");
            int length = strRemovePrefix.length();
            if (length != 6) {
                return length != 8 ? ANa7XE.aXYSYCVY.osx7Pl0E() : IvVqPzQ.zDWsfFRp(Long.parseLong(strRemovePrefix, CharsKt.checkRadix(16)));
            }
            return IvVqPzQ.zDWsfFRp(Long.parseLong("FF" + strRemovePrefix, CharsKt.checkRadix(16)));
        } catch (Exception unused) {
            return ANa7XE.aXYSYCVY.osx7Pl0E();
        }
    }

    private static final SDUITextStyleCompose toCompose(SDUITextStyleJson sDUITextStyleJson) {
        long jRjljd6i = XR9Xco.rjljd6i(sDUITextStyleJson.getFontSizeSp());
        ZKBAd fontWeight = parseFontWeight(sDUITextStyleJson.getFontWeight());
        String colorHex = sDUITextStyleJson.getColorHex();
        ANa7XE aNa7XERjljd6i = colorHex != null ? ANa7XE.rjljd6i(parseHexColor(colorHex)) : null;
        Integer lineHeightSp = sDUITextStyleJson.getLineHeightSp();
        return new SDUITextStyleCompose(jRjljd6i, fontWeight, aNa7XERjljd6i, lineHeightSp != null ? Jg4Z0Io9.aXYSYCVY(XR9Xco.rjljd6i(lineHeightSp.intValue())) : null, SprintFonts.INSTANCE.getInter(), null);
    }

    public static final SDUIThemeComposeBundle toComposeBundle(SDUIThemeData sDUIThemeData) {
        Intrinsics.checkNotNullParameter(sDUIThemeData, "<this>");
        SDUIColorStrings colors = sDUIThemeData.getColors();
        SDUIColorsCompose sDUIColorsCompose = new SDUIColorsCompose(parseHexColor(colors.getPrimary()), parseHexColor(colors.getSecondary()), parseHexColor(colors.getBackground()), parseHexColor(colors.getSurface()), parseHexColor(colors.getError()), parseHexColor(colors.getSuccess()), parseHexColor(colors.getWarning()), parseHexColor(colors.getOnPrimary()), parseHexColor(colors.getOnSecondary()), parseHexColor(colors.getOnBackground()), parseHexColor(colors.getOnSurface()), parseHexColor(colors.getOnError()), parseHexColor(colors.getBorder()), parseHexColor(colors.getDisabled()), null);
        SDUITypographyJson typographyJson = sDUIThemeData.getTypographyJson();
        return new SDUIThemeComposeBundle(sDUIColorsCompose, new SDUITypographyCompose(toCompose(typographyJson.getH1()), toCompose(typographyJson.getH2()), toCompose(typographyJson.getH3()), toCompose(typographyJson.getH4()), toCompose(typographyJson.getBody1()), toCompose(typographyJson.getBody2()), toCompose(typographyJson.getCaption()), toCompose(typographyJson.getButton()), toCompose(typographyJson.getOverline())), sDUIThemeData.getSpacing(), sDUIThemeData.getBorderRadius());
    }
}
