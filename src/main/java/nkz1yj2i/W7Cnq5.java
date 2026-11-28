package nkz1yj2i;

import android.os.Build;
import androidx.camera.core.impl.DfHk7;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import kotlin.jvm.internal.LongCompanionObject;
import nuw20tz.BcXKTU;
import zp09c.IJQvNt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class W7Cnq5 {
    public final DfHk7 aXYSYCVY;
    public final CameraUseInconsistentTimebaseQuirk eLbhX59K;
    public final IJQvNt eszJ2B0a;
    public DfHk7 ivfTYNl;
    public long zDWsfFRp = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[DfHk7.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[DfHk7.REALTIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[DfHk7.UPTIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public W7Cnq5(IJQvNt iJQvNt, DfHk7 dfHk7, CameraUseInconsistentTimebaseQuirk cameraUseInconsistentTimebaseQuirk) {
        this.eszJ2B0a = iJQvNt;
        this.aXYSYCVY = dfHk7;
        this.eLbhX59K = cameraUseInconsistentTimebaseQuirk;
    }

    public long aXYSYCVY(long j10) {
        if (this.ivfTYNl == null) {
            this.ivfTYNl = ivfTYNl(j10);
        }
        int i10 = MY3jR.eszJ2B0a[this.ivfTYNl.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return j10;
            }
            throw new AssertionError("Unknown timebase: " + this.ivfTYNl);
        }
        if (this.zDWsfFRp == -1) {
            this.zDWsfFRp = eszJ2B0a();
            BcXKTU.eszJ2B0a("VideoTimebaseConverter", "mUptimeToRealtimeOffsetUs = " + this.zDWsfFRp);
        }
        return j10 - this.zDWsfFRp;
    }

    public final boolean eLbhX59K() {
        return this.eszJ2B0a.eszJ2B0a() - this.eszJ2B0a.aXYSYCVY() > 3000000;
    }

    public final long eszJ2B0a() {
        long j10 = LongCompanionObject.MAX_VALUE;
        long j11 = 0;
        for (int i10 = 0; i10 < 3; i10++) {
            long jAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
            long jEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
            long jAXYSYCVY2 = this.eszJ2B0a.aXYSYCVY();
            long j12 = jAXYSYCVY2 - jAXYSYCVY;
            if (i10 == 0 || j12 < j10) {
                j11 = jEszJ2B0a - ((jAXYSYCVY + jAXYSYCVY2) >> 1);
                j10 = j12;
            }
        }
        return Math.max(0L, j11);
    }

    public final DfHk7 ivfTYNl(long j10) {
        boolean z10;
        String str;
        if (this.eLbhX59K != null) {
            BcXKTU.q1ORKN("VideoTimebaseConverter", "CameraUseInconsistentTimebaseQuirk is enabled");
            z10 = false;
        } else {
            if (!eLbhX59K()) {
                return this.aXYSYCVY;
            }
            z10 = true;
        }
        DfHk7 dfHk7 = zDWsfFRp(j10) ? DfHk7.REALTIME : DfHk7.UPTIME;
        if (!z10 || dfHk7 == this.aXYSYCVY) {
            BcXKTU.eszJ2B0a("VideoTimebaseConverter", "Detect input timebase = " + dfHk7);
            return dfHk7;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            str = ", SOC: " + Build.SOC_MODEL;
        } else {
            str = "";
        }
        BcXKTU.eLbhX59K("VideoTimebaseConverter", String.format("Detected camera timebase inconsistent. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, Hardware: %s, API Level: %d%s].\nCamera timebase is inconsistent. The timebase reported by the camera is %s, but the actual timebase contained in the frame is detected as %s.", Build.MANUFACTURER, Build.MODEL, Build.HARDWARE, Integer.valueOf(i10), str, this.aXYSYCVY, dfHk7));
        return dfHk7;
    }

    public final boolean zDWsfFRp(long j10) {
        return Math.abs(j10 - this.eszJ2B0a.eszJ2B0a()) < Math.abs(j10 - this.eszJ2B0a.aXYSYCVY());
    }
}
