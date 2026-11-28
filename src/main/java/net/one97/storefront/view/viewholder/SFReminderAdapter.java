package net.one97.storefront.view.viewholder;

import java.util.List;
import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.actions.SmartRemainderListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFReminderAdapter;", "", "helper", "Lnet/one97/storefront/view/actions/SmartRemainderListener;", "getHelper", "()Lnet/one97/storefront/view/actions/SmartRemainderListener;", "setHelper", "(Lnet/one97/storefront/view/actions/SmartRemainderListener;)V", "updateAdapterWithItems", "", "list", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "getAdapterItems", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SFReminderAdapter {
    List<Item> getAdapterItems();

    SmartRemainderListener getHelper();

    void setHelper(SmartRemainderListener smartRemainderListener);

    void updateAdapterWithItems(List<? extends Item> list);
}
