package A5;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 A5.LNd998w[], still in use, count: 1, list:
  (r0v1 A5.LNd998w[]) from 0x002c: INVOKE (r0v1 A5.LNd998w[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:45)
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
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    CHECK_FRIDA_PIPES,
    CHECK_FRIDA_THREADS,
    /* JADX INFO: Fake field, exist only in values array */
    CHECK_MEMORY_TAMPERING,
    CHECK_FRIDA_WEBSOCKET;

    static {
        EnumEntriesKt.enumEntries(lNd998wArr);
    }

    public LNd998w() {
        super(str, i);
    }

    public static LNd998w valueOf(String str) {
        return (LNd998w) Enum.valueOf(LNd998w.class, str);
    }

    public static LNd998w[] values() {
        return (LNd998w[]) zzzipaad.clone();
    }
}
