package giabc;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import coil3.AfGFIA;
import coil3.EY5bX;
import coil3.NUIvmoc;
import coil3.Qq2TyU2J;
import coil3.decode.AXWzg4r;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b implements JQAVH {
    public final aa9a0.SFMiYa aXYSYCVY;
    public final EY5bX eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH.MY3jR {
        @Override // giabc.JQAVH.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public JQAVH eszJ2B0a(EY5bX eY5bX, aa9a0.SFMiYa sFMiYa, NUIvmoc nUIvmoc) {
            if (eLbhX59K(eY5bX)) {
                return new XbU7b(eY5bX, sFMiYa);
            }
            return null;
        }

        public final boolean eLbhX59K(EY5bX eY5bX) {
            return Intrinsics.areEqual(eY5bX.eLbhX59K(), "content");
        }
    }

    public XbU7b(EY5bX eY5bX, aa9a0.SFMiYa sFMiYa) {
        this.eszJ2B0a = eY5bX;
        this.aXYSYCVY = sFMiYa;
    }

    public final boolean aXYSYCVY(EY5bX eY5bX) {
        return Intrinsics.areEqual(eY5bX.eszJ2B0a(), "com.android.contacts") && Intrinsics.areEqual(CollectionsKt.lastOrNull(Qq2TyU2J.osx7Pl0E(eY5bX)), "display_photo");
    }

    public final boolean eLbhX59K(EY5bX eY5bX) {
        List listOsx7Pl0E;
        int size;
        return Intrinsics.areEqual(eY5bX.eszJ2B0a(), "media") && (size = (listOsx7Pl0E = Qq2TyU2J.osx7Pl0E(eY5bX)).size()) >= 3 && Intrinsics.areEqual(listOsx7Pl0E.get(size + (-3)), "audio") && Intrinsics.areEqual(listOsx7Pl0E.get(size + (-2)), "albums");
    }

    @Override // giabc.JQAVH
    public Object eszJ2B0a(Continuation continuation) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        Uri uriEszJ2B0a = AfGFIA.eszJ2B0a(this.eszJ2B0a);
        ContentResolver contentResolver = this.aXYSYCVY.eLbhX59K().getContentResolver();
        if (aXYSYCVY(this.eszJ2B0a)) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriEszJ2B0a, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + uriEszJ2B0a + "'.").toString());
            }
        } else if (Build.VERSION.SDK_INT < 29 || !eLbhX59K(this.eszJ2B0a)) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriEszJ2B0a, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to open '" + uriEszJ2B0a + "'.").toString());
            }
        } else {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFile(uriEszJ2B0a, "image/*", zDWsfFRp(), null);
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + uriEszJ2B0a + "'.").toString());
            }
        }
        return new U080F(AXWzg4r.eszJ2B0a(ZKBAd.eLbhX59K(ZKBAd.zPJpxWz(assetFileDescriptorOpenAssetFileDescriptor.createInputStream())), this.aXYSYCVY.dUI84(), new coil3.decode.N1vNRFSd(this.eszJ2B0a, assetFileDescriptorOpenAssetFileDescriptor)), contentResolver.getType(uriEszJ2B0a), coil3.decode.XbU7b.DISK);
    }

    public final Bundle zDWsfFRp() {
        bk1xwvoq.MY3jR mY3jRAXYSYCVY = this.aXYSYCVY.qLLw0g().aXYSYCVY();
        bk1xwvoq.MY3jR.C0767MY3jR c0767MY3jR = mY3jRAXYSYCVY instanceof bk1xwvoq.MY3jR.C0767MY3jR ? (bk1xwvoq.MY3jR.C0767MY3jR) mY3jRAXYSYCVY : null;
        if (c0767MY3jR == null) {
            return null;
        }
        int iOsx7Pl0E = c0767MY3jR.osx7Pl0E();
        bk1xwvoq.MY3jR mY3jREszJ2B0a = this.aXYSYCVY.qLLw0g().eszJ2B0a();
        bk1xwvoq.MY3jR.C0767MY3jR c0767MY3jR2 = mY3jREszJ2B0a instanceof bk1xwvoq.MY3jR.C0767MY3jR ? (bk1xwvoq.MY3jR.C0767MY3jR) mY3jREszJ2B0a : null;
        if (c0767MY3jR2 == null) {
            return null;
        }
        int iOsx7Pl0E2 = c0767MY3jR2.osx7Pl0E();
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("android.content.extra.SIZE", new Point(iOsx7Pl0E, iOsx7Pl0E2));
        return bundle;
    }
}
