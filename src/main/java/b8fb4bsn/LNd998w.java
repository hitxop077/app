package b8fb4bsn;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w extends MY3jR implements XbU7b {
    public LNd998w(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // b8fb4bsn.XbU7b
    public final void oZuW0(String str, Bundle bundle, GU39Hcg gU39Hcg) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        RFQ3AA8.eLbhX59K(parcelM8rcW6, bundle);
        RFQ3AA8.zDWsfFRp(parcelM8rcW6, gU39Hcg);
        ouycaSm(2, parcelM8rcW6);
    }
}
