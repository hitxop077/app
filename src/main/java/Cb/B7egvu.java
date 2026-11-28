package Cb;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class B7egvu implements p739yb.AAnYcst {
    public List aXYSYCVY;
    public final Lazy eLbhX59K;
    public final Object eszJ2B0a;

    public B7egvu(final String serialName, Object objectInstance) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(objectInstance, "objectInstance");
        this.eszJ2B0a = objectInstance;
        this.aXYSYCVY = CollectionsKt.emptyList();
        this.eLbhX59K = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: Cb.ZnYtB8l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return B7egvu.zDWsfFRp(serialName, this);
            }
        });
    }

    public static final Unit ivfTYNl(B7egvu b7egvu, Ab.MY3jR buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        buildSerialDescriptor.oZ7qYn(b7egvu.aXYSYCVY);
        return Unit.INSTANCE;
    }

    public static final Ab.XbU7b zDWsfFRp(String str, final B7egvu b7egvu) {
        return Ab.Bv3FS.dUI84(str, Ab.SFMiYa.LNd998w.eszJ2B0a, new Ab.XbU7b[0], new Function1() { // from class: Cb.DrXCNOo9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return B7egvu.ivfTYNl(this.njNibPNp, (Ab.MY3jR) obj);
            }
        });
    }

    @Override // p739yb.MY3jR
    public Object deserialize(Bb.N1vNRFSd decoder) {
        int iC1pvtY;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ab.XbU7b descriptor = getDescriptor();
        Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(descriptor);
        if (rfq3aa8ELbhX59K.rjljd6i() || (iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(getDescriptor())) == -1) {
            Unit unit = Unit.INSTANCE;
            rfq3aa8ELbhX59K.aXYSYCVY(descriptor);
            return this.eszJ2B0a;
        }
        throw new p739yb.U080F("Unexpected index " + iC1pvtY);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return (Ab.XbU7b) this.eLbhX59K.getValue();
    }

    @Override // p739yb.VI3TfJlk
    public void serialize(Bb.XbU7b encoder, Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.eLbhX59K(getDescriptor()).aXYSYCVY(getDescriptor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public B7egvu(String serialName, Object objectInstance, Annotation[] classAnnotations) {
        this(serialName, objectInstance);
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(objectInstance, "objectInstance");
        Intrinsics.checkNotNullParameter(classAnnotations, "classAnnotations");
        this.aXYSYCVY = ArraysKt.asList(classAnnotations);
    }
}
