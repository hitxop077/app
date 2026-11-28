package kotlinx.serialization.json.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Qq2TyU2J extends N1vNRFSd {
    public JsonElement dUI84;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Qq2TyU2J(Db.AAnYcst json, Function1 nodeConsumer) {
        super(json, nodeConsumer, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        wZvYQ("primitive");
    }

    @Override // kotlinx.serialization.json.internal.N1vNRFSd
    public void pIeOLUO0(String key, JsonElement element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        if (key != "primitive") {
            throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag");
        }
        if (this.dUI84 != null) {
            throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
        }
        this.dUI84 = element;
        ax4dV().invoke(element);
    }

    @Override // kotlinx.serialization.json.internal.N1vNRFSd
    public JsonElement zgyCN88q() {
        JsonElement jsonElement = this.dUI84;
        if (jsonElement != null) {
            return jsonElement;
        }
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
    }
}
