package p167fe;

import Db.JQAVH;
import Db.Jg4Z0Io9;
import Db.N1vNRFSd;
import defpackage.AAnYcst;
import defpackage.LNd998w;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public static p167fe.MY3jR aXYSYCVY;
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class MY3jR implements p107de.MY3jR {
        public final /* synthetic */ long aXYSYCVY;
        public final /* synthetic */ p167fe.MY3jR eszJ2B0a;

        public MY3jR(p167fe.MY3jR mY3jR, long j10) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = j10;
        }

        public static final Unit eLbhX59K(N1vNRFSd Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.osx7Pl0E(true);
            return Unit.INSTANCE;
        }

        @Override // p107de.MY3jR
        public void eszJ2B0a(String rawResponse, String headers) {
            Object objM429constructorimpl;
            JsonElement jsonElement;
            JsonPrimitive jsonPrimitiveMTWLV;
            Boolean boolOsx7Pl0E;
            Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
            Intrinsics.checkNotNullParameter(headers, "headers");
            p167fe.MY3jR mY3jR = this.eszJ2B0a;
            long j10 = this.aXYSYCVY;
            try {
                Result.Companion companion = Result.INSTANCE;
                JsonElement jsonElement2 = (JsonElement) JQAVH.yxejkub(Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: fe.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RFQ3AA8.MY3jR.eLbhX59K((N1vNRFSd) obj);
                    }
                }, 1, null).oZ7qYn(rawResponse)).get("data");
                JsonObject jsonObjectYxejkub = jsonElement2 != null ? JQAVH.yxejkub(jsonElement2) : null;
                boolean zBooleanValue = (jsonObjectYxejkub == null || (jsonElement = (JsonElement) jsonObjectYxejkub.get("reconsentRequired")) == null || (jsonPrimitiveMTWLV = JQAVH.mTWLV(jsonElement)) == null || (boolOsx7Pl0E = JQAVH.osx7Pl0E(jsonPrimitiveMTWLV)) == null) ? false : boolOsx7Pl0E.booleanValue();
                if (zBooleanValue) {
                    mY3jR.eLbhX59K(defpackage.RFQ3AA8.eszJ2B0a.rjljd6i(), CollectionsKt.arrayListOf("reconsent_required:" + zBooleanValue), "", "");
                    mY3jR.rjljd6i(LNd998w.eszJ2B0a.zDWsfFRp(), String.valueOf(AAnYcst.eszJ2B0a.eszJ2B0a()));
                }
                mY3jR.rjljd6i("reconsent_last_check_ms", String.valueOf(j10));
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            p167fe.MY3jR mY3jR2 = this.eszJ2B0a;
            long j11 = this.aXYSYCVY;
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                mY3jR2.zPJpxWz("SharedOauthKMPProvider", "Failed to parse reconsent response: " + thM432exceptionOrNullimpl.getMessage());
                mY3jR2.rjljd6i("reconsent_last_check_ms", String.valueOf(j11));
            }
        }

        @Override // p107de.MY3jR
        public void onFailure(String rawResponse) {
            Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
            this.eszJ2B0a.rjljd6i("reconsent_last_check_ms", String.valueOf(this.aXYSYCVY));
        }
    }

    public final p167fe.MY3jR aXYSYCVY() {
        return aXYSYCVY;
    }

    public final p167fe.MY3jR eLbhX59K(p167fe.MY3jR dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        if (aXYSYCVY == null) {
            aXYSYCVY = dataProvider;
        }
        return aXYSYCVY;
    }

    public final void eszJ2B0a() {
        p167fe.MY3jR mY3jR = aXYSYCVY;
        if (mY3jR == null) {
            return;
        }
        long jEszJ2B0a = p047be.MY3jR.eszJ2B0a();
        Long longOrNull = StringsKt.toLongOrNull(mY3jR.q1ORKN("reconsent_last_check_ms"));
        long jLongValue = longOrNull != null ? longOrNull.longValue() : 0L;
        int iQLLw0g = mY3jR.qLLw0g(LNd998w.eszJ2B0a.eLbhX59K(), 1);
        long j10 = ((long) iQLLw0g) * BonusExtensionDefaults.MILLIS_PER_DAY;
        if (iQLLw0g >= 0 && jEszJ2B0a - jLongValue >= j10) {
            new p198ge.MY3jR(mY3jR).eszJ2B0a(new MY3jR(mY3jR, jEszJ2B0a));
        }
    }

    public final void zDWsfFRp() {
        p167fe.MY3jR mY3jR = aXYSYCVY;
        if (mY3jR != null) {
            mY3jR.uTIfLNK0();
        }
    }
}
