package p499qa;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O5Z56VT6 extends RFQ3AA8 {
    public final Map eszJ2B0a = new HashMap();

    @Override // p499qa.AAnYcst
    public Object dUI84(MY3jR key, Function0 block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        Object obj = oZ7qYn().get(key);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = block.invoke();
        Object objPut = oZ7qYn().put(key, objInvoke);
        if (objPut != null) {
            objInvoke = objPut;
        }
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type T of io.ktor.util.HashMapAttributes.computeIfAbsent");
        return objInvoke;
    }

    @Override // p499qa.RFQ3AA8
    public Map oZ7qYn() {
        return this.eszJ2B0a;
    }
}
