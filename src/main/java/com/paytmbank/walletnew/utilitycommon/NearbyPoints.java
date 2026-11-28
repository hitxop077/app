package com.paytmbank.walletnew.utilitycommon;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/NearbyPoints;", "", "identifier", "", "<init>", "(Ljava/lang/String;II)V", "getIdentifier", "()I", "NEARBY_CASH_POINT", "NEARBY_BANKING_POINT", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum NearbyPoints {
    NEARBY_CASH_POINT(0),
    NEARBY_BANKING_POINT(1);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int identifier;

    NearbyPoints(int i10) {
        this.identifier = i10;
    }

    public static EnumEntries<NearbyPoints> getEntries() {
        return $ENTRIES;
    }

    public final int getIdentifier() {
        return this.identifier;
    }
}
