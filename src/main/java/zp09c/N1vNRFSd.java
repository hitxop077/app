package zp09c;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd extends Exception {
    public static final int ERROR_CODEC = 1;
    public static final int ERROR_UNKNOWN = 0;
    private final int mErrorType;

    public N1vNRFSd(int i10, String str, Throwable th2) {
        super(str, th2);
        this.mErrorType = i10;
    }

    public int getErrorType() {
        return this.mErrorType;
    }
}
