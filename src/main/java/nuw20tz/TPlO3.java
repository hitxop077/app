package nuw20tz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class TPlO3 extends Exception {
    private final int mImageCaptureError;

    public TPlO3(int i10, String str, Throwable th2) {
        super(str, th2);
        this.mImageCaptureError = i10;
    }

    public int getImageCaptureError() {
        return this.mImageCaptureError;
    }
}
