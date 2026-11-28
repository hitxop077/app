package p415nf;

import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.eas_revamp.models.ui.EduWidgetUIModel;
import net.one97.paytm.pluginupi.common.model.transaction.InstrumentSheetLabel;
import p138ef.LNd998w;
import p199gf.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final RFQ3AA8 aXYSYCVY;
    public final MY3jR eszJ2B0a;

    public AAnYcst(MY3jR eduWidgetImpression, RFQ3AA8 evaluateEduWidget) {
        Intrinsics.checkNotNullParameter(eduWidgetImpression, "eduWidgetImpression");
        Intrinsics.checkNotNullParameter(evaluateEduWidget, "evaluateEduWidget");
        this.eszJ2B0a = eduWidgetImpression;
        this.aXYSYCVY = evaluateEduWidget;
    }

    public final EduWidgetUIModel eszJ2B0a(boolean z10, LNd998w lNd998w, NUIvmoc analyticsState, InstrumentSheetLabel instrumentSheetLabel, Pair icon, Pair background, int i10, HashMap appSessionMap, HashMap sessionMap, Integer num) {
        String msgId;
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        Intrinsics.checkNotNullParameter(instrumentSheetLabel, "instrumentSheetLabel");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(appSessionMap, "appSessionMap");
        Intrinsics.checkNotNullParameter(sessionMap, "sessionMap");
        EduWidgetUIModel eduWidgetUIModelEszJ2B0a = this.aXYSYCVY.eszJ2B0a(icon, background, instrumentSheetLabel, num);
        if (eduWidgetUIModelEszJ2B0a != null && (msgId = eduWidgetUIModelEszJ2B0a.getMsgId()) != null) {
            this.eszJ2B0a.eszJ2B0a(msgId, i10, appSessionMap, sessionMap, z10, lNd998w, analyticsState);
        }
        return eduWidgetUIModelEszJ2B0a;
    }
}
