package rm5okpa;

import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {
    public static final ClassLoader eszJ2B0a = RFQ3AA8.class.getClassLoader();

    public static boolean aXYSYCVY(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static void eszJ2B0a(Parcel parcel, boolean z10) {
        parcel.writeInt(z10 ? 1 : 0);
    }
}
