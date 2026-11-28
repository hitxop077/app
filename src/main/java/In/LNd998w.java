package In;

import En.ItemData;
import En.JmXmcSi;
import En.MetaLayoutData;
import En.VI3TfJlk;
import Fn.SFMiYa;
import Fn.U080F;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final U080F aXYSYCVY(JmXmcSi view, Map oldViewsById) {
        String imageUrl;
        JmXmcSi jmXmcSi;
        List items;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(oldViewsById, "oldViewsById");
        ItemData itemData = (ItemData) CollectionsKt.firstOrNull(view.getItems());
        if (itemData == null || (imageUrl = itemData.getImageUrl()) == null || imageUrl.length() == 0) {
            return U080F.MY3jR.eszJ2B0a;
        }
        String videoUrl = itemData.getVideoUrl();
        if (videoUrl != null && videoUrl.length() != 0) {
            Long id2 = view.getId();
            ItemData itemData2 = (id2 == null || (jmXmcSi = (JmXmcSi) oldViewsById.get(Long.valueOf(id2.longValue()))) == null || (items = jmXmcSi.getItems()) == null) ? null : (ItemData) CollectionsKt.firstOrNull(items);
            if (itemData2 == null) {
                Lx1jI.eszJ2B0a.aXYSYCVY(itemData);
            } else {
                Lx1jI.eszJ2B0a.eszJ2B0a(itemData2, itemData);
            }
        }
        return new U080F.AAnYcst(view);
    }

    public final void dUI84(JmXmcSi view) {
        String imageUrl;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getItems().isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (ItemData itemData : view.getItems()) {
            String videoUrl = itemData.getVideoUrl();
            if (videoUrl != null && videoUrl.length() != 0 && (imageUrl = itemData.getImageUrl()) != null && imageUrl.length() != 0) {
                if (z10) {
                    arrayList.add(itemData);
                } else {
                    z10 = true;
                }
            }
        }
        view.getItems().removeAll(arrayList);
    }

    public final U080F eLbhX59K(JmXmcSi view, Gn.U080F host, VI3TfJlk platform) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(platform, "platform");
        boolean zOsx7Pl0E = platform.osx7Pl0E();
        List listEszJ2B0a = host.osx7Pl0E().eszJ2B0a(view.getItems());
        boolean z10 = StringsKt.equals(view.getType(), ViewHolderFactory.TYPE_SCROLL_REMINDER, true) && oZ7qYn(listEszJ2B0a) && !rjljd6i(view, zOsx7Pl0E);
        if (zOsx7Pl0E && z10) {
            return new U080F.AAnYcst(view);
        }
        if (zOsx7Pl0E) {
            return U080F.MY3jR.eszJ2B0a;
        }
        boolean zELbhX59K = view.getUiState().eLbhX59K("require_external_items");
        if (listEszJ2B0a.isEmpty() && !zELbhX59K) {
            return platform.dUI84() ? new U080F.AAnYcst(view) : U080F.MY3jR.eszJ2B0a;
        }
        List items = view.getItems();
        if (zELbhX59K && host.osx7Pl0E().aXYSYCVY(view)) {
            Gn.LNd998w lNd998wZDWsfFRp = host.zDWsfFRp();
            Long id2 = view.getId();
            List listAXYSYCVY = lNd998wZDWsfFRp.aXYSYCVY(id2 != null ? id2.toString() : null);
            if (listAXYSYCVY != null) {
                view.getUiState().rjljd6i("require_external_items");
                items = host.zDWsfFRp().eszJ2B0a(view.getItems(), listAXYSYCVY);
            }
        }
        view.oyaOvpOs(CollectionsKt.toMutableList((Collection) host.osx7Pl0E().eLbhX59K(items, view.getExternalConfig())));
        return new U080F.AAnYcst(view);
    }

    public final U080F eszJ2B0a(JmXmcSi view, String str, Map oldViewsById) {
        Float aspectRatio;
        String imageUrl;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(oldViewsById, "oldViewsById");
        N1vNRFSd.aXYSYCVY(view.getUiState(), "orientation", str);
        if (StringsKt.equals(view.getType(), "banner-curtain", true)) {
            MetaLayoutData metaLayout = view.getMetaLayout();
            if (metaLayout == null) {
                MetaLayoutData metaLayoutData = new MetaLayoutData((String) null, (String) null, (String) null, (Float) null, (Boolean) null, (String) null, (JsonElement) null, 127, (DefaultConstructorMarker) null);
                view.n84TFkA9(metaLayoutData);
                metaLayout = metaLayoutData;
            }
            Float aspectRatio2 = metaLayout.getAspectRatio();
            if (aspectRatio2 == null || aspectRatio2.floatValue() <= 0.0f) {
                metaLayout.eLbhX59K(Float.valueOf(1.0f));
            }
            dUI84(view);
            List<ItemData> items = view.getItems();
            if (!(items instanceof Collection) || !items.isEmpty()) {
                for (ItemData itemData : items) {
                    String videoUrl = itemData.getVideoUrl();
                    if (videoUrl != null && videoUrl.length() != 0 && (imageUrl = itemData.getImageUrl()) != null && imageUrl.length() != 0) {
                        osx7Pl0E(view, oldViewsById);
                        break;
                    }
                }
            }
        }
        MetaLayoutData metaLayout2 = view.getMetaLayout();
        return (metaLayout2 == null || (aspectRatio = metaLayout2.getAspectRatio()) == null || aspectRatio.floatValue() <= 0.0f) ? U080F.MY3jR.eszJ2B0a : new U080F.AAnYcst(view);
    }

    public final U080F ivfTYNl(JmXmcSi view, Gn.U080F host, VI3TfJlk platform) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return (!host.osx7Pl0E().eszJ2B0a(view.getItems()).isEmpty() || platform.dUI84()) ? new U080F.AAnYcst(view) : U080F.MY3jR.eszJ2B0a;
    }

    public final boolean oZ7qYn(List list) {
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            JsonObject customProperties = ((ItemData) it2.next()).getCustomProperties();
            JsonElement jsonElement = customProperties != null ? (JsonElement) customProperties.get(SFConstants.IS_CACHE) : null;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (SFMiYa.eszJ2B0a(jsonPrimitive != null ? jsonPrimitive.dUI84() : null)) {
                return true;
            }
        }
        return false;
    }

    public final void osx7Pl0E(JmXmcSi jmXmcSi, Map map) {
        List<ItemData> items;
        String itemId;
        Long id2 = jmXmcSi.getId();
        JmXmcSi jmXmcSi2 = id2 != null ? (JmXmcSi) map.get(Long.valueOf(id2.longValue())) : null;
        HashMap map2 = new HashMap();
        if (jmXmcSi2 != null && (items = jmXmcSi2.getItems()) != null) {
            for (ItemData itemData : items) {
                String videoUrl = itemData.getVideoUrl();
                if (videoUrl != null && videoUrl.length() != 0 && (itemId = itemData.getItemId()) != null && itemId.length() != 0) {
                    String itemId2 = itemData.getItemId();
                    Intrinsics.checkNotNull(itemId2);
                    map2.put(itemId2, itemData);
                }
            }
        }
        for (ItemData itemData2 : jmXmcSi.getItems()) {
            String videoUrl2 = itemData2.getVideoUrl();
            if (videoUrl2 != null && videoUrl2.length() != 0) {
                String itemId3 = itemData2.getItemId();
                ItemData itemData3 = itemId3 != null ? (ItemData) map2.get(itemId3) : null;
                if (itemData3 != null) {
                    Lx1jI.eszJ2B0a.eszJ2B0a(itemData3, itemData2);
                } else {
                    Lx1jI.eszJ2B0a.aXYSYCVY(itemData2);
                }
            }
        }
    }

    public final boolean rjljd6i(JmXmcSi jmXmcSi, boolean z10) {
        if (z10) {
            return SFMiYa.aXYSYCVY(jmXmcSi, SFConstants.IGNORE_CACHE_CONFIG);
        }
        return false;
    }

    public final U080F zDWsfFRp(JmXmcSi view, Gn.U080F host) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(host, "host");
        return host.aXYSYCVY().isSFToggleWidgetSupported() ? new U080F.AAnYcst(view) : U080F.MY3jR.eszJ2B0a;
    }
}
