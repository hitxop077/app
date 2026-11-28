package com.paytm.utility.permission;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements Serializable {
    public static final int $stable = 8;
    private VVpVRy.MY3jR consentType;
    private VVpVRy.AAnYcst options;
    private String seekButtonText;
    private String seekDescription;
    private Integer seekDrawableId;
    private String seekImageUrl;
    private String seekTitle;

    public MY3jR(String str, String str2, String str3, Integer num, String str4, VVpVRy.MY3jR mY3jR, VVpVRy.AAnYcst aAnYcst) {
        this.seekTitle = str;
        this.seekDescription = str2;
        this.seekButtonText = str3;
        this.seekDrawableId = num;
        this.seekImageUrl = str4;
        this.consentType = mY3jR;
        this.options = aAnYcst;
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, String str2, String str3, Integer num, String str4, VVpVRy.MY3jR mY3jR2, VVpVRy.AAnYcst aAnYcst, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mY3jR.seekTitle;
        }
        if ((i10 & 2) != 0) {
            str2 = mY3jR.seekDescription;
        }
        if ((i10 & 4) != 0) {
            str3 = mY3jR.seekButtonText;
        }
        if ((i10 & 8) != 0) {
            num = mY3jR.seekDrawableId;
        }
        if ((i10 & 16) != 0) {
            str4 = mY3jR.seekImageUrl;
        }
        if ((i10 & 32) != 0) {
            mY3jR2 = mY3jR.consentType;
        }
        if ((i10 & 64) != 0) {
            aAnYcst = mY3jR.options;
        }
        VVpVRy.MY3jR mY3jR3 = mY3jR2;
        VVpVRy.AAnYcst aAnYcst2 = aAnYcst;
        String str5 = str4;
        String str6 = str3;
        return mY3jR.copy(str, str2, str6, num, str5, mY3jR3, aAnYcst2);
    }

    public final String component1() {
        return this.seekTitle;
    }

    public final String component2() {
        return this.seekDescription;
    }

    public final String component3() {
        return this.seekButtonText;
    }

    public final Integer component4() {
        return this.seekDrawableId;
    }

    public final String component5() {
        return this.seekImageUrl;
    }

    public final VVpVRy.MY3jR component6() {
        return this.consentType;
    }

    public final VVpVRy.AAnYcst component7() {
        return this.options;
    }

    public final MY3jR copy(String str, String str2, String str3, Integer num, String str4, VVpVRy.MY3jR mY3jR, VVpVRy.AAnYcst aAnYcst) {
        return new MY3jR(str, str2, str3, num, str4, mY3jR, aAnYcst);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.seekTitle, mY3jR.seekTitle) && Intrinsics.areEqual(this.seekDescription, mY3jR.seekDescription) && Intrinsics.areEqual(this.seekButtonText, mY3jR.seekButtonText) && Intrinsics.areEqual(this.seekDrawableId, mY3jR.seekDrawableId) && Intrinsics.areEqual(this.seekImageUrl, mY3jR.seekImageUrl) && this.consentType == mY3jR.consentType && Intrinsics.areEqual(this.options, mY3jR.options);
    }

    public final VVpVRy.MY3jR getConsentType() {
        return this.consentType;
    }

    public final VVpVRy.AAnYcst getOptions() {
        return this.options;
    }

    public final String getSeekButtonText() {
        return this.seekButtonText;
    }

    public final String getSeekDescription() {
        return this.seekDescription;
    }

    public final Integer getSeekDrawableId() {
        return this.seekDrawableId;
    }

    public final String getSeekImageUrl() {
        return this.seekImageUrl;
    }

    public final String getSeekTitle() {
        return this.seekTitle;
    }

    public int hashCode() {
        String str = this.seekTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.seekDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.seekButtonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.seekDrawableId;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.seekImageUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        VVpVRy.MY3jR mY3jR = this.consentType;
        int iHashCode6 = (iHashCode5 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        VVpVRy.AAnYcst aAnYcst = this.options;
        return iHashCode6 + (aAnYcst != null ? aAnYcst.hashCode() : 0);
    }

    public final void setConsentType(VVpVRy.MY3jR mY3jR) {
        this.consentType = mY3jR;
    }

    public final void setOptions(VVpVRy.AAnYcst aAnYcst) {
        this.options = aAnYcst;
    }

    public final void setSeekButtonText(String str) {
        this.seekButtonText = str;
    }

    public final void setSeekDescription(String str) {
        this.seekDescription = str;
    }

    public final void setSeekDrawableId(Integer num) {
        this.seekDrawableId = num;
    }

    public final void setSeekImageUrl(String str) {
        this.seekImageUrl = str;
    }

    public final void setSeekTitle(String str) {
        this.seekTitle = str;
    }

    public String toString() {
        return "ConsentMetaData(seekTitle=" + this.seekTitle + ", seekDescription=" + this.seekDescription + ", seekButtonText=" + this.seekButtonText + ", seekDrawableId=" + this.seekDrawableId + ", seekImageUrl=" + this.seekImageUrl + ", consentType=" + this.consentType + ", options=" + this.options + ")";
    }

    public MY3jR() {
        this(null, null, null, null, null, null, null);
    }
}
