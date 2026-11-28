package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class StaggeredGridLayoutManager extends RecyclerView.VI3TfJlk implements RecyclerView.RkdvoZ.AAnYcst {
    public int[] aunfN;
    public boolean cOkM2;
    public int fdmP9GD;
    public JmXmcSi gmzPK;
    public BitSet i2VlO;
    public int lw3QOa;
    public boolean sRtu3PUY;
    public RFQ3AA8[] vo5p9AUA;
    public final SFMiYa vskcqLTQ;
    public int xINpNt2d;
    public SavedState ytgMq;
    public JmXmcSi zYD7SXW6;
    public int njNibPNp = -1;
    public boolean pz7TsV = false;
    public boolean dNE3s = false;
    public int zigsCJW = -1;
    public int ca3iT = Integer.MIN_VALUE;
    public LazySpanLookup bBHqyf = new LazySpanLookup();
    public int xnFvJEz = 2;
    public final Rect qLTwSRg = new Rect();
    public final AAnYcst kEFka3 = new AAnYcst();
    public boolean nhkrxQ = false;
    public boolean gzG2nSGx = true;
    public final Runnable lxTJQA = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst {
        public int aXYSYCVY;
        public boolean eLbhX59K;
        public int eszJ2B0a;
        public boolean ivfTYNl;
        public int[] osx7Pl0E;
        public boolean zDWsfFRp;

        public AAnYcst() {
            eLbhX59K();
        }

        public void aXYSYCVY(int i10) {
            if (this.eLbhX59K) {
                this.aXYSYCVY = StaggeredGridLayoutManager.this.gmzPK.rjljd6i() - i10;
            } else {
                this.aXYSYCVY = StaggeredGridLayoutManager.this.gmzPK.uYRSwDm() + i10;
            }
        }

        public void eLbhX59K() {
            this.eszJ2B0a = -1;
            this.aXYSYCVY = Integer.MIN_VALUE;
            this.eLbhX59K = false;
            this.zDWsfFRp = false;
            this.ivfTYNl = false;
            int[] iArr = this.osx7Pl0E;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        public void eszJ2B0a() {
            this.aXYSYCVY = this.eLbhX59K ? StaggeredGridLayoutManager.this.gmzPK.rjljd6i() : StaggeredGridLayoutManager.this.gmzPK.uYRSwDm();
        }

        public void zDWsfFRp(RFQ3AA8[] rfq3aa8Arr) {
            int length = rfq3aa8Arr.length;
            int[] iArr = this.osx7Pl0E;
            if (iArr == null || iArr.length < length) {
                this.osx7Pl0E = new int[StaggeredGridLayoutManager.this.vo5p9AUA.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.osx7Pl0E[i10] = rfq3aa8Arr[i10].jAM6dcNA(Integer.MIN_VALUE);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends RecyclerView.LayoutParams {
        public boolean fdmP9GD;
        public RFQ3AA8 xINpNt2d;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public final int ivfTYNl() {
            RFQ3AA8 rfq3aa8 = this.xINpNt2d;
            if (rfq3aa8 == null) {
                return -1;
            }
            return rfq3aa8.ivfTYNl;
        }

        public boolean osx7Pl0E() {
            return this.fdmP9GD;
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.eTQUrp();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 {
        public final int ivfTYNl;
        public ArrayList eszJ2B0a = new ArrayList();
        public int aXYSYCVY = Integer.MIN_VALUE;
        public int eLbhX59K = Integer.MIN_VALUE;
        public int zDWsfFRp = 0;

        public RFQ3AA8(int i10) {
            this.ivfTYNl = i10;
        }

        public void aXYSYCVY(boolean z10, int i10) {
            int iUYRSwDm = z10 ? uYRSwDm(Integer.MIN_VALUE) : jAM6dcNA(Integer.MIN_VALUE);
            ivfTYNl();
            if (iUYRSwDm == Integer.MIN_VALUE) {
                return;
            }
            if (!z10 || iUYRSwDm >= StaggeredGridLayoutManager.this.gmzPK.rjljd6i()) {
                if (z10 || iUYRSwDm <= StaggeredGridLayoutManager.this.gmzPK.uYRSwDm()) {
                    if (i10 != Integer.MIN_VALUE) {
                        iUYRSwDm += i10;
                    }
                    this.eLbhX59K = iUYRSwDm;
                    this.aXYSYCVY = iUYRSwDm;
                }
            }
        }

        public void bsO5Vo() {
            View view = (View) this.eszJ2B0a.remove(0);
            LayoutParams layoutParamsMTWLV = mTWLV(view);
            layoutParamsMTWLV.xINpNt2d = null;
            if (this.eszJ2B0a.size() == 0) {
                this.eLbhX59K = Integer.MIN_VALUE;
            }
            if (layoutParamsMTWLV.eLbhX59K() || layoutParamsMTWLV.aXYSYCVY()) {
                this.zDWsfFRp -= StaggeredGridLayoutManager.this.gmzPK.ivfTYNl(view);
            }
            this.aXYSYCVY = Integer.MIN_VALUE;
        }

        public void c1pvtY(int i10) {
            this.aXYSYCVY = i10;
            this.eLbhX59K = i10;
        }

        public int dUI84() {
            return StaggeredGridLayoutManager.this.pz7TsV ? zPJpxWz(0, this.eszJ2B0a.size(), true) : zPJpxWz(this.eszJ2B0a.size() - 1, -1, true);
        }

        public void eLbhX59K() {
            LazySpanLookup.FullSpanItem fullSpanItemOsx7Pl0E;
            ArrayList arrayList = this.eszJ2B0a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            LayoutParams layoutParamsMTWLV = mTWLV(view);
            this.eLbhX59K = StaggeredGridLayoutManager.this.gmzPK.zDWsfFRp(view);
            if (layoutParamsMTWLV.fdmP9GD && (fullSpanItemOsx7Pl0E = StaggeredGridLayoutManager.this.bBHqyf.osx7Pl0E(layoutParamsMTWLV.eszJ2B0a())) != null && fullSpanItemOsx7Pl0E.vo5p9AUA == 1) {
                this.eLbhX59K += fullSpanItemOsx7Pl0E.eszJ2B0a(this.ivfTYNl);
            }
        }

        public void eszJ2B0a(View view) {
            LayoutParams layoutParamsMTWLV = mTWLV(view);
            layoutParamsMTWLV.xINpNt2d = this;
            this.eszJ2B0a.add(view);
            this.eLbhX59K = Integer.MIN_VALUE;
            if (this.eszJ2B0a.size() == 1) {
                this.aXYSYCVY = Integer.MIN_VALUE;
            }
            if (layoutParamsMTWLV.eLbhX59K() || layoutParamsMTWLV.aXYSYCVY()) {
                this.zDWsfFRp += StaggeredGridLayoutManager.this.gmzPK.ivfTYNl(view);
            }
        }

        public void ivfTYNl() {
            this.eszJ2B0a.clear();
            rtsRj();
            this.zDWsfFRp = 0;
        }

        public int jAM6dcNA(int i10) {
            int i11 = this.aXYSYCVY;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.eszJ2B0a.size() == 0) {
                return i10;
            }
            zDWsfFRp();
            return this.aXYSYCVY;
        }

        public LayoutParams mTWLV(View view) {
            return (LayoutParams) view.getLayoutParams();
        }

        public void n84TFkA9() {
            int size = this.eszJ2B0a.size();
            View view = (View) this.eszJ2B0a.remove(size - 1);
            LayoutParams layoutParamsMTWLV = mTWLV(view);
            layoutParamsMTWLV.xINpNt2d = null;
            if (layoutParamsMTWLV.eLbhX59K() || layoutParamsMTWLV.aXYSYCVY()) {
                this.zDWsfFRp -= StaggeredGridLayoutManager.this.gmzPK.ivfTYNl(view);
            }
            if (size == 1) {
                this.aXYSYCVY = Integer.MIN_VALUE;
            }
            this.eLbhX59K = Integer.MIN_VALUE;
        }

        public int oZ7qYn() {
            return StaggeredGridLayoutManager.this.pz7TsV ? qLLw0g(0, this.eszJ2B0a.size(), false) : qLLw0g(this.eszJ2B0a.size() - 1, -1, false);
        }

        public int osx7Pl0E() {
            return StaggeredGridLayoutManager.this.pz7TsV ? zPJpxWz(this.eszJ2B0a.size() - 1, -1, true) : zPJpxWz(0, this.eszJ2B0a.size(), true);
        }

        public void oyaOvpOs(int i10) {
            int i11 = this.aXYSYCVY;
            if (i11 != Integer.MIN_VALUE) {
                this.aXYSYCVY = i11 + i10;
            }
            int i12 = this.eLbhX59K;
            if (i12 != Integer.MIN_VALUE) {
                this.eLbhX59K = i12 + i10;
            }
        }

        public int q1ORKN() {
            return this.zDWsfFRp;
        }

        public int qLLw0g(int i10, int i11, boolean z10) {
            return rjljd6i(i10, i11, z10, true, false);
        }

        public int rJCQt16() {
            int i10 = this.aXYSYCVY;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            zDWsfFRp();
            return this.aXYSYCVY;
        }

        public int rjljd6i(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int iUYRSwDm = StaggeredGridLayoutManager.this.gmzPK.uYRSwDm();
            int iRjljd6i = StaggeredGridLayoutManager.this.gmzPK.rjljd6i();
            int i12 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = (View) this.eszJ2B0a.get(i10);
                int iDUI84 = StaggeredGridLayoutManager.this.gmzPK.dUI84(view);
                int iZDWsfFRp = StaggeredGridLayoutManager.this.gmzPK.zDWsfFRp(view);
                boolean z13 = false;
                boolean z14 = !z12 ? iDUI84 >= iRjljd6i : iDUI84 > iRjljd6i;
                if (!z12 ? iZDWsfFRp > iUYRSwDm : iZDWsfFRp >= iUYRSwDm) {
                    z13 = true;
                }
                if (z14 && z13) {
                    if (z10 && z11) {
                        if (iDUI84 >= iUYRSwDm && iZDWsfFRp <= iRjljd6i) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else {
                        if (z11) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (iDUI84 < iUYRSwDm || iZDWsfFRp > iRjljd6i) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    }
                }
                i10 += i12;
            }
            return -1;
        }

        public void rtsRj() {
            this.aXYSYCVY = Integer.MIN_VALUE;
            this.eLbhX59K = Integer.MIN_VALUE;
        }

        public void sMxPLer(View view) {
            LayoutParams layoutParamsMTWLV = mTWLV(view);
            layoutParamsMTWLV.xINpNt2d = this;
            this.eszJ2B0a.add(0, view);
            this.aXYSYCVY = Integer.MIN_VALUE;
            if (this.eszJ2B0a.size() == 1) {
                this.eLbhX59K = Integer.MIN_VALUE;
            }
            if (layoutParamsMTWLV.eLbhX59K() || layoutParamsMTWLV.aXYSYCVY()) {
                this.zDWsfFRp += StaggeredGridLayoutManager.this.gmzPK.ivfTYNl(view);
            }
        }

        public int uTIfLNK0() {
            int i10 = this.eLbhX59K;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            eLbhX59K();
            return this.eLbhX59K;
        }

        public int uYRSwDm(int i10) {
            int i11 = this.eLbhX59K;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.eszJ2B0a.size() == 0) {
                return i10;
            }
            eLbhX59K();
            return this.eLbhX59K;
        }

        public View yxejkub(int i10, int i11) {
            View view = null;
            if (i11 != -1) {
                int size = this.eszJ2B0a.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.eszJ2B0a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.pz7TsV && staggeredGridLayoutManager.getPosition(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.pz7TsV && staggeredGridLayoutManager2.getPosition(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.eszJ2B0a.size();
            int i12 = 0;
            while (i12 < size2) {
                View view3 = (View) this.eszJ2B0a.get(i12);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.pz7TsV && staggeredGridLayoutManager3.getPosition(view3) <= i10) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.pz7TsV && staggeredGridLayoutManager4.getPosition(view3) >= i10) || !view3.hasFocusable()) {
                    break;
                }
                i12++;
                view = view3;
            }
            return view;
        }

        public void zDWsfFRp() {
            LazySpanLookup.FullSpanItem fullSpanItemOsx7Pl0E;
            View view = (View) this.eszJ2B0a.get(0);
            LayoutParams layoutParamsMTWLV = mTWLV(view);
            this.aXYSYCVY = StaggeredGridLayoutManager.this.gmzPK.dUI84(view);
            if (layoutParamsMTWLV.fdmP9GD && (fullSpanItemOsx7Pl0E = StaggeredGridLayoutManager.this.bBHqyf.osx7Pl0E(layoutParamsMTWLV.eszJ2B0a())) != null && fullSpanItemOsx7Pl0E.vo5p9AUA == -1) {
                this.aXYSYCVY -= fullSpanItemOsx7Pl0E.eszJ2B0a(this.ivfTYNl);
            }
        }

        public int zPJpxWz(int i10, int i11, boolean z10) {
            return rjljd6i(i10, i11, false, false, z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public boolean dNE3s;
        public int[] fdmP9GD;
        public int gmzPK;
        public boolean i2VlO;
        public int njNibPNp;
        public boolean pz7TsV;
        public int vo5p9AUA;
        public List vskcqLTQ;
        public int xINpNt2d;
        public int[] zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        }

        public SavedState() {
        }

        public void aXYSYCVY() {
            this.zYD7SXW6 = null;
            this.gmzPK = 0;
            this.xINpNt2d = 0;
            this.fdmP9GD = null;
            this.vskcqLTQ = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public void eszJ2B0a() {
            this.zYD7SXW6 = null;
            this.gmzPK = 0;
            this.njNibPNp = -1;
            this.vo5p9AUA = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.njNibPNp);
            parcel.writeInt(this.vo5p9AUA);
            parcel.writeInt(this.gmzPK);
            if (this.gmzPK > 0) {
                parcel.writeIntArray(this.zYD7SXW6);
            }
            parcel.writeInt(this.xINpNt2d);
            if (this.xINpNt2d > 0) {
                parcel.writeIntArray(this.fdmP9GD);
            }
            parcel.writeInt(this.pz7TsV ? 1 : 0);
            parcel.writeInt(this.dNE3s ? 1 : 0);
            parcel.writeInt(this.i2VlO ? 1 : 0);
            parcel.writeList(this.vskcqLTQ);
        }

        public SavedState(Parcel parcel) {
            this.njNibPNp = parcel.readInt();
            this.vo5p9AUA = parcel.readInt();
            int i10 = parcel.readInt();
            this.gmzPK = i10;
            if (i10 > 0) {
                int[] iArr = new int[i10];
                this.zYD7SXW6 = iArr;
                parcel.readIntArray(iArr);
            }
            int i11 = parcel.readInt();
            this.xINpNt2d = i11;
            if (i11 > 0) {
                int[] iArr2 = new int[i11];
                this.fdmP9GD = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.pz7TsV = parcel.readInt() == 1;
            this.dNE3s = parcel.readInt() == 1;
            this.i2VlO = parcel.readInt() == 1;
            this.vskcqLTQ = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.gmzPK = savedState.gmzPK;
            this.njNibPNp = savedState.njNibPNp;
            this.vo5p9AUA = savedState.vo5p9AUA;
            this.zYD7SXW6 = savedState.zYD7SXW6;
            this.xINpNt2d = savedState.xINpNt2d;
            this.fdmP9GD = savedState.fdmP9GD;
            this.pz7TsV = savedState.pz7TsV;
            this.dNE3s = savedState.dNE3s;
            this.i2VlO = savedState.i2VlO;
            this.vskcqLTQ = savedState.vskcqLTQ;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.VI3TfJlk.LNd998w properties = RecyclerView.VI3TfJlk.getProperties(context, attributeSet, i10, i11);
        setOrientation(properties.eszJ2B0a);
        setSpanCount(properties.aXYSYCVY);
        setReverseLayout(properties.eLbhX59K);
        this.vskcqLTQ = new SFMiYa();
        egsKh();
    }

    private int convertFocusDirectionToLayoutDirection(int i10) {
        if (i10 == 1) {
            return (this.xINpNt2d != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.xINpNt2d != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.xINpNt2d == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.xINpNt2d == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.xINpNt2d == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.xINpNt2d == 0 ? 1 : Integer.MIN_VALUE;
    }

    private int gA0EO(RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0) {
            return 0;
        }
        return H8UuVVi.eLbhX59K(iMpOqqn, this.gmzPK, myMyVU(!this.gzG2nSGx), f4bPf(!this.gzG2nSGx), this, this.gzG2nSGx);
    }

    private int jdF33N(RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0) {
            return 0;
        }
        return H8UuVVi.aXYSYCVY(iMpOqqn, this.gmzPK, myMyVU(!this.gzG2nSGx), f4bPf(!this.gzG2nSGx), this, this.gzG2nSGx, this.dNE3s);
    }

    private void oqgjooY(View view, int i10, int i11, boolean z10) {
        calculateItemDecorationsForChild(view, this.qLTwSRg);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        Rect rect = this.qLTwSRg;
        int iAsrpyB = asrpyB(i10, i12 + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int i13 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        Rect rect2 = this.qLTwSRg;
        int iAsrpyB2 = asrpyB(i11, i13 + rect2.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect2.bottom);
        if (z10 ? shouldReMeasureChild(view, iAsrpyB, iAsrpyB2, layoutParams) : shouldMeasureChild(view, iAsrpyB, iAsrpyB2, layoutParams)) {
            view.measure(iAsrpyB, iAsrpyB2);
        }
    }

    private void qCP0O() {
        if (this.xINpNt2d == 1 || !isLayoutRTL()) {
            this.dNE3s = this.pz7TsV;
        } else {
            this.dNE3s = !this.pz7TsV;
        }
    }

    private int wtGiK9b(RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0) {
            return 0;
        }
        return H8UuVVi.eszJ2B0a(iMpOqqn, this.gmzPK, myMyVU(!this.gzG2nSGx), f4bPf(!this.gzG2nSGx), this, this.gzG2nSGx);
    }

    public int[] aNB31q(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.njNibPNp];
        } else if (iArr.length < this.njNibPNp) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.njNibPNp + ", array size:" + iArr.length);
        }
        for (int i10 = 0; i10 < this.njNibPNp; i10++) {
            iArr[i10] = this.vo5p9AUA[i10].oZ7qYn();
        }
        return iArr;
    }

    public final void ajI4U(int i10, int i11) {
        for (int i12 = 0; i12 < this.njNibPNp; i12++) {
            if (!this.vo5p9AUA[i12].eszJ2B0a.isEmpty()) {
                ax4dV(this.vo5p9AUA[i12], i10, i11);
            }
        }
    }

    public void akPTh9t() {
        this.bBHqyf.aXYSYCVY();
        requestLayout();
    }

    public final int asrpyB(int i10, int i11, int i12) {
        int mode;
        return (!(i11 == 0 && i12 == 0) && ((mode = View.MeasureSpec.getMode(i10)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void assertNotInLayoutOrScroll(String str) {
        if (this.ytgMq == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public final void ax4dV(RFQ3AA8 rfq3aa8, int i10, int i11) {
        int iQ1ORKN = rfq3aa8.q1ORKN();
        if (i10 == -1) {
            if (rfq3aa8.rJCQt16() + iQ1ORKN <= i11) {
                this.i2VlO.set(rfq3aa8.ivfTYNl, false);
            }
        } else if (rfq3aa8.uTIfLNK0() - iQ1ORKN >= i11) {
            this.i2VlO.set(rfq3aa8.ivfTYNl, false);
        }
    }

    public void baBvqf(int i10, RecyclerView.IMpOqqn iMpOqqn) {
        int iM7KrVcu;
        int i11;
        if (i10 > 0) {
            iM7KrVcu = rrOpSI();
            i11 = 1;
        } else {
            iM7KrVcu = m7KrVcu();
            i11 = -1;
        }
        this.vskcqLTQ.eszJ2B0a = true;
        pGHyP(iM7KrVcu, iMpOqqn);
        e13FQ6(i11);
        SFMiYa sFMiYa = this.vskcqLTQ;
        sFMiYa.eLbhX59K = iM7KrVcu + sFMiYa.zDWsfFRp;
        sFMiYa.aXYSYCVY = Math.abs(i10);
    }

    public final void bsO5Vo(AAnYcst aAnYcst) {
        SavedState savedState = this.ytgMq;
        int i10 = savedState.gmzPK;
        if (i10 > 0) {
            if (i10 == this.njNibPNp) {
                for (int i11 = 0; i11 < this.njNibPNp; i11++) {
                    this.vo5p9AUA[i11].ivfTYNl();
                    SavedState savedState2 = this.ytgMq;
                    int iRjljd6i = savedState2.zYD7SXW6[i11];
                    if (iRjljd6i != Integer.MIN_VALUE) {
                        iRjljd6i += savedState2.dNE3s ? this.gmzPK.rjljd6i() : this.gmzPK.uYRSwDm();
                    }
                    this.vo5p9AUA[i11].c1pvtY(iRjljd6i);
                }
            } else {
                savedState.aXYSYCVY();
                SavedState savedState3 = this.ytgMq;
                savedState3.njNibPNp = savedState3.vo5p9AUA;
            }
        }
        SavedState savedState4 = this.ytgMq;
        this.sRtu3PUY = savedState4.i2VlO;
        setReverseLayout(savedState4.pz7TsV);
        qCP0O();
        SavedState savedState5 = this.ytgMq;
        int i12 = savedState5.njNibPNp;
        if (i12 != -1) {
            this.zigsCJW = i12;
            aAnYcst.eLbhX59K = savedState5.dNE3s;
        } else {
            aAnYcst.eLbhX59K = this.dNE3s;
        }
        if (savedState5.xINpNt2d > 1) {
            LazySpanLookup lazySpanLookup = this.bBHqyf;
            lazySpanLookup.eszJ2B0a = savedState5.fdmP9GD;
            lazySpanLookup.aXYSYCVY = savedState5.vskcqLTQ;
        }
    }

    public final int bzHsCEa(int i10) {
        int iJAM6dcNA = this.vo5p9AUA[0].jAM6dcNA(i10);
        for (int i11 = 1; i11 < this.njNibPNp; i11++) {
            int iJAM6dcNA2 = this.vo5p9AUA[i11].jAM6dcNA(i10);
            if (iJAM6dcNA2 < iJAM6dcNA) {
                iJAM6dcNA = iJAM6dcNA2;
            }
        }
        return iJAM6dcNA;
    }

    public boolean c1pvtY() {
        int iJAM6dcNA = this.vo5p9AUA[0].jAM6dcNA(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.njNibPNp; i10++) {
            if (this.vo5p9AUA[i10].jAM6dcNA(Integer.MIN_VALUE) != iJAM6dcNA) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean canScrollHorizontally() {
        return this.xINpNt2d == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean canScrollVertically() {
        return this.xINpNt2d == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.RecyclerView$VI3TfJlk, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    public final int ceTXybVl(RecyclerView.Jg4Z0Io9 jg4Z0Io9, SFMiYa sFMiYa, RecyclerView.IMpOqqn iMpOqqn) {
        int i10;
        int iHOK23P5;
        RFQ3AA8 rfq3aa8JNLC3lHE;
        int iBzHsCEa;
        int iIvfTYNl;
        int iUYRSwDm;
        int iIvfTYNl2;
        ?? r10;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        ?? r11 = 0;
        staggeredGridLayoutManager.i2VlO.set(0, staggeredGridLayoutManager.njNibPNp, true);
        if (staggeredGridLayoutManager.vskcqLTQ.rjljd6i) {
            i10 = sFMiYa.ivfTYNl == 1 ? IntCompanionObject.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i10 = sFMiYa.ivfTYNl == 1 ? sFMiYa.dUI84 + sFMiYa.aXYSYCVY : sFMiYa.osx7Pl0E - sFMiYa.aXYSYCVY;
        }
        int i11 = i10;
        staggeredGridLayoutManager.ajI4U(sFMiYa.ivfTYNl, i11);
        int iRjljd6i = staggeredGridLayoutManager.dNE3s ? staggeredGridLayoutManager.gmzPK.rjljd6i() : staggeredGridLayoutManager.gmzPK.uYRSwDm();
        boolean z10 = false;
        ?? r12 = staggeredGridLayoutManager;
        while (sFMiYa.eszJ2B0a(iMpOqqn) && (r12.vskcqLTQ.rjljd6i || !r12.i2VlO.isEmpty())) {
            View viewAXYSYCVY = sFMiYa.aXYSYCVY(jg4Z0Io9);
            LayoutParams layoutParams = (LayoutParams) viewAXYSYCVY.getLayoutParams();
            int iEszJ2B0a = layoutParams.eszJ2B0a();
            int iDUI84 = r12.bBHqyf.dUI84(iEszJ2B0a);
            ?? r13 = iDUI84 == -1 ? 1 : r11;
            if (r13 != 0) {
                rfq3aa8JNLC3lHE = layoutParams.fdmP9GD ? r12.vo5p9AUA[r11] : r12.jNLC3lHE(sFMiYa);
                r12.bBHqyf.uYRSwDm(iEszJ2B0a, rfq3aa8JNLC3lHE);
            } else {
                rfq3aa8JNLC3lHE = r12.vo5p9AUA[iDUI84];
            }
            RFQ3AA8 rfq3aa8 = rfq3aa8JNLC3lHE;
            layoutParams.xINpNt2d = rfq3aa8;
            if (sFMiYa.ivfTYNl == 1) {
                r12.addView(viewAXYSYCVY);
            } else {
                r12.addView(viewAXYSYCVY, r11);
            }
            r12.htsFy(viewAXYSYCVY, layoutParams, r11);
            if (sFMiYa.ivfTYNl == 1) {
                iIvfTYNl = layoutParams.fdmP9GD ? r12.hOK23P5(iRjljd6i) : rfq3aa8.uYRSwDm(iRjljd6i);
                iBzHsCEa = r12.gmzPK.ivfTYNl(viewAXYSYCVY) + iIvfTYNl;
                if (r13 != 0 && layoutParams.fdmP9GD) {
                    LazySpanLookup.FullSpanItem fullSpanItemFk0tr = r12.fk0tr(iIvfTYNl);
                    fullSpanItemFk0tr.vo5p9AUA = -1;
                    fullSpanItemFk0tr.njNibPNp = iEszJ2B0a;
                    r12.bBHqyf.eszJ2B0a(fullSpanItemFk0tr);
                }
            } else {
                iBzHsCEa = layoutParams.fdmP9GD ? r12.bzHsCEa(iRjljd6i) : rfq3aa8.jAM6dcNA(iRjljd6i);
                iIvfTYNl = iBzHsCEa - r12.gmzPK.ivfTYNl(viewAXYSYCVY);
                if (r13 != 0 && layoutParams.fdmP9GD) {
                    LazySpanLookup.FullSpanItem fullSpanItemZ3luKc = r12.z3luKc(iBzHsCEa);
                    fullSpanItemZ3luKc.vo5p9AUA = 1;
                    fullSpanItemZ3luKc.njNibPNp = iEszJ2B0a;
                    r12.bBHqyf.eszJ2B0a(fullSpanItemZ3luKc);
                }
            }
            if (layoutParams.fdmP9GD && sFMiYa.zDWsfFRp == -1) {
                if (r13 != 0) {
                    r12.nhkrxQ = true;
                } else {
                    if (!(sFMiYa.ivfTYNl == 1 ? r12.sMxPLer() : r12.c1pvtY())) {
                        LazySpanLookup.FullSpanItem fullSpanItemOsx7Pl0E = r12.bBHqyf.osx7Pl0E(iEszJ2B0a);
                        if (fullSpanItemOsx7Pl0E != null) {
                            fullSpanItemOsx7Pl0E.zYD7SXW6 = true;
                        }
                        r12.nhkrxQ = true;
                    }
                }
            }
            r12.eImdmIyv(viewAXYSYCVY, layoutParams, sFMiYa);
            if (r12.isLayoutRTL() && r12.xINpNt2d == 1) {
                iIvfTYNl2 = layoutParams.fdmP9GD ? r12.zYD7SXW6.rjljd6i() : r12.zYD7SXW6.rjljd6i() - (((r12.njNibPNp - 1) - rfq3aa8.ivfTYNl) * r12.fdmP9GD);
                iUYRSwDm = iIvfTYNl2 - r12.zYD7SXW6.ivfTYNl(viewAXYSYCVY);
            } else {
                iUYRSwDm = layoutParams.fdmP9GD ? r12.zYD7SXW6.uYRSwDm() : (rfq3aa8.ivfTYNl * r12.fdmP9GD) + r12.zYD7SXW6.uYRSwDm();
                iIvfTYNl2 = r12.zYD7SXW6.ivfTYNl(viewAXYSYCVY) + iUYRSwDm;
            }
            int i12 = iIvfTYNl2;
            int i13 = iUYRSwDm;
            if (r12.xINpNt2d == 1) {
                r12.layoutDecoratedWithMargins(viewAXYSYCVY, i13, iIvfTYNl, i12, iBzHsCEa);
                r10 = this;
            } else {
                r12.layoutDecoratedWithMargins(viewAXYSYCVY, iIvfTYNl, i13, iBzHsCEa, i12);
                r10 = r12;
            }
            if (layoutParams.fdmP9GD) {
                r10.ajI4U(r10.vskcqLTQ.ivfTYNl, i11);
            } else {
                r10.ax4dV(rfq3aa8, r10.vskcqLTQ.ivfTYNl, i11);
            }
            r10.oFBLnx7(jg4Z0Io9, r10.vskcqLTQ);
            if (r10.vskcqLTQ.oZ7qYn && viewAXYSYCVY.hasFocusable()) {
                if (layoutParams.fdmP9GD) {
                    r10.i2VlO.clear();
                } else {
                    r10.i2VlO.set(rfq3aa8.ivfTYNl, false);
                }
            }
            z10 = true;
            r11 = 0;
            r12 = r10;
        }
        if (!z10) {
            r12.oFBLnx7(jg4Z0Io9, r12.vskcqLTQ);
        }
        if (r12.vskcqLTQ.ivfTYNl == -1) {
            iHOK23P5 = r12.gmzPK.uYRSwDm() - r12.bzHsCEa(r12.gmzPK.uYRSwDm());
        } else {
            iHOK23P5 = r12.hOK23P5(r12.gmzPK.rjljd6i()) - r12.gmzPK.rjljd6i();
        }
        if (iHOK23P5 > 0) {
            return Math.min(sFMiYa.aXYSYCVY, iHOK23P5);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final void cn2fu() {
        if (this.zYD7SXW6.q1ORKN() == 1073741824) {
            return;
        }
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            float fIvfTYNl = this.zYD7SXW6.ivfTYNl(childAt);
            if (fIvfTYNl >= fMax) {
                if (((LayoutParams) childAt.getLayoutParams()).osx7Pl0E()) {
                    fIvfTYNl = (fIvfTYNl * 1.0f) / this.njNibPNp;
                }
                fMax = Math.max(fMax, fIvfTYNl);
            }
        }
        int i11 = this.fdmP9GD;
        int iRound = Math.round(fMax * this.njNibPNp);
        if (this.zYD7SXW6.q1ORKN() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.zYD7SXW6.yxejkub());
        }
        zgyCN88q(iRound);
        if (this.fdmP9GD == i11) {
            return;
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt2 = getChildAt(i12);
            LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
            if (!layoutParams.fdmP9GD) {
                if (isLayoutRTL() && this.xINpNt2d == 1) {
                    int i13 = this.njNibPNp;
                    int i14 = layoutParams.xINpNt2d.ivfTYNl;
                    childAt2.offsetLeftAndRight(((-((i13 - 1) - i14)) * this.fdmP9GD) - ((-((i13 - 1) - i14)) * i11));
                } else {
                    int i15 = layoutParams.xINpNt2d.ivfTYNl;
                    int i16 = this.fdmP9GD * i15;
                    int i17 = i15 * i11;
                    if (this.xINpNt2d == 1) {
                        childAt2.offsetLeftAndRight(i16 - i17);
                    } else {
                        childAt2.offsetTopAndBottom(i16 - i17);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void collectAdjacentPrefetchPositions(int i10, int i11, RecyclerView.IMpOqqn iMpOqqn, RecyclerView.VI3TfJlk.RFQ3AA8 rfq3aa8) {
        int iUYRSwDm;
        int iJAM6dcNA;
        if (this.xINpNt2d != 0) {
            i10 = i11;
        }
        if (getChildCount() == 0 || i10 == 0) {
            return;
        }
        baBvqf(i10, iMpOqqn);
        int[] iArr = this.aunfN;
        if (iArr == null || iArr.length < this.njNibPNp) {
            this.aunfN = new int[this.njNibPNp];
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.njNibPNp; i13++) {
            SFMiYa sFMiYa = this.vskcqLTQ;
            if (sFMiYa.zDWsfFRp == -1) {
                iUYRSwDm = sFMiYa.osx7Pl0E;
                iJAM6dcNA = this.vo5p9AUA[i13].jAM6dcNA(iUYRSwDm);
            } else {
                iUYRSwDm = this.vo5p9AUA[i13].uYRSwDm(sFMiYa.dUI84);
                iJAM6dcNA = this.vskcqLTQ.dUI84;
            }
            int i14 = iUYRSwDm - iJAM6dcNA;
            if (i14 >= 0) {
                this.aunfN[i12] = i14;
                i12++;
            }
        }
        Arrays.sort(this.aunfN, 0, i12);
        for (int i15 = 0; i15 < i12 && this.vskcqLTQ.eszJ2B0a(iMpOqqn); i15++) {
            rfq3aa8.eszJ2B0a(this.vskcqLTQ.eLbhX59K, this.aunfN[i15]);
            SFMiYa sFMiYa2 = this.vskcqLTQ;
            sFMiYa2.eLbhX59K += sFMiYa2.zDWsfFRp;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeHorizontalScrollExtent(RecyclerView.IMpOqqn iMpOqqn) {
        return wtGiK9b(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeHorizontalScrollOffset(RecyclerView.IMpOqqn iMpOqqn) {
        return jdF33N(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeHorizontalScrollRange(RecyclerView.IMpOqqn iMpOqqn) {
        return gA0EO(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RkdvoZ.AAnYcst
    public PointF computeScrollVectorForPosition(int i10) {
        int iMK94T = mK94T(i10);
        PointF pointF = new PointF();
        if (iMK94T == 0) {
            return null;
        }
        if (this.xINpNt2d == 0) {
            pointF.x = iMK94T;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iMK94T;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeVerticalScrollExtent(RecyclerView.IMpOqqn iMpOqqn) {
        return wtGiK9b(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeVerticalScrollOffset(RecyclerView.IMpOqqn iMpOqqn) {
        return jdF33N(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeVerticalScrollRange(RecyclerView.IMpOqqn iMpOqqn) {
        return gA0EO(iMpOqqn);
    }

    public final int d3penA(int i10) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            int position = getPosition(getChildAt(i11));
            if (position >= 0 && position < i10) {
                return position;
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    public final void dhljW(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, boolean z10) {
        boolean z11;
        SavedState savedState;
        AAnYcst aAnYcst = this.kEFka3;
        if (!(this.ytgMq == null && this.zigsCJW == -1) && iMpOqqn.aXYSYCVY() == 0) {
            removeAndRecycleAllViews(jg4Z0Io9);
            aAnYcst.eLbhX59K();
            return;
        }
        boolean z12 = (aAnYcst.ivfTYNl && this.zigsCJW == -1 && this.ytgMq == null) ? false : true;
        if (z12) {
            aAnYcst.eLbhX59K();
            if (this.ytgMq != null) {
                bsO5Vo(aAnYcst);
            } else {
                qCP0O();
                aAnYcst.eLbhX59K = this.dNE3s;
            }
            rCZ0V(iMpOqqn, aAnYcst);
            aAnYcst.ivfTYNl = true;
        }
        if (this.ytgMq == null && this.zigsCJW == -1 && (aAnYcst.eLbhX59K != this.cOkM2 || isLayoutRTL() != this.sRtu3PUY)) {
            this.bBHqyf.aXYSYCVY();
            aAnYcst.zDWsfFRp = true;
        }
        if (getChildCount() > 0 && ((savedState = this.ytgMq) == null || savedState.gmzPK < 1)) {
            if (aAnYcst.zDWsfFRp) {
                for (int i10 = 0; i10 < this.njNibPNp; i10++) {
                    this.vo5p9AUA[i10].ivfTYNl();
                    int i11 = aAnYcst.aXYSYCVY;
                    if (i11 != Integer.MIN_VALUE) {
                        this.vo5p9AUA[i10].c1pvtY(i11);
                    }
                }
            } else if (z12 || this.kEFka3.osx7Pl0E == null) {
                for (int i12 = 0; i12 < this.njNibPNp; i12++) {
                    this.vo5p9AUA[i12].aXYSYCVY(this.dNE3s, aAnYcst.aXYSYCVY);
                }
                this.kEFka3.zDWsfFRp(this.vo5p9AUA);
            } else {
                for (int i13 = 0; i13 < this.njNibPNp; i13++) {
                    RFQ3AA8 rfq3aa8 = this.vo5p9AUA[i13];
                    rfq3aa8.ivfTYNl();
                    rfq3aa8.c1pvtY(this.kEFka3.osx7Pl0E[i13]);
                }
            }
        }
        detachAndScrapAttachedViews(jg4Z0Io9);
        this.vskcqLTQ.eszJ2B0a = false;
        this.nhkrxQ = false;
        zgyCN88q(this.zYD7SXW6.yxejkub());
        pGHyP(aAnYcst.eszJ2B0a, iMpOqqn);
        if (aAnYcst.eLbhX59K) {
            e13FQ6(-1);
            ceTXybVl(jg4Z0Io9, this.vskcqLTQ, iMpOqqn);
            e13FQ6(1);
            SFMiYa sFMiYa = this.vskcqLTQ;
            sFMiYa.eLbhX59K = aAnYcst.eszJ2B0a + sFMiYa.zDWsfFRp;
            ceTXybVl(jg4Z0Io9, sFMiYa, iMpOqqn);
        } else {
            e13FQ6(1);
            ceTXybVl(jg4Z0Io9, this.vskcqLTQ, iMpOqqn);
            e13FQ6(-1);
            SFMiYa sFMiYa2 = this.vskcqLTQ;
            sFMiYa2.eLbhX59K = aAnYcst.eszJ2B0a + sFMiYa2.zDWsfFRp;
            ceTXybVl(jg4Z0Io9, sFMiYa2, iMpOqqn);
        }
        cn2fu();
        if (getChildCount() > 0) {
            if (this.dNE3s) {
                fIz14cTt(jg4Z0Io9, iMpOqqn, true);
                sVizei(jg4Z0Io9, iMpOqqn, false);
            } else {
                sVizei(jg4Z0Io9, iMpOqqn, true);
                fIz14cTt(jg4Z0Io9, iMpOqqn, false);
            }
        }
        if (z10 && !iMpOqqn.osx7Pl0E() && this.xnFvJEz != 0 && getChildCount() > 0 && (this.nhkrxQ || wZvYQ() != null)) {
            removeCallbacks(this.lxTJQA);
            z11 = eTQUrp();
        }
        if (iMpOqqn.osx7Pl0E()) {
            this.kEFka3.eLbhX59K();
        }
        this.cOkM2 = aAnYcst.eLbhX59K;
        this.sRtu3PUY = isLayoutRTL();
        if (z11) {
            this.kEFka3.eLbhX59K();
            dhljW(jg4Z0Io9, iMpOqqn, false);
        }
    }

    public final void e13FQ6(int i10) {
        SFMiYa sFMiYa = this.vskcqLTQ;
        sFMiYa.ivfTYNl = i10;
        sFMiYa.zDWsfFRp = this.dNE3s != (i10 == -1) ? -1 : 1;
    }

    public final void eImdmIyv(View view, LayoutParams layoutParams, SFMiYa sFMiYa) {
        if (sFMiYa.ivfTYNl == 1) {
            if (layoutParams.fdmP9GD) {
                n84TFkA9(view);
                return;
            } else {
                layoutParams.xINpNt2d.eszJ2B0a(view);
                return;
            }
        }
        if (layoutParams.fdmP9GD) {
            zlPyDfl(view);
        } else {
            layoutParams.xINpNt2d.sMxPLer(view);
        }
    }

    public boolean eTQUrp() {
        int iM7KrVcu;
        int iRrOpSI;
        if (getChildCount() == 0 || this.xnFvJEz == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.dNE3s) {
            iM7KrVcu = rrOpSI();
            iRrOpSI = m7KrVcu();
        } else {
            iM7KrVcu = m7KrVcu();
            iRrOpSI = rrOpSI();
        }
        if (iM7KrVcu == 0 && wZvYQ() != null) {
            this.bBHqyf.aXYSYCVY();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
        if (!this.nhkrxQ) {
            return false;
        }
        int i10 = this.dNE3s ? -1 : 1;
        int i11 = iRrOpSI + 1;
        LazySpanLookup.FullSpanItem fullSpanItemIvfTYNl = this.bBHqyf.ivfTYNl(iM7KrVcu, i11, i10, true);
        if (fullSpanItemIvfTYNl == null) {
            this.nhkrxQ = false;
            this.bBHqyf.zDWsfFRp(i11);
            return false;
        }
        LazySpanLookup.FullSpanItem fullSpanItemIvfTYNl2 = this.bBHqyf.ivfTYNl(iM7KrVcu, fullSpanItemIvfTYNl.njNibPNp, i10 * (-1), true);
        if (fullSpanItemIvfTYNl2 == null) {
            this.bBHqyf.zDWsfFRp(fullSpanItemIvfTYNl.njNibPNp);
        } else {
            this.bBHqyf.zDWsfFRp(fullSpanItemIvfTYNl2.njNibPNp + 1);
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    public final void egsKh() {
        this.gmzPK = JmXmcSi.aXYSYCVY(this, this.xINpNt2d);
        this.zYD7SXW6 = JmXmcSi.aXYSYCVY(this, 1 - this.xINpNt2d);
    }

    public View f4bPf(boolean z10) {
        int iUYRSwDm = this.gmzPK.uYRSwDm();
        int iRjljd6i = this.gmzPK.rjljd6i();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iDUI84 = this.gmzPK.dUI84(childAt);
            int iZDWsfFRp = this.gmzPK.zDWsfFRp(childAt);
            if (iZDWsfFRp > iUYRSwDm && iDUI84 < iRjljd6i) {
                if (iZDWsfFRp <= iRjljd6i || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final void fIz14cTt(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, boolean z10) {
        int iRjljd6i;
        int iHOK23P5 = hOK23P5(Integer.MIN_VALUE);
        if (iHOK23P5 != Integer.MIN_VALUE && (iRjljd6i = this.gmzPK.rjljd6i() - iHOK23P5) > 0) {
            int i10 = iRjljd6i - (-scrollBy(-iRjljd6i, jg4Z0Io9, iMpOqqn));
            if (!z10 || i10 <= 0) {
                return;
            }
            this.gmzPK.rtsRj(i10);
        }
    }

    public final LazySpanLookup.FullSpanItem fk0tr(int i10) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.gmzPK = new int[this.njNibPNp];
        for (int i11 = 0; i11 < this.njNibPNp; i11++) {
            fullSpanItem.gmzPK[i11] = i10 - this.vo5p9AUA[i11].uYRSwDm(i10);
        }
        return fullSpanItem;
    }

    public final int gOqrBax(int i10) {
        int iUYRSwDm = this.vo5p9AUA[0].uYRSwDm(i10);
        for (int i11 = 1; i11 < this.njNibPNp; i11++) {
            int iUYRSwDm2 = this.vo5p9AUA[i11].uYRSwDm(i10);
            if (iUYRSwDm2 < iUYRSwDm) {
                iUYRSwDm = iUYRSwDm2;
            }
        }
        return iUYRSwDm;
    }

    public final void gbFHS2(RecyclerView.Jg4Z0Io9 jg4Z0Io9, int i10) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.gmzPK.dUI84(childAt) < i10 || this.gmzPK.jAM6dcNA(childAt) < i10) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.fdmP9GD) {
                for (int i11 = 0; i11 < this.njNibPNp; i11++) {
                    if (this.vo5p9AUA[i11].eszJ2B0a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.njNibPNp; i12++) {
                    this.vo5p9AUA[i12].n84TFkA9();
                }
            } else if (layoutParams.xINpNt2d.eszJ2B0a.size() == 1) {
                return;
            } else {
                layoutParams.xINpNt2d.n84TFkA9();
            }
            removeAndRecycleView(childAt, jg4Z0Io9);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return this.xINpNt2d == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    public int getOrientation() {
        return this.xINpNt2d;
    }

    public boolean getReverseLayout() {
        return this.pz7TsV;
    }

    public int getSpanCount() {
        return this.njNibPNp;
    }

    public final int hOK23P5(int i10) {
        int iUYRSwDm = this.vo5p9AUA[0].uYRSwDm(i10);
        for (int i11 = 1; i11 < this.njNibPNp; i11++) {
            int iUYRSwDm2 = this.vo5p9AUA[i11].uYRSwDm(i10);
            if (iUYRSwDm2 > iUYRSwDm) {
                iUYRSwDm = iUYRSwDm2;
            }
        }
        return iUYRSwDm;
    }

    public final void htsFy(View view, LayoutParams layoutParams, boolean z10) {
        if (layoutParams.fdmP9GD) {
            if (this.xINpNt2d == 1) {
                oqgjooY(view, this.lw3QOa, RecyclerView.VI3TfJlk.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z10);
                return;
            } else {
                oqgjooY(view, RecyclerView.VI3TfJlk.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), this.lw3QOa, z10);
                return;
            }
        }
        if (this.xINpNt2d == 1) {
            oqgjooY(view, RecyclerView.VI3TfJlk.getChildMeasureSpec(this.fdmP9GD, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).width, false), RecyclerView.VI3TfJlk.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z10);
        } else {
            oqgjooY(view, RecyclerView.VI3TfJlk.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), RecyclerView.VI3TfJlk.getChildMeasureSpec(this.fdmP9GD, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, false), z10);
        }
    }

    public boolean iQPti(RecyclerView.IMpOqqn iMpOqqn, AAnYcst aAnYcst) {
        int i10;
        if (!iMpOqqn.osx7Pl0E() && (i10 = this.zigsCJW) != -1) {
            if (i10 >= 0 && i10 < iMpOqqn.aXYSYCVY()) {
                SavedState savedState = this.ytgMq;
                if (savedState == null || savedState.njNibPNp == -1 || savedState.gmzPK < 1) {
                    View viewFindViewByPosition = findViewByPosition(this.zigsCJW);
                    if (viewFindViewByPosition != null) {
                        aAnYcst.eszJ2B0a = this.dNE3s ? rrOpSI() : m7KrVcu();
                        if (this.ca3iT != Integer.MIN_VALUE) {
                            if (aAnYcst.eLbhX59K) {
                                aAnYcst.aXYSYCVY = (this.gmzPK.rjljd6i() - this.ca3iT) - this.gmzPK.zDWsfFRp(viewFindViewByPosition);
                            } else {
                                aAnYcst.aXYSYCVY = (this.gmzPK.uYRSwDm() + this.ca3iT) - this.gmzPK.dUI84(viewFindViewByPosition);
                            }
                            return true;
                        }
                        if (this.gmzPK.ivfTYNl(viewFindViewByPosition) > this.gmzPK.yxejkub()) {
                            aAnYcst.aXYSYCVY = aAnYcst.eLbhX59K ? this.gmzPK.rjljd6i() : this.gmzPK.uYRSwDm();
                            return true;
                        }
                        int iDUI84 = this.gmzPK.dUI84(viewFindViewByPosition) - this.gmzPK.uYRSwDm();
                        if (iDUI84 < 0) {
                            aAnYcst.aXYSYCVY = -iDUI84;
                            return true;
                        }
                        int iRjljd6i = this.gmzPK.rjljd6i() - this.gmzPK.zDWsfFRp(viewFindViewByPosition);
                        if (iRjljd6i < 0) {
                            aAnYcst.aXYSYCVY = iRjljd6i;
                            return true;
                        }
                        aAnYcst.aXYSYCVY = Integer.MIN_VALUE;
                    } else {
                        int i11 = this.zigsCJW;
                        aAnYcst.eszJ2B0a = i11;
                        int i12 = this.ca3iT;
                        if (i12 == Integer.MIN_VALUE) {
                            aAnYcst.eLbhX59K = mK94T(i11) == 1;
                            aAnYcst.eszJ2B0a();
                        } else {
                            aAnYcst.aXYSYCVY(i12);
                        }
                        aAnYcst.zDWsfFRp = true;
                    }
                } else {
                    aAnYcst.aXYSYCVY = Integer.MIN_VALUE;
                    aAnYcst.eszJ2B0a = this.zigsCJW;
                }
                return true;
            }
            this.zigsCJW = -1;
            this.ca3iT = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean isAutoMeasureEnabled() {
        return this.xnFvJEz != 0;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public final RFQ3AA8 jNLC3lHE(SFMiYa sFMiYa) {
        int i10;
        int i11;
        int i12;
        if (pXVfQS(sFMiYa.ivfTYNl)) {
            i11 = this.njNibPNp - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = this.njNibPNp;
            i11 = 0;
            i12 = 1;
        }
        RFQ3AA8 rfq3aa8 = null;
        if (sFMiYa.ivfTYNl == 1) {
            int iUYRSwDm = this.gmzPK.uYRSwDm();
            int i13 = IntCompanionObject.MAX_VALUE;
            while (i11 != i10) {
                RFQ3AA8 rfq3aa9 = this.vo5p9AUA[i11];
                int iUYRSwDm2 = rfq3aa9.uYRSwDm(iUYRSwDm);
                if (iUYRSwDm2 < i13) {
                    rfq3aa8 = rfq3aa9;
                    i13 = iUYRSwDm2;
                }
                i11 += i12;
            }
            return rfq3aa8;
        }
        int iRjljd6i = this.gmzPK.rjljd6i();
        int i14 = Integer.MIN_VALUE;
        while (i11 != i10) {
            RFQ3AA8 rfq3aa10 = this.vo5p9AUA[i11];
            int iJAM6dcNA = rfq3aa10.jAM6dcNA(iRjljd6i);
            if (iJAM6dcNA > i14) {
                rfq3aa8 = rfq3aa10;
                i14 = iJAM6dcNA;
            }
            i11 += i12;
        }
        return rfq3aa8;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    public final void kOOHmYh(int i10, int i11, int i12) {
        int i13;
        int i14;
        int iRrOpSI;
        int iRrOpSI2 = this.dNE3s ? rrOpSI() : m7KrVcu();
        if (i12 == 8) {
            if (i10 < i11) {
                i13 = i11 + 1;
            } else {
                i13 = i10 + 1;
                i14 = i11;
            }
            this.bBHqyf.oZ7qYn(i14);
            if (i12 != 1) {
                this.bBHqyf.zPJpxWz(i10, i11);
            } else if (i12 != 2) {
                this.bBHqyf.qLLw0g(i10, i11);
            } else if (i12 == 8) {
                this.bBHqyf.qLLw0g(i10, 1);
                this.bBHqyf.zPJpxWz(i11, 1);
            }
            if (i13 <= iRrOpSI2) {
                return;
            }
            if (this.dNE3s) {
                iRrOpSI = m7KrVcu();
            } else {
                iRrOpSI = rrOpSI();
            }
            if (i14 <= iRrOpSI) {
                requestLayout();
            }
        }
        i13 = i10 + i11;
        i14 = i10;
        this.bBHqyf.oZ7qYn(i14);
        if (i12 != 1) {
            this.bBHqyf.zPJpxWz(i10, i11);
        } else if (i12 != 2) {
            this.bBHqyf.qLLw0g(i10, i11);
        } else if (i12 == 8) {
            this.bBHqyf.qLLw0g(i10, 1);
            this.bBHqyf.zPJpxWz(i11, 1);
        }
        if (i13 <= iRrOpSI2) {
            return;
        }
        if (this.dNE3s) {
            iRrOpSI = m7KrVcu();
        } else {
            iRrOpSI = rrOpSI();
        }
        if (i14 <= iRrOpSI) {
            requestLayout();
        }
    }

    public int m7KrVcu() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    public final int mK94T(int i10) {
        if (getChildCount() == 0) {
            return this.dNE3s ? 1 : -1;
        }
        return (i10 < m7KrVcu()) != this.dNE3s ? -1 : 1;
    }

    public View myMyVU(boolean z10) {
        int iUYRSwDm = this.gmzPK.uYRSwDm();
        int iRjljd6i = this.gmzPK.rjljd6i();
        int childCount = getChildCount();
        View view = null;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int iDUI84 = this.gmzPK.dUI84(childAt);
            if (this.gmzPK.zDWsfFRp(childAt) > iUYRSwDm && iDUI84 < iRjljd6i) {
                if (iDUI84 >= iUYRSwDm || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final void n84TFkA9(View view) {
        for (int i10 = this.njNibPNp - 1; i10 >= 0; i10--) {
            this.vo5p9AUA[i10].eszJ2B0a(view);
        }
    }

    public final boolean nyeBEo(RFQ3AA8 rfq3aa8) {
        if (this.dNE3s) {
            if (rfq3aa8.uTIfLNK0() < this.gmzPK.rjljd6i()) {
                ArrayList arrayList = rfq3aa8.eszJ2B0a;
                return !rfq3aa8.mTWLV((View) arrayList.get(arrayList.size() - 1)).fdmP9GD;
            }
        } else if (rfq3aa8.rJCQt16() > this.gmzPK.uYRSwDm()) {
            return !rfq3aa8.mTWLV((View) rfq3aa8.eszJ2B0a.get(0)).fdmP9GD;
        }
        return false;
    }

    public final void oFBLnx7(RecyclerView.Jg4Z0Io9 jg4Z0Io9, SFMiYa sFMiYa) {
        int iMin;
        if (!sFMiYa.eszJ2B0a || sFMiYa.rjljd6i) {
            return;
        }
        if (sFMiYa.aXYSYCVY == 0) {
            if (sFMiYa.ivfTYNl == -1) {
                gbFHS2(jg4Z0Io9, sFMiYa.dUI84);
                return;
            } else {
                supclA(jg4Z0Io9, sFMiYa.osx7Pl0E);
                return;
            }
        }
        if (sFMiYa.ivfTYNl == -1) {
            int i10 = sFMiYa.osx7Pl0E;
            int iYiLiUsMh = i10 - yiLiUsMh(i10);
            gbFHS2(jg4Z0Io9, iYiLiUsMh < 0 ? sFMiYa.dUI84 : sFMiYa.dUI84 - Math.min(iYiLiUsMh, sFMiYa.aXYSYCVY));
        } else {
            int iGOqrBax = gOqrBax(sFMiYa.dUI84) - sFMiYa.dUI84;
            if (iGOqrBax < 0) {
                iMin = sFMiYa.osx7Pl0E;
            } else {
                iMin = Math.min(iGOqrBax, sFMiYa.aXYSYCVY) + sFMiYa.osx7Pl0E;
            }
            supclA(jg4Z0Io9, iMin);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void offsetChildrenHorizontal(int i10) {
        super.offsetChildrenHorizontal(i10);
        for (int i11 = 0; i11 < this.njNibPNp; i11++) {
            this.vo5p9AUA[i11].oyaOvpOs(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void offsetChildrenVertical(int i10) {
        super.offsetChildrenVertical(i10);
        for (int i11 = 0; i11 < this.njNibPNp; i11++) {
            this.vo5p9AUA[i11].oyaOvpOs(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onAdapterChanged(RecyclerView.GU39Hcg gU39Hcg, RecyclerView.GU39Hcg gU39Hcg2) {
        this.bBHqyf.aXYSYCVY();
        for (int i10 = 0; i10 < this.njNibPNp; i10++) {
            this.vo5p9AUA[i10].ivfTYNl();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Jg4Z0Io9 jg4Z0Io9) {
        super.onDetachedFromWindow(recyclerView, jg4Z0Io9);
        removeCallbacks(this.lxTJQA);
        for (int i10 = 0; i10 < this.njNibPNp; i10++) {
            this.vo5p9AUA[i10].ivfTYNl();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public View onFocusSearchFailed(View view, int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        View viewFindContainingItemView;
        View viewYxejkub;
        if (getChildCount() == 0 || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        qCP0O();
        int iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i10);
        if (iConvertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) viewFindContainingItemView.getLayoutParams();
        boolean z10 = layoutParams.fdmP9GD;
        RFQ3AA8 rfq3aa8 = layoutParams.xINpNt2d;
        int iRrOpSI = iConvertFocusDirectionToLayoutDirection == 1 ? rrOpSI() : m7KrVcu();
        pGHyP(iRrOpSI, iMpOqqn);
        e13FQ6(iConvertFocusDirectionToLayoutDirection);
        SFMiYa sFMiYa = this.vskcqLTQ;
        sFMiYa.eLbhX59K = sFMiYa.zDWsfFRp + iRrOpSI;
        sFMiYa.aXYSYCVY = (int) (this.gmzPK.yxejkub() * 0.33333334f);
        SFMiYa sFMiYa2 = this.vskcqLTQ;
        sFMiYa2.oZ7qYn = true;
        sFMiYa2.eszJ2B0a = false;
        ceTXybVl(jg4Z0Io9, sFMiYa2, iMpOqqn);
        this.cOkM2 = this.dNE3s;
        if (!z10 && (viewYxejkub = rfq3aa8.yxejkub(iRrOpSI, iConvertFocusDirectionToLayoutDirection)) != null && viewYxejkub != viewFindContainingItemView) {
            return viewYxejkub;
        }
        if (pXVfQS(iConvertFocusDirectionToLayoutDirection)) {
            for (int i11 = this.njNibPNp - 1; i11 >= 0; i11--) {
                View viewYxejkub2 = this.vo5p9AUA[i11].yxejkub(iRrOpSI, iConvertFocusDirectionToLayoutDirection);
                if (viewYxejkub2 != null && viewYxejkub2 != viewFindContainingItemView) {
                    return viewYxejkub2;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.njNibPNp; i12++) {
                View viewYxejkub3 = this.vo5p9AUA[i12].yxejkub(iRrOpSI, iConvertFocusDirectionToLayoutDirection);
                if (viewYxejkub3 != null && viewYxejkub3 != viewFindContainingItemView) {
                    return viewYxejkub3;
                }
            }
        }
        boolean z11 = (this.pz7TsV ^ true) == (iConvertFocusDirectionToLayoutDirection == -1);
        if (!z10) {
            View viewFindViewByPosition = findViewByPosition(z11 ? rfq3aa8.osx7Pl0E() : rfq3aa8.dUI84());
            if (viewFindViewByPosition != null && viewFindViewByPosition != viewFindContainingItemView) {
                return viewFindViewByPosition;
            }
        }
        if (pXVfQS(iConvertFocusDirectionToLayoutDirection)) {
            for (int i13 = this.njNibPNp - 1; i13 >= 0; i13--) {
                if (i13 != rfq3aa8.ivfTYNl) {
                    View viewFindViewByPosition2 = findViewByPosition(z11 ? this.vo5p9AUA[i13].osx7Pl0E() : this.vo5p9AUA[i13].dUI84());
                    if (viewFindViewByPosition2 != null && viewFindViewByPosition2 != viewFindContainingItemView) {
                        return viewFindViewByPosition2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.njNibPNp; i14++) {
                View viewFindViewByPosition3 = findViewByPosition(z11 ? this.vo5p9AUA[i14].osx7Pl0E() : this.vo5p9AUA[i14].dUI84());
                if (viewFindViewByPosition3 != null && viewFindViewByPosition3 != viewFindContainingItemView) {
                    return viewFindViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewMyMyVU = myMyVU(false);
            View viewF4bPf = f4bPf(false);
            if (viewMyMyVU == null || viewF4bPf == null) {
                return;
            }
            int position = getPosition(viewMyMyVU);
            int position2 = getPosition(viewF4bPf);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        kOOHmYh(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsChanged(RecyclerView recyclerView) {
        this.bBHqyf.aXYSYCVY();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        kOOHmYh(i10, i11, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        kOOHmYh(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        kOOHmYh(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onLayoutChildren(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        dhljW(jg4Z0Io9, iMpOqqn, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onLayoutCompleted(RecyclerView.IMpOqqn iMpOqqn) {
        super.onLayoutCompleted(iMpOqqn);
        this.zigsCJW = -1;
        this.ca3iT = Integer.MIN_VALUE;
        this.ytgMq = null;
        this.kEFka3.eLbhX59K();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.ytgMq = savedState;
            if (this.zigsCJW != -1) {
                savedState.eszJ2B0a();
                this.ytgMq.aXYSYCVY();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public Parcelable onSaveInstanceState() {
        int iJAM6dcNA;
        int iUYRSwDm;
        int[] iArr;
        if (this.ytgMq != null) {
            return new SavedState(this.ytgMq);
        }
        SavedState savedState = new SavedState();
        savedState.pz7TsV = this.pz7TsV;
        savedState.dNE3s = this.cOkM2;
        savedState.i2VlO = this.sRtu3PUY;
        LazySpanLookup lazySpanLookup = this.bBHqyf;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.eszJ2B0a) == null) {
            savedState.xINpNt2d = 0;
        } else {
            savedState.fdmP9GD = iArr;
            savedState.xINpNt2d = iArr.length;
            savedState.vskcqLTQ = lazySpanLookup.aXYSYCVY;
        }
        if (getChildCount() <= 0) {
            savedState.njNibPNp = -1;
            savedState.vo5p9AUA = -1;
            savedState.gmzPK = 0;
            return savedState;
        }
        savedState.njNibPNp = this.cOkM2 ? rrOpSI() : m7KrVcu();
        savedState.vo5p9AUA = sgXstV();
        int i10 = this.njNibPNp;
        savedState.gmzPK = i10;
        savedState.zYD7SXW6 = new int[i10];
        for (int i11 = 0; i11 < this.njNibPNp; i11++) {
            if (this.cOkM2) {
                iJAM6dcNA = this.vo5p9AUA[i11].uYRSwDm(Integer.MIN_VALUE);
                if (iJAM6dcNA != Integer.MIN_VALUE) {
                    iUYRSwDm = this.gmzPK.rjljd6i();
                    iJAM6dcNA -= iUYRSwDm;
                }
            } else {
                iJAM6dcNA = this.vo5p9AUA[i11].jAM6dcNA(Integer.MIN_VALUE);
                if (iJAM6dcNA != Integer.MIN_VALUE) {
                    iUYRSwDm = this.gmzPK.uYRSwDm();
                    iJAM6dcNA -= iUYRSwDm;
                }
            }
            savedState.zYD7SXW6[i11] = iJAM6dcNA;
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onScrollStateChanged(int i10) {
        if (i10 == 0) {
            eTQUrp();
        }
    }

    public final void pGHyP(int i10, RecyclerView.IMpOqqn iMpOqqn) {
        int iYxejkub;
        int iYxejkub2;
        int iELbhX59K;
        SFMiYa sFMiYa = this.vskcqLTQ;
        boolean z10 = false;
        sFMiYa.aXYSYCVY = 0;
        sFMiYa.eLbhX59K = i10;
        if (!isSmoothScrolling() || (iELbhX59K = iMpOqqn.eLbhX59K()) == -1) {
            iYxejkub = 0;
            iYxejkub2 = 0;
        } else {
            if (this.dNE3s == (iELbhX59K < i10)) {
                iYxejkub = this.gmzPK.yxejkub();
                iYxejkub2 = 0;
            } else {
                iYxejkub2 = this.gmzPK.yxejkub();
                iYxejkub = 0;
            }
        }
        if (getClipToPadding()) {
            this.vskcqLTQ.osx7Pl0E = this.gmzPK.uYRSwDm() - iYxejkub2;
            this.vskcqLTQ.dUI84 = this.gmzPK.rjljd6i() + iYxejkub;
        } else {
            this.vskcqLTQ.dUI84 = this.gmzPK.oZ7qYn() + iYxejkub;
            this.vskcqLTQ.osx7Pl0E = -iYxejkub2;
        }
        SFMiYa sFMiYa2 = this.vskcqLTQ;
        sFMiYa2.oZ7qYn = false;
        sFMiYa2.eszJ2B0a = true;
        if (this.gmzPK.q1ORKN() == 0 && this.gmzPK.oZ7qYn() == 0) {
            z10 = true;
        }
        sFMiYa2.rjljd6i = z10;
    }

    public final boolean pXVfQS(int i10) {
        if (this.xINpNt2d == 0) {
            return (i10 == -1) != this.dNE3s;
        }
        return ((i10 == -1) == this.dNE3s) == isLayoutRTL();
    }

    public void rCZ0V(RecyclerView.IMpOqqn iMpOqqn, AAnYcst aAnYcst) {
        if (iQPti(iMpOqqn, aAnYcst) || yRhi0ouT(iMpOqqn, aAnYcst)) {
            return;
        }
        aAnYcst.eszJ2B0a();
        aAnYcst.eszJ2B0a = 0;
    }

    public int rrOpSI() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    public boolean sMxPLer() {
        int iUYRSwDm = this.vo5p9AUA[0].uYRSwDm(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.njNibPNp; i10++) {
            if (this.vo5p9AUA[i10].uYRSwDm(Integer.MIN_VALUE) != iUYRSwDm) {
                return false;
            }
        }
        return true;
    }

    public final void sVizei(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, boolean z10) {
        int iUYRSwDm;
        int iBzHsCEa = bzHsCEa(IntCompanionObject.MAX_VALUE);
        if (iBzHsCEa != Integer.MAX_VALUE && (iUYRSwDm = iBzHsCEa - this.gmzPK.uYRSwDm()) > 0) {
            int iScrollBy = iUYRSwDm - scrollBy(iUYRSwDm, jg4Z0Io9, iMpOqqn);
            if (!z10 || iScrollBy <= 0) {
                return;
            }
            this.gmzPK.rtsRj(-iScrollBy);
        }
    }

    public int scrollBy(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        baBvqf(i10, iMpOqqn);
        int iCeTXybVl = ceTXybVl(jg4Z0Io9, this.vskcqLTQ, iMpOqqn);
        if (this.vskcqLTQ.aXYSYCVY >= iCeTXybVl) {
            i10 = i10 < 0 ? -iCeTXybVl : iCeTXybVl;
        }
        this.gmzPK.rtsRj(-i10);
        this.cOkM2 = this.dNE3s;
        SFMiYa sFMiYa = this.vskcqLTQ;
        sFMiYa.aXYSYCVY = 0;
        oFBLnx7(jg4Z0Io9, sFMiYa);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int scrollHorizontallyBy(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        return scrollBy(i10, jg4Z0Io9, iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void scrollToPosition(int i10) {
        SavedState savedState = this.ytgMq;
        if (savedState != null && savedState.njNibPNp != i10) {
            savedState.eszJ2B0a();
        }
        this.zigsCJW = i10;
        this.ca3iT = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int scrollVerticallyBy(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        return scrollBy(i10, jg4Z0Io9, iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void setMeasuredDimension(Rect rect, int i10, int i11) {
        int iChooseSize;
        int iChooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.xINpNt2d == 1) {
            iChooseSize2 = RecyclerView.VI3TfJlk.chooseSize(i11, rect.height() + paddingTop, getMinimumHeight());
            iChooseSize = RecyclerView.VI3TfJlk.chooseSize(i10, (this.fdmP9GD * this.njNibPNp) + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.VI3TfJlk.chooseSize(i10, rect.width() + paddingLeft, getMinimumWidth());
            iChooseSize2 = RecyclerView.VI3TfJlk.chooseSize(i11, (this.fdmP9GD * this.njNibPNp) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    public void setOrientation(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i10 == this.xINpNt2d) {
            return;
        }
        this.xINpNt2d = i10;
        JmXmcSi jmXmcSi = this.gmzPK;
        this.gmzPK = this.zYD7SXW6;
        this.zYD7SXW6 = jmXmcSi;
        requestLayout();
    }

    public void setReverseLayout(boolean z10) {
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.ytgMq;
        if (savedState != null && savedState.pz7TsV != z10) {
            savedState.pz7TsV = z10;
        }
        this.pz7TsV = z10;
        requestLayout();
    }

    public void setSpanCount(int i10) {
        assertNotInLayoutOrScroll(null);
        if (i10 != this.njNibPNp) {
            akPTh9t();
            this.njNibPNp = i10;
            this.i2VlO = new BitSet(this.njNibPNp);
            this.vo5p9AUA = new RFQ3AA8[this.njNibPNp];
            for (int i11 = 0; i11 < this.njNibPNp; i11++) {
                this.vo5p9AUA[i11] = new RFQ3AA8(i11);
            }
            requestLayout();
        }
    }

    public int sgXstV() {
        View viewF4bPf = this.dNE3s ? f4bPf(true) : myMyVU(true);
        if (viewF4bPf == null) {
            return -1;
        }
        return getPosition(viewF4bPf);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn, int i10) {
        U080F u080f = new U080F(recyclerView.getContext());
        u080f.setTargetPosition(i10);
        startSmoothScroll(u080f);
    }

    public final void supclA(RecyclerView.Jg4Z0Io9 jg4Z0Io9, int i10) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.gmzPK.zDWsfFRp(childAt) > i10 || this.gmzPK.rJCQt16(childAt) > i10) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.fdmP9GD) {
                for (int i11 = 0; i11 < this.njNibPNp; i11++) {
                    if (this.vo5p9AUA[i11].eszJ2B0a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.njNibPNp; i12++) {
                    this.vo5p9AUA[i12].bsO5Vo();
                }
            } else if (layoutParams.xINpNt2d.eszJ2B0a.size() == 1) {
                return;
            } else {
                layoutParams.xINpNt2d.bsO5Vo();
            }
            removeAndRecycleView(childAt, jg4Z0Io9);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean supportsPredictiveItemAnimations() {
        return this.ytgMq == null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[SYNTHETIC] */
    public View wZvYQ() {
        int i10;
        View childAt;
        int iDUI84;
        int iDUI85;
        boolean z10;
        boolean z11;
        int iZDWsfFRp;
        int iZDWsfFRp2;
        int childCount = getChildCount();
        int i11 = childCount - 1;
        BitSet bitSet = new BitSet(this.njNibPNp);
        bitSet.set(0, this.njNibPNp, true);
        byte b10 = (this.xINpNt2d == 1 && isLayoutRTL()) ? (byte) 1 : (byte) -1;
        if (this.dNE3s) {
            childCount = -1;
        } else {
            i11 = 0;
        }
        int i12 = i11 < childCount ? 1 : -1;
        while (i11 != childCount) {
            View childAt2 = getChildAt(i11);
            LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
            if (!bitSet.get(layoutParams.xINpNt2d.ivfTYNl)) {
                if (!layoutParams.fdmP9GD && (i10 = i11 + i12) != childCount) {
                    childAt = getChildAt(i10);
                    if (this.dNE3s) {
                        iZDWsfFRp = this.gmzPK.zDWsfFRp(childAt2);
                        iZDWsfFRp2 = this.gmzPK.zDWsfFRp(childAt);
                        if (iZDWsfFRp >= iZDWsfFRp2) {
                            if (iZDWsfFRp == iZDWsfFRp2) {
                                if (layoutParams.xINpNt2d.ivfTYNl - ((LayoutParams) childAt.getLayoutParams()).xINpNt2d.ivfTYNl < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iDUI84 = this.gmzPK.dUI84(childAt2);
                        iDUI85 = this.gmzPK.dUI84(childAt);
                        if (iDUI84 <= iDUI85) {
                            if (iDUI84 == iDUI85) {
                                if (layoutParams.xINpNt2d.ivfTYNl - ((LayoutParams) childAt.getLayoutParams()).xINpNt2d.ivfTYNl < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            } else if (!nyeBEo(layoutParams.xINpNt2d)) {
                bitSet.clear(layoutParams.xINpNt2d.ivfTYNl);
                if (!layoutParams.fdmP9GD) {
                    childAt = getChildAt(i10);
                    if (this.dNE3s) {
                        iZDWsfFRp = this.gmzPK.zDWsfFRp(childAt2);
                        iZDWsfFRp2 = this.gmzPK.zDWsfFRp(childAt);
                        if (iZDWsfFRp >= iZDWsfFRp2) {
                            if (iZDWsfFRp == iZDWsfFRp2) {
                                if (layoutParams.xINpNt2d.ivfTYNl - ((LayoutParams) childAt.getLayoutParams()).xINpNt2d.ivfTYNl < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iDUI84 = this.gmzPK.dUI84(childAt2);
                        iDUI85 = this.gmzPK.dUI84(childAt);
                        if (iDUI84 <= iDUI85) {
                            if (iDUI84 == iDUI85) {
                                if (layoutParams.xINpNt2d.ivfTYNl - ((LayoutParams) childAt.getLayoutParams()).xINpNt2d.ivfTYNl < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            }
            return childAt2;
        }
        return null;
    }

    public final boolean yRhi0ouT(RecyclerView.IMpOqqn iMpOqqn, AAnYcst aAnYcst) {
        aAnYcst.eszJ2B0a = this.cOkM2 ? ydGaB1bU(iMpOqqn.aXYSYCVY()) : d3penA(iMpOqqn.aXYSYCVY());
        aAnYcst.aXYSYCVY = Integer.MIN_VALUE;
        return true;
    }

    public final int ydGaB1bU(int i10) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i10) {
                return position;
            }
        }
        return 0;
    }

    public final int yiLiUsMh(int i10) {
        int iJAM6dcNA = this.vo5p9AUA[0].jAM6dcNA(i10);
        for (int i11 = 1; i11 < this.njNibPNp; i11++) {
            int iJAM6dcNA2 = this.vo5p9AUA[i11].jAM6dcNA(i10);
            if (iJAM6dcNA2 > iJAM6dcNA) {
                iJAM6dcNA = iJAM6dcNA2;
            }
        }
        return iJAM6dcNA;
    }

    public final LazySpanLookup.FullSpanItem z3luKc(int i10) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.gmzPK = new int[this.njNibPNp];
        for (int i11 = 0; i11 < this.njNibPNp; i11++) {
            fullSpanItem.gmzPK[i11] = this.vo5p9AUA[i11].jAM6dcNA(i10) - i10;
        }
        return fullSpanItem;
    }

    public void zgyCN88q(int i10) {
        this.fdmP9GD = i10 / this.njNibPNp;
        this.lw3QOa = View.MeasureSpec.makeMeasureSpec(i10, this.zYD7SXW6.q1ORKN());
    }

    public final void zlPyDfl(View view) {
        for (int i10 = this.njNibPNp - 1; i10 >= 0; i10--) {
            this.vo5p9AUA[i10].sMxPLer(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LazySpanLookup {
        public List aXYSYCVY;
        public int[] eszJ2B0a;

        public void aXYSYCVY() {
            int[] iArr = this.eszJ2B0a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.aXYSYCVY = null;
        }

        public int dUI84(int i10) {
            int[] iArr = this.eszJ2B0a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        public void eLbhX59K(int i10) {
            int[] iArr = this.eszJ2B0a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.eszJ2B0a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[yxejkub(i10)];
                this.eszJ2B0a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.eszJ2B0a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public void eszJ2B0a(FullSpanItem fullSpanItem) {
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = new ArrayList();
            }
            int size = this.aXYSYCVY.size();
            for (int i10 = 0; i10 < size; i10++) {
                FullSpanItem fullSpanItem2 = (FullSpanItem) this.aXYSYCVY.get(i10);
                if (fullSpanItem2.njNibPNp == fullSpanItem.njNibPNp) {
                    this.aXYSYCVY.remove(i10);
                }
                if (fullSpanItem2.njNibPNp >= fullSpanItem.njNibPNp) {
                    this.aXYSYCVY.add(i10, fullSpanItem);
                    return;
                }
            }
            this.aXYSYCVY.add(fullSpanItem);
        }

        public FullSpanItem ivfTYNl(int i10, int i11, int i12, boolean z10) {
            List list = this.aXYSYCVY;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.aXYSYCVY.get(i13);
                int i14 = fullSpanItem.njNibPNp;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || fullSpanItem.vo5p9AUA == i12 || (z10 && fullSpanItem.zYD7SXW6))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public int oZ7qYn(int i10) {
            int[] iArr = this.eszJ2B0a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int iRjljd6i = rjljd6i(i10);
            if (iRjljd6i == -1) {
                int[] iArr2 = this.eszJ2B0a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.eszJ2B0a.length;
            }
            int iMin = Math.min(iRjljd6i + 1, this.eszJ2B0a.length);
            Arrays.fill(this.eszJ2B0a, i10, iMin, -1);
            return iMin;
        }

        public FullSpanItem osx7Pl0E(int i10) {
            List list = this.aXYSYCVY;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.aXYSYCVY.get(size);
                if (fullSpanItem.njNibPNp == i10) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public final void q1ORKN(int i10, int i11) {
            List list = this.aXYSYCVY;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.aXYSYCVY.get(size);
                int i12 = fullSpanItem.njNibPNp;
                if (i12 >= i10) {
                    fullSpanItem.njNibPNp = i12 + i11;
                }
            }
        }

        public void qLLw0g(int i10, int i11) {
            int[] iArr = this.eszJ2B0a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            eLbhX59K(i12);
            int[] iArr2 = this.eszJ2B0a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.eszJ2B0a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            uTIfLNK0(i10, i11);
        }

        public final int rjljd6i(int i10) {
            if (this.aXYSYCVY == null) {
                return -1;
            }
            FullSpanItem fullSpanItemOsx7Pl0E = osx7Pl0E(i10);
            if (fullSpanItemOsx7Pl0E != null) {
                this.aXYSYCVY.remove(fullSpanItemOsx7Pl0E);
            }
            int size = this.aXYSYCVY.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                }
                if (((FullSpanItem) this.aXYSYCVY.get(i11)).njNibPNp >= i10) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = (FullSpanItem) this.aXYSYCVY.get(i11);
            this.aXYSYCVY.remove(i11);
            return fullSpanItem.njNibPNp;
        }

        public final void uTIfLNK0(int i10, int i11) {
            List list = this.aXYSYCVY;
            if (list == null) {
                return;
            }
            int i12 = i10 + i11;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.aXYSYCVY.get(size);
                int i13 = fullSpanItem.njNibPNp;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.aXYSYCVY.remove(size);
                    } else {
                        fullSpanItem.njNibPNp = i13 - i11;
                    }
                }
            }
        }

        public void uYRSwDm(int i10, RFQ3AA8 rfq3aa8) {
            eLbhX59K(i10);
            this.eszJ2B0a[i10] = rfq3aa8.ivfTYNl;
        }

        public int yxejkub(int i10) {
            int length = this.eszJ2B0a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }

        public int zDWsfFRp(int i10) {
            List list = this.aXYSYCVY;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((FullSpanItem) this.aXYSYCVY.get(size)).njNibPNp >= i10) {
                        this.aXYSYCVY.remove(size);
                    }
                }
            }
            return oZ7qYn(i10);
        }

        public void zPJpxWz(int i10, int i11) {
            int[] iArr = this.eszJ2B0a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            eLbhX59K(i12);
            int[] iArr2 = this.eszJ2B0a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.eszJ2B0a, i10, i12, -1);
            q1ORKN(i10, i11);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new MY3jR();
            public int[] gmzPK;
            public int njNibPNp;
            public int vo5p9AUA;
            public boolean zYD7SXW6;

            /* JADX INFO: compiled from: Obfuscated */
            public class MY3jR implements Parcelable.Creator {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i10) {
                    return new FullSpanItem[i10];
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }
            }

            public FullSpanItem(Parcel parcel) {
                this.njNibPNp = parcel.readInt();
                this.vo5p9AUA = parcel.readInt();
                this.zYD7SXW6 = parcel.readInt() == 1;
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    this.gmzPK = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public int eszJ2B0a(int i10) {
                int[] iArr = this.gmzPK;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.njNibPNp + ", mGapDir=" + this.vo5p9AUA + ", mHasUnwantedGapAfter=" + this.zYD7SXW6 + ", mGapPerSpan=" + Arrays.toString(this.gmzPK) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.njNibPNp);
                parcel.writeInt(this.vo5p9AUA);
                parcel.writeInt(this.zYD7SXW6 ? 1 : 0);
                int[] iArr = this.gmzPK;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.gmzPK);
                }
            }

            public FullSpanItem() {
            }
        }
    }

    public StaggeredGridLayoutManager(int i10, int i11) {
        this.xINpNt2d = i11;
        setSpanCount(i10);
        this.vskcqLTQ = new SFMiYa();
        egsKh();
    }
}
