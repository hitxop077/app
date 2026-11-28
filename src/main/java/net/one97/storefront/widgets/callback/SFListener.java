package net.one97.storefront.widgets.callback;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH'J\u001a\u0010\t\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H&J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u001e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003H&J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\u001e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H&J(\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&¨\u0006\u0018"}, d2 = {"Lnet/one97/storefront/widgets/callback/SFListener;", "", "getModelList", "", "notifyModelListChanged", "", "notifyModelRemoved", "pos", "", "notifyModelRemovedWithModel", "model", "notifyModelChanged", "notifyModelRangeInserted", "positionStart", "payload", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.ACTION_UPDATE_CACHE_HOME, "performModelReplaceWithList", "oldObj", "newObj", "callback", "Ljava/lang/Runnable;", "getAttachedRV", "Landroidx/recyclerview/widget/RecyclerView;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SFListener {
    /* JADX INFO: renamed from: getAttachedRV */
    RecyclerView getRecyclerView();

    List<Object> getModelList();

    void notifyModelChanged(int pos);

    void notifyModelListChanged();

    void notifyModelRangeInserted(int positionStart, List<? extends View> payload);

    @Deprecated(message = "Please Use notifyModelRemovedWithModel(pos: Int,model: Any?)")
    void notifyModelRemoved(int pos);

    void notifyModelRemovedWithModel(int pos, Object model);

    void performModelReplaceWithList(Object oldObj, List<? extends Object> newObj);

    void performModelReplaceWithList(Object oldObj, List<? extends Object> newObj, Runnable callback);

    void updateCache();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void updateCache(SFListener sFListener) {
        }
    }
}
