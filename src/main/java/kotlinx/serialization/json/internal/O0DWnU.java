package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O0DWnU extends N1vNRFSd {
    public final ArrayList dUI84;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0DWnU(Db.AAnYcst json, Function1 nodeConsumer) {
        super(json, nodeConsumer, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        this.dUI84 = new ArrayList();
    }

    @Override // kotlinx.serialization.json.internal.N1vNRFSd, Cb.ECK8f
    public String oqgjooY(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return String.valueOf(i10);
    }

    @Override // kotlinx.serialization.json.internal.N1vNRFSd
    public void pIeOLUO0(String key, JsonElement element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        this.dUI84.add(Integer.parseInt(key), element);
    }

    @Override // kotlinx.serialization.json.internal.N1vNRFSd
    public JsonElement zgyCN88q() {
        return new JsonArray(this.dUI84);
    }
}
