package nuw20tz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class XR9Xco extends Exception {
    public static final int CAMERA_DISABLED = 1;
    public static final int CAMERA_DISCONNECTED = 2;
    public static final int CAMERA_ERROR = 3;
    public static final int CAMERA_IN_USE = 4;
    public static final int CAMERA_MAX_IN_USE = 5;
    public static final int CAMERA_UNAVAILABLE_DO_NOT_DISTURB = 6;
    public static final int CAMERA_UNKNOWN_ERROR = 0;
    private final int mReason;

    public XR9Xco(int i10) {
        this.mReason = i10;
    }

    public int getReason() {
        return this.mReason;
    }

    public XR9Xco(int i10, String str) {
        super(str);
        this.mReason = i10;
    }

    public XR9Xco(int i10, String str, Throwable th2) {
        super(str, th2);
        this.mReason = i10;
    }

    public XR9Xco(int i10, Throwable th2) {
        super(th2);
        this.mReason = i10;
    }
}
