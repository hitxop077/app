package Db;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public final List eszJ2B0a = new ArrayList();

    public final JsonArray aXYSYCVY() {
        return new JsonArray(this.eszJ2B0a);
    }

    public final boolean eszJ2B0a(JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.eszJ2B0a.add(element);
        return true;
    }
}
