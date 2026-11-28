package androidx.work.impl;

import android.content.Context;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class VX4rr extends lf2n1xp.AAnYcst {
    public final Context eszJ2B0a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VX4rr(Context context) {
        super(9, 10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    @Override // lf2n1xp.AAnYcst
    public void migrate(pg42gf77.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, lLImZ.uKYGCJyINz);
        rfq3aa8.qTUhfZ("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        androidx.work.impl.utils.ItX6BnZf.eLbhX59K(this.eszJ2B0a, rfq3aa8);
        androidx.work.impl.utils.VI3TfJlk.eLbhX59K(this.eszJ2B0a, rfq3aa8);
    }
}
