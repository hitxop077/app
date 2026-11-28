package Yc;

import android.graphics.Color;
import java.util.List;
import kotlin.Pair;
import kotlin.UByte;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final Pair[] aXYSYCVY = {new Pair("avatar_teal_300", "#FF56CCDE"), new Pair("avatar_teal_500", "#FF29B7CF"), new Pair("avatar_teal_700", "#FF2192A3"), new Pair("avatar_teal_900", "#FF145C60"), new Pair("avatar_green_200", "#FF9AD6AE"), new Pair("avatar_green_400", "#FF4FBA77"), new Pair("avatar_green_600", "#FF1F9F55"), new Pair("avatar_green_800", "#FF097C3E"), new Pair("avatar_gold_yellow_200", "#FFE5C97C"), new Pair("avatar_gold_yellow_400", "#FFD6A71D"), new Pair("avatar_gold_yellow_600", "#FFCF8E00"), new Pair("avatar_gold_yellow_800", "#FFCD6D00"), new Pair("avatar_gold_yellow_900", "#FFCB4F00"), new Pair("avatar_yellow_600", "#FFFED533"), new Pair("avatar_yellow_800", "#FFF9A525"), new Pair("avatar_yellow_900", "#FFF57C19"), new Pair("avatar_pink_200", "#FFF495E3"), new Pair("avatar_pink_400", "#FFE13FC9"), new Pair("avatar_pink_600", "#FFC800B8"), new Pair("avatar_pink_900", "#FF8300A0"), new Pair("avatar_red_200", "#FFEC9C9D"), new Pair("avatar_red_400", "#FFEB5757"), new Pair("avatar_red_600", "#FFE13F3D"), new Pair("avatar_red_800", "#FFC22F30"), new Pair("avatar_maroon_300", pdEt.YJHM), new Pair("avatar_maroon_500", "#FFDA3A67"), new Pair("avatar_maroon_700", "#FFB3325D"), new Pair("avatar_maroon_900", "#FF77284D"), new Pair("avatar_dark_blue_200", "#FF99A4C2"), new Pair("avatar_dark_blue_400", "#FF556698"), new Pair("avatar_dark_blue_600", "#FF314680"), new Pair("avatar_dark_blue_800", "#FF223368"), new Pair("avatar_blue_200", "#FF91C7FF"), new Pair("avatar_blue_400", "#FF45A0FE"), new Pair("avatar_blue_600", "#FF2F81ED"), new Pair("avatar_blue_800", "#FF2C5EC7")};
    public static final List eLbhX59K = CollectionsKt.listOf((Object[]) new Pair[]{new Pair("#FFE6E5FF", "#FF4D49B8"), new Pair("#FFD5E7F6", "#FF326691"), new Pair("#FFBAF3E9", "#FF147361"), new Pair("#FFC0FFBE", "#FF009954"), new Pair("#FFCEDCB4", "#FF3E5513"), new Pair("#FFFEEBAC", "#FF97770C"), new Pair("#FFFFE0BC", "#FF6F503C"), new Pair("#FFFFDDDD", "#FFA52B2B"), new Pair("#FFFFCEEA", "#FFB83380"), new Pair("#FFF9C9CC", "#FF84161D"), new Pair("#FFF0E6FF", "#FF7649B8"), new Pair("#FFF1D5F6", "#FFA749B8")});
    public static final int zDWsfFRp = 8;

    public static final int aXYSYCVY(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Color.parseColor(eszJ2B0a(key));
    }

    public static final Pair eLbhX59K(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int iOsx7Pl0E = eszJ2B0a.osx7Pl0E(key);
        List list = eLbhX59K;
        return (Pair) list.get(Math.abs(iOsx7Pl0E) % list.size());
    }

    public static final String eszJ2B0a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        long jIvfTYNl = eszJ2B0a.ivfTYNl(key);
        Pair[] pairArr = aXYSYCVY;
        return (String) pairArr[(int) (Math.abs(jIvfTYNl) % ((long) pairArr.length))].getSecond();
    }

    public static final Pair zDWsfFRp(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int iOsx7Pl0E = eszJ2B0a.osx7Pl0E(key);
        List list = eLbhX59K;
        Pair pair = (Pair) list.get(Math.abs(iOsx7Pl0E) % list.size());
        return new Pair(Integer.valueOf(Color.parseColor((String) pair.getFirst())), Integer.valueOf(Color.parseColor((String) pair.getSecond())));
    }

    public final long ivfTYNl(String str) {
        int length = str.length();
        long j10 = 5381;
        for (int i10 = 0; i10 < length; i10++) {
            char[] charArray = str.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            j10 += (j10 << 5) + ((long) charArray[i10]);
        }
        return j10;
    }

    public final int osx7Pl0E(String str) {
        int i10 = 0;
        if (str.length() == 0) {
            return 0;
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        int length = bytes.length;
        int i11 = 5381;
        while (i10 < length) {
            int i12 = bytes[i10] & UByte.MAX_VALUE;
            i10++;
            i11 = ((i11 * 31) + (((((i12 * (((i10 * 17) + (i12 % 7)) % 12)) * i10) + (i10 * 13)) % 12) * 23)) % 12;
        }
        return i11;
    }
}
