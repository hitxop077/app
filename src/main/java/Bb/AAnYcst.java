package Bb;

import Cb.ZTkvew3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import p184g0.JD.AKXHYEfN;
import p739yb.U080F;
import p739yb.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst implements XbU7b, LNd998w {
    @Override // Bb.LNd998w
    public void aXYSYCVY(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // Bb.LNd998w
    public final void bsO5Vo(Ab.XbU7b descriptor, int i10, char c10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (ceTXybVl(descriptor, i10)) {
            gA0EO(c10);
        }
    }

    @Override // Bb.LNd998w
    public final void c1pvtY(Ab.XbU7b descriptor, int i10, String value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(value, "value");
        if (ceTXybVl(descriptor, i10)) {
            rJCQt16(value);
        }
    }

    public boolean ceTXybVl(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return true;
    }

    @Override // Bb.XbU7b
    public void eImdmIyv(long j10) {
        d3penA(Long.valueOf(j10));
    }

    @Override // Bb.XbU7b
    public LNd998w eLbhX59K(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // Bb.LNd998w
    public final void eTQUrp(Ab.XbU7b descriptor, int i10, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (ceTXybVl(descriptor, i10)) {
            mTWLV(i11);
        }
    }

    @Override // Bb.XbU7b
    public void gA0EO(char c10) {
        d3penA(Character.valueOf(c10));
    }

    @Override // Bb.XbU7b
    public void ivfTYNl(Ab.XbU7b enumDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        d3penA(Integer.valueOf(i10));
    }

    @Override // Bb.XbU7b
    public void jAM6dcNA(double d10) {
        d3penA(Double.valueOf(d10));
    }

    @Override // Bb.LNd998w
    public final void jdF33N(Ab.XbU7b descriptor, int i10, long j10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (ceTXybVl(descriptor, i10)) {
            eImdmIyv(j10);
        }
    }

    @Override // Bb.XbU7b
    public void mK94T() {
        throw new U080F("'null' is not supported by default");
    }

    @Override // Bb.XbU7b
    public void mTWLV(int i10) {
        d3penA(Integer.valueOf(i10));
    }

    @Override // Bb.LNd998w
    public final XbU7b n84TFkA9(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return ceTXybVl(descriptor, i10) ? sMxPLer(descriptor.zDWsfFRp(i10)) : ZTkvew3.eszJ2B0a;
    }

    @Override // Bb.LNd998w
    public final void nyeBEo(Ab.XbU7b descriptor, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (ceTXybVl(descriptor, i10)) {
            rjljd6i(z10);
        }
    }

    @Override // Bb.XbU7b
    public void oZ7qYn(short s10) {
        d3penA(Short.valueOf(s10));
    }

    @Override // Bb.XbU7b
    public void osx7Pl0E(byte b10) {
        d3penA(Byte.valueOf(b10));
    }

    @Override // Bb.LNd998w
    public final void oyaOvpOs(Ab.XbU7b descriptor, int i10, short s10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (ceTXybVl(descriptor, i10)) {
            oZ7qYn(s10);
        }
    }

    @Override // Bb.XbU7b
    public void qLLw0g(float f10) {
        d3penA(Float.valueOf(f10));
    }

    @Override // Bb.XbU7b
    public void rJCQt16(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        d3penA(value);
    }

    @Override // Bb.XbU7b
    public void rjljd6i(boolean z10) {
        d3penA(Boolean.valueOf(z10));
    }

    @Override // Bb.XbU7b
    public XbU7b sMxPLer(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // Bb.LNd998w
    public void uTIfLNK0(Ab.XbU7b descriptor, int i10, VI3TfJlk serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (ceTXybVl(descriptor, i10)) {
            dUI84(serializer, obj);
        }
    }

    @Override // Bb.LNd998w
    public final void uYRSwDm(Ab.XbU7b descriptor, int i10, double d10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (ceTXybVl(descriptor, i10)) {
            jAM6dcNA(d10);
        }
    }

    @Override // Bb.LNd998w
    public void wtGiK9b(Ab.XbU7b descriptor, int i10, VI3TfJlk serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (ceTXybVl(descriptor, i10)) {
            q1ORKN(serializer, obj);
        }
    }

    @Override // Bb.LNd998w
    public final void z3luKc(Ab.XbU7b descriptor, int i10, byte b10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (ceTXybVl(descriptor, i10)) {
            osx7Pl0E(b10);
        }
    }

    @Override // Bb.LNd998w
    public final void zPJpxWz(Ab.XbU7b descriptor, int i10, float f10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (ceTXybVl(descriptor, i10)) {
            qLLw0g(f10);
        }
    }

    public void d3penA(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new U080F("Non-serializable " + Reflection.getOrCreateKotlinClass(value.getClass()) + AKXHYEfN.WShIsYouEj + Reflection.getOrCreateKotlinClass(getClass()) + " encoder");
    }
}
