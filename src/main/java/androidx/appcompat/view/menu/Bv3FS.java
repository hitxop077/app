package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Bv3FS extends N1vNRFSd implements SubMenu {
    public N1vNRFSd nyeBEo;
    public W7Cnq5 wtGiK9b;

    public Bv3FS(Context context, N1vNRFSd n1vNRFSd, W7Cnq5 w7Cnq5) {
        super(context);
        this.nyeBEo = n1vNRFSd;
        this.wtGiK9b = w7Cnq5;
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd
    public String bsO5Vo() {
        W7Cnq5 w7Cnq5 = this.wtGiK9b;
        int itemId = w7Cnq5 != null ? w7Cnq5.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.bsO5Vo() + SFMiYa.COLON + itemId;
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd
    public void bzHsCEa(N1vNRFSd.MY3jR mY3jR) {
        this.nyeBEo.bzHsCEa(mY3jR);
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd
    public boolean ceTXybVl() {
        return this.nyeBEo.ceTXybVl();
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd
    public boolean d3penA() {
        return this.nyeBEo.d3penA();
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd
    public boolean f4bPf() {
        return this.nyeBEo.f4bPf();
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd
    public N1vNRFSd fk0tr() {
        return this.nyeBEo.fk0tr();
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.wtGiK9b;
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd
    public boolean oZ7qYn(N1vNRFSd n1vNRFSd, MenuItem menuItem) {
        return super.oZ7qYn(n1vNRFSd, menuItem) || this.nyeBEo.oZ7qYn(n1vNRFSd, menuItem);
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd
    public boolean osx7Pl0E(W7Cnq5 w7Cnq5) {
        return this.nyeBEo.osx7Pl0E(w7Cnq5);
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd, android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.nyeBEo.setGroupDividerEnabled(z10);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.akPTh9t(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.dhljW(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.pXVfQS(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.wtGiK9b.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd, android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.nyeBEo.setQwertyMode(z10);
    }

    public Menu supclA() {
        return this.nyeBEo;
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd
    public boolean uTIfLNK0(W7Cnq5 w7Cnq5) {
        return this.nyeBEo.uTIfLNK0(w7Cnq5);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i10) {
        return (SubMenu) super.wZvYQ(i10);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i10) {
        return (SubMenu) super.htsFy(i10);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i10) {
        this.wtGiK9b.setIcon(i10);
        return this;
    }
}
