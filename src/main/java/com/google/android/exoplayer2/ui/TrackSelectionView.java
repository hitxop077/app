package com.google.android.exoplayer2.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.LzHtV;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import muq3905x.Db8eU7XV;
import muq3905x.DrXCNOo9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class TrackSelectionView extends LinearLayout {
    public Db8eU7XV bBHqyf;
    public Comparator cOkM2;
    public int ca3iT;
    public VX4rr dNE3s;
    public final SparseArray fdmP9GD;
    public final CheckedTextView gmzPK;
    public CheckedTextView[][] i2VlO;
    public final int njNibPNp;
    public boolean pz7TsV;
    public final LayoutInflater vo5p9AUA;
    public boolean vskcqLTQ;
    public final AAnYcst xINpNt2d;
    public boolean xnFvJEz;
    public final CheckedTextView zYD7SXW6;
    public nr8mxeqi.O5Z56VT6.MY3jR zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.onClick(view);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final int aXYSYCVY;
        public final LzHtV eLbhX59K;
        public final int eszJ2B0a;

        public RFQ3AA8(int i10, int i11, LzHtV lzHtV) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = lzHtV;
        }
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    public static int[] aXYSYCVY(int[] iArr, int i10) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArrCopyOf.length - 1] = i10;
        return iArrCopyOf;
    }

    public static int[] eLbhX59K(int[] iArr, int i10) {
        int[] iArr2 = new int[iArr.length - 1];
        int i11 = 0;
        for (int i12 : iArr) {
            if (i12 != i10) {
                iArr2[i11] = i12;
                i11++;
            }
        }
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(View view) {
        if (view == this.gmzPK) {
            ivfTYNl();
        } else if (view == this.zYD7SXW6) {
            zDWsfFRp();
        } else {
            osx7Pl0E(view);
        }
        rjljd6i();
    }

    public final boolean dUI84(int i10) {
        return this.vskcqLTQ && this.bBHqyf.aXYSYCVY(i10).njNibPNp > 1 && this.zigsCJW.eszJ2B0a(this.ca3iT, i10, false) != 0;
    }

    public boolean getIsDisabled() {
        return this.xnFvJEz;
    }

    public List<nr8mxeqi.Bv3FS.XbU7b> getOverrides() {
        ArrayList arrayList = new ArrayList(this.fdmP9GD.size());
        for (int i10 = 0; i10 < this.fdmP9GD.size(); i10++) {
            arrayList.add((nr8mxeqi.Bv3FS.XbU7b) this.fdmP9GD.valueAt(i10));
        }
        return arrayList;
    }

    public final void ivfTYNl() {
        this.xnFvJEz = true;
        this.fdmP9GD.clear();
    }

    public final boolean oZ7qYn() {
        return this.pz7TsV && this.bBHqyf.njNibPNp > 1;
    }

    public final void osx7Pl0E(View view) {
        this.xnFvJEz = false;
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) t3jmd7k.MY3jR.ivfTYNl(view.getTag());
        int i10 = rfq3aa8.eszJ2B0a;
        int i11 = rfq3aa8.aXYSYCVY;
        nr8mxeqi.Bv3FS.XbU7b xbU7b = (nr8mxeqi.Bv3FS.XbU7b) this.fdmP9GD.get(i10);
        t3jmd7k.MY3jR.ivfTYNl(this.zigsCJW);
        if (xbU7b == null) {
            if (!this.pz7TsV && this.fdmP9GD.size() > 0) {
                this.fdmP9GD.clear();
            }
            this.fdmP9GD.put(i10, new nr8mxeqi.Bv3FS.XbU7b(i10, i11));
            return;
        }
        int i12 = xbU7b.gmzPK;
        int[] iArr = xbU7b.vo5p9AUA;
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zDUI84 = dUI84(i10);
        boolean z10 = zDUI84 || oZ7qYn();
        if (zIsChecked && z10) {
            if (i12 == 1) {
                this.fdmP9GD.remove(i10);
                return;
            } else {
                this.fdmP9GD.put(i10, new nr8mxeqi.Bv3FS.XbU7b(i10, eLbhX59K(iArr, i11)));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (zDUI84) {
            this.fdmP9GD.put(i10, new nr8mxeqi.Bv3FS.XbU7b(i10, aXYSYCVY(iArr, i11)));
        } else {
            this.fdmP9GD.put(i10, new nr8mxeqi.Bv3FS.XbU7b(i10, i11));
        }
    }

    public final void rjljd6i() {
        this.gmzPK.setChecked(this.xnFvJEz);
        this.zYD7SXW6.setChecked(!this.xnFvJEz && this.fdmP9GD.size() == 0);
        for (int i10 = 0; i10 < this.i2VlO.length; i10++) {
            nr8mxeqi.Bv3FS.XbU7b xbU7b = (nr8mxeqi.Bv3FS.XbU7b) this.fdmP9GD.get(i10);
            int i11 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.i2VlO[i10];
                if (i11 < checkedTextViewArr.length) {
                    if (xbU7b != null) {
                        this.i2VlO[i10][i11].setChecked(xbU7b.aXYSYCVY(((RFQ3AA8) t3jmd7k.MY3jR.ivfTYNl(checkedTextViewArr[i11].getTag())).aXYSYCVY));
                    } else {
                        checkedTextViewArr[i11].setChecked(false);
                    }
                    i11++;
                }
            }
        }
    }

    public void setAllowAdaptiveSelections(boolean z10) {
        if (this.vskcqLTQ != z10) {
            this.vskcqLTQ = z10;
            zPJpxWz();
        }
    }

    public void setAllowMultipleOverrides(boolean z10) {
        if (this.pz7TsV != z10) {
            this.pz7TsV = z10;
            if (!z10 && this.fdmP9GD.size() > 1) {
                for (int size = this.fdmP9GD.size() - 1; size > 0; size--) {
                    this.fdmP9GD.remove(size);
                }
            }
            zPJpxWz();
        }
    }

    public void setShowDisableOption(boolean z10) {
        this.gmzPK.setVisibility(z10 ? 0 : 8);
    }

    public void setTrackNameProvider(VX4rr vX4rr) {
        this.dNE3s = (VX4rr) t3jmd7k.MY3jR.ivfTYNl(vX4rr);
        zPJpxWz();
    }

    public final void zDWsfFRp() {
        this.xnFvJEz = false;
        this.fdmP9GD.clear();
    }

    public final void zPJpxWz() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.zigsCJW == null) {
            this.gmzPK.setEnabled(false);
            this.zYD7SXW6.setEnabled(false);
            return;
        }
        this.gmzPK.setEnabled(true);
        this.zYD7SXW6.setEnabled(true);
        Db8eU7XV db8eU7XVOsx7Pl0E = this.zigsCJW.osx7Pl0E(this.ca3iT);
        this.bBHqyf = db8eU7XVOsx7Pl0E;
        this.i2VlO = new CheckedTextView[db8eU7XVOsx7Pl0E.njNibPNp][];
        boolean zOZ7qYn = oZ7qYn();
        int i10 = 0;
        while (true) {
            Db8eU7XV db8eU7XV = this.bBHqyf;
            if (i10 >= db8eU7XV.njNibPNp) {
                rjljd6i();
                return;
            }
            DrXCNOo9 drXCNOo9AXYSYCVY = db8eU7XV.aXYSYCVY(i10);
            boolean zDUI84 = dUI84(i10);
            CheckedTextView[][] checkedTextViewArr = this.i2VlO;
            int i11 = drXCNOo9AXYSYCVY.njNibPNp;
            checkedTextViewArr[i10] = new CheckedTextView[i11];
            RFQ3AA8[] rfq3aa8Arr = new RFQ3AA8[i11];
            for (int i12 = 0; i12 < drXCNOo9AXYSYCVY.njNibPNp; i12++) {
                rfq3aa8Arr[i12] = new RFQ3AA8(i10, i12, drXCNOo9AXYSYCVY.eLbhX59K(i12));
            }
            Comparator comparator = this.cOkM2;
            if (comparator != null) {
                Arrays.sort(rfq3aa8Arr, comparator);
            }
            for (int i13 = 0; i13 < i11; i13++) {
                if (i13 == 0) {
                    addView(this.vo5p9AUA.inflate(Gyx10a.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.vo5p9AUA.inflate((zDUI84 || zOZ7qYn) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.njNibPNp);
                checkedTextView.setText(this.dNE3s.eszJ2B0a(rfq3aa8Arr[i13].eLbhX59K));
                checkedTextView.setTag(rfq3aa8Arr[i13]);
                if (this.zigsCJW.dUI84(this.ca3iT, i10, i13) == 4) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.xINpNt2d);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.i2VlO[i10][i13] = checkedTextView;
                addView(checkedTextView);
            }
            i10++;
        }
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOrientation(1);
        this.fdmP9GD = new SparseArray();
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.njNibPNp = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.vo5p9AUA = layoutInflaterFrom;
        AAnYcst aAnYcst = new AAnYcst();
        this.xINpNt2d = aAnYcst;
        this.dNE3s = new XbU7b(getResources());
        this.bBHqyf = Db8eU7XV.zYD7SXW6;
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.gmzPK = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(O5Z56VT6.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(aAnYcst);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(Gyx10a.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.zYD7SXW6 = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(O5Z56VT6.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(aAnYcst);
        addView(checkedTextView2);
    }
}
