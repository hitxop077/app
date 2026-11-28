package com.paytmbank.paymentsBank;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class GU39Hcg extends KpPYc30.LNd998w {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static volatile GU39Hcg zDWsfFRp;
    public Application aXYSYCVY;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GU39Hcg aXYSYCVY(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            if (eszJ2B0a() == null) {
                synchronized (GU39Hcg.class) {
                    try {
                        MY3jR mY3jR = GU39Hcg.eLbhX59K;
                        if (mY3jR.eszJ2B0a() == null) {
                            mY3jR.eLbhX59K(new GU39Hcg(application));
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            GU39Hcg gU39HcgEszJ2B0a = eszJ2B0a();
            Intrinsics.checkNotNull(gU39HcgEszJ2B0a);
            return gU39HcgEszJ2B0a;
        }

        public final void eLbhX59K(GU39Hcg gU39Hcg) {
            GU39Hcg.zDWsfFRp = gU39Hcg;
        }

        public final GU39Hcg eszJ2B0a() {
            return GU39Hcg.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public GU39Hcg(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.aXYSYCVY = application;
    }

    public static final GU39Hcg aXYSYCVY(Application application) {
        return eLbhX59K.aXYSYCVY(application);
    }

    @Override // androidx.lifecycle.KpPYc30.LNd998w, androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass, giothpj5.MY3jR extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (Intrinsics.areEqual(modelClass, v.class)) {
            return new v(Bv3FS.eLbhX59K.aXYSYCVY(JQAVH.aXYSYCVY.eszJ2B0a(this.aXYSYCVY), Lx1jI.aXYSYCVY.eszJ2B0a(this.aXYSYCVY)));
        }
        if (Intrinsics.areEqual(modelClass, o0.class)) {
            return new o0(Bv3FS.eLbhX59K.aXYSYCVY(JQAVH.aXYSYCVY.eszJ2B0a(this.aXYSYCVY), Lx1jI.aXYSYCVY.eszJ2B0a(this.aXYSYCVY)));
        }
        Intrinsics.checkNotNull(null, "null cannot be cast to non-null type T of com.paytmbank.paymentsBank.utils.PBViewModeProviderFactory.create");
        return null;
    }
}
