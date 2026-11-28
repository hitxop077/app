package M8;

import com.paytmbank.ppssdk.model.BankPPSTimeline;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.internal.SfDiffCallback;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class TEyEX extends SfDiffCallback {
    /* JADX WARN: Code duplicated, block: B:81:0x0151  */
    @Override // net.one97.storefront.client.internal.SfDiffCallback, androidx.recyclerview.widget.JQAVH.XbU7b
    public final boolean areContentsTheSame(Object oldItem, Object newItem) {
        Object obj;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof View) && (newItem instanceof View)) {
            View view = (View) oldItem;
            if (Intrinsics.areEqual(view.getType(), "custom")) {
                View view2 = (View) newItem;
                if (Intrinsics.areEqual("custom", view2.getType())) {
                    HashMap<Object, Object> stateMap = view.getStateMap();
                    HashMap<Object, Object> stateMap2 = view2.getStateMap();
                    Objects.toString(stateMap);
                    Objects.toString(stateMap2);
                    HashMap<Object, Object> stateMap3 = view.getStateMap();
                    Object obj2 = stateMap3 != null ? stateMap3.get("TXNSTATUS") : null;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus");
                    BankPPSTxnStatus bankPPSTxnStatus = (BankPPSTxnStatus) obj2;
                    HashMap<Object, Object> stateMap4 = view2.getStateMap();
                    Object obj3 = stateMap4 != null ? stateMap4.get("TXNSTATUS") : null;
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus");
                    BankPPSTxnStatus bankPPSTxnStatus2 = (BankPPSTxnStatus) obj3;
                    boolean z10 = true;
                    if (!bankPPSTxnStatus.equals(bankPPSTxnStatus2)) {
                        Properties properties = view.getProperties();
                        if (properties != null) {
                            properties.getCustomType();
                        }
                        HashMap<Object, Object> stateMap5 = view.getStateMap();
                        Object obj4 = stateMap5 != null ? stateMap5.get("TXNSTATUS") : null;
                        view2.getProperties().getCustomType();
                        HashMap<Object, Object> stateMap6 = view2.getStateMap();
                        obj = stateMap6 != null ? stateMap6.get("TXNSTATUS") : null;
                        Objects.toString(obj4);
                        Objects.toString(obj);
                        return false;
                    }
                    if (!bankPPSTxnStatus2.equals(BankPPSTxnStatus.PROCESSING)) {
                        HashMap<Object, Object> stateMap7 = view.getStateMap();
                        HashMap<Object, Object> stateMap8 = view2.getStateMap();
                        Objects.toString(stateMap7);
                        Objects.toString(stateMap8);
                        return true;
                    }
                    HashMap<Object, Object> stateMap9 = view.getStateMap();
                    Boolean bool = (Boolean) (stateMap9 != null ? stateMap9.get(BankMTPpsConstants.BANK_PPS_KEY_ISFD_PROCESSING) : null);
                    HashMap<Object, Object> stateMap10 = view2.getStateMap();
                    Boolean bool2 = (Boolean) (stateMap10 != null ? stateMap10.get(BankMTPpsConstants.BANK_PPS_KEY_ISFD_PROCESSING) : null);
                    if (bool == null || bool2 == null || !Intrinsics.areEqual(bool, bool2)) {
                        Properties properties2 = view.getProperties();
                        if (properties2 != null) {
                            properties2.getCustomType();
                        }
                        HashMap<Object, Object> stateMap11 = view.getStateMap();
                        Object obj5 = stateMap11 != null ? stateMap11.get("TXNSTATUS") : null;
                        view2.getProperties().getCustomType();
                        HashMap<Object, Object> stateMap12 = view2.getStateMap();
                        obj = stateMap12 != null ? stateMap12.get("TXNSTATUS") : null;
                        Objects.toString(obj5);
                        Objects.toString(obj);
                        return true;
                    }
                    HashMap<Object, Object> stateMap13 = view.getStateMap();
                    ArrayList arrayList = (ArrayList) (stateMap13 != null ? stateMap13.get("TIMELINES_INFO") : null);
                    HashMap<Object, Object> stateMap14 = view2.getStateMap();
                    ArrayList arrayList2 = (ArrayList) (stateMap14 != null ? stateMap14.get("TIMELINES_INFO") : null);
                    if (!Intrinsics.areEqual(arrayList != null ? Integer.valueOf(arrayList.size()) : null, arrayList2 != null ? Integer.valueOf(arrayList2.size()) : null)) {
                        Properties properties3 = view.getProperties();
                        if (properties3 != null) {
                            properties3.getCustomType();
                        }
                        HashMap<Object, Object> stateMap15 = view.getStateMap();
                        Object obj6 = stateMap15 != null ? stateMap15.get("TXNSTATUS") : null;
                        view2.getProperties().getCustomType();
                        HashMap<Object, Object> stateMap16 = view2.getStateMap();
                        obj = stateMap16 != null ? stateMap16.get("TXNSTATUS") : null;
                        Objects.toString(obj6);
                        Objects.toString(obj);
                        return false;
                    }
                    if (arrayList == null) {
                        z10 = false;
                        break;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    List<Pair> listZip = CollectionsKt.zip(arrayList, arrayList2);
                    if (listZip == null) {
                        z10 = false;
                        break;
                    }
                    if (!listZip.isEmpty()) {
                        for (Pair pair : listZip) {
                            if (((BankPPSTimeline) pair.component1()).getNodeStatusRes() != ((BankPPSTimeline) pair.component2()).getNodeStatusRes()) {
                                z10 = false;
                                break;
                            }
                        }
                    }
                    Properties properties4 = view.getProperties();
                    if (properties4 != null) {
                        properties4.getCustomType();
                    }
                    HashMap<Object, Object> stateMap17 = view.getStateMap();
                    Object obj7 = stateMap17 != null ? stateMap17.get("TXNSTATUS") : null;
                    view2.getProperties().getCustomType();
                    HashMap<Object, Object> stateMap18 = view2.getStateMap();
                    obj = stateMap18 != null ? stateMap18.get("TXNSTATUS") : null;
                    Objects.toString(obj7);
                    Objects.toString(obj);
                    return z10;
                }
            }
        }
        return super.areContentsTheSame(oldItem, newItem);
    }

    @Override // net.one97.storefront.client.internal.SfDiffCallback, androidx.recyclerview.widget.JQAVH.XbU7b
    public final boolean areItemsTheSame(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof View) && (newItem instanceof View)) {
            View view = (View) oldItem;
            if (Intrinsics.areEqual(view.getType(), "custom")) {
                View view2 = (View) newItem;
                if (Intrinsics.areEqual(view2.getType(), "custom")) {
                    HashMap<Object, Object> stateMap = view.getStateMap();
                    Object obj = stateMap != null ? stateMap.get("TXNSTATUS") : null;
                    HashMap<Object, Object> stateMap2 = view2.getStateMap();
                    boolean zAreEqual = Intrinsics.areEqual(obj, stateMap2 != null ? stateMap2.get("TXNSTATUS") : null);
                    Properties properties = view.getProperties();
                    if (properties != null) {
                        properties.getCustomType();
                    }
                    HashMap<Object, Object> stateMap3 = view.getStateMap();
                    Object obj2 = stateMap3 != null ? stateMap3.get("TXNSTATUS") : null;
                    view2.getProperties().getCustomType();
                    HashMap<Object, Object> stateMap4 = view2.getStateMap();
                    Object obj3 = stateMap4 != null ? stateMap4.get("TXNSTATUS") : null;
                    Objects.toString(obj2);
                    Objects.toString(obj3);
                    return zAreEqual;
                }
            }
        }
        return super.areItemsTheSame(oldItem, newItem);
    }
}
