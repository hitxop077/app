package p535rg;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.helper.N1vNRFSd;
import p261ig.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final void aXYSYCVY() {
        try {
            Result.Companion companion = Result.INSTANCE;
            N1vNRFSd.mTWLV();
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void eszJ2B0a(long j10, long j11, boolean z10, String str) {
        if (LNd998w.bsO5Vo().bYzRfh()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                OauthModule.uTIfLNK0().pushOAuthHealthLog("nativeloginlandingtime", j10, j11, z10, str, "auth_native_login");
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }
}
