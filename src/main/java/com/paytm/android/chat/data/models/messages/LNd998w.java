package com.paytm.android.chat.data.models.messages;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.subWallet.PassbookSubwalletActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w extends ChatMessageDataModel implements IJRDataModel {
    public static final int $stable = 8;
    private int animationCount;
    private int animationStatus;
    private boolean canShowAnimation;
    private MY3jR data;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\b\n\u0002\b4\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u001c\u0010\u000eR$\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u000eR$\u0010 \u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\n\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u000eR$\u0010#\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\n\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u000eR$\u0010&\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\n\u001a\u0004\b'\u0010\f\"\u0004\b(\u0010\u000eR*\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0015\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010\u0019R$\u0010,\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\n\u001a\u0004\b-\u0010\f\"\u0004\b.\u0010\u000eR$\u0010/\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\n\u001a\u0004\b0\u0010\f\"\u0004\b1\u0010\u000eR$\u00102\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\n\u001a\u0004\b3\u0010\f\"\u0004\b4\u0010\u000eR$\u00105\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\n\u001a\u0004\b6\u0010\f\"\u0004\b7\u0010\u000eR*\u00108\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0015\u001a\u0004\b9\u0010\u0017\"\u0004\b:\u0010\u0019R$\u0010;\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010\n\u001a\u0004\b<\u0010\f\"\u0004\b=\u0010\u000eR$\u0010?\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010E\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010\n\u001a\u0004\bF\u0010\f\"\u0004\bG\u0010\u000eR$\u0010H\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010\n\u001a\u0004\bI\u0010\f\"\u0004\bJ\u0010\u000eR$\u0010K\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010\n\u001a\u0004\bL\u0010\f\"\u0004\bM\u0010\u000eR\"\u0010N\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010T\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010\n\u001a\u0004\bU\u0010\f\"\u0004\bV\u0010\u000eR$\u0010W\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010]\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010\n\u001a\u0004\b^\u0010\f\"\u0004\b_\u0010\u000eR$\u0010`\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b`\u0010\n\u001a\u0004\ba\u0010\f\"\u0004\bb\u0010\u000eR$\u0010c\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bc\u0010\n\u001a\u0004\bd\u0010\f\"\u0004\be\u0010\u000eR$\u0010f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bf\u0010\n\u001a\u0004\bg\u0010\f\"\u0004\bh\u0010\u000eR\"\u0010i\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bi\u0010O\u001a\u0004\bj\u0010Q\"\u0004\bk\u0010SR$\u0010l\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bl\u0010\n\u001a\u0004\bm\u0010\f\"\u0004\bn\u0010\u000eR*\u0010o\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010\u0015\u001a\u0004\bp\u0010\u0017\"\u0004\bq\u0010\u0019¨\u0006r"}, d2 = {"Lcom/paytm/android/chat/data/models/messages/LNd998w$MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "", "isMe", "", "getPreviewText", "(Z)Ljava/lang/String;", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "desc", "getDesc", "setDesc", "", "Lcom/paytm/android/chat/bean/MY3jR;", "cta", "Ljava/util/List;", "getCta", "()Ljava/util/List;", "setCta", "(Ljava/util/List;)V", "preview_text", "getPreview_text", "setPreview_text", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "getImageUrl", "setImageUrl", "s_tl", "getS_tl", "setS_tl", "s_ds", "getS_ds", "setS_ds", "s_img", "getS_img", "setS_img", "s_cta", "getS_cta", "setS_cta", "s_p", "getS_p", "setS_p", "r_tl", "getR_tl", "setR_tl", "r_ds", "getR_ds", "setR_ds", "r_img", "getR_img", "setR_img", "r_cta", "getR_cta", "setR_cta", "r_p", "getR_p", "setR_p", "", "t_t", "Ljava/lang/Integer;", "getT_t", "()Ljava/lang/Integer;", "setT_t", "(Ljava/lang/Integer;)V", "category", "getCategory", "setCategory", PassbookSubwalletActivity.FRAG_DISPLAY_AMOUNT, "getDisplay_amount", "setDisplay_amount", "display_updated_amount", "getDisplay_updated_amount", "setDisplay_updated_amount", "show_footer", "Z", "getShow_footer", "()Z", "setShow_footer", "(Z)V", "block_quote_text", "getBlock_quote_text", "setBlock_quote_text", "send_push", "Ljava/lang/Boolean;", "getSend_push", "()Ljava/lang/Boolean;", "setSend_push", "(Ljava/lang/Boolean;)V", "payer_name", "getPayer_name", "setPayer_name", "payee_name", "getPayee_name", "setPayee_name", "updated_amount", "getUpdated_amount", "setUpdated_amount", "amount", "getAmount", "setAmount", "show_green_tick", "getShow_green_tick", "setShow_green_tick", "mapperInfoType", "getMapperInfoType", "setMapperInfoType", "hideForArrayList", "getHideForArrayList", "setHideForArrayList", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MY3jR implements IJRDataModel {
        public static final int $stable = 8;

        @SerializedName("amount")
        private String amount;

        @SerializedName("block_quote_text")
        private String block_quote_text;

        @SerializedName("category")
        private String category;

        @SerializedName("cta")
        private List<com.paytm.android.chat.bean.MY3jR> cta;

        @SerializedName("desc")
        private String desc;

        @SerializedName(PassbookSubwalletActivity.FRAG_DISPLAY_AMOUNT)
        private String display_amount;

        @SerializedName("display_updated_amount")
        private String display_updated_amount;

        @SerializedName("hf")
        private List<String> hideForArrayList;

        @SerializedName(p497q7.SFMiYa.KEY_CONTACT_IMAGEURL)
        private String imageUrl;

        @SerializedName("mapperInfoType")
        private String mapperInfoType;

        @SerializedName("payee_name")
        private String payee_name;

        @SerializedName("payer_name")
        private String payer_name;

        @SerializedName("preview_text")
        private String preview_text;

        @SerializedName("r_cta")
        private List<com.paytm.android.chat.bean.MY3jR> r_cta;

        @SerializedName("r_ds")
        private String r_ds;

        @SerializedName("r_img")
        private String r_img;

        @SerializedName("r_p")
        private String r_p;

        @SerializedName("r_tl")
        private String r_tl;

        @SerializedName("s_cta")
        private List<com.paytm.android.chat.bean.MY3jR> s_cta;

        @SerializedName("s_ds")
        private String s_ds;

        @SerializedName("s_img")
        private String s_img;

        @SerializedName("s_p")
        private String s_p;

        @SerializedName("s_tl")
        private String s_tl;

        @SerializedName("show_footer")
        private boolean show_footer;

        @SerializedName("show_green_tick")
        private boolean show_green_tick;

        @SerializedName("title")
        private String title;

        @SerializedName("updated_amount")
        private String updated_amount;

        @SerializedName("t_t")
        private Integer t_t = -1;

        @SerializedName("send_push")
        private Boolean send_push = Boolean.FALSE;

        public final String getAmount() {
            return this.amount;
        }

        public final String getBlock_quote_text() {
            return this.block_quote_text;
        }

        public final String getCategory() {
            return this.category;
        }

        public final List<com.paytm.android.chat.bean.MY3jR> getCta() {
            return this.cta;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final String getDisplay_amount() {
            return this.display_amount;
        }

        public final String getDisplay_updated_amount() {
            return this.display_updated_amount;
        }

        public final List<String> getHideForArrayList() {
            return this.hideForArrayList;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final String getMapperInfoType() {
            return this.mapperInfoType;
        }

        public final String getPayee_name() {
            return this.payee_name;
        }

        public final String getPayer_name() {
            return this.payer_name;
        }

        public final String getPreviewText(boolean isMe) {
            if (isMe && !TextUtils.isEmpty(this.s_p)) {
                return this.s_p;
            }
            if (!isMe && !TextUtils.isEmpty(this.r_p)) {
                return this.r_p;
            }
            if (TextUtils.isEmpty(this.preview_text)) {
                return null;
            }
            return this.preview_text;
        }

        public final String getPreview_text() {
            return this.preview_text;
        }

        public final List<com.paytm.android.chat.bean.MY3jR> getR_cta() {
            return this.r_cta;
        }

        public final String getR_ds() {
            return this.r_ds;
        }

        public final String getR_img() {
            return this.r_img;
        }

        public final String getR_p() {
            return this.r_p;
        }

        public final String getR_tl() {
            return this.r_tl;
        }

        public final List<com.paytm.android.chat.bean.MY3jR> getS_cta() {
            return this.s_cta;
        }

        public final String getS_ds() {
            return this.s_ds;
        }

        public final String getS_img() {
            return this.s_img;
        }

        public final String getS_p() {
            return this.s_p;
        }

        public final String getS_tl() {
            return this.s_tl;
        }

        public final Boolean getSend_push() {
            return this.send_push;
        }

        public final boolean getShow_footer() {
            return this.show_footer;
        }

        public final boolean getShow_green_tick() {
            return this.show_green_tick;
        }

        public final Integer getT_t() {
            return this.t_t;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUpdated_amount() {
            return this.updated_amount;
        }

        public final void setAmount(String str) {
            this.amount = str;
        }

        public final void setBlock_quote_text(String str) {
            this.block_quote_text = str;
        }

        public final void setCategory(String str) {
            this.category = str;
        }

        public final void setCta(List<com.paytm.android.chat.bean.MY3jR> list) {
            this.cta = list;
        }

        public final void setDesc(String str) {
            this.desc = str;
        }

        public final void setDisplay_amount(String str) {
            this.display_amount = str;
        }

        public final void setDisplay_updated_amount(String str) {
            this.display_updated_amount = str;
        }

        public final void setHideForArrayList(List<String> list) {
            this.hideForArrayList = list;
        }

        public final void setImageUrl(String str) {
            this.imageUrl = str;
        }

        public final void setMapperInfoType(String str) {
            this.mapperInfoType = str;
        }

        public final void setPayee_name(String str) {
            this.payee_name = str;
        }

        public final void setPayer_name(String str) {
            this.payer_name = str;
        }

        public final void setPreview_text(String str) {
            this.preview_text = str;
        }

        public final void setR_cta(List<com.paytm.android.chat.bean.MY3jR> list) {
            this.r_cta = list;
        }

        public final void setR_ds(String str) {
            this.r_ds = str;
        }

        public final void setR_img(String str) {
            this.r_img = str;
        }

        public final void setR_p(String str) {
            this.r_p = str;
        }

        public final void setR_tl(String str) {
            this.r_tl = str;
        }

        public final void setS_cta(List<com.paytm.android.chat.bean.MY3jR> list) {
            this.s_cta = list;
        }

        public final void setS_ds(String str) {
            this.s_ds = str;
        }

        public final void setS_img(String str) {
            this.s_img = str;
        }

        public final void setS_p(String str) {
            this.s_p = str;
        }

        public final void setS_tl(String str) {
            this.s_tl = str;
        }

        public final void setSend_push(Boolean bool) {
            this.send_push = bool;
        }

        public final void setShow_footer(boolean z10) {
            this.show_footer = z10;
        }

        public final void setShow_green_tick(boolean z10) {
            this.show_green_tick = z10;
        }

        public final void setT_t(Integer num) {
            this.t_t = num;
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public final void setUpdated_amount(String str) {
            this.updated_amount = str;
        }
    }

    @Override // com.paytm.android.chat.data.models.messages.ChatMessageDataModel
    public Object clone() throws CloneNotSupportedException {
        try {
            Object objClone = super.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.paytm.android.chat.data.models.messages.ChatGenericMessageDataModel");
            return (LNd998w) objClone;
        } catch (CloneNotSupportedException unused) {
            LNd998w lNd998w = new LNd998w();
            lNd998w.data = this.data;
            clone(lNd998w);
            return lNd998w;
        }
    }

    public final int getAnimationCount() {
        return this.animationCount;
    }

    public final int getAnimationStatus() {
        return this.animationStatus;
    }

    public final boolean getCanShowAnimation() {
        return this.canShowAnimation;
    }

    public final MY3jR getData() {
        return this.data;
    }

    public final void setAnimationCount(int i10) {
        this.animationCount = i10;
    }

    public final void setAnimationStatus(int i10) {
        this.animationStatus = i10;
    }

    public final void setCanShowAnimation(boolean z10) {
        this.canShowAnimation = z10;
    }

    public final void setData(MY3jR mY3jR) {
        this.data = mY3jR;
    }
}
