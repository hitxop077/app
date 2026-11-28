package coil.fetch;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import coil.decode.Gyx10a;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements HicDZW {
    public final azd8af.Lx1jI aXYSYCVY;
    public final Uri eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements HicDZW.MY3jR {
        @Override // coil.fetch.HicDZW.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public HicDZW eszJ2B0a(Uri uri, azd8af.Lx1jI lx1jI, coil.N1vNRFSd n1vNRFSd) {
            if (eLbhX59K(uri)) {
                return new N1vNRFSd(uri, lx1jI);
            }
            return null;
        }

        public final boolean eLbhX59K(Uri uri) {
            return Intrinsics.areEqual(uri.getScheme(), "content");
        }
    }

    public N1vNRFSd(Uri uri, azd8af.Lx1jI lx1jI) {
        this.eszJ2B0a = uri;
        this.aXYSYCVY = lx1jI;
    }

    public final boolean aXYSYCVY(Uri uri) {
        return Intrinsics.areEqual(uri.getAuthority(), "com.android.contacts") && Intrinsics.areEqual(uri.getLastPathSegment(), "display_photo");
    }

    public final boolean eLbhX59K(Uri uri) {
        List<String> pathSegments;
        int size;
        return Intrinsics.areEqual(uri.getAuthority(), "media") && (size = (pathSegments = uri.getPathSegments()).size()) >= 3 && Intrinsics.areEqual(pathSegments.get(size + (-3)), "audio") && Intrinsics.areEqual(pathSegments.get(size + (-2)), "albums");
    }

    @Override // coil.fetch.HicDZW
    public Object eszJ2B0a(Continuation continuation) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream;
        ContentResolver contentResolver = this.aXYSYCVY.dUI84().getContentResolver();
        if (aXYSYCVY(this.eszJ2B0a)) {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(this.eszJ2B0a, "r");
            inputStreamOpenInputStream = assetFileDescriptorOpenAssetFileDescriptor != null ? assetFileDescriptorOpenAssetFileDescriptor.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + this.eszJ2B0a + "'.").toString());
            }
        } else if (Build.VERSION.SDK_INT < 29 || !eLbhX59K(this.eszJ2B0a)) {
            inputStreamOpenInputStream = contentResolver.openInputStream(this.eszJ2B0a);
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to open '" + this.eszJ2B0a + "'.").toString());
            }
        } else {
            AssetFileDescriptor assetFileDescriptorOpenTypedAssetFile = contentResolver.openTypedAssetFile(this.eszJ2B0a, "image/*", zDWsfFRp(), null);
            inputStreamOpenInputStream = assetFileDescriptorOpenTypedAssetFile != null ? assetFileDescriptorOpenTypedAssetFile.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + this.eszJ2B0a + "'.").toString());
            }
        }
        return new VVpVRy(Gyx10a.aXYSYCVY(ZKBAd.eLbhX59K(ZKBAd.zPJpxWz(inputStreamOpenInputStream)), this.aXYSYCVY.dUI84(), new coil.decode.N1vNRFSd(this.eszJ2B0a)), contentResolver.getType(this.eszJ2B0a), coil.decode.XbU7b.DISK);
    }

    public final Bundle zDWsfFRp() {
        l2hxr7s.RFQ3AA8 rfq3aa8ZDWsfFRp = this.aXYSYCVY.yxejkub().zDWsfFRp();
        l2hxr7s.RFQ3AA8.MY3jR mY3jR = rfq3aa8ZDWsfFRp instanceof l2hxr7s.RFQ3AA8.MY3jR ? (l2hxr7s.RFQ3AA8.MY3jR) rfq3aa8ZDWsfFRp : null;
        if (mY3jR == null) {
            return null;
        }
        int i10 = mY3jR.eszJ2B0a;
        l2hxr7s.RFQ3AA8 rfq3aa8ELbhX59K = this.aXYSYCVY.yxejkub().eLbhX59K();
        l2hxr7s.RFQ3AA8.MY3jR mY3jR2 = rfq3aa8ELbhX59K instanceof l2hxr7s.RFQ3AA8.MY3jR ? (l2hxr7s.RFQ3AA8.MY3jR) rfq3aa8ELbhX59K : null;
        if (mY3jR2 == null) {
            return null;
        }
        int i11 = mY3jR2.eszJ2B0a;
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("android.content.extra.SIZE", new Point(i10, i11));
        return bundle;
    }
}
