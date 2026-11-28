package org.chromium.net;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class UploadDataProviders {
    private UploadDataProviders() {
    }

    public static UploadDataProvider create(File file) {
        return Dt.MY3jR.aXYSYCVY(file);
    }

    public static UploadDataProvider create(ParcelFileDescriptor parcelFileDescriptor) {
        return Dt.MY3jR.eszJ2B0a(parcelFileDescriptor);
    }

    public static UploadDataProvider create(ByteBuffer byteBuffer) {
        return Dt.MY3jR.eLbhX59K(byteBuffer);
    }

    public static UploadDataProvider create(byte[] bArr, int i10, int i11) {
        return Dt.MY3jR.ivfTYNl(bArr, i10, i11);
    }

    public static UploadDataProvider create(byte[] bArr) {
        return Dt.MY3jR.zDWsfFRp(bArr);
    }
}
