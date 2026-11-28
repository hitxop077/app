package p585t5;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 t5.GMtmhHQ[], still in use, count: 1, list:
  (r0v1 t5.GMtmhHQ[]) from 0x0026: INVOKE (r0v1 t5.GMtmhHQ[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:39)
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
public final class GMtmhHQ {
    /* JADX INFO: Fake field, exist only in values array */
    UNEVALUATED(0),
    /* JADX INFO: Fake field, exist only in values array */
    SAFETYNET(1),
    /* JADX INFO: Fake field, exist only in values array */
    NATIVE(2),
    /* JADX INFO: Fake field, exist only in values array */
    INTEGRITY(3);

    static {
        EnumEntriesKt.enumEntries(gMtmhHQArr);
    }

    public GMtmhHQ(int i10) {
        super(str, i);
    }

    public static GMtmhHQ valueOf(String str) {
        return (GMtmhHQ) Enum.valueOf(GMtmhHQ.class, str);
    }

    public static GMtmhHQ[] values() {
        return (GMtmhHQ[]) zzzipaaa.clone();
    }
}
