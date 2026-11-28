package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR implements DrawerLayout.N1vNRFSd {
    public final int dNE3s;
    public boolean fdmP9GD;
    public c97kw.AAnYcst gmzPK;
    public View.OnClickListener i2VlO;
    public final AAnYcst njNibPNp;
    public final int pz7TsV;
    public final DrawerLayout vo5p9AUA;
    public boolean vskcqLTQ;
    public Drawable xINpNt2d;
    public boolean zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        boolean aXYSYCVY();

        Drawable eLbhX59K();

        Context eszJ2B0a();

        void zDWsfFRp(Drawable drawable, int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class LNd998w implements AAnYcst {
        public final Activity eszJ2B0a;

        public LNd998w(Activity activity) {
            this.eszJ2B0a = activity;
        }

        @Override // androidx.appcompat.app.MY3jR.AAnYcst
        public boolean aXYSYCVY() {
            android.app.ActionBar actionBar = this.eszJ2B0a.getActionBar();
            return (actionBar == null || (actionBar.getDisplayOptions() & 4) == 0) ? false : true;
        }

        @Override // androidx.appcompat.app.MY3jR.AAnYcst
        public Drawable eLbhX59K() {
            TypedArray typedArrayObtainStyledAttributes = eszJ2B0a().obtainStyledAttributes(null, new int[]{R.attr.homeAsUpIndicator}, R.attr.actionBarStyle, 0);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            return drawable;
        }

        @Override // androidx.appcompat.app.MY3jR.AAnYcst
        public Context eszJ2B0a() {
            android.app.ActionBar actionBar = this.eszJ2B0a.getActionBar();
            return actionBar != null ? actionBar.getThemedContext() : this.eszJ2B0a;
        }

        @Override // androidx.appcompat.app.MY3jR.AAnYcst
        public void zDWsfFRp(Drawable drawable, int i10) {
            android.app.ActionBar actionBar = this.eszJ2B0a.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeAsUpIndicator(drawable);
                actionBar.setHomeActionContentDescription(i10);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class ViewOnClickListenerC0287MY3jR implements View.OnClickListener {
        public ViewOnClickListenerC0287MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MY3jR mY3jR = MY3jR.this;
            if (mY3jR.fdmP9GD) {
                mY3jR.qLLw0g();
                return;
            }
            View.OnClickListener onClickListener = mY3jR.i2VlO;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class N1vNRFSd implements AAnYcst {
        public final Drawable aXYSYCVY;
        public final CharSequence eLbhX59K;
        public final Toolbar eszJ2B0a;

        public N1vNRFSd(Toolbar toolbar) {
            this.eszJ2B0a = toolbar;
            this.aXYSYCVY = toolbar.getNavigationIcon();
            this.eLbhX59K = toolbar.getNavigationContentDescription();
        }

        @Override // androidx.appcompat.app.MY3jR.AAnYcst
        public boolean aXYSYCVY() {
            return true;
        }

        @Override // androidx.appcompat.app.MY3jR.AAnYcst
        public Drawable eLbhX59K() {
            return this.aXYSYCVY;
        }

        @Override // androidx.appcompat.app.MY3jR.AAnYcst
        public Context eszJ2B0a() {
            return this.eszJ2B0a.getContext();
        }

        public void ivfTYNl(int i10) {
            if (i10 == 0) {
                this.eszJ2B0a.setNavigationContentDescription(this.eLbhX59K);
            } else {
                this.eszJ2B0a.setNavigationContentDescription(i10);
            }
        }

        @Override // androidx.appcompat.app.MY3jR.AAnYcst
        public void zDWsfFRp(Drawable drawable, int i10) {
            this.eszJ2B0a.setNavigationIcon(drawable);
            ivfTYNl(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        AAnYcst getDrawerToggleDelegate();
    }

    public MY3jR(Activity activity, DrawerLayout drawerLayout, int i10, int i11) {
        this(activity, null, drawerLayout, null, i10, i11);
    }

    public boolean aXYSYCVY() {
        return this.fdmP9GD;
    }

    public void dUI84(int i10) {
        oZ7qYn(i10 != 0 ? this.vo5p9AUA.getResources().getDrawable(i10) : null);
    }

    public void eLbhX59K(Configuration configuration) {
        if (!this.vskcqLTQ) {
            this.xINpNt2d = eszJ2B0a();
        }
        zPJpxWz();
    }

    public Drawable eszJ2B0a() {
        return this.njNibPNp.eLbhX59K();
    }

    public void ivfTYNl(Drawable drawable, int i10) {
        if (!this.zigsCJW && !this.njNibPNp.aXYSYCVY()) {
            this.zigsCJW = true;
        }
        this.njNibPNp.zDWsfFRp(drawable, i10);
    }

    public void oZ7qYn(Drawable drawable) {
        if (drawable == null) {
            this.xINpNt2d = eszJ2B0a();
            this.vskcqLTQ = false;
        } else {
            this.xINpNt2d = drawable;
            this.vskcqLTQ = true;
        }
        if (this.fdmP9GD) {
            return;
        }
        ivfTYNl(this.xINpNt2d, 0);
    }

    public void osx7Pl0E(boolean z10) {
        if (z10 != this.fdmP9GD) {
            if (z10) {
                ivfTYNl(this.gmzPK, this.vo5p9AUA.wtGiK9b(8388611) ? this.dNE3s : this.pz7TsV);
            } else {
                ivfTYNl(this.xINpNt2d, 0);
            }
            this.fdmP9GD = z10;
        }
    }

    public void qLLw0g() {
        int iRJCQt16 = this.vo5p9AUA.rJCQt16(8388611);
        if (this.vo5p9AUA.fk0tr(8388611) && iRJCQt16 != 2) {
            this.vo5p9AUA.zDWsfFRp(8388611);
        } else if (iRJCQt16 != 1) {
            this.vo5p9AUA.myMyVU(8388611);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
    public void rD35B(View view, float f10) {
        if (this.zYD7SXW6) {
            rjljd6i(Math.min(1.0f, Math.max(0.0f, f10)));
        } else {
            rjljd6i(0.0f);
        }
    }

    public final void rjljd6i(float f10) {
        if (f10 == 1.0f) {
            this.gmzPK.osx7Pl0E(true);
        } else if (f10 == 0.0f) {
            this.gmzPK.osx7Pl0E(false);
        }
        this.gmzPK.setProgress(f10);
    }

    public boolean zDWsfFRp(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != 16908332 || !this.fdmP9GD) {
            return false;
        }
        qLLw0g();
        return true;
    }

    public void zPJpxWz() {
        if (this.vo5p9AUA.wtGiK9b(8388611)) {
            rjljd6i(1.0f);
        } else {
            rjljd6i(0.0f);
        }
        if (this.fdmP9GD) {
            ivfTYNl(this.gmzPK, this.vo5p9AUA.wtGiK9b(8388611) ? this.dNE3s : this.pz7TsV);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MY3jR(Activity activity, Toolbar toolbar, DrawerLayout drawerLayout, c97kw.AAnYcst aAnYcst, int i10, int i11) {
        this.zYD7SXW6 = true;
        this.fdmP9GD = true;
        this.zigsCJW = false;
        if (toolbar != null) {
            this.njNibPNp = new N1vNRFSd(toolbar);
            toolbar.setNavigationOnClickListener(new ViewOnClickListenerC0287MY3jR());
        } else if (activity instanceof RFQ3AA8) {
            this.njNibPNp = ((RFQ3AA8) activity).getDrawerToggleDelegate();
        } else {
            this.njNibPNp = new LNd998w(activity);
        }
        this.vo5p9AUA = drawerLayout;
        this.pz7TsV = i10;
        this.dNE3s = i11;
        if (aAnYcst == null) {
            this.gmzPK = new c97kw.AAnYcst(this.njNibPNp.eszJ2B0a());
        } else {
            this.gmzPK = aAnYcst;
        }
        this.xINpNt2d = eszJ2B0a();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
    public void pXVfQS(int i10) {
    }
}
