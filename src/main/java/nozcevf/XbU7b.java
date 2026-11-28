package nozcevf;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.collection.ZQB7k;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class XbU7b extends ActionMode {
    public final AAnYcst aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements AAnYcst.MY3jR {
        public final Context aXYSYCVY;
        public final ActionMode.Callback eszJ2B0a;
        public final ArrayList eLbhX59K = new ArrayList();
        public final ZQB7k zDWsfFRp = new ZQB7k();

        public MY3jR(Context context, ActionMode.Callback callback) {
            this.aXYSYCVY = context;
            this.eszJ2B0a = callback;
        }

        @Override // nozcevf.AAnYcst.MY3jR
        public boolean aXYSYCVY(AAnYcst aAnYcst, Menu menu) {
            return this.eszJ2B0a.onCreateActionMode(ivfTYNl(aAnYcst), osx7Pl0E(menu));
        }

        @Override // nozcevf.AAnYcst.MY3jR
        public boolean eLbhX59K(AAnYcst aAnYcst, Menu menu) {
            return this.eszJ2B0a.onPrepareActionMode(ivfTYNl(aAnYcst), osx7Pl0E(menu));
        }

        @Override // nozcevf.AAnYcst.MY3jR
        public void eszJ2B0a(AAnYcst aAnYcst) {
            this.eszJ2B0a.onDestroyActionMode(ivfTYNl(aAnYcst));
        }

        public ActionMode ivfTYNl(AAnYcst aAnYcst) {
            int size = this.eLbhX59K.size();
            for (int i10 = 0; i10 < size; i10++) {
                XbU7b xbU7b = (XbU7b) this.eLbhX59K.get(i10);
                if (xbU7b != null && xbU7b.aXYSYCVY == aAnYcst) {
                    return xbU7b;
                }
            }
            XbU7b xbU7b2 = new XbU7b(this.aXYSYCVY, aAnYcst);
            this.eLbhX59K.add(xbU7b2);
            return xbU7b2;
        }

        public final Menu osx7Pl0E(Menu menu) {
            Menu menu2 = (Menu) this.zDWsfFRp.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            w21gkqr.N1vNRFSd n1vNRFSd = new w21gkqr.N1vNRFSd(this.aXYSYCVY, (tpy3g80.MY3jR) menu);
            this.zDWsfFRp.put(menu, n1vNRFSd);
            return n1vNRFSd;
        }

        @Override // nozcevf.AAnYcst.MY3jR
        public boolean zDWsfFRp(AAnYcst aAnYcst, MenuItem menuItem) {
            return this.eszJ2B0a.onActionItemClicked(ivfTYNl(aAnYcst), new w21gkqr.RFQ3AA8(this.aXYSYCVY, (tpy3g80.AAnYcst) menuItem));
        }
    }

    public XbU7b(Context context, AAnYcst aAnYcst) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = aAnYcst;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.aXYSYCVY.eLbhX59K();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.aXYSYCVY.zDWsfFRp();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new w21gkqr.N1vNRFSd(this.eszJ2B0a, (tpy3g80.MY3jR) this.aXYSYCVY.ivfTYNl());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.aXYSYCVY.osx7Pl0E();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.aXYSYCVY.dUI84();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.aXYSYCVY.oZ7qYn();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.aXYSYCVY.rjljd6i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.aXYSYCVY.zPJpxWz();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.aXYSYCVY.qLLw0g();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.aXYSYCVY.q1ORKN();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.aXYSYCVY.uTIfLNK0(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.aXYSYCVY.yxejkub(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.aXYSYCVY.mTWLV(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.aXYSYCVY.jAM6dcNA(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z10) {
        this.aXYSYCVY.rtsRj(z10);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i10) {
        this.aXYSYCVY.uYRSwDm(i10);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i10) {
        this.aXYSYCVY.rJCQt16(i10);
    }
}
