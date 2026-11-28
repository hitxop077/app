package In;

import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy {
    public static final VVpVRy eszJ2B0a = new VVpVRy();
    public static final Map aXYSYCVY = MapsKt.mapOf(TuplesKt.to(SFConstants.TYPE_T1, 1), TuplesKt.to(SFConstants.TYPE_T2, 2));
    public static final Set eLbhX59K = SetsKt.setOf((Object[]) new String[]{ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2, ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT, ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE, ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_BUTTON, ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT, ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT_V2});
    public static final Map zDWsfFRp = MapsKt.mapOf(TuplesKt.to(ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC, 60), TuplesKt.to(ViewHolderFactory.TYPE_COMBO_RECTANGLE_STATIC, 60), TuplesKt.to(ViewHolderFactory.TYPE_COMBO_GRID_NX2_STATIC, 60), TuplesKt.to(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT, 40), TuplesKt.to(ViewHolderFactory.TYPE_COMBO_REMINDER, 40));
    public static final Map ivfTYNl = MapsKt.mapOf(TuplesKt.to(ViewHolderFactory.TYPE_COMBO_RECTANGLE_V2_STATIC, 48), TuplesKt.to(ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE, 52), TuplesKt.to(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT, 48), TuplesKt.to(ViewHolderFactory.TYPE_COMBO_THIN_BANNER, 26), TuplesKt.to(ViewHolderFactory.TYPE_COMBO_2X1, 26));
    public static final Set osx7Pl0E = SetsKt.setOf((Object[]) new String[]{ViewHolderFactory.TYPE_BUTTON_2X, ViewHolderFactory.TYPE_CAROUSEL_BS3});
    public static final Set dUI84 = SetsKt.setOf(ViewHolderFactory.TYPE_COMBO_TABLE_LIST_TI);
    public static final Set oZ7qYn = SetsKt.setOf((Object[]) new String[]{"button", SFConstants.RECCO_TYPE, SFConstants.VERTICAL_INFO_TYPE});
    public static final Set rjljd6i = SetsKt.setOf((Object[]) new String[]{SFConstants.RECCO_TYPE, SFConstants.BANNER_TYPE});
    public static final Set zPJpxWz = SetsKt.setOf((Object[]) new String[]{ViewHolderFactory.TYPE_CAROUSEL_ICON_4X, ViewHolderFactory.TYPE_SCROLL_REMINDER});

    public final Set aXYSYCVY() {
        return eLbhX59K;
    }

    public final Map dUI84() {
        return aXYSYCVY;
    }

    public final Set eLbhX59K() {
        return dUI84;
    }

    public final Set ivfTYNl() {
        return osx7Pl0E;
    }

    public final Set oZ7qYn() {
        return rjljd6i;
    }

    public final Set osx7Pl0E() {
        return zPJpxWz;
    }

    public final Map rjljd6i() {
        return ivfTYNl;
    }

    public final Set zDWsfFRp() {
        return oZ7qYn;
    }

    public final Map zPJpxWz() {
        return zDWsfFRp;
    }

    public final int eszJ2B0a(String str) {
        if (str == null) {
            return 3;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -348075655) {
            return !str.equals(unxpZGuGQEiNMG.Shrgrod) ? 3 : 2;
        }
        if (iHashCode != 823913722) {
            return (iHashCode == 1880839740 && str.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE)) ? 6 : 3;
        }
        return !str.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT) ? 3 : 6;
    }
}
