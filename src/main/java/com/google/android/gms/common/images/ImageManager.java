package com.google.android.gms.common.images;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import ir9vwy.N1vNRFSd;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ImageManager {
    public static final Object eszJ2B0a = new Object();
    public static final HashSet aXYSYCVY = new HashSet();

    /* JADX INFO: compiled from: Obfuscated */
    public final class ImageReceiver extends ResultReceiver {
        public final Uri njNibPNp;
        public final ArrayList vo5p9AUA;

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i10, Bundle bundle) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundle.getParcelable("com.google.android.gms.extra.fileDescriptor");
            ImageManager.oZ7qYn(null).execute(new MY3jR(null, this.njNibPNp, parcelFileDescriptor));
        }
    }

    public static /* bridge */ /* synthetic */ Handler aXYSYCVY(ImageManager imageManager) {
        throw null;
    }

    public static /* bridge */ /* synthetic */ Map dUI84(ImageManager imageManager) {
        throw null;
    }

    public static /* bridge */ /* synthetic */ N1vNRFSd eLbhX59K(ImageManager imageManager) {
        throw null;
    }

    public static /* bridge */ /* synthetic */ Context eszJ2B0a(ImageManager imageManager) {
        throw null;
    }

    public static /* bridge */ /* synthetic */ ExecutorService oZ7qYn(ImageManager imageManager) {
        throw null;
    }

    public static /* bridge */ /* synthetic */ Map osx7Pl0E(ImageManager imageManager) {
        throw null;
    }
}
