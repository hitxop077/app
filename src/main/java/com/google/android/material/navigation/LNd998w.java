package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w extends androidx.appcompat.view.menu.N1vNRFSd {
    public final Class nyeBEo;
    public final int wtGiK9b;

    public LNd998w(Context context, Class cls, int i10) {
        super(context);
        this.nyeBEo = cls;
        this.wtGiK9b = i10;
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd, android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.nyeBEo.getSimpleName() + " does not support submenus");
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd
    public MenuItem eszJ2B0a(int i10, int i11, int i12, CharSequence charSequence) {
        if (size() + 1 <= this.wtGiK9b) {
            gbFHS2();
            MenuItem menuItemEszJ2B0a = super.eszJ2B0a(i10, i11, i12, charSequence);
            if (menuItemEszJ2B0a instanceof W7Cnq5) {
                ((W7Cnq5) menuItemEszJ2B0a).oyaOvpOs(true);
            }
            oFBLnx7();
            return menuItemEszJ2B0a;
        }
        String simpleName = this.nyeBEo.getSimpleName();
        throw new IllegalArgumentException("Maximum number of items supported by " + simpleName + " is " + this.wtGiK9b + ". Limit can be checked with " + simpleName + "#getMaxItemCount()");
    }
}
