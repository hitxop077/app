package Dp;

import androidx.lifecycle.ZKBAd;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 implements AAnYcst {
    public final MY3jR eszJ2B0a;

    public RFQ3AA8(MY3jR offerDetailRemoteDataSource) {
        Intrinsics.checkNotNullParameter(offerDetailRemoteDataSource, "offerDetailRemoteDataSource");
        this.eszJ2B0a = offerDetailRemoteDataSource;
    }

    @Override // Dp.AAnYcst
    public ZKBAd aXYSYCVY(String campaignId, String str, String action) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(action, "action");
        return this.eszJ2B0a.aXYSYCVY(campaignId, str, action);
    }

    @Override // Dp.AAnYcst
    public ZKBAd eLbhX59K(String campaignId) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        return this.eszJ2B0a.eLbhX59K(campaignId);
    }

    @Override // Dp.AAnYcst
    public ZKBAd eszJ2B0a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.eszJ2B0a.eszJ2B0a(url);
    }

    @Override // Dp.AAnYcst
    public ZKBAd zDWsfFRp(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        return this.eszJ2B0a.zDWsfFRp(gameId);
    }
}
