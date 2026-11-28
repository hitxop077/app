package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.UStringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class H8UuVVi extends Bb.MY3jR {
    public final MY3jR aXYSYCVY;
    public final Eb.AAnYcst eLbhX59K;

    public H8UuVVi(MY3jR lexer, Db.AAnYcst json) {
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.aXYSYCVY = lexer;
        this.eLbhX59K = json.eszJ2B0a();
    }

    @Override // Bb.RFQ3AA8
    public int c1pvtY(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public byte ceTXybVl() {
        MY3jR mY3jR = this.aXYSYCVY;
        String strRtsRj = mY3jR.rtsRj();
        try {
            return UStringsKt.toUByte(strRtsRj);
        } catch (IllegalArgumentException unused) {
            MY3jR.mK94T(mY3jR, "Failed to parse type 'UByte' for input '" + strRtsRj + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // Bb.RFQ3AA8
    public Eb.AAnYcst eszJ2B0a() {
        return this.eLbhX59K;
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public long oZ7qYn() {
        MY3jR mY3jR = this.aXYSYCVY;
        String strRtsRj = mY3jR.rtsRj();
        try {
            return UStringsKt.toULong(strRtsRj);
        } catch (IllegalArgumentException unused) {
            MY3jR.mK94T(mY3jR, "Failed to parse type 'ULong' for input '" + strRtsRj + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public int sMxPLer() {
        MY3jR mY3jR = this.aXYSYCVY;
        String strRtsRj = mY3jR.rtsRj();
        try {
            return UStringsKt.toUInt(strRtsRj);
        } catch (IllegalArgumentException unused) {
            MY3jR.mK94T(mY3jR, "Failed to parse type 'UInt' for input '" + strRtsRj + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // Bb.MY3jR, Bb.N1vNRFSd
    public short zPJpxWz() {
        MY3jR mY3jR = this.aXYSYCVY;
        String strRtsRj = mY3jR.rtsRj();
        try {
            return UStringsKt.toUShort(strRtsRj);
        } catch (IllegalArgumentException unused) {
            MY3jR.mK94T(mY3jR, "Failed to parse type 'UShort' for input '" + strRtsRj + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
}
