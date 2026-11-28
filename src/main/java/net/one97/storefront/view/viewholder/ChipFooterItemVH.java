package net.one97.storefront.view.viewholder;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import java.util.HashMap;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.ItemPillBinding;
import net.one97.storefront.ga.GaBuilder;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.threading.Task;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ChipFooterItemVH extends SFItemRVViewHolder {
    private final float IMAGEVIEW_MARGINEND;
    private final float IMAGEVIEW_WIDTH;
    private final float MAX_CELL_WIDTH;
    private final int MAX_TEXT_LENGTH;
    private final float PILLS_PADDING;
    private final ItemPillBinding dataBinding;

    public ChipFooterItemVH(ItemPillBinding itemPillBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, boolean z10, boolean z11, View view) {
        super(itemPillBinding, iGAHandlerListener, customAction);
        this.MAX_CELL_WIDTH = 200.0f;
        this.MAX_TEXT_LENGTH = 32;
        this.PILLS_PADDING = 8.0f;
        this.IMAGEVIEW_WIDTH = 16.0f;
        this.IMAGEVIEW_MARGINEND = 4.0f;
        this.dataBinding = itemPillBinding;
        if (z10) {
            ((ViewGroup.MarginLayoutParams) itemPillBinding.accItemPill.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) itemPillBinding.accItemPill.getLayoutParams()).bottomMargin = 0;
        }
        if ("v1".equals(SFUtils.getStorefrontUIType(customAction))) {
            setupVHForHomeRevampV3();
        }
        itemPillBinding.setVariable(BR.view, view);
        itemPillBinding.setVariable(BR.isSubView, Boolean.valueOf(z11));
        enableItemClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireCustomEvent(final Item item, final int i10) {
        if (item == null || !SFArtifact.isSFListenerAvailable()) {
            return;
        }
        Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.view.viewholder.XR9Xco
            @Override // java.lang.Runnable
            public final void run() {
                ChipFooterItemVH.mK94T(item, i10);
            }
        });
    }

    public static /* synthetic */ void mK94T(Item item, int i10) {
        SFArtifact sFArtifact = SFArtifact.getInstance();
        Context context = sFArtifact != null ? sFArtifact.getContext() : null;
        if (sFArtifact == null || context == null) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        if (item.getScreenName() != null) {
            map.put("screenName", item.getScreenName());
        }
        if (item.getVerticalName() != null) {
            map.put("vertical_name", item.getVerticalName());
        }
        if (item.getItemType() != null) {
            map.put("item_type", item.getItemType());
        }
        if (item.getmId() != null) {
            map.put("item_id", item.getmId());
        }
        if (item.getParentType() != null) {
            map.put("event_category", item.getParentType());
        }
        map.put("event_action", SFConstants.UPI_ID_long_press_copied);
        map.put(GAUtil.EVENT, "custom_event");
        if (item.getStorefrontId() != null) {
            map.put(GAUtil.STOREFRONT_ID, item.getStorefrontId());
        }
        if (item.getParentId() != null) {
            map.put("view_id", item.getParentId());
        }
        map.put("item_pos", Integer.valueOf(i10 + 1));
        map.put("is_dark", Boolean.valueOf(sFArtifact.getCommunicationListener().isDarkThemeEnabled(context)));
        map.put("position", GaBuilder.getSlotPostion(item, i10, item.getParentBindPosition()));
        sFArtifact.getCommunicationListener().sendCustomEventWithMap("custom_event", map, context);
    }

    private void setBorderAndBgColor(Item item) {
        int i10 = this.dataBinding.getIsSubView().booleanValue() ? R.color.color_F5F5F5 : R.color.white;
        WidgetUtil.INSTANCE.updateContainerBackground((android.view.View) this.dataBinding.accItemPill, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_BG_COLOR, i10, item.getLayout() != null ? item.getLayout().getBgColor() : null, getmCustomAction()), SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.ITEM_BORDER, i10, item.getLayout() != null ? item.getLayout().getBorderColor() : null, getmCustomAction()), (Integer) 1);
    }

    private void setCustomFont(SFRobotoTextView sFRobotoTextView, SFRobotoTextView sFRobotoTextView2, boolean z10, boolean z11) {
        LogUtils.d("CustomFont", sFRobotoTextView + "bold = " + z10 + " rightText = " + sFRobotoTextView2 + " bold = " + z11);
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        Context context = sFRobotoTextView.getContext();
        String str = SFConstants.INTER_MEDIUM;
        companion.setCustomFont(sFRobotoTextView, context, z10 ? SFConstants.INTER_BOLD : SFConstants.INTER_MEDIUM);
        Context context2 = sFRobotoTextView2.getContext();
        if (z11) {
            str = SFConstants.INTER_BOLD;
        }
        companion.setCustomFont(sFRobotoTextView2, context2, str);
    }

    private void setItemWidth(Item item) {
        String str = TextUtils.isEmpty(item.getmName()) ? item.getmTitle() : item.getmName();
        int iConvertDpToPixel = ViewUtils.convertDpToPixel(184.0f, this.dataBinding.getRoot().getContext());
        if (!StringUtils.isEmpty(str) && str.length() > 32 && !StringUtils.isEmpty(item.getmImageUrl())) {
            iConvertDpToPixel -= ViewUtils.convertDpToPixel(20.0f, this.dataBinding.getRoot().getContext());
        }
        this.dataBinding.name.setMaxWidth(iConvertDpToPixel);
        this.dataBinding.label.setMaxWidth(iConvertDpToPixel);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void attachItem(Item item) {
        super.attachItem(this.dataBinding.getItem());
        handleGAImpression(this.dataBinding.getItem(), getAdapterPosition());
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(final Item item, final int i10) {
        setGAData(item.getGaData());
        setItemWidth(item);
        setBorderAndBgColor(item);
        this.dataBinding.setVariable(BR.item, item);
        this.dataBinding.setVariable(BR.position, Integer.valueOf(i10));
        this.dataBinding.setVariable(BR.customAction, getmCustomAction());
        String str = "";
        if (!SFConstants.RECCO_TYPE.equalsIgnoreCase(item.getItemType())) {
            this.dataBinding.setLeftText(item.getmName());
            this.dataBinding.setRightText(item.getLayout() != null ? item.getLayout().getmLabel() : "");
            this.dataBinding.setImageUrl(item.getmImageUrl());
        } else if (SFConstants.P2P_REMINDER.equalsIgnoreCase(item.getDataType())) {
            String itemSubtitle = !StringUtils.isEmpty(item.getItemSubtitle()) ? item.getItemSubtitle() : "";
            this.dataBinding.setLeftText(item.getmName());
            if (!StringUtils.isEmpty(this.dataBinding.getLeftText()) && !StringUtils.isEmpty(itemSubtitle)) {
                str = ": ";
            }
            this.dataBinding.setRightText(str + itemSubtitle);
            this.dataBinding.setImageUrl(item.getmImageUrl());
        } else {
            if (SFConstants.PAYMENT.equalsIgnoreCase(item.getDataType())) {
                String str2 = !StringUtils.isEmpty(item.getmName()) ? item.getmName() : "";
                this.dataBinding.setLeftText(item.getCta() != null ? item.getCta().getTitle() : "");
                String str3 = (StringUtils.isEmpty(this.dataBinding.getLeftText()) || StringUtils.isEmpty(str2)) ? "" : "- ";
                this.dataBinding.setRightText(str3 + str2);
                this.dataBinding.setImageUrl(item.getCta() != null ? item.getCta().getIconImageUrl() : "");
            } else {
                String str4 = !StringUtils.isEmpty(item.getmTitle()) ? item.getmTitle() : "";
                this.dataBinding.setLeftText(item.getmName());
                if (!StringUtils.isEmpty(this.dataBinding.getLeftText()) && !StringUtils.isEmpty(str4)) {
                    str = "- ";
                }
                this.dataBinding.setRightText(str + str4);
                this.dataBinding.setImageUrl(item.getmImageUrl());
            }
        }
        MetaDetails metaDetails = (MetaDetails) item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null);
        if (this.dataBinding.getImageUrl() != null || SFConstants.COLLECT.equalsIgnoreCase(item.getDataType())) {
            this.dataBinding.thumbnail.setVisibility(0);
        } else {
            this.dataBinding.thumbnail.setVisibility(8);
        }
        int i11 = R.drawable.sfs_grid_default_placeholder;
        if (SFConstants.COLLECT.equalsIgnoreCase(item.getDataType())) {
            i11 = SFUtils.isDarkUIType(getmCustomAction()) ? R.drawable.sf_bhim_dark_placeholder : R.drawable.sf_bhim_light_placeholder;
        } else if (SFUtils.isDarkUIType(getmCustomAction())) {
            i11 = R.drawable.sf_smart_grid_placeholder_dark;
        }
        ImageUtility imageUtility = ImageUtility.getInstance();
        ItemPillBinding itemPillBinding = this.dataBinding;
        imageUtility.loadImageWithPlaceHolder(itemPillBinding.thumbnail, itemPillBinding.getImageUrl(), 0, true, this.dataBinding.thumbnail.getContext(), item.getVerticalName(), fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i11), null, metaDetails);
        boolean z10 = item.getCustomProperties().getBoolean("llabel_bold");
        boolean z11 = item.getCustomProperties().getBoolean("rlabel_bold");
        this.dataBinding.setIsLeftTextBold(Boolean.valueOf(z10));
        this.dataBinding.setIsRightTextBold(Boolean.valueOf(z11));
        ItemPillBinding itemPillBinding2 = this.dataBinding;
        setCustomFont(itemPillBinding2.name, itemPillBinding2.label, z10, z11);
        if (SFConstants.UPI_LITE_PRIMARY_VPA.equalsIgnoreCase(item.getTag())) {
            this.dataBinding.accItemPill.setOnLongClickListener(new android.view.View.OnLongClickListener() { // from class: net.one97.storefront.view.viewholder.ChipFooterItemVH.1
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(android.view.View view) {
                    if (!SFConstants.UPI_LITE_PRIMARY_VPA.equalsIgnoreCase(item.getTag())) {
                        return true;
                    }
                    ((ClipboardManager) view.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Paytm UPI ID", item.getStateMap().getOrDefault(SFConstants.UPI_LITE_PRIMARY_VPA, "") != null ? item.getStateMap().getOrDefault(SFConstants.UPI_LITE_PRIMARY_VPA, "").toString() : ""));
                    Toast.makeText(ChipFooterItemVH.this.dataBinding.accItemPill.getContext(), ChipFooterItemVH.this.dataBinding.accItemPill.getContext().getString(R.string.upi_id_copied), 0).show();
                    ChipFooterItemVH.this.dismissTooltipOnViewAllClick();
                    ChipFooterItemVH.this.fireCustomEvent(item, i10);
                    return true;
                }
            });
        }
        this.dataBinding.executePendingBindings();
        handleTooltipForItem(item, i10);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        ItemPillBinding itemPillBinding = this.dataBinding;
        if (itemPillBinding != null) {
            return itemPillBinding.thumbnail;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void rebindItem(Item item, int i10, Bundle bundle) {
        setGAData(item.getGaData());
        this.dataBinding.setVariable(BR.item, item);
        this.dataBinding.setVariable(BR.customAction, getmCustomAction());
        attachItem(item);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void setupVHForHomeRevampV3() {
        Context context = this.dataBinding.accItemPill.getContext();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.dataBinding.thumbnail.getLayoutParams();
        marginLayoutParams.rightMargin = p497q7.LNd998w.osx7Pl0E(6);
        this.dataBinding.thumbnail.setLayoutParams(marginLayoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.dataBinding.accItemPill.getLayoutParams();
        marginLayoutParams2.height = p497q7.LNd998w.osx7Pl0E(36);
        this.dataBinding.accItemPill.setLayoutParams(marginLayoutParams2);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.setWidgetContainerPadding(this.dataBinding.accItemPill, p497q7.LNd998w.osx7Pl0E(12), p497q7.LNd998w.osx7Pl0E(8), p497q7.LNd998w.osx7Pl0E(12), p497q7.LNd998w.osx7Pl0E(8));
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        homeRevampV3.setItemTextStyle(this.dataBinding.label, getmCustomAction());
        homeRevampV3.setItemTextStyle(this.dataBinding.name, getmCustomAction());
        this.dataBinding.accItemPill.setBackground(widgetUtil.getCustomBackground(context, resolveColorInVH(SFPalette.BG.VIEW_BG_COLOR, (String) null, R.color.sf_white), p497q7.LNd998w.osx7Pl0E(2000), 0, 0, null, null));
        this.dataBinding.accItemPill.setForeground(widgetUtil.setCustomForeground(context, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(2000)), getmCustomAction()));
    }
}
