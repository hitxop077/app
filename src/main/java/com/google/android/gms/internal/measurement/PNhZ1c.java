package com.google.android.gms.internal.measurement;

import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PNhZ1c implements VaiTyLF {
    @Override // com.google.android.gms.internal.measurement.VaiTyLF
    public final /* synthetic */ String aXYSYCVY(String str, AjKBk ajKBk) {
        return zDWsfFRp(str, ajKBk, ROakya.RAW_FILE_IO_TYPE);
    }

    @Override // com.google.android.gms.internal.measurement.VaiTyLF
    public final /* synthetic */ String dUI84(String str) {
        return aXYSYCVY(str, AjKBk.eszJ2B0a);
    }

    @Override // com.google.android.gms.internal.measurement.VaiTyLF
    public final /* synthetic */ String eLbhX59K(File file, String str, AjKBk ajKBk) {
        return aXYSYCVY(new File(file, str).getPath(), ajKBk);
    }

    @Override // com.google.android.gms.internal.measurement.VaiTyLF
    public final /* synthetic */ String eszJ2B0a(File file, String str) {
        return eLbhX59K(file, str, AjKBk.eszJ2B0a);
    }

    @Override // com.google.android.gms.internal.measurement.VaiTyLF
    public final String zDWsfFRp(String str, AjKBk ajKBk, ROakya rOakya) {
        return str;
    }
}
