package Cb;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class IvVqPzQ implements Bb.XbU7b, Bb.LNd998w {
    public final ArrayList eszJ2B0a = new ArrayList();

    private final boolean ceTXybVl(Ab.XbU7b xbU7b, int i10) {
        wZvYQ(jNLC3lHE(xbU7b, i10));
        return true;
    }

    public abstract void aNB31q(Object obj, float f10);

    @Override // Bb.LNd998w
    public final void aXYSYCVY(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!this.eszJ2B0a.isEmpty()) {
            kOOHmYh();
        }
        yiLiUsMh(descriptor);
    }

    @Override // Bb.LNd998w
    public final void bsO5Vo(Ab.XbU7b descriptor, int i10, char c10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        myMyVU(jNLC3lHE(descriptor, i10), c10);
    }

    public final Object bzHsCEa() {
        return CollectionsKt.lastOrNull((List) this.eszJ2B0a);
    }

    @Override // Bb.LNd998w
    public final void c1pvtY(Ab.XbU7b descriptor, int i10, String value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(value, "value");
        hOK23P5(jNLC3lHE(descriptor, i10), value);
    }

    public abstract void d3penA(Object obj, boolean z10);

    @Override // Bb.XbU7b
    public final void eImdmIyv(long j10) {
        m7KrVcu(kOOHmYh(), j10);
    }

    @Override // Bb.LNd998w
    public final void eTQUrp(Ab.XbU7b descriptor, int i10, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        sVizei(jNLC3lHE(descriptor, i10), i11);
    }

    public abstract void f4bPf(Object obj, byte b10);

    public Bb.XbU7b fIz14cTt(Object obj, Ab.XbU7b inlineDescriptor) {
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        wZvYQ(obj);
        return this;
    }

    @Override // Bb.XbU7b
    public final void gA0EO(char c10) {
        myMyVU(kOOHmYh(), c10);
    }

    public final Object gOqrBax() {
        return CollectionsKt.last((List) this.eszJ2B0a);
    }

    public abstract void hOK23P5(Object obj, String str);

    @Override // Bb.XbU7b
    public final void ivfTYNl(Ab.XbU7b enumDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        ydGaB1bU(kOOHmYh(), enumDescriptor, i10);
    }

    @Override // Bb.XbU7b
    public final void jAM6dcNA(double d10) {
        sgXstV(kOOHmYh(), d10);
    }

    public abstract Object jNLC3lHE(Ab.XbU7b xbU7b, int i10);

    @Override // Bb.LNd998w
    public final void jdF33N(Ab.XbU7b descriptor, int i10, long j10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        m7KrVcu(jNLC3lHE(descriptor, i10), j10);
    }

    public final Object kOOHmYh() {
        if (this.eszJ2B0a.isEmpty()) {
            throw new p739yb.U080F("No tag in stack for requested element");
        }
        ArrayList arrayList = this.eszJ2B0a;
        return arrayList.remove(CollectionsKt.getLastIndex(arrayList));
    }

    public abstract void m7KrVcu(Object obj, long j10);

    @Override // Bb.XbU7b
    public final void mTWLV(int i10) {
        sVizei(kOOHmYh(), i10);
    }

    public abstract void myMyVU(Object obj, char c10);

    @Override // Bb.LNd998w
    public final Bb.XbU7b n84TFkA9(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return fIz14cTt(jNLC3lHE(descriptor, i10), descriptor.zDWsfFRp(i10));
    }

    @Override // Bb.LNd998w
    public final void nyeBEo(Ab.XbU7b descriptor, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        d3penA(jNLC3lHE(descriptor, i10), z10);
    }

    @Override // Bb.XbU7b
    public final void oZ7qYn(short s10) {
        rrOpSI(kOOHmYh(), s10);
    }

    @Override // Bb.XbU7b
    public final void osx7Pl0E(byte b10) {
        f4bPf(kOOHmYh(), b10);
    }

    @Override // Bb.LNd998w
    public final void oyaOvpOs(Ab.XbU7b descriptor, int i10, short s10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        rrOpSI(jNLC3lHE(descriptor, i10), s10);
    }

    @Override // Bb.XbU7b
    public final void qLLw0g(float f10) {
        aNB31q(kOOHmYh(), f10);
    }

    @Override // Bb.XbU7b
    public final void rJCQt16(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        hOK23P5(kOOHmYh(), value);
    }

    @Override // Bb.XbU7b
    public final void rjljd6i(boolean z10) {
        d3penA(kOOHmYh(), z10);
    }

    public abstract void rrOpSI(Object obj, short s10);

    @Override // Bb.XbU7b
    public Bb.XbU7b sMxPLer(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return fIz14cTt(kOOHmYh(), descriptor);
    }

    public abstract void sVizei(Object obj, int i10);

    public abstract void sgXstV(Object obj, double d10);

    @Override // Bb.LNd998w
    public void uTIfLNK0(Ab.XbU7b descriptor, int i10, p739yb.VI3TfJlk serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (ceTXybVl(descriptor, i10)) {
            dUI84(serializer, obj);
        }
    }

    @Override // Bb.LNd998w
    public final void uYRSwDm(Ab.XbU7b descriptor, int i10, double d10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        sgXstV(jNLC3lHE(descriptor, i10), d10);
    }

    public final void wZvYQ(Object obj) {
        this.eszJ2B0a.add(obj);
    }

    @Override // Bb.LNd998w
    public void wtGiK9b(Ab.XbU7b descriptor, int i10, p739yb.VI3TfJlk serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (ceTXybVl(descriptor, i10)) {
            q1ORKN(serializer, obj);
        }
    }

    public abstract void ydGaB1bU(Object obj, Ab.XbU7b xbU7b, int i10);

    public abstract void yiLiUsMh(Ab.XbU7b xbU7b);

    @Override // Bb.LNd998w
    public final void z3luKc(Ab.XbU7b descriptor, int i10, byte b10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        f4bPf(jNLC3lHE(descriptor, i10), b10);
    }

    @Override // Bb.LNd998w
    public final void zPJpxWz(Ab.XbU7b descriptor, int i10, float f10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        aNB31q(jNLC3lHE(descriptor, i10), f10);
    }
}
