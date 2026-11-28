package coil.fetch;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import coil.decode.Gyx10a;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements HicDZW {
    public final azd8af.Lx1jI aXYSYCVY;
    public final Uri eszJ2B0a;

    /* JADX INFO: renamed from: coil.fetch.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0806MY3jR implements HicDZW.MY3jR {
        @Override // coil.fetch.HicDZW.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public HicDZW eszJ2B0a(Uri uri, azd8af.Lx1jI lx1jI, coil.N1vNRFSd n1vNRFSd) {
            if (coil.util.Lx1jI.mTWLV(uri)) {
                return new MY3jR(uri, lx1jI);
            }
            return null;
        }
    }

    public MY3jR(Uri uri, azd8af.Lx1jI lx1jI) {
        this.eszJ2B0a = uri;
        this.aXYSYCVY = lx1jI;
    }

    @Override // coil.fetch.HicDZW
    public Object eszJ2B0a(Continuation continuation) {
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.drop(this.eszJ2B0a.getPathSegments(), 1), "/", null, null, 0, null, null, 62, null);
        return new VVpVRy(Gyx10a.aXYSYCVY(ZKBAd.eLbhX59K(ZKBAd.zPJpxWz(this.aXYSYCVY.dUI84().getAssets().open(strJoinToString$default))), this.aXYSYCVY.dUI84(), new coil.decode.MY3jR(strJoinToString$default)), coil.util.Lx1jI.zPJpxWz(MimeTypeMap.getSingleton(), strJoinToString$default), coil.decode.XbU7b.DISK);
    }
}
