package oa53b;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static LNd998w aXYSYCVY(Bundle bundle, String str) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(MY3jR.class.getClassLoader());
            return eszJ2B0a(bundle2.getParcelable(SFMiYa.EXTRA_INTENT_FROM_VOWEL_A));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static LNd998w eszJ2B0a(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return ((ParcelImpl) parcelable).eszJ2B0a();
        }
        throw new IllegalArgumentException("Invalid parcel");
    }
}
