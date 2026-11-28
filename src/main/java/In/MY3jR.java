package In;

import En.ItemData;
import En.JmXmcSi;
import En.SfUiState;
import Fn.SFMiYa;
import Fn.U080F;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final U080F aXYSYCVY(JmXmcSi view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.oyaOvpOs(new ArrayList());
        if (view.getSubViews().size() < 2) {
            return U080F.MY3jR.eszJ2B0a;
        }
        Iterator it2 = view.getSubViews().iterator();
        int i10 = 0;
        int iIntValue = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            }
            int i11 = i10 + 1;
            Integer num = (Integer) VVpVRy.eszJ2B0a.rjljd6i().get(((JmXmcSi) it2.next()).getType());
            iIntValue += num != null ? num.intValue() : 0;
            if (iIntValue == 100) {
                break;
            }
            i10 = i11;
        }
        if (i10 < 0) {
            return U080F.MY3jR.eszJ2B0a;
        }
        view.c1pvtY(CollectionsKt.toMutableList((Collection) view.getSubViews().subList(0, i10 + 1)));
        return new U080F.AAnYcst(view);
    }

    public final U080F eLbhX59K(JmXmcSi view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.oyaOvpOs(new ArrayList());
        return !view.getSubViews().isEmpty() ? new U080F.AAnYcst(view) : U080F.MY3jR.eszJ2B0a;
    }

    public final U080F eszJ2B0a(JmXmcSi view) {
        JmXmcSi jmXmcSi;
        String strELbhX59K;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zAXYSYCVY = SFMiYa.aXYSYCVY(view, SFConstants.FALLBACK_ENABLED);
        view.oyaOvpOs(new ArrayList());
        if (view.getSubViews().isEmpty()) {
            return U080F.MY3jR.eszJ2B0a;
        }
        ArrayList arrayList = new ArrayList();
        int iIntValue = 0;
        for (JmXmcSi jmXmcSi2 : view.getSubViews()) {
            Integer num = (Integer) VVpVRy.eszJ2B0a.zPJpxWz().get(jmXmcSi2.getType());
            iIntValue += num != null ? num.intValue() : 0;
            if (iIntValue > 100) {
                break;
            }
            if (Intrinsics.areEqual(jmXmcSi2.getType(), ViewHolderFactory.TYPE_COMBO_REMINDER) && zAXYSYCVY) {
                List items = jmXmcSi2.getItems();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : items) {
                    if (StringsKt.equals(((ItemData) obj).getItemType(), SFConstants.RECCO_TYPE, true)) {
                        arrayList2.add(obj);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList.add(jmXmcSi2);
                }
            } else {
                arrayList.add(jmXmcSi2);
            }
        }
        if (arrayList.isEmpty()) {
            return U080F.MY3jR.eszJ2B0a;
        }
        view.c1pvtY(arrayList);
        if (arrayList.size() != 1 || !zAXYSYCVY || (strELbhX59K = SFMiYa.eLbhX59K((jmXmcSi = (JmXmcSi) arrayList.get(0)), SFConstants.FALLBACK_TYPE)) == null || strELbhX59K.length() == 0) {
            return new U080F.AAnYcst(view);
        }
        jmXmcSi.eTQUrp(strELbhX59K);
        return new U080F.AAnYcst(jmXmcSi);
    }

    public final void ivfTYNl(JmXmcSi sview) {
        SfUiState uiState;
        SfUiState uiState2;
        Intrinsics.checkNotNullParameter(sview, "sview");
        int iEszJ2B0a = 6 / VVpVRy.eszJ2B0a.eszJ2B0a(sview.getType());
        if (iEszJ2B0a <= 0) {
            return;
        }
        for (int size = sview.getItems().size(); size > 0 && size % iEszJ2B0a != 0; size--) {
            sview.getItems().remove(size - 1);
        }
        List items = sview.getItems();
        int size2 = items.size();
        for (int i10 = 0; i10 < iEszJ2B0a; i10++) {
            ItemData itemData = (ItemData) CollectionsKt.getOrNull(items, i10);
            if (itemData != null && (uiState2 = itemData.getUiState()) != null) {
                uiState2.oZ7qYn(SFConstants.GROUP_START_ITEM, true);
            }
            ItemData itemData2 = (ItemData) CollectionsKt.getOrNull(items, (size2 - 1) - i10);
            if (itemData2 != null && (uiState = itemData2.getUiState()) != null) {
                uiState.oZ7qYn(SFConstants.GROUP_END_ITEM, true);
            }
        }
    }

    public final U080F zDWsfFRp(JmXmcSi view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.oyaOvpOs(new ArrayList());
        if (!view.getSubViews().isEmpty()) {
            int i10 = 0;
            for (Object obj : view.getSubViews()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JmXmcSi jmXmcSi = (JmXmcSi) obj;
                if (!jmXmcSi.getItems().isEmpty()) {
                    eszJ2B0a.ivfTYNl(jmXmcSi);
                    int i12 = 0;
                    for (Object obj2 : jmXmcSi.getItems()) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ItemData itemData = (ItemData) obj2;
                        itemData.getUiState().osx7Pl0E(SFConstants.COMBO_SUBVIEW_ITEM_INDEX, i12);
                        itemData.getUiState().osx7Pl0E(SFConstants.COMBO_SUBVIEW_INDEX, i10);
                        view.getItems().add(itemData);
                        i12 = i13;
                    }
                }
                i10 = i11;
            }
            if (!view.getItems().isEmpty()) {
                return new U080F.AAnYcst(view);
            }
        }
        return U080F.MY3jR.eszJ2B0a;
    }
}
