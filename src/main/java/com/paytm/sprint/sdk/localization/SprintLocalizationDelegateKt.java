package com.paytm.sprint.sdk.localization;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"I18N_PREFIX", "", "LOCALE_CANDIDATE_SEPARATOR", "resolveI18nReference", "raw", "lookup", "Lkotlin/Function1;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintLocalizationDelegateKt {
    public static final String I18N_PREFIX = "i18n:";
    public static final String LOCALE_CANDIDATE_SEPARATOR = "||";

    public static final String resolveI18nReference(String raw, Function1<? super String, String> lookup) {
        String strSubstring;
        String string;
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(lookup, "lookup");
        String strRemovePrefix = StringsKt.removePrefix(raw, (CharSequence) I18N_PREFIX);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strRemovePrefix, "||", 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0) {
            strSubstring = strRemovePrefix.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = strRemovePrefix;
        }
        String string2 = StringsKt.trim((CharSequence) strSubstring).toString();
        if (iIndexOf$default >= 0) {
            String strSubstring2 = strRemovePrefix.substring(iIndexOf$default + 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            string = StringsKt.trim((CharSequence) strSubstring2).toString();
        } else {
            string = null;
        }
        String strInvoke = lookup.invoke(string2);
        if (strInvoke == null) {
            return string == null ? string2 : string;
        }
        return strInvoke;
    }
}
