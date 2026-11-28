package com.paytmbank.walletnew;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PUGL0nwi extends androidx.lifecycle.KpPYc30.MY3jR {
    public static volatile PUGL0nwi ivfTYNl;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final MF0hzK aXYSYCVY;
    public final Application eLbhX59K;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PUGL0nwi eszJ2B0a(Application application, Fragment fragment) {
            PUGL0nwi pUGL0nwi;
            PUGL0nwi pUGL0nwi2 = PUGL0nwi.ivfTYNl;
            if (pUGL0nwi2 != null) {
                return pUGL0nwi2;
            }
            synchronized (PUGL0nwi.class) {
                try {
                    pUGL0nwi = PUGL0nwi.ivfTYNl;
                    if (pUGL0nwi == null) {
                        DefaultConstructorMarker defaultConstructorMarker = null;
                        Context applicationContext = application != null ? application.getApplicationContext() : null;
                        Intrinsics.checkNotNull(applicationContext);
                        MF0hzK mF0hzKEszJ2B0a = YPuLKyXn.eszJ2B0a(applicationContext, fragment);
                        Intrinsics.checkNotNullExpressionValue(mF0hzKEszJ2B0a, "provideAddMoneyRepository(...)");
                        pUGL0nwi = new PUGL0nwi(mF0hzKEszJ2B0a, application, defaultConstructorMarker);
                        PUGL0nwi.ivfTYNl = pUGL0nwi;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return pUGL0nwi;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ PUGL0nwi(MF0hzK mF0hzK, Application application, DefaultConstructorMarker defaultConstructorMarker) {
        this(mF0hzK, application);
    }

    @Override // androidx.lifecycle.KpPYc30.MY3jR, androidx.lifecycle.KpPYc30.LNd998w, androidx.lifecycle.KpPYc30.RFQ3AA8
    public androidx.lifecycle.Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(x0.class)) {
            return new x0(this.aXYSYCVY, this.eLbhX59K);
        }
        throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass.getName());
    }

    public PUGL0nwi(MF0hzK mF0hzK, Application application) {
        super(application);
        this.aXYSYCVY = mF0hzK;
        this.eLbhX59K = application;
    }
}
