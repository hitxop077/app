package w21gkqr;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public ZQB7k aXYSYCVY;
    public ZQB7k eLbhX59K;
    public final Context eszJ2B0a;

    public AAnYcst(Context context) {
        this.eszJ2B0a = context;
    }

    public final void dUI84(int i10) {
        if (this.aXYSYCVY == null) {
            return;
        }
        for (int i11 = 0; i11 < this.aXYSYCVY.size(); i11++) {
            if (((tpy3g80.AAnYcst) this.aXYSYCVY.zPJpxWz(i11)).getItemId() == i10) {
                this.aXYSYCVY.q1ORKN(i11);
                return;
            }
        }
    }

    public final MenuItem eLbhX59K(MenuItem menuItem) {
        if (!(menuItem instanceof tpy3g80.AAnYcst)) {
            return menuItem;
        }
        tpy3g80.AAnYcst aAnYcst = (tpy3g80.AAnYcst) menuItem;
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = new ZQB7k();
        }
        MenuItem menuItem2 = (MenuItem) this.aXYSYCVY.get(aAnYcst);
        if (menuItem2 != null) {
            return menuItem2;
        }
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.eszJ2B0a, aAnYcst);
        this.aXYSYCVY.put(aAnYcst, rfq3aa8);
        return rfq3aa8;
    }

    public final void ivfTYNl() {
        ZQB7k zQB7k = this.aXYSYCVY;
        if (zQB7k != null) {
            zQB7k.clear();
        }
        ZQB7k zQB7k2 = this.eLbhX59K;
        if (zQB7k2 != null) {
            zQB7k2.clear();
        }
    }

    public final void osx7Pl0E(int i10) {
        if (this.aXYSYCVY == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.aXYSYCVY.size()) {
            if (((tpy3g80.AAnYcst) this.aXYSYCVY.zPJpxWz(i11)).getGroupId() == i10) {
                this.aXYSYCVY.q1ORKN(i11);
                i11--;
            }
            i11++;
        }
    }

    public final SubMenu zDWsfFRp(SubMenu subMenu) {
        return subMenu;
    }
}
