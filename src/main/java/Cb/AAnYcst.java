package Cb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst implements p739yb.AAnYcst {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.String] */
    @Override // p739yb.MY3jR
    public final Object deserialize(Bb.N1vNRFSd decoder) {
        Object objELbhX59K;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ab.XbU7b descriptor = getDescriptor();
        Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(descriptor);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (rfq3aa8ELbhX59K.rjljd6i()) {
            objELbhX59K = eLbhX59K(rfq3aa8ELbhX59K);
        } else {
            Object objEImdmIyv = null;
            while (true) {
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(getDescriptor());
                if (iC1pvtY == -1) {
                    if (objEImdmIyv != null) {
                        Intrinsics.checkNotNull(objEImdmIyv, "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer");
                        objELbhX59K = objEImdmIyv;
                        break;
                    }
                    throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) objectRef.element)).toString());
                }
                if (iC1pvtY == 0) {
                    objectRef.element = rfq3aa8ELbhX59K.dUI84(getDescriptor(), iC1pvtY);
                } else {
                    if (iC1pvtY != 1) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Invalid index in polymorphic deserialization of ");
                        String str = (String) objectRef.element;
                        if (str == null) {
                            str = "unknown class";
                        }
                        sb2.append(str);
                        sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                        sb2.append(iC1pvtY);
                        throw new p739yb.U080F(sb2.toString());
                    }
                    T t10 = objectRef.element;
                    if (t10 == 0) {
                        throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                    }
                    objectRef.element = t10;
                    objEImdmIyv = Bb.RFQ3AA8.eImdmIyv(rfq3aa8ELbhX59K, getDescriptor(), iC1pvtY, p739yb.GU39Hcg.eszJ2B0a(this, rfq3aa8ELbhX59K, (String) t10), null, 8, null);
                }
            }
        }
        rfq3aa8ELbhX59K.aXYSYCVY(descriptor);
        return objELbhX59K;
    }

    public final Object eLbhX59K(Bb.RFQ3AA8 rfq3aa8) {
        return Bb.RFQ3AA8.eImdmIyv(rfq3aa8, getDescriptor(), 1, p739yb.GU39Hcg.eszJ2B0a(this, rfq3aa8, rfq3aa8.dUI84(getDescriptor(), 0)), null, 8, null);
    }

    public p739yb.VI3TfJlk ivfTYNl(Bb.XbU7b encoder, Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        return encoder.eszJ2B0a().ivfTYNl(osx7Pl0E(), value);
    }

    public abstract KClass osx7Pl0E();

    @Override // p739yb.VI3TfJlk
    public final void serialize(Bb.XbU7b encoder, Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        p739yb.VI3TfJlk vI3TfJlkAXYSYCVY = p739yb.GU39Hcg.aXYSYCVY(this, encoder, value);
        Ab.XbU7b descriptor = getDescriptor();
        Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(descriptor);
        lNd998wELbhX59K.c1pvtY(getDescriptor(), 0, vI3TfJlkAXYSYCVY.getDescriptor().oZ7qYn());
        Ab.XbU7b descriptor2 = getDescriptor();
        Intrinsics.checkNotNull(vI3TfJlkAXYSYCVY, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        lNd998wELbhX59K.wtGiK9b(descriptor2, 1, vI3TfJlkAXYSYCVY, value);
        lNd998wELbhX59K.aXYSYCVY(descriptor);
    }

    public p739yb.MY3jR zDWsfFRp(Bb.RFQ3AA8 decoder, String str) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return decoder.eszJ2B0a().zDWsfFRp(osx7Pl0E(), str);
    }
}
