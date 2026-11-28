package Lq;

import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class XR9Xco implements HicDZW {
    public final JmXmcSi eszJ2B0a;

    public XR9Xco(JmXmcSi routePlanner) {
        Intrinsics.checkNotNullParameter(routePlanner, "routePlanner");
        this.eszJ2B0a = routePlanner;
    }

    @Override // Lq.HicDZW
    public JmXmcSi aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // Lq.HicDZW
    public U080F eszJ2B0a() throws Throwable {
        IOException iOException = null;
        while (!aXYSYCVY().isCanceled()) {
            try {
                JmXmcSi.AAnYcst aAnYcstOsx7Pl0E = aXYSYCVY().osx7Pl0E();
                if (!aAnYcstOsx7Pl0E.eszJ2B0a()) {
                    JmXmcSi.MY3jR mY3jRDUI84 = aAnYcstOsx7Pl0E.dUI84();
                    if (mY3jRDUI84.osx7Pl0E()) {
                        mY3jRDUI84 = aAnYcstOsx7Pl0E.ivfTYNl();
                    }
                    JmXmcSi.AAnYcst aAnYcstEszJ2B0a = mY3jRDUI84.eszJ2B0a();
                    Throwable thAXYSYCVY = mY3jRDUI84.aXYSYCVY();
                    if (thAXYSYCVY != null) {
                        throw thAXYSYCVY;
                    }
                    if (aAnYcstEszJ2B0a != null) {
                        aXYSYCVY().aXYSYCVY().addFirst(aAnYcstEszJ2B0a);
                    }
                }
                return aAnYcstOsx7Pl0E.aXYSYCVY();
            } catch (IOException e10) {
                if (iOException == null) {
                    iOException = e10;
                } else {
                    ExceptionsKt.addSuppressed(iOException, e10);
                }
                if (!JmXmcSi.ivfTYNl(aXYSYCVY(), null, 1, null)) {
                    throw iOException;
                }
            }
        }
        throw new IOException("Canceled");
    }
}
