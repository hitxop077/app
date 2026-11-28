package net.one97.storefront.widgets.component.smarticongrid;

import android.content.Context;
import android.text.TextUtils;
import java.util.List;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.utils.GAUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/GTMDataController;", "", "<init>", "()V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GTMDataController {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jr\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\fJ4\u0010\u0012\u001a\u00020\u00132\u0018\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0006¨\u0006\u0019"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/GTMDataController$Companion;", "", "<init>", "()V", "getMappedItemsForGA", "Ljava/util/TreeMap;", "", "itemId", "name", "gaCategory", GAUtil.CREATIVE, "position", "", SFMiYa.EXTRA_LAYOUT_TYPE, "promoWidgetPos", "containerInstanceID", "label", "itemListSize", "addToQueue", "", "maps", "", "context", "Landroid/content/Context;", "promotionName", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void addToQueue$default(Companion companion, List list, Context context, String str, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str = "";
            }
            companion.addToQueue(list, context, str);
        }

        public final void addToQueue(List<TreeMap<String, String>> maps, Context context, String promotionName) {
            Intrinsics.checkNotNullParameter(maps, "maps");
            Intrinsics.checkNotNullParameter(promotionName, "promotionName");
            if (SFArtifact.isSFListenerAvailable()) {
                SFArtifact.getInstance().getCommunicationListener().addEventToQueue(context, maps, promotionName);
            }
        }

        public final TreeMap<String, String> getMappedItemsForGA(String itemId, String name, String gaCategory, String creative, int position, String layoutType, int promoWidgetPos, String containerInstanceID, String label, int itemListSize) {
            String str;
            TreeMap<String, String> treeMap = new TreeMap<>();
            if (itemId == null) {
                itemId = "";
            }
            treeMap.put("id", itemId);
            if (TextUtils.isEmpty(layoutType)) {
                if (name == null) {
                    name = "";
                }
            } else if (name == null) {
                name = "_" + layoutType;
            }
            treeMap.put("name", name);
            if (!TextUtils.isEmpty(gaCategory)) {
                creative = gaCategory + "/" + creative;
            } else if (creative == null) {
                creative = "";
            }
            treeMap.put(GAUtil.CREATIVE, creative);
            if (promoWidgetPos == -1) {
                str = "slot_" + (position + 1);
            } else {
                str = "slot_" + (position + 1) + "_" + promoWidgetPos + "_" + itemListSize;
            }
            treeMap.put("position", str);
            if (!TextUtils.isEmpty(containerInstanceID)) {
                if (containerInstanceID == null) {
                    containerInstanceID = "";
                }
                treeMap.put("dimension40", containerInstanceID);
            }
            if (!TextUtils.isEmpty(label)) {
                if (label == null) {
                    label = "";
                }
                treeMap.put("label", label);
            }
            return treeMap;
        }

        private Companion() {
        }
    }
}
