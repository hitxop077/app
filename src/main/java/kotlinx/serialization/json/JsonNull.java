package kotlinx.serialization.json;

import Db.IMpOqqn;
import kotlin.Metadata;
import p739yb.AAnYcst;
import p739yb.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@SFMiYa(with = IMpOqqn.class)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00078\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlinx/serialization/json/JsonNull;", "Lkotlinx/serialization/json/JsonPrimitive;", "<init>", "()V", "Lyb/AAnYcst;", "serializer", "()Lyb/AAnYcst;", "", "njNibPNp", "Ljava/lang/String;", "dUI84", "()Ljava/lang/String;", "content", "", "qLLw0g", "()Z", "isString", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JsonNull extends JsonPrimitive {
    public static final JsonNull INSTANCE = new JsonNull();

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public static final String content = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;

    public JsonNull() {
        super(null);
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    public String dUI84() {
        return content;
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    public boolean qLLw0g() {
        return false;
    }

    public final AAnYcst serializer() {
        return IMpOqqn.eszJ2B0a;
    }
}
