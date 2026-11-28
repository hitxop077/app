package Y7;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Y7.KpPYc30[], still in use, count: 1, list:
  (r0v1 Y7.KpPYc30[]) from 0x0024: INVOKE (r0v1 Y7.KpPYc30[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:37)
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
public final class KpPYc30 {
    /* JADX INFO: Fake field, exist only in values array */
    EF7("success"),
    /* JADX INFO: Fake field, exist only in values array */
    EF17("unSuccessful"),
    /* JADX INFO: Fake field, exist only in values array */
    EF27("failedToFetchUser");

    static {
        EnumEntriesKt.enumEntries(kpPYc30Arr);
    }

    public KpPYc30(String str) {
        super(str, i);
    }

    public static KpPYc30 valueOf(String str) {
        return (KpPYc30) Enum.valueOf(KpPYc30.class, str);
    }

    public static KpPYc30[] values() {
        return (KpPYc30[]) f530a.clone();
    }
}
