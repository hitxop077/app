package net.one97.storefront.view.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SFItemRVAdapter extends RecyclerView.GU39Hcg {
    private final CustomAction customAction;
    private IGAHandlerListener igaHandlerListener;
    private String mClassType;
    private Map<String, Object> mGAData;
    protected final List<Item> mItemList = new ArrayList();
    private String mType;
    private View mView;
    private String ratio;
    String requestID;
    Long viewId;

    public SFItemRVAdapter(View view, List<Item> list, IGAHandlerListener iGAHandlerListener, Long l10, CustomAction customAction) {
        this.igaHandlerListener = iGAHandlerListener;
        this.customAction = customAction;
        updateVariables(view, list, l10);
    }

    private void fireGAForAttach(SFItemRVViewHolder sFItemRVViewHolder) {
        try {
            if (sFItemRVViewHolder.getAdapterPosition() < this.mItemList.size()) {
                sFItemRVViewHolder.handleGAImpression(this.mItemList.get(sFItemRVViewHolder.getAdapterPosition()), sFItemRVViewHolder.getAdapterPosition());
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    private String getRequestId() {
        return (SFArtifact.getInstance() == null || SFArtifact.getInstance().getCommunicationListener() == null) ? "" : SFArtifact.getInstance().getCommunicationListener().getClientRequestID();
    }

    public List<Item> getCurrentItemList() {
        return this.mItemList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        String str = this.mType;
        if (str == null || !str.equals(ViewHolderFactory.TYPE_SMART_ICON_GRID) || this.mItemList.size() < 8) {
            return this.mItemList.size();
        }
        return 8;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return this.mView.getType().equalsIgnoreCase(ViewHolderFactory.TYPE_CAROUSEL_BS1) ? ViewHolderFactory.getViewType(ViewHolderFactory.TYPE_CAROUSEL_BS1) : super.getItemViewType(i10);
    }

    public Map<String, Object> getmGAData() {
        return this.mGAData;
    }

    public View getmView() {
        return this.mView;
    }

    public boolean setData(View view, List<Item> list, Long l10) {
        boolean z10 = Objects.hash(view.getId(), view.getAdRequestId()) != Objects.hash(this.viewId, this.requestID);
        updateVariables(view, list, l10);
        notifyDataSetChanged();
        return z10;
    }

    public void updateVariables(View view, List<Item> list, Long l10) {
        if (view != null) {
            this.mView = view;
            this.mType = view.getType();
            this.mGAData = view.getGaData();
            this.mClassType = view.getClassName();
            if (view.getmMetaLayout() != null) {
                this.ratio = view.getmMetaLayout().getAspectRatio();
            }
        }
        this.mItemList.clear();
        if (list != null) {
            this.mItemList.addAll(list);
        }
        this.viewId = l10;
        this.requestID = getRequestId();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SFItemRVViewHolder sFItemRVViewHolder, int i10) {
        Item item = this.mItemList.get(i10);
        if (item != null) {
            item.setGaData(this.mGAData);
            item.setRatio(this.ratio);
            item.setSpanCount(this.mItemList.size());
            sFItemRVViewHolder.bindItem(item, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFItemRVViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        SFPreInflateLayoutManager.INSTANCE.logD("Child RV SFitemRVAdapter " + this.mType);
        return ItemViewHolderFactory.getSFItemRVViewHolder(viewGroup, this.mType, this.igaHandlerListener, this.customAction, this.mClassType, null, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewAttachedToWindow(SFItemRVViewHolder sFItemRVViewHolder) {
        super.onViewAttachedToWindow((RecyclerView.GMtmhHQ) sFItemRVViewHolder);
        fireGAForAttach(sFItemRVViewHolder);
        SFBaseViewHolder.handleTooltipForItem(this.mItemList.get(sFItemRVViewHolder.getAdapterPosition()), sFItemRVViewHolder.getAdapterPosition(), sFItemRVViewHolder, this.customAction);
    }

    public SFItemRVAdapter(IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        this.igaHandlerListener = iGAHandlerListener;
        this.customAction = customAction;
    }
}
