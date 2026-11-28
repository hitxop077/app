package net.one97.paytm.home.threePWebView;

import Id.CodeInfo;
import Id.DealData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final boolean aXYSYCVY(DealData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return eLbhX59K(data.getHow_to_redeem(), data.getHow_to_redeem_v2());
    }

    public final String dUI84(String str, String str2) {
        if (str != null && !StringsKt.isBlank(str)) {
            return str;
        }
        if (str2 == null || StringsKt.isBlank(str2)) {
            return null;
        }
        return str2;
    }

    public final boolean eLbhX59K(String str, String str2) {
        return !MY3jR.eszJ2B0a.eszJ2B0a(dUI84(str, str2)).isEmpty();
    }

    public final boolean eszJ2B0a(DealData dealData) {
        if (dealData == null) {
            return false;
        }
        String icon = dealData.getIcon();
        if (icon != null && icon.length() != 0) {
            return true;
        }
        String savingText = dealData.getSavingText();
        if (savingText != null && savingText.length() != 0) {
            return true;
        }
        CodeInfo codeInfo = dealData.getCodeInfo();
        String code = codeInfo != null ? codeInfo.getCode() : null;
        return !(code == null || code.length() == 0) || aXYSYCVY(dealData) || zDWsfFRp(dealData);
    }

    public final boolean ivfTYNl(String str) {
        return !(str == null || StringsKt.isBlank(str));
    }

    public final String osx7Pl0E(DealData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return dUI84(data.getHow_to_redeem(), data.getHow_to_redeem_v2());
    }

    public final boolean zDWsfFRp(DealData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return ivfTYNl(data.getTerm_condition());
    }
}
