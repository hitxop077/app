package org.jetbrains.compose.resources;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.compose.runtime.HUx1xD;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class JmXmcSi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements O5Z56VT6 {
        public final Lazy eszJ2B0a = LazyKt.lazy(C2150MY3jR.INSTANCE);

        /* JADX INFO: renamed from: org.jetbrains.compose.resources.JmXmcSi$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2150MY3jR extends Lambda implements Function0 {
            public static final C2150MY3jR INSTANCE = new C2150MY3jR();

            public C2150MY3jR() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final AssetManager invoke() {
                Context contextAXYSYCVY = org.jetbrains.compose.resources.MY3jR.aXYSYCVY();
                if (contextAXYSYCVY != null) {
                    return contextAXYSYCVY.getAssets();
                }
                throw new IllegalStateException("Android context is not initialized. If it happens in the Preview mode then call PreviewContextConfigurationEffect() function.");
            }
        }

        @Override // org.jetbrains.compose.resources.O5Z56VT6
        public Object aXYSYCVY(String str, Continuation continuation) throws Lx1jI, IOException {
            InputStream inputStreamDUI84 = dUI84(str);
            try {
                byte[] bytes = ByteStreamsKt.readBytes(inputStreamDUI84);
                CloseableKt.closeFinally(inputStreamDUI84, null);
                return bytes;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(inputStreamDUI84, th2);
                    throw th3;
                }
            }
        }

        public final InputStream dUI84(String str) throws Lx1jI, IOException {
            try {
                try {
                    InputStream inputStreamOpen = zDWsfFRp().open(str);
                    Intrinsics.checkNotNull(inputStreamOpen);
                    return inputStreamOpen;
                } catch (FileNotFoundException unused) {
                    return rjljd6i(osx7Pl0E(), str);
                }
            } catch (FileNotFoundException unused2) {
                InputStream resourceAsStream = ivfTYNl().getResourceAsStream(str);
                if (resourceAsStream != null) {
                    return resourceAsStream;
                }
                throw new Lx1jI(str);
            }
        }

        @Override // org.jetbrains.compose.resources.O5Z56VT6
        public String eLbhX59K(String path) throws Lx1jI, URISyntaxException {
            Object uri;
            Intrinsics.checkNotNullParameter(path, "path");
            if (oZ7qYn(zDWsfFRp(), path) || oZ7qYn(osx7Pl0E(), path)) {
                uri = Uri.parse("file:///android_asset/" + path);
            } else {
                URL resource = ivfTYNl().getResource(path);
                if (resource == null) {
                    throw new Lx1jI(path);
                }
                uri = resource.toURI();
            }
            return uri.toString();
        }

        @Override // org.jetbrains.compose.resources.O5Z56VT6
        public Object eszJ2B0a(String str, long j10, long j11, Continuation continuation) throws Lx1jI, IOException {
            InputStream inputStreamDUI84 = dUI84(str);
            int i10 = (int) j11;
            byte[] bArr = new byte[i10];
            try {
                qLLw0g(inputStreamDUI84, j10);
                zPJpxWz(inputStreamDUI84, bArr, 0, i10);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(inputStreamDUI84, null);
                return bArr;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(inputStreamDUI84, th2);
                    throw th3;
                }
            }
        }

        public final ClassLoader ivfTYNl() {
            ClassLoader classLoader = MY3jR.class.getClassLoader();
            if (classLoader != null) {
                return classLoader;
            }
            throw new IllegalStateException("Cannot find class loader");
        }

        public final boolean oZ7qYn(AssetManager assetManager, String str) throws IOException {
            try {
                InputStream inputStreamRjljd6i = rjljd6i(assetManager, str);
                if (inputStreamRjljd6i != null) {
                    inputStreamRjljd6i.close();
                }
                return true;
            } catch (FileNotFoundException unused) {
                return false;
            }
        }

        public final AssetManager osx7Pl0E() {
            try {
                return org.jetbrains.compose.resources.MY3jR.eLbhX59K().getAssets();
            } catch (NoClassDefFoundError unused) {
                return null;
            }
        }

        public final void qLLw0g(InputStream inputStream, long j10) throws IOException {
            long j11 = 0;
            while (j11 < j10) {
                long jSkip = inputStream.skip(j10 - j11);
                if (jSkip == 0) {
                    return;
                } else {
                    j11 += jSkip;
                }
            }
        }

        public final InputStream rjljd6i(AssetManager assetManager, String str) throws FileNotFoundException {
            InputStream inputStreamOpen = assetManager != null ? assetManager.open(str) : null;
            if (inputStreamOpen != null) {
                return inputStreamOpen;
            }
            throw new FileNotFoundException("Current AssetManager is null.");
        }

        public final AssetManager zDWsfFRp() {
            Object value = this.eszJ2B0a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (AssetManager) value;
        }

        public final void zPJpxWz(InputStream inputStream, byte[] bArr, int i10, int i11) throws IOException {
            int i12 = 0;
            while (i12 < i11) {
                int i13 = inputStream.read(bArr, i10 + i12, i11 - i12);
                if (i13 <= 0) {
                    return;
                } else {
                    i12 += i13;
                }
            }
        }
    }

    public static final O5Z56VT6 aXYSYCVY() {
        return new MY3jR();
    }

    public static final O5Z56VT6 eszJ2B0a(HUx1xD hUx1xD, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(hUx1xD, "<this>");
        sFMiYa.rJCQt16(-1260790148);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1260790148, i10, -1, "org.jetbrains.compose.resources.<get-currentOrPreview> (ResourceReader.android.kt:108)");
        }
        org.jetbrains.compose.resources.MY3jR.eszJ2B0a(sFMiYa, 0);
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) sFMiYa.gA0EO(hUx1xD);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return o5z56vt6;
    }
}
