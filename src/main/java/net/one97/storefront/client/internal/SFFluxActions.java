package net.one97.storefront.client.internal;

import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\n\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u000b\u001a\u00020\u0007H&J\b\u0010\f\u001a\u00020\u0007H&J\u001c\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u0010\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0011\u001a\u00020\u0007H&¨\u0006\u0012"}, d2 = {"Lnet/one97/storefront/client/internal/SFFluxActions;", "Lnet/one97/storefront/client/internal/BaseFluxAction;", "refreshClientStorefront", "", Item.KEY_TAG, "", "refreshSfLocalWidget", "", SFConstants.PAGE_ID, "data", "refreshShortcutLocal", "resetSfWidgetState", "resetWalkthorugh", "refreshWidgetLocally", "viewTag", "itemTag", "refreshSfProgressWidgetLocal", "makeStorefrontApiCall", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SFFluxActions extends BaseFluxAction {
    void makeStorefrontApiCall();

    boolean refreshClientStorefront(String tag);

    void refreshSfLocalWidget(String pageId, String data);

    void refreshSfProgressWidgetLocal(String pageId, String data);

    void refreshShortcutLocal(String pageId, String data);

    void refreshWidgetLocally(String viewTag, String itemTag);

    void resetSfWidgetState();

    void resetWalkthorugh();
}
