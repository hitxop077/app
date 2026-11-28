package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.widget.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ExpandedMenuView extends ListView implements N1vNRFSd.AAnYcst, JQAVH, AdapterView.OnItemClickListener {
    public static final int[] gmzPK = {R.attr.background, R.attr.divider};
    public N1vNRFSd njNibPNp;
    public int vo5p9AUA;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.JQAVH
    public void eszJ2B0a(N1vNRFSd n1vNRFSd) {
        this.njNibPNp = n1vNRFSd;
    }

    public int getWindowAnimations() {
        return this.vo5p9AUA;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        osx7Pl0E((W7Cnq5) getAdapter().getItem(i10));
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd.AAnYcst
    public boolean osx7Pl0E(W7Cnq5 w7Cnq5) {
        return this.njNibPNp.aNB31q(w7Cnq5, 0);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(context, attributeSet, gmzPK, i10, 0);
        if (uvR31TdBsO5Vo.rtsRj(0)) {
            setBackgroundDrawable(uvR31TdBsO5Vo.dUI84(0));
        }
        if (uvR31TdBsO5Vo.rtsRj(1)) {
            setDivider(uvR31TdBsO5Vo.dUI84(1));
        }
        uvR31TdBsO5Vo.c1pvtY();
    }
}
