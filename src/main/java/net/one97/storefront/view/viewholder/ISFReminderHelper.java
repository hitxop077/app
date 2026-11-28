package net.one97.storefront.view.viewholder;

import java.util.ArrayList;
import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010"}, d2 = {"Lnet/one97/storefront/view/viewholder/ISFReminderHelper;", "", "updateView", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "isReminderListEmpty", "", "getFilteredReminderItems", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "cleanup", "registerAdapter", "adapter", "Lnet/one97/storefront/view/viewholder/SFReminderAdapter;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ISFReminderHelper {
    void cleanup();

    ArrayList<Item> getFilteredReminderItems();

    boolean isReminderListEmpty();

    void registerAdapter(SFReminderAdapter adapter);

    void updateView(View view);
}
