package p090cr;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import kotlin.jvm.internal.Intrinsics;
import p119dr.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class EY5bX {
    public static final FsJiNjAN aXYSYCVY(OutputStream outputStream) {
        Intrinsics.checkNotNullParameter(outputStream, "<this>");
        return new I1KGSb0S(outputStream, new ECK8f());
    }

    public static final Kuh1mAB7 dUI84(Socket socket) throws IOException {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        VVpVRy vVpVRy = new VVpVRy(socket);
        InputStream inputStream = socket.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        return vVpVRy.mK94T(new AXWzg4r(inputStream, vVpVRy));
    }

    public static final FsJiNjAN eLbhX59K(Socket socket) throws IOException {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        VVpVRy vVpVRy = new VVpVRy(socket);
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
        return vVpVRy.eImdmIyv(new I1KGSb0S(outputStream, vVpVRy));
    }

    public static final FsJiNjAN eszJ2B0a(File file, boolean z10) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return ZKBAd.osx7Pl0E(new FileOutputStream(file, z10));
    }

    public static final Kuh1mAB7 ivfTYNl(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return new AXWzg4r(new FileInputStream(file), ECK8f.osx7Pl0E);
    }

    public static final Kuh1mAB7 osx7Pl0E(InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        return new AXWzg4r(inputStream, new ECK8f());
    }

    public static /* synthetic */ FsJiNjAN zDWsfFRp(File file, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return ZKBAd.ivfTYNl(file, z10);
    }
}
