package ypmo8tp;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JQAVH {
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public abstract SparseIntArray[] aXYSYCVY();

        public abstract SparseIntArray[] eLbhX59K(Activity activity);

        public abstract void eszJ2B0a(Activity activity);

        public abstract SparseIntArray[] ivfTYNl();

        public abstract SparseIntArray[] zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends AAnYcst {
        public static HandlerThread ivfTYNl;
        public static Handler osx7Pl0E;
        public int eszJ2B0a;
        public SparseIntArray[] aXYSYCVY = new SparseIntArray[9];
        public final ArrayList eLbhX59K = new ArrayList();
        public Window.OnFrameMetricsAvailableListener zDWsfFRp = new WindowOnFrameMetricsAvailableListenerC2367MY3jR();

        /* JADX INFO: renamed from: ypmo8tp.JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class WindowOnFrameMetricsAvailableListenerC2367MY3jR implements Window.OnFrameMetricsAvailableListener {
            public WindowOnFrameMetricsAvailableListenerC2367MY3jR() {
            }

            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i10) {
                MY3jR mY3jR = MY3jR.this;
                if ((mY3jR.eszJ2B0a & 1) != 0) {
                    mY3jR.osx7Pl0E(mY3jR.aXYSYCVY[0], frameMetrics.getMetric(8));
                }
                MY3jR mY3jR2 = MY3jR.this;
                if ((mY3jR2.eszJ2B0a & 2) != 0) {
                    mY3jR2.osx7Pl0E(mY3jR2.aXYSYCVY[1], frameMetrics.getMetric(1));
                }
                MY3jR mY3jR3 = MY3jR.this;
                if ((mY3jR3.eszJ2B0a & 4) != 0) {
                    mY3jR3.osx7Pl0E(mY3jR3.aXYSYCVY[2], frameMetrics.getMetric(3));
                }
                MY3jR mY3jR4 = MY3jR.this;
                if ((mY3jR4.eszJ2B0a & 8) != 0) {
                    mY3jR4.osx7Pl0E(mY3jR4.aXYSYCVY[3], frameMetrics.getMetric(4));
                }
                MY3jR mY3jR5 = MY3jR.this;
                if ((mY3jR5.eszJ2B0a & 16) != 0) {
                    mY3jR5.osx7Pl0E(mY3jR5.aXYSYCVY[4], frameMetrics.getMetric(5));
                }
                MY3jR mY3jR6 = MY3jR.this;
                if ((mY3jR6.eszJ2B0a & 64) != 0) {
                    mY3jR6.osx7Pl0E(mY3jR6.aXYSYCVY[6], frameMetrics.getMetric(7));
                }
                MY3jR mY3jR7 = MY3jR.this;
                if ((mY3jR7.eszJ2B0a & 32) != 0) {
                    mY3jR7.osx7Pl0E(mY3jR7.aXYSYCVY[5], frameMetrics.getMetric(6));
                }
                MY3jR mY3jR8 = MY3jR.this;
                if ((mY3jR8.eszJ2B0a & 128) != 0) {
                    mY3jR8.osx7Pl0E(mY3jR8.aXYSYCVY[7], frameMetrics.getMetric(0));
                }
                MY3jR mY3jR9 = MY3jR.this;
                if ((mY3jR9.eszJ2B0a & 256) != 0) {
                    mY3jR9.osx7Pl0E(mY3jR9.aXYSYCVY[8], frameMetrics.getMetric(2));
                }
            }
        }

        public MY3jR(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // ypmo8tp.JQAVH.AAnYcst
        public SparseIntArray[] aXYSYCVY() {
            return this.aXYSYCVY;
        }

        @Override // ypmo8tp.JQAVH.AAnYcst
        public SparseIntArray[] eLbhX59K(Activity activity) {
            for (WeakReference weakReference : this.eLbhX59K) {
                if (weakReference.get() == activity) {
                    this.eLbhX59K.remove(weakReference);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.zDWsfFRp);
            return this.aXYSYCVY;
        }

        @Override // ypmo8tp.JQAVH.AAnYcst
        public void eszJ2B0a(Activity activity) {
            if (ivfTYNl == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                ivfTYNl = handlerThread;
                handlerThread.start();
                osx7Pl0E = new Handler(ivfTYNl.getLooper());
            }
            for (int i10 = 0; i10 <= 8; i10++) {
                SparseIntArray[] sparseIntArrayArr = this.aXYSYCVY;
                if (sparseIntArrayArr[i10] == null && (this.eszJ2B0a & (1 << i10)) != 0) {
                    sparseIntArrayArr[i10] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.zDWsfFRp, osx7Pl0E);
            this.eLbhX59K.add(new WeakReference(activity));
        }

        @Override // ypmo8tp.JQAVH.AAnYcst
        public SparseIntArray[] ivfTYNl() {
            for (int size = this.eLbhX59K.size() - 1; size >= 0; size--) {
                WeakReference weakReference = (WeakReference) this.eLbhX59K.get(size);
                Activity activity = (Activity) weakReference.get();
                if (weakReference.get() != null) {
                    activity.getWindow().removeOnFrameMetricsAvailableListener(this.zDWsfFRp);
                    this.eLbhX59K.remove(size);
                }
            }
            return this.aXYSYCVY;
        }

        public void osx7Pl0E(SparseIntArray sparseIntArray, long j10) {
            if (sparseIntArray != null) {
                int i10 = (int) ((500000 + j10) / 1000000);
                if (j10 >= 0) {
                    sparseIntArray.put(i10, sparseIntArray.get(i10) + 1);
                }
            }
        }

        @Override // ypmo8tp.JQAVH.AAnYcst
        public SparseIntArray[] zDWsfFRp() {
            SparseIntArray[] sparseIntArrayArr = this.aXYSYCVY;
            this.aXYSYCVY = new SparseIntArray[9];
            return sparseIntArrayArr;
        }
    }

    public JQAVH() {
        this(1);
    }

    public SparseIntArray[] aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public SparseIntArray[] eLbhX59K(Activity activity) {
        return this.eszJ2B0a.eLbhX59K(activity);
    }

    public void eszJ2B0a(Activity activity) {
        this.eszJ2B0a.eszJ2B0a(activity);
    }

    public SparseIntArray[] ivfTYNl() {
        return this.eszJ2B0a.ivfTYNl();
    }

    public SparseIntArray[] zDWsfFRp() {
        return this.eszJ2B0a.zDWsfFRp();
    }

    public JQAVH(int i10) {
        this.eszJ2B0a = new MY3jR(i10);
    }
}
