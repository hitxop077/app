package p415nf;

import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.eas_revamp.repository.RFQ3AA8;
import p138ef.LNd998w;
import p199gf.NUIvmoc;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final RFQ3AA8 eszJ2B0a;

    public MY3jR(RFQ3AA8 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.eszJ2B0a = dataSource;
    }

    public final void eszJ2B0a(String msgID, int i10, HashMap appSessionMap, HashMap sessionMap, boolean z10, LNd998w lNd998w, NUIvmoc analyticsState) {
        Intrinsics.checkNotNullParameter(msgID, "msgID");
        Intrinsics.checkNotNullParameter(appSessionMap, "appSessionMap");
        Intrinsics.checkNotNullParameter(sessionMap, "sessionMap");
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        boolean z11 = StringsKt.isBlank(msgID) ^ true;
        boolean z12 = z10 && !analyticsState.q1ORKN();
        if (z11 && !z12) {
            if (z10) {
                analyticsState.fIz14cTt(false);
            }
            if (lNd998w != null) {
                lNd998w.pIeOLUO0(z10, msgID);
            }
        }
        if (sessionMap.containsKey(msgID)) {
            return;
        }
        sessionMap.put(msgID, 1);
        Pair pair = (Pair) appSessionMap.getOrDefault(msgID, new Pair(0, null));
        int iIntValue = ((Number) pair.component1()).intValue();
        Long l10 = (Long) pair.component2();
        long jCurrentTimeMillis = System.currentTimeMillis();
        appSessionMap.put(msgID, (l10 == null || jCurrentTimeMillis - l10.longValue() > ((long) (i10 * SFMiYa.SMS_UPLOAD_FREQUENCY)) * 1000) ? new Pair(1, Long.valueOf(jCurrentTimeMillis)) : new Pair(Integer.valueOf(iIntValue + 1), l10));
        this.eszJ2B0a.eszJ2B0a(appSessionMap);
    }
}
