package tf9n8a5;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 tf9n8a5.RkdvoZ[], still in use, count: 1, list:
  (r0v1 tf9n8a5.RkdvoZ[]) from 0x0056: INVOKE (r0v1 tf9n8a5.RkdvoZ[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)] (LINE:87)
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
/* JADX INFO: loaded from: classes7.dex */
public final class RkdvoZ {
    VALIDATED("online", true, true),
    NOT_VALIDATED("notValidated", true, false),
    CAPTIVE_PORTAL("captivePortal", true, false),
    NO_INTERNET_CAPABILITY("noInternetCapability", false, false),
    NO_DEFAULT_NETWORK("noDefaultNetwork", false, false),
    UNREADABLE("unreadable", false, false);

    public static final ZTkvew3 jy5Wq;
    public final String ihueSqAL;
    public final boolean yDLVZ;
    public final boolean zhrt;

    static {
        EnumEntriesKt.enumEntries(rkdvoZArr);
        jy5Wq = new ZTkvew3();
    }

    public RkdvoZ(String str, boolean z10, boolean z11) {
        super(str, i);
        this.ihueSqAL = str;
        this.zhrt = z10;
        this.yDLVZ = z11;
    }

    public static RkdvoZ valueOf(String str) {
        return (RkdvoZ) Enum.valueOf(RkdvoZ.class, str);
    }

    public static RkdvoZ[] values() {
        return (RkdvoZ[]) trFkvRJ.clone();
    }
}
