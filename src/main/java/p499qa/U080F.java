package p499qa;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class U080F extends RFQ3AA8 {
    public final ConcurrentHashMap eszJ2B0a = new ConcurrentHashMap();

    @Override // p499qa.AAnYcst
    public Object dUI84(MY3jR key, Function0 block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        Object obj = oZ7qYn().get(key);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = block.invoke();
        Object objPutIfAbsent = oZ7qYn().putIfAbsent(key, objInvoke);
        if (objPutIfAbsent != null) {
            objInvoke = objPutIfAbsent;
        }
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type T of io.ktor.util.ConcurrentSafeAttributes.computeIfAbsent");
        return objInvoke;
    }

    @Override // p499qa.RFQ3AA8
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public ConcurrentHashMap oZ7qYn() {
        return this.eszJ2B0a;
    }
}
