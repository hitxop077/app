package zy642j;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn extends Exception {
    public static final int REASON_INSTANTIATION_ERROR = 2;
    public static final int REASON_UNSUPPORTED_SCHEME = 1;
    public final int reason;

    public IMpOqqn(int i10) {
        this.reason = i10;
    }

    public IMpOqqn(int i10, Exception exc) {
        super(exc);
        this.reason = i10;
    }
}
