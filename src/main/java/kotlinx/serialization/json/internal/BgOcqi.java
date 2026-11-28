package kotlinx.serialization.json.internal;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class BgOcqi {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Db.MY3jR.values().length];
            try {
                iArr[Db.MY3jR.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Db.MY3jR.POLYMORPHIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Db.MY3jR.ALL_JSON_OBJECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final void aXYSYCVY(Ab.VVpVRy kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (kind instanceof Ab.VVpVRy.AAnYcst) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof Ab.N1vNRFSd) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof Ab.LNd998w) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    public static final String eLbhX59K(Ab.XbU7b xbU7b, Db.AAnYcst json) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        for (Annotation annotation : xbU7b.getAnnotations()) {
            if (annotation instanceof Db.XbU7b) {
                return ((Db.XbU7b) annotation).discriminator();
            }
        }
        return json.osx7Pl0E().ivfTYNl();
    }

    public static final void ivfTYNl(p739yb.VI3TfJlk vI3TfJlk, p739yb.VI3TfJlk vI3TfJlk2, String str) {
        if ((vI3TfJlk instanceof p739yb.Bv3FS) && Cb.I1KGSb0S.eszJ2B0a(vI3TfJlk2.getDescriptor()).contains(str)) {
            String strOZ7qYn = ((p739yb.Bv3FS) vI3TfJlk).getDescriptor().oZ7qYn();
            throw new IllegalStateException(("Sealed class '" + vI3TfJlk2.getDescriptor().oZ7qYn() + "' cannot be serialized as base class '" + strOZ7qYn + "' because it has property name that conflicts with JSON class discriminator '" + str + "'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism").toString());
        }
    }

    public static final Void zDWsfFRp(String str, JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        throw new IMpOqqn("Class with serial name " + str + " cannot be serialized polymorphically because it is represented as " + Reflection.getOrCreateKotlinClass(element.getClass()).getSimpleName() + ". Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it.");
    }
}
