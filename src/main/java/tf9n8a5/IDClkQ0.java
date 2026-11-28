package tf9n8a5;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 tf9n8a5.IDClkQ0[], still in use, count: 1, list:
  (r0v1 tf9n8a5.IDClkQ0[]) from 0x0024: INVOKE (r0v1 tf9n8a5.IDClkQ0[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:37)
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
/* JADX INFO: loaded from: classes7.dex */
public final class IDClkQ0 {
    NONE,
    STALE,
    FRESH;

    static {
        EnumEntriesKt.enumEntries(iDClkQ0Arr);
    }

    public IDClkQ0() {
        super(str, i);
    }

    public static IDClkQ0 valueOf(String str) {
        return (IDClkQ0) Enum.valueOf(IDClkQ0.class, str);
    }

    public static IDClkQ0[] values() {
        return (IDClkQ0[]) jy5Wq.clone();
    }
}
