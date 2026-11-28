package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.color.SprintColorDelegate;
import com.paytm.sprint.sdk.color.SprintColorDelegateKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0005H\u0000¢\u0006\u0002\u0010\u0006\u001a/\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\nH\u0000¢\u0006\u0002\u0010\u000b\u001a\u0017\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u000e\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"NAV_BAR_COLOR_EXTRA_KEY", "", "resolveNavBarColorArgb", "", p497q7.SFMiYa.EXTRAS, "", "(Ljava/util/Map;)Ljava/lang/Integer;", "resolveChromeColorArgb", "raw", "resolveToken", "Lkotlin/Function1;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Integer;", "parseHexColorArgb", "hex", "(Ljava/lang/String;)Ljava/lang/Integer;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NavBarColorKt {
    public static final String NAV_BAR_COLOR_EXTRA_KEY = "navBarColor";

    private static final Integer parseHexColorArgb(String str) {
        String strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "#");
        try {
            int length = strRemovePrefix.length();
            if (length != 6) {
                if (length != 8) {
                    return null;
                }
                return Integer.valueOf((int) Long.parseLong(strRemovePrefix, CharsKt.checkRadix(16)));
            }
            return Integer.valueOf((int) Long.parseLong("FF" + strRemovePrefix, CharsKt.checkRadix(16)));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static final Integer resolveChromeColorArgb(String str, Function1<? super String, Integer> resolveToken) {
        Intrinsics.checkNotNullParameter(resolveToken, "resolveToken");
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (string == null) {
            string = "";
        }
        String str2 = string;
        if (str2.length() == 0) {
            return null;
        }
        Iterator it2 = StringsKt.split$default((CharSequence) str2, new String[]{"||"}, false, 0, 6, (Object) null).iterator();
        while (it2.hasNext()) {
            String string2 = StringsKt.trim((CharSequence) it2.next()).toString();
            if (string2.length() != 0) {
                Integer numInvoke = StringsKt.startsWith$default(string2, SprintColorDelegateKt.COLOR_TOKEN_PREFIX, false, 2, (Object) null) ? resolveToken.invoke(StringsKt.removePrefix(string2, (CharSequence) SprintColorDelegateKt.COLOR_TOKEN_PREFIX)) : parseHexColorArgb(string2);
                if (numInvoke != null) {
                    return numInvoke;
                }
            }
        }
        return null;
    }

    public static final Integer resolveNavBarColorArgb(Map<String, String> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        return resolveChromeColorArgb(extras.get(NAV_BAR_COLOR_EXTRA_KEY), new Function1() { // from class: com.paytm.sprint.sdk.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavBarColorKt.resolveNavBarColorArgb$lambda$0((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer resolveNavBarColorArgb$lambda$0(String token) {
        SprintColorDelegate colorDelegate;
        Intrinsics.checkNotNullParameter(token, "token");
        SprintConfig config = SprintSDK.INSTANCE.getConfig();
        Object objResolveColorToken = (config == null || (colorDelegate = config.getColorDelegate()) == null) ? null : colorDelegate.resolveColorToken(token);
        androidx.compose.ui.graphics.ANa7XE aNa7XE = objResolveColorToken instanceof androidx.compose.ui.graphics.ANa7XE ? (androidx.compose.ui.graphics.ANa7XE) objResolveColorToken : null;
        if (aNa7XE != null) {
            return Integer.valueOf(androidx.compose.ui.graphics.IvVqPzQ.qLLw0g(aNa7XE.sMxPLer()));
        }
        return null;
    }
}
