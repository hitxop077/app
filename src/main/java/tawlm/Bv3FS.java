package tawlm;

import com.google.android.gms.cast.MediaMetadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Bv3FS {
    /* JADX WARN: Code duplicated, block: B:13:0x001b  */
    /* JADX WARN: Code duplicated, block: B:19:0x002c A[PHI: r1
  0x002c: PHI (r1v5 java.lang.String) = (r1v3 java.lang.String), (r1v4 java.lang.String) binds: [B:18:0x002a, B:21:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    public static String eszJ2B0a(MediaMetadata mediaMetadata) {
        String str = "com.google.android.gms.cast.metadata.SUBTITLE";
        if (!mediaMetadata.qLLw0g("com.google.android.gms.cast.metadata.SUBTITLE")) {
            int iYxejkub = mediaMetadata.yxejkub();
            if (iYxejkub == 1) {
                str = "com.google.android.gms.cast.metadata.STUDIO";
            } else if (iYxejkub == 2) {
                str = "com.google.android.gms.cast.metadata.SERIES_TITLE";
            } else if (iYxejkub != 3) {
                if (iYxejkub == 4) {
                    str = "com.google.android.gms.cast.metadata.ARTIST";
                }
            } else if (mediaMetadata.qLLw0g("com.google.android.gms.cast.metadata.ARTIST")) {
                str = "com.google.android.gms.cast.metadata.ARTIST";
            } else {
                String str2 = "com.google.android.gms.cast.metadata.ALBUM_ARTIST";
                if (mediaMetadata.qLLw0g("com.google.android.gms.cast.metadata.ALBUM_ARTIST")) {
                    str = str2;
                } else {
                    str2 = "com.google.android.gms.cast.metadata.COMPOSER";
                    if (mediaMetadata.qLLw0g("com.google.android.gms.cast.metadata.COMPOSER")) {
                        str = str2;
                    }
                }
            }
        }
        return mediaMetadata.egsKh(str);
    }
}
