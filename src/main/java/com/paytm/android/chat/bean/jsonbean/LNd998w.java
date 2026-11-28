package com.paytm.android.chat.bean.jsonbean;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w implements IJRDataModel {
    public static final int $stable = 8;
    private String custom_type;
    private String name;
    private List<N1vNRFSd> thumbnails;
    private String url;

    public LNd998w() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LNd998w copy$default(LNd998w lNd998w, String str, String str2, String str3, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lNd998w.name;
        }
        if ((i10 & 2) != 0) {
            str2 = lNd998w.url;
        }
        if ((i10 & 4) != 0) {
            str3 = lNd998w.custom_type;
        }
        if ((i10 & 8) != 0) {
            list = lNd998w.thumbnails;
        }
        return lNd998w.copy(str, str2, str3, list);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.url;
    }

    public final String component3() {
        return this.custom_type;
    }

    public final List<N1vNRFSd> component4() {
        return this.thumbnails;
    }

    public final LNd998w copy(String str, String str2, String str3, List<N1vNRFSd> list) {
        return new LNd998w(str, str2, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.name, lNd998w.name) && Intrinsics.areEqual(this.url, lNd998w.url) && Intrinsics.areEqual(this.custom_type, lNd998w.custom_type) && Intrinsics.areEqual(this.thumbnails, lNd998w.thumbnails);
    }

    public final String getCustom_type() {
        return this.custom_type;
    }

    public final String getName() {
        return this.name;
    }

    public final List<N1vNRFSd> getThumbnails() {
        return this.thumbnails;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.custom_type;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<N1vNRFSd> list = this.thumbnails;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final void setCustom_type(String str) {
        this.custom_type = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setThumbnails(List<N1vNRFSd> list) {
        this.thumbnails = list;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "FileMessageItem(name=" + this.name + ", url=" + this.url + ", custom_type=" + this.custom_type + ", thumbnails=" + this.thumbnails + ")";
    }

    public LNd998w(String str, String str2, String str3, List<N1vNRFSd> list) {
        this.name = str;
        this.url = str2;
        this.custom_type = str3;
        this.thumbnails = list;
    }

    public /* synthetic */ LNd998w(String str, String str2, String str3, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : list);
    }
}
