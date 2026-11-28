package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum Lx1jI {
    UNSET('0'),
    REMOTE_DEFAULT('1'),
    REMOTE_DELEGATION('2'),
    MANIFEST('3'),
    INITIALIZATION('4'),
    API('5'),
    CHILD_ACCOUNT('6'),
    TCF('7'),
    REMOTE_ENFORCED_DEFAULT('8'),
    FAILSAFE('9');

    private final char zzl;

    Lx1jI(char c10) {
        this.zzl = c10;
    }

    public static Lx1jI zza(char c10) {
        for (Lx1jI lx1jI : values()) {
            if (lx1jI.zzl == c10) {
                return lx1jI;
            }
        }
        return UNSET;
    }
}
