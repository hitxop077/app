package J0;

import android.os.SystemClock;
import com.paytm.sprint.sdk.SprintConfig;
import f5zilcb.VVpVRy;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public static final f5zilcb.W7Cnq5 eLbhX59K = new f5zilcb.W7Cnq5("StreamingFormatChecker", "");
    public final LinkedList eszJ2B0a = new LinkedList();
    public long aXYSYCVY = -1;

    public void eszJ2B0a(I0.MY3jR mY3jR) {
        if (mY3jR.oZ7qYn() != -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.eszJ2B0a.add(Long.valueOf(jElapsedRealtime));
        if (this.eszJ2B0a.size() > 5) {
            this.eszJ2B0a.removeFirst();
        }
        if (this.eszJ2B0a.size() != 5 || jElapsedRealtime - ((Long) VVpVRy.uTIfLNK0((Long) this.eszJ2B0a.peekFirst())).longValue() >= SprintConfig.DEFAULT_CACHE_TIMEOUT) {
            return;
        }
        long j10 = this.aXYSYCVY;
        if (j10 == -1 || jElapsedRealtime - j10 >= TimeUnit.SECONDS.toMillis(5L)) {
            this.aXYSYCVY = jElapsedRealtime;
            eLbhX59K.dUI84("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
        }
    }
}
