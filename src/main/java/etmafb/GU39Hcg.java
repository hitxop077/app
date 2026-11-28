package etmafb;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg extends HicDZW {
    public String oZ7qYn = null;
    public int rjljd6i = LNd998w.osx7Pl0E;
    public int zPJpxWz = 0;
    public float qLLw0g = Float.NaN;
    public float q1ORKN = Float.NaN;
    public float uTIfLNK0 = Float.NaN;
    public float uYRSwDm = Float.NaN;
    public float yxejkub = Float.NaN;
    public float mTWLV = Float.NaN;
    public int rJCQt16 = 0;
    public float jAM6dcNA = Float.NaN;
    public float rtsRj = Float.NaN;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static SparseIntArray eszJ2B0a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            eszJ2B0a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.XbU7b.KeyPosition_motionTarget, 1);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyPosition_framePosition, 2);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyPosition_transitionEasing, 3);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyPosition_curveFit, 4);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyPosition_drawPath, 5);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyPosition_percentX, 6);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyPosition_percentY, 7);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyPosition_keyPositionType, 9);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyPosition_sizePercent, 8);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyPosition_percentWidth, 11);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyPosition_percentHeight, 12);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyPosition_pathMotionArc, 10);
        }

        public static void aXYSYCVY(GU39Hcg gU39Hcg, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (eszJ2B0a.get(index)) {
                    case 1:
                        if (MotionLayout.cb8NZGY) {
                            int resourceId = typedArray.getResourceId(index, gU39Hcg.aXYSYCVY);
                            gU39Hcg.aXYSYCVY = resourceId;
                            if (resourceId == -1) {
                                gU39Hcg.eLbhX59K = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            gU39Hcg.eLbhX59K = typedArray.getString(index);
                        } else {
                            gU39Hcg.aXYSYCVY = typedArray.getResourceId(index, gU39Hcg.aXYSYCVY);
                        }
                        break;
                    case 2:
                        gU39Hcg.eszJ2B0a = typedArray.getInt(index, gU39Hcg.eszJ2B0a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            gU39Hcg.oZ7qYn = typedArray.getString(index);
                        } else {
                            gU39Hcg.oZ7qYn = gyka8qtx.RFQ3AA8.eLbhX59K[typedArray.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        gU39Hcg.dUI84 = typedArray.getInteger(index, gU39Hcg.dUI84);
                        break;
                    case 5:
                        gU39Hcg.zPJpxWz = typedArray.getInt(index, gU39Hcg.zPJpxWz);
                        break;
                    case 6:
                        gU39Hcg.uTIfLNK0 = typedArray.getFloat(index, gU39Hcg.uTIfLNK0);
                        break;
                    case 7:
                        gU39Hcg.uYRSwDm = typedArray.getFloat(index, gU39Hcg.uYRSwDm);
                        break;
                    case 8:
                        float f10 = typedArray.getFloat(index, gU39Hcg.q1ORKN);
                        gU39Hcg.qLLw0g = f10;
                        gU39Hcg.q1ORKN = f10;
                        break;
                    case 9:
                        gU39Hcg.rJCQt16 = typedArray.getInt(index, gU39Hcg.rJCQt16);
                        break;
                    case 10:
                        gU39Hcg.rjljd6i = typedArray.getInt(index, gU39Hcg.rjljd6i);
                        break;
                    case 11:
                        gU39Hcg.qLLw0g = typedArray.getFloat(index, gU39Hcg.qLLw0g);
                        break;
                    case 12:
                        gU39Hcg.q1ORKN = typedArray.getFloat(index, gU39Hcg.q1ORKN);
                        break;
                    default:
                        Integer.toHexString(index);
                        eszJ2B0a.get(index);
                        break;
                }
            }
            int i11 = gU39Hcg.eszJ2B0a;
        }
    }

    public GU39Hcg() {
        this.zDWsfFRp = 2;
    }

    @Override // etmafb.LNd998w
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LNd998w clone() {
        return new GU39Hcg().eLbhX59K(this);
    }

    @Override // etmafb.LNd998w
    public LNd998w eLbhX59K(LNd998w lNd998w) {
        super.eLbhX59K(lNd998w);
        GU39Hcg gU39Hcg = (GU39Hcg) lNd998w;
        this.oZ7qYn = gU39Hcg.oZ7qYn;
        this.rjljd6i = gU39Hcg.rjljd6i;
        this.zPJpxWz = gU39Hcg.zPJpxWz;
        this.qLLw0g = gU39Hcg.qLLw0g;
        this.q1ORKN = Float.NaN;
        this.uTIfLNK0 = gU39Hcg.uTIfLNK0;
        this.uYRSwDm = gU39Hcg.uYRSwDm;
        this.yxejkub = gU39Hcg.yxejkub;
        this.mTWLV = gU39Hcg.mTWLV;
        this.jAM6dcNA = gU39Hcg.jAM6dcNA;
        this.rtsRj = gU39Hcg.rtsRj;
        return this;
    }

    @Override // etmafb.LNd998w
    public void ivfTYNl(Context context, AttributeSet attributeSet) {
        MY3jR.aXYSYCVY(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.XbU7b.KeyPosition));
    }

    public void uTIfLNK0(int i10) {
        this.rJCQt16 = i10;
    }

    public void uYRSwDm(String str, Object obj) {
        str.getClass();
        switch (str) {
            case "transitionEasing":
                this.oZ7qYn = obj.toString();
                break;
            case "percentWidth":
                this.qLLw0g = qLLw0g(obj);
                break;
            case "percentHeight":
                this.q1ORKN = qLLw0g(obj);
                break;
            case "drawPath":
                this.zPJpxWz = q1ORKN(obj);
                break;
            case "sizePercent":
                float fQLLw0g = qLLw0g(obj);
                this.qLLw0g = fQLLw0g;
                this.q1ORKN = fQLLw0g;
                break;
            case "percentX":
                this.uTIfLNK0 = qLLw0g(obj);
                break;
            case "percentY":
                this.uYRSwDm = qLLw0g(obj);
                break;
        }
    }

    @Override // etmafb.LNd998w
    public void eszJ2B0a(HashMap map) {
    }
}
