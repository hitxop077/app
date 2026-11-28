package Bb;

import kotlin.jvm.internal.Intrinsics;
import p739yb.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface XbU7b {
    default void dUI84(VI3TfJlk serializer, Object obj) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (serializer.getDescriptor().aXYSYCVY()) {
            q1ORKN(serializer, obj);
        } else if (obj == null) {
            mK94T();
        } else {
            fk0tr();
            q1ORKN(serializer, obj);
        }
    }

    void eImdmIyv(long j10);

    LNd998w eLbhX59K(Ab.XbU7b xbU7b);

    default LNd998w egsKh(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return eLbhX59K(descriptor);
    }

    Eb.AAnYcst eszJ2B0a();

    void gA0EO(char c10);

    void ivfTYNl(Ab.XbU7b xbU7b, int i10);

    void jAM6dcNA(double d10);

    void mK94T();

    void mTWLV(int i10);

    void oZ7qYn(short s10);

    void osx7Pl0E(byte b10);

    default void q1ORKN(VI3TfJlk serializer, Object obj) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        serializer.serialize(this, obj);
    }

    void qLLw0g(float f10);

    void rJCQt16(String str);

    void rjljd6i(boolean z10);

    XbU7b sMxPLer(Ab.XbU7b xbU7b);

    default void fk0tr() {
    }
}
