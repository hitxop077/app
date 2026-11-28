package etmafb;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd extends LNd998w {
    public String dUI84;
    public int oZ7qYn = -1;
    public boolean rjljd6i = false;
    public float zPJpxWz = Float.NaN;
    public float qLLw0g = Float.NaN;
    public float q1ORKN = Float.NaN;
    public float uTIfLNK0 = Float.NaN;
    public float uYRSwDm = Float.NaN;
    public float yxejkub = Float.NaN;
    public float mTWLV = Float.NaN;
    public float rJCQt16 = Float.NaN;
    public float jAM6dcNA = Float.NaN;
    public float rtsRj = Float.NaN;
    public float oyaOvpOs = Float.NaN;
    public float n84TFkA9 = Float.NaN;
    public float bsO5Vo = Float.NaN;
    public float sMxPLer = Float.NaN;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static SparseIntArray eszJ2B0a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            eszJ2B0a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_android_alpha, 1);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_android_elevation, 2);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_android_rotation, 4);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_android_rotationX, 5);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_android_rotationY, 6);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_android_transformPivotX, 19);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_android_transformPivotY, 20);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_android_scaleX, 7);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_transitionPathRotate, 8);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_transitionEasing, 9);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_motionTarget, 10);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_framePosition, 12);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_curveFit, 13);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_android_scaleY, 14);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_android_translationX, 15);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_android_translationY, 16);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_android_translationZ, 17);
            eszJ2B0a.append(androidx.constraintlayout.widget.XbU7b.KeyAttribute_motionProgress, 18);
        }

        public static void eszJ2B0a(N1vNRFSd n1vNRFSd, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (eszJ2B0a.get(index)) {
                    case 1:
                        n1vNRFSd.zPJpxWz = typedArray.getFloat(index, n1vNRFSd.zPJpxWz);
                        break;
                    case 2:
                        n1vNRFSd.qLLw0g = typedArray.getDimension(index, n1vNRFSd.qLLw0g);
                        break;
                    case 3:
                    case 11:
                    default:
                        Integer.toHexString(index);
                        eszJ2B0a.get(index);
                        break;
                    case 4:
                        n1vNRFSd.q1ORKN = typedArray.getFloat(index, n1vNRFSd.q1ORKN);
                        break;
                    case 5:
                        n1vNRFSd.uTIfLNK0 = typedArray.getFloat(index, n1vNRFSd.uTIfLNK0);
                        break;
                    case 6:
                        n1vNRFSd.uYRSwDm = typedArray.getFloat(index, n1vNRFSd.uYRSwDm);
                        break;
                    case 7:
                        n1vNRFSd.jAM6dcNA = typedArray.getFloat(index, n1vNRFSd.jAM6dcNA);
                        break;
                    case 8:
                        n1vNRFSd.rJCQt16 = typedArray.getFloat(index, n1vNRFSd.rJCQt16);
                        break;
                    case 9:
                        n1vNRFSd.dUI84 = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.cb8NZGY) {
                            int resourceId = typedArray.getResourceId(index, n1vNRFSd.aXYSYCVY);
                            n1vNRFSd.aXYSYCVY = resourceId;
                            if (resourceId == -1) {
                                n1vNRFSd.eLbhX59K = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            n1vNRFSd.eLbhX59K = typedArray.getString(index);
                        } else {
                            n1vNRFSd.aXYSYCVY = typedArray.getResourceId(index, n1vNRFSd.aXYSYCVY);
                        }
                        break;
                    case 12:
                        n1vNRFSd.eszJ2B0a = typedArray.getInt(index, n1vNRFSd.eszJ2B0a);
                        break;
                    case 13:
                        n1vNRFSd.oZ7qYn = typedArray.getInteger(index, n1vNRFSd.oZ7qYn);
                        break;
                    case 14:
                        n1vNRFSd.rtsRj = typedArray.getFloat(index, n1vNRFSd.rtsRj);
                        break;
                    case 15:
                        n1vNRFSd.oyaOvpOs = typedArray.getDimension(index, n1vNRFSd.oyaOvpOs);
                        break;
                    case 16:
                        n1vNRFSd.n84TFkA9 = typedArray.getDimension(index, n1vNRFSd.n84TFkA9);
                        break;
                    case 17:
                        n1vNRFSd.bsO5Vo = typedArray.getDimension(index, n1vNRFSd.bsO5Vo);
                        break;
                    case 18:
                        n1vNRFSd.sMxPLer = typedArray.getFloat(index, n1vNRFSd.sMxPLer);
                        break;
                    case 19:
                        n1vNRFSd.yxejkub = typedArray.getDimension(index, n1vNRFSd.yxejkub);
                        break;
                    case 20:
                        n1vNRFSd.mTWLV = typedArray.getDimension(index, n1vNRFSd.mTWLV);
                        break;
                }
            }
        }
    }

    public N1vNRFSd() {
        this.zDWsfFRp = 1;
        this.ivfTYNl = new HashMap();
    }

    @Override // etmafb.LNd998w
    /* JADX INFO: renamed from: aXYSYCVY */
    public LNd998w clone() {
        return new N1vNRFSd().eLbhX59K(this);
    }

    @Override // etmafb.LNd998w
    public LNd998w eLbhX59K(LNd998w lNd998w) {
        super.eLbhX59K(lNd998w);
        N1vNRFSd n1vNRFSd = (N1vNRFSd) lNd998w;
        this.oZ7qYn = n1vNRFSd.oZ7qYn;
        this.rjljd6i = n1vNRFSd.rjljd6i;
        this.zPJpxWz = n1vNRFSd.zPJpxWz;
        this.qLLw0g = n1vNRFSd.qLLw0g;
        this.q1ORKN = n1vNRFSd.q1ORKN;
        this.uTIfLNK0 = n1vNRFSd.uTIfLNK0;
        this.uYRSwDm = n1vNRFSd.uYRSwDm;
        this.yxejkub = n1vNRFSd.yxejkub;
        this.mTWLV = n1vNRFSd.mTWLV;
        this.rJCQt16 = n1vNRFSd.rJCQt16;
        this.jAM6dcNA = n1vNRFSd.jAM6dcNA;
        this.rtsRj = n1vNRFSd.rtsRj;
        this.oyaOvpOs = n1vNRFSd.oyaOvpOs;
        this.n84TFkA9 = n1vNRFSd.n84TFkA9;
        this.bsO5Vo = n1vNRFSd.bsO5Vo;
        this.sMxPLer = n1vNRFSd.sMxPLer;
        return this;
    }

    @Override // etmafb.LNd998w
    public void eszJ2B0a(HashMap map) {
        for (String str : map.keySet()) {
            gyka8qtx.JQAVH jqavh = (gyka8qtx.JQAVH) map.get(str);
            if (jqavh != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.uTIfLNK0)) {
                                break;
                            } else {
                                jqavh.eLbhX59K(this.eszJ2B0a, this.uTIfLNK0);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.uYRSwDm)) {
                                break;
                            } else {
                                jqavh.eLbhX59K(this.eszJ2B0a, this.uYRSwDm);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.oyaOvpOs)) {
                                break;
                            } else {
                                jqavh.eLbhX59K(this.eszJ2B0a, this.oyaOvpOs);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.n84TFkA9)) {
                                break;
                            } else {
                                jqavh.eLbhX59K(this.eszJ2B0a, this.n84TFkA9);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.bsO5Vo)) {
                                break;
                            } else {
                                jqavh.eLbhX59K(this.eszJ2B0a, this.bsO5Vo);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.sMxPLer)) {
                                break;
                            } else {
                                jqavh.eLbhX59K(this.eszJ2B0a, this.sMxPLer);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.jAM6dcNA)) {
                                break;
                            } else {
                                jqavh.eLbhX59K(this.eszJ2B0a, this.jAM6dcNA);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.rtsRj)) {
                                break;
                            } else {
                                jqavh.eLbhX59K(this.eszJ2B0a, this.rtsRj);
                                break;
                            }
                            break;
                        case "transformPivotX":
                            if (Float.isNaN(this.uTIfLNK0)) {
                                break;
                            } else {
                                jqavh.eLbhX59K(this.eszJ2B0a, this.yxejkub);
                                break;
                            }
                            break;
                        case "transformPivotY":
                            if (Float.isNaN(this.uYRSwDm)) {
                                break;
                            } else {
                                jqavh.eLbhX59K(this.eszJ2B0a, this.mTWLV);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.q1ORKN)) {
                                break;
                            } else {
                                jqavh.eLbhX59K(this.eszJ2B0a, this.q1ORKN);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.qLLw0g)) {
                                break;
                            } else {
                                jqavh.eLbhX59K(this.eszJ2B0a, this.qLLw0g);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.rJCQt16)) {
                                break;
                            } else {
                                jqavh.eLbhX59K(this.eszJ2B0a, this.rJCQt16);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.zPJpxWz)) {
                                break;
                            } else {
                                jqavh.eLbhX59K(this.eszJ2B0a, this.zPJpxWz);
                                break;
                            }
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.MY3jR mY3jR = (androidx.constraintlayout.widget.MY3jR) this.ivfTYNl.get(str.substring(7));
                    if (mY3jR != null) {
                        ((lmnzse.LNd998w.AAnYcst) jqavh).rjljd6i(this.eszJ2B0a, mY3jR);
                    }
                }
            }
        }
    }

    @Override // etmafb.LNd998w
    public void ivfTYNl(Context context, AttributeSet attributeSet) {
        MY3jR.eszJ2B0a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.XbU7b.KeyAttribute));
    }

    public void m7KrVcu(String str, Object obj) {
        str.getClass();
        switch (str) {
            case "motionProgress":
                this.sMxPLer = qLLw0g(obj);
                break;
            case "transitionEasing":
                this.dUI84 = obj.toString();
                break;
            case "rotationX":
                this.uTIfLNK0 = qLLw0g(obj);
                break;
            case "rotationY":
                this.uYRSwDm = qLLw0g(obj);
                break;
            case "translationX":
                this.oyaOvpOs = qLLw0g(obj);
                break;
            case "translationY":
                this.n84TFkA9 = qLLw0g(obj);
                break;
            case "translationZ":
                this.bsO5Vo = qLLw0g(obj);
                break;
            case "scaleX":
                this.jAM6dcNA = qLLw0g(obj);
                break;
            case "scaleY":
                this.rtsRj = qLLw0g(obj);
                break;
            case "transformPivotX":
                this.yxejkub = qLLw0g(obj);
                break;
            case "transformPivotY":
                this.mTWLV = qLLw0g(obj);
                break;
            case "rotation":
                this.q1ORKN = qLLw0g(obj);
                break;
            case "elevation":
                this.qLLw0g = qLLw0g(obj);
                break;
            case "transitionPathRotate":
                this.rJCQt16 = qLLw0g(obj);
                break;
            case "alpha":
                this.zPJpxWz = qLLw0g(obj);
                break;
            case "curveFit":
                this.oZ7qYn = q1ORKN(obj);
                break;
            case "visibility":
                this.rjljd6i = zPJpxWz(obj);
                break;
        }
    }

    @Override // etmafb.LNd998w
    public void oZ7qYn(HashMap map) {
        if (this.oZ7qYn == -1) {
            return;
        }
        if (!Float.isNaN(this.zPJpxWz)) {
            map.put("alpha", Integer.valueOf(this.oZ7qYn));
        }
        if (!Float.isNaN(this.qLLw0g)) {
            map.put("elevation", Integer.valueOf(this.oZ7qYn));
        }
        if (!Float.isNaN(this.q1ORKN)) {
            map.put("rotation", Integer.valueOf(this.oZ7qYn));
        }
        if (!Float.isNaN(this.uTIfLNK0)) {
            map.put("rotationX", Integer.valueOf(this.oZ7qYn));
        }
        if (!Float.isNaN(this.uYRSwDm)) {
            map.put("rotationY", Integer.valueOf(this.oZ7qYn));
        }
        if (!Float.isNaN(this.yxejkub)) {
            map.put("transformPivotX", Integer.valueOf(this.oZ7qYn));
        }
        if (!Float.isNaN(this.mTWLV)) {
            map.put("transformPivotY", Integer.valueOf(this.oZ7qYn));
        }
        if (!Float.isNaN(this.oyaOvpOs)) {
            map.put("translationX", Integer.valueOf(this.oZ7qYn));
        }
        if (!Float.isNaN(this.n84TFkA9)) {
            map.put("translationY", Integer.valueOf(this.oZ7qYn));
        }
        if (!Float.isNaN(this.bsO5Vo)) {
            map.put("translationZ", Integer.valueOf(this.oZ7qYn));
        }
        if (!Float.isNaN(this.rJCQt16)) {
            map.put("transitionPathRotate", Integer.valueOf(this.oZ7qYn));
        }
        if (!Float.isNaN(this.jAM6dcNA)) {
            map.put("scaleX", Integer.valueOf(this.oZ7qYn));
        }
        if (!Float.isNaN(this.rtsRj)) {
            map.put("scaleY", Integer.valueOf(this.oZ7qYn));
        }
        if (!Float.isNaN(this.sMxPLer)) {
            map.put("progress", Integer.valueOf(this.oZ7qYn));
        }
        if (this.ivfTYNl.size() > 0) {
            Iterator it2 = this.ivfTYNl.keySet().iterator();
            while (it2.hasNext()) {
                map.put("CUSTOM," + ((String) it2.next()), Integer.valueOf(this.oZ7qYn));
            }
        }
    }

    @Override // etmafb.LNd998w
    public void zDWsfFRp(HashSet hashSet) {
        if (!Float.isNaN(this.zPJpxWz)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.qLLw0g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.q1ORKN)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.uTIfLNK0)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.uYRSwDm)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.yxejkub)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.mTWLV)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.oyaOvpOs)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.n84TFkA9)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.bsO5Vo)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.rJCQt16)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.jAM6dcNA)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.rtsRj)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.sMxPLer)) {
            hashSet.add("progress");
        }
        if (this.ivfTYNl.size() > 0) {
            Iterator it2 = this.ivfTYNl.keySet().iterator();
            while (it2.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it2.next()));
            }
        }
    }
}
