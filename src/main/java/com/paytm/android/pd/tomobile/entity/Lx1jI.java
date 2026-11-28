package com.paytm.android.pd.tomobile.entity;

import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Lx1jI extends IJRPaytmDataModel implements IJRDataModel {
    public static final int $stable = 0;
    private final int itemCount;

    public Lx1jI(int i10) {
        this.itemCount = i10;
    }

    public final int getItemCount() {
        return this.itemCount;
    }
}
