package net.one97.paytm.passbook.uthlisting.domain.usercase;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd {
    public final net.one97.paytm.passbook.uthlisting.data.repo.GU39Hcg eszJ2B0a;

    public N1vNRFSd(net.one97.paytm.passbook.uthlisting.data.repo.GU39Hcg repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.eszJ2B0a = repository;
    }

    public static /* synthetic */ Object aXYSYCVY(N1vNRFSd n1vNRFSd, String str, String str2, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "-1";
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return n1vNRFSd.eszJ2B0a(str, str2, z10, continuation);
    }

    public final Object eszJ2B0a(String str, String str2, boolean z10, Continuation continuation) {
        return net.one97.paytm.passbook.uthlisting.data.repo.GU39Hcg.MY3jR.eszJ2B0a(this.eszJ2B0a, str, str2, z10, null, continuation, 8, null);
    }
}
