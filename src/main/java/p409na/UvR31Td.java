package p409na;

import androidx.navigation.internal.BX.meAnPBps;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class UvR31Td {
    public static final void aXYSYCVY(Appendable appendable, String str) throws IOException {
        appendable.append(SFMiYa.COLON);
        appendable.append(str);
    }

    public static final String dUI84(UjGBKKw ujGBKKw) {
        Intrinsics.checkNotNullParameter(ujGBKKw, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(rjljd6i(ujGBKKw));
        sb2.append(ujGBKKw.zPJpxWz());
        if (ujGBKKw.uYRSwDm() != 0 && ujGBKKw.uYRSwDm() != ujGBKKw.yxejkub().getDefaultPort()) {
            sb2.append(SFMiYa.COLON);
            sb2.append(String.valueOf(ujGBKKw.uYRSwDm()));
        }
        return sb2.toString();
    }

    public static final void eLbhX59K(Appendable appendable, String str, String str2) throws IOException {
        appendable.append("://");
        appendable.append(str);
        if (!StringsKt.startsWith$default((CharSequence) str2, '/', false, 2, (Object) null)) {
            appendable.append('/');
        }
        appendable.append(str2);
    }

    public static final void ivfTYNl(Appendable appendable, String str) throws IOException {
        appendable.append(SFMiYa.COLON);
        appendable.append(str);
    }

    public static final String oZ7qYn(UjGBKKw ujGBKKw) {
        Intrinsics.checkNotNullParameter(ujGBKKw, "<this>");
        return zPJpxWz(ujGBKKw.dUI84());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Appendable osx7Pl0E(UjGBKKw ujGBKKw, Appendable appendable) throws IOException {
        appendable.append(ujGBKKw.yxejkub().getName());
        String name = ujGBKKw.yxejkub().getName();
        switch (name.hashCode()) {
            case -1081572750:
                if (name.equals("mailto")) {
                    zDWsfFRp(appendable, rjljd6i(ujGBKKw), ujGBKKw.zPJpxWz());
                    return appendable;
                }
                break;
            case 114715:
                if (name.equals("tel")) {
                    ivfTYNl(appendable, ujGBKKw.zPJpxWz());
                    return appendable;
                }
                break;
            case 3143036:
                if (name.equals("file")) {
                    eLbhX59K(appendable, ujGBKKw.zPJpxWz(), oZ7qYn(ujGBKKw));
                    return appendable;
                }
                break;
            case 92611469:
                if (name.equals("about")) {
                    aXYSYCVY(appendable, ujGBKKw.zPJpxWz());
                    return appendable;
                }
                break;
        }
        appendable.append("://");
        appendable.append(dUI84(ujGBKKw));
        ECK8f.zDWsfFRp(appendable, oZ7qYn(ujGBKKw), ujGBKKw.ivfTYNl(), ujGBKKw.rJCQt16());
        if (ujGBKKw.zDWsfFRp().length() > 0) {
            appendable.append('#');
            appendable.append(ujGBKKw.zDWsfFRp());
        }
        return appendable;
    }

    public static final void qLLw0g(UjGBKKw ujGBKKw, String value) {
        List listIvfTYNl;
        Intrinsics.checkNotNullParameter(ujGBKKw, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        if (StringsKt.isBlank(value)) {
            listIvfTYNl = CollectionsKt.emptyList();
        } else {
            listIvfTYNl = Intrinsics.areEqual(value, "/") ? CWlPQz9u.ivfTYNl() : CollectionsKt.toMutableList((Collection) StringsKt.split$default((CharSequence) value, new char[]{'/'}, false, 0, 6, (Object) null));
        }
        ujGBKKw.bsO5Vo(listIvfTYNl);
    }

    public static final String rjljd6i(UjGBKKw ujGBKKw) {
        Intrinsics.checkNotNullParameter(ujGBKKw, "<this>");
        StringBuilder sb2 = new StringBuilder();
        ECK8f.osx7Pl0E(sb2, ujGBKKw.oZ7qYn(), ujGBKKw.osx7Pl0E());
        return sb2.toString();
    }

    public static final void zDWsfFRp(Appendable appendable, String str, String str2) throws IOException {
        appendable.append(SFMiYa.COLON);
        appendable.append(str);
        appendable.append(str2);
    }

    public static final String zPJpxWz(List list) {
        if (list.isEmpty()) {
            return "";
        }
        if (list.size() == 1) {
            return ((CharSequence) CollectionsKt.first(list)).length() == 0 ? meAnPBps.HTlIInhEmMv : (String) CollectionsKt.first(list);
        }
        return CollectionsKt.joinToString$default(list, meAnPBps.HTlIInhEmMv, null, null, 0, null, null, 62, null);
    }
}
