package C5;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 C5.RFQ3AA8[], still in use, count: 1, list:
  (r0v1 C5.RFQ3AA8[]) from 0x0042: INVOKE (r0v1 C5.RFQ3AA8[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:67)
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
public final class RFQ3AA8 {
    AAF,
    AAF_4,
    AAF_0,
    AAF_1,
    AAF_2,
    AAF_3;

    static {
        EnumEntriesKt.enumEntries(rfq3aa8Arr);
    }

    public RFQ3AA8() {
        super(str, i);
    }

    public static RFQ3AA8 valueOf(String str) {
        return (RFQ3AA8) Enum.valueOf(RFQ3AA8.class, str);
    }

    public static RFQ3AA8[] values() {
        return (RFQ3AA8[]) zzzipaag.clone();
    }
}
