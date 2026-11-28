package p739yb;

import Ab.Bv3FS;
import Ab.LNd998w;
import Ab.MY3jR;
import Ab.VVpVRy;
import Ab.XbU7b;
import Cb.AAnYcst;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 extends AAnYcst {
    public List aXYSYCVY;
    public final Lazy eLbhX59K;
    public final KClass eszJ2B0a;

    public W7Cnq5(KClass baseClass) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        this.eszJ2B0a = baseClass;
        this.aXYSYCVY = CollectionsKt.emptyList();
        this.eLbhX59K = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: yb.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return W7Cnq5.rjljd6i(this.njNibPNp);
            }
        });
    }

    public static final XbU7b rjljd6i(final W7Cnq5 w7Cnq5) {
        return Ab.AAnYcst.eLbhX59K(Bv3FS.dUI84("kotlinx.serialization.Polymorphic", LNd998w.MY3jR.eszJ2B0a, new XbU7b[0], new Function1() { // from class: yb.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.zPJpxWz(this.njNibPNp, (MY3jR) obj);
            }
        }), w7Cnq5.osx7Pl0E());
    }

    public static final Unit zPJpxWz(W7Cnq5 w7Cnq5, MY3jR buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        MY3jR.aXYSYCVY(buildSerialDescriptor, "type", p768zb.MY3jR.jdF33N(StringCompanionObject.INSTANCE).getDescriptor(), null, false, 12, null);
        MY3jR.aXYSYCVY(buildSerialDescriptor, "value", Bv3FS.oZ7qYn("kotlinx.serialization.Polymorphic<" + w7Cnq5.osx7Pl0E().getSimpleName() + Typography.greater, VVpVRy.MY3jR.eszJ2B0a, new XbU7b[0], null, 8, null), null, false, 12, null);
        buildSerialDescriptor.oZ7qYn(w7Cnq5.aXYSYCVY);
        return Unit.INSTANCE;
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public XbU7b getDescriptor() {
        return (XbU7b) this.eLbhX59K.getValue();
    }

    @Override // Cb.AAnYcst
    public KClass osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + osx7Pl0E() + ')';
    }
}
