package kotlinx.serialization.json.internal;

import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class YcaGN extends QChIE25g {
    public String oZ7qYn;
    public boolean rjljd6i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YcaGN(Db.AAnYcst json, Function1 nodeConsumer) {
        super(json, nodeConsumer);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        this.rjljd6i = true;
    }

    @Override // kotlinx.serialization.json.internal.QChIE25g, kotlinx.serialization.json.internal.N1vNRFSd
    public void pIeOLUO0(String key, JsonElement element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        if (!this.rjljd6i) {
            Map mapCNOKsX = cNOKsX();
            String str = this.oZ7qYn;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException(Item.KEY_TAG);
                str = null;
            }
            mapCNOKsX.put(str, element);
            this.rjljd6i = true;
            return;
        }
        if (element instanceof JsonPrimitive) {
            this.oZ7qYn = ((JsonPrimitive) element).dUI84();
            this.rjljd6i = false;
        } else {
            if (element instanceof JsonObject) {
                throw AliKj1I.zDWsfFRp(Db.ItX6BnZf.eszJ2B0a.getDescriptor());
            }
            if (!(element instanceof JsonArray)) {
                throw new NoWhenBranchMatchedException();
            }
            throw AliKj1I.zDWsfFRp(Db.LNd998w.eszJ2B0a.getDescriptor());
        }
    }

    @Override // kotlinx.serialization.json.internal.QChIE25g, kotlinx.serialization.json.internal.N1vNRFSd
    public JsonElement zgyCN88q() {
        return new JsonObject(cNOKsX());
    }
}
