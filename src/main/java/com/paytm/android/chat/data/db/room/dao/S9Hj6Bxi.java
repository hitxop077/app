package com.paytm.android.chat.data.db.room.dao;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class S9Hj6Bxi {
    public final Pair[] aXYSYCVY;
    public final Long[] eszJ2B0a;

    public S9Hj6Bxi(Long[] userRowIds, Pair[] deletedUserIds) {
        Intrinsics.checkNotNullParameter(userRowIds, "userRowIds");
        Intrinsics.checkNotNullParameter(deletedUserIds, "deletedUserIds");
        this.eszJ2B0a = userRowIds;
        this.aXYSYCVY = deletedUserIds;
    }

    public final Long[] aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final Pair[] eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
