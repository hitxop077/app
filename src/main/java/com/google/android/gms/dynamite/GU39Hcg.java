package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg implements DynamiteModule.AAnYcst {
    /* JADX WARN: Code duplicated, block: B:7:0x001b A[DONT_INVERT, PHI: r4
  0x001b: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // com.google.android.gms.dynamite.DynamiteModule.AAnYcst
    public final DynamiteModule.AAnYcst.C0849AAnYcst eszJ2B0a(Context context, String str, DynamiteModule.AAnYcst.MY3jR mY3jR) {
        DynamiteModule.AAnYcst.C0849AAnYcst c0849AAnYcst = new DynamiteModule.AAnYcst.C0849AAnYcst();
        c0849AAnYcst.eszJ2B0a = mY3jR.eszJ2B0a(context, str);
        int i10 = 1;
        int iAXYSYCVY = mY3jR.aXYSYCVY(context, str, true);
        c0849AAnYcst.aXYSYCVY = iAXYSYCVY;
        int i11 = c0849AAnYcst.eszJ2B0a;
        if (i11 == 0) {
            i11 = 0;
            if (iAXYSYCVY == 0) {
                i10 = 0;
            } else if (iAXYSYCVY < i11) {
                i10 = -1;
            }
        } else if (iAXYSYCVY < i11) {
            i10 = -1;
        }
        c0849AAnYcst.eLbhX59K = i10;
        return c0849AAnYcst;
    }
}
