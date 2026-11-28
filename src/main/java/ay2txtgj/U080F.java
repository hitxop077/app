package ay2txtgj;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class U080F extends IOException {

    @Deprecated
    public static final int POSITION_OUT_OF_RANGE = 2008;
    public final int reason;

    public U080F(int i10) {
        this.reason = i10;
    }

    public static boolean isCausedByPositionOutOfRange(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof U080F) && ((U080F) cause).reason == 2008) {
                return true;
            }
        }
        return false;
    }

    public U080F(Throwable th2, int i10) {
        super(th2);
        this.reason = i10;
    }

    public U080F(String str, int i10) {
        super(str);
        this.reason = i10;
    }

    public U080F(String str, Throwable th2, int i10) {
        super(str, th2);
        this.reason = i10;
    }
}
