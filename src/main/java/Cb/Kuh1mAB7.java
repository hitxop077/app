package Cb;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Kuh1mAB7 extends CpUzy {
    public abstract String baBvqf(String str, String str2);

    public final String gbFHS2(String nestedName) {
        Intrinsics.checkNotNullParameter(nestedName, "nestedName");
        String str = (String) wZvYQ();
        if (str == null) {
            str = "";
        }
        return baBvqf(str, nestedName);
    }

    @Override // Cb.CpUzy
    /* JADX INFO: renamed from: oFBLnx7, reason: merged with bridge method [inline-methods] */
    public final String akPTh9t(Ab.XbU7b xbU7b, int i10) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        return gbFHS2(zlPyDfl(xbU7b, i10));
    }

    public final String supclA() {
        return oqgjooY().isEmpty() ? "$" : CollectionsKt.joinToString$default(oqgjooY(), ".", "$.", null, 0, null, null, 60, null);
    }

    public String zlPyDfl(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return descriptor.osx7Pl0E(i10);
    }
}
