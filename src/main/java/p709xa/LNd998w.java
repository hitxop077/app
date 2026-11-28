package p709xa;

import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p591tb.Bv3FS;
import p591tb.Gyx10a;
import p591tb.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {
    public static final void eszJ2B0a(Gyx10a gyx10a, Function1 block) throws EOFException {
        Intrinsics.checkNotNullParameter(gyx10a, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        p710xb.LNd998w lNd998w = p710xb.LNd998w.eszJ2B0a;
        MY3jR mY3jRZDWsfFRp = gyx10a.zDWsfFRp();
        if (mY3jRZDWsfFRp.d3penA()) {
            throw new IllegalArgumentException("Buffer is empty");
        }
        Bv3FS bv3FSOZ7qYn = mY3jRZDWsfFRp.oZ7qYn();
        Intrinsics.checkNotNull(bv3FSOZ7qYn);
        byte[] bArrAXYSYCVY = bv3FSOZ7qYn.aXYSYCVY(true);
        int iOsx7Pl0E = bv3FSOZ7qYn.osx7Pl0E();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrAXYSYCVY, iOsx7Pl0E, bv3FSOZ7qYn.zDWsfFRp() - iOsx7Pl0E);
        Intrinsics.checkNotNull(byteBufferWrap);
        block.invoke(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - iOsx7Pl0E;
        if (iPosition != 0) {
            if (iPosition < 0) {
                throw new IllegalStateException("Returned negative read bytes count");
            }
            if (iPosition > bv3FSOZ7qYn.zPJpxWz()) {
                throw new IllegalStateException("Returned too many bytes");
            }
            mY3jRZDWsfFRp.skip(iPosition);
        }
    }
}
