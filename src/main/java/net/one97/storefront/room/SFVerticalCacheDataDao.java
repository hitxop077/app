package net.one97.storefront.room;

import java.util.List;
import kotlin.Metadata;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H'J\b\u0010\b\u001a\u00020\tH'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH'¨\u0006\u000e"}, d2 = {"Lnet/one97/storefront/room/SFVerticalCacheDataDao;", "", "getAllItems", "", "Lnet/one97/storefront/client/SFVerticalCacheData;", "insertData", "", TooltipItemAddressModel.TYPE_ITEM, "deleteAllItem", "", "deleteItemForKey", "", "dataKey", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SFVerticalCacheDataDao {
    void deleteAllItem();

    int deleteItemForKey(String dataKey);

    List<SFVerticalCacheData> getAllItems();

    long insertData(SFVerticalCacheData item);
}
