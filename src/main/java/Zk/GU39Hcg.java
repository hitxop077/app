package Zk;

import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    public final boolean eszJ2B0a(String str) {
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (string == null) {
            string = "";
        }
        return (StringsKt.equals(string, "REFERENCE", true) || StringsKt.equals(string, "MESSAGE", true)) ? false : true;
    }
}
