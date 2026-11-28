package com.paytm.android.chat.bean.jsonbean;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.chat.bean.CtaType;
import com.paytm.android.chat.data.models.messages.ChatMessageDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class AdminMessageBean extends ChatMessageDataModel {
    public ArrayList njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements IJRDataModel {

        @SerializedName("btnText")
        private String btnText;

        @SerializedName("deeplink")
        private String deeplink;

        @SerializedName("d")
        private String description;

        @SerializedName(p497q7.SFMiYa.KEY_CONTACT_IMAGEURL)
        private String imageUrl;

        @SerializedName("t")
        private String title;

        @SerializedName("type")
        private String type;

        public String getBtnText() {
            return this.btnText;
        }

        public String getDeeplink() {
            return this.deeplink;
        }

        public String getDescription() {
            return this.description;
        }

        public String getImageUrl() {
            return this.imageUrl;
        }

        public String getTitle() {
            return this.title;
        }

        public CtaType getType() {
            return CtaType.INSTANCE.eszJ2B0a(this.type);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements IJRDataModel {

        @SerializedName(SFConstants.LEFT)
        private String left;

        @SerializedName(SFConstants.RIGHT)
        private String right;

        public String getLeft() {
            return this.left;
        }

        public String getRight() {
            return this.right;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements IJRDataModel {

        @SerializedName("d")
        private RFQ3AA8 data;

        @SerializedName("preview_text")
        private String previewText;

        @SerializedName("send_push")
        private boolean sendPush;

        @SerializedName("uiInfo")
        private LNd998w uiInfo;

        @SerializedName("u_id")
        private String userId;

        public RFQ3AA8 getData() {
            return this.data;
        }

        public String getPreviewText() {
            return this.previewText;
        }

        public LNd998w getUiInfo() {
            return this.uiInfo;
        }

        public String getUserId() {
            return this.userId;
        }

        public boolean isSendPushEnabled() {
            return this.sendPush;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements IJRDataModel {

        @SerializedName("cta")
        private ArrayList<Object> ctaArray;

        @SerializedName("cta_d")
        private AAnYcst ctaDetail;

        @SerializedName("msg")
        private String message;

        @SerializedName("title")
        private String title;

        public ArrayList<Object> getCtaArray() {
            return this.ctaArray;
        }

        public AAnYcst getCtaDetail() {
            return this.ctaDetail;
        }

        public String getMessage() {
            return this.message;
        }

        public String getTitle() {
            return this.title;
        }
    }

    @Override // com.paytm.android.chat.data.models.messages.ChatMessageDataModel
    public Object clone() {
        try {
            return (AdminMessageBean) super.clone();
        } catch (CloneNotSupportedException unused) {
            AdminMessageBean adminMessageBean = new AdminMessageBean();
            adminMessageBean.njNibPNp = this.njNibPNp;
            clone(adminMessageBean);
            return adminMessageBean;
        }
    }

    public ArrayList oZ7qYn() {
        return this.njNibPNp;
    }

    public ArrayList rjljd6i(String str) {
        try {
            this.njNibPNp = (ArrayList) new Gson().fromJson(str, new TypeToken<ArrayList<MY3jR>>() { // from class: com.paytm.android.chat.bean.jsonbean.AdminMessageBean.1
            }.getType());
        } catch (Exception unused) {
        }
        if (this.njNibPNp == null) {
            this.njNibPNp = new ArrayList();
        }
        return this.njNibPNp;
    }
}
