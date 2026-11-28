package coil.fetch;

import android.webkit.MimeTypeMap;
import coil.decode.Gyx10a;
import java.io.File;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH implements HicDZW {
    public final File eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements HicDZW.MY3jR {
        @Override // coil.fetch.HicDZW.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public HicDZW eszJ2B0a(File file, azd8af.Lx1jI lx1jI, coil.N1vNRFSd n1vNRFSd) {
            return new JQAVH(file);
        }
    }

    public JQAVH(File file) {
        this.eszJ2B0a = file;
    }

    @Override // coil.fetch.HicDZW
    public Object eszJ2B0a(Continuation continuation) {
        return new VVpVRy(Gyx10a.zDWsfFRp(UjGBKKw.MY3jR.zDWsfFRp(UjGBKKw.vo5p9AUA, this.eszJ2B0a, false, 1, null), null, null, null, 14, null), MimeTypeMap.getSingleton().getMimeTypeFromExtension(FilesKt.getExtension(this.eszJ2B0a)), coil.decode.XbU7b.DISK);
    }
}
