package coil3.decode;

import android.content.res.AssetFileDescriptor;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class UvR31Td {
    public static final ImageDecoder.Source aXYSYCVY(O5Z56VT6 o5z56vt6, aa9a0.SFMiYa sFMiYa, boolean z10) {
        p090cr.UjGBKKw ujGBKKwFJF5ikJ;
        if (o5z56vt6.mTWLV() == p090cr.Bv3FS.vo5p9AUA && (ujGBKKwFJF5ikJ = o5z56vt6.fJF5ikJ()) != null) {
            return ImageDecoder.createSource(ujGBKKwFJF5ikJ.jAM6dcNA());
        }
        O5Z56VT6.MY3jR mY3jRELbhX59K = o5z56vt6.eLbhX59K();
        if (mY3jRELbhX59K instanceof MY3jR) {
            return ImageDecoder.createSource(sFMiYa.eLbhX59K().getAssets(), ((MY3jR) mY3jRELbhX59K).eszJ2B0a());
        }
        if ((mY3jRELbhX59K instanceof N1vNRFSd) && Build.VERSION.SDK_INT >= 29) {
            try {
                final AssetFileDescriptor assetFileDescriptorEszJ2B0a = ((N1vNRFSd) mY3jRELbhX59K).eszJ2B0a();
                Os.lseek(assetFileDescriptorEszJ2B0a.getFileDescriptor(), assetFileDescriptorEszJ2B0a.getStartOffset(), OsConstants.SEEK_SET);
                return ImageDecoder.createSource((Callable<AssetFileDescriptor>) new Callable() { // from class: coil3.decode.QChIE25g
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return UvR31Td.eLbhX59K(assetFileDescriptorEszJ2B0a);
                    }
                });
            } catch (ErrnoException unused) {
                return null;
            }
        }
        if (mY3jRELbhX59K instanceof JmXmcSi) {
            JmXmcSi jmXmcSi = (JmXmcSi) mY3jRELbhX59K;
            if (Intrinsics.areEqual(jmXmcSi.eszJ2B0a(), sFMiYa.eLbhX59K().getPackageName())) {
                return ImageDecoder.createSource(sFMiYa.eLbhX59K().getResources(), jmXmcSi.aXYSYCVY());
            }
        }
        if (!(mY3jRELbhX59K instanceof LNd998w)) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30 || !z10 || ((LNd998w) mY3jRELbhX59K).eszJ2B0a().isDirect()) {
            return ImageDecoder.createSource(((LNd998w) mY3jRELbhX59K).eszJ2B0a());
        }
        return null;
    }

    public static final AssetFileDescriptor eLbhX59K(AssetFileDescriptor assetFileDescriptor) {
        return assetFileDescriptor;
    }
}
