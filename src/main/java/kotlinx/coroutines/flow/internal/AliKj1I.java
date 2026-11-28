package kotlinx.coroutines.flow.internal;

import kotlin.jvm.internal.IntCompanionObject;
import kotlinx.coroutines.flow.AfGFIA;
import kotlinx.coroutines.flow.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AliKj1I extends AfGFIA implements CWlPQz9u {
    public AliKj1I(int i10) {
        super(1, IntCompanionObject.MAX_VALUE, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST);
        eLbhX59K(Integer.valueOf(i10));
    }

    @Override // kotlinx.coroutines.flow.CWlPQz9u
    /* JADX INFO: renamed from: kOOHmYh, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(((Number) myMyVU()).intValue());
        }
        return numValueOf;
    }

    public final boolean wZvYQ(int i10) {
        boolean zELbhX59K;
        synchronized (this) {
            zELbhX59K = eLbhX59K(Integer.valueOf(((Number) myMyVU()).intValue() + i10));
        }
        return zELbhX59K;
    }
}
