package net.one97.storefront.view.viewholder;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import net.one97.storefront.R;
import net.one97.storefront.databinding.LayoutMultilineCarouselRvBinding;
import net.one97.storefront.databinding.WidgetHeaderLayoutV1BindingImpl;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.SmartIconListAdapter;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class MultiLineCorouselWidgetVH extends ClickableRVChildViewHolder {
    private String GRID;
    private String LINEAR;
    private SmartIconListAdapter adapter;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private final LayoutMultilineCarouselRvBinding mBinding;
    private int newSpanCount;
    private String oldLayoutManager;
    private int oldSpanCount;
    private final RecyclerView recyclerView;

    public MultiLineCorouselWidgetVH(ViewGroup viewGroup, androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.GRID = "grid";
        this.LINEAR = "linear";
        LayoutMultilineCarouselRvBinding layoutMultilineCarouselRvBinding = (LayoutMultilineCarouselRvBinding) vI3TfJlk;
        this.mBinding = layoutMultilineCarouselRvBinding;
        RecyclerView recyclerView = layoutMultilineCarouselRvBinding.accRvMultilineList;
        this.recyclerView = recyclerView;
        this.customAction = customAction;
        this.gaListener = iGAHandlerListener;
        if ("v2".equalsIgnoreCase(getStorefrontUIType())) {
            updateWidgetForV2Type();
        }
        SmartIconListAdapter smartIconListAdapter = new SmartIconListAdapter(null, new ArrayList(), iGAHandlerListener, null, customAction);
        this.adapter = smartIconListAdapter;
        recyclerView.setAdapter(smartIconListAdapter);
        SFUtils.INSTANCE.setScrollObserverForImpression(customAction, recyclerView, null, null);
    }

    private int getDefaultBgColor() {
        return R.color.sf_new_white;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideLegacySmartIconListHeaders() {
        View viewOZ7qYn = this.mBinding.headerViewStub.zPJpxWz() ? this.mBinding.headerViewStub.oZ7qYn() : this.mBinding.headerViewStub.rjljd6i();
        LayoutMultilineCarouselRvBinding layoutMultilineCarouselRvBinding = this.mBinding;
        HomeRevampV3.hideLegacySmartIconListHeaders(viewOZ7qYn, layoutMultilineCarouselRvBinding.viewName, layoutMultilineCarouselRvBinding.subtitle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateWidgetForV2Type$0(ViewStub viewStub, View view) {
        ((ConstraintLayout.LayoutParams) this.mBinding.accRvMultilineList.getLayoutParams()).zPJpxWz = viewStub.getId();
    }

    private void updateWidgetForSmartIconListV1New(net.one97.storefront.modal.sfcommon.View view) {
        hideLegacySmartIconListHeaders();
        androidx.databinding.Gyx10a gyx10a = this.mBinding.headerViewStubV1;
        if (gyx10a.rjljd6i() != null && !gyx10a.zPJpxWz()) {
            gyx10a.rjljd6i().inflate();
        }
        hideLegacySmartIconListHeaders();
        this.mBinding.getRoot().post(new Runnable() { // from class: net.one97.storefront.view.viewholder.IvVqPzQ
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.hideLegacySmartIconListHeaders();
            }
        });
        View viewOZ7qYn = gyx10a.zPJpxWz() ? gyx10a.oZ7qYn() : null;
        HomeRevampV3.applySmartIconListRoot(viewOZ7qYn, viewOZ7qYn != null ? (TextView) viewOZ7qYn.findViewById(R.id.title_text) : null, this.recyclerView, this.customAction, (view == null || TextUtils.isEmpty(view.getTitle())) ? false : true);
        if (gyx10a.dUI84() instanceof WidgetHeaderLayoutV1BindingImpl) {
            WidgetHeaderLayoutV1BindingImpl widgetHeaderLayoutV1BindingImpl = (WidgetHeaderLayoutV1BindingImpl) gyx10a.dUI84();
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            homeRevampV3.setHeaderCtaStyle(widgetHeaderLayoutV1BindingImpl.clearText, this.customAction);
            int space_title_start = homeRevampV3.getSPACE_TITLE_START();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) widgetHeaderLayoutV1BindingImpl.titleText.getLayoutParams();
            marginLayoutParams.setMarginStart(space_title_start);
            widgetHeaderLayoutV1BindingImpl.titleText.setLayoutParams(marginLayoutParams);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) widgetHeaderLayoutV1BindingImpl.clearText.getLayoutParams();
            marginLayoutParams2.setMarginEnd(space_title_start);
            widgetHeaderLayoutV1BindingImpl.clearText.setLayoutParams(marginLayoutParams2);
        }
    }

    private void updateWidgetForV2Type() {
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.setWidgetContainerPadding(this.mBinding.accMultilineListParent, -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2(), -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2());
        widgetUtil.setWidgetContainerPadding(this.mBinding.accRvMultilineList, widgetUtil.getWLeftRightMarginV2(), -1.0f, widgetUtil.getWLeftRightMarginV2(), -1.0f);
        this.mBinding.headerViewStub.q1ORKN(new ViewStub.OnInflateListener() { // from class: net.one97.storefront.view.viewholder.CpUzy
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                this.eszJ2B0a.lambda$updateWidgetForV2Type$0(viewStub, view);
            }
        });
        androidx.databinding.Gyx10a gyx10a = this.mBinding.headerViewStub;
        if (gyx10a.rjljd6i() == null || gyx10a.zPJpxWz()) {
            return;
        }
        gyx10a.rjljd6i().inflate();
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        super.doBinding(view);
        updateAdapter(view);
        boolean zIsSmartIconListV1New = HomeRevampV3.isSmartIconListV1New(view.getType(), getStorefrontUIType(), this.customAction);
        if (!zIsSmartIconListV1New && view.getmMetaLayout() != null && !TextUtils.isEmpty(view.getmMetaLayout().getBgColor())) {
            this.mBinding.accMultilineListParent.setBackgroundColor(SFSColorUtils.getParsedColor(view.getmMetaLayout().getBgColor(), this.mBinding.getRoot().getContext(), getDefaultBgColor()));
        }
        this.mBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.ivfTYNl, view);
        this.mBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.aXYSYCVY, this);
        this.mBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.eszJ2B0a, this.customAction);
        if (zIsSmartIconListV1New) {
            hideLegacySmartIconListHeaders();
        }
        this.mBinding.executePendingBindings();
        if (zIsSmartIconListV1New) {
            HomeRevampV3.applySmartIconListRootChrome(this.mBinding.accMultilineListParent, view, this.customAction);
            updateWidgetForSmartIconListV1New(view);
        }
    }

    public void updateAdapter(net.one97.storefront.modal.sfcommon.View view) {
        RecyclerView.VI3TfJlk linearLayoutManager;
        String str;
        if (view.getMaxItemsShown() >= 1) {
            linearLayoutManager = new GridLayoutManager(this.recyclerView.getContext(), view.getMaxItemsShown(), 0, false);
            str = this.GRID;
            this.newSpanCount = view.getMaxItemsShown();
        } else if (view.getProperties() == null || view.getProperties().getRowSplitOffset() == 0 || view.getProperties().getMaxRows() == 0 || view.mItems.size() < view.getProperties().getRowSplitOffset()) {
            linearLayoutManager = new LinearLayoutManager(this.recyclerView.getContext(), 0, false);
            str = this.LINEAR;
        } else {
            linearLayoutManager = new GridLayoutManager(this.recyclerView.getContext(), view.getProperties().getMaxRows(), 0, false);
            str = this.GRID;
            this.newSpanCount = view.getProperties().getMaxRows();
        }
        String str2 = this.oldLayoutManager;
        if (str2 == null) {
            this.recyclerView.setLayoutManager(linearLayoutManager);
            this.oldLayoutManager = str;
            this.oldSpanCount = linearLayoutManager instanceof GridLayoutManager ? this.newSpanCount : -1;
        } else if (str2.equals(this.GRID) && str.equals(this.GRID) && this.oldSpanCount != this.newSpanCount) {
            this.recyclerView.setLayoutManager(linearLayoutManager);
            this.oldLayoutManager = this.GRID;
            this.oldSpanCount = this.newSpanCount;
        } else if (!this.oldLayoutManager.equals(str)) {
            this.recyclerView.setLayoutManager(linearLayoutManager);
            this.oldLayoutManager = str;
        }
        if (this.adapter.setData(view, view.getItems(), view.getId())) {
            this.recyclerView.scrollToPosition(0);
        }
        setGAData(view.getGaData());
    }
}
