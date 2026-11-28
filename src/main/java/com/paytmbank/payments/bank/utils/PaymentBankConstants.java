package com.paytmbank.payments.bank.utils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface PaymentBankConstants {
    public static final String AADHAAR_OTP = "aadhaar_otp";
    public static final int ACC_OPENED_VIEW = 9;
    public static final String ACTION_ADD_MONEY = "addmoney_bank";
    public static final String ACTION_CHANGE_PASSCODE = "change_passcode";
    public static final String ACTION_ENTER_PASSCODE = "enter_passcode";
    public static final String ACTION_FD_CREATE_NEW_TASK = "fd_create_new_task";
    public static final String ACTION_FORGOT_PASSCODE = "forgot_passcode";
    public static final String ACTION_OPEN_PASSCODE_SCREEN = "open_passcode_screen";
    public static final String ACTION_OPEN_PASSCODE_SCREEN_CONSENT_PPB = "open_passcode_screen_consent_ppb";
    public static final String ACTION_PASSCODE_ACTIVITY = "passcode_activity";
    public static final String ACTION_SET_PASSCODE = "set_passcode";
    public static final String ACTION_SLFD = "open_slfd";
    public static final String ACTION_SLFD_FROM_PASSBOOK = "slfd_from_passbook";
    public static final String ACTION_TWO_FA_FLOW = "two_fa_flow";
    public static final String ACTION_TWO_FA_FLOW_PHASE_TWO = "two_fa_flow_v2";
    public static final String ADD_MONEY_BANK = "add_money_bank";
    public static final String ADD_MONEY_DEEPLINK = "paytmpb://payment_bank?featuretype=bank_landing&open_screen=add_money";
    public static final String ADD_MONEY_PPB = "PPB";
    public static final String ADD_MONEY_SRC = "add_money_source";
    public static final int ADD_NOMINEE = 2;
    public static final int ADD_NOMINEE_SUCCESS = 10;
    public static final String APPLICATION_JSON = "application/json";
    public static final String ARG_BANK_CLIENT_ID = "clientId";
    public static final String ARG_BANK_CLIENT_SECRET = "clientSecret";
    public static final String ARG_BANK_FLOW_TYPE = "flowType";
    public static final String ARG_BANK_IS_SINGLE_USE_TOKEN = "isSingleUseToken";
    public static final String ARG_BANK_SCOPE_VALUE = "bankscopeValue";
    public static final String ARG_PASSCODE_REQUESTING_VERTICAL_ID = "passcode_requesting_vertical_id";
    public static final String ARG_REDIRECT_INTENT = "r_intent";
    public static final String AUTHORIZATION = "Authorization";
    public static final String B2C_ANDROID = "B2C_ANDROID";
    public static final String BANK_BASE = "open_acc_base";
    public static final String BANK_LANDING = "bank_landing";
    public static final String BANK_PDC_QR_CODE_ID = "pdc_qrcode_id";
    public static final String BANK_REFRESH_TOKEN = "bank_refresh_token";
    public static final String BANK_TAB_TAG = "BankTab";
    public static final String BANK_USER_TOKEN = "bank_user_token";
    public static final String BIOMETRIC_SETTING = "biometric_setting";
    public static final String BIOMETRIC_SETTING_NOT_SETTUPED_YET = "notsetupedyet";
    public static final String BIOMETRIC_SETTING_TURNED_ON = "turnedon";
    public static final String BIOMETRIC_SETTING_WILL_DO_IT_LATER = "willdoitlater";
    public static final String BIOMETRIC_XCODE = "xCode";
    public static final String CALL_BACK_URL = "call_back_url";
    public static final String CHANNEL = "channel";
    public static final String CHANNEL_ID = "channel";
    public static final String CLIENT_ANDROID = "ANDROID";
    public static final String CLIENT_ID = "Client-Id";
    public static final String CONNECTIVITY_CHANGE = "android.net.conn.CONNECTIVITY_CHANGE";
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String CUSTOMER_ID = "Customer-Id";
    public static final String DBT_CONSENT = "dbt_consent";
    public static final String DEEPLINK_BLOCK_ATM_PERAMANENT = "paytmpb://payment_bank?featuretype=block_card";
    public static final String DEEPLINK_CIF_CREATE = "paytmpb://payment_bank?featuretype=create_cif";
    public static final String DEEPLINK_FD_CREATE = "paytmpb://payment_bank?featuretype=create_fd";
    public static final String DEEPLINK_FEATURE_WITHOUT_PASS = "paytmpb://common_bank?featuretype=without_pass";
    public static final String DEEPLINK_OPEN_ICA_ACCOUNT = "paytmpb://payment_bank?featuretype=open_ica";
    public static final String DEEPLINK_OUTWARD_REMITTANCE = "paytmpb://payment_bank?featuretype=outward_remittance";
    public static final String DEEPLINK_PREPAID_CARD = "paytmpb://payment_bank?featuretype=prepaid_card";
    public static final String DEFAULT_FLOW_TYPE_FORGOT_PASSCODE = "bank_native";
    public static final String DYNAMIC_MODULE_PAYTM_BANK = "paytm_bank";
    public static final int ERROR_CODE_401 = 401;
    public static final int ERROR_CODE_403 = 403;
    public static final int ERROR_CODE_410 = 410;
    public static final int ERROR_CODE_480 = 480;
    public static final int ERROR_CODE_753 = 753;
    public static final String EXTRA_ALL_SLFD = "A";
    public static final String EXTRA_AMOUNT = "slfd_amount";
    public static final String EXTRA_CAN_SKIP_PASSCODE = "canSkipPasscode";
    public static final String EXTRA_CONFIRM_PASSCODE = "confirm_passcode";
    public static final String EXTRA_DEEP_LINK_DATA = "EXTRA_DEEP_LINK_DATA";
    public static final String EXTRA_FD_TRIAL_REDEEM_AMOUNT = "extra_fd_trial_redeem";
    public static final String EXTRA_FEATURE_SPECIFIC_VIEWS = "show_feature_specific_view";
    public static final String EXTRA_FORGET_PASSCODE = "extraForgotPasscode";
    public static final String EXTRA_FROM_MARKETPLACE = "isMarketplaceorder";
    public static final String EXTRA_GOTO = "goToScreen";
    public static final String EXTRA_INTENT_RESULTANT_FRAGMENT_TYPE = "resultant fragment type";
    public static final String EXTRA_IS_PPB_LOGIN_FLOW = "isPPBLoginFlow";
    public static final String EXTRA_ORDER_ID = "order_id";
    public static final String EXTRA_PASSCODE = "passcode";
    public static final String EXTRA_REQUEST_ID = "request_id";
    public static final String EXTRA_SOURCE = "source";
    public static final String FAILED = "FAILED";
    public static final String FAILURE = "FAILURE";
    public static final String FEATURE_ACTIVATE_DORMANT_ACCOUNT = "activate_dormant_acc";
    public static final String FEATURE_ACTIVATE_PDC = "activate_pdc";
    public static final String FEATURE_ADD_AADHAR = "add_aadhar_card";
    public static final String FEATURE_ADD_MONEY_PPBL = "add_money_ppbl";
    public static final String FEATURE_ADD_PAN = "add_pan_card";
    public static final String FEATURE_ALTER_NOMINEE = "alter_nominee";
    public static final String FEATURE_AUTOMATIC_PAYMENTS = "automatic_payments";
    public static final String FEATURE_BANK_ACC_OPENED = "bank_acc_opened";
    public static final String FEATURE_BANK_ACC_REQUESTED = "bank_acc_requeseted";
    public static final String FEATURE_BLOCK_PDC_PERMANENTLY = "block_card";
    public static final String FEATURE_BNK_CHANGE_PASSCODE = "bnk_change_passcode";
    public static final String FEATURE_CB_MENU = "cheque_book";
    public static final String FEATURE_CHANGE_ATM_PIN = "change_atm_pin";
    public static final String FEATURE_CREATE_CIF = "create_cif";
    public static final String FEATURE_CREATE_FD = "create_fd";
    public static final String FEATURE_DBT = "dbt";
    public static final String FEATURE_DC_PAYMENT_SETTINGS = "dc_payment_settings";
    public static final String FEATURE_FD_BENEFITS = "fd_benefits";
    public static final String FEATURE_FD_BREAK = "fd_break";
    public static final String FEATURE_FD_INTEREST_CERT = "fd_interest_certificate";
    public static final String FEATURE_FD_INTEREST_TABLE = "fd_interest_table";
    public static final String FEATURE_FD_PASSBOOK = "fd_passbook";
    public static final String FEATURE_FD_PREOJECTION = "fd_projection";
    public static final String FEATURE_FGT_ATM_PIN = "forgot_atm_pin";
    public static final String FEATURE_FGT_PSCD_CLICKED = "fgt_passcode";
    public static final String FEATURE_FORM_15 = "fd_form_15";
    public static final String FEATURE_NACH_MANDATE = "nach_mandate";
    public static final String FEATURE_OUTWARD_REMITTANCE = "outward_remittance";
    public static final String FEATURE_PREPAID_CARD = "prepaid_card";
    public static final String FEATURE_REDEEM_FD = "redeem_fd";
    public static final String FEATURE_REQUEST_AGAIN_ATM = "retry_request_atm";
    public static final String FEATURE_SAVING_ACCOUNT_PASSBOOK = "savings_account_passbook_tab";
    public static final String FEATURE_TDS_CERTIFICATE = "fd_tds_certificate";
    public static final String FEATURE_TYPE_BANK_LANDING = "bank_landing";
    public static final String FEATURE_TYPE_CASH_LEDGER = "cash_ledger";
    public static final String FEATURE_TYPE_MANAGE_DEBIT = "manage_debit";
    public static final String FEATURE_TYPE_REQUEST_ATM = "request_atm";
    public static final String FEATURE_TYPE_TRACK_ATM_ORDER = "track_atm_order";
    public static final String FEATURE_TYPE_WALLET_LANDING = "wallet_landing";
    public static final String FEATURE_UPGRADE_KYC = "upgrade_kyc";
    public static final String FEATURE_WITHDRAW_CASH_NEARBY = "withdraw_cash_nearby";
    public static final String FEATURE_WITHOUT_PASS = "without_pass";
    public static final String FLOW_BIOMETRIC = "flow_biometric";
    public static final String FLOW_H5 = "flow_h5";
    public static final String FLOW_NAME_BANK_ROOTED_DEVICE_CHECK = "bankRootedDeviceCheck";
    public static final String FORGOT_PASSCODE_ACCESS_TOKEN = "forgot_passcode_access";
    public static final String FORM_60 = "form_60";
    public static final String FROM = "From";
    public static final int GTM_FROM_BANK = 100;
    public static final int GTM_FROM_WALLET = 101;
    public static final String HEADER_CLIENT = "client";
    public static final String HEADER_DEVICE_ID = "x-device-identifier";
    public static final String INITIATED = "INITIATED";
    public static final String IN_PROGRESS = "IN_PROGRESS";
    public static final String ISSUED = "ISSUED";
    public static final String IS_FROM_PASSBOOK = "is_from_passbook";
    public static final String KEY_USER_NAME = "userName";
    public static final String LEAD = "LEAD";
    public static final String LOG_ID_TOKEN = "LogId-Token";
    public static final int MONEY_ADDED_FAILURE = 3;
    public static final String NON_AADHAAR = "non_aadhaar";
    public static final String NOT_APPLIED = "NOT_APPLIED";
    public static final String NOT_ELIGIBLE = "NOT_ELIGIBLE";
    public static final int OPEN_CURRENT_SAVING_COMBINED = 7;
    public static final String OPEN_SCREEN = "open_screen";
    public static final String PASSBOOK_PASSCODE_LABEL = "passbook";
    public static final String PASSCODE_ALREADY_EXIST_VALUE = "passcode_already_exist";
    public static final String PASSCODE_CONSENT_KEY = "passcode_consent_key";
    public static final String PASSCODE_RESET_SCOPE = "reset_secret";
    public static final String PASSCODE_SET_FAILURE_VALUE = "passcode_set_failue";
    public static final String PASSCODE_SET_SUCCESS_VALUE = "passcode_set_success";
    public static final String PB_ACCOUNT_STATUS = "accountStatus";
    public static final String PB_NEW_ACCOUNT_FLOW = "pb_new_account_flow";
    public static final String PB_PAGE = "pb_page";
    public static final String PENDING = "PENDING";
    public static final String PPB_AADHAR_CARD_DEEPLINK = "paytmpb://payment_bank?featuretype=add_aadhar_card";
    public static final String PPB_ACTIVATE_PDC_DEEPLINK = "paytmpb://payment_bank?featuretype=activate_pdc";
    public static final String PPB_ACTIVE_FD = "paytmpb://payment_bank?featuretype=fixed_deposit";
    public static final String PPB_ADD_MONEY_BANK = "paytmpb://payment_bank?featuretype=add_money_bank";
    public static final String PPB_ALTER_NOMINEE = "paytmpb://payment_bank?featuretype=alter_nominee";
    public static final String PPB_AUTOMATIC_PAYMENTS = "paytmpb://payment_bank?featuretype=automatic_payments";
    public static final String PPB_BANK_ACCOUNT_OPENED_DEEPLINK = "paytmpb://payment_bank?featuretype=bank_acc_opened";
    public static final String PPB_BANK_ACCOUNT_REQUESTED_DEEPLINK = "paytmpb://payment_bank?featuretype=bank_acc_requeseted";
    public static final String PPB_BASE_ACC_OPEN_DEEPLINK = "paytmpb://payment_bank?featuretype=open_acc_base";
    public static final String PPB_CB_MAIN_MENU = "paytmpb://payment_bank?featuretype=cheque_book";
    public static final String PPB_CHANGE_PASSCODE = "paytmpb://payment_bank?featuretype=change_passcode";
    public static final String PPB_CHNG_PASSCODE = "paytmpb://payment_bank?featuretype=bnk_change_passcode";
    public static final String PPB_CLICKED_FORGOT_PASSCODE = "paytmpb://payment_bank?featuretype=fgt_passcode";
    public static final String PPB_ENTER_PASSCODE = "paytmpb://payment_bank?featuretype=enter_passcode";
    public static final String PPB_FD_BALANCE = "paytmpb://payment_bank?featuretype=fixed_deposit";
    public static final String PPB_FD_BENEFITS = "paytmpb://payment_bank?featuretype=fd_benefits";
    public static final String PPB_FD_INTEREST_CERTIFICATE = "paytmpb://payment_bank?featuretype=fd_interest_certificate";
    public static final String PPB_FD_INTEREST_TABLE = "paytmpb://payment_bank?featuretype=fd_interest_table";
    public static final String PPB_FD_LANDING = "paytmpb://payment_bank?featuretype=bank_landing&open_screen=fixed_deposit";
    public static final String PPB_FD_PASSBOOK = "paytmpb://payment_bank?featuretype=fd_passbook";
    public static final String PPB_FD_TDS_CERT = "paytmpb://payment_bank?featuretype=fd_tds_certificate";
    public static final String PPB_FORGOT_ATM_PIN_DEEPLINK = "paytmpb://payment_bank?featuretype=forgot_atm_pin";
    public static final String PPB_FORM_15 = "paytmpb://payment_bank?featuretype=fd_form_15";
    public static final String PPB_MANAGE_DEBIT_DEEPLINK = "paytmpb://payment_bank?featuretype=manage_debit";
    public static final String PPB_NACH_MANDATE_DEEPLINK = "paytmpb://payment_bank?featuretype=nach_mandate";
    public static final String PPB_OPEN_INTEREST_PREOJECTION_DEEPLINK = "paytmpb://payment_bank?featuretype=fd_projection&fd_id=";
    public static final String PPB_OPEN_SCREEN_FD = "fixed_deposit";
    public static final String PPB_PAN_CARD_DEEPLINK = "paytmpb://payment_bank?featuretype=add_pan_card";
    public static final String PPB_REDEEM_FD_DEEPLIN = "paytmpb://payment_bank?featuretype=redeem_fd&amount_to_redeem=";
    public static final String PPB_REDEEM_FD_WITHOUT_AMOUNT = "paytmpb://payment_bank?featuretype=fd_break";
    public static final String PPB_SAVINGS_ACC = "paytmpb://payment_bank?featuretype=savings_acc";
    public static final String PPB_SAVINGS_ACC_INFO = "paytmpb://payment_bank?featuretype=savings_acc_info";
    public static final String PPB_SET_PASSCODE = "paytmpb://payment_bank?featuretype=set_passcode";
    public static final String PPB_UPGRADE_KYC_DEEPLINK = "paytmpb://payment_bank?featuretype=upgrade_kyc";
    public static final String PREF_KEY_IS_UPI_USER = "is_upi_user";
    public static final String PROCESSING = "PROCESSING";
    public static final String PUSH_FEATURE_TYPE = "featuretype";
    public static final String RB_DEVICE_INFO = "device_info";
    public static final int REDIRECT_PASSCODE_TO_BANK_TAB = 100;
    public static final String REDIRECT_TO = "redirectTo";
    public static final String REMOTE_ADDRESS = "Remote-Address";
    public static final int REQUEST_CODE_SET_PASSCODE = 123;
    public static final int REQUEST_CODE_SET_PASSCODE_9856 = 9856;
    public static final int REQUEST_CODE_VERIFY_KYC_DOC = 7;
    public static final String SAVING_ACC = "savings_acc";
    public static final String SAVING_ACC_INFO = "savings_acc_info";
    public static final String SET_NOMINEE = "set_nominee";
    public static final String SUCCESS = "SUCCESS";
    public static final String TEMP_LOGOUT = "templogout";
    public static final String Title = "title";
    public static final String URL = "url";
    public static final String URL_TYPE_BANK = "bank";
    public static final String URL_TYPE_CASH_WALLET = "cash_wallet";
    public static final String URL_TYPE_KYC_ADHAR_DEEPLINK = "add_aadhaar";
    public static final String URL_TYPE_KYC_PAN_DEEPLINK = "add_pan";
    public static final String URL_TYPE_MIN_KYC_DEEPLINK = "min_kyc";
    public static final String URL_TYPE_PAYMENT_BANK = "payment_bank";
    public static final String URL_TYPE_UPGRADE_CERSAI = "edit_cersai";
    public static final String URL_TYPE_UPGRADE_WALLET = "upgrade_wallet";
    public static final String USER_AGENT = "User-Agent";
    public static final String USER_TOKEN = "User-Token";
    public static final String VALIDATE_PASSCODE_HEADER_KEY = "clientPublicKeyVersion";
    public static final String VERTICAL_NAME = "vertical";
    public static final String WALLET_PASSCODE_LABEL = "wallet";
    public static final String WALLET_TYPE_MONEY_TRANSFER = "money_transfer";
    public static final int bank_account_open_success = 11;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        DEVICE_BINDING_WALLET,
        DEVICE_BINDING_PASSBOOK
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        PASSCODE_ALREADY_EXIST(PaymentBankConstants.PASSCODE_ALREADY_EXIST_VALUE),
        PASSCODE_SET_SUCCESS(PaymentBankConstants.PASSCODE_SET_SUCCESS_VALUE),
        PASSCODE_SET_FAILURE(PaymentBankConstants.PASSCODE_SET_FAILURE_VALUE);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1920a;

        MY3jR(String str) {
            this.f1920a = str;
        }

        public String b() {
            return this.f1920a;
        }
    }
}
