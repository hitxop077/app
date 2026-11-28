package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.CWlPQz9u;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.B7egvu;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Jg4Z0Io9 extends ActionBar {
    public final Window.Callback aXYSYCVY;
    public final AppCompatDelegateImpl.W7Cnq5 eLbhX59K;
    public final androidx.appcompat.widget.JmXmcSi eszJ2B0a;
    public boolean ivfTYNl;
    public boolean osx7Pl0E;
    public final Toolbar.W7Cnq5 rjljd6i;
    public boolean zDWsfFRp;
    public ArrayList dUI84 = new ArrayList();
    public final Runnable oZ7qYn = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Toolbar.W7Cnq5 {
        public AAnYcst() {
        }

        @Override // androidx.appcompat.widget.Toolbar.W7Cnq5
        public boolean onMenuItemClick(MenuItem menuItem) {
            return Jg4Z0Io9.this.aXYSYCVY.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w implements androidx.appcompat.view.menu.N1vNRFSd.MY3jR {
        public LNd998w() {
        }

        @Override // androidx.appcompat.view.menu.N1vNRFSd.MY3jR
        public void aXYSYCVY(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
            if (Jg4Z0Io9.this.eszJ2B0a.zDWsfFRp()) {
                Jg4Z0Io9.this.aXYSYCVY.onPanelClosed(108, n1vNRFSd);
            } else if (Jg4Z0Io9.this.aXYSYCVY.onPreparePanel(0, null, n1vNRFSd)) {
                Jg4Z0Io9.this.aXYSYCVY.onMenuOpened(108, n1vNRFSd);
            }
        }

        @Override // androidx.appcompat.view.menu.N1vNRFSd.MY3jR
        public boolean eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, MenuItem menuItem) {
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Jg4Z0Io9.this.fIz14cTt();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements AppCompatDelegateImpl.W7Cnq5 {
        public N1vNRFSd() {
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.W7Cnq5
        public boolean eszJ2B0a(int i10) {
            if (i10 != 0) {
                return false;
            }
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
            if (jg4Z0Io9.zDWsfFRp) {
                return false;
            }
            jg4Z0Io9.eszJ2B0a.setMenuPrepared();
            Jg4Z0Io9.this.zDWsfFRp = true;
            return false;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.W7Cnq5
        public View onCreatePanelView(int i10) {
            if (i10 == 0) {
                return new View(Jg4Z0Io9.this.eszJ2B0a.getContext());
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 implements androidx.appcompat.view.menu.HicDZW.MY3jR {
        public boolean njNibPNp;

        public RFQ3AA8() {
        }

        @Override // androidx.appcompat.view.menu.HicDZW.MY3jR
        public boolean aXYSYCVY(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
            Jg4Z0Io9.this.aXYSYCVY.onMenuOpened(108, n1vNRFSd);
            return true;
        }

        @Override // androidx.appcompat.view.menu.HicDZW.MY3jR
        public void eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, boolean z10) {
            if (this.njNibPNp) {
                return;
            }
            this.njNibPNp = true;
            Jg4Z0Io9.this.eszJ2B0a.uTIfLNK0();
            Jg4Z0Io9.this.aXYSYCVY.onPanelClosed(108, n1vNRFSd);
            this.njNibPNp = false;
        }
    }

    public Jg4Z0Io9(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        AAnYcst aAnYcst = new AAnYcst();
        this.rjljd6i = aAnYcst;
        wodoxfe.HicDZW.dUI84(toolbar);
        CWlPQz9u cWlPQz9u = new CWlPQz9u(toolbar, false);
        this.eszJ2B0a = cWlPQz9u;
        this.aXYSYCVY = (Window.Callback) wodoxfe.HicDZW.dUI84(callback);
        cWlPQz9u.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(aAnYcst);
        cWlPQz9u.setWindowTitle(charSequence);
        this.eLbhX59K = new N1vNRFSd();
    }

    public final Menu aNB31q() {
        if (!this.ivfTYNl) {
            this.eszJ2B0a.mK94T(new RFQ3AA8(), new LNd998w());
            this.ivfTYNl = true;
        }
        return this.eszJ2B0a.rtsRj();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void c1pvtY(boolean z10) {
        rrOpSI(z10 ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void ceTXybVl(CharSequence charSequence) {
        this.eszJ2B0a.jAM6dcNA(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void d3penA(int i10) {
        androidx.appcompat.widget.JmXmcSi jmXmcSi = this.eszJ2B0a;
        jmXmcSi.setTitle(i10 != 0 ? jmXmcSi.getContext().getText(i10) : null);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean dUI84() {
        return this.eszJ2B0a.ivfTYNl();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void eImdmIyv(boolean z10) {
        rrOpSI(z10 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void eTQUrp(float f10) {
        B7egvu.cNOKsX(this.eszJ2B0a.n84TFkA9(), f10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void f4bPf(CharSequence charSequence) {
        this.eszJ2B0a.setTitle(charSequence);
    }

    public void fIz14cTt() {
        Menu menuANB31q = aNB31q();
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd = menuANB31q instanceof androidx.appcompat.view.menu.N1vNRFSd ? (androidx.appcompat.view.menu.N1vNRFSd) menuANB31q : null;
        if (n1vNRFSd != null) {
            n1vNRFSd.gbFHS2();
        }
        try {
            menuANB31q.clear();
            if (!this.aXYSYCVY.onCreatePanelMenu(0, menuANB31q) || !this.aXYSYCVY.onPreparePanel(0, null, menuANB31q)) {
                menuANB31q.clear();
            }
        } finally {
            if (n1vNRFSd != null) {
                n1vNRFSd.oFBLnx7();
            }
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void fk0tr(int i10) {
        this.eszJ2B0a.setIcon(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean jAM6dcNA(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            rtsRj();
        }
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void jdF33N(Drawable drawable) {
        this.eszJ2B0a.rJCQt16(drawable);
    }

    public void m7KrVcu(View view, ActionBar.LayoutParams layoutParams) {
        if (view != null) {
            view.setLayoutParams(layoutParams);
        }
        this.eszJ2B0a.yxejkub(view);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void mK94T(boolean z10) {
        rrOpSI(z10 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void mTWLV() {
        this.eszJ2B0a.n84TFkA9().removeCallbacks(this.oZ7qYn);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void myMyVU(CharSequence charSequence) {
        this.eszJ2B0a.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void n84TFkA9(int i10) {
        sVizei(LayoutInflater.from(this.eszJ2B0a.getContext()).inflate(i10, this.eszJ2B0a.n84TFkA9(), false));
    }

    @Override // androidx.appcompat.app.ActionBar
    public void nyeBEo(int i10) {
        this.eszJ2B0a.zPJpxWz(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean oZ7qYn() {
        if (!this.eszJ2B0a.dUI84()) {
            return false;
        }
        this.eszJ2B0a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void oyaOvpOs(Drawable drawable) {
        this.eszJ2B0a.eszJ2B0a(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context q1ORKN() {
        return this.eszJ2B0a.getContext();
    }

    @Override // androidx.appcompat.app.ActionBar
    public int qLLw0g() {
        return this.eszJ2B0a.getHeight();
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean rJCQt16(int i10, KeyEvent keyEvent) {
        Menu menuANB31q = aNB31q();
        if (menuANB31q == null) {
            return false;
        }
        menuANB31q.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuANB31q.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void rjljd6i(boolean z10) {
        if (z10 == this.osx7Pl0E) {
            return;
        }
        this.osx7Pl0E = z10;
        if (this.dUI84.size() <= 0) {
            return;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(this.dUI84.get(0));
        throw null;
    }

    public void rrOpSI(int i10, int i11) {
        this.eszJ2B0a.oZ7qYn((i10 & i11) | ((~i11) & this.eszJ2B0a.uYRSwDm()));
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean rtsRj() {
        return this.eszJ2B0a.eLbhX59K();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void sMxPLer(boolean z10) {
        rrOpSI(z10 ? 4 : 0, 4);
    }

    public void sVizei(View view) {
        m7KrVcu(view, new ActionBar.LayoutParams(-2, -2));
    }

    @Override // androidx.appcompat.app.ActionBar
    public void sgXstV() {
        this.eszJ2B0a.setVisibility(0);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void uTIfLNK0() {
        this.eszJ2B0a.setVisibility(8);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean uYRSwDm() {
        this.eszJ2B0a.n84TFkA9().removeCallbacks(this.oZ7qYn);
        B7egvu.oFBLnx7(this.eszJ2B0a.n84TFkA9(), this.oZ7qYn);
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void wtGiK9b(int i10) {
        this.eszJ2B0a.eImdmIyv(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void yxejkub(Configuration configuration) {
        super.yxejkub(configuration);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void z3luKc(int i10) {
        this.eszJ2B0a.c1pvtY(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public int zPJpxWz() {
        return this.eszJ2B0a.uYRSwDm();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void bsO5Vo(boolean z10) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public void egsKh(boolean z10) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public void gA0EO(boolean z10) {
    }
}
