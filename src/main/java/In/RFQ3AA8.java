package In;

import En.ItemData;
import En.JmXmcSi;
import Fn.SFMiYa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.storefront.utils.SFConstants;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:115:0x0187 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
    
        if (r1.equals("smart-icon-scroll-ticker") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        if (r1.equals(net.one97.storefront.utils.ViewHolderFactory.TYPE_RECO_RECHARGE) == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (r1.equals(net.one97.storefront.utils.ViewHolderFactory.TYPE_CAROUSEL_TICKER) == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        r2 = r18.getItemType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r2 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        if (r2.length() != 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (kotlin.collections.CollectionsKt.contains(In.Bv3FS.eszJ2B0a.eszJ2B0a(), r3) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
    
        if (In.Bv3FS.eszJ2B0a.zDWsfFRp(r1, r18.getDataType()) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
    
        if (r1.equals(net.one97.storefront.utils.ViewHolderFactory.TYPE_SCROLL_REMINDER) == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b8, code lost:
    
        if (r1.equals(net.one97.storefront.utils.ViewHolderFactory.TYPE_CAROUSEL_ICON_4X) == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bb, code lost:
    
        r2 = In.Bv3FS.eszJ2B0a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c7, code lost:
    
        if (kotlin.collections.CollectionsKt.contains(r2.eszJ2B0a(), r3) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d1, code lost:
    
        if (r2.zDWsfFRp(r1, r18.getDataType()) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d3, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d4, code lost:
    
        return false;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean aXYSYCVY(En.JmXmcSi r17, En.ItemData r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: In.RFQ3AA8.aXYSYCVY(En.JmXmcSi, En.GU39Hcg, boolean):boolean");
    }

    public final boolean eszJ2B0a(ItemData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        JsonObject customProperties = item.getCustomProperties();
        JsonElement jsonElement = customProperties != null ? (JsonElement) customProperties.get(SFConstants.IS_CACHE) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        return SFMiYa.eszJ2B0a(jsonPrimitive != null ? jsonPrimitive.dUI84() : null);
    }

    public final boolean eLbhX59K(JmXmcSi jmXmcSi, ItemData itemData) {
        String strELbhX59K = SFMiYa.eLbhX59K(jmXmcSi, qYkcJkCHDCbfS.NkpcYxMlo);
        if (strELbhX59K == null || strELbhX59K.length() == 0) {
            return true;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) strELbhX59K, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        return true ^ CollectionsKt.contains(arrayList, itemData.getCategoryType());
    }
}
