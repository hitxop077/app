package Y7;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Y7.GU39Hcg[], still in use, count: 1, list:
  (r0v1 Y7.GU39Hcg[]) from 0x0056: INVOKE (r0v1 Y7.GU39Hcg[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:87)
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
public final class GU39Hcg {
    /* JADX INFO: Fake field, exist only in values array */
    FIVE_MINUTES(5L),
    /* JADX INFO: Fake field, exist only in values array */
    TEN_MINUTES(10L),
    /* JADX INFO: Fake field, exist only in values array */
    FIFTEEN_MINUTES(15L),
    /* JADX INFO: Fake field, exist only in values array */
    THIRTY_MINUTES(30L),
    /* JADX INFO: Fake field, exist only in values array */
    SIXTY_MINUTES(60L),
    /* JADX INFO: Fake field, exist only in values array */
    ONE_DAY(1440L),
    /* JADX INFO: Fake field, exist only in values array */
    TWO_DAY(2880L),
    /* JADX INFO: Fake field, exist only in values array */
    NO_INTERVAL(-1L);

    static {
        EnumEntriesKt.enumEntries(gU39HcgArr);
    }

    public GU39Hcg(long j10) {
        super(str, i);
    }

    public static GU39Hcg valueOf(String str) {
        return (GU39Hcg) Enum.valueOf(GU39Hcg.class, str);
    }

    public static GU39Hcg[] values() {
        return (GU39Hcg[]) f516a.clone();
    }
}
