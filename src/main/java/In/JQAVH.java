package In;

import En.ItemData;
import En.JmXmcSi;
import Gn.Gyx10a;
import Gn.SFMiYa;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.SFSmartStatusTi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public final boolean aXYSYCVY(JmXmcSi parent, JmXmcSi sub, Gyx10a verticalData, SFMiYa reco, long j10, boolean z10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(verticalData, "verticalData");
        Intrinsics.checkNotNullParameter(reco, "reco");
        if (!parent.getUiState().eLbhX59K(SFConstants.SHOULD_SKIP_VKEYS_FORMATTING) && !Fn.Lx1jI.eszJ2B0a.eszJ2B0a(sub.getPropertiesMap(), verticalData)) {
            return false;
        }
        if (z10 && AAnYcst.eszJ2B0a.aXYSYCVY(Fn.SFMiYa.eLbhX59K(sub, "expiry"), j10)) {
            return false;
        }
        int size = sub.getItems().size();
        String storefrontUiType = parent.getStorefrontUiType();
        String type = parent.getType();
        if (Intrinsics.areEqual(type, ViewHolderFactory.TYPE_COMBO_CAROUSEL)) {
            return size > 0 && CollectionsKt.contains(VVpVRy.eszJ2B0a.aXYSYCVY(), sub.getType());
        }
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        if (CollectionsKt.contains(bv3FS.aXYSYCVY(), type)) {
            return size > 0 && ((Intrinsics.areEqual(SFConstants.HEADER_4XN, sub.getType()) && Intrinsics.areEqual(storefrontUiType, "v2")) || ((Intrinsics.areEqual("smart-icon-scroll-ticker", sub.getType()) && Intrinsics.areEqual(storefrontUiType, "v1")) || ((Intrinsics.areEqual(ViewHolderFactory.SMART_ICON_TICKER, sub.getType()) && Intrinsics.areEqual(storefrontUiType, "v1")) || CollectionsKt.contains(bv3FS.eLbhX59K(), sub.getType()))));
        }
        if (Intrinsics.areEqual(type, ViewHolderFactory.TYPE_CAROUSEL_TICKER) || Intrinsics.areEqual(type, ViewHolderFactory.TYPE_CAROUSEL_4)) {
            return size > 0 && ((Intrinsics.areEqual("smart-icon-scroll-ticker", sub.getType()) && Intrinsics.areEqual(storefrontUiType, "v1")) || ((Intrinsics.areEqual(ViewHolderFactory.SMART_ICON_TICKER, sub.getType()) && Intrinsics.areEqual(storefrontUiType, "v1")) || CollectionsKt.contains(bv3FS.eLbhX59K(), sub.getType())));
        }
        if (Intrinsics.areEqual(type, ViewHolderFactory.TYPE_COMBO_STATIC)) {
            if (size <= 0) {
                return false;
            }
            VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
            if (vVpVRy.zPJpxWz().containsKey(ViewHolderFactory.TYPE_COMBO_REMINDER) && StringsKt.equals(ViewHolderFactory.TYPE_COMBO_REMINDER, sub.getType(), true)) {
                return !reco.eszJ2B0a(sub.getItems()).isEmpty();
            }
            return vVpVRy.zPJpxWz().containsKey(sub.getType());
        }
        if (Intrinsics.areEqual(type, ViewHolderFactory.TYPE_COMBO_TABLE)) {
            if (size <= 0 || !CollectionsKt.contains(VVpVRy.eszJ2B0a.eLbhX59K(), sub.getType())) {
                return false;
            }
            if (Intrinsics.areEqual(ViewHolderFactory.TYPE_COMBO_TABLE_LIST_TI, sub.getType())) {
                return eszJ2B0a(sub.getItems(), reco);
            }
            return true;
        }
        if (Intrinsics.areEqual(type, ViewHolderFactory.TYPE_COMBO_STATIC_V2)) {
            return size > 0 && VVpVRy.eszJ2B0a.rjljd6i().containsKey(sub.getType());
        }
        if (Intrinsics.areEqual(type, ViewHolderFactory.TYPE_COMBO_VERTICAL)) {
            return size > 0 && CollectionsKt.contains(VVpVRy.eszJ2B0a.ivfTYNl(), sub.getType());
        }
        if (Intrinsics.areEqual(type, ViewHolderFactory.TYPE_SMART_STATUS_TI)) {
            return size > 0 && (Intrinsics.areEqual(SFSmartStatusTi.TYPE_SUBVIEW_SMART_STATUS_TI, sub.getType()) || CollectionsKt.contains(bv3FS.eLbhX59K(), sub.getType()));
        }
        if (Intrinsics.areEqual(type, ViewHolderFactory.TYPE_SMART_GRID_2XN)) {
            return sub.getItems().size() >= 2;
        }
        if (Intrinsics.areEqual(type, ViewHolderFactory.TYPE_SMART_CAROUSEL_CARD_2XN)) {
            return size > 0 && StringsKt.equals(ViewHolderFactory.TYPE_CARD_2XN_SUBVIEW, sub.getType(), true);
        }
        return size > 0 && CollectionsKt.contains(bv3FS.eLbhX59K(), sub.getType());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c A[RETURN] */
    public final boolean eszJ2B0a(List list, SFMiYa sFMiYa) {
        List list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (StringsKt.equals(((ItemData) it2.next()).getItemType(), SFConstants.RECCO_TYPE, true)) {
                }
            }
            if (!sFMiYa.eszJ2B0a(list).isEmpty()) {
                return false;
            }
        } else if (!sFMiYa.eszJ2B0a(list).isEmpty()) {
            return false;
        }
        return true;
    }
}
