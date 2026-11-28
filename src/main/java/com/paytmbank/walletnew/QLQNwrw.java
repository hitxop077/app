package com.paytmbank.walletnew;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum QLQNwrw {
    PAYMENT_FAILED("payment failed"),
    ORDER_ID_NULL("order id is null"),
    MONEY_ADDED_TO_WALLET_FAILED("money added to paytm wallet is failed"),
    MONEY_ADDED_TO_WALLET_PENDING("money added to paytm wallet is in pending state"),
    APP_NOT_AUTHORISED("App is not authorised to proceed"),
    USER_NOT_LOGGED_IN("logged out user"),
    PRECONDITION_FAILED("PreCondition Failed"),
    INVALID_DATA_FETCHED("Invalid user data fetched from server"),
    USER_ABORTED_ERROR("User aborted the top up flow"),
    TOP_UP_ERROR("Error occured While topup"),
    INTERNET_NOT_AVAILABLE("Internet not available"),
    WALLET_INACTIVE("paytm wallet is inactive"),
    PAYLOAD_MISSING("payload is missing"),
    INVALID_PAYLOAD_ENCRYPTION("invalid payload encryption"),
    USER_ID_MISMATCH("user id mismatch");


    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f2833r = EnumEntriesKt.enumEntries(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2834a;

    QLQNwrw(String str) {
        this.f2834a = str;
    }

    public final String b() {
        return this.f2834a;
    }
}
