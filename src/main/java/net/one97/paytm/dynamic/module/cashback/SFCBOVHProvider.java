package net.one97.paytm.dynamic.module.cashback;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.vipcashback.adapter.RNKsLmd;
import net.one97.storefront.client.GlobalCustomWidgetHandler;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/dynamic/module/cashback/SFCBOVHProvider;", "Lnet/one97/storefront/client/GlobalCustomWidgetHandler;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "", "customType", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "igaHandlerListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "fetchViewHolderFromVertical", "(Landroid/view/ViewGroup;ILjava/lang/String;Landroidx/fragment/app/FragmentManager;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/storefront/modal/sfcommon/View;", "oldItem", "newItem", "", "areCustomItemContentSame", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/View;)Z", "", "getChangePayloadFromVertical", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/View;)Ljava/lang/Object;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFCBOVHProvider implements GlobalCustomWidgetHandler {
    public static final int $stable = 0;

    @Override // net.one97.storefront.client.GlobalCustomWidgetHandler
    public boolean areCustomItemContentSame(View oldItem, View newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return false;
    }

    @Override // net.one97.storefront.client.GlobalCustomWidgetHandler
    public void bindViewHolderFromVertical(RecyclerView.GMtmhHQ gMtmhHQ, View view, List<Object> list) {
        GlobalCustomWidgetHandler.DefaultImpls.bindViewHolderFromVertical(this, gMtmhHQ, view, list);
    }

    @Override // net.one97.storefront.client.GlobalCustomWidgetHandler
    public RecyclerView.GMtmhHQ fetchViewHolderFromVertical(ViewGroup parent, int viewType, String customType, FragmentManager fragmentManager, IGAHandlerListener igaHandlerListener, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return RNKsLmd.qLTwSRg.eszJ2B0a(parent, igaHandlerListener, customAction);
    }

    @Override // net.one97.storefront.client.GlobalCustomWidgetHandler
    public Object getChangePayloadFromVertical(View oldItem, View newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return null;
    }
}
