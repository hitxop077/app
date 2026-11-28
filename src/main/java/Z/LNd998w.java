package Z;

import android.app.Activity;
import android.os.Build;
import android.util.SparseIntArray;
import androidx.fragment.app.Fragment;
import com.google.firebase.perf.util.W7Cnq5;
import java.util.HashMap;
import java.util.Map;
import p123e0.XbU7b;
import ypmo8tp.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public static final p094d0.MY3jR ivfTYNl = p094d0.MY3jR.ivfTYNl();
    public final JQAVH aXYSYCVY;
    public final Map eLbhX59K;
    public final Activity eszJ2B0a;
    public boolean zDWsfFRp;

    public LNd998w(Activity activity) {
        this(activity, new JQAVH(), new HashMap());
    }

    public static boolean eszJ2B0a() {
        return true;
    }

    public final W7Cnq5 aXYSYCVY() {
        if (!this.zDWsfFRp) {
            ivfTYNl.eszJ2B0a("No recording has been started.");
            return W7Cnq5.eszJ2B0a();
        }
        SparseIntArray[] sparseIntArrayArrAXYSYCVY = this.aXYSYCVY.aXYSYCVY();
        if (sparseIntArrayArrAXYSYCVY == null) {
            ivfTYNl.eszJ2B0a("FrameMetricsAggregator.mMetrics is uninitialized.");
            return W7Cnq5.eszJ2B0a();
        }
        if (sparseIntArrayArrAXYSYCVY[0] != null) {
            return W7Cnq5.ivfTYNl(XbU7b.eszJ2B0a(sparseIntArrayArrAXYSYCVY));
        }
        ivfTYNl.eszJ2B0a("FrameMetricsAggregator.mMetrics[TOTAL_INDEX] is uninitialized.");
        return W7Cnq5.eszJ2B0a();
    }

    public void eLbhX59K() {
        if (this.zDWsfFRp) {
            ivfTYNl.aXYSYCVY("FrameMetricsAggregator is already recording %s", this.eszJ2B0a.getClass().getSimpleName());
        } else {
            this.aXYSYCVY.eszJ2B0a(this.eszJ2B0a);
            this.zDWsfFRp = true;
        }
    }

    public W7Cnq5 ivfTYNl() {
        if (!this.zDWsfFRp) {
            ivfTYNl.eszJ2B0a("Cannot stop because no recording was started");
            return W7Cnq5.eszJ2B0a();
        }
        if (!this.eLbhX59K.isEmpty()) {
            ivfTYNl.eszJ2B0a("Sub-recordings are still ongoing! Sub-recordings should be stopped first before stopping Activity screen trace.");
            this.eLbhX59K.clear();
        }
        W7Cnq5 w7Cnq5AXYSYCVY = aXYSYCVY();
        try {
            this.aXYSYCVY.eLbhX59K(this.eszJ2B0a);
        } catch (IllegalArgumentException | NullPointerException e10) {
            if ((e10 instanceof NullPointerException) && Build.VERSION.SDK_INT > 28) {
                throw e10;
            }
            ivfTYNl.qLLw0g("View not hardware accelerated. Unable to collect FrameMetrics. %s", e10.toString());
            w7Cnq5AXYSYCVY = W7Cnq5.eszJ2B0a();
        }
        this.aXYSYCVY.zDWsfFRp();
        this.zDWsfFRp = false;
        return w7Cnq5AXYSYCVY;
    }

    public W7Cnq5 osx7Pl0E(Fragment fragment) {
        if (!this.zDWsfFRp) {
            ivfTYNl.eszJ2B0a("Cannot stop sub-recording because FrameMetricsAggregator is not recording");
            return W7Cnq5.eszJ2B0a();
        }
        if (!this.eLbhX59K.containsKey(fragment)) {
            ivfTYNl.aXYSYCVY("Sub-recording associated with key %s was not started or does not exist", fragment.getClass().getSimpleName());
            return W7Cnq5.eszJ2B0a();
        }
        XbU7b.MY3jR mY3jR = (XbU7b.MY3jR) this.eLbhX59K.remove(fragment);
        W7Cnq5 w7Cnq5AXYSYCVY = aXYSYCVY();
        if (w7Cnq5AXYSYCVY.zDWsfFRp()) {
            return W7Cnq5.ivfTYNl(((XbU7b.MY3jR) w7Cnq5AXYSYCVY.eLbhX59K()).eszJ2B0a(mY3jR));
        }
        ivfTYNl.aXYSYCVY("stopFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
        return W7Cnq5.eszJ2B0a();
    }

    public void zDWsfFRp(Fragment fragment) {
        if (!this.zDWsfFRp) {
            ivfTYNl.eszJ2B0a("Cannot start sub-recording because FrameMetricsAggregator is not recording");
            return;
        }
        if (this.eLbhX59K.containsKey(fragment)) {
            ivfTYNl.aXYSYCVY("Cannot start sub-recording because one is already ongoing with the key %s", fragment.getClass().getSimpleName());
            return;
        }
        W7Cnq5 w7Cnq5AXYSYCVY = aXYSYCVY();
        if (w7Cnq5AXYSYCVY.zDWsfFRp()) {
            this.eLbhX59K.put(fragment, (XbU7b.MY3jR) w7Cnq5AXYSYCVY.eLbhX59K());
        } else {
            ivfTYNl.aXYSYCVY("startFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
        }
    }

    public LNd998w(Activity activity, JQAVH jqavh, Map map) {
        this.zDWsfFRp = false;
        this.eszJ2B0a = activity;
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = map;
    }
}
