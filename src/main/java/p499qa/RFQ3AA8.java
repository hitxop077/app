package p499qa;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RFQ3AA8 implements AAnYcst {
    @Override // p499qa.AAnYcst
    public final void aXYSYCVY(MY3jR key) {
        Intrinsics.checkNotNullParameter(key, "key");
        oZ7qYn().remove(key);
    }

    @Override // p499qa.AAnYcst
    public final void eLbhX59K(MY3jR key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        oZ7qYn().put(key, value);
    }

    @Override // p499qa.AAnYcst
    public final boolean eszJ2B0a(MY3jR key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return oZ7qYn().containsKey(key);
    }

    @Override // p499qa.AAnYcst
    public Object ivfTYNl(MY3jR mY3jR) {
        return AAnYcst.MY3jR.eszJ2B0a(this, mY3jR);
    }

    public abstract Map oZ7qYn();

    @Override // p499qa.AAnYcst
    public final Object osx7Pl0E(MY3jR key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return oZ7qYn().get(key);
    }

    @Override // p499qa.AAnYcst
    public final List zDWsfFRp() {
        return CollectionsKt.toList(oZ7qYn().keySet());
    }
}
