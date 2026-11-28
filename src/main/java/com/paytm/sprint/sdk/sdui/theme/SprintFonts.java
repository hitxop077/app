package com.paytm.sprint.sdk.sdui.theme;

import androidx.compose.ui.text.font.Gyx10a;
import androidx.compose.ui.text.font.IMpOqqn;
import androidx.compose.ui.text.font.JmXmcSi;
import androidx.compose.ui.text.font.VI3TfJlk;
import androidx.compose.ui.text.font.ZKBAd;
import com.paytm.sprint.sdk.R;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\bR\u001b\u0010\u000e\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR'\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/theme/SprintFonts;", "", "<init>", "()V", "", "name", "Landroidx/compose/ui/text/font/VI3TfJlk;", "builtInFontFamily", "(Ljava/lang/String;)Landroidx/compose/ui/text/font/VI3TfJlk;", "getFontFamily", "inter$delegate", "Lkotlin/Lazy;", "getInter", "()Landroidx/compose/ui/text/font/VI3TfJlk;", FontDefaults.DEFAULT_FONT_FAMILY, "", "fontFamilyMap$delegate", "getFontFamilyMap", "()Ljava/util/Map;", "fontFamilyMap", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintFonts {
    public static final SprintFonts INSTANCE = new SprintFonts();

    /* JADX INFO: renamed from: inter$delegate, reason: from kotlin metadata */
    private static final Lazy inter = LazyKt.lazy(new Function0() { // from class: com.paytm.sprint.sdk.sdui.theme.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SprintFonts.inter_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: fontFamilyMap$delegate, reason: from kotlin metadata */
    private static final Lazy fontFamilyMap = LazyKt.lazy(new Function0() { // from class: com.paytm.sprint.sdk.sdui.theme.JQAVH
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SprintFonts.fontFamilyMap_delegate$lambda$1();
        }
    });
    public static final int $stable = 8;

    private SprintFonts() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map fontFamilyMap_delegate$lambda$1() {
        SprintFonts sprintFonts = INSTANCE;
        Pair pair = TuplesKt.to(FontDefaults.DEFAULT_FONT_FAMILY, sprintFonts.getInter());
        Pair pair2 = TuplesKt.to("default", sprintFonts.getInter());
        VI3TfJlk.MY3jR mY3jR = VI3TfJlk.vo5p9AUA;
        return MapsKt.mapOf(pair, pair2, TuplesKt.to("system", mY3jR.aXYSYCVY()), TuplesKt.to("serif", mY3jR.ivfTYNl()), TuplesKt.to("sans-serif", mY3jR.zDWsfFRp()), TuplesKt.to("monospace", mY3jR.eLbhX59K()), TuplesKt.to("cursive", mY3jR.eszJ2B0a()));
    }

    private final Map<String, VI3TfJlk> getFontFamilyMap() {
        return (Map) fontFamilyMap.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VI3TfJlk inter_delegate$lambda$0() {
        int i10 = R.font.inter_regular;
        ZKBAd.MY3jR mY3jR = ZKBAd.vo5p9AUA;
        ZKBAd zKBAdDUI84 = mY3jR.dUI84();
        IMpOqqn.MY3jR mY3jR2 = IMpOqqn.aXYSYCVY;
        return Gyx10a.aXYSYCVY(JmXmcSi.aXYSYCVY(i10, zKBAdDUI84, mY3jR2.aXYSYCVY(), 0, 8, null), JmXmcSi.aXYSYCVY(R.font.inter_medium, mY3jR.osx7Pl0E(), mY3jR2.aXYSYCVY(), 0, 8, null), JmXmcSi.aXYSYCVY(R.font.inter_semi_bold, mY3jR.oZ7qYn(), mY3jR2.aXYSYCVY(), 0, 8, null), JmXmcSi.aXYSYCVY(R.font.inter_bold, mY3jR.aXYSYCVY(), mY3jR2.aXYSYCVY(), 0, 8, null));
    }

    public final VI3TfJlk builtInFontFamily(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Map<String, VI3TfJlk> fontFamilyMap2 = getFontFamilyMap();
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return fontFamilyMap2.get(StringsKt.trim((CharSequence) lowerCase).toString());
    }

    public final VI3TfJlk getFontFamily(String name) {
        if (name == null || StringsKt.isBlank(name)) {
            return getInter();
        }
        Map<String, VI3TfJlk> fontFamilyMap2 = getFontFamilyMap();
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        VI3TfJlk vI3TfJlk = fontFamilyMap2.get(StringsKt.trim((CharSequence) lowerCase).toString());
        return vI3TfJlk == null ? getInter() : vI3TfJlk;
    }

    public final VI3TfJlk getInter() {
        return (VI3TfJlk) inter.getValue();
    }
}
