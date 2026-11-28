package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.client.SFRVAdapter;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.databinding.LayoutComboVerticalBinding;
import net.one97.storefront.databinding.LytButton2xBinding;
import net.one97.storefront.databinding.LytRvBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.decoration.SimpleDividerItemDecoration;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0003\u0012\u0013\u0014B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboVerticalVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/LayoutComboVerticalBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/LayoutComboVerticalBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "adapter", "Lnet/one97/storefront/view/viewholder/ComboVerticalVH$ViewAdapter;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "Companion", "ViewAdapter", "ISfComboVerticalSubWidget", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ComboVerticalVH extends ClickableRVChildViewHolder {
    private ViewAdapter adapter;
    private final LayoutComboVerticalBinding binding;
    private final CustomAction customAction;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Map<String, Integer> MAP = MapsKt.mapOf(new Pair(ViewHolderFactory.TYPE_BUTTON_2X, Integer.valueOf(R.layout.lyt_button_2x)), new Pair(ViewHolderFactory.TYPE_CAROUSEL_BS3, Integer.valueOf(R.layout.lyt_rv)));

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboVerticalVH$Companion;", "", "<init>", "()V", "MAP", "", "", "", "getMAP", "()Ljava/util/Map;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Map<String, Integer> getMAP() {
            return ComboVerticalVH.MAP;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bb\u0018\u0000 \u00032\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboVerticalVH$ISfComboVerticalSubWidget;", "", "SfComboVerticalSubWidget", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ISfComboVerticalSubWidget {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int TYPE_BUTTON_2X = 0;
        public static final int TYPE_CAROUSEL_BS3 = 1;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboVerticalVH$ISfComboVerticalSubWidget$Companion;", "", "<init>", "()V", "TYPE_BUTTON_2X", "", "TYPE_CAROUSEL_BS3", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int TYPE_BUTTON_2X = 0;
            public static final int TYPE_CAROUSEL_BS3 = 1;

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Retention(RetentionPolicy.RUNTIME)
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboVerticalVH$ISfComboVerticalSubWidget$SfComboVerticalSubWidget;", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public @interface SfComboVerticalSubWidget {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboVerticalVH$ViewAdapter;", "Lnet/one97/storefront/client/SFRVAdapter;", "<init>", "()V", "getItemViewType", "", "position", "onCreateViewHolder", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ViewAdapter extends SFRVAdapter {
        public static final int $stable = 0;

        public ViewAdapter() {
            super(null, 1, 0 == true ? 1 : 0);
        }

        @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int position) {
            Object item = getItem(position);
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.View");
            LogUtils.e("ComboVerticalVH", "getItemViewType: " + ((View) item).getType());
            Object item2 = getItem(position);
            Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.View");
            String type = ((View) item2).getType();
            return (!Intrinsics.areEqual(type, ViewHolderFactory.TYPE_BUTTON_2X) && Intrinsics.areEqual(type, ViewHolderFactory.TYPE_CAROUSEL_BS3)) ? 1 : 0;
        }

        @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public SFBaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (viewType == 0) {
                Integer num = ComboVerticalVH.INSTANCE.getMAP().get(ViewHolderFactory.TYPE_BUTTON_2X);
                Intrinsics.checkNotNull(num);
                androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, num.intValue());
                Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
                return new Button2XVH((LytButton2xBinding) viewBinding, getGaListener(), getCustomAction());
            }
            if (viewType != 1) {
                Integer num2 = ComboVerticalVH.INSTANCE.getMAP().get(ViewHolderFactory.TYPE_CAROUSEL_BS3);
                Intrinsics.checkNotNull(num2);
                androidx.databinding.VI3TfJlk viewBinding2 = DataBindingUtils.getViewBinding(parent, num2.intValue());
                Intrinsics.checkNotNullExpressionValue(viewBinding2, "getViewBinding(...)");
                return new Button2XVH((LytButton2xBinding) viewBinding2, getGaListener(), getCustomAction());
            }
            Integer num3 = ComboVerticalVH.INSTANCE.getMAP().get(ViewHolderFactory.TYPE_CAROUSEL_BS3);
            Intrinsics.checkNotNull(num3);
            androidx.databinding.VI3TfJlk viewBinding3 = DataBindingUtils.getViewBinding(parent, num3.intValue());
            Intrinsics.checkNotNullExpressionValue(viewBinding3, "getViewBinding(...)");
            return new CarouselBS3VH((LytRvBinding) viewBinding3, getGaListener(), getCustomAction());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComboVerticalVH(LayoutComboVerticalBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.customAction = customAction;
        binding.accRvThinBanner.setLayoutManager(new LinearLayoutManager(binding.getRoot().getContext(), 1, false));
        binding.accRvThinBanner.setItemAnimator(null);
        ViewAdapter viewAdapter = new ViewAdapter();
        viewAdapter.setGaListener(iGAHandlerListener);
        viewAdapter.setCustomAction(customAction);
        this.adapter = viewAdapter;
        binding.accRvThinBanner.addItemDecoration(new SimpleDividerItemDecoration(getContext(), R.color.color_14000000));
        SFUtils sFUtils = SFUtils.INSTANCE;
        RecyclerView accRvThinBanner = binding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        SFUtils.setScrollObserverForImpression$default(sFUtils, customAction, accRvThinBanner, null, null, 12, null);
        binding.accRvThinBanner.setAdapter(this.adapter);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        LogUtils.e("test", "doBinding calling ComboVerticalVH");
        super.doBinding(view);
        this.binding.setView(view);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RecyclerView accRvThinBanner = this.binding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        WidgetUtil.setBgAndRadiusV2$default(widgetUtil, view, context, accRvThinBanner, null, 8, null);
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList<View> subViews = view.getSubViews();
            if (subViews != null) {
                for (View view2 : subViews) {
                    view2.setParentPos(String.valueOf(getAdapterPosition() + 1));
                    arrayList.add(view2);
                }
            }
            SFRVHybridAdapter.updateAdapter$default(this.adapter, arrayList, null, 2, null);
        }
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }
}
