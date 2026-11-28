package M8;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 M8.UvR31Td[], still in use, count: 1, list:
  (r0v1 M8.UvR31Td[]) from 0x0042: INVOKE (r0v1 M8.UvR31Td[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:67)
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
public final class UvR31Td {
    PPBL_UPI_RUPAY,
    PPBL_UPI,
    PPBL,
    PPBL_COLORED,
    PPBL_PAYTM_COLORED,
    PAYTM_COLORED;

    static {
        EnumEntriesKt.enumEntries(uvR31TdArr);
    }

    public UvR31Td() {
        super(str, i);
    }

    public static UvR31Td valueOf(String str) {
        return (UvR31Td) Enum.valueOf(UvR31Td.class, str);
    }

    public static UvR31Td[] values() {
        return (UvR31Td[]) f404g.clone();
    }
}
