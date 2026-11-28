package net.one97.storefront.view.viewholder;

import android.text.TextUtils;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.databinding.LayoutSmartCardCarouselBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Header;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.SmartCardCarouselAdapter;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartCardCarouselViewHolder;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/LayoutSmartCardCarouselBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/LayoutSmartCardCarouselBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "adapter", "Lnet/one97/storefront/view/adapter/SmartCardCarouselAdapter;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "setBGColor", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartCardCarouselViewHolder extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private final SmartCardCarouselAdapter adapter;
    private final LayoutSmartCardCarouselBinding binding;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private final RecyclerView recyclerView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartCardCarouselViewHolder(LayoutSmartCardCarouselBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        RecyclerView accRvThinBanner = binding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        this.recyclerView = accRvThinBanner;
        SmartCardCarouselAdapter smartCardCarouselAdapter = new SmartCardCarouselAdapter(null, iGAHandlerListener, customAction);
        this.adapter = smartCardCarouselAdapter;
        accRvThinBanner.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        accRvThinBanner.setAdapter(smartCardCarouselAdapter);
    }

    private final void setBGColor(View view) {
        if (view.getmMetaLayout() == null || TextUtils.isEmpty(view.getmMetaLayout().getBgColor())) {
            return;
        }
        this.binding.accClRoot.setBackgroundColor(SFSColorUtils.getParsedColor(view.getmMetaLayout().getBgColor(), getContext(), WidgetUtil.INSTANCE.getDefaultBGColor()));
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        String titleColor;
        String url;
        super.doBinding(view);
        if (view != null) {
            setBGColor(view);
            if (view.getViewTab() == null || (url = view.getViewTab().getUrl()) == null || url.length() == 0) {
                this.binding.tvViewAll.setVisibility(8);
            } else {
                this.binding.tvViewAll.setVisibility(0);
            }
            AppCompatTextView appCompatTextView = this.binding.tvTitle;
            Header header = view.getHeader();
            if (header == null || (titleColor = header.getTitleColor()) == null) {
                titleColor = "";
            }
            appCompatTextView.setTextColor(SFSColorUtils.getParsedColor(titleColor, getContext(), R.color.color_000000));
            this.adapter.setItems(view, view.mItems);
            setGAData(view.getGaData());
            this.binding.setVariable(BR.view, view);
            this.binding.setHandler(this);
            this.binding.executePendingBindings();
        }
    }
}
