package N5;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 N5.MY3jR[], still in use, count: 1, list:
  (r0v1 N5.MY3jR[]) from 0x002a: INVOKE (r0v1 N5.MY3jR[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:43)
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
public final class MY3jR {
    WIRED("wired"),
    WIRELESS("wireless"),
    OTHER(StateTabSnapshotBuilder.GROUP_OTHER);

    public final String zzzipaaa;

    static {
        EnumEntriesKt.enumEntries(mY3jRArr);
    }

    public MY3jR(String str) {
        super(str, i);
        this.zzzipaaa = str;
    }

    public static MY3jR valueOf(String str) {
        return (MY3jR) Enum.valueOf(MY3jR.class, str);
    }

    public static MY3jR[] values() {
        return (MY3jR[]) zzzipaae.clone();
    }
}
