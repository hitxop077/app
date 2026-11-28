package We;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.AlertBottomSheetButton;
import net.one97.paytm.pluginupi.common.model.transaction.CombinationBottomSheetButton;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MY3jR {
    public static final List eszJ2B0a(List list) {
        if (list == null) {
            return null;
        }
        List<CombinationBottomSheetButton> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (CombinationBottomSheetButton combinationBottomSheetButton : list2) {
            arrayList.add(new AlertBottomSheetButton(combinationBottomSheetButton.getText(), combinationBottomSheetButton.getStyle(), combinationBottomSheetButton.getAction(), combinationBottomSheetButton.getDeeplink(), null, 16, null));
        }
        return arrayList;
    }
}
