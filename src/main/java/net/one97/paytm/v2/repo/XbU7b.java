package net.one97.paytm.v2.repo;

import androidx.lifecycle.ZKBAd;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class XbU7b implements N1vNRFSd {
    public final LNd998w eszJ2B0a;

    public XbU7b(LNd998w remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        this.eszJ2B0a = remoteDataSource;
    }

    @Override // net.one97.paytm.v2.repo.N1vNRFSd
    public ZKBAd aXYSYCVY(String str, String str2, String str3, String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        return this.eszJ2B0a.aXYSYCVY(str, str2, str3, screenName);
    }

    @Override // net.one97.paytm.v2.repo.N1vNRFSd
    public ZKBAd eLbhX59K(ScratchCardData scratchCardData) {
        Intrinsics.checkNotNullParameter(scratchCardData, "scratchCardData");
        return this.eszJ2B0a.eLbhX59K(scratchCardData);
    }

    @Override // net.one97.paytm.v2.repo.N1vNRFSd
    public ZKBAd eszJ2B0a(String txnId, String txnSoruce, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(txnSoruce, "txnSoruce");
        return this.eszJ2B0a.eszJ2B0a(txnId, txnSoruce, str, str2, str3);
    }

    @Override // net.one97.paytm.v2.repo.N1vNRFSd
    public ZKBAd ivfTYNl(String scratchCardId, String screenName) {
        Intrinsics.checkNotNullParameter(scratchCardId, "scratchCardId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        return this.eszJ2B0a.ivfTYNl(scratchCardId, screenName);
    }

    @Override // net.one97.paytm.v2.repo.N1vNRFSd
    public ZKBAd osx7Pl0E(String str, String str2, String referenceId) {
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        return this.eszJ2B0a.osx7Pl0E(str, str2, referenceId);
    }

    @Override // net.one97.paytm.v2.repo.N1vNRFSd
    public ZKBAd zDWsfFRp(String str, String str2, String referenceId) {
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        return this.eszJ2B0a.zDWsfFRp(str, str2, referenceId);
    }
}
