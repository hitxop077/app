package pswdyn;

import android.os.Build;
import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RkdvoZ implements wtq3v5k.Lx1jI {
    public final Gyx10a eszJ2B0a;

    public RkdvoZ(Gyx10a gyx10a) {
        this.eszJ2B0a = gyx10a;
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public d14g6x.Jg4Z0Io9 aXYSYCVY(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        return this.eszJ2B0a.zDWsfFRp(parcelFileDescriptor, i10, i11, hicDZW);
    }

    public final boolean ivfTYNl(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean eszJ2B0a(ParcelFileDescriptor parcelFileDescriptor, wtq3v5k.HicDZW hicDZW) {
        return ivfTYNl(parcelFileDescriptor) && this.eszJ2B0a.yxejkub(parcelFileDescriptor);
    }
}
