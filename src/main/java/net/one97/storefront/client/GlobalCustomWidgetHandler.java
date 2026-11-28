package net.one97.storefront.client;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001JG\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0012H&¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0012H&¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lnet/one97/storefront/client/GlobalCustomWidgetHandler;", "", "Landroid/view/ViewGroup;", "parent", "", "viewType", "", "customType", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "igaHandlerListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "fetchViewHolderFromVertical", "(Landroid/view/ViewGroup;ILjava/lang/String;Landroidx/fragment/app/FragmentManager;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "holder", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "payloads", "", "bindViewHolderFromVertical", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;)V", "oldItem", "newItem", "", "areCustomItemContentSame", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/View;)Z", "getChangePayloadFromVertical", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/View;)Ljava/lang/Object;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface GlobalCustomWidgetHandler {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void bindViewHolderFromVertical(GlobalCustomWidgetHandler globalCustomWidgetHandler, RecyclerView.GMtmhHQ holder, View view, List<Object> payloads) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(payloads, "payloads");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void bindViewHolderFromVertical$default(GlobalCustomWidgetHandler globalCustomWidgetHandler, RecyclerView.GMtmhHQ gMtmhHQ, View view, List list, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindViewHolderFromVertical");
            }
            if ((i10 & 4) != 0) {
                list = new ArrayList();
            }
            globalCustomWidgetHandler.bindViewHolderFromVertical(gMtmhHQ, view, list);
        }
    }

    boolean areCustomItemContentSame(View oldItem, View newItem);

    void bindViewHolderFromVertical(RecyclerView.GMtmhHQ holder, View view, List<Object> payloads);

    RecyclerView.GMtmhHQ fetchViewHolderFromVertical(ViewGroup parent, int viewType, String customType, FragmentManager fragmentManager, IGAHandlerListener igaHandlerListener, CustomAction customAction);

    Object getChangePayloadFromVertical(View oldItem, View newItem);
}
