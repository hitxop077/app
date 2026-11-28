package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AXWzg4r {
    public static p4g65ppv.JQAVH aXYSYCVY(p4g65ppv.JQAVH jqavh, p4g65ppv.JQAVH jqavh2) {
        return (jqavh == null || jqavh.ivfTYNl()) ? p4g65ppv.JQAVH.zDWsfFRp() : eszJ2B0a(jqavh, jqavh2);
    }

    public static p4g65ppv.JQAVH eszJ2B0a(p4g65ppv.JQAVH jqavh, p4g65ppv.JQAVH jqavh2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        while (i10 < jqavh.osx7Pl0E() + jqavh2.osx7Pl0E()) {
            Locale localeELbhX59K = i10 < jqavh.osx7Pl0E() ? jqavh.eLbhX59K(i10) : jqavh2.eLbhX59K(i10 - jqavh.osx7Pl0E());
            if (localeELbhX59K != null) {
                linkedHashSet.add(localeELbhX59K);
            }
            i10++;
        }
        return p4g65ppv.JQAVH.eszJ2B0a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }
}
