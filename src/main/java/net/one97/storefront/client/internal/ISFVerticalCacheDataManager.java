package net.one97.storefront.client.internal;

import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J'\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&¢\u0006\u0002\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\fH&J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\fH&J'\u0010\u000f\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&¢\u0006\u0002\u0010\tJ\b\u0010\u0011\u001a\u00020\u0003H&J \u0010\u0011\u001a\u00020\u00032\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0013j\b\u0012\u0004\u0012\u00020\f`\u0014H&¨\u0006\u0015"}, d2 = {"Lnet/one97/storefront/client/internal/ISFVerticalCacheDataManager;", "", "updateVerticalData", "", "listOfVerticalCacheData", "", "Lnet/one97/storefront/client/SFVerticalCacheData;", "fireEventFlux", "", "(Ljava/util/List;Ljava/lang/Boolean;)V", "getVerticalData", "key", "", "getVerticalDataEnum", "Lnet/one97/storefront/client/SFCacheDataType;", "removeData", "listOfKeys", "deleteAllVerticalCache", "excludedKeys", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ISFVerticalCacheDataManager {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void removeData$default(ISFVerticalCacheDataManager iSFVerticalCacheDataManager, List list, Boolean bool, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeData");
            }
            if ((i10 & 2) != 0) {
                bool = Boolean.FALSE;
            }
            iSFVerticalCacheDataManager.removeData(list, bool);
        }

        public static /* synthetic */ void updateVerticalData$default(ISFVerticalCacheDataManager iSFVerticalCacheDataManager, List list, Boolean bool, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateVerticalData");
            }
            if ((i10 & 2) != 0) {
                bool = Boolean.FALSE;
            }
            iSFVerticalCacheDataManager.updateVerticalData(list, bool);
        }
    }

    void deleteAllVerticalCache();

    void deleteAllVerticalCache(HashSet<String> excludedKeys);

    Object getVerticalData(String key);

    SFCacheDataType getVerticalDataEnum(String key);

    void removeData(List<String> listOfKeys, Boolean fireEventFlux);

    void updateVerticalData(List<SFVerticalCacheData> listOfVerticalCacheData, Boolean fireEventFlux);
}
