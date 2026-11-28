package net.one97.paytm.passbook.v2.home.domain.usecase;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w implements RFQ3AA8 {
    public final net.one97.paytm.passbook.v2.home.data.api.MY3jR eszJ2B0a;

    public LNd998w(net.one97.paytm.passbook.v2.home.data.api.MY3jR fileDownloadRepo) {
        Intrinsics.checkNotNullParameter(fileDownloadRepo, "fileDownloadRepo");
        this.eszJ2B0a = fileDownloadRepo;
    }

    @Override // net.one97.paytm.passbook.v2.home.domain.usecase.RFQ3AA8
    public Object eszJ2B0a(String str, String str2, Continuation continuation) {
        return this.eszJ2B0a.eszJ2B0a(str, str2, continuation);
    }
}
