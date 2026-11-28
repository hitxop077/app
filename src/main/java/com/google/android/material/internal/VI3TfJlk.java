package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class VI3TfJlk extends androidx.appcompat.view.menu.N1vNRFSd {
    public VI3TfJlk(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd, android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        androidx.appcompat.view.menu.W7Cnq5 w7Cnq5 = (androidx.appcompat.view.menu.W7Cnq5) eszJ2B0a(i10, i11, i12, charSequence);
        NUIvmoc nUIvmoc = new NUIvmoc(sMxPLer(), this, w7Cnq5);
        w7Cnq5.c1pvtY(nUIvmoc);
        return nUIvmoc;
    }
}
