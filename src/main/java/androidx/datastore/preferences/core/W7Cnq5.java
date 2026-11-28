package androidx.datastore.preferences.core;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class W7Cnq5 {
    public static final RFQ3AA8 aXYSYCVY(XbU7b.AAnYcst... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(null, false, 1, null);
        rfq3aa8.oZ7qYn((XbU7b.AAnYcst[]) Arrays.copyOf(pairs, pairs.length));
        return rfq3aa8;
    }

    public static final XbU7b eszJ2B0a() {
        return new RFQ3AA8(null, true, 1, null);
    }
}
