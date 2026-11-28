package wtq3v5k;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 wtq3v5k.AAnYcst, still in use, count: 1, list:
  (r0v0 wtq3v5k.AAnYcst) from 0x001a: SPUT (r0v0 wtq3v5k.AAnYcst) (LINE:27) wtq3v5k.AAnYcst.DEFAULT wtq3v5k.AAnYcst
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
    PREFER_ARGB_8888,
    PREFER_RGB_565;

    public static final AAnYcst DEFAULT = new AAnYcst();

    static {
    }

    private AAnYcst() {
        super(str, i);
    }

    public static AAnYcst valueOf(String str) {
        return (AAnYcst) Enum.valueOf(AAnYcst.class, str);
    }

    public static AAnYcst[] values() {
        return (AAnYcst[]) $VALUES.clone();
    }
}
