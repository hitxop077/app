package p477pi;

import Hg.PaymentHistoryResponse;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.AAnYcst;
import net.one97.paytm.passbook.utility.CWlPQz9u;
import net.one97.paytm.passbook.utility.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.values().length];
            try {
                iArr[net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.UPI_PASSBOOK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final void aNB31q(long j10) {
        CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).nyeBEo("uth_recon_from_updated_date", j10, true);
    }

    public final void aXYSYCVY() {
        C6.AAnYcst aAnYcstEszJ2B0a = CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext());
        aAnYcstEszJ2B0a.oZ7qYn("uth_pagination_params", true);
        aAnYcstEszJ2B0a.oZ7qYn("uth_search_listing_pagination_params", true);
        aAnYcstEszJ2B0a.oZ7qYn("uth_pagination_params_delta", true);
        aAnYcstEszJ2B0a.oZ7qYn("uth_invalid_stored_version", true);
        aAnYcstEszJ2B0a.oZ7qYn("uth_timestamp_delta", true);
        aAnYcstEszJ2B0a.oZ7qYn("uth_recon_from_updated_date", true);
        aAnYcstEszJ2B0a.oZ7qYn("uth_recon_to_updated_date", true);
        aAnYcstEszJ2B0a.oZ7qYn("uth_recon_last_called_date", true);
        aAnYcstEszJ2B0a.oZ7qYn("uth_locale_info", true);
        aAnYcstEszJ2B0a.oZ7qYn("uth_is_all_data_fetched", true);
        aAnYcstEszJ2B0a.oZ7qYn("clear_cache_time", true);
        aAnYcstEszJ2B0a.oZ7qYn("pbIsBgSyncNeeded", true);
        aAnYcstEszJ2B0a.oZ7qYn("upi_extended_info", true);
        aAnYcstEszJ2B0a.oZ7qYn("uth_extended_info", true);
        aAnYcstEszJ2B0a.oZ7qYn("uth_search_listing_extended_info", true);
        aAnYcstEszJ2B0a.oZ7qYn("uth_sync_cache_last_emit_time", true);
        aAnYcstEszJ2B0a.oZ7qYn("uth_sync_cache_baseline_months", true);
        Pg.MY3jR.eszJ2B0a.eszJ2B0a();
    }

    public final long bsO5Vo() {
        return CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).rtsRj("uth_recon_to_updated_date", -1L, true);
    }

    public final JsonObject c1pvtY() {
        return ivfTYNl("uth_search_listing_pagination_params");
    }

    public final void ceTXybVl(JsonObject jsonObject, JsonObject jsonObject2) {
        eTQUrp("upi_pagination_params", jsonObject);
        eTQUrp("upi_extended_info", jsonObject2);
    }

    public final void d3penA(long j10) {
        CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).nyeBEo("uth_timestamp_delta", j10, true);
    }

    public final long dUI84() {
        return CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).rtsRj("pb_last_mapper_seeding_impression_timestamp", -1L, true);
    }

    public final boolean eImdmIyv() {
        return CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).qLLw0g("uth_is_all_data_fetched", false, true);
    }

    public final void eLbhX59K() {
        C6.AAnYcst aAnYcstEszJ2B0a = CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext());
        aAnYcstEszJ2B0a.oZ7qYn("uth_search_listing_pagination_params", true);
        aAnYcstEszJ2B0a.oZ7qYn("uth_search_listing_extended_info", true);
    }

    public final void eTQUrp(String str, JsonObject jsonObject) {
        String string;
        if (jsonObject == null || (string = jsonObject.toString()) == null) {
            string = "";
        }
        CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).wtGiK9b(str, string, true);
    }

    public final void egsKh(long j10) {
        CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).nyeBEo("uth_sync_cache_last_emit_time", j10, true);
    }

    public final void eszJ2B0a() {
        C6.AAnYcst aAnYcstEszJ2B0a = CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext());
        aAnYcstEszJ2B0a.oZ7qYn("upi_pagination_params", true);
        aAnYcstEszJ2B0a.oZ7qYn("upi_extended_info", true);
    }

    public final void f4bPf(int i10) {
        CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).eTQUrp("uth_invalid_stored_version", i10, true);
    }

    public final void fIz14cTt(long j10) {
        CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).nyeBEo("uth_recon_to_updated_date", j10, true);
    }

    public final void fk0tr(net.one97.paytm.passbook.uthlisting.ui.view.MY3jR sourceScreen, PaymentHistoryResponse paymentHistoryResponse) {
        String strRJCQt16;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(sourceScreen, "sourceScreen");
        if (zPJpxWz(sourceScreen) != null || paymentHistoryResponse == null) {
            return;
        }
        HicDZW hicDZW = eszJ2B0a;
        hicDZW.mK94T(paymentHistoryResponse);
        JsonElement paginationParams = paymentHistoryResponse.getPaginationParams();
        if (paginationParams != null) {
            hicDZW.ydGaB1bU(paginationParams instanceof JsonObject ? (JsonObject) paginationParams : null);
        }
        JsonElement paginationParams2 = paymentHistoryResponse.getPaginationParams();
        JsonObject jsonObject = paginationParams2 instanceof JsonObject ? (JsonObject) paginationParams2 : null;
        if (jsonObject == null || (strRJCQt16 = NUIvmoc.rJCQt16(jsonObject, "fromUpdatedDate")) == null || (longOrNull = StringsKt.toLongOrNull(strRJCQt16)) == null) {
            return;
        }
        hicDZW.aNB31q(longOrNull.longValue());
    }

    public final void gA0EO(boolean z10) {
        CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).eImdmIyv("sound_bol", z10, true);
    }

    public final JsonObject ivfTYNl(String str) {
        JsonObject asJsonObject = null;
        String strBsO5Vo = CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).bsO5Vo(str, null, true);
        if (strBsO5Vo != null && strBsO5Vo.length() != 0) {
            try {
                asJsonObject = JsonParser.parseString(strBsO5Vo).getAsJsonObject();
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
            Objects.toString(asJsonObject);
        }
        return asJsonObject;
    }

    public final String jAM6dcNA() {
        String strBsO5Vo = CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).bsO5Vo("uth_locale_info", "", true);
        if (strBsO5Vo == null || strBsO5Vo.length() == 0) {
            return null;
        }
        return strBsO5Vo;
    }

    public final void jdF33N(String str) {
        CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).wtGiK9b("pb_mapper_seeding_status", str, true);
    }

    public final void m7KrVcu(boolean z10) {
        C6.AAnYcst aAnYcstEszJ2B0a = CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext());
        aAnYcstEszJ2B0a.eImdmIyv("uth_is_all_data_fetched", z10, true);
        if (z10) {
            aAnYcstEszJ2B0a.eImdmIyv("pbIsBgSyncNeeded", false, true);
        }
    }

    public final void mK94T(PaymentHistoryResponse response) {
        String strRJCQt16;
        Intrinsics.checkNotNullParameter(response, "response");
        JsonElement extendedInfo = response.getExtendedInfo();
        Integer intOrNull = null;
        JsonObject jsonObject = extendedInfo instanceof JsonObject ? (JsonObject) extendedInfo : null;
        if (jsonObject != null && (strRJCQt16 = NUIvmoc.rJCQt16(jsonObject, "invalidateVersion")) != null) {
            intOrNull = StringsKt.toIntOrNull(strRJCQt16);
        }
        boolean z10 = intOrNull == null || rJCQt16() != intOrNull.intValue();
        if (intOrNull == null || !z10) {
            return;
        }
        f4bPf(intOrNull.intValue());
    }

    public final JsonObject mTWLV() {
        return ivfTYNl("uth_extended_info");
    }

    public final void myMyVU(String str) {
        CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).wtGiK9b("uth_locale_info", str, true);
    }

    public final long n84TFkA9() {
        return CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).rtsRj("uth_recon_from_updated_date", -1L, true);
    }

    public final void nyeBEo(long j10) {
        CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).nyeBEo("clear_cache_time", j10, true);
    }

    public final String oZ7qYn() {
        String strBsO5Vo = CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).bsO5Vo("pb_mapper_seeding_status", "", true);
        return (strBsO5Vo == null || strBsO5Vo.length() == 0) ? "INACTIVE" : strBsO5Vo;
    }

    public final long osx7Pl0E() {
        return CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).rtsRj("clear_cache_time", -1L, true);
    }

    public final JsonObject oyaOvpOs() {
        JsonObject jsonObjectIvfTYNl = ivfTYNl("uth_pagination_params_delta");
        if (jsonObjectIvfTYNl == null || !jsonObjectIvfTYNl.has("fromUpdatedDate")) {
            return null;
        }
        return jsonObjectIvfTYNl;
    }

    public final long q1ORKN() {
        return CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).rtsRj("uth_sync_cache_last_emit_time", -1L, true);
    }

    public final int qLLw0g() {
        return CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).rJCQt16("uth_sync_cache_baseline_months", -1, true);
    }

    public final int rJCQt16() {
        return CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).rJCQt16("uth_invalid_stored_version", -1, true);
    }

    public final boolean rjljd6i() {
        return CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).qLLw0g("sound_bol", true, true);
    }

    public final JsonObject rtsRj() {
        return ivfTYNl("uth_pagination_params");
    }

    public final JsonObject sMxPLer() {
        return ivfTYNl("uth_search_listing_extended_info");
    }

    public final void sVizei(JsonObject jsonObject, JsonObject jsonObject2) {
        eTQUrp("uth_search_listing_pagination_params", jsonObject);
        eTQUrp("uth_search_listing_extended_info", jsonObject2);
    }

    public final void sgXstV(JsonObject jsonObject, JsonObject jsonObject2) {
        eTQUrp("uth_pagination_params", jsonObject);
        eTQUrp("uth_extended_info", jsonObject2);
        m7KrVcu(jsonObject == null);
    }

    public final JsonObject uTIfLNK0() {
        return ivfTYNl("upi_extended_info");
    }

    public final JsonObject uYRSwDm() {
        return ivfTYNl("upi_pagination_params");
    }

    public final void wtGiK9b(long j10) {
        CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).nyeBEo("pb_last_mapper_seeding_impression_timestamp", j10, true);
    }

    public final void ydGaB1bU(JsonObject jsonObject) {
        eTQUrp("uth_pagination_params_delta", jsonObject);
    }

    public final long yxejkub() {
        return CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).rtsRj("uth_timestamp_delta", -1L, true);
    }

    public final void z3luKc(int i10) {
        CWlPQz9u.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext()).eTQUrp("uth_sync_cache_baseline_months", i10, true);
    }

    public final JsonObject zDWsfFRp(net.one97.paytm.passbook.uthlisting.ui.view.MY3jR sourceScreen) {
        Intrinsics.checkNotNullParameter(sourceScreen, "sourceScreen");
        int i10 = MY3jR.eszJ2B0a[sourceScreen.ordinal()];
        if (i10 == 1) {
            return uTIfLNK0();
        }
        if (i10 == 2) {
            return mTWLV();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final JsonObject zPJpxWz(net.one97.paytm.passbook.uthlisting.ui.view.MY3jR sourceScreen) {
        Intrinsics.checkNotNullParameter(sourceScreen, "sourceScreen");
        int i10 = MY3jR.eszJ2B0a[sourceScreen.ordinal()];
        if (i10 == 1) {
            return uYRSwDm();
        }
        if (i10 == 2) {
            return rtsRj();
        }
        throw new NoWhenBranchMatchedException();
    }
}
