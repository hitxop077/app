package b8fb4bsn;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class W7Cnq5 extends AAnYcst implements GU39Hcg {
    public W7Cnq5() {
        super("com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
    }

    @Override // b8fb4bsn.AAnYcst
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 2) {
            return false;
        }
        Bundle bundle = (Bundle) RFQ3AA8.eszJ2B0a(parcel, Bundle.CREATOR);
        RFQ3AA8.aXYSYCVY(parcel);
        rJCQt16(bundle);
        return true;
    }
}
