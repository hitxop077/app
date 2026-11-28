package com.paytm.android.pd.tomobile.entity;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends IJRPaytmDataModel implements IJRDataModel {
    public static final int $stable = 0;
    private final boolean isPermissionBlocked;

    public MY3jR() {
        this(false, 1, null);
    }

    public final boolean isPermissionBlocked() {
        return this.isPermissionBlocked;
    }

    public MY3jR(boolean z10) {
        this.isPermissionBlocked = z10;
    }

    public /* synthetic */ MY3jR(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }
}
