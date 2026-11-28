package com.paytm.android.chat.bean.jsonbean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd implements IJRDataModel {
    public static final int $stable = 8;
    private String url;

    public N1vNRFSd() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ N1vNRFSd copy$default(N1vNRFSd n1vNRFSd, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = n1vNRFSd.url;
        }
        return n1vNRFSd.copy(str);
    }

    public final String component1() {
        return this.url;
    }

    public final N1vNRFSd copy(String str) {
        return new N1vNRFSd(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.url, ((N1vNRFSd) obj).url);
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "FileThumbnail(url=" + this.url + ")";
    }

    public N1vNRFSd(String str) {
        this.url = str;
    }

    public /* synthetic */ N1vNRFSd(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str);
    }
}
