package p669w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum EY5bX {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);


    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f4185id;

    EY5bX(int i10) {
        this.f4185id = i10;
    }

    public static EY5bX determineFrom(String str) {
        return str != null ? APP_STORE : DEVELOPER;
    }

    public int getId() {
        return this.f4185id;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.f4185id);
    }
}
