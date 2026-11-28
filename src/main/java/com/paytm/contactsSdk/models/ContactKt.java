package com.paytm.contactsSdk.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CharIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\u0003"}, d2 = {"getInitials", "", "name", "contacts-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ContactKt {
    public static final String getInitials(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (name.length() > 0) {
            boolean z10 = false;
            if (name.charAt(0) != ' ') {
                List listSplit$default = StringsKt.split$default((CharSequence) name, new String[]{" "}, false, 0, 6, (Object) null);
                int size = listSplit$default.size();
                if (!listSplit$default.isEmpty() && !Character.isLetter(((String) listSplit$default.get(0)).charAt(0))) {
                    return "#";
                }
                int i10 = 0;
                String str = "";
                while (i10 < size) {
                    CharIterator it2 = StringsKt.iterator((CharSequence) listSplit$default.get(i10));
                    while (it2.hasNext()) {
                        char cNextChar = it2.nextChar();
                        if (Character.isLetter(cNextChar)) {
                            str = str + Character.toUpperCase(cNextChar);
                            break;
                        }
                    }
                    if (!Intrinsics.areEqual(str, "")) {
                        break;
                    }
                    i10++;
                }
                if (i10 == size) {
                    return "#";
                }
                for (int i11 = size - 1; i11 > i10; i11--) {
                    CharIterator it3 = StringsKt.iterator((CharSequence) listSplit$default.get(i11));
                    while (it3.hasNext()) {
                        char cNextChar2 = it3.nextChar();
                        if (Character.isLetter(cNextChar2)) {
                            str = str + Character.toUpperCase(cNextChar2);
                            z10 = true;
                            break;
                        }
                    }
                    if (z10) {
                        break;
                    }
                }
                return str;
            }
        }
        return "#";
    }
}
