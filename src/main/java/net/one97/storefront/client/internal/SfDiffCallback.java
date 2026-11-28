package net.one97.storefront.client.internal;

import android.os.Bundle;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.client.GlobalCustomWidgetHandler;
import net.one97.storefront.client.SFRVHybridAdapterKt;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\fJ!\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017RB\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018j\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0019`\u001a8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lnet/one97/storefront/client/internal/SfDiffCallback;", "Landroidx/recyclerview/widget/JQAVH$XbU7b;", "", "<init>", "()V", "Lnet/one97/storefront/modal/sfcommon/View;", "oldItem", "newItem", "", "areSFViewSame", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/View;)Z", "areItemsTheSame", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "areContentsTheSame", "areCustomItemSame", "areCustomItemContentSame", "getChangePayload", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "getChangePayloadFromVertical", "", "msg", "", "logD", "(Ljava/lang/String;)V", "Ljava/util/HashMap;", "Lnet/one97/storefront/client/GlobalCustomWidgetHandler;", "Lkotlin/collections/HashMap;", "globalCustomWidgetRegistryMap", "Ljava/util/HashMap;", "getGlobalCustomWidgetRegistryMap", "()Ljava/util/HashMap;", "setGlobalCustomWidgetRegistryMap", "(Ljava/util/HashMap;)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SfDiffCallback extends androidx.recyclerview.widget.JQAVH.XbU7b {
    public static final int $stable = 8;
    public HashMap<String, GlobalCustomWidgetHandler> globalCustomWidgetRegistryMap;

    private final boolean areSFViewSame(View oldItem, View newItem) {
        return SFUtils.areItemsSame$storefront_release(oldItem, newItem);
    }

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    public boolean areContentsTheSame(Object oldItem, Object newItem) {
        GlobalCustomWidgetHandler globalCustomWidgetHandler;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        boolean z10 = oldItem instanceof View;
        if (z10 && (newItem instanceof View)) {
            View view = (View) oldItem;
            if (SFRVHybridAdapterKt.isGlobalCustomWidget(view)) {
                View view2 = (View) newItem;
                if (SFRVHybridAdapterKt.isGlobalCustomWidget(view2)) {
                    return (this.globalCustomWidgetRegistryMap == null || (globalCustomWidgetHandler = getGlobalCustomWidgetRegistryMap().get(view.getPropertiesMap().getString("custom_type"))) == null || !globalCustomWidgetHandler.areCustomItemContentSame(view, view2)) ? false : true;
                }
            }
        }
        if (!z10 || !(newItem instanceof View)) {
            return areCustomItemContentSame(oldItem, newItem);
        }
        View view3 = (View) oldItem;
        if (!view3.getType().equals("custom")) {
            View view4 = (View) newItem;
            if (!view4.getType().equals("custom")) {
                return areSFViewSame(view3, view4);
            }
        }
        return areCustomItemContentSame(oldItem, newItem);
    }

    public boolean areCustomItemContentSame(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem, newItem);
    }

    public boolean areCustomItemSame(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem.getClass(), newItem.getClass());
    }

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    public boolean areItemsTheSame(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        boolean z10 = oldItem instanceof View;
        if (z10 && (newItem instanceof View)) {
            View view = (View) oldItem;
            if (SFRVHybridAdapterKt.isGlobalCustomWidget(view)) {
                View view2 = (View) newItem;
                if (SFRVHybridAdapterKt.isGlobalCustomWidget(view2)) {
                    return Intrinsics.areEqual(view.getId(), view2.getId()) && StringsKt.equals$default(view.getPropertiesMap().getString("custom_type"), view.getPropertiesMap().getString("custom_type"), false, 2, null);
                }
            }
        }
        if (z10 && (newItem instanceof View)) {
            View view3 = (View) oldItem;
            return view3.getId() != null && view3.getId().equals(((View) newItem).getId());
        }
        if (z10 || (newItem instanceof View)) {
            return false;
        }
        return areCustomItemSame(oldItem, newItem);
    }

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    public Object getChangePayload(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        boolean z10 = oldItem instanceof View;
        if (z10 && (newItem instanceof View)) {
            View view = (View) oldItem;
            if (SFRVHybridAdapterKt.isGlobalCustomWidget(view)) {
                View view2 = (View) newItem;
                if (SFRVHybridAdapterKt.isGlobalCustomWidget(view2)) {
                    String string = view.getPropertiesMap().getString("custom_type");
                    boolean z11 = false;
                    if (this.globalCustomWidgetRegistryMap != null) {
                        GlobalCustomWidgetHandler globalCustomWidgetHandler = getGlobalCustomWidgetRegistryMap().get(string);
                        if (globalCustomWidgetHandler != null ? Intrinsics.areEqual(globalCustomWidgetHandler.getChangePayloadFromVertical(view, view2), Boolean.TRUE) : false) {
                            z11 = true;
                        }
                    }
                    return Boolean.valueOf(z11);
                }
            }
        }
        if (!z10 || !(newItem instanceof View)) {
            return getChangePayloadFromVertical(oldItem, newItem);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(SFConstants.IS_GA_ONLY, SFUtils.areUIComponentSame$storefront_release((View) oldItem, (View) newItem));
        return bundle;
    }

    public Object getChangePayloadFromVertical(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return super.getChangePayload(oldItem, newItem);
    }

    public final HashMap<String, GlobalCustomWidgetHandler> getGlobalCustomWidgetRegistryMap() {
        HashMap<String, GlobalCustomWidgetHandler> map = this.globalCustomWidgetRegistryMap;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException("globalCustomWidgetRegistryMap");
        return null;
    }

    public final void logD(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LogUtils.d(SfDiffCallback.class.getSimpleName(), msg);
    }

    public final void setGlobalCustomWidgetRegistryMap(HashMap<String, GlobalCustomWidgetHandler> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.globalCustomWidgetRegistryMap = map;
    }
}
