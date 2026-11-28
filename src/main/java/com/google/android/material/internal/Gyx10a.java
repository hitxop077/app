package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Gyx10a implements androidx.appcompat.view.menu.HicDZW {
    public int aunfN;
    public ColorStateList bBHqyf;
    public RippleDrawable cOkM2;
    public ColorStateList ca3iT;
    public ColorStateList dNE3s;
    public int egwiL;
    public RFQ3AA8 fdmP9GD;
    public androidx.appcompat.view.menu.HicDZW.MY3jR gmzPK;
    public int gzG2nSGx;
    public int jac3rpKK;
    public int kEFka3;
    public int lw3QOa;
    public boolean lxTJQA;
    public int nhkrxQ;
    public NavigationMenuView njNibPNp;
    public int qLTwSRg;
    public int sRtu3PUY;
    public int unpHX;
    public LinearLayout vo5p9AUA;
    public LayoutInflater vskcqLTQ;
    public int xINpNt2d;
    public Drawable xnFvJEz;
    public int ytgMq;
    public androidx.appcompat.view.menu.N1vNRFSd zYD7SXW6;
    public int pz7TsV = 0;
    public int i2VlO = 0;
    public boolean zigsCJW = true;
    public boolean c7YX1WU9 = true;
    public int hPPIn = -1;
    public final View.OnClickListener tEbMphw = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends Bv3FS {
        public AAnYcst(View view) {
            super(view);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class Bv3FS extends RecyclerView.GMtmhHQ {
        public Bv3FS(View view) {
            super(view);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg extends androidx.recyclerview.widget.XR9Xco {
        public GU39Hcg(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.XR9Xco, androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, n61oxo9k.LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            lksRT6.aB0u11(n61oxo9k.LksRT6.XbU7b.eLbhX59K(Gyx10a.this.fdmP9GD.mTWLV(), 1, false));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW extends Bv3FS {
        public HicDZW(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(g13xi.HicDZW.design_navigation_item, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JQAVH extends Bv3FS {
        public JQAVH(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(g13xi.HicDZW.design_navigation_item_separator, viewGroup, false));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI extends Bv3FS {
        public Lx1jI(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(g13xi.HicDZW.design_navigation_item_subheader, viewGroup, false));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z10 = true;
            Gyx10a.this.kOOHmYh(true);
            androidx.appcompat.view.menu.W7Cnq5 itemData = ((NavigationMenuItemView) view).getItemData();
            Gyx10a gyx10a = Gyx10a.this;
            boolean zFIz14cTt = gyx10a.zYD7SXW6.fIz14cTt(itemData, gyx10a, 0);
            if (itemData != null && itemData.isCheckable() && zFIz14cTt) {
                Gyx10a.this.fdmP9GD.sMxPLer(itemData);
            } else {
                z10 = false;
            }
            Gyx10a.this.kOOHmYh(false);
            if (z10) {
                Gyx10a.this.ivfTYNl(false);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends RecyclerView.GU39Hcg {
        public boolean gmzPK;
        public final ArrayList njNibPNp = new ArrayList();
        public androidx.appcompat.view.menu.W7Cnq5 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends androidx.core.view.MY3jR {
            public final /* synthetic */ boolean aXYSYCVY;
            public final /* synthetic */ int eszJ2B0a;

            public MY3jR(int i10, boolean z10) {
                this.eszJ2B0a = i10;
                this.aXYSYCVY = z10;
            }

            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(View view, n61oxo9k.LksRT6 lksRT6) {
                super.onInitializeAccessibilityNodeInfo(view, lksRT6);
                lksRT6.sgCXktTD(n61oxo9k.LksRT6.W7Cnq5.osx7Pl0E(RFQ3AA8.this.zPJpxWz(this.eszJ2B0a), 1, 1, 1, this.aXYSYCVY, view.isSelected()));
            }
        }

        public RFQ3AA8() {
            oyaOvpOs();
        }

        public final void bsO5Vo(View view, int i10, boolean z10) {
            B7egvu.iQPti(view, new MY3jR(i10, z10));
        }

        public void c1pvtY(boolean z10) {
            this.gmzPK = z10;
        }

        public void eImdmIyv() {
            oyaOvpOs();
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return this.njNibPNp.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public long getItemId(int i10) {
            return i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int i10) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) this.njNibPNp.get(i10);
            if (n1vNRFSd instanceof XbU7b) {
                return 2;
            }
            if (n1vNRFSd instanceof LNd998w) {
                return 3;
            }
            if (n1vNRFSd instanceof W7Cnq5) {
                return ((W7Cnq5) n1vNRFSd).eszJ2B0a().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
        public Bv3FS onCreateViewHolder(ViewGroup viewGroup, int i10) {
            if (i10 == 0) {
                Gyx10a gyx10a = Gyx10a.this;
                return new HicDZW(gyx10a.vskcqLTQ, viewGroup, gyx10a.tEbMphw);
            }
            if (i10 == 1) {
                return new Lx1jI(Gyx10a.this.vskcqLTQ, viewGroup);
            }
            if (i10 == 2) {
                return new JQAVH(Gyx10a.this.vskcqLTQ, viewGroup);
            }
            if (i10 != 3) {
                return null;
            }
            return new AAnYcst(Gyx10a.this.vo5p9AUA);
        }

        public int mTWLV() {
            int i10 = 0;
            for (int i11 = 0; i11 < Gyx10a.this.fdmP9GD.getItemCount(); i11++) {
                int itemViewType = Gyx10a.this.fdmP9GD.getItemViewType(i11);
                if (itemViewType == 0 || itemViewType == 1) {
                    i10++;
                }
            }
            return i10;
        }

        public void n84TFkA9(Bundle bundle) {
            androidx.appcompat.view.menu.W7Cnq5 w7Cnq5EszJ2B0a;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            androidx.appcompat.view.menu.W7Cnq5 w7Cnq5EszJ2B0a2;
            int i10 = bundle.getInt("android:menu:checked", 0);
            if (i10 != 0) {
                this.gmzPK = true;
                int size = this.njNibPNp.size();
                for (int i11 = 0; i11 < size; i11++) {
                    N1vNRFSd n1vNRFSd = (N1vNRFSd) this.njNibPNp.get(i11);
                    if ((n1vNRFSd instanceof W7Cnq5) && (w7Cnq5EszJ2B0a2 = ((W7Cnq5) n1vNRFSd).eszJ2B0a()) != null && w7Cnq5EszJ2B0a2.getItemId() == i10) {
                        sMxPLer(w7Cnq5EszJ2B0a2);
                        break;
                    }
                }
                this.gmzPK = false;
                oyaOvpOs();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.njNibPNp.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    N1vNRFSd n1vNRFSd2 = (N1vNRFSd) this.njNibPNp.get(i12);
                    if ((n1vNRFSd2 instanceof W7Cnq5) && (w7Cnq5EszJ2B0a = ((W7Cnq5) n1vNRFSd2).eszJ2B0a()) != null && (actionView = w7Cnq5EszJ2B0a.getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(w7Cnq5EszJ2B0a.getItemId())) != null) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        public final void oyaOvpOs() {
            if (this.gmzPK) {
                return;
            }
            boolean z10 = true;
            this.gmzPK = true;
            this.njNibPNp.clear();
            this.njNibPNp.add(new LNd998w());
            int size = Gyx10a.this.zYD7SXW6.z3luKc().size();
            int i10 = -1;
            int i11 = 0;
            boolean z11 = false;
            int size2 = 0;
            while (i11 < size) {
                androidx.appcompat.view.menu.W7Cnq5 w7Cnq5 = (androidx.appcompat.view.menu.W7Cnq5) Gyx10a.this.zYD7SXW6.z3luKc().get(i11);
                if (w7Cnq5.isChecked()) {
                    sMxPLer(w7Cnq5);
                }
                if (w7Cnq5.isCheckable()) {
                    w7Cnq5.oyaOvpOs(false);
                }
                if (w7Cnq5.hasSubMenu()) {
                    SubMenu subMenu = w7Cnq5.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i11 != 0) {
                            this.njNibPNp.add(new XbU7b(Gyx10a.this.egwiL, 0));
                        }
                        this.njNibPNp.add(new W7Cnq5(w7Cnq5));
                        int size3 = this.njNibPNp.size();
                        int size4 = subMenu.size();
                        int i12 = 0;
                        boolean z12 = false;
                        while (i12 < size4) {
                            androidx.appcompat.view.menu.W7Cnq5 w7Cnq6 = (androidx.appcompat.view.menu.W7Cnq5) subMenu.getItem(i12);
                            if (w7Cnq6.isVisible()) {
                                if (!z12 && w7Cnq6.getIcon() != null) {
                                    z12 = z10;
                                }
                                if (w7Cnq6.isCheckable()) {
                                    w7Cnq6.oyaOvpOs(false);
                                }
                                if (w7Cnq5.isChecked()) {
                                    sMxPLer(w7Cnq5);
                                }
                                this.njNibPNp.add(new W7Cnq5(w7Cnq6));
                            }
                            i12++;
                            z10 = true;
                        }
                        if (z12) {
                            qLLw0g(size3, this.njNibPNp.size());
                        }
                    }
                } else {
                    int groupId = w7Cnq5.getGroupId();
                    if (groupId != i10) {
                        size2 = this.njNibPNp.size();
                        z11 = w7Cnq5.getIcon() != null;
                        if (i11 != 0) {
                            size2++;
                            ArrayList arrayList = this.njNibPNp;
                            int i13 = Gyx10a.this.egwiL;
                            arrayList.add(new XbU7b(i13, i13));
                        }
                    } else if (!z11 && w7Cnq5.getIcon() != null) {
                        qLLw0g(size2, this.njNibPNp.size());
                        z11 = true;
                    }
                    W7Cnq5 w7Cnq7 = new W7Cnq5(w7Cnq5);
                    w7Cnq7.aXYSYCVY = z11;
                    this.njNibPNp.add(w7Cnq7);
                    i10 = groupId;
                }
                i11++;
                z10 = true;
            }
            this.gmzPK = false;
        }

        public Bundle q1ORKN() {
            Bundle bundle = new Bundle();
            androidx.appcompat.view.menu.W7Cnq5 w7Cnq5 = this.vo5p9AUA;
            if (w7Cnq5 != null) {
                bundle.putInt("android:menu:checked", w7Cnq5.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.njNibPNp.size();
            for (int i10 = 0; i10 < size; i10++) {
                N1vNRFSd n1vNRFSd = (N1vNRFSd) this.njNibPNp.get(i10);
                if (n1vNRFSd instanceof W7Cnq5) {
                    androidx.appcompat.view.menu.W7Cnq5 w7Cnq5EszJ2B0a = ((W7Cnq5) n1vNRFSd).eszJ2B0a();
                    View actionView = w7Cnq5EszJ2B0a != null ? w7Cnq5EszJ2B0a.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(w7Cnq5EszJ2B0a.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        public final void qLLw0g(int i10, int i11) {
            while (i10 < i11) {
                ((W7Cnq5) this.njNibPNp.get(i10)).aXYSYCVY = true;
                i10++;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(Bv3FS bv3FS, int i10) {
            int itemViewType = getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    if (itemViewType != 2) {
                        return;
                    }
                    XbU7b xbU7b = (XbU7b) this.njNibPNp.get(i10);
                    bv3FS.itemView.setPadding(Gyx10a.this.kEFka3, xbU7b.aXYSYCVY(), Gyx10a.this.nhkrxQ, xbU7b.eszJ2B0a());
                    return;
                }
                TextView textView = (TextView) bv3FS.itemView;
                textView.setText(((W7Cnq5) this.njNibPNp.get(i10)).eszJ2B0a().getTitle());
                androidx.core.widget.Lx1jI.mTWLV(textView, Gyx10a.this.pz7TsV);
                textView.setPadding(Gyx10a.this.gzG2nSGx, textView.getPaddingTop(), Gyx10a.this.aunfN, textView.getPaddingBottom());
                ColorStateList colorStateList = Gyx10a.this.dNE3s;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                }
                bsO5Vo(textView, i10, true);
                return;
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) bv3FS.itemView;
            navigationMenuItemView.setIconTintList(Gyx10a.this.bBHqyf);
            navigationMenuItemView.setTextAppearance(Gyx10a.this.i2VlO);
            ColorStateList colorStateList2 = Gyx10a.this.ca3iT;
            if (colorStateList2 != null) {
                navigationMenuItemView.setTextColor(colorStateList2);
            }
            Drawable drawable = Gyx10a.this.xnFvJEz;
            B7egvu.ax4dV(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
            RippleDrawable rippleDrawable = Gyx10a.this.cOkM2;
            if (rippleDrawable != null) {
                navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
            }
            W7Cnq5 w7Cnq5 = (W7Cnq5) this.njNibPNp.get(i10);
            navigationMenuItemView.setNeedsEmptyIcon(w7Cnq5.aXYSYCVY);
            Gyx10a gyx10a = Gyx10a.this;
            int i11 = gyx10a.sRtu3PUY;
            int i12 = gyx10a.ytgMq;
            navigationMenuItemView.setPadding(i11, i12, i11, i12);
            navigationMenuItemView.setIconPadding(Gyx10a.this.lw3QOa);
            Gyx10a gyx10a2 = Gyx10a.this;
            if (gyx10a2.lxTJQA) {
                navigationMenuItemView.setIconSize(gyx10a2.qLTwSRg);
            }
            navigationMenuItemView.setMaxLines(Gyx10a.this.unpHX);
            navigationMenuItemView.q1ORKN(w7Cnq5.eszJ2B0a(), Gyx10a.this.zigsCJW);
            bsO5Vo(navigationMenuItemView, i10, false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(Bv3FS bv3FS) {
            if (bv3FS instanceof HicDZW) {
                ((NavigationMenuItemView) bv3FS.itemView).uTIfLNK0();
            }
        }

        public void sMxPLer(androidx.appcompat.view.menu.W7Cnq5 w7Cnq5) {
            if (this.vo5p9AUA == w7Cnq5 || !w7Cnq5.isCheckable()) {
                return;
            }
            androidx.appcompat.view.menu.W7Cnq5 w7Cnq6 = this.vo5p9AUA;
            if (w7Cnq6 != null) {
                w7Cnq6.setChecked(false);
            }
            this.vo5p9AUA = w7Cnq5;
            w7Cnq5.setChecked(true);
        }

        public androidx.appcompat.view.menu.W7Cnq5 uTIfLNK0() {
            return this.vo5p9AUA;
        }

        public final int zPJpxWz(int i10) {
            int i11 = i10;
            for (int i12 = 0; i12 < i10; i12++) {
                if (Gyx10a.this.fdmP9GD.getItemViewType(i12) == 2 || Gyx10a.this.fdmP9GD.getItemViewType(i12) == 3) {
                    i11--;
                }
            }
            return i11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 implements N1vNRFSd {
        public boolean aXYSYCVY;
        public final androidx.appcompat.view.menu.W7Cnq5 eszJ2B0a;

        public W7Cnq5(androidx.appcompat.view.menu.W7Cnq5 w7Cnq5) {
            this.eszJ2B0a = w7Cnq5;
        }

        public androidx.appcompat.view.menu.W7Cnq5 eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b implements N1vNRFSd {
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public XbU7b(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }

        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public int eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    public void aNB31q(int i10) {
        this.unpHX = i10;
        ivfTYNl(false);
    }

    public ColorStateList bsO5Vo() {
        return this.ca3iT;
    }

    public void bzHsCEa(int i10) {
        this.gzG2nSGx = i10;
        ivfTYNl(false);
    }

    public int c1pvtY() {
        return this.ytgMq;
    }

    public void ceTXybVl(Drawable drawable) {
        this.xnFvJEz = drawable;
        ivfTYNl(false);
    }

    public void d3penA(RippleDrawable rippleDrawable) {
        this.cOkM2 = rippleDrawable;
        ivfTYNl(false);
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean dUI84(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, androidx.appcompat.view.menu.W7Cnq5 w7Cnq5) {
        return false;
    }

    public androidx.appcompat.view.menu.JQAVH eImdmIyv(ViewGroup viewGroup) {
        if (this.njNibPNp == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.vskcqLTQ.inflate(g13xi.HicDZW.design_navigation_menu, viewGroup, false);
            this.njNibPNp = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new GU39Hcg(this.njNibPNp));
            if (this.fdmP9GD == null) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8();
                this.fdmP9GD = rfq3aa8;
                rfq3aa8.setHasStableIds(true);
            }
            int i10 = this.hPPIn;
            if (i10 != -1) {
                this.njNibPNp.setOverScrollMode(i10);
            }
            LinearLayout linearLayout = (LinearLayout) this.vskcqLTQ.inflate(g13xi.HicDZW.design_navigation_item_header, (ViewGroup) this.njNibPNp, false);
            this.vo5p9AUA = linearLayout;
            B7egvu.aB0u11(linearLayout, 2);
            this.njNibPNp.setAdapter(this.fdmP9GD);
        }
        return this.njNibPNp;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean eLbhX59K(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, androidx.appcompat.view.menu.W7Cnq5 w7Cnq5) {
        return false;
    }

    public int eTQUrp() {
        return this.gzG2nSGx;
    }

    public void egsKh(int i10) {
        this.xINpNt2d = i10;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, boolean z10) {
        androidx.appcompat.view.menu.HicDZW.MY3jR mY3jR = this.gmzPK;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(n1vNRFSd, z10);
        }
    }

    public void f4bPf(int i10) {
        this.sRtu3PUY = i10;
        ivfTYNl(false);
    }

    public void fIz14cTt(int i10) {
        this.i2VlO = i10;
        ivfTYNl(false);
    }

    public void fk0tr(int i10) {
        this.nhkrxQ = i10;
        ivfTYNl(false);
    }

    public void gA0EO(androidx.appcompat.view.menu.W7Cnq5 w7Cnq5) {
        this.fdmP9GD.sMxPLer(w7Cnq5);
    }

    public void gOqrBax(int i10) {
        this.aunfN = i10;
        ivfTYNl(false);
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public int getId() {
        return this.xINpNt2d;
    }

    public void hOK23P5(int i10) {
        this.hPPIn = i10;
        NavigationMenuView navigationMenuView = this.njNibPNp;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i10);
        }
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void ivfTYNl(boolean z10) {
        RFQ3AA8 rfq3aa8 = this.fdmP9GD;
        if (rfq3aa8 != null) {
            rfq3aa8.eImdmIyv();
        }
    }

    public Drawable jAM6dcNA() {
        return this.xnFvJEz;
    }

    public void jNLC3lHE(int i10) {
        this.pz7TsV = i10;
        ivfTYNl(false);
    }

    public void jdF33N(boolean z10) {
        if (this.c7YX1WU9 != z10) {
            this.c7YX1WU9 = z10;
            wZvYQ();
        }
    }

    public void kOOHmYh(boolean z10) {
        RFQ3AA8 rfq3aa8 = this.fdmP9GD;
        if (rfq3aa8 != null) {
            rfq3aa8.c1pvtY(z10);
        }
    }

    public void m7KrVcu(ColorStateList colorStateList) {
        this.ca3iT = colorStateList;
        ivfTYNl(false);
    }

    public int mK94T() {
        return this.aunfN;
    }

    public int mTWLV() {
        return this.kEFka3;
    }

    public void myMyVU(int i10) {
        this.lw3QOa = i10;
        ivfTYNl(false);
    }

    public int n84TFkA9() {
        return this.unpHX;
    }

    public final boolean nyeBEo() {
        return rJCQt16() > 0;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void oZ7qYn(Context context, androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
        this.vskcqLTQ = LayoutInflater.from(context);
        this.zYD7SXW6 = n1vNRFSd;
        this.egwiL = context.getResources().getDimensionPixelOffset(g13xi.N1vNRFSd.design_navigation_separator_vertical_padding);
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean osx7Pl0E() {
        return false;
    }

    public int oyaOvpOs() {
        return this.lw3QOa;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public boolean q1ORKN(androidx.appcompat.view.menu.Bv3FS bv3FS) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public void qLLw0g(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.njNibPNp.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.fdmP9GD.n84TFkA9(bundle2);
            }
            SparseArray<Parcelable> sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 != null) {
                this.vo5p9AUA.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    public int rJCQt16() {
        return this.vo5p9AUA.getChildCount();
    }

    public void rrOpSI(int i10) {
        this.ytgMq = i10;
        ivfTYNl(false);
    }

    public int rtsRj() {
        return this.sRtu3PUY;
    }

    public ColorStateList sMxPLer() {
        return this.bBHqyf;
    }

    public void sVizei(boolean z10) {
        this.zigsCJW = z10;
        ivfTYNl(false);
    }

    public void sgXstV(int i10) {
        if (this.qLTwSRg != i10) {
            this.qLTwSRg = i10;
            this.lxTJQA = true;
            ivfTYNl(false);
        }
    }

    public void uTIfLNK0(HTDmd hTDmd) {
        int iUTIfLNK0 = hTDmd.uTIfLNK0();
        if (this.jac3rpKK != iUTIfLNK0) {
            this.jac3rpKK = iUTIfLNK0;
            wZvYQ();
        }
        NavigationMenuView navigationMenuView = this.njNibPNp;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, hTDmd.zPJpxWz());
        B7egvu.dUI84(this.vo5p9AUA, hTDmd);
    }

    public androidx.appcompat.view.menu.W7Cnq5 uYRSwDm() {
        return this.fdmP9GD.uTIfLNK0();
    }

    public final void wZvYQ() {
        int i10 = (nyeBEo() || !this.c7YX1WU9) ? 0 : this.jac3rpKK;
        NavigationMenuView navigationMenuView = this.njNibPNp;
        navigationMenuView.setPadding(0, i10, 0, navigationMenuView.getPaddingBottom());
    }

    public View wtGiK9b(int i10) {
        View viewInflate = this.vskcqLTQ.inflate(i10, (ViewGroup) this.vo5p9AUA, false);
        zPJpxWz(viewInflate);
        return viewInflate;
    }

    public void ydGaB1bU(ColorStateList colorStateList) {
        this.bBHqyf = colorStateList;
        ivfTYNl(false);
    }

    public void yiLiUsMh(ColorStateList colorStateList) {
        this.dNE3s = colorStateList;
        ivfTYNl(false);
    }

    public int yxejkub() {
        return this.nhkrxQ;
    }

    public void z3luKc(int i10) {
        this.kEFka3 = i10;
        ivfTYNl(false);
    }

    @Override // androidx.appcompat.view.menu.HicDZW
    public Parcelable zDWsfFRp() {
        Bundle bundle = new Bundle();
        if (this.njNibPNp != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.njNibPNp.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        RFQ3AA8 rfq3aa8 = this.fdmP9GD;
        if (rfq3aa8 != null) {
            bundle.putBundle("android:menu:adapter", rfq3aa8.q1ORKN());
        }
        if (this.vo5p9AUA != null) {
            SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
            this.vo5p9AUA.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    public void zPJpxWz(View view) {
        this.vo5p9AUA.addView(view);
        NavigationMenuView navigationMenuView = this.njNibPNp;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }
}
