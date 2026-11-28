package kotlinx.serialization.json.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AfGFIA implements Eb.LNd998w {
    public final boolean aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;

    public AfGFIA(Db.W7Cnq5 configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.eszJ2B0a = configuration.ivfTYNl();
        this.aXYSYCVY = configuration.mTWLV();
        this.eLbhX59K = configuration.osx7Pl0E() != Db.MY3jR.NONE;
    }

    @Override // Eb.LNd998w
    public void aXYSYCVY(KClass baseClass, Function1 defaultSerializerProvider) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultSerializerProvider, "defaultSerializerProvider");
    }

    @Override // Eb.LNd998w
    public void eLbhX59K(KClass baseClass, KClass actualClass, p739yb.AAnYcst actualSerializer) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(actualClass, "actualClass");
        Intrinsics.checkNotNullParameter(actualSerializer, "actualSerializer");
        Ab.XbU7b descriptor = actualSerializer.getDescriptor();
        ivfTYNl(descriptor, actualClass);
        if (this.aXYSYCVY || !this.eLbhX59K) {
            return;
        }
        zDWsfFRp(descriptor, actualClass);
    }

    @Override // Eb.LNd998w
    public void eszJ2B0a(KClass baseClass, Function1 defaultDeserializerProvider) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultDeserializerProvider, "defaultDeserializerProvider");
    }

    public final void ivfTYNl(Ab.XbU7b xbU7b, KClass kClass) {
        Ab.VVpVRy kind = xbU7b.getKind();
        if ((kind instanceof Ab.LNd998w) || Intrinsics.areEqual(kind, Ab.VVpVRy.MY3jR.eszJ2B0a)) {
            throw new IllegalArgumentException("Serializer for " + kClass.getSimpleName() + " can't be registered as a subclass for polymorphic serialization because its kind " + kind + " is not concrete. To work with multiple hierarchies, register it as a base class.");
        }
        if (!this.aXYSYCVY && this.eLbhX59K) {
            if (Intrinsics.areEqual(kind, Ab.SFMiYa.AAnYcst.eszJ2B0a) || Intrinsics.areEqual(kind, Ab.SFMiYa.RFQ3AA8.eszJ2B0a) || (kind instanceof Ab.N1vNRFSd) || (kind instanceof Ab.VVpVRy.AAnYcst)) {
                throw new IllegalArgumentException("Serializer for " + kClass.getSimpleName() + " of kind " + kind + " cannot be serialized polymorphically with class discriminator.");
            }
        }
    }

    public final void zDWsfFRp(Ab.XbU7b xbU7b, KClass kClass) {
        int iIvfTYNl = xbU7b.ivfTYNl();
        for (int i10 = 0; i10 < iIvfTYNl; i10++) {
            String strOsx7Pl0E = xbU7b.osx7Pl0E(i10);
            if (Intrinsics.areEqual(strOsx7Pl0E, this.eszJ2B0a)) {
                throw new IllegalArgumentException("Polymorphic serializer for " + kClass + " has property '" + strOsx7Pl0E + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            }
        }
    }
}
