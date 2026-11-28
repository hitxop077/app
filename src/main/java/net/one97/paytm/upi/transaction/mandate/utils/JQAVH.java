package net.one97.paytm.upi.transaction.mandate.utils;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JQAVH extends AfGFIA {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final String eLbhX59K = "SingleLiveEvent";
    public final AtomicBoolean eszJ2B0a = new AtomicBoolean(false);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public static final void zDWsfFRp(JQAVH jqavh, RNKsLmd rNKsLmd, Object obj) {
        if (jqavh.eszJ2B0a.compareAndSet(true, false)) {
            rNKsLmd.onChanged(obj);
        }
    }

    @Override // androidx.lifecycle.ZKBAd
    public void observe(RkdvoZ owner, final RNKsLmd observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        hasActiveObservers();
        super.observe(owner, new RNKsLmd() { // from class: net.one97.paytm.upi.transaction.mandate.utils.HicDZW
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                JQAVH.zDWsfFRp(this.njNibPNp, observer, obj);
            }
        });
    }

    @Override // androidx.lifecycle.AfGFIA, androidx.lifecycle.ZKBAd
    public void setValue(Object obj) {
        this.eszJ2B0a.set(true);
        super.setValue(obj);
    }
}
