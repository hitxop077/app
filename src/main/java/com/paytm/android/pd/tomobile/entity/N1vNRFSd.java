package com.paytm.android.pd.tomobile.entity;

import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd extends IJRPaytmDataModel implements IJRDataModel {
    public static final int $stable = 8;
    private int groupId;
    private String subtitle;
    private String title;

    public final int getGroupId() {
        return this.groupId;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setGroupId(int i10) {
        this.groupId = i10;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
