package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRTrainRecentBooking extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private RecentBookingBody mRecentBookingBody;

    /* JADX INFO: compiled from: Obfuscated */
    public static class RecentBookingBody extends IJRPaytmDataModel {

        @SerializedName("collapse_text")
        private String collapseText;

        @SerializedName("create_new_account_text")
        private String createNewAccountText;

        @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
        private String description;

        @SerializedName("existing_irctc_id")
        private CJRExistingIrctcId existingIrctcId;

        @SerializedName("expand_text")
        private String expandText;

        @SerializedName("expand_threshold")
        private Integer expandThreshold;

        @SerializedName("forgot_irctc_user_id")
        private String forgotIrctcUserId;

        @SerializedName("irctc_info_text")
        private String irctcInfoText;

        @SerializedName("bookings")
        private ArrayList<CJRBookings> mBookingsList;

        @SerializedName("irctc_user_ids")
        private ArrayList<CJRIRCTCuserId> mUserIdList;

        @SerializedName("newExistingUserId")
        private String newExistingUserId;

        @SerializedName("newExistingUserIdErrorMessage")
        private String newExistingUserIdErrorMessage;

        @SerializedName("new_user_card")
        private CJRNewUserIrctcDetails newUserIrctcDetails;

        @SerializedName("password_caution_text")
        private CJRPasswordCautionText passwordCautionText;

        @SerializedName("proceed_text")
        private String proceedText;

        @SerializedName("title")
        private String title;

        @SerializedName("userid_select_text")
        private String useridSelectText;

        @SerializedName("pg_review_flow")
        private boolean pgReviewFlow = false;

        @SerializedName("is_new_user")
        private boolean isNewUser = false;

        public String getCollapseText() {
            return this.collapseText;
        }

        public String getCreateNewAccountText() {
            return this.createNewAccountText;
        }

        public CJRIRCTCuserId getDefaultSelectedUserId() {
            ArrayList<CJRIRCTCuserId> arrayList = this.mUserIdList;
            if (arrayList == null || arrayList.size() <= 0) {
                return null;
            }
            for (int i10 = 0; i10 < this.mUserIdList.size(); i10++) {
                if (this.mUserIdList.get(i10).isDefault()) {
                    return this.mUserIdList.get(i10);
                }
            }
            return null;
        }

        public String getDescription() {
            return this.description;
        }

        public CJRExistingIrctcId getExistingIrctcId() {
            return this.existingIrctcId;
        }

        public String getExpandText() {
            return this.expandText;
        }

        public Integer getExpandThreshold() {
            return this.expandThreshold;
        }

        public String getForgotIrctcUserId() {
            return this.forgotIrctcUserId;
        }

        public CJRIRCTCuserId getIRCTCUserId(String str) {
            ArrayList<CJRIRCTCuserId> arrayList = this.mUserIdList;
            if (arrayList == null || arrayList.size() <= 0) {
                return null;
            }
            for (int i10 = 0; i10 < this.mUserIdList.size(); i10++) {
                if (this.mUserIdList.get(i10).getmUserId().equalsIgnoreCase(str)) {
                    return this.mUserIdList.get(i10);
                }
            }
            return null;
        }

        public String getIrctcInfoText() {
            return this.irctcInfoText;
        }

        public String getNewExistingUserId() {
            return this.newExistingUserId;
        }

        public String getNewExistingUserIdErrorMessage() {
            return this.newExistingUserIdErrorMessage;
        }

        public CJRNewUserIrctcDetails getNewUserIrctcDetails() {
            return this.newUserIrctcDetails;
        }

        public CJRPasswordCautionText getPasswordCautionText() {
            return this.passwordCautionText;
        }

        public String getProceedText() {
            return this.proceedText;
        }

        public String getTitle() {
            return this.title;
        }

        public String getUseridSelectText() {
            return this.useridSelectText;
        }

        public ArrayList<CJRBookings> getmBookingsList() {
            return this.mBookingsList;
        }

        public ArrayList<CJRIRCTCuserId> getmUserIdList() {
            return this.mUserIdList;
        }

        public boolean isNewUser() {
            return this.isNewUser;
        }

        public boolean isPgReviewFlow() {
            return this.pgReviewFlow;
        }

        public void setCreateNewAccountText(String str) {
            this.createNewAccountText = str;
        }

        public void setExistingIrctcId(CJRExistingIrctcId cJRExistingIrctcId) {
            this.existingIrctcId = cJRExistingIrctcId;
        }

        public void setExpandThreshold(Integer num) {
            this.expandThreshold = num;
        }

        public void setForgotIrctcUserId(String str) {
            this.forgotIrctcUserId = str;
        }

        public void setNewExistingUserId(String str) {
            this.newExistingUserId = str;
        }

        public void setNewExistingUserIdErrorMessage(String str) {
            this.newExistingUserIdErrorMessage = str;
        }

        public void setNewUserIrctcDetails(CJRNewUserIrctcDetails cJRNewUserIrctcDetails) {
            this.newUserIrctcDetails = cJRNewUserIrctcDetails;
        }

        public void setPgReviewFlow(boolean z10) {
            this.pgReviewFlow = z10;
        }

        public void setProceedText(String str) {
            this.proceedText = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }

    public RecentBookingBody getRecentBookingBody() {
        return this.mRecentBookingBody;
    }
}
