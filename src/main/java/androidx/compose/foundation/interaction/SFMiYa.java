package androidx.compose.foundation.interaction;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa implements VVpVRy {
    public final AliKj1I eszJ2B0a = RNKsLmd.aXYSYCVY(0, 16, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 1, null);

    @Override // androidx.compose.foundation.interaction.VVpVRy
    public Object aXYSYCVY(JQAVH jqavh, Continuation continuation) {
        Object objEmit = eLbhX59K().emit(jqavh, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.interaction.VVpVRy
    public boolean eszJ2B0a(JQAVH jqavh) {
        return eLbhX59K().eLbhX59K(jqavh);
    }

    @Override // androidx.compose.foundation.interaction.Lx1jI
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public AliKj1I eLbhX59K() {
        return this.eszJ2B0a;
    }
}
