package com.paytmbank.upgradeKyc.eventflux;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/paytmbank/upgradeKyc/eventflux/OnBoardingCompletionStatus;", "", "statusId", "", "<init>", "(Ljava/lang/String;II)V", "getStatusId", "()I", "none", "success", "failed", "skipped", "back", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum OnBoardingCompletionStatus {
    none(1),
    success(2),
    failed(3),
    skipped(4),
    back(5);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int statusId;

    OnBoardingCompletionStatus(int i10) {
        this.statusId = i10;
    }

    public static EnumEntries<OnBoardingCompletionStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatusId() {
        return this.statusId;
    }
}
