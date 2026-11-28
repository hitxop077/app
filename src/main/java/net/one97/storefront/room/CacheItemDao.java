package net.one97.storefront.room;

import java.util.List;
import kotlin.Metadata;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH'J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H'J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH'J\b\u0010\u000e\u001a\u00020\rH'J\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\tH'J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H'J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H'¨\u0006\u0018"}, d2 = {"Lnet/one97/storefront/room/CacheItemDao;", "Lnet/one97/storefront/room/CacheItemCurdOperation;", "getAllCacheItem", "", "Lnet/one97/storefront/modal/SFCacheItem;", "currentTime", "", "getCacheItemByUniqueId", "uniqueId", "", "insertItem", "sfCacheItem", "deleteByUniqueId", "", "deleteAllItem", "getMaxExpireDate", SFConstants.PAGE_ID, "getMaxExpireDateNull", "deleteExpiredItem", "insertItems", "sfCacheItems", "deleteByItemsByUniqueIds", "", "uniqueIds", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CacheItemDao extends CacheItemCurdOperation {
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

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    SFCacheItem getCacheItemByUniqueId(String uniqueId);

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    List<SFCacheItem> getMaxExpireDate(String pageId);

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    List<SFCacheItem> getMaxExpireDateNull();

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    long insertItem(SFCacheItem sfCacheItem);

    @Override // net.one97.storefront.room.CacheItemCurdOperation
    List<Long> insertItems(List<SFCacheItem> sfCacheItems);
}
