package com.paytm.scannerx.usecase;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.provider.MediaStore;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg implements N1vNRFSd {
    public final boolean aXYSYCVY;
    public final ContentResolver eszJ2B0a;

    public GU39Hcg(ContentResolver contentResolver, boolean z10) {
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        this.eszJ2B0a = contentResolver;
        this.aXYSYCVY = z10;
    }

    @Override // com.paytm.scannerx.usecase.N1vNRFSd
    public I0.MY3jR eszJ2B0a(Uri uri) throws IOException {
        Bitmap bitmapDecodeBitmap;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (this.aXYSYCVY) {
            bitmapDecodeBitmap = MediaStore.Images.Media.getBitmap(this.eszJ2B0a, uri);
        } else {
            ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(this.eszJ2B0a, uri);
            Intrinsics.checkNotNullExpressionValue(sourceCreateSource, "createSource(...)");
            bitmapDecodeBitmap = ImageDecoder.decodeBitmap(sourceCreateSource);
        }
        I0.MY3jR mY3jREszJ2B0a = I0.MY3jR.eszJ2B0a(bitmapDecodeBitmap, 0);
        Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "fromBitmap(...)");
        return mY3jREszJ2B0a;
    }
}
