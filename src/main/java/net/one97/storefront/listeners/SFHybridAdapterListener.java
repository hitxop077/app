package net.one97.storefront.listeners;

import android.view.ViewGroup;
import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\bH\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0003H&J \u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0003H&¨\u0006\u0014"}, d2 = {"Lnet/one97/storefront/listeners/SFHybridAdapterListener;", "", "getItemViewType", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "(Lnet/one97/storefront/modal/sfcommon/Item;)Ljava/lang/Integer;", "getItemViewTypeInString", "", "type", "getClassType", "bindViewHolder", "", "sfBaseViewHolder", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "position", "createViewHolder", "vh", "viewGroup", "Landroid/view/ViewGroup;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SFHybridAdapterListener {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String getClassType(SFHybridAdapterListener sFHybridAdapterListener) {
            return pJAFbdR.hrxuxGFBwtJXJmY;
        }
    }

    void bindViewHolder(SFBaseViewHolder sfBaseViewHolder, Item item, int position);

    void createViewHolder(SFBaseViewHolder vh2, ViewGroup viewGroup, int type);

    String getClassType();

    Integer getItemViewType(Item item);

    String getItemViewTypeInString(int type);
}
