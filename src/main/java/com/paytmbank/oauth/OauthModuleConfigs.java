package com.paytmbank.oauth;

import android.text.TextUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class OauthModuleConfigs {
    private static OauthModuleConfigs INSTANCE;
    private final String additionalTextOnPasswordScreen;
    private final String authorizationValue;
    private final boolean disableDeviceBinding;
    private final boolean disableUpdatePhoneFeature;
    private final String forgotPasswordIVRNumber;
    private final boolean hideBackButton;
    private final boolean hideChooseLanguageOption;
    private final boolean hideNeedHelpButton;
    private final boolean hideSkipButton;
    private final boolean hideUpsConsentCheckbox;
    private final boolean isLocationPermissionRequired;
    private final boolean isManualOtpAllowed;
    private final boolean isPhoneStatePermissionRequired;
    private final boolean isSkipValidateMobile;
    private final boolean isSmsPermissionRequired;
    private final boolean isStaging;
    private final int passwordToggleDrawableRes;
    private final String privacyPolicyUrl;
    private final String smsAppHash;
    private final String termsAndConditionUrl;

    /* JADX INFO: compiled from: Obfuscated */
    public static class OauthModuleConfigsBuilder {
        private String authorizationValue;
        private boolean disableDeviceBinding;
        private boolean disableUpdatePhoneFeature;
        private String forgotPasswordIVRNumber;
        private boolean hideBackButton;
        private boolean hideChooseLanguageOption;
        private boolean hideNeedHelpButton;
        private boolean hideSkipButton;
        private boolean hideUpsConsentCheckbox;
        private boolean isStaging;
        private boolean mSkipValidateMobile;
        private int passwordToggleDrawableRes;
        private String privacyPolicyUrl;
        private String smsAppHash;
        private String termsAndConditionUrl;
        private boolean isSmsPermissionRequired = true;
        private String additionalTextOnPasswordScreen = "";
        private boolean isPhoneStatePermissionRequired = true;
        private boolean isLocationPermissionRequired = true;
        private boolean isManualOtpAllowed = true;

        public OauthModuleConfigs build() {
            if (OauthModuleConfigs.INSTANCE == null) {
                OauthModuleConfigs.INSTANCE = new OauthModuleConfigs(this);
            }
            return OauthModuleConfigs.INSTANCE;
        }

        public OauthModuleConfigsBuilder disableDeviceBinding(boolean z10) {
            this.disableDeviceBinding = z10;
            return this;
        }

        public OauthModuleConfigsBuilder disableLocationPermission() {
            this.isLocationPermissionRequired = false;
            return this;
        }

        public OauthModuleConfigsBuilder disableManualOtpEntering() {
            this.isManualOtpAllowed = false;
            return this;
        }

        public OauthModuleConfigsBuilder disablePhoneStatePermission() {
            this.isPhoneStatePermissionRequired = false;
            return this;
        }

        public OauthModuleConfigsBuilder disableSmsPermission() {
            this.isSmsPermissionRequired = false;
            return this;
        }

        public OauthModuleConfigsBuilder disableUpdatePhoneFeature() {
            this.disableUpdatePhoneFeature = true;
            return this;
        }

        public OauthModuleConfigsBuilder hideBackButton(boolean z10) {
            this.hideBackButton = z10;
            return this;
        }

        public OauthModuleConfigsBuilder hideChooseLanguageOption(boolean z10) {
            this.hideChooseLanguageOption = z10;
            return this;
        }

        public OauthModuleConfigsBuilder hideNeedHelpButton(boolean z10) {
            this.hideNeedHelpButton = z10;
            return this;
        }

        public OauthModuleConfigsBuilder hideSkipButton(boolean z10) {
            this.hideSkipButton = z10;
            return this;
        }

        public OauthModuleConfigsBuilder hideUpsConsentCheckbox(boolean z10) {
            this.hideUpsConsentCheckbox = z10;
            return this;
        }

        public OauthModuleConfigsBuilder setAdditionalTextOnPasswordScreen(String str) {
            this.additionalTextOnPasswordScreen = str;
            return this;
        }

        public OauthModuleConfigsBuilder setAuthorizationValue(String str) {
            this.authorizationValue = str;
            return this;
        }

        public OauthModuleConfigsBuilder setForgotPasswordIVRNumber(String str) {
            this.forgotPasswordIVRNumber = str;
            return this;
        }

        public OauthModuleConfigsBuilder setIsStaging(boolean z10) {
            this.isStaging = z10;
            return this;
        }

        public OauthModuleConfigsBuilder setPasswordToggleDrawableRes(int i10) {
            this.passwordToggleDrawableRes = i10;
            return this;
        }

        public OauthModuleConfigsBuilder setPrivacyPolicyUrl(String str) {
            this.privacyPolicyUrl = str;
            return this;
        }

        public OauthModuleConfigsBuilder setSkipValidateMobile(boolean z10) {
            this.mSkipValidateMobile = z10;
            return this;
        }

        public OauthModuleConfigsBuilder setSmsAppHash(String str) {
            this.smsAppHash = str;
            return this;
        }

        public OauthModuleConfigsBuilder setTermsAndConditionUrl(String str) {
            this.termsAndConditionUrl = str;
            return this;
        }
    }

    public String getAdditionalTextOnPasswordScreen() {
        return this.additionalTextOnPasswordScreen;
    }

    public String getAuthorizationValue() {
        return this.authorizationValue;
    }

    public String getForgotPasswordIVRNumber() {
        return this.forgotPasswordIVRNumber;
    }

    public int getPasswordToggleDrawableRes() {
        return this.passwordToggleDrawableRes;
    }

    public String getPrivacyPolicyUrl() {
        return this.privacyPolicyUrl;
    }

    public String getSmsAppHash() {
        return TextUtils.isEmpty(this.smsAppHash) ? "asasK/GTt2i" : this.smsAppHash;
    }

    public String getTermsAndConditionsUrl() {
        return this.termsAndConditionUrl;
    }

    public boolean hideBackButton() {
        return this.hideBackButton;
    }

    public boolean hideChooseLanguageOption() {
        return this.hideChooseLanguageOption;
    }

    public boolean hideNeedHelpButton() {
        return this.hideNeedHelpButton;
    }

    public boolean hideSkipButton() {
        return this.hideSkipButton;
    }

    public boolean hideUpsConsentCheckbox() {
        return this.hideUpsConsentCheckbox;
    }

    public boolean isDeviceBindingDisabled() {
        return this.disableDeviceBinding;
    }

    public boolean isDisableUpdatePhoneFeature() {
        return this.disableUpdatePhoneFeature;
    }

    public boolean isLocationPermissionRequired() {
        return this.isLocationPermissionRequired;
    }

    public boolean isManualOtpAllowed() {
        return this.isManualOtpAllowed;
    }

    public boolean isPhoneStatePermissionRequired() {
        return this.isPhoneStatePermissionRequired;
    }

    public boolean isSkipValidateMobile() {
        return this.isSkipValidateMobile;
    }

    public boolean isSmsPermissionRequired() {
        return this.isSmsPermissionRequired;
    }

    public boolean isStaging() {
        return this.isStaging;
    }

    private OauthModuleConfigs(OauthModuleConfigsBuilder oauthModuleConfigsBuilder) {
        this.termsAndConditionUrl = oauthModuleConfigsBuilder.termsAndConditionUrl;
        this.privacyPolicyUrl = oauthModuleConfigsBuilder.privacyPolicyUrl;
        this.forgotPasswordIVRNumber = oauthModuleConfigsBuilder.forgotPasswordIVRNumber;
        this.authorizationValue = oauthModuleConfigsBuilder.authorizationValue;
        this.isSkipValidateMobile = oauthModuleConfigsBuilder.mSkipValidateMobile;
        this.isStaging = oauthModuleConfigsBuilder.isStaging;
        this.smsAppHash = oauthModuleConfigsBuilder.smsAppHash;
        this.disableDeviceBinding = oauthModuleConfigsBuilder.disableDeviceBinding;
        this.hideChooseLanguageOption = oauthModuleConfigsBuilder.hideChooseLanguageOption;
        this.hideBackButton = oauthModuleConfigsBuilder.hideBackButton;
        this.hideSkipButton = oauthModuleConfigsBuilder.hideSkipButton;
        this.hideNeedHelpButton = oauthModuleConfigsBuilder.hideNeedHelpButton;
        this.hideUpsConsentCheckbox = oauthModuleConfigsBuilder.hideUpsConsentCheckbox;
        this.isSmsPermissionRequired = oauthModuleConfigsBuilder.isSmsPermissionRequired;
        this.additionalTextOnPasswordScreen = oauthModuleConfigsBuilder.additionalTextOnPasswordScreen;
        this.passwordToggleDrawableRes = oauthModuleConfigsBuilder.passwordToggleDrawableRes;
        this.disableUpdatePhoneFeature = oauthModuleConfigsBuilder.disableUpdatePhoneFeature;
        this.isPhoneStatePermissionRequired = oauthModuleConfigsBuilder.isPhoneStatePermissionRequired;
        this.isLocationPermissionRequired = oauthModuleConfigsBuilder.isLocationPermissionRequired;
        this.isManualOtpAllowed = oauthModuleConfigsBuilder.isManualOtpAllowed;
    }
}
