package En;

import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static final JsonPrimitive aXYSYCVY(Bb.N1vNRFSd n1vNRFSd) {
        Db.GU39Hcg gU39Hcg = n1vNRFSd instanceof Db.GU39Hcg ? (Db.GU39Hcg) n1vNRFSd : null;
        JsonElement jsonElementBsO5Vo = gU39Hcg != null ? gU39Hcg.bsO5Vo() : null;
        if (jsonElementBsO5Vo instanceof JsonPrimitive) {
            return (JsonPrimitive) jsonElementBsO5Vo;
        }
        return null;
    }
}
