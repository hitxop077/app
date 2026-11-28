package com.paytmbank.networkmodule;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.paytmbank.networkmodule.I1KGSb0S[], still in use, count: 1, list:
  (r0v1 com.paytmbank.networkmodule.I1KGSb0S[]) from 0x0030: INVOKE (r0v1 com.paytmbank.networkmodule.I1KGSb0S[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:49)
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
public final class I1KGSb0S {
    SYSTEM,
    /* JADX INFO: Fake field, exist only in values array */
    IPV6_FIRST,
    /* JADX INFO: Fake field, exist only in values array */
    IPV4_FIRST,
    /* JADX INFO: Fake field, exist only in values array */
    IPV6_ONLY,
    /* JADX INFO: Fake field, exist only in values array */
    IPV4_ONLY;

    static {
        EnumEntriesKt.enumEntries(i1KGSb0SArr);
    }

    public I1KGSb0S() {
        super(str, i);
    }

    public static I1KGSb0S valueOf(String str) {
        return (I1KGSb0S) Enum.valueOf(I1KGSb0S.class, str);
    }

    public static I1KGSb0S[] values() {
        return (I1KGSb0S[]) f1898b.clone();
    }
}
