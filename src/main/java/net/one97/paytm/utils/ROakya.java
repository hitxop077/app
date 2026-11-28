package net.one97.paytm.utils;

import Z1.RXa.UMYqOM;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFSColorUtils;
import q202qs6s.PH.pJAFbdR;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'BORDER_NEUTRAL' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class ROakya {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ROakya[] $VALUES;
    public static final ROakya BORDER_NEUTRAL;
    public static final ROakya BORDER_PRIMARY_STRONG;
    public static final ROakya ICON_NEUTRAL_INVERSE;
    public static final ROakya ICON_NEUTRAL_MEDIUM;
    public static final ROakya ICON_NEUTRAL_MODERATE;
    public static final ROakya ICON_NEUTRAL_STRONG;
    public static final ROakya ICON_PRIMARY_MEDIUM;
    public static final ROakya ICON_PRIMARY_STRONG;
    public static final ROakya OVERLAY_STRONG;
    public static final ROakya TRANSPARENT;
    private final int attr;
    public static final ROakya TEXT_NEUTRAL_STRONG = new ROakya("TEXT_NEUTRAL_STRONG", 0, p229he.RFQ3AA8.textNeutralStrong);
    public static final ROakya TEXT_NEUTRAL_MODERATE = new ROakya("TEXT_NEUTRAL_MODERATE", 1, p229he.RFQ3AA8.textNeutralModerate);
    public static final ROakya TEXT_NEUTRAL_MEDIUM = new ROakya("TEXT_NEUTRAL_MEDIUM", 2, p229he.RFQ3AA8.textNeutralMedium);
    public static final ROakya TEXT_PRIMARY_STRONG = new ROakya("TEXT_PRIMARY_STRONG", 3, p229he.RFQ3AA8.textPrimaryStrong);
    public static final ROakya TEXT_PRIMARY_MEDIUM = new ROakya("TEXT_PRIMARY_MEDIUM", 4, p229he.RFQ3AA8.textPrimaryMedium);
    public static final ROakya TEXT_PRIMARY_VARIANT = new ROakya("TEXT_PRIMARY_VARIANT", 5, p229he.RFQ3AA8.textPrimaryVariant);
    public static final ROakya TEXT_UNIVERSAL_LIGHT = new ROakya("TEXT_UNIVERSAL_LIGHT", 6, p229he.RFQ3AA8.textUniversalLight);
    public static final ROakya TEXT_UNIVERSAL_DARK = new ROakya("TEXT_UNIVERSAL_DARK", 7, p229he.RFQ3AA8.textUniversalDark);
    public static final ROakya SURFACE_1 = new ROakya("SURFACE_1", 8, p229he.RFQ3AA8.surface1);
    public static final ROakya SURFACE_2 = new ROakya("SURFACE_2", 9, p229he.RFQ3AA8.surface2);
    public static final ROakya SURFACE_4 = new ROakya("SURFACE_4", 10, p229he.RFQ3AA8.surface4);
    public static final ROakya BACKGROUND_NEUTRAL_WEAK = new ROakya("BACKGROUND_NEUTRAL_WEAK", 11, p229he.RFQ3AA8.backgroundNeutralWeak);
    public static final ROakya BACKGROUND_NEUTRAL_STRONG = new ROakya("BACKGROUND_NEUTRAL_STRONG", 12, p229he.RFQ3AA8.backgroundNeutralStrong);
    public static final ROakya BACKGROUND_OFFSET_STRONG = new ROakya("BACKGROUND_OFFSET_STRONG", 13, p229he.RFQ3AA8.backgroundOffsetStrong);
    public static final ROakya BACKGROUND_PRIMARY_STRONG = new ROakya("BACKGROUND_PRIMARY_STRONG", 14, p229he.RFQ3AA8.backgroundPrimaryStrong);
    public static final ROakya BACKGROUND_PRIMARY_WEAK = new ROakya("BACKGROUND_PRIMARY_WEAK", 15, p229he.RFQ3AA8.backgroundPrimaryWeak);
    public static final ROakya BACKGROUND_OFFSET_1_WEAK = new ROakya("BACKGROUND_OFFSET_1_WEAK", 16, p229he.RFQ3AA8.backgroundOffset1Weak);
    public static final ROakya BACKGROUND_UNIVERSAL_LIGHT = new ROakya(pJAFbdR.CvgJdfIVtAQGdIJ, 17, p229he.RFQ3AA8.backgroundUniversalLight);
    public static final ROakya BACKGROUND_UNIVERSAL_DARK = new ROakya("BACKGROUND_UNIVERSAL_DARK", 18, p229he.RFQ3AA8.backgroundUniversalDark);
    public static final ROakya BACKGROUND_NOTICE_STRONG = new ROakya("BACKGROUND_NOTICE_STRONG", 19, p229he.RFQ3AA8.backgroundNoticeStrong);
    public static final ROakya BACKGROUND_NOTICE_WEAK = new ROakya("BACKGROUND_NOTICE_WEAK", 20, p229he.RFQ3AA8.backgroundNoticeWeak);
    public static final ROakya BACKGROUND_NEUTRAL_INVERSE = new ROakya("BACKGROUND_NEUTRAL_INVERSE", 21, p229he.RFQ3AA8.backgroundNeutralInverse);
    public static final ROakya BACKGROUND_OFFSET_2_MEDIUM = new ROakya("BACKGROUND_OFFSET_2_MEDIUM", 22, p229he.RFQ3AA8.backgroundOffset2Medium);

    private static final /* synthetic */ ROakya[] $values() {
        return new ROakya[]{TEXT_NEUTRAL_STRONG, TEXT_NEUTRAL_MODERATE, TEXT_NEUTRAL_MEDIUM, TEXT_PRIMARY_STRONG, TEXT_PRIMARY_MEDIUM, TEXT_PRIMARY_VARIANT, TEXT_UNIVERSAL_LIGHT, TEXT_UNIVERSAL_DARK, SURFACE_1, SURFACE_2, SURFACE_4, BACKGROUND_NEUTRAL_WEAK, BACKGROUND_NEUTRAL_STRONG, BACKGROUND_OFFSET_STRONG, BACKGROUND_PRIMARY_STRONG, BACKGROUND_PRIMARY_WEAK, BACKGROUND_OFFSET_1_WEAK, BACKGROUND_UNIVERSAL_LIGHT, BACKGROUND_UNIVERSAL_DARK, BACKGROUND_NOTICE_STRONG, BACKGROUND_NOTICE_WEAK, BACKGROUND_NEUTRAL_INVERSE, BACKGROUND_OFFSET_2_MEDIUM, BORDER_NEUTRAL, BORDER_PRIMARY_STRONG, ICON_NEUTRAL_STRONG, ICON_NEUTRAL_INVERSE, ICON_NEUTRAL_MODERATE, ICON_PRIMARY_MEDIUM, ICON_PRIMARY_STRONG, ICON_NEUTRAL_MEDIUM, OVERLAY_STRONG, TRANSPARENT};
    }

    private ROakya(String str, int i10, int i11) {
        super(str, i10);
        this.attr = i11;
    }

    public static EnumEntries<ROakya> getEntries() {
        return $ENTRIES;
    }

    private final int getFinalDefaultColor(Context context, ROakya rOakya, int i10) {
        LogUtils.d("HomePalette", "getColorFromPods called, trying to get color from pods");
        try {
            return androidx.compose.ui.graphics.IvVqPzQ.qLLw0g(Yc.XbU7b.eszJ2B0a.osx7Pl0E(context, rOakya.attr, ""));
        } catch (Exception unused) {
            LogUtils.d("HomePalette", "PODS could not be connected, returning default color from pods");
            return i10;
        }
    }

    public static /* synthetic */ int resolveColor$default(ROakya rOakya, Context context, int i10, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolveColor");
        }
        if ((i11 & 4) != 0) {
            str = null;
        }
        return rOakya.resolveColor(context, i10, str);
    }

    public static ROakya valueOf(String str) {
        return (ROakya) Enum.valueOf(ROakya.class, str);
    }

    public static ROakya[] values() {
        return (ROakya[]) $VALUES.clone();
    }

    public final int getAttr() {
        return this.attr;
    }

    public final int resolveColor(Context context, int i10, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return resolveColor(context, i10, str, true);
    }

    public final RippleDrawable setCustomForeground(Context context, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            int i10 = p229he.LNd998w.gray_background_color;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(resolveColor$default(this, context, i10, null, 4, null));
            Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(resolveColor$default(this, context, i10, null, 4, null));
            if (num != null) {
                gradientDrawable.setCornerRadius(num.intValue());
            }
            return new RippleDrawable(colorStateListValueOf, null, gradientDrawable);
        } catch (Exception e10) {
            if (e10.getMessage() == null) {
                e10.toString();
            }
            return null;
        }
    }

    static {
        int i10 = p229he.RFQ3AA8.iconNeutralMedium;
        BORDER_NEUTRAL = new ROakya("BORDER_NEUTRAL", 23, i10);
        BORDER_PRIMARY_STRONG = new ROakya("BORDER_PRIMARY_STRONG", 24, p229he.RFQ3AA8.borderPrimaryStrong);
        ICON_NEUTRAL_STRONG = new ROakya("ICON_NEUTRAL_STRONG", 25, p229he.RFQ3AA8.iconNeutralStrong);
        ICON_NEUTRAL_INVERSE = new ROakya("ICON_NEUTRAL_INVERSE", 26, p229he.RFQ3AA8.iconNeutralInverse);
        ICON_NEUTRAL_MODERATE = new ROakya(UMYqOM.IHtmYsfjtzv, 27, p229he.RFQ3AA8.iconNeutralModerate);
        ICON_PRIMARY_MEDIUM = new ROakya("ICON_PRIMARY_MEDIUM", 28, p229he.RFQ3AA8.iconPrimaryMedium);
        ICON_PRIMARY_STRONG = new ROakya("ICON_PRIMARY_STRONG", 29, p229he.RFQ3AA8.iconPrimaryStrong);
        ICON_NEUTRAL_MEDIUM = new ROakya("ICON_NEUTRAL_MEDIUM", 30, i10);
        OVERLAY_STRONG = new ROakya("OVERLAY_STRONG", 31, p229he.RFQ3AA8.overlayStrong);
        TRANSPARENT = new ROakya("TRANSPARENT", 32, p229he.RFQ3AA8.transparent);
        ROakya[] rOakyaArr$values = $values();
        $VALUES = rOakyaArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(rOakyaArr$values);
    }

    public static /* synthetic */ int resolveColor$default(ROakya rOakya, Context context, int i10, String str, boolean z10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolveColor");
        }
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        return rOakya.resolveColor(context, i10, str, z10);
    }

    public final int resolveColor(Context context, int i10, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SFSColorUtils.getParsedColor(str, context, getFinalDefaultColor(context, this, i10), true);
    }
}
