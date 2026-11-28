package p585t5;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 t5.ZKBAd[], still in use, count: 1, list:
  (r0v1 t5.ZKBAd[]) from 0x0030: INVOKE (r0v1 t5.ZKBAd[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:49)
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
public final class ZKBAd {
    /* JADX INFO: Fake field, exist only in values array */
    NO_INTEGRITY(0, ""),
    /* JADX INFO: Fake field, exist only in values array */
    MEETS_BASIC_INTEGRITY(1, "MEETS_BASIC_INTEGRITY"),
    /* JADX INFO: Fake field, exist only in values array */
    MEETS_DEVICE_INTEGRITY(2, "MEETS_DEVICE_INTEGRITY"),
    /* JADX INFO: Fake field, exist only in values array */
    MEETS_STRONG_INTEGRITY(3, "MEETS_STRONG_INTEGRITY"),
    /* JADX INFO: Fake field, exist only in values array */
    MEETS_VIRTUAL_INTEGRITY(4, "MEETS_VIRTUAL_INTEGRITY");

    static {
        EnumEntriesKt.enumEntries(zKBAdArr);
    }

    public ZKBAd(int i10, String str) {
        super(str, i);
    }

    public static ZKBAd valueOf(String str) {
        return (ZKBAd) Enum.valueOf(ZKBAd.class, str);
    }

    public static ZKBAd[] values() {
        return (ZKBAd[]) zzzipaaa.clone();
    }
}
