package nozcevf;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd extends AAnYcst implements androidx.appcompat.view.menu.N1vNRFSd.MY3jR {
    public androidx.appcompat.view.menu.N1vNRFSd dNE3s;
    public WeakReference fdmP9GD;
    public Context gmzPK;
    public boolean pz7TsV;
    public boolean vskcqLTQ;
    public AAnYcst.MY3jR xINpNt2d;
    public ActionBarContextView zYD7SXW6;

    public N1vNRFSd(Context context, ActionBarContextView actionBarContextView, AAnYcst.MY3jR mY3jR, boolean z10) {
        this.gmzPK = context;
        this.zYD7SXW6 = actionBarContextView;
        this.xINpNt2d = mY3jR;
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSdJNLC3lHE = new androidx.appcompat.view.menu.N1vNRFSd(actionBarContextView.getContext()).jNLC3lHE(1);
        this.dNE3s = n1vNRFSdJNLC3lHE;
        n1vNRFSdJNLC3lHE.bzHsCEa(this);
        this.pz7TsV = z10;
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd.MY3jR
    public void aXYSYCVY(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
        qLLw0g();
        this.zYD7SXW6.q1ORKN();
    }

    @Override // nozcevf.AAnYcst
    public CharSequence dUI84() {
        return this.zYD7SXW6.getSubtitle();
    }

    @Override // nozcevf.AAnYcst
    public void eLbhX59K() {
        if (this.vskcqLTQ) {
            return;
        }
        this.vskcqLTQ = true;
        this.xINpNt2d.eszJ2B0a(this);
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd.MY3jR
    public boolean eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, MenuItem menuItem) {
        return this.xINpNt2d.zDWsfFRp(this, menuItem);
    }

    @Override // nozcevf.AAnYcst
    public Menu ivfTYNl() {
        return this.dNE3s;
    }

    @Override // nozcevf.AAnYcst
    public void jAM6dcNA(CharSequence charSequence) {
        this.zYD7SXW6.setTitle(charSequence);
    }

    @Override // nozcevf.AAnYcst
    public MenuInflater osx7Pl0E() {
        return new W7Cnq5(this.zYD7SXW6.getContext());
    }

    @Override // nozcevf.AAnYcst
    public boolean q1ORKN() {
        return this.zYD7SXW6.zPJpxWz();
    }

    @Override // nozcevf.AAnYcst
    public void qLLw0g() {
        this.xINpNt2d.eLbhX59K(this, this.dNE3s);
    }

    @Override // nozcevf.AAnYcst
    public void rJCQt16(int i10) {
        jAM6dcNA(this.gmzPK.getString(i10));
    }

    @Override // nozcevf.AAnYcst
    public CharSequence rjljd6i() {
        return this.zYD7SXW6.getTitle();
    }

    @Override // nozcevf.AAnYcst
    public void rtsRj(boolean z10) {
        super.rtsRj(z10);
        this.zYD7SXW6.setTitleOptional(z10);
    }

    @Override // nozcevf.AAnYcst
    public void uTIfLNK0(View view) {
        this.zYD7SXW6.setCustomView(view);
        this.fdmP9GD = view != null ? new WeakReference(view) : null;
    }

    @Override // nozcevf.AAnYcst
    public void uYRSwDm(int i10) {
        yxejkub(this.gmzPK.getString(i10));
    }

    @Override // nozcevf.AAnYcst
    public void yxejkub(CharSequence charSequence) {
        this.zYD7SXW6.setSubtitle(charSequence);
    }

    @Override // nozcevf.AAnYcst
    public View zDWsfFRp() {
        WeakReference weakReference = this.fdmP9GD;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }
}
