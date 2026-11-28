package v1rhqhyl;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy {
    public final W7Cnq5 aXYSYCVY;
    public final RFQ3AA8 eLbhX59K;
    public final Context eszJ2B0a;
    public final W7Cnq5 ivfTYNl;
    public final W7Cnq5 zDWsfFRp;

    public VVpVRy(Context context, k5en3m.AAnYcst taskExecutor, W7Cnq5 batteryChargingTracker, RFQ3AA8 batteryNotLowTracker, W7Cnq5 networkStateTracker, W7Cnq5 storageNotLowTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Intrinsics.checkNotNullParameter(batteryChargingTracker, "batteryChargingTracker");
        Intrinsics.checkNotNullParameter(batteryNotLowTracker, "batteryNotLowTracker");
        Intrinsics.checkNotNullParameter(networkStateTracker, "networkStateTracker");
        Intrinsics.checkNotNullParameter(storageNotLowTracker, "storageNotLowTracker");
        this.eszJ2B0a = context;
        this.aXYSYCVY = batteryChargingTracker;
        this.eLbhX59K = batteryNotLowTracker;
        this.zDWsfFRp = networkStateTracker;
        this.ivfTYNl = storageNotLowTracker;
    }

    public final RFQ3AA8 aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final Context eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final W7Cnq5 eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final W7Cnq5 ivfTYNl() {
        return this.ivfTYNl;
    }

    public final W7Cnq5 zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public /* synthetic */ VVpVRy(Context context, k5en3m.AAnYcst aAnYcst, W7Cnq5 w7Cnq5, RFQ3AA8 rfq3aa8, W7Cnq5 w7Cnq6, W7Cnq5 w7Cnq7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        W7Cnq5 mY3jR;
        RFQ3AA8 rfq3aa9;
        W7Cnq5 w7Cnq5EszJ2B0a;
        W7Cnq5 lx1jI;
        if ((i10 & 4) != 0) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            mY3jR = new MY3jR(applicationContext, aAnYcst);
        } else {
            mY3jR = w7Cnq5;
        }
        if ((i10 & 8) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "context.applicationContext");
            rfq3aa9 = new RFQ3AA8(applicationContext2, aAnYcst);
        } else {
            rfq3aa9 = rfq3aa8;
        }
        if ((i10 & 16) != 0) {
            Context applicationContext3 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "context.applicationContext");
            w7Cnq5EszJ2B0a = JQAVH.eszJ2B0a(applicationContext3, aAnYcst);
        } else {
            w7Cnq5EszJ2B0a = w7Cnq6;
        }
        if ((i10 & 32) != 0) {
            Context applicationContext4 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext4, "context.applicationContext");
            lx1jI = new Lx1jI(applicationContext4, aAnYcst);
        } else {
            lx1jI = w7Cnq7;
        }
        this(context, aAnYcst, mY3jR, rfq3aa9, w7Cnq5EszJ2B0a, lx1jI);
    }
}
