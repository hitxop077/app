package com.paytm.android.chat.data.models.messages;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LksRT6 {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String zDWsfFRp;

    public LksRT6(String id2, String name, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.eszJ2B0a = id2;
        this.aXYSYCVY = name;
        this.eLbhX59K = str;
        this.zDWsfFRp = str2;
        this.ivfTYNl = str3;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LksRT6)) {
            return false;
        }
        LksRT6 lksRT6 = (LksRT6) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lksRT6.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lksRT6.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lksRT6.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lksRT6.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lksRT6.ivfTYNl);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ivfTYNl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "UIChatContactModel(id=" + this.eszJ2B0a + ", name=" + this.aXYSYCVY + ", phoneNumber=" + this.eLbhX59K + ", profileImageUri=" + this.zDWsfFRp + ", featureJson=" + this.ivfTYNl + ")";
    }
}
