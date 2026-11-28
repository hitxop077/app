package C5;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 C5.Gyx10a[], still in use, count: 1, list:
  (r0v1 C5.Gyx10a[]) from 0x001e: INVOKE (r0v1 C5.Gyx10a[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:31)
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
/* JADX INFO: loaded from: classes9.dex */
public final class Gyx10a {
    /* JADX INFO: Fake field, exist only in values array */
    CACHED_TTL,
    /* JADX INFO: Fake field, exist only in values array */
    CACHED_EXCEPTION,
    /* JADX INFO: Fake field, exist only in values array */
    FRESH;

    static {
        EnumEntriesKt.enumEntries(gyx10aArr);
    }

    public Gyx10a() {
        super(str, i);
    }

    public static Gyx10a valueOf(String str) {
        return (Gyx10a) Enum.valueOf(Gyx10a.class, str);
    }

    public static Gyx10a[] values() {
        return (Gyx10a[]) zzzipaaa.clone();
    }
}
