package coil3.network.ktor3.internal;

import coil3.network.Gyx10a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import p090cr.Bv3FS;
import p090cr.UjGBKKw;
import p090cr.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements Gyx10a {
    public final p269io.ktor.utils.io.LNd998w njNibPNp;

    public /* synthetic */ RFQ3AA8(p269io.ktor.utils.io.LNd998w lNd998w) {
        this.njNibPNp = lNd998w;
    }

    public static boolean dUI84(p269io.ktor.utils.io.LNd998w lNd998w, Object obj) {
        return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(lNd998w, ((RFQ3AA8) obj).zPJpxWz());
    }

    public static final /* synthetic */ RFQ3AA8 eszJ2B0a(p269io.ktor.utils.io.LNd998w lNd998w) {
        return new RFQ3AA8(lNd998w);
    }

    public static void ivfTYNl(p269io.ktor.utils.io.LNd998w lNd998w) {
        p269io.ktor.utils.io.N1vNRFSd.eszJ2B0a(lNd998w);
    }

    public static int oZ7qYn(p269io.ktor.utils.io.LNd998w lNd998w) {
        return lNd998w.hashCode();
    }

    public static Object q1ORKN(p269io.ktor.utils.io.LNd998w lNd998w, Bv3FS bv3FS, UjGBKKw ujGBKKw, Continuation continuation) {
        Object objAXYSYCVY = N1vNRFSd.aXYSYCVY(lNd998w, bv3FS, ujGBKKw, continuation);
        return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
    }

    public static Object qLLw0g(p269io.ktor.utils.io.LNd998w lNd998w, XbU7b xbU7b, Continuation continuation) {
        Object objEszJ2B0a = N1vNRFSd.eszJ2B0a(lNd998w, xbU7b, continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    public static String rjljd6i(p269io.ktor.utils.io.LNd998w lNd998w) {
        return "KtorNetworkResponseBody(channel=" + lNd998w + ')';
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        ivfTYNl(this.njNibPNp);
    }

    public boolean equals(Object obj) {
        return dUI84(this.njNibPNp, obj);
    }

    public int hashCode() {
        return oZ7qYn(this.njNibPNp);
    }

    @Override // coil3.network.Gyx10a
    public Object ksKCnVS(Bv3FS bv3FS, UjGBKKw ujGBKKw, Continuation continuation) {
        return q1ORKN(this.njNibPNp, bv3FS, ujGBKKw, continuation);
    }

    @Override // coil3.network.Gyx10a
    public Object pOWyalWZ(XbU7b xbU7b, Continuation continuation) {
        return qLLw0g(this.njNibPNp, xbU7b, continuation);
    }

    public String toString() {
        return rjljd6i(this.njNibPNp);
    }

    public final /* synthetic */ p269io.ktor.utils.io.LNd998w zPJpxWz() {
        return this.njNibPNp;
    }

    public static p269io.ktor.utils.io.LNd998w osx7Pl0E(p269io.ktor.utils.io.LNd998w lNd998w) {
        return lNd998w;
    }
}
