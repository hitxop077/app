package C1;

/* JADX INFO: loaded from: classes8.dex */
public enum Lx1jI {
    NATIVE(p497q7.SFMiYa.NATIVE),
    JAVASCRIPT("javascript"),
    NONE("none");

    private final String owner;

    Lx1jI(String str) {
        this.owner = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.owner;
    }
}
