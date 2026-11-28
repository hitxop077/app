package net.one97.storefront.view.viewholder;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.client.internal.SFFluxManager;
import net.one97.storefront.client.internal.SFReminderFluxActions;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.LytComboTableButtonBinding;
import net.one97.storefront.databinding.LytComboTablePmlBinding;
import net.one97.storefront.databinding.LytComboTableReminderBinding;
import net.one97.storefront.databinding.LytComboTableRootBinding;
import net.one97.storefront.databinding.LytComboTiBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.DiffItemAdapter;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0002ABB#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ9\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u001f\u0010\u0019J\u0017\u0010 \u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b \u0010\u0019Ji\u0010+\u001a\u00020\u00142\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010!2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0014\u0010$\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0!\u0018\u00010#2\u0014\u0010&\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0!\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0014¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b-\u0010\u0019J\u0017\u0010.\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b.\u0010\u0019J\u0019\u00100\u001a\u00020\u00142\b\u0010/\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b0\u00101J\u0011\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b3\u00104R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010:R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010>R\u0016\u0010@\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010>¨\u0006C"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboTableVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/client/internal/SFReminderFluxActions;", "Lnet/one97/storefront/databinding/LytComboTableRootBinding;", "binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/LytComboTableRootBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/databinding/LytComboTiBinding;", "subviewRootBinding", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerview", "Lnet/one97/storefront/modal/sfcommon/View;", TooltipItemAddressModel.TYPE_SUBVIEW, "", "parentPos", "subViewConstants", "", "updateAdapter", "(Lnet/one97/storefront/databinding/LytComboTiBinding;Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;Ljava/lang/String;)V", SFConstants.VIEW, "checkViewConfig", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "setupRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "registerFluxManager", "()V", "unregisterFluxManager", "doBinding", "refreshConfigData", "", "viewList", "Landroidx/lifecycle/ZKBAd;", "liveData", "Landroidx/lifecycle/RNKsLmd;", "observer", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder$IParentListProvider;", "parentListProvider", "Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Status;", "failure", "bindViewOnExternalConfigResponse", "(Ljava/util/List;Lnet/one97/storefront/modal/sfcommon/View;Landroidx/lifecycle/ZKBAd;Landroidx/lifecycle/RNKsLmd;Lnet/one97/storefront/view/viewholder/SFBaseViewHolder$IParentListProvider;Lnet/one97/storefront/mapper/SFAsyncDataSourceManager$Status;)V", "startShimmer", "stopShimmer", "data", "refreshReminder", "(Ljava/lang/String;)V", "Landroid/widget/ImageView;", "getChildVHImageView", "()Landroid/widget/ImageView;", "Lnet/one97/storefront/databinding/LytComboTableRootBinding;", "Lnet/one97/storefront/client/internal/SFFluxManager;", "sfFluxManager", "Lnet/one97/storefront/client/internal/SFFluxManager;", "leftSubView", "Lnet/one97/storefront/modal/sfcommon/View;", "rightSubView", "", "isReminderPresentInLeftSubView", "Z", "isReminderPresentInRightSubView", "isRefreshReminder", "Companion", "ComboTableTiAdapter", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ComboTableVH extends ClickableRVChildViewHolder implements SFReminderFluxActions {
    private final LytComboTableRootBinding binding;
    private boolean isRefreshReminder;
    private boolean isReminderPresentInLeftSubView;
    private boolean isReminderPresentInRightSubView;
    private View leftSubView;
    private View rightSubView;
    private SFFluxManager sfFluxManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Set<String> COMBO_TABLE_SUBVIEW_SET = SetsKt.setOf(ViewHolderFactory.TYPE_COMBO_TABLE_LIST_TI);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002 !B#\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001f¨\u0006\""}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboTableVH$ComboTableTiAdapter;", "Lnet/one97/storefront/view/adapter/DiffItemAdapter;", "Lnet/one97/storefront/view/viewholder/ComboTableVH$ComboTableTiAdapter$ComboTiVH;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/view/viewholder/ComboTableVH;", "comboTableVH", "<init>", "(Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/view/viewholder/ComboTableVH;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Landroidx/databinding/VI3TfJlk;", "getViewDataBinding", "(Landroid/view/ViewGroup;I)Landroidx/databinding/VI3TfJlk;", "position", "getItemViewType", "(I)I", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/storefront/view/viewholder/ComboTableVH$ComboTableTiAdapter$ComboTiVH;", "holder", "", "onBindViewHolder", "(Lnet/one97/storefront/view/viewholder/ComboTableVH$ComboTableTiAdapter$ComboTiVH;I)V", "getItemCount", "()I", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Lnet/one97/storefront/view/viewholder/ComboTableVH;", "Companion", "ComboTiVH", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ComboTableTiAdapter extends DiffItemAdapter<ComboTiVH> {
        public static final int BUTTON_VIEW = 1;
        public static final int REMINDER_VIEW = 2;
        public static final int VERTICAL_INFO_VIEW = 3;
        private final ComboTableVH comboTableVH;
        private final CustomAction customAction;
        private final IGAHandlerListener gaListener;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final List<String> MAP = CollectionsKt.listOf((Object[]) new String[]{"button", SFConstants.RECCO_TYPE, SFConstants.VERTICAL_INFO_TYPE});

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010!\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboTableVH$ComboTableTiAdapter$ComboTiVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Landroidx/databinding/VI3TfJlk;", "binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/view/viewholder/ComboTableVH;", "comboTableVH", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/view/viewholder/ComboTableVH;)V", "Landroid/widget/ImageView;", "imageView", "", "startImageViewRotation", "(Landroid/widget/ImageView;)V", "stopImageViewRotation", "()V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "eventAction", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventLabel", "sendCustomEvent", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "position", "bindItem", "(Lnet/one97/storefront/modal/sfcommon/Item;ILnet/one97/storefront/modal/sfcommon/View;)V", "getChildVHImageView", "()Landroid/widget/ImageView;", "Landroidx/databinding/VI3TfJlk;", "Lnet/one97/storefront/view/viewholder/ComboTableVH;", "Landroid/animation/ObjectAnimator;", "rotation", "Landroid/animation/ObjectAnimator;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ComboTiVH extends ClickableRVChildViewHolder {
            public static final int $stable = 8;
            private final androidx.databinding.VI3TfJlk binding;
            private final ComboTableVH comboTableVH;
            private ObjectAnimator rotation;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ComboTiVH(androidx.databinding.VI3TfJlk binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ComboTableVH comboTableVH) {
                super(binding, iGAHandlerListener, customAction);
                Intrinsics.checkNotNullParameter(binding, "binding");
                this.binding = binding;
                this.comboTableVH = comboTableVH;
                binding.setVariable(BR.handler, comboTableVH);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void bindItem$lambda$2$lambda$1(Item item, ComboTiVH comboTiVH, View view, int i10, android.view.View view2) {
                if (TextUtils.isEmpty(item.getCta().getUrl())) {
                    ComboTableVH comboTableVH = comboTiVH.comboTableVH;
                    if (comboTableVH != null) {
                        comboTableVH.refreshConfigData(view);
                    }
                    SFBaseImageView refreshIcon = ((LytComboTablePmlBinding) comboTiVH.binding).refreshIcon;
                    Intrinsics.checkNotNullExpressionValue(refreshIcon, "refreshIcon");
                    comboTiVH.startImageViewRotation(refreshIcon);
                } else {
                    comboTiVH.handleDeepLink(item, i10);
                }
                Intrinsics.checkNotNull(view);
                comboTiVH.sendCustomEvent(view, SFConstants.VERTICAL_INFO_CTA_CLICKED, SFConstants.COMBO_LIST_TI_CTA_CLICK, item.getCta().getLabel());
            }

            private final void sendCustomEvent(View view, String eventAction, String eventCategory, String eventLabel) {
                SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", ClickableRVChildViewHolder.getEventMap(view, eventAction, eventCategory, eventLabel), getContext());
            }

            private final void startImageViewRotation(ImageView imageView) {
                ObjectAnimator objectAnimator = this.rotation;
                if (objectAnimator != null) {
                    if (objectAnimator != null) {
                        objectAnimator.resume();
                    }
                } else {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "rotation", 0.0f, 360.0f);
                    objectAnimatorOfFloat.setDuration(1000L);
                    objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    objectAnimatorOfFloat.setRepeatCount(-1);
                    objectAnimatorOfFloat.start();
                    this.rotation = objectAnimatorOfFloat;
                }
            }

            private final void stopImageViewRotation() {
                ObjectAnimator objectAnimator = this.rotation;
                if (objectAnimator == null || objectAnimator == null) {
                    return;
                }
                objectAnimator.pause();
            }

            /* JADX WARN: Code duplicated, block: B:29:0x008d  */
            public final void bindItem(final Item item, final int position, final View view) {
                String parentTitle;
                ViewTab viewTab;
                float f10;
                if (item != null) {
                    String imageUrl = null;
                    item.setGparentPos(view != null ? view.getParentPos() : null);
                    this.binding.setVariable(BR.item, item);
                    this.binding.setVariable(BR.view, view);
                    this.binding.setVariable(BR.position, Integer.valueOf(position));
                    this.binding.executePendingBindings();
                    androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
                    if (vI3TfJlk instanceof LytComboTablePmlBinding) {
                        Intrinsics.checkNotNull(vI3TfJlk, "null cannot be cast to non-null type net.one97.storefront.databinding.LytComboTablePmlBinding");
                        ((LytComboTablePmlBinding) vI3TfJlk).refresh.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.EY5bX
                            @Override // android.view.View.OnClickListener
                            public final void onClick(android.view.View view2) {
                                ComboTableVH.ComboTableTiAdapter.ComboTiVH.bindItem$lambda$2$lambda$1(item, this, view, position, view2);
                            }
                        });
                        stopImageViewRotation();
                    }
                    if (item.getItemListSize() != 0 && Integer.valueOf(position).equals(0)) {
                        String parentImageUrl = item.getParentImageUrl();
                        if ((parentImageUrl == null || parentImageUrl.length() == 0) && ((parentTitle = item.getParentTitle()) == null || parentTitle.length() == 0)) {
                            if (view != null && (viewTab = view.getViewTab()) != null) {
                                imageUrl = viewTab.getImageUrl();
                            }
                            f10 = TextUtils.isEmpty(imageUrl) ? 16.0f : 0.0f;
                        }
                        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                        Context context = this.binding.getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        android.view.View root = this.binding.getRoot();
                        Intrinsics.checkNotNull(root, "null cannot be cast to non-null type android.view.ViewGroup");
                        WidgetUtil.setItemBgAndRadiusV2$default(widgetUtil, item, context, (ViewGroup) root, Float.valueOf(f10), Float.valueOf(0.0f), 0, 32, null);
                    } else if (item.getItemListSize() == 0 || !Integer.valueOf(position).equals(Integer.valueOf(item.getItemListSize() - 1))) {
                        WidgetUtil widgetUtil2 = WidgetUtil.INSTANCE;
                        Context context2 = this.binding.getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        android.view.View root2 = this.binding.getRoot();
                        Intrinsics.checkNotNull(root2, "null cannot be cast to non-null type android.view.ViewGroup");
                        WidgetUtil.setItemBgAndRadiusV2$default(widgetUtil2, item, context2, (ViewGroup) root2, 0, 8, null);
                    } else {
                        WidgetUtil widgetUtil3 = WidgetUtil.INSTANCE;
                        Context context3 = this.binding.getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        android.view.View root3 = this.binding.getRoot();
                        Intrinsics.checkNotNull(root3, "null cannot be cast to non-null type android.view.ViewGroup");
                        WidgetUtil.setItemBgAndRadiusV2$default(widgetUtil3, item, context3, (ViewGroup) root3, Float.valueOf(0.0f), Float.valueOf(16.0f), 0, 32, null);
                    }
                    handleGAImpression(item, position);
                }
            }

            @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
            public ImageView getChildVHImageView() {
                androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
                if (vI3TfJlk instanceof LytComboTableReminderBinding) {
                    return ((LytComboTableReminderBinding) vI3TfJlk).imageView;
                }
                if (vI3TfJlk instanceof LytComboTableButtonBinding) {
                    return ((LytComboTableButtonBinding) vI3TfJlk).imageView;
                }
                boolean z10 = vI3TfJlk instanceof LytComboTablePmlBinding;
                return null;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboTableVH$ComboTableTiAdapter$Companion;", "", "<init>", "()V", "BUTTON_VIEW", "", "REMINDER_VIEW", "VERTICAL_INFO_VIEW", "MAP", "", "", "getMAP", "()Ljava/util/List;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final List<String> getMAP() {
                return ComboTableTiAdapter.MAP;
            }

            private Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ComboTableTiAdapter(IGAHandlerListener iGAHandlerListener, CustomAction customAction, ComboTableVH comboTableVH) {
            super(null, 1, null);
            Intrinsics.checkNotNullParameter(comboTableVH, "comboTableVH");
            this.gaListener = iGAHandlerListener;
            this.customAction = customAction;
            this.comboTableVH = comboTableVH;
        }

        private final androidx.databinding.VI3TfJlk getViewDataBinding(ViewGroup parent, int viewType) {
            int i10;
            if (viewType == 1) {
                i10 = R.layout.lyt_combo_table_button;
            } else if (viewType != 2) {
                i10 = viewType != 3 ? R.layout.lyt_combo_table_button : R.layout.lyt_combo_table_pml;
            } else {
                i10 = R.layout.lyt_combo_table_reminder;
            }
            androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, i10);
            Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
            return viewBinding;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return getItems().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int position) {
            Item item = (Item) CollectionsKt.getOrNull(getItems(), position);
            if (StringsKt.equals("button", item != null ? item.getItemType() : null, true)) {
                return 1;
            }
            if (StringsKt.equals(SFConstants.RECCO_TYPE, item != null ? item.getItemType() : null, true)) {
                return 2;
            }
            return StringsKt.equals(SFConstants.VERTICAL_INFO_TYPE, item != null ? item.getItemType() : null, true) ? 3 : 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(ComboTiVH holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bindItem((Item) CollectionsKt.getOrNull(getItems(), position), position, getView());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public ComboTiVH onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new ComboTiVH(getViewDataBinding(parent, viewType), this.gaListener, this.customAction, this.comboTableVH);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboTableVH$Companion;", "", "<init>", "()V", "COMBO_TABLE_SUBVIEW_SET", "", "", "getCOMBO_TABLE_SUBVIEW_SET", "()Ljava/util/Set;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<String> getCOMBO_TABLE_SUBVIEW_SET() {
            return ComboTableVH.COMBO_TABLE_SUBVIEW_SET;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComboTableVH(LytComboTableRootBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.sfFluxManager = new SFFluxManager(this);
        RecyclerView recyclerview = binding.llLeft.recyclerview;
        Intrinsics.checkNotNullExpressionValue(recyclerview, "recyclerview");
        setupRecyclerView(recyclerview, iGAHandlerListener, customAction);
        RecyclerView recyclerview2 = binding.llRight.recyclerview;
        Intrinsics.checkNotNullExpressionValue(recyclerview2, "recyclerview");
        setupRecyclerView(recyclerview2, iGAHandlerListener, customAction);
        binding.setHandler(this);
    }

    private final void checkViewConfig(View view) {
        Object obj = view.getStateMap().get(SFConstants.IS_BRIDGE_CALLED);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            return;
        }
        HashMap<Object, Object> stateMap = view.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
        stateMap.put(SFConstants.IS_BRIDGE_CALLED, bool);
        checkForExternalConfigurations(view, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshReminder$lambda$7(ComboTableVH comboTableVH) {
        boolean z10 = comboTableVH.isReminderPresentInLeftSubView || comboTableVH.isReminderPresentInRightSubView;
        if (comboTableVH.isReminderPresentInLeftSubView) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new ComboTableVH$refreshReminder$1$1(comboTableVH, null), 3, null);
        }
        if (comboTableVH.isReminderPresentInRightSubView) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new ComboTableVH$refreshReminder$1$2(comboTableVH, null), 3, null);
        }
        if (z10) {
            return;
        }
        comboTableVH.unregisterFluxManager();
    }

    private final void registerFluxManager() {
        if (this.isRefreshReminder) {
            return;
        }
        this.isRefreshReminder = true;
        this.sfFluxManager.subscribe();
        Objects.toString(this.sfFluxManager);
    }

    private final void setupRecyclerView(final RecyclerView recyclerview, IGAHandlerListener gaListener, CustomAction customAction) {
        recyclerview.setLayoutManager(new LinearLayoutManager(this.binding.getRoot().getContext(), 1, false));
        recyclerview.setAdapter(new ComboTableTiAdapter(gaListener, customAction, this));
        final GradientDrawable gradientDrawable = (GradientDrawable) fc6oya3h.RFQ3AA8.osx7Pl0E(this.binding.getRoot().getContext(), R.drawable.item_combo_divider);
        final int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(1);
        recyclerview.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.ComboTableVH.setupRecyclerView.1
            /* JADX WARN: Code duplicated, block: B:40:0x00b2  */
            @Override // androidx.recyclerview.widget.RecyclerView.U080F
            public void onDrawOver(Canvas c10, RecyclerView parent, RecyclerView.IMpOqqn state) {
                int i10;
                ViewTab viewTab;
                Intrinsics.checkNotNullParameter(c10, "c");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.onDrawOver(c10, parent, state);
                int childCount = parent.getChildCount();
                View view = ComboTableVH.this.rightSubView;
                Object tag = recyclerview.getTag();
                View view2 = ComboTableVH.this.leftSubView;
                if (tag.equals(view2 != null ? view2.getId() : null)) {
                    view = ComboTableVH.this.leftSubView;
                }
                for (int i11 = 0; i11 < childCount; i11++) {
                    android.view.View childAt = parent.getChildAt(i11);
                    Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                    int top = childAt.getTop();
                    GradientDrawable gradientDrawable2 = gradientDrawable;
                    int intrinsicHeight = (gradientDrawable2 != null ? gradientDrawable2.getIntrinsicHeight() : 0) + top;
                    int paddingLeft = parent.getPaddingLeft() + iOsx7Pl0E;
                    int width = (parent.getWidth() - parent.getPaddingRight()) - iOsx7Pl0E;
                    GradientDrawable gradientDrawable3 = gradientDrawable;
                    if (gradientDrawable3 != null) {
                        gradientDrawable3.setBounds(paddingLeft, top, width, intrinsicHeight);
                    }
                    GradientDrawable gradientDrawable4 = gradientDrawable;
                    if (gradientDrawable4 != null) {
                        Context context = ComboTableVH.this.getContext();
                        if (i11 != 0) {
                            i10 = R.color.color_10101012;
                        } else if (!TextUtils.isEmpty(view != null ? view.getImageUrl() : null)) {
                            i10 = R.color.color_10101012;
                        } else if (!TextUtils.isEmpty((view == null || (viewTab = view.getViewTab()) == null) ? null : viewTab.getImageUrl())) {
                            i10 = R.color.color_10101012;
                        } else if (TextUtils.isEmpty(view != null ? view.getTitle() : null)) {
                            i10 = R.color.transparent;
                        } else {
                            i10 = R.color.color_10101012;
                        }
                        gradientDrawable4.setColor(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10)));
                    }
                    GradientDrawable gradientDrawable5 = gradientDrawable;
                    if (gradientDrawable5 != null) {
                        gradientDrawable5.draw(c10);
                    }
                }
            }
        });
    }

    private final void unregisterFluxManager() {
        Objects.toString(this.sfFluxManager);
        this.sfFluxManager.stopSubscribe();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAdapter(LytComboTiBinding subviewRootBinding, RecyclerView recyclerview, View subview, String parentPos, String subViewConstants) {
        if (subViewConstants.equals(SFConstants.LEFT_SUB_VIEW)) {
            this.isReminderPresentInLeftSubView = false;
        } else if (subViewConstants.equals(SFConstants.RIGHT_SUB_VIEW)) {
            this.isReminderPresentInRightSubView = false;
        }
        if (subview == null) {
            subviewRootBinding.getRoot().setVisibility(8);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Item> it2 = subview.getItems().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Item next = it2.next();
            if (StringsKt.equals(SFConstants.RECCO_TYPE, next.getItemType(), true)) {
                ArrayList filteredItemList$default = RecoUtils.getFilteredItemList$default(new RecoUtils(), CollectionsKt.arrayListOf(next), false, 2, null);
                if (filteredItemList$default != null && !filteredItemList$default.isEmpty()) {
                    registerFluxManager();
                    arrayList.add(filteredItemList$default.get(0));
                    if (Intrinsics.areEqual(subViewConstants, SFConstants.LEFT_SUB_VIEW)) {
                        this.isReminderPresentInLeftSubView = true;
                    } else if (Intrinsics.areEqual(subViewConstants, SFConstants.RIGHT_SUB_VIEW)) {
                        this.isReminderPresentInRightSubView = true;
                    }
                }
            } else {
                arrayList.add(next);
            }
        }
        subview.setItems(arrayList);
        subview.setParentPos(parentPos);
        checkViewConfig(subview);
        subviewRootBinding.setView(subview);
        subviewRootBinding.recyclerview.setTag(subview.getId());
        subviewRootBinding.getRoot().setVisibility(0);
        RecyclerView.GU39Hcg adapter = recyclerview.getAdapter();
        ComboTableTiAdapter comboTableTiAdapter = adapter instanceof ComboTableTiAdapter ? (ComboTableTiAdapter) adapter : null;
        if (comboTableTiAdapter != null) {
            DiffItemAdapter.updateItems$default(comboTableTiAdapter, subview.getItems(), subview, null, 4, null);
        }
        Context context = getContext();
        if (context != null) {
            android.view.View root = subviewRootBinding.getRoot();
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            MetaLayout metaLayout = subview.getmMetaLayout();
            int parsedColor = SFSColorUtils.getParsedColor(metaLayout != null ? metaLayout.getmBoundaryColor() : null, context, R.color.color_F5F9FE);
            MetaLayout metaLayout2 = subview.getmMetaLayout();
            root.setBackground(widgetUtil.getWidgetBackground(context, parsedColor, SFSColorUtils.getParsedColor(metaLayout2 != null ? metaLayout2.getBgColor() : null, context), 2));
            android.view.View root2 = subviewRootBinding.getRoot();
            Intrinsics.checkNotNull(root2, "null cannot be cast to non-null type android.view.ViewGroup");
            widgetUtil.setBgAndRadiusV2(subview, context, (ViewGroup) root2, Float.valueOf(16.0f));
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void bindViewOnExternalConfigResponse(List<View> viewList, View view, androidx.lifecycle.ZKBAd liveData, androidx.lifecycle.RNKsLmd observer, SFBaseViewHolder.IParentListProvider parentListProvider, SFAsyncDataSourceManager.Status failure) {
        if (view != null) {
            view.isCacheResponse();
        }
        View view2 = this.rightSubView;
        if (view2 != null) {
            view2.isCacheResponse();
        }
        View view3 = this.leftSubView;
        if (view3 != null) {
            view3.isCacheResponse();
        }
        if (view != null) {
            stopShimmer(view);
            HashMap<Object, Object> stateMap = view.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(SFConstants.IS_BRIDGE_CALLED, Boolean.FALSE);
            if (view.getExternalState() != View.ExternalProcessingState.STARTED) {
                return;
            }
            View view4 = view.equals(this.leftSubView) ? this.leftSubView : view.equals(this.rightSubView) ? this.rightSubView : null;
            view.equals(this.leftSubView);
            if ((view4 == null || view4.isCacheResponse() || !view.isCacheResponse()) && this.binding != null) {
                view.setExternalState(View.ExternalProcessingState.PROCESSED);
                view.isCacheResponse();
                if (viewList != null && viewList.size() > 0) {
                    for (View view5 : viewList) {
                        Intrinsics.checkNotNullExpressionValue(view5, "next(...)");
                        view5.setExternalState(view.getExternalState());
                    }
                }
                if (an89d.W7Cnq5.eszJ2B0a(view.mItems)) {
                    HashMap<Object, Object> stateMap2 = view.getStateMap();
                    Intrinsics.checkNotNullExpressionValue(stateMap2, "getStateMap(...)");
                    stateMap2.put(SFConstants.CONFIG_RESPONSE_STATUS, SFAsyncDataSourceManager.Status.FAILURE);
                } else {
                    HashMap<Object, Object> stateMap3 = view.getStateMap();
                    Intrinsics.checkNotNullExpressionValue(stateMap3, "getStateMap(...)");
                    stateMap3.put(SFConstants.CONFIG_RESPONSE_STATUS, SFAsyncDataSourceManager.Status.SUCCESS);
                    RecoUtils recoUtils = new RecoUtils();
                    if (view.getId().equals(this.binding.llLeft.recyclerview.getTag())) {
                        RecyclerView.GU39Hcg adapter = this.binding.llLeft.recyclerview.getAdapter();
                        ComboTableTiAdapter comboTableTiAdapter = adapter instanceof ComboTableTiAdapter ? (ComboTableTiAdapter) adapter : null;
                        if (comboTableTiAdapter != null) {
                            List<Item> items = view.getItems();
                            DiffItemAdapter.updateItems$default(comboTableTiAdapter, RecoUtils.getFilteredItemList$default(recoUtils, items instanceof ArrayList ? (ArrayList) items : null, false, 2, null), view, null, 4, null);
                        }
                    } else if (view.getId().equals(this.binding.llRight.recyclerview.getTag())) {
                        RecyclerView.GU39Hcg adapter2 = this.binding.llRight.recyclerview.getAdapter();
                        ComboTableTiAdapter comboTableTiAdapter2 = adapter2 instanceof ComboTableTiAdapter ? (ComboTableTiAdapter) adapter2 : null;
                        if (comboTableTiAdapter2 != null) {
                            List<Item> items2 = view.getItems();
                            DiffItemAdapter.updateItems$default(comboTableTiAdapter2, RecoUtils.getFilteredItemList$default(recoUtils, items2 instanceof ArrayList ? (ArrayList) items2 : null, false, 2, null), view, null, 4, null);
                        }
                    }
                }
                if (liveData != null) {
                    Intrinsics.checkNotNull(observer);
                    liveData.removeObserver(observer);
                }
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        super.doBinding(view);
        if (view != null) {
            this.binding.setView(view);
            ArrayList<View> subViews = view.getSubViews();
            this.leftSubView = subViews != null ? (View) CollectionsKt.getOrNull(subViews, 0) : null;
            ArrayList<View> subViews2 = view.getSubViews();
            this.rightSubView = subViews2 != null ? (View) CollectionsKt.getOrNull(subViews2, 1) : null;
            this.binding.setLeftview(this.leftSubView);
            this.binding.setRightview(this.rightSubView);
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LinearLayout accLlParent = this.binding.accLlParent;
            Intrinsics.checkNotNullExpressionValue(accLlParent, "accLlParent");
            WidgetUtil.setBgAndRadiusV2$default(widgetUtil, view, context, accLlParent, null, 8, null);
            LytComboTiBinding llLeft = this.binding.llLeft;
            Intrinsics.checkNotNullExpressionValue(llLeft, "llLeft");
            RecyclerView recyclerview = this.binding.llLeft.recyclerview;
            Intrinsics.checkNotNullExpressionValue(recyclerview, "recyclerview");
            updateAdapter(llLeft, recyclerview, this.leftSubView, String.valueOf(getAdapterPosition() + 1), SFConstants.LEFT_SUB_VIEW);
            LytComboTiBinding llRight = this.binding.llRight;
            Intrinsics.checkNotNullExpressionValue(llRight, "llRight");
            RecyclerView recyclerview2 = this.binding.llRight.recyclerview;
            Intrinsics.checkNotNullExpressionValue(recyclerview2, "recyclerview");
            updateAdapter(llRight, recyclerview2, this.rightSubView, String.valueOf(getAdapterPosition() + 1), SFConstants.RIGHT_SUB_VIEW);
            this.binding.executePendingBindings();
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        return null;
    }

    public final void refreshConfigData(View view) {
        if (view != null) {
            view.setRequireExternalItems(true);
            checkViewConfig(view);
        }
    }

    @Override // net.one97.storefront.client.internal.SFReminderFluxActions
    public void refreshReminder(String data) {
        if (String.valueOf(hashCode()).equals(data)) {
            return;
        }
        this.binding.getRoot().post(new Runnable() { // from class: net.one97.storefront.view.viewholder.ZKBAd
            @Override // java.lang.Runnable
            public final void run() {
                ComboTableVH.refreshReminder$lambda$7(this.njNibPNp);
            }
        });
    }

    @Override // net.one97.storefront.client.internal.SFReminderFluxActions
    public void removeReminder(String str, Function1<? super Boolean, Unit> function1) {
        SFReminderFluxActions.DefaultImpls.removeReminder(this, str, function1);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.startShimmer(view);
        if (view.getId().equals(this.binding.llLeft.recyclerview.getTag())) {
            return;
        }
        view.getId().equals(this.binding.llRight.recyclerview.getTag());
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        if (view.getId().equals(this.binding.llLeft.recyclerview.getTag())) {
            return;
        }
        view.getId().equals(this.binding.llRight.recyclerview.getTag());
    }
}
