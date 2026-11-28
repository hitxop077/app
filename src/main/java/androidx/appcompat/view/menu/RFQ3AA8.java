package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 implements HicDZW, AdapterView.OnItemClickListener {
    public MY3jR dNE3s;
    public int fdmP9GD;
    public N1vNRFSd gmzPK;
    public int i2VlO;
    public Context njNibPNp;
    public HicDZW.MY3jR pz7TsV;
    public LayoutInflater vo5p9AUA;
    public int vskcqLTQ;
    public int xINpNt2d;
    public ExpandedMenuView zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends BaseAdapter {
        public int njNibPNp = -1;

        public MY3jR() {
            eszJ2B0a();
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public W7Cnq5 getItem(int i10) {
            ArrayList arrayListNyeBEo = RFQ3AA8.this.gmzPK.nyeBEo();
            int i11 = i10 + RFQ3AA8.this.xINpNt2d;
            int i12 = this.njNibPNp;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return (W7Cnq5) arrayListNyeBEo.get(i11);
        }

        public void eszJ2B0a() {
            W7Cnq5 w7Cnq5C1pvtY = RFQ3AA8.this.gmzPK.c1pvtY();
            if (w7Cnq5C1pvtY != null) {
                ArrayList arrayListNyeBEo = RFQ3AA8.this.gmzPK.nyeBEo();
                int size = arrayListNyeBEo.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (((W7Cnq5) arrayListNyeBEo.get(i10)) == w7Cnq5C1pvtY) {
                        this.njNibPNp = i10;
                        return;
                    }
                }
            }
            this.njNibPNp = -1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = RFQ3AA8.this.gmzPK.nyeBEo().size() - RFQ3AA8.this.xINpNt2d;
            return this.njNibPNp < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                view = rfq3aa8.vo5p9AUA.inflate(rfq3aa8.vskcqLTQ, viewGroup, false);
            }
            ((JQAVH.MY3jR) view).ivfTYNl(getItem(i10), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            eszJ2B0a();
            super.notifyDataSetChanged();
        }
    }

    public RFQ3AA8(Context context, int i10) {
        this(i10, 0);
        this.njNibPNp = context;
        this.vo5p9AUA = LayoutInflater.from(context);
    }

    public ListAdapter aXYSYCVY() {
        if (this.dNE3s == null) {
            this.dNE3s = new MY3jR();
        }
        return this.dNE3s;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean dUI84(N1vNRFSd n1vNRFSd, W7Cnq5 w7Cnq5) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean eLbhX59K(N1vNRFSd n1vNRFSd, W7Cnq5 w7Cnq5) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void eszJ2B0a(N1vNRFSd n1vNRFSd, boolean z10) {
        HicDZW.MY3jR mY3jR = this.pz7TsV;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(n1vNRFSd, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public int getId() {
        return this.i2VlO;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void ivfTYNl(boolean z10) {
        MY3jR mY3jR = this.dNE3s;
        if (mY3jR != null) {
            mY3jR.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void oZ7qYn(Context context, N1vNRFSd n1vNRFSd) {
        if (this.fdmP9GD != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.fdmP9GD);
            this.njNibPNp = contextThemeWrapper;
            this.vo5p9AUA = LayoutInflater.from(contextThemeWrapper);
        } else if (this.njNibPNp != null) {
            this.njNibPNp = context;
            if (this.vo5p9AUA == null) {
                this.vo5p9AUA = LayoutInflater.from(context);
            }
        }
        this.gmzPK = n1vNRFSd;
        MY3jR mY3jR = this.dNE3s;
        if (mY3jR != null) {
            mY3jR.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.gmzPK.fIz14cTt(this.dNE3s.getItem(i10), this, 0);
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean osx7Pl0E() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean q1ORKN(Bv3FS bv3FS) {
        if (!bv3FS.hasVisibleItems()) {
            return false;
        }
        new XbU7b(bv3FS).zDWsfFRp(null);
        HicDZW.MY3jR mY3jR = this.pz7TsV;
        if (mY3jR == null) {
            return true;
        }
        mY3jR.aXYSYCVY(bv3FS);
        return true;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void qLLw0g(Parcelable parcelable) {
        uTIfLNK0((Bundle) parcelable);
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void rjljd6i(HicDZW.MY3jR mY3jR) {
        this.pz7TsV = mY3jR;
    }

    public void uTIfLNK0(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.zYD7SXW6.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public void uYRSwDm(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.zYD7SXW6;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public Parcelable zDWsfFRp() {
        if (this.zYD7SXW6 == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        uYRSwDm(bundle);
        return bundle;
    }

    public JQAVH zPJpxWz(ViewGroup viewGroup) {
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = (ExpandedMenuView) this.vo5p9AUA.inflate(phbrmr.W7Cnq5.abc_expanded_menu_layout, viewGroup, false);
            if (this.dNE3s == null) {
                this.dNE3s = new MY3jR();
            }
            this.zYD7SXW6.setAdapter((ListAdapter) this.dNE3s);
            this.zYD7SXW6.setOnItemClickListener(this);
        }
        return this.zYD7SXW6;
    }

    public RFQ3AA8(int i10, int i11) {
        this.vskcqLTQ = i10;
        this.fdmP9GD = i11;
    }
}
