package com.paytm.android.pd.scanner.usecase;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: com.paytm.android.pd.scanner.usecase.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1094MY3jR {
        public static /* synthetic */ boolean eszJ2B0a(MY3jR mY3jR, List list, boolean z10, boolean z11, float f10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isEnabled");
            }
            if ((i10 & 8) != 0) {
                f10 = 0.9f;
            }
            return mY3jR.eszJ2B0a(list, z10, z11, f10);
        }
    }

    boolean eszJ2B0a(List list, boolean z10, boolean z11, float f10);
}
