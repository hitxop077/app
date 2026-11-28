package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements DynamiteModule.AAnYcst {
    @Override // com.google.android.gms.dynamite.DynamiteModule.AAnYcst
    public final DynamiteModule.AAnYcst.C0849AAnYcst eszJ2B0a(Context context, String str, DynamiteModule.AAnYcst.MY3jR mY3jR) {
        DynamiteModule.AAnYcst.C0849AAnYcst c0849AAnYcst = new DynamiteModule.AAnYcst.C0849AAnYcst();
        int iAXYSYCVY = mY3jR.aXYSYCVY(context, str, true);
        c0849AAnYcst.aXYSYCVY = iAXYSYCVY;
        if (iAXYSYCVY != 0) {
            c0849AAnYcst.eLbhX59K = 1;
            return c0849AAnYcst;
        }
        int iEszJ2B0a = mY3jR.eszJ2B0a(context, str);
        c0849AAnYcst.eszJ2B0a = iEszJ2B0a;
        if (iEszJ2B0a != 0) {
            c0849AAnYcst.eLbhX59K = -1;
        }
        return c0849AAnYcst;
    }
}
