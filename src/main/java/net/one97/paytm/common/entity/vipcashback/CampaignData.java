package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import p411nc.AAnYcst;
import p411nc.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0003\u000b\f\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0005\u001a\b\u0018\u00010\u0004R\u00020\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/CampaignData;", "Lnc/AAnYcst;", "<init>", "()V", "Lnet/one97/paytm/common/entity/vipcashback/CampaignData$Data;", "data", "Lnet/one97/paytm/common/entity/vipcashback/CampaignData$Data;", "getData", "()Lnet/one97/paytm/common/entity/vipcashback/CampaignData$Data;", "setData", "(Lnet/one97/paytm/common/entity/vipcashback/CampaignData$Data;)V", "Data", "TagViewLayoutModel", "TagItemLayoutModel", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CampaignData extends AAnYcst {
    public static final int $stable = 8;

    @SerializedName("data")
    private Data data;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR(\u0010\r\u001a\b\u0018\u00010\u000bR\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u0014\u001a\b\u0018\u00010\u0013R\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R6\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aj\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/CampaignData$Data;", "", "<init>", "(Lnet/one97/paytm/common/entity/vipcashback/CampaignData;)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "Lnet/one97/paytm/common/entity/vipcashback/CampaignData$TagViewLayoutModel;", "Lnet/one97/paytm/common/entity/vipcashback/CampaignData;", SFConstants.KEY_VIEW_LAYOUT, "Lnet/one97/paytm/common/entity/vipcashback/CampaignData$TagViewLayoutModel;", "getTagViewLayoutModel", "()Lnet/one97/paytm/common/entity/vipcashback/CampaignData$TagViewLayoutModel;", "setTagViewLayoutModel", "(Lnet/one97/paytm/common/entity/vipcashback/CampaignData$TagViewLayoutModel;)V", "Lnet/one97/paytm/common/entity/vipcashback/CampaignData$TagItemLayoutModel;", SFConstants.KEY_ITEM_LAYOUT, "Lnet/one97/paytm/common/entity/vipcashback/CampaignData$TagItemLayoutModel;", "getTagItemLayoutModel", "()Lnet/one97/paytm/common/entity/vipcashback/CampaignData$TagItemLayoutModel;", "setTagItemLayoutModel", "(Lnet/one97/paytm/common/entity/vipcashback/CampaignData$TagItemLayoutModel;)V", "Ljava/util/ArrayList;", "Lnc/MY3jR;", "Lkotlin/collections/ArrayList;", "campaignsList", "Ljava/util/ArrayList;", "getCampaignsList", "()Ljava/util/ArrayList;", "setCampaignsList", "(Ljava/util/ArrayList;)V", "", "isNext", "Z", "()Z", "setNext", "(Z)V", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class Data {

        @SerializedName("campaigns")
        private ArrayList<MY3jR> campaignsList;

        @SerializedName("is_next")
        private boolean isNext;

        @SerializedName(SFConstants.KEY_ITEM_LAYOUT)
        private TagItemLayoutModel tagItemLayoutModel;

        @SerializedName(SFConstants.KEY_VIEW_LAYOUT)
        private TagViewLayoutModel tagViewLayoutModel;

        @SerializedName("title")
        private String title;

        public Data() {
        }

        public final ArrayList<MY3jR> getCampaignsList() {
            return this.campaignsList;
        }

        public final TagItemLayoutModel getTagItemLayoutModel() {
            return this.tagItemLayoutModel;
        }

        public final TagViewLayoutModel getTagViewLayoutModel() {
            return this.tagViewLayoutModel;
        }

        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: isNext, reason: from getter */
        public final boolean getIsNext() {
            return this.isNext;
        }

        public final void setCampaignsList(ArrayList<MY3jR> arrayList) {
            this.campaignsList = arrayList;
        }

        public final void setNext(boolean z10) {
            this.isNext = z10;
        }

        public final void setTagItemLayoutModel(TagItemLayoutModel tagItemLayoutModel) {
            this.tagItemLayoutModel = tagItemLayoutModel;
        }

        public final void setTagViewLayoutModel(TagViewLayoutModel tagViewLayoutModel) {
            this.tagViewLayoutModel = tagViewLayoutModel;
        }

        public final void setTitle(String str) {
            this.title = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR \u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/CampaignData$TagItemLayoutModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "(Lnet/one97/paytm/common/entity/vipcashback/CampaignData;)V", Item.KEY_CTA_BG_COLOR, "", "getBg_color", "()Ljava/lang/String;", "setBg_color", "(Ljava/lang/String;)V", Item.KEY_CTA_BORDER_COLOR, "getBorder_color", "setBorder_color", "title_text_color", "getTitle_text_color", "setTitle_text_color", "subtitle_text_color", "getSubtitle_text_color", "setSubtitle_text_color", "outline_color", "getOutline_color", "setOutline_color", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class TagItemLayoutModel implements IJRDataModel {

        @SerializedName(Item.KEY_CTA_BG_COLOR)
        private String bg_color;

        @SerializedName(Item.KEY_CTA_BORDER_COLOR)
        private String border_color;

        @SerializedName("outline_color")
        private String outline_color;

        @SerializedName("subtitle_text_color")
        private String subtitle_text_color;

        @SerializedName("title_text_color")
        private String title_text_color;

        public TagItemLayoutModel() {
        }

        public final String getBg_color() {
            return this.bg_color;
        }

        public final String getBorder_color() {
            return this.border_color;
        }

        public final String getOutline_color() {
            return this.outline_color;
        }

        public final String getSubtitle_text_color() {
            return this.subtitle_text_color;
        }

        public final String getTitle_text_color() {
            return this.title_text_color;
        }

        public final void setBg_color(String str) {
            this.bg_color = str;
        }

        public final void setBorder_color(String str) {
            this.border_color = str;
        }

        public final void setOutline_color(String str) {
            this.outline_color = str;
        }

        public final void setSubtitle_text_color(String str) {
            this.subtitle_text_color = str;
        }

        public final void setTitle_text_color(String str) {
            this.title_text_color = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR \u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/CampaignData$TagViewLayoutModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "(Lnet/one97/paytm/common/entity/vipcashback/CampaignData;)V", Item.KEY_CTA_BG_COLOR, "", "getBg_color", "()Ljava/lang/String;", "setBg_color", "(Ljava/lang/String;)V", Item.KEY_CTA_BORDER_COLOR, "getBorder_color", "setBorder_color", "title_text_color", "getTitle_text_color", "setTitle_text_color", "subtitle_text_color", "getSubtitle_text_color", "setSubtitle_text_color", "outline_color", "getOutline_color", "setOutline_color", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class TagViewLayoutModel implements IJRDataModel {

        @SerializedName(Item.KEY_CTA_BG_COLOR)
        private String bg_color;

        @SerializedName(Item.KEY_CTA_BORDER_COLOR)
        private String border_color;

        @SerializedName("outline_color")
        private String outline_color;

        @SerializedName("subtitle_text_color")
        private String subtitle_text_color;

        @SerializedName("title_text_color")
        private String title_text_color;

        public TagViewLayoutModel() {
        }

        public final String getBg_color() {
            return this.bg_color;
        }

        public final String getBorder_color() {
            return this.border_color;
        }

        public final String getOutline_color() {
            return this.outline_color;
        }

        public final String getSubtitle_text_color() {
            return this.subtitle_text_color;
        }

        public final String getTitle_text_color() {
            return this.title_text_color;
        }

        public final void setBg_color(String str) {
            this.bg_color = str;
        }

        public final void setBorder_color(String str) {
            this.border_color = str;
        }

        public final void setOutline_color(String str) {
            this.outline_color = str;
        }

        public final void setSubtitle_text_color(String str) {
            this.subtitle_text_color = str;
        }

        public final void setTitle_text_color(String str) {
            this.title_text_color = str;
        }
    }

    public final Data getData() {
        return this.data;
    }

    public final void setData(Data data) {
        this.data = data;
    }
}
