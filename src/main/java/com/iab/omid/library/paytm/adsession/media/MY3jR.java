package com.iab.omid.library.paytm.adsession.media;

import net.one97.storefront.utils.SFConstants;

/* JADX INFO: loaded from: classes8.dex */
public enum MY3jR {
    CLICK(SFConstants.CLICK),
    INVITATION_ACCEPTED("invitationAccept");

    String interactionType;

    MY3jR(String str) {
        this.interactionType = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.interactionType;
    }
}
