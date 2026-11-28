package net.one97.storefront.room;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.TimeUtils;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.modal.SFRecentCacheItem;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H'J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH'J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H'J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH'J\b\u0010\u000e\u001a\u00020\rH'J\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0005\u001a\u00020\u0006H'J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H'J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H'J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u0003H\u0016J\"\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\tH'J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0018\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0016J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180\u0003H\u0016¨\u0006#"}, d2 = {"Lnet/one97/storefront/room/SFRecentCacheItemDao;", "Lnet/one97/storefront/room/CacheItemCurdOperation;", "getAllSFRecentCacheItems", "", "Lnet/one97/storefront/modal/SFRecentCacheItem;", "currentTime", "", "getSFRecentCacheItemByUniqueId", "uniqueId", "", "insertSFRecentCacheItem", TooltipItemAddressModel.TYPE_ITEM, "deleteByUniqueId", "", "deleteAllItem", "getAllSFRecentCacheItemsByPageId", SFConstants.PAGE_ID, "deleteExpiredItem", "insertSFRecentCacheItems", "items", "deleteByItemsByUniqueIds", "", "uniqueIds", "getAllCacheItem", "Lnet/one97/storefront/modal/SFCacheItem;", "getCacheItemByUniqueId", "insertItem", "sfCacheItem", "insertItems", "sfCacheItems", "getAllCacheItemByPageId", "getMaxExpireDateItems", "getMaxExpireDateNullItems", "getMaxExpireDate", "getMaxExpireDateNull", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SFRecentCacheItemDao extends CacheItemCurdOperation {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static List<SFCacheItem> getAllCacheItem(SFRecentCacheItemDao sFRecentCacheItemDao, long j10) {
            List<SFRecentCacheItem> allSFRecentCacheItems = sFRecentCacheItemDao.getAllSFRecentCacheItems(j10);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(allSFRecentCacheItems, 10));
            Iterator<T> it2 = allSFRecentCacheItems.iterator();
            while (it2.hasNext()) {
                arrayList.add(((SFRecentCacheItem) it2.next()).toSFCacheItem());
            }
            return arrayList;
        }

        public static List<SFCacheItem> getAllCacheItemByPageId(SFRecentCacheItemDao sFRecentCacheItemDao, String str, long j10) {
            List<SFRecentCacheItem> allSFRecentCacheItemsByPageId = sFRecentCacheItemDao.getAllSFRecentCacheItemsByPageId(str, j10);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(allSFRecentCacheItemsByPageId, 10));
            Iterator<T> it2 = allSFRecentCacheItemsByPageId.iterator();
            while (it2.hasNext()) {
                arrayList.add(((SFRecentCacheItem) it2.next()).toSFCacheItem());
            }
            return arrayList;
        }

        public static /* synthetic */ List getAllCacheItemByPageId$default(SFRecentCacheItemDao sFRecentCacheItemDao, String str, long j10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAllCacheItemByPageId");
            }
            if ((i10 & 2) != 0) {
                j10 = TimeUtils.getPaytmTrueTime().longValue();
            }
            return sFRecentCacheItemDao.getAllCacheItemByPageId(str, j10);
        }

        public static /* synthetic */ List getAllSFRecentCacheItems$default(SFRecentCacheItemDao sFRecentCacheItemDao, long j10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAllSFRecentCacheItems");
            }
            if ((i10 & 1) != 0) {
                j10 = TimeUtils.getPaytmTrueTime().longValue();
            }
            return sFRecentCacheItemDao.getAllSFRecentCacheItems(j10);
        }

        public static /* synthetic */ List getAllSFRecentCacheItemsByPageId$default(SFRecentCacheItemDao sFRecentCacheItemDao, String str, long j10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAllSFRecentCacheItemsByPageId");
            }
            if ((i10 & 2) != 0) {
                j10 = TimeUtils.getPaytmTrueTime().longValue();
            }
            return sFRecentCacheItemDao.getAllSFRecentCacheItemsByPageId(str, j10);
        }

        public static SFCacheItem getCacheItemByUniqueId(SFRecentCacheItemDao sFRecentCacheItemDao, String uniqueId) {
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            SFRecentCacheItem sFRecentCacheItemByUniqueId = sFRecentCacheItemDao.getSFRecentCacheItemByUniqueId(uniqueId);
            if (sFRecentCacheItemByUniqueId != null) {
                return sFRecentCacheItemByUniqueId.toSFCacheItem();
            }
            return null;
        }

        public static List<SFCacheItem> getMaxExpireDate(SFRecentCacheItemDao sFRecentCacheItemDao, String str) {
            List<SFRecentCacheItem> maxExpireDateItems = sFRecentCacheItemDao.getMaxExpireDateItems(str);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(maxExpireDateItems, 10));
            Iterator<T> it2 = maxExpireDateItems.iterator();
            while (it2.hasNext()) {
                arrayList.add(((SFRecentCacheItem) it2.next()).toSFCacheItem());
            }
            return arrayList;
        }

        public static List<SFCacheItem> getMaxExpireDateNull(SFRecentCacheItemDao sFRecentCacheItemDao) {
            List<SFRecentCacheItem> maxExpireDateNullItems = sFRecentCacheItemDao.getMaxExpireDateNullItems();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(maxExpireDateNullItems, 10));
            Iterator<T> it2 = maxExpireDateNullItems.iterator();
            while (it2.hasNext()) {
                arrayList.add(((SFRecentCacheItem) it2.next()).toSFCacheItem());
            }
            return arrayList;
        }

        public static long insertItem(SFRecentCacheItemDao sFRecentCacheItemDao, SFCacheItem sfCacheItem) {
            Intrinsics.checkNotNullParameter(sfCacheItem, "sfCacheItem");
            return sFRecentCacheItemDao.insertSFRecentCacheItem(new SFRecentCacheItem(sfCacheItem));
        }

        public static List<Long> insertItems(SFRecentCacheItemDao sFRecentCacheItemDao, List<SFCacheItem> sfCacheItems) {
            Intrinsics.checkNotNullParameter(sfCacheItems, "sfCacheItems");
            List<SFCacheItem> list = sfCacheItems;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(new SFRecentCacheItem((SFCacheItem) it2.next()));
            }
            return sFRecentCacheItemDao.insertSFRecentCacheItems(arrayList);
        }
    }

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    void deleteAllItem();

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    int deleteByItemsByUniqueIds(List<String> uniqueIds);

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    void deleteByUniqueId(String uniqueId);

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    void deleteExpiredItem(long currentTime);

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    List<SFCacheItem> getAllCacheItem(long currentTime);

    List<SFCacheItem> getAllCacheItemByPageId(String pageId, long currentTime);

    List<SFRecentCacheItem> getAllSFRecentCacheItems(long currentTime);

    List<SFRecentCacheItem> getAllSFRecentCacheItemsByPageId(String pageId, long currentTime);

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    SFCacheItem getCacheItemByUniqueId(String uniqueId);

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    List<SFCacheItem> getMaxExpireDate(String pageId);

    List<SFRecentCacheItem> getMaxExpireDateItems(String pageId);

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    List<SFCacheItem> getMaxExpireDateNull();

    List<SFRecentCacheItem> getMaxExpireDateNullItems();

    SFRecentCacheItem getSFRecentCacheItemByUniqueId(String uniqueId);

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    long insertItem(SFCacheItem sfCacheItem);

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    List<Long> insertItems(List<SFCacheItem> sfCacheItems);

    long insertSFRecentCacheItem(SFRecentCacheItem item);

    List<Long> insertSFRecentCacheItems(List<SFRecentCacheItem> items);
}
