package Z9;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.SystemClock;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Result;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AZpXlk8 implements SensorEventListener {
    public final /* synthetic */ Sensor dNE3s;
    public boolean fdmP9GD;
    public int gmzPK;
    public final /* synthetic */ Handler i2VlO;
    public final /* synthetic */ SensorManager pz7TsV;
    public final /* synthetic */ kotlinx.coroutines.VI3TfJlk zigsCJW;
    public final double[] njNibPNp = new double[3];
    public final double[] vo5p9AUA = new double[3];
    public final HashSet zYD7SXW6 = new HashSet();
    public final long xINpNt2d = SystemClock.elapsedRealtime();
    public final VVpVRy vskcqLTQ = new VVpVRy(this);

    public AZpXlk8(SensorManager sensorManager, Sensor sensor, Handler handler, kotlinx.coroutines.VI3TfJlk vI3TfJlk) {
        this.pz7TsV = sensorManager;
        this.dNE3s = sensor;
        this.i2VlO = handler;
        this.zigsCJW = vI3TfJlk;
    }

    public final synchronized void aXYSYCVY(String str) {
        if (!this.fdmP9GD) {
            this.fdmP9GD = true;
            try {
                this.i2VlO.removeCallbacks(this.vskcqLTQ);
            } catch (Throwable unused) {
            }
            try {
                this.pz7TsV.unregisterListener(this);
            } catch (Throwable unused2) {
            }
            if (this.zigsCJW.isActive()) {
                this.zigsCJW.resumeWith(Result.m429constructorimpl(str));
            }
        }
    }

    public final String eLbhX59K() {
        if (this.gmzPK < 16 || this.zYD7SXW6.size() > 1) {
            return null;
        }
        Iterable intRange = new IntRange(0, 2);
        if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
            Iterator it2 = intRange.iterator();
            while (it2.hasNext()) {
                int iNextInt = ((IntIterator) it2).nextInt();
                int i10 = this.gmzPK;
                if ((i10 > 1 ? RangesKt.coerceAtLeast(this.vo5p9AUA[iNextInt] / ((double) (i10 - 1)), 0.0d) : 0.0d) != 0.0d) {
                    return null;
                }
            }
        }
        return "accelerometer: constant sensor output over " + this.gmzPK + " samples (distinct=" + this.zYD7SXW6.size() + ", variance=0)";
    }

    public final void eszJ2B0a() {
        boolean zRegisterListener;
        try {
            zRegisterListener = this.pz7TsV.registerListener(this, this.dNE3s, 1, this.i2VlO);
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th2.getMessage();
            logUtil.getClass();
            zRegisterListener = false;
        }
        if (zRegisterListener) {
            this.i2VlO.postDelayed(this.vskcqLTQ, 4000L);
        } else {
            aXYSYCVY(null);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent e10) {
        float[] fArr;
        Intrinsics.checkNotNullParameter(e10, "e");
        if (this.fdmP9GD || (fArr = e10.values) == null || fArr.length < 3) {
            return;
        }
        int i10 = this.gmzPK + 1;
        for (int i11 = 0; i11 < 3; i11++) {
            double d10 = fArr[i11];
            double[] dArr = this.njNibPNp;
            double d11 = dArr[i11];
            double d12 = d10 - d11;
            double d13 = (d12 / ((double) i10)) + d11;
            dArr[i11] = d13;
            double[] dArr2 = this.vo5p9AUA;
            dArr2[i11] = ((d10 - d13) * d12) + dArr2[i11];
        }
        this.gmzPK = i10;
        this.zYD7SXW6.add(fArr[0] + "," + fArr[1] + "," + fArr[2]);
        if (this.zYD7SXW6.size() > 1) {
            aXYSYCVY(null);
        } else {
            if (this.gmzPK < 16 || SystemClock.elapsedRealtime() - this.xINpNt2d < 1200) {
                return;
            }
            aXYSYCVY(eLbhX59K());
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
