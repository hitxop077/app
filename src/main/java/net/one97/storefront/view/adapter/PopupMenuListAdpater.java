package net.one97.storefront.view.adapter;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.factory.SFWidgetFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class PopupMenuListAdpater extends RecyclerView.GU39Hcg {
    private static final int MAX_ITEM_COUNT = 6;
    private IGAHandlerListener igaHandlerListener;
    private List<Item> mPageItem;
    private String verticalName;

    /* JADX INFO: compiled from: Obfuscated */
    public class PopupMenuVH extends RecyclerView.GMtmhHQ {
        private TextView emptyTxt;
        private ImageView imageView;
        private LinearLayout linearLayout;
        private ImageView notificationCount;
        private TextView title;

        public PopupMenuVH(View view) {
            super(view);
            this.title = (TextView) view.findViewById(R.id.menuText);
            this.imageView = (ImageView) view.findViewById(R.id.menuImage);
            this.linearLayout = (LinearLayout) view.findViewById(R.id.menuLatout);
            this.notificationCount = (ImageView) view.findViewById(R.id.notificationImg);
            this.emptyTxt = (TextView) view.findViewById(R.id.empty_text);
        }
    }

    public PopupMenuListAdpater(List<Item> list, IGAHandlerListener iGAHandlerListener, String str) {
        this.mPageItem = list;
        this.igaHandlerListener = iGAHandlerListener;
        this.verticalName = str;
    }

    private void addEmptyView(PopupMenuVH popupMenuVH, int i10) {
        if (this.mPageItem.size() <= 0 || i10 != this.mPageItem.size() - 1) {
            popupMenuVH.emptyTxt.setVisibility(8);
        } else {
            popupMenuVH.emptyTxt.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleClick, reason: merged with bridge method [inline-methods] */
    public void lambda$onBindViewHolder$0(View view, Item item, int i10) {
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        if (item == null || !(view.getContext() instanceof Activity)) {
            return;
        }
        if (communicationListener != null) {
            SFArtifact.getInstance().getCommunicationListener().handleDeepLink((Activity) view.getContext(), item);
        }
        IGAHandlerListener iGAHandlerListener = this.igaHandlerListener;
        if (iGAHandlerListener != null) {
            iGAHandlerListener.onItemClick(item, i10, true);
        } else if (communicationListener != null) {
            SFArtifact.getInstance().getCommunicationListener().sendCustomGTMEvents(view.getContext(), view.getContext().getString(R.string.menu_widget), !TextUtils.isEmpty(item.getmName()) ? item.getmName() : "_clicked", null, null, "/", view.getContext().getString(R.string.verticalId));
        }
    }

    private boolean isNotificountUnread(String str, String str2) {
        if (SFArtifact.getInstance().getCommunicationListener() == null || !SFArtifact.getInstance().getCommunicationListener().isNotificationUnread()) {
            return false;
        }
        return SFConstants.NOTIFICATION_NAME.equalsIgnoreCase(str2) || "notification".equalsIgnoreCase(str);
    }

    private void setImageView(PopupMenuVH popupMenuVH, Item item) {
        ImageUtility.getInstance().loadImageWithPlaceHolder(popupMenuVH.imageView, item.getmImageUrl(), false, this.verticalName, null);
    }

    private void setNotificationCount(PopupMenuVH popupMenuVH, Item item) {
        if (!isNotificountUnread(!TextUtils.isEmpty(item.getUrlType()) ? item.getUrlType() : "", TextUtils.isEmpty(item.getmName()) ? "" : item.getmName())) {
            popupMenuVH.notificationCount.setVisibility(8);
        } else if (TextUtils.isEmpty(item.getmAltImageUrl())) {
            popupMenuVH.notificationCount.setVisibility(0);
        } else {
            ImageUtility.getInstance().loadImageWithPlaceHolder(popupMenuVH.imageView, item.getmAltImageUrl(), false, this.verticalName, null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<Item> list = this.mPageItem;
        if (list != null) {
            return Math.min(list.size(), 6);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(PopupMenuVH popupMenuVH, final int i10) {
        final Item item = this.mPageItem.get(i10);
        if (item != null) {
            item.setParentType(SFWidgetFactory.TYPE_HEADER_MENU);
            popupMenuVH.title.setText(item.getmName());
            CharSequence text = popupMenuVH.title.getText();
            LinearLayout linearLayout = popupMenuVH.linearLayout;
            if (TextUtils.isEmpty(text)) {
                text = item.getmName();
            }
            linearLayout.setContentDescription(text);
            setImageView(popupMenuVH, item);
            popupMenuVH.linearLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.adapter.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.lambda$onBindViewHolder$0(item, i10, view);
                }
            });
            setNotificationCount(popupMenuVH, item);
            IGAHandlerListener iGAHandlerListener = this.igaHandlerListener;
            if (iGAHandlerListener != null) {
                iGAHandlerListener.fireImpression(item, i10);
            }
            addEmptyView(popupMenuVH, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public PopupMenuVH onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new PopupMenuVH(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.sf_header_menu_item, viewGroup, false));
    }
}
