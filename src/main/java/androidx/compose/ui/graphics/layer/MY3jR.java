package androidx.compose.ui.graphics.layer;

import androidx.compose.ui.graphics.LoLNhIF;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public RFQ3AA8 aXYSYCVY;
    public androidx.collection.UjGBKKw eLbhX59K;
    public RFQ3AA8 eszJ2B0a;
    public boolean ivfTYNl;
    public androidx.collection.UjGBKKw zDWsfFRp;

    public final boolean rjljd6i(RFQ3AA8 rfq3aa8) {
        if (!this.ivfTYNl) {
            LoLNhIF.eszJ2B0a("Only add dependencies during a tracking");
        }
        androidx.collection.UjGBKKw ujGBKKw = this.eLbhX59K;
        if (ujGBKKw != null) {
            Intrinsics.checkNotNull(ujGBKKw);
            ujGBKKw.oZ7qYn(rfq3aa8);
        } else if (this.eszJ2B0a != null) {
            androidx.collection.UjGBKKw ujGBKKwEszJ2B0a = androidx.collection.ZTkvew3.eszJ2B0a();
            RFQ3AA8 rfq3aa9 = this.eszJ2B0a;
            Intrinsics.checkNotNull(rfq3aa9);
            ujGBKKwEszJ2B0a.oZ7qYn(rfq3aa9);
            ujGBKKwEszJ2B0a.oZ7qYn(rfq3aa8);
            this.eLbhX59K = ujGBKKwEszJ2B0a;
            this.eszJ2B0a = null;
        } else {
            this.eszJ2B0a = rfq3aa8;
        }
        androidx.collection.UjGBKKw ujGBKKw2 = this.zDWsfFRp;
        if (ujGBKKw2 != null) {
            Intrinsics.checkNotNull(ujGBKKw2);
            return !ujGBKKw2.c1pvtY(rfq3aa8);
        }
        if (this.aXYSYCVY != rfq3aa8) {
            return true;
        }
        this.aXYSYCVY = null;
        return false;
    }
}
