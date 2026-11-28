package kotlinx.serialization.json.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class QChIE25g extends N1vNRFSd {
    public final Map dUI84;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QChIE25g(Db.AAnYcst json, Function1 nodeConsumer) {
        super(json, nodeConsumer, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        this.dUI84 = new LinkedHashMap();
    }

    public final Map cNOKsX() {
        return this.dUI84;
    }

    @Override // kotlinx.serialization.json.internal.N1vNRFSd
    public void pIeOLUO0(String key, JsonElement element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        this.dUI84.put(key, element);
    }

    @Override // Cb.IvVqPzQ, Bb.LNd998w
    public void uTIfLNK0(Ab.XbU7b descriptor, int i10, p739yb.VI3TfJlk serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (obj != null || this.zDWsfFRp.zPJpxWz()) {
            super.uTIfLNK0(descriptor, i10, serializer, obj);
        }
    }

    @Override // kotlinx.serialization.json.internal.N1vNRFSd
    public JsonElement zgyCN88q() {
        return new JsonObject(this.dUI84);
    }
}
