package L;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public @interface LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        DEFAULT,
        SIGNED,
        FIXED
    }

    MY3jR intEncoding() default MY3jR.DEFAULT;

    int tag();
}
