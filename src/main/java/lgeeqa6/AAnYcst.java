package lgeeqa6;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public static final RFQ3AA8 osx7Pl0E = new MY3jR();
    public final List aXYSYCVY;
    public final List eszJ2B0a;
    public final SparseBooleanArray zDWsfFRp = new SparseBooleanArray();
    public final Map eLbhX59K = new androidx.collection.MY3jR();
    public final LNd998w ivfTYNl = eszJ2B0a();

    /* JADX INFO: renamed from: lgeeqa6.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1545AAnYcst {
        public final Bitmap aXYSYCVY;
        public final List dUI84;
        public final List eLbhX59K;
        public final List eszJ2B0a;
        public int ivfTYNl;
        public Rect oZ7qYn;
        public int osx7Pl0E;
        public int zDWsfFRp;

        public C1545AAnYcst(Bitmap bitmap) {
            ArrayList arrayList = new ArrayList();
            this.eLbhX59K = arrayList;
            this.zDWsfFRp = 16;
            this.ivfTYNl = 12544;
            this.osx7Pl0E = -1;
            ArrayList arrayList2 = new ArrayList();
            this.dUI84 = arrayList2;
            if (bitmap == null || bitmap.isRecycled()) {
                throw new IllegalArgumentException("Bitmap is not valid");
            }
            arrayList2.add(AAnYcst.osx7Pl0E);
            this.aXYSYCVY = bitmap;
            this.eszJ2B0a = null;
            arrayList.add(lgeeqa6.RFQ3AA8.ivfTYNl);
            arrayList.add(lgeeqa6.RFQ3AA8.osx7Pl0E);
            arrayList.add(lgeeqa6.RFQ3AA8.dUI84);
            arrayList.add(lgeeqa6.RFQ3AA8.oZ7qYn);
            arrayList.add(lgeeqa6.RFQ3AA8.rjljd6i);
            arrayList.add(lgeeqa6.RFQ3AA8.zPJpxWz);
        }

        public final int[] aXYSYCVY(Bitmap bitmap) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            Rect rect = this.oZ7qYn;
            if (rect == null) {
                return iArr;
            }
            int iWidth = rect.width();
            int iHeight = this.oZ7qYn.height();
            int[] iArr2 = new int[iWidth * iHeight];
            for (int i10 = 0; i10 < iHeight; i10++) {
                Rect rect2 = this.oZ7qYn;
                System.arraycopy(iArr, ((rect2.top + i10) * width) + rect2.left, iArr2, i10 * iWidth, iWidth);
            }
            return iArr2;
        }

        public C1545AAnYcst eLbhX59K(int i10) {
            this.zDWsfFRp = i10;
            return this;
        }

        public AAnYcst eszJ2B0a() {
            List listZDWsfFRp;
            RFQ3AA8[] rfq3aa8Arr;
            Bitmap bitmap = this.aXYSYCVY;
            if (bitmap != null) {
                Bitmap bitmapZDWsfFRp = zDWsfFRp(bitmap);
                Rect rect = this.oZ7qYn;
                if (bitmapZDWsfFRp != this.aXYSYCVY && rect != null) {
                    double width = ((double) bitmapZDWsfFRp.getWidth()) / ((double) this.aXYSYCVY.getWidth());
                    rect.left = (int) Math.floor(((double) rect.left) * width);
                    rect.top = (int) Math.floor(((double) rect.top) * width);
                    rect.right = Math.min((int) Math.ceil(((double) rect.right) * width), bitmapZDWsfFRp.getWidth());
                    rect.bottom = Math.min((int) Math.ceil(((double) rect.bottom) * width), bitmapZDWsfFRp.getHeight());
                }
                int[] iArrAXYSYCVY = aXYSYCVY(bitmapZDWsfFRp);
                int i10 = this.zDWsfFRp;
                if (this.dUI84.isEmpty()) {
                    rfq3aa8Arr = null;
                } else {
                    List list = this.dUI84;
                    rfq3aa8Arr = (RFQ3AA8[]) list.toArray(new RFQ3AA8[list.size()]);
                }
                lgeeqa6.MY3jR mY3jR = new lgeeqa6.MY3jR(iArrAXYSYCVY, i10, rfq3aa8Arr);
                if (bitmapZDWsfFRp != this.aXYSYCVY) {
                    bitmapZDWsfFRp.recycle();
                }
                listZDWsfFRp = mY3jR.zDWsfFRp();
            } else {
                listZDWsfFRp = this.eszJ2B0a;
                if (listZDWsfFRp == null) {
                    throw new AssertionError();
                }
            }
            AAnYcst aAnYcst = new AAnYcst(listZDWsfFRp, this.eLbhX59K);
            aAnYcst.aXYSYCVY();
            return aAnYcst;
        }

        public final Bitmap zDWsfFRp(Bitmap bitmap) {
            int iMax;
            int i10;
            double dSqrt = -1.0d;
            if (this.ivfTYNl > 0) {
                int width = bitmap.getWidth() * bitmap.getHeight();
                int i11 = this.ivfTYNl;
                if (width > i11) {
                    dSqrt = Math.sqrt(((double) i11) / ((double) width));
                }
            } else if (this.osx7Pl0E > 0 && (iMax = Math.max(bitmap.getWidth(), bitmap.getHeight())) > (i10 = this.osx7Pl0E)) {
                dSqrt = ((double) i10) / ((double) iMax);
            }
            return dSqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmap.getHeight()) * dSqrt), false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final int aXYSYCVY;
        public int dUI84;
        public final int eLbhX59K;
        public final int eszJ2B0a;
        public final int ivfTYNl;
        public int oZ7qYn;
        public boolean osx7Pl0E;
        public float[] rjljd6i;
        public final int zDWsfFRp;

        public LNd998w(int i10, int i11) {
            this.eszJ2B0a = Color.red(i10);
            this.aXYSYCVY = Color.green(i10);
            this.eLbhX59K = Color.blue(i10);
            this.zDWsfFRp = i10;
            this.ivfTYNl = i11;
        }

        public int aXYSYCVY() {
            eszJ2B0a();
            return this.oZ7qYn;
        }

        public float[] eLbhX59K() {
            if (this.rjljd6i == null) {
                this.rjljd6i = new float[3];
            }
            xg1i86h.LNd998w.eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.rjljd6i);
            return this.rjljd6i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && LNd998w.class == obj.getClass()) {
                LNd998w lNd998w = (LNd998w) obj;
                if (this.ivfTYNl == lNd998w.ivfTYNl && this.zDWsfFRp == lNd998w.zDWsfFRp) {
                    return true;
                }
            }
            return false;
        }

        public final void eszJ2B0a() {
            if (this.osx7Pl0E) {
                return;
            }
            int iDUI84 = xg1i86h.LNd998w.dUI84(-1, this.zDWsfFRp, 4.5f);
            int iDUI85 = xg1i86h.LNd998w.dUI84(-1, this.zDWsfFRp, 3.0f);
            if (iDUI84 != -1 && iDUI85 != -1) {
                this.oZ7qYn = xg1i86h.LNd998w.mTWLV(-1, iDUI84);
                this.dUI84 = xg1i86h.LNd998w.mTWLV(-1, iDUI85);
                this.osx7Pl0E = true;
                return;
            }
            int iDUI86 = xg1i86h.LNd998w.dUI84(SFMiYa.QR_KEY_BLACK, this.zDWsfFRp, 4.5f);
            int iDUI87 = xg1i86h.LNd998w.dUI84(SFMiYa.QR_KEY_BLACK, this.zDWsfFRp, 3.0f);
            if (iDUI86 == -1 || iDUI87 == -1) {
                this.oZ7qYn = iDUI84 != -1 ? xg1i86h.LNd998w.mTWLV(-1, iDUI84) : xg1i86h.LNd998w.mTWLV(SFMiYa.QR_KEY_BLACK, iDUI86);
                this.dUI84 = iDUI85 != -1 ? xg1i86h.LNd998w.mTWLV(-1, iDUI85) : xg1i86h.LNd998w.mTWLV(SFMiYa.QR_KEY_BLACK, iDUI87);
                this.osx7Pl0E = true;
            } else {
                this.oZ7qYn = xg1i86h.LNd998w.mTWLV(SFMiYa.QR_KEY_BLACK, iDUI86);
                this.dUI84 = xg1i86h.LNd998w.mTWLV(SFMiYa.QR_KEY_BLACK, iDUI87);
                this.osx7Pl0E = true;
            }
        }

        public int hashCode() {
            return (this.zDWsfFRp * 31) + this.ivfTYNl;
        }

        public int ivfTYNl() {
            return this.zDWsfFRp;
        }

        public int osx7Pl0E() {
            eszJ2B0a();
            return this.dUI84;
        }

        public String toString() {
            return LNd998w.class.getSimpleName() + " [RGB: #" + Integer.toHexString(ivfTYNl()) + "] [HSL: " + Arrays.toString(eLbhX59K()) + "] [Population: " + this.ivfTYNl + "] [Title Text: #" + Integer.toHexString(osx7Pl0E()) + "] [Body Text: #" + Integer.toHexString(aXYSYCVY()) + ']';
        }

        public int zDWsfFRp() {
            return this.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements RFQ3AA8 {
        public final boolean aXYSYCVY(float[] fArr) {
            return fArr[2] <= 0.05f;
        }

        public final boolean eLbhX59K(float[] fArr) {
            float f10 = fArr[0];
            return f10 >= 10.0f && f10 <= 37.0f && fArr[1] <= 0.82f;
        }

        @Override // lgeeqa6.AAnYcst.RFQ3AA8
        public boolean eszJ2B0a(int i10, float[] fArr) {
            return (zDWsfFRp(fArr) || aXYSYCVY(fArr) || eLbhX59K(fArr)) ? false : true;
        }

        public final boolean zDWsfFRp(float[] fArr) {
            return fArr[2] >= 0.95f;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        boolean eszJ2B0a(int i10, float[] fArr);
    }

    public AAnYcst(List list, List list2) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = list2;
    }

    public void aXYSYCVY() {
        int size = this.aXYSYCVY.size();
        for (int i10 = 0; i10 < size; i10++) {
            lgeeqa6.RFQ3AA8 rfq3aa8 = (lgeeqa6.RFQ3AA8) this.aXYSYCVY.get(i10);
            rfq3aa8.qLLw0g();
            this.eLbhX59K.put(rfq3aa8, zDWsfFRp(rfq3aa8));
        }
        this.zDWsfFRp.clear();
    }

    public final boolean dUI84(LNd998w lNd998w, lgeeqa6.RFQ3AA8 rfq3aa8) {
        float[] fArrELbhX59K = lNd998w.eLbhX59K();
        return fArrELbhX59K[1] >= rfq3aa8.ivfTYNl() && fArrELbhX59K[1] <= rfq3aa8.eLbhX59K() && fArrELbhX59K[2] >= rfq3aa8.zDWsfFRp() && fArrELbhX59K[2] <= rfq3aa8.aXYSYCVY() && !this.zDWsfFRp.get(lNd998w.ivfTYNl());
    }

    public final float eLbhX59K(LNd998w lNd998w, lgeeqa6.RFQ3AA8 rfq3aa8) {
        float[] fArrELbhX59K = lNd998w.eLbhX59K();
        LNd998w lNd998w2 = this.ivfTYNl;
        return (rfq3aa8.dUI84() > 0.0f ? rfq3aa8.dUI84() * (1.0f - Math.abs(fArrELbhX59K[1] - rfq3aa8.rjljd6i())) : 0.0f) + (rfq3aa8.eszJ2B0a() > 0.0f ? rfq3aa8.eszJ2B0a() * (1.0f - Math.abs(fArrELbhX59K[2] - rfq3aa8.oZ7qYn())) : 0.0f) + (rfq3aa8.osx7Pl0E() > 0.0f ? rfq3aa8.osx7Pl0E() * (lNd998w.zDWsfFRp() / (lNd998w2 != null ? lNd998w2.zDWsfFRp() : 1)) : 0.0f);
    }

    public final LNd998w eszJ2B0a() {
        int size = this.eszJ2B0a.size();
        int iZDWsfFRp = Integer.MIN_VALUE;
        LNd998w lNd998w = null;
        for (int i10 = 0; i10 < size; i10++) {
            LNd998w lNd998w2 = (LNd998w) this.eszJ2B0a.get(i10);
            if (lNd998w2.zDWsfFRp() > iZDWsfFRp) {
                iZDWsfFRp = lNd998w2.zDWsfFRp();
                lNd998w = lNd998w2;
            }
        }
        return lNd998w;
    }

    public final LNd998w ivfTYNl(lgeeqa6.RFQ3AA8 rfq3aa8) {
        int size = this.eszJ2B0a.size();
        float f10 = 0.0f;
        LNd998w lNd998w = null;
        for (int i10 = 0; i10 < size; i10++) {
            LNd998w lNd998w2 = (LNd998w) this.eszJ2B0a.get(i10);
            if (dUI84(lNd998w2, rfq3aa8)) {
                float fELbhX59K = eLbhX59K(lNd998w2, rfq3aa8);
                if (lNd998w == null || fELbhX59K > f10) {
                    lNd998w = lNd998w2;
                    f10 = fELbhX59K;
                }
            }
        }
        return lNd998w;
    }

    public List osx7Pl0E() {
        return Collections.unmodifiableList(this.eszJ2B0a);
    }

    public final LNd998w zDWsfFRp(lgeeqa6.RFQ3AA8 rfq3aa8) {
        LNd998w lNd998wIvfTYNl = ivfTYNl(rfq3aa8);
        if (lNd998wIvfTYNl != null && rfq3aa8.zPJpxWz()) {
            this.zDWsfFRp.append(lNd998wIvfTYNl.ivfTYNl(), true);
        }
        return lNd998wIvfTYNl;
    }
}
