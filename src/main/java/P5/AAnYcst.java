package P5;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 P5.AAnYcst[], still in use, count: 1, list:
  (r0v1 P5.AAnYcst[]) from 0x0056: INVOKE (r0v1 P5.AAnYcst[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:87)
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
public final class AAnYcst {
    UNSET,
    APP_LAUNCH,
    REBOOT_LAUNCH,
    LOGOUT,
    AUTH_BOTTOM_SHEET,
    FORCE,
    TRANSACTION,
    REMEDIATION;

    static {
        EnumEntriesKt.enumEntries(aAnYcstArr);
    }

    public AAnYcst() {
        super(str, i);
    }

    public static AAnYcst valueOf(String str) {
        return (AAnYcst) Enum.valueOf(AAnYcst.class, str);
    }

    public static AAnYcst[] values() {
        return (AAnYcst[]) zzzipaai.clone();
    }
}
