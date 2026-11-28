package net.one97.paytm.passbook.uthlisting.domain.usercase;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public final p325ki.MY3jR eszJ2B0a;

    public AAnYcst(p325ki.MY3jR repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.eszJ2B0a = repository;
    }

    public final Object eszJ2B0a(Continuation continuation) {
        Object objRjljd6i = this.eszJ2B0a.rjljd6i(continuation);
        return objRjljd6i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRjljd6i : Unit.INSTANCE;
    }
}
