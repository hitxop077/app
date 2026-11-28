package com.paytmbank.networkmodule;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.paytmbank.networkmodule.FtRxP0tp[], still in use, count: 1, list:
  (r0v1 com.paytmbank.networkmodule.FtRxP0tp[]) from 0x000b: INVOKE (r0v1 com.paytmbank.networkmodule.FtRxP0tp[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:12)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class FtRxP0tp {
    /* JADX INFO: Fake field, exist only in values array */
    SIGNAL_SDK;

    static {
        EnumEntriesKt.enumEntries(ftRxP0tpArr);
    }

    public FtRxP0tp() {
        super("SIGNAL_SDK", 0);
    }

    public static FtRxP0tp valueOf(String str) {
        return (FtRxP0tp) Enum.valueOf(FtRxP0tp.class, str);
    }

    public static FtRxP0tp[] values() {
        return (FtRxP0tp[]) f1887a.clone();
    }
}
