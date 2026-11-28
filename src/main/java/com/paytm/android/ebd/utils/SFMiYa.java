package com.paytm.android.ebd.utils;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class SFMiYa extends androidx.lifecycle.AfGFIA {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public static final String zDWsfFRp = "SingleLiveEvent";
    public final AtomicBoolean eszJ2B0a = new AtomicBoolean(false);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public static final void zDWsfFRp(SFMiYa sFMiYa, androidx.lifecycle.RNKsLmd rNKsLmd, Object obj) {
        if (sFMiYa.eszJ2B0a.compareAndSet(true, false)) {
            rNKsLmd.onChanged(obj);
        }
    }

    @Override // androidx.lifecycle.ZKBAd
    public void observe(androidx.lifecycle.RkdvoZ owner, final androidx.lifecycle.RNKsLmd observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        hasActiveObservers();
        super.observe(owner, new androidx.lifecycle.RNKsLmd() { // from class: com.paytm.android.ebd.utils.VVpVRy
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                SFMiYa.zDWsfFRp(this.njNibPNp, observer, obj);
            }
        });
    }

    @Override // androidx.lifecycle.AfGFIA, androidx.lifecycle.ZKBAd
    public void setValue(Object obj) {
        this.eszJ2B0a.set(true);
        super.setValue(obj);
    }
}
