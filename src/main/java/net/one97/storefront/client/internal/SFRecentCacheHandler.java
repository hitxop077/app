package net.one97.storefront.client.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.constant.SFCacheOperation;
import net.one97.storefront.modal.HighOperationClassModelV2;
import net.one97.storefront.modal.SFRecentCacheItem;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tJ\"\u0010\u000b\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lnet/one97/storefront/client/internal/SFRecentCacheHandler;", "", "container", "Lnet/one97/storefront/client/internal/SFContainerImpl;", "<init>", "(Lnet/one97/storefront/client/internal/SFContainerImpl;)V", "refreshSfProgressWidgetLocal", "", SFConstants.PAGE_ID, "", "data", "handleRecentCacheItem", "", "dataModel", "Lnet/one97/storefront/modal/HighOperationClassModelV2;", "sfRecentCacheItem", "Lnet/one97/storefront/modal/SFRecentCacheItem;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFRecentCacheHandler {
    public static final int $stable = 8;
    private final SFContainerImpl container;

    public SFRecentCacheHandler(SFContainerImpl container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.container = container;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r26) == false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v16, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v52, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27, types: [int] */
    /* JADX WARN: Type inference failed for: r9v56 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean handleRecentCacheItem(java.lang.String r26, net.one97.storefront.modal.HighOperationClassModelV2 r27, net.one97.storefront.modal.SFRecentCacheItem r28) {
        /*
            Method dump skipped, instruction units count: 1329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.client.internal.SFRecentCacheHandler.handleRecentCacheItem(java.lang.String, net.one97.storefront.modal.HighOperationClassModelV2, net.one97.storefront.modal.SFRecentCacheItem):boolean");
    }

    public final void refreshSfProgressWidgetLocal(String pageId, String data) {
        boolean zHandleRecentCacheItem;
        List<String> listEmptyList;
        List<String> itemUniqueIds;
        LogUtils.d("Continue_where", "in container refreshSfProgressWidgetLocal");
        HighOperationClassModelV2 highOperationClassModelV2 = (HighOperationClassModelV2) SFGsonUtils.getPojo$default(SFGsonUtils.INSTANCE, data, HighOperationClassModelV2.class, false, 4, null);
        Objects.toString(highOperationClassModelV2 != null ? highOperationClassModelV2.getItemUniqueIds() : null);
        List listFilterNotNull = CollectionsKt.filterNotNull(new ArrayList(SFRecentVerticalCacheManager.INSTANCE.getSfRecentCacheDataList()));
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listFilterNotNull.iterator();
        while (true) {
            zHandleRecentCacheItem = true;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            SFRecentCacheItem sFRecentCacheItem = (SFRecentCacheItem) next;
            if (highOperationClassModelV2 != null && (itemUniqueIds = highOperationClassModelV2.getItemUniqueIds()) != null && itemUniqueIds.contains(sFRecentCacheItem.getUniqueId())) {
                arrayList.add(next);
            }
        }
        LogUtils.d("Continue_where", "in container refreshSfProgressWidgetLocal matchingCacheItems size " + arrayList.size() + " , " + arrayList + " ");
        Iterator it3 = CollectionsKt.reversed(arrayList).iterator();
        while (it3.hasNext()) {
            zHandleRecentCacheItem = handleRecentCacheItem(pageId, highOperationClassModelV2, (SFRecentCacheItem) it3.next());
        }
        if (highOperationClassModelV2 == null || SFCacheOperation.DELETE.getValue() != highOperationClassModelV2.getOperation() || !zHandleRecentCacheItem) {
            LogUtils.d("Continue_where", "in container refreshSfProgressWidgetLocal Not deleting operation or result = " + zHandleRecentCacheItem + " is failure,");
            return;
        }
        if (highOperationClassModelV2 == null || (listEmptyList = highOperationClassModelV2.getItemUniqueIds()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList<SFRecentCacheItem> sfRecentCacheDataList = SFRecentVerticalCacheManager.INSTANCE.getSfRecentCacheDataList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : sfRecentCacheDataList) {
            if (!listEmptyList.contains(((SFRecentCacheItem) obj).getUniqueId())) {
                arrayList2.add(obj);
            }
        }
        SFRecentVerticalCacheManager.Companion companion = SFRecentVerticalCacheManager.INSTANCE;
        LogUtils.d("Continue_where", "in container refreshSfProgressWidgetLocal deleting operation, current list  =  " + companion.getSfRecentCacheDataList() + " ,  modified list " + arrayList2);
        companion.setSfRecentCacheDataList(new ArrayList<>(arrayList2));
        LogUtils.d("Continue_where", "in container refreshSfProgressWidgetLocal deleting operation, after modification list  =  " + companion.getSfRecentCacheDataList());
    }
}
