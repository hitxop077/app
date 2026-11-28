package com.paytm.android.pd.tomobile.entity;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 extends IJRPaytmDataModel implements IJRDataModel {
    public static final int $stable = 0;
    private final String subtitle;
    private final String title;

    public RFQ3AA8(String title, String subtitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.title = title;
        this.subtitle = subtitle;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }
}
