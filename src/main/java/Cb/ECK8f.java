package Cb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class ECK8f extends IvVqPzQ {
    public abstract String akPTh9t(String str, String str2);

    public final String dhljW(String nestedName) {
        Intrinsics.checkNotNullParameter(nestedName, "nestedName");
        String str = (String) bzHsCEa();
        if (str == null) {
            str = "";
        }
        return akPTh9t(str, nestedName);
    }

    @Override // Cb.IvVqPzQ
    /* JADX INFO: renamed from: htsFy, reason: merged with bridge method [inline-methods] */
    public final String jNLC3lHE(Ab.XbU7b xbU7b, int i10) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        return dhljW(oqgjooY(xbU7b, i10));
    }

    public abstract String oqgjooY(Ab.XbU7b xbU7b, int i10);
}
