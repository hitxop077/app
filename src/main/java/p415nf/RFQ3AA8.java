package p415nf;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.eas_revamp.models.ui.EduWidgetUIModel;
import net.one97.paytm.pluginupi.common.model.transaction.InstrumentSheetLabel;
import net.one97.paytm.pluginupi.common.model.transaction.Meta;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public final EduWidgetUIModel eszJ2B0a(Pair icon, Pair background, InstrumentSheetLabel instrumentSheetLabel, Integer num) {
        String text;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(instrumentSheetLabel, "instrumentSheetLabel");
        if (!Intrinsics.areEqual(instrumentSheetLabel.getType(), "EDU_INFO") || (text = instrumentSheetLabel.getText()) == null || text.length() == 0) {
            return null;
        }
        String text2 = instrumentSheetLabel.getText();
        Intrinsics.checkNotNull(text2);
        Meta meta = instrumentSheetLabel.getMeta();
        return new EduWidgetUIModel(icon, background, text2, meta != null ? meta.getEduMsgId() : null, num);
    }
}
