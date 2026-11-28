package Jf;

import android.content.Context;
import com.google.gson.Gson;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class O5Z56VT6 {
    public final Gson aXYSYCVY;
    public final AAnYcst eszJ2B0a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public O5Z56VT6(AAnYcst bridge) {
        this(bridge, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(bridge, "bridge");
    }

    public final boolean aXYSYCVY(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp(json);
        if (aAnYcstZDWsfFRp != null) {
            return this.eszJ2B0a.kOOHmYh(aAnYcstZDWsfFRp);
        }
        osx7Pl0E("sse_full_parse_failed", json.length());
        Gyx10a.eszJ2B0a("Could not read SSE full-screen JSON (" + json.length() + " bytes) — skipping UI update.");
        return false;
    }

    public final boolean eLbhX59K(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcstIvfTYNl = ivfTYNl(json);
        if (aAnYcstIvfTYNl != null) {
            return this.eszJ2B0a.wZvYQ(aAnYcstIvfTYNl);
        }
        osx7Pl0E("sse_summary_parse_failed", json.length());
        Gyx10a.eszJ2B0a("Could not read SSE summary JSON (" + json.length() + " bytes) — skipping UI update.");
        return false;
    }

    public final Context eszJ2B0a() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(SvaBAkIt.aXYSYCVY.eLbhX59K().getApplicationContext());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        return (Context) objM429constructorimpl;
    }

    public final net.one97.paytm.pluginupi.common.model.AAnYcst ivfTYNl(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return NUIvmoc.eszJ2B0a.eLbhX59K(this.aXYSYCVY, eszJ2B0a(), json, this.eszJ2B0a.zPJpxWz());
    }

    public final void osx7Pl0E(String str, int i10) {
        U080F.q1ORKN(this.eszJ2B0a.zPJpxWz(), str, MapsKt.mapOf(TuplesKt.to("bytes", Integer.valueOf(i10))));
    }

    public final net.one97.paytm.pluginupi.common.model.AAnYcst zDWsfFRp(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return NUIvmoc.eszJ2B0a.aXYSYCVY(this.aXYSYCVY, eszJ2B0a(), json);
    }

    public O5Z56VT6(AAnYcst bridge, Gson gson) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.eszJ2B0a = bridge;
        this.aXYSYCVY = gson;
    }

    public /* synthetic */ O5Z56VT6(AAnYcst aAnYcst, Gson gson, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, (i10 & 2) != 0 ? new Gson() : gson);
    }
}
