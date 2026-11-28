package com.paytmbank.walletnew.walletlanding.model;

import com.paytm.notification.models.MethodQueueObject;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/paytmbank/walletnew/walletlanding/model/FetchUserDetailsIntent;", "", "<init>", "(Ljava/lang/String;I)V", "APP_LAUNCH", SFMiYa.LOGIN, MethodQueueObject.LOGOUT, "DATA_MISMATCH", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum FetchUserDetailsIntent {
    APP_LAUNCH,
    LOGIN,
    LOGOUT,
    DATA_MISMATCH;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<FetchUserDetailsIntent> getEntries() {
        return $ENTRIES;
    }
}
