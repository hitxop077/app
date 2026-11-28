package net.one97.paytm.v2.repo;

import androidx.lifecycle.ZKBAd;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 implements W7Cnq5 {
    public final W7Cnq5 eszJ2B0a;

    public RFQ3AA8(W7Cnq5 remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        this.eszJ2B0a = remoteDataSource;
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public Object aXYSYCVY(String str, Continuation continuation) {
        return this.eszJ2B0a.aXYSYCVY(str, continuation);
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd eLbhX59K(String filter, String pageNo) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(pageNo, "pageNo");
        return this.eszJ2B0a.eLbhX59K(filter, pageNo);
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd eszJ2B0a(String str, String str2, Boolean bool, String dealIdsList) {
        Intrinsics.checkNotNullParameter(dealIdsList, "dealIdsList");
        return this.eszJ2B0a.eszJ2B0a(str, str2, bool, dealIdsList);
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd ivfTYNl(String str, int i10, int i11) {
        return this.eszJ2B0a.ivfTYNl(str, i10, i11);
    }

    @Override // net.one97.paytm.v2.repo.W7Cnq5
    public ZKBAd zDWsfFRp(String offersTag) {
        Intrinsics.checkNotNullParameter(offersTag, "offersTag");
        return this.eszJ2B0a.zDWsfFRp(offersTag);
    }
}
