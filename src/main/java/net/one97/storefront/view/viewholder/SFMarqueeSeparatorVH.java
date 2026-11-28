package net.one97.storefront.view.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.databinding.ItemMarqueeSeparatorBinding;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u0004\u0018\u00010\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFMarqueeSeparatorVH;", "", "binding", "Lnet/one97/storefront/databinding/ItemMarqueeSeparatorBinding;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/ItemMarqueeSeparatorBinding;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "itemView", "Landroid/view/View;", "getItemView", "()Landroid/view/View;", "metaDetails", "Lnet/one97/storefront/client/MetaDetails;", "getMetaDetails", "()Lnet/one97/storefront/client/MetaDetails;", "metaDetails$delegate", "Lkotlin/Lazy;", "bind", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMarqueeSeparatorVH {
    private final ItemMarqueeSeparatorBinding binding;
    private final CustomAction customAction;
    private final View itemView;

    /* JADX INFO: renamed from: metaDetails$delegate, reason: from kotlin metadata */
    private final Lazy metaDetails;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFMarqueeSeparatorVH$Companion;", "", "<init>", "()V", "create", "Lnet/one97/storefront/view/viewholder/SFMarqueeSeparatorVH;", "parent", "Landroid/view/ViewGroup;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SFMarqueeSeparatorVH create(ViewGroup parent, CustomAction customAction) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            ItemMarqueeSeparatorBinding itemMarqueeSeparatorBindingInflate = ItemMarqueeSeparatorBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(itemMarqueeSeparatorBindingInflate, "inflate(...)");
            return new SFMarqueeSeparatorVH(itemMarqueeSeparatorBindingInflate, customAction);
        }

        private Companion() {
        }
    }

    public SFMarqueeSeparatorVH(ItemMarqueeSeparatorBinding binding, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.customAction = customAction;
        View root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.itemView = root;
        this.metaDetails = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.TEyEX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMarqueeSeparatorVH.metaDetails_delegate$lambda$0(this.njNibPNp);
            }
        });
    }

    private final MetaDetails getMetaDetails() {
        return (MetaDetails) this.metaDetails.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MetaDetails metaDetails_delegate$lambda$0(SFMarqueeSeparatorVH sFMarqueeSeparatorVH) {
        ISFContainerDataProvider isfContainerDataProvider;
        CustomAction customAction = sFMarqueeSeparatorVH.customAction;
        if (customAction != null && customAction.getIsfContainerDataProvider() != null) {
            ISFContainerDataProvider isfContainerDataProvider2 = sFMarqueeSeparatorVH.customAction.getIsfContainerDataProvider();
            if ((isfContainerDataProvider2 != null ? isfContainerDataProvider2.getMetaDetails() : null) != null && (isfContainerDataProvider = sFMarqueeSeparatorVH.customAction.getIsfContainerDataProvider()) != null) {
                return isfContainerDataProvider.getMetaDetails();
            }
        }
        return null;
    }

    public final void bind(net.one97.storefront.modal.sfcommon.View view) {
        String imageUrl;
        if (view == null || (imageUrl = view.getImageUrl()) == null || StringsKt.isBlank(imageUrl)) {
            this.binding.separatorIcon.setVisibility(8);
            this.binding.separatorSpace.setVisibility(0);
        } else {
            this.binding.separatorIcon.setVisibility(0);
            this.binding.separatorSpace.setVisibility(8);
            ImageUtility.getInstance().loadImageWithOutPlaceHolder(this.binding.separatorIcon, view.getImageUrl(), false, this.binding.getRoot().getContext(), view.getVerticalName(), getMetaDetails());
        }
    }

    public final View getItemView() {
        return this.itemView;
    }
}
