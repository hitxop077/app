package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AXWzg4r extends GU39Hcg implements JmXmcSi {
    public AXWzg4r(CoroutineContext coroutineContext, W7Cnq5 w7Cnq5) {
        super(coroutineContext, w7Cnq5, true, true);
    }

    @Override // kotlinx.coroutines.MY3jR
    /* JADX INFO: renamed from: fDw2PHn, reason: merged with bridge method [inline-methods] */
    public void nCkWf(Unit unit) {
        H8UuVVi.MY3jR.eszJ2B0a(bYzRfh(), null, 1, null);
    }

    @Override // kotlinx.coroutines.channels.JmXmcSi
    public /* bridge */ /* synthetic */ H8UuVVi getChannel() {
        return g6RGH0();
    }

    @Override // kotlinx.coroutines.MY3jR, kotlinx.coroutines.GJpNs6, kotlinx.coroutines.IDClkQ0
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlinx.coroutines.MY3jR
    public void yeAakhkZ(Throwable th2, boolean z10) {
        if (bYzRfh().c1pvtY(th2) || z10) {
            return;
        }
        UvR31Td.eszJ2B0a(get$context(), th2);
    }
}
