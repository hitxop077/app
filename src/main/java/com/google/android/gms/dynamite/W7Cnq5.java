package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 implements DynamiteModule.AAnYcst {
    @Override // com.google.android.gms.dynamite.DynamiteModule.AAnYcst
    public final DynamiteModule.AAnYcst.C0849AAnYcst eszJ2B0a(Context context, String str, DynamiteModule.AAnYcst.MY3jR mY3jR) {
        int iAXYSYCVY;
        DynamiteModule.AAnYcst.C0849AAnYcst c0849AAnYcst = new DynamiteModule.AAnYcst.C0849AAnYcst();
        int iEszJ2B0a = mY3jR.eszJ2B0a(context, str);
        c0849AAnYcst.eszJ2B0a = iEszJ2B0a;
        int i10 = 1;
        int i11 = 0;
        if (iEszJ2B0a != 0) {
            iAXYSYCVY = mY3jR.aXYSYCVY(context, str, false);
            c0849AAnYcst.aXYSYCVY = iAXYSYCVY;
        } else {
            iAXYSYCVY = mY3jR.aXYSYCVY(context, str, true);
            c0849AAnYcst.aXYSYCVY = iAXYSYCVY;
        }
        int i12 = c0849AAnYcst.eszJ2B0a;
        if (i12 == 0) {
            if (iAXYSYCVY == 0) {
                i10 = 0;
            }
            c0849AAnYcst.eLbhX59K = i10;
            return c0849AAnYcst;
        }
        i11 = i12;
        if (i11 >= iAXYSYCVY) {
            i10 = -1;
        }
        c0849AAnYcst.eLbhX59K = i10;
        return c0849AAnYcst;
    }
}
