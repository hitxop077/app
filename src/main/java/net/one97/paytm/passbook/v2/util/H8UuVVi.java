package net.one97.paytm.passbook.v2.util;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class H8UuVVi {
    public static final H8UuVVi eszJ2B0a = new H8UuVVi();
    public static final AliKj1I aXYSYCVY = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
    public static final int eLbhX59K = 8;

    public final Qq2TyU2J aXYSYCVY() {
        return aXYSYCVY;
    }

    public final Object eszJ2B0a(boolean z10, Continuation continuation) {
        Object objEmit = aXYSYCVY.emit(Boxing.boxBoolean(z10), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }
}
