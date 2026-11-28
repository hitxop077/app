package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LNd998w extends BaseAdapter {
    public final int fdmP9GD;
    public boolean gmzPK;
    public N1vNRFSd njNibPNp;
    public int vo5p9AUA = -1;
    public final LayoutInflater xINpNt2d;
    public final boolean zYD7SXW6;

    public LNd998w(N1vNRFSd n1vNRFSd, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.zYD7SXW6 = z10;
        this.xINpNt2d = layoutInflater;
        this.njNibPNp = n1vNRFSd;
        this.fdmP9GD = i10;
        eszJ2B0a();
    }

    public N1vNRFSd aXYSYCVY() {
        return this.njNibPNp;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public W7Cnq5 getItem(int i10) {
        ArrayList arrayListNyeBEo = this.zYD7SXW6 ? this.njNibPNp.nyeBEo() : this.njNibPNp.z3luKc();
        int i11 = this.vo5p9AUA;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return (W7Cnq5) arrayListNyeBEo.get(i10);
    }

    public void eszJ2B0a() {
        W7Cnq5 w7Cnq5C1pvtY = this.njNibPNp.c1pvtY();
        if (w7Cnq5C1pvtY != null) {
            ArrayList arrayListNyeBEo = this.njNibPNp.nyeBEo();
            int size = arrayListNyeBEo.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((W7Cnq5) arrayListNyeBEo.get(i10)) == w7Cnq5C1pvtY) {
                    this.vo5p9AUA = i10;
                    return;
                }
            }
        }
        this.vo5p9AUA = -1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayListNyeBEo = this.zYD7SXW6 ? this.njNibPNp.nyeBEo() : this.njNibPNp.z3luKc();
        return this.vo5p9AUA < 0 ? arrayListNyeBEo.size() : arrayListNyeBEo.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.xINpNt2d.inflate(this.fdmP9GD, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.njNibPNp.ceTXybVl() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        JQAVH.MY3jR mY3jR = (JQAVH.MY3jR) view;
        if (this.gmzPK) {
            listMenuItemView.setForceShowIcon(true);
        }
        mY3jR.ivfTYNl(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        eszJ2B0a();
        super.notifyDataSetChanged();
    }

    public void zDWsfFRp(boolean z10) {
        this.gmzPK = z10;
    }
}
