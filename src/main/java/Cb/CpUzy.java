package Cb;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class CpUzy implements Bb.N1vNRFSd, Bb.RFQ3AA8 {
    public final ArrayList aXYSYCVY = new ArrayList();
    public boolean eLbhX59K;

    public static final Object myMyVU(CpUzy cpUzy, p739yb.MY3jR mY3jR, Object obj) {
        return (mY3jR.getDescriptor().aXYSYCVY() || cpUzy.egsKh()) ? cpUzy.ydGaB1bU(mY3jR, obj) : cpUzy.osx7Pl0E();
    }

    public static final Object sgXstV(CpUzy cpUzy, p739yb.MY3jR mY3jR, Object obj) {
        return cpUzy.ydGaB1bU(mY3jR, obj);
    }

    public abstract boolean aNB31q(Object obj);

    public abstract Object akPTh9t(Ab.XbU7b xbU7b, int i10);

    public abstract long bzHsCEa(Object obj);

    @Override // Bb.N1vNRFSd
    public final byte ceTXybVl() {
        return fIz14cTt(htsFy());
    }

    @Override // Bb.RFQ3AA8
    public final String dUI84(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return kOOHmYh(akPTh9t(descriptor, i10));
    }

    public final void dhljW(Object obj) {
        this.aXYSYCVY.add(obj);
    }

    @Override // Bb.RFQ3AA8
    public final double eTQUrp(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return m7KrVcu(akPTh9t(descriptor, i10));
    }

    public abstract byte fIz14cTt(Object obj);

    @Override // Bb.RFQ3AA8
    public final Object fk0tr(Ab.XbU7b descriptor, int i10, final p739yb.MY3jR deserializer, final Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return pXVfQS(akPTh9t(descriptor, i10), new Function0() { // from class: Cb.ANa7XE
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CpUzy.myMyVU(this.njNibPNp, deserializer, obj);
            }
        });
    }

    @Override // Bb.N1vNRFSd
    public Bb.N1vNRFSd gA0EO(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return yiLiUsMh(htsFy(), descriptor);
    }

    public abstract int gOqrBax(Object obj);

    public abstract float hOK23P5(Object obj);

    public final Object htsFy() {
        ArrayList arrayList = this.aXYSYCVY;
        Object objRemove = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        this.eLbhX59K = true;
        return objRemove;
    }

    @Override // Bb.RFQ3AA8
    public final int ivfTYNl(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return gOqrBax(akPTh9t(descriptor, i10));
    }

    @Override // Bb.N1vNRFSd
    public final String jAM6dcNA() {
        return kOOHmYh(htsFy());
    }

    public abstract short jNLC3lHE(Object obj);

    @Override // Bb.RFQ3AA8
    public final boolean jdF33N(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return aNB31q(akPTh9t(descriptor, i10));
    }

    public abstract String kOOHmYh(Object obj);

    public abstract double m7KrVcu(Object obj);

    @Override // Bb.RFQ3AA8
    public final Bb.N1vNRFSd mTWLV(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return yiLiUsMh(akPTh9t(descriptor, i10), descriptor.zDWsfFRp(i10));
    }

    @Override // Bb.N1vNRFSd
    public final float nyeBEo() {
        return hOK23P5(htsFy());
    }

    @Override // Bb.N1vNRFSd
    public final long oZ7qYn() {
        return bzHsCEa(htsFy());
    }

    public final ArrayList oqgjooY() {
        return this.aXYSYCVY;
    }

    @Override // Bb.N1vNRFSd
    public final Void osx7Pl0E() {
        return null;
    }

    @Override // Bb.RFQ3AA8
    public final Object oyaOvpOs(Ab.XbU7b descriptor, int i10, final p739yb.MY3jR deserializer, final Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return pXVfQS(akPTh9t(descriptor, i10), new Function0() { // from class: Cb.LzHtV
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CpUzy.sgXstV(this.njNibPNp, deserializer, obj);
            }
        });
    }

    public final Object pXVfQS(Object obj, Function0 function0) {
        dhljW(obj);
        Object objInvoke = function0.invoke();
        if (!this.eLbhX59K) {
            htsFy();
        }
        this.eLbhX59K = false;
        return objInvoke;
    }

    @Override // Bb.N1vNRFSd
    public final double q1ORKN() {
        return m7KrVcu(htsFy());
    }

    @Override // Bb.RFQ3AA8
    public final short qLLw0g(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return jNLC3lHE(akPTh9t(descriptor, i10));
    }

    @Override // Bb.RFQ3AA8
    public final byte rJCQt16(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return fIz14cTt(akPTh9t(descriptor, i10));
    }

    public abstract int rrOpSI(Object obj, Ab.XbU7b xbU7b);

    @Override // Bb.RFQ3AA8
    public final long rtsRj(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return bzHsCEa(akPTh9t(descriptor, i10));
    }

    @Override // Bb.N1vNRFSd
    public final int sMxPLer() {
        return gOqrBax(htsFy());
    }

    public abstract char sVizei(Object obj);

    @Override // Bb.RFQ3AA8
    public final float uTIfLNK0(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return hOK23P5(akPTh9t(descriptor, i10));
    }

    @Override // Bb.N1vNRFSd
    public final char uYRSwDm() {
        return sVizei(htsFy());
    }

    public final Object wZvYQ() {
        return CollectionsKt.lastOrNull((List) this.aXYSYCVY);
    }

    @Override // Bb.N1vNRFSd
    public final boolean wtGiK9b() {
        return aNB31q(htsFy());
    }

    public Object ydGaB1bU(p739yb.MY3jR deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return mK94T(deserializer);
    }

    public Bb.N1vNRFSd yiLiUsMh(Object obj, Ab.XbU7b inlineDescriptor) {
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        dhljW(obj);
        return this;
    }

    @Override // Bb.RFQ3AA8
    public final char yxejkub(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return sVizei(akPTh9t(descriptor, i10));
    }

    @Override // Bb.N1vNRFSd
    public final int z3luKc(Ab.XbU7b enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return rrOpSI(htsFy(), enumDescriptor);
    }

    @Override // Bb.N1vNRFSd
    public final short zPJpxWz() {
        return jNLC3lHE(htsFy());
    }
}
