package com.paytm.android.pd.scanner.usecase;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements com.paytm.android.pd.scanner.usecase.MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final float aXYSYCVY(List list) {
        float fEszJ2B0a = 0.0f;
        if (list.size() < 3) {
            return 0.0f;
        }
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            int i12 = i11 % size;
            fEszJ2B0a = (fEszJ2B0a + (((W7Cnq5) list.get(i10)).eszJ2B0a() * ((W7Cnq5) list.get(i12)).aXYSYCVY())) - (((W7Cnq5) list.get(i12)).eszJ2B0a() * ((W7Cnq5) list.get(i10)).aXYSYCVY());
            i10 = i11;
        }
        return Math.abs(fEszJ2B0a / 2.0f);
    }

    public final boolean eLbhX59K(List list) {
        return list.size() == 4;
    }

    @Override // com.paytm.android.pd.scanner.usecase.MY3jR
    public boolean eszJ2B0a(List list, boolean z10, boolean z11, float f10) {
        List list2;
        return z11 && (list2 = list) != null && !list2.isEmpty() && zDWsfFRp(list) && !ivfTYNl(z10) && eLbhX59K(list) && osx7Pl0E(list, f10);
    }

    public final boolean osx7Pl0E(List list, float f10) {
        return aXYSYCVY(list) <= 250000.0f * f10;
    }

    public final boolean zDWsfFRp(List list) {
        return !list.isEmpty();
    }

    public final boolean ivfTYNl(boolean z10) {
        return z10;
    }
}
