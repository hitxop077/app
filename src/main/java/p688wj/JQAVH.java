package p688wj;

import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JQAVH implements W7Cnq5 {
    public final String eszJ2B0a;

    public JQAVH(String meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        this.eszJ2B0a = meta;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JQAVH) && Intrinsics.areEqual(this.eszJ2B0a, ((JQAVH) obj).eszJ2B0a);
    }

    @Override // p688wj.W7Cnq5
    public String eszJ2B0a() {
        String json = new Gson().toJson(this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "GenericMetaModel(meta=" + this.eszJ2B0a + ")";
    }
}
