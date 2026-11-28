package p751yo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.model.transaction.SuggestedTagApiModel;
import net.one97.paytm.upi.transaction.common.models.payment.SuggestedTagModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class XbU7b {
    public static final List eszJ2B0a(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            SuggestedTagApiModel suggestedTagApiModel = (SuggestedTagApiModel) it2.next();
            String note = suggestedTagApiModel.getNote();
            if (note == null) {
                note = "";
            }
            String tag = suggestedTagApiModel.getTag();
            String str = tag != null ? tag : "";
            if (!StringsKt.isBlank(note)) {
                arrayList.add(new SuggestedTagModel(note, str, suggestedTagApiModel.getAmount()));
            }
        }
        return arrayList;
    }
}
