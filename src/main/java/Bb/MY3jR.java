package Bb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import p739yb.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR implements N1vNRFSd, RFQ3AA8 {
    @Override // Bb.RFQ3AA8
    public void aXYSYCVY(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // Bb.N1vNRFSd
    public abstract byte ceTXybVl();

    public Object d3penA(p739yb.MY3jR deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return mK94T(deserializer);
    }

    @Override // Bb.RFQ3AA8
    public final String dUI84(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return jAM6dcNA();
    }

    @Override // Bb.N1vNRFSd
    public RFQ3AA8 eLbhX59K(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // Bb.RFQ3AA8
    public final double eTQUrp(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return q1ORKN();
    }

    @Override // Bb.N1vNRFSd
    public boolean egsKh() {
        return true;
    }

    public Object f4bPf() {
        throw new U080F(Reflection.getOrCreateKotlinClass(getClass()) + " can't retrieve untyped values");
    }

    @Override // Bb.RFQ3AA8
    public final Object fk0tr(Ab.XbU7b descriptor, int i10, p739yb.MY3jR deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (deserializer.getDescriptor().aXYSYCVY() || egsKh()) ? d3penA(deserializer, obj) : osx7Pl0E();
    }

    @Override // Bb.N1vNRFSd
    public N1vNRFSd gA0EO(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // Bb.RFQ3AA8
    public final int ivfTYNl(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return sMxPLer();
    }

    @Override // Bb.N1vNRFSd
    public String jAM6dcNA() {
        Object objF4bPf = f4bPf();
        Intrinsics.checkNotNull(objF4bPf, "null cannot be cast to non-null type kotlin.String");
        return (String) objF4bPf;
    }

    @Override // Bb.RFQ3AA8
    public final boolean jdF33N(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return wtGiK9b();
    }

    @Override // Bb.RFQ3AA8
    public N1vNRFSd mTWLV(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return gA0EO(descriptor.zDWsfFRp(i10));
    }

    @Override // Bb.N1vNRFSd
    public float nyeBEo() {
        Object objF4bPf = f4bPf();
        Intrinsics.checkNotNull(objF4bPf, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objF4bPf).floatValue();
    }

    @Override // Bb.N1vNRFSd
    public abstract long oZ7qYn();

    @Override // Bb.N1vNRFSd
    public Void osx7Pl0E() {
        return null;
    }

    @Override // Bb.RFQ3AA8
    public Object oyaOvpOs(Ab.XbU7b descriptor, int i10, p739yb.MY3jR deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return d3penA(deserializer, obj);
    }

    @Override // Bb.N1vNRFSd
    public double q1ORKN() {
        Object objF4bPf = f4bPf();
        Intrinsics.checkNotNull(objF4bPf, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objF4bPf).doubleValue();
    }

    @Override // Bb.RFQ3AA8
    public final short qLLw0g(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return zPJpxWz();
    }

    @Override // Bb.RFQ3AA8
    public final byte rJCQt16(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return ceTXybVl();
    }

    @Override // Bb.RFQ3AA8
    public final long rtsRj(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return oZ7qYn();
    }

    @Override // Bb.N1vNRFSd
    public abstract int sMxPLer();

    @Override // Bb.RFQ3AA8
    public final float uTIfLNK0(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return nyeBEo();
    }

    @Override // Bb.N1vNRFSd
    public char uYRSwDm() {
        Object objF4bPf = f4bPf();
        Intrinsics.checkNotNull(objF4bPf, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objF4bPf).charValue();
    }

    @Override // Bb.N1vNRFSd
    public boolean wtGiK9b() {
        Object objF4bPf = f4bPf();
        Intrinsics.checkNotNull(objF4bPf, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objF4bPf).booleanValue();
    }

    @Override // Bb.RFQ3AA8
    public final char yxejkub(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return uYRSwDm();
    }

    @Override // Bb.N1vNRFSd
    public int z3luKc(Ab.XbU7b enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        Object objF4bPf = f4bPf();
        Intrinsics.checkNotNull(objF4bPf, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objF4bPf).intValue();
    }

    @Override // Bb.N1vNRFSd
    public abstract short zPJpxWz();
}
