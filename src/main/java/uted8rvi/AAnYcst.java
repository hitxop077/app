package uted8rvi;

import android.net.Uri;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.common.images.WebImage;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static Uri eszJ2B0a(MediaInfo mediaInfo, int i10) {
        MediaMetadata mediaMetadataHLnhOuCL;
        if (mediaInfo == null || (mediaMetadataHLnhOuCL = mediaInfo.hLnhOuCL()) == null || mediaMetadataHLnhOuCL.q1ORKN() == null || mediaMetadataHLnhOuCL.q1ORKN().size() <= i10) {
            return null;
        }
        return ((WebImage) mediaMetadataHLnhOuCL.q1ORKN().get(i10)).qLLw0g();
    }
}
