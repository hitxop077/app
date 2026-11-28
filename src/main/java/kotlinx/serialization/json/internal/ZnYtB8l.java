package kotlinx.serialization.json.internal;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class ZnYtB8l {
    public static final Object aXYSYCVY(Db.AAnYcst aAnYcst, String discriminator, JsonObject element, p739yb.MY3jR deserializer) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        Intrinsics.checkNotNullParameter(discriminator, "discriminator");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return new UjGBKKw(aAnYcst, element, discriminator, deserializer.getDescriptor()).mK94T(deserializer);
    }

    public static final Object eszJ2B0a(Db.AAnYcst json, JsonElement element, p739yb.MY3jR deserializer) {
        Bb.N1vNRFSd eY5bX;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if (element instanceof JsonObject) {
            eY5bX = new UjGBKKw(json, (JsonObject) element, null, null, 12, null);
        } else if (element instanceof JsonArray) {
            eY5bX = new UvR31Td(json, (JsonArray) element);
        } else {
            if (!(element instanceof Db.XR9Xco) && !Intrinsics.areEqual(element, JsonNull.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            eY5bX = new EY5bX(json, (JsonPrimitive) element, null, 4, null);
        }
        return eY5bX.mK94T(deserializer);
    }
}
