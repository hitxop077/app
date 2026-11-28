package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.ItemMarqueeBinding;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u0004\u0018\u00010\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFMarqueeItemVH;", "", "binding", "Lnet/one97/storefront/databinding/ItemMarqueeBinding;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/ItemMarqueeBinding;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "itemView", "Landroid/view/View;", "getItemView", "()Landroid/view/View;", "metaDetails", "Lnet/one97/storefront/client/MetaDetails;", "getMetaDetails", "()Lnet/one97/storefront/client/MetaDetails;", "metaDetails$delegate", "Lkotlin/Lazy;", "bind", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "colorHex", "", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMarqueeItemVH {
    private final ItemMarqueeBinding binding;
    private final CustomAction customAction;
    private final View itemView;

    /* JADX INFO: renamed from: metaDetails$delegate, reason: from kotlin metadata */
    private final Lazy metaDetails;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFMarqueeItemVH$Companion;", "", "<init>", "()V", "create", "Lnet/one97/storefront/view/viewholder/SFMarqueeItemVH;", "parent", "Landroid/view/ViewGroup;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SFMarqueeItemVH create(ViewGroup parent, CustomAction customAction) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            ItemMarqueeBinding itemMarqueeBindingInflate = ItemMarqueeBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(itemMarqueeBindingInflate, "inflate(...)");
            return new SFMarqueeItemVH(itemMarqueeBindingInflate, customAction);
        }

        private Companion() {
        }
    }

    public SFMarqueeItemVH(ItemMarqueeBinding binding, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.customAction = customAction;
        View root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.itemView = root;
        this.metaDetails = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.FgkUs1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMarqueeItemVH.metaDetails_delegate$lambda$0(this.njNibPNp);
            }
        });
    }

    private final MetaDetails getMetaDetails() {
        return (MetaDetails) this.metaDetails.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MetaDetails metaDetails_delegate$lambda$0(SFMarqueeItemVH sFMarqueeItemVH) {
        ISFContainerDataProvider isfContainerDataProvider;
        CustomAction customAction = sFMarqueeItemVH.customAction;
        if (customAction != null && customAction.getIsfContainerDataProvider() != null) {
            ISFContainerDataProvider isfContainerDataProvider2 = sFMarqueeItemVH.customAction.getIsfContainerDataProvider();
            if ((isfContainerDataProvider2 != null ? isfContainerDataProvider2.getMetaDetails() : null) != null && (isfContainerDataProvider = sFMarqueeItemVH.customAction.getIsfContainerDataProvider()) != null) {
                return isfContainerDataProvider.getMetaDetails();
            }
        }
        return null;
    }

    public final void bind(Item item, String colorHex) {
        String str;
        if (item != null && (str = item.getmName()) != null) {
            StringsKt.trim((CharSequence) str).toString();
        }
        if (item != null) {
            TextView textView = this.binding.itemText;
            String str2 = item.getmName();
            textView.setText(str2 != null ? StringsKt.trim((CharSequence) str2).toString() : null);
            ItemMarqueeBinding itemMarqueeBinding = this.binding;
            TextView textView2 = itemMarqueeBinding.itemText;
            Context context = itemMarqueeBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView2.setTextColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, colorHex, this.customAction), false, 4, null));
            String str3 = item.getmImageUrl();
            if (str3 == null || StringsKt.isBlank(str3)) {
                this.binding.itemIcon.setVisibility(8);
            } else {
                this.binding.itemIcon.setVisibility(0);
                ImageUtility.getInstance().loadImageWithOutPlaceHolder(this.binding.itemIcon, item.getmImageUrl(), false, this.binding.getRoot().getContext(), item.getVerticalName(), getMetaDetails());
            }
        }
    }

    public final View getItemView() {
        return this.itemView;
    }
}
