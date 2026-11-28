package net.one97.paytm.scanner.utils;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Bv3FS {
    public final String aXYSYCVY;
    public String eLbhX59K;
    public final String eszJ2B0a;
    public HashMap ivfTYNl;
    public String zDWsfFRp;

    public Bv3FS(String flowName, String screenName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.eszJ2B0a = flowName;
        this.aXYSYCVY = screenName;
        this.eLbhX59K = "";
        this.zDWsfFRp = "";
        this.ivfTYNl = new HashMap();
    }

    public static final CharSequence eLbhX59K(Map.Entry it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getKey() + p497q7.SFMiYa.EQUAL_TO + it2.getValue();
    }

    public final String aXYSYCVY() throws IOException {
        String str = this.eLbhX59K;
        if (str != null && str.length() != 0) {
            this.ivfTYNl.put("mid", this.eLbhX59K);
        }
        String str2 = this.zDWsfFRp;
        if (str2 != null && str2.length() != 0) {
            this.ivfTYNl.put("orderId", this.zDWsfFRp);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("| ");
        Set setEntrySet = this.ivfTYNl.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        CollectionsKt___CollectionsKt.joinTo(setEntrySet, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? p497q7.SFMiYa.ELLIPSIZE : null, (124 & 64) != 0 ? null : new Function1() { // from class: net.one97.paytm.scanner.utils.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.eLbhX59K((Map.Entry) obj);
            }
        });
        sb2.append(" | ");
        return sb2.toString();
    }

    public final void dUI84(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.ivfTYNl = map;
    }

    public final String ivfTYNl() {
        return this.eLbhX59K;
    }

    public final void oZ7qYn(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eLbhX59K = str;
    }

    public final String osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final void rjljd6i(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zDWsfFRp = str;
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
