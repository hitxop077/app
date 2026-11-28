package p373m4;

import android.content.Context;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p760z3.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final void eszJ2B0a(String flow, String message) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (RFQ3AA8.eszJ2B0a().aXYSYCVY().cSo0B()) {
                Context contextQLLw0g = RFQ3AA8.eszJ2B0a().qLLw0g();
                O3.RFQ3AA8.MY3jR.aXYSYCVY(RFQ3AA8.eszJ2B0a().oyaOvpOs(), contextQLLw0g, message, "NewToMobile", "pd_he_" + flow, null, 16, null);
                Result.m429constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
