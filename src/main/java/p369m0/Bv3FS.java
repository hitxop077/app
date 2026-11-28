package p369m0;

import p183g.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Bv3FS extends VVpVRy {
    private final MY3jR code;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public enum MY3jR {
        UNKNOWN(0),
        CONFIG_UPDATE_STREAM_ERROR(1),
        CONFIG_UPDATE_MESSAGE_INVALID(2),
        CONFIG_UPDATE_NOT_FETCHED(3),
        CONFIG_UPDATE_UNAVAILABLE(4);

        private final int value;

        MY3jR(int i10) {
            this.value = i10;
        }

        public int value() {
            return this.value;
        }
    }

    public Bv3FS(String str) {
        super(str);
        this.code = MY3jR.UNKNOWN;
    }

    public MY3jR getCode() {
        return this.code;
    }

    public Bv3FS(String str, Throwable th2) {
        super(str, th2);
        this.code = MY3jR.UNKNOWN;
    }

    public Bv3FS(String str, MY3jR mY3jR) {
        super(str);
        this.code = mY3jR;
    }

    public Bv3FS(String str, Throwable th2, MY3jR mY3jR) {
        super(str, th2);
        this.code = mY3jR;
    }
}
