package androidx.compose.ui.input.pointer;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg {
    public long eszJ2B0a;
    public final SparseLongArray aXYSYCVY = new SparseLongArray();
    public final SparseBooleanArray eLbhX59K = new SparseBooleanArray();
    public final List zDWsfFRp = new ArrayList();
    public int ivfTYNl = -1;
    public int osx7Pl0E = -1;

    public final void aXYSYCVY(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 1) {
            return;
        }
        int toolType = motionEvent.getToolType(0);
        int source = motionEvent.getSource();
        if (toolType == this.ivfTYNl && source == this.osx7Pl0E) {
            return;
        }
        this.ivfTYNl = toolType;
        this.osx7Pl0E = source;
        this.eLbhX59K.clear();
        this.aXYSYCVY.clear();
    }

    public final boolean dUI84(MotionEvent motionEvent, int i10) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i11 = 0; i11 < pointerCount; i11++) {
            if (motionEvent.getPointerId(i11) == i10) {
                return true;
            }
        }
        return false;
    }

    public final AliKj1I eLbhX59K(MotionEvent motionEvent, QLaNltKD qLaNltKD) {
        int actionIndex;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3 || actionMasked == 4) {
            this.aXYSYCVY.clear();
            this.eLbhX59K.clear();
            return null;
        }
        aXYSYCVY(motionEvent);
        eszJ2B0a(motionEvent);
        boolean z10 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z11 = actionMasked == 8;
        if (z10) {
            this.eLbhX59K.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        if (actionMasked != 1) {
            actionIndex = actionMasked != 6 ? -1 : motionEvent.getActionIndex();
        } else {
            actionIndex = 0;
        }
        this.zDWsfFRp.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i10 = 0;
        while (i10 < pointerCount) {
            this.zDWsfFRp.add(zDWsfFRp(qLaNltKD, motionEvent, i10, (z10 || i10 == actionIndex || (z11 && motionEvent.getButtonState() == 0)) ? false : true));
            i10++;
        }
        oZ7qYn(motionEvent);
        return new AliKj1I(motionEvent.getEventTime(), this.zDWsfFRp, motionEvent);
    }

    public final void eszJ2B0a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked != 9) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            if (this.aXYSYCVY.indexOfKey(pointerId) < 0) {
                SparseLongArray sparseLongArray = this.aXYSYCVY;
                long j10 = this.eszJ2B0a;
                this.eszJ2B0a = 1 + j10;
                sparseLongArray.put(pointerId, j10);
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (this.aXYSYCVY.indexOfKey(pointerId2) < 0) {
            SparseLongArray sparseLongArray2 = this.aXYSYCVY;
            long j11 = this.eszJ2B0a;
            this.eszJ2B0a = 1 + j11;
            sparseLongArray2.put(pointerId2, j11);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.eLbhX59K.put(pointerId2, true);
            }
        }
    }

    public final void ivfTYNl(int i10) {
        this.eLbhX59K.delete(i10);
        this.aXYSYCVY.delete(i10);
    }

    public final void oZ7qYn(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!this.eLbhX59K.get(pointerId, false)) {
                this.aXYSYCVY.delete(pointerId);
                this.eLbhX59K.delete(pointerId);
            }
        }
        if (this.aXYSYCVY.size() > motionEvent.getPointerCount()) {
            for (int size = this.aXYSYCVY.size() - 1; -1 < size; size--) {
                int iKeyAt = this.aXYSYCVY.keyAt(size);
                if (!dUI84(motionEvent, iKeyAt)) {
                    this.aXYSYCVY.removeAt(size);
                    this.eLbhX59K.delete(iKeyAt);
                }
            }
        }
    }

    public final long osx7Pl0E(int i10) {
        long jValueAt;
        int iIndexOfKey = this.aXYSYCVY.indexOfKey(i10);
        if (iIndexOfKey >= 0) {
            jValueAt = this.aXYSYCVY.valueAt(iIndexOfKey);
        } else {
            jValueAt = this.eszJ2B0a;
            this.eszJ2B0a = 1 + jValueAt;
            this.aXYSYCVY.put(i10, jValueAt);
        }
        return RkdvoZ.aXYSYCVY(jValueAt);
    }

    public final ItX6BnZf zDWsfFRp(QLaNltKD qLaNltKD, MotionEvent motionEvent, int i10, boolean z10) {
        long jEImdmIyv;
        int iIvfTYNl;
        long jOsx7Pl0E = osx7Pl0E(motionEvent.getPointerId(i10));
        float pressure = motionEvent.getPressure(i10);
        long jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(motionEvent.getX(i10), motionEvent.getY(i10));
        long jDUI84 = fu36n3.W7Cnq5.dUI84(jEszJ2B0a, 0.0f, 0.0f, 3, null);
        if (i10 == 0) {
            jEImdmIyv = fu36n3.GU39Hcg.eszJ2B0a(motionEvent.getRawX(), motionEvent.getRawY());
            jEszJ2B0a = qLaNltKD.yxejkub(jEImdmIyv);
        } else if (Build.VERSION.SDK_INT >= 29) {
            jEImdmIyv = Lx1jI.eszJ2B0a.eszJ2B0a(motionEvent, i10);
            jEszJ2B0a = qLaNltKD.yxejkub(jEImdmIyv);
        } else {
            jEImdmIyv = qLaNltKD.eImdmIyv(jEszJ2B0a);
        }
        long j10 = jEImdmIyv;
        long j11 = jEszJ2B0a;
        int toolType = motionEvent.getToolType(i10);
        if (toolType == 0) {
            iIvfTYNl = O0DWnU.eszJ2B0a.ivfTYNl();
        } else if (toolType == 1) {
            iIvfTYNl = O0DWnU.eszJ2B0a.zDWsfFRp();
        } else if (toolType == 2) {
            iIvfTYNl = O0DWnU.eszJ2B0a.eLbhX59K();
        } else if (toolType != 3) {
            iIvfTYNl = toolType != 4 ? O0DWnU.eszJ2B0a.ivfTYNl() : O0DWnU.eszJ2B0a.eszJ2B0a();
        } else {
            iIvfTYNl = O0DWnU.eszJ2B0a.aXYSYCVY();
        }
        int i11 = iIvfTYNl;
        ArrayList arrayList = new ArrayList(motionEvent.getHistorySize());
        int historySize = motionEvent.getHistorySize();
        for (int i12 = 0; i12 < historySize; i12++) {
            float historicalX = motionEvent.getHistoricalX(i10, i12);
            float historicalY = motionEvent.getHistoricalY(i10, i12);
            if (!Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                long jEszJ2B0a2 = fu36n3.GU39Hcg.eszJ2B0a(historicalX, historicalY);
                arrayList.add(new N1vNRFSd(motionEvent.getHistoricalEventTime(i12), jEszJ2B0a2, jEszJ2B0a2, null));
            }
        }
        return new ItX6BnZf(jOsx7Pl0E, motionEvent.getEventTime(), j10, j11, z10, pressure, i11, this.eLbhX59K.get(motionEvent.getPointerId(i10), false), arrayList, motionEvent.getActionMasked() == 8 ? fu36n3.GU39Hcg.eszJ2B0a(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f) : fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K(), jDUI84, null);
    }
}
