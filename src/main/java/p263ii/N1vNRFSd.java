package p263ii;

import android.content.Context;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.Q5YIo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public final void aXYSYCVY(Context context, Long l10, String str, String openSource) {
        Intrinsics.checkNotNullParameter(openSource, "openSource");
        Long longOrNull = str != null ? StringsKt.toLongOrNull(str) : null;
        String strValueOf = (l10 == null || longOrNull == null) ? "" : String.valueOf(l10.longValue() - longOrNull.longValue());
        String string = l10 != null ? l10.toString() : null;
        if (string == null) {
            string = "";
        }
        zDWsfFRp(context, "uth_passbook_updates_invalidate_gap", CollectionsKt.arrayListOf(string, str == null ? "" : str, strValueOf), openSource);
        String string2 = l10 != null ? l10.toString() : null;
        eLbhX59K(new Q5YIo.MY3jR("uth_incremental_updates_flow", "uth_passbook_updates_invalidate_gap", string2 == null ? "" : string2, str == null ? "" : str, null, strValueOf, null, 80, null));
    }

    public final void eLbhX59K(Q5YIo.MY3jR mY3jR) {
        Q5YIo.eszJ2B0a.eszJ2B0a(mY3jR);
    }

    public final void eszJ2B0a(Context context, LNd998w session) {
        Intrinsics.checkNotNullParameter(session, "session");
        String strValueOf = String.valueOf(session.eszJ2B0a());
        zDWsfFRp(context, "uth_incremental_updates_flow_end", CollectionsKt.arrayListOf(session.ivfTYNl(), String.valueOf(session.aXYSYCVY()), session.zDWsfFRp(), session.eLbhX59K(), strValueOf, ""), session.eLbhX59K());
        eLbhX59K(new Q5YIo.MY3jR("uth_incremental_updates_flow", "uth_incremental_updates_flow_end", session.ivfTYNl(), String.valueOf(session.aXYSYCVY()), session.eLbhX59K(), session.zDWsfFRp(), strValueOf));
    }

    public final LNd998w ivfTYNl(Context context, String openSource) {
        Intrinsics.checkNotNullParameter(openSource, "openSource");
        LNd998w lNd998w = new LNd998w(openSource);
        zDWsfFRp(context, "uth_incremental_updates_flow_start", CollectionsKt.arrayListOf(lNd998w.ivfTYNl(), openSource), openSource);
        eLbhX59K(new Q5YIo.MY3jR("uth_incremental_updates_flow", "uth_incremental_updates_flow_start", lNd998w.ivfTYNl(), openSource, null, null, null, 112, null));
        return lNd998w;
    }

    public final void zDWsfFRp(Context context, String str, ArrayList arrayList, String str2) {
        CuakH3s9.eszJ2B0a.eszJ2B0a(context, "uth_incremental_updates_flow", str, arrayList, null, str2, (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }
}
