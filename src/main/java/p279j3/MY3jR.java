package p279j3;

import B2.GroupsCoverImage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final String aXYSYCVY(GroupsCoverImage groupsCoverImage) {
        Intrinsics.checkNotNullParameter(groupsCoverImage, "groupsCoverImage");
        Integer startRange = groupsCoverImage.getStartRange();
        int iIntValue = startRange != null ? startRange.intValue() : -1;
        Integer endRange = groupsCoverImage.getEndRange();
        int iELbhX59K = eLbhX59K(iIntValue, endRange != null ? endRange.intValue() : -1);
        String url = groupsCoverImage.getUrl();
        if (url == null) {
            url = "";
        }
        return eszJ2B0a(url, "{{random}}", String.valueOf(iELbhX59K));
    }

    public final int eLbhX59K(int i10, int i11) {
        return Random.INSTANCE.nextInt(i10, i11 + 1);
    }

    public final String eszJ2B0a(String str, String str2, String str3) {
        return StringsKt.replace$default(str, str2, str3, false, 4, (Object) null);
    }
}
