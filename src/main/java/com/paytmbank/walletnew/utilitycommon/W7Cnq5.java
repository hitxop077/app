package com.paytmbank.walletnew.utilitycommon;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final W7Cnq5 f3742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final W7Cnq5 f3743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ W7Cnq5[] f3744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f3745e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3746a;

    static {
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM("check_user_balance_service");
        if (stringfromGTM == null && (stringfromGTM = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getPaytmCheckUserBalanceURL()) == null) {
            stringfromGTM = "";
        }
        f3742b = new W7Cnq5("defaultUrl", 0, stringfromGTM);
        String stringfromGTM2 = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_SECURE_CHECK_BALANCE_SERVICE_URL);
        f3743c = new W7Cnq5("securegwUrl", 1, (stringfromGTM2 == null && (stringfromGTM2 = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getPaytmSecureCheckUserBalanceURL()) == null) ? "" : stringfromGTM2);
        W7Cnq5[] w7Cnq5ArrA = a();
        f3744d = w7Cnq5ArrA;
        f3745e = EnumEntriesKt.enumEntries(w7Cnq5ArrA);
    }

    public W7Cnq5(String str, int i10, String str2) {
        super(str, i10);
        this.f3746a = str2;
    }

    public static final /* synthetic */ W7Cnq5[] a() {
        return new W7Cnq5[]{f3742b, f3743c};
    }

    public static W7Cnq5 valueOf(String str) {
        return (W7Cnq5) Enum.valueOf(W7Cnq5.class, str);
    }

    public static W7Cnq5[] values() {
        return (W7Cnq5[]) f3744d.clone();
    }

    public final String b() {
        return this.f3746a;
    }
}
