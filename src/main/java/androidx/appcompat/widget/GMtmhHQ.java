package androidx.appcompat.widget;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GMtmhHQ {
    public final androidx.appcompat.view.menu.N1vNRFSd aXYSYCVY;
    public final View eLbhX59K;
    public final Context eszJ2B0a;
    public RFQ3AA8 ivfTYNl;
    public final androidx.appcompat.view.menu.GU39Hcg zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements PopupWindow.OnDismissListener {
        public AAnYcst() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            GMtmhHQ.this.getClass();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public GMtmhHQ(Context context, View view) {
        this(context, view, 0);
    }

    public Menu aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public MenuInflater eLbhX59K() {
        return new nozcevf.W7Cnq5(this.eszJ2B0a);
    }

    public void eszJ2B0a() {
        this.zDWsfFRp.aXYSYCVY();
    }

    public void ivfTYNl() {
        this.zDWsfFRp.qLLw0g();
    }

    public void zDWsfFRp(RFQ3AA8 rfq3aa8) {
        this.ivfTYNl = rfq3aa8;
    }

    public GMtmhHQ(Context context, View view, int i10) {
        this(context, view, i10, phbrmr.MY3jR.popupMenuStyle, 0);
    }

    public GMtmhHQ(Context context, View view, int i10, int i11, int i12) {
        this.eszJ2B0a = context;
        this.eLbhX59K = view;
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd = new androidx.appcompat.view.menu.N1vNRFSd(context);
        this.aXYSYCVY = n1vNRFSd;
        n1vNRFSd.bzHsCEa(new MY3jR());
        androidx.appcompat.view.menu.GU39Hcg gU39Hcg = new androidx.appcompat.view.menu.GU39Hcg(context, n1vNRFSd, view, false, i11, i12);
        this.zDWsfFRp = gU39Hcg;
        gU39Hcg.oZ7qYn(i10);
        gU39Hcg.rjljd6i(new AAnYcst());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements androidx.appcompat.view.menu.N1vNRFSd.MY3jR {
        public MY3jR() {
        }

        @Override // androidx.appcompat.view.menu.N1vNRFSd.MY3jR
        public boolean eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, MenuItem menuItem) {
            RFQ3AA8 rfq3aa8 = GMtmhHQ.this.ivfTYNl;
            if (rfq3aa8 != null) {
                return rfq3aa8.onMenuItemClick(menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.N1vNRFSd.MY3jR
        public void aXYSYCVY(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
        }
    }
}
