package w21gkqr;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd extends AAnYcst implements Menu {
    public final tpy3g80.MY3jR zDWsfFRp;

    public N1vNRFSd(Context context, tpy3g80.MY3jR mY3jR) {
        super(context);
        if (mY3jR == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.zDWsfFRp = mY3jR;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return eLbhX59K(this.zDWsfFRp.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.zDWsfFRp.addIntentOptions(i10, i11, i12, componentName, intentArr, intent, i13, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i14 = 0; i14 < length; i14++) {
                menuItemArr[i14] = eLbhX59K(menuItemArr2[i14]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return zDWsfFRp(this.zDWsfFRp.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        ivfTYNl();
        this.zDWsfFRp.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.zDWsfFRp.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i10) {
        return eLbhX59K(this.zDWsfFRp.findItem(i10));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i10) {
        return eLbhX59K(this.zDWsfFRp.getItem(i10));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.zDWsfFRp.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return this.zDWsfFRp.isShortcutKey(i10, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i10, int i11) {
        return this.zDWsfFRp.performIdentifierAction(i10, i11);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        return this.zDWsfFRp.performShortcut(i10, keyEvent, i11);
    }

    @Override // android.view.Menu
    public void removeGroup(int i10) {
        osx7Pl0E(i10);
        this.zDWsfFRp.removeGroup(i10);
    }

    @Override // android.view.Menu
    public void removeItem(int i10) {
        dUI84(i10);
        this.zDWsfFRp.removeItem(i10);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i10, boolean z10, boolean z11) {
        this.zDWsfFRp.setGroupCheckable(i10, z10, z11);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i10, boolean z10) {
        this.zDWsfFRp.setGroupEnabled(i10, z10);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i10, boolean z10) {
        this.zDWsfFRp.setGroupVisible(i10, z10);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.zDWsfFRp.setQwertyMode(z10);
    }

    @Override // android.view.Menu
    public int size() {
        return this.zDWsfFRp.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i10) {
        return eLbhX59K(this.zDWsfFRp.add(i10));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10) {
        return zDWsfFRp(this.zDWsfFRp.addSubMenu(i10));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return eLbhX59K(this.zDWsfFRp.add(i10, i11, i12, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        return zDWsfFRp(this.zDWsfFRp.addSubMenu(i10, i11, i12, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, int i13) {
        return eLbhX59K(this.zDWsfFRp.add(i10, i11, i12, i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return zDWsfFRp(this.zDWsfFRp.addSubMenu(i10, i11, i12, i13));
    }
}
