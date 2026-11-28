package Y7;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Y7.LksRT6[], still in use, count: 1, list:
  (r0v1 Y7.LksRT6[]) from 0x0024: INVOKE (r0v1 Y7.LksRT6[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:37)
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
public final class LksRT6 {
    /* JADX INFO: Fake field, exist only in values array */
    EF7("expired"),
    /* JADX INFO: Fake field, exist only in values array */
    EF17("found"),
    /* JADX INFO: Fake field, exist only in values array */
    EF27("not_exist");

    static {
        EnumEntriesKt.enumEntries(lksRT6Arr);
    }

    public LksRT6(String str) {
        super(str, i);
    }

    public static LksRT6 valueOf(String str) {
        return (LksRT6) Enum.valueOf(LksRT6.class, str);
    }

    public static LksRT6[] values() {
        return (LksRT6[]) f534a.clone();
    }
}
