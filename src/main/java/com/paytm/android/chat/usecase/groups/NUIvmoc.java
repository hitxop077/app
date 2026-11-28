package com.paytm.android.chat.usecase.groups;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class NUIvmoc {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public NUIvmoc(String smartLink, String groupName) {
        Intrinsics.checkNotNullParameter(smartLink, "smartLink");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        this.eszJ2B0a = smartLink;
        this.aXYSYCVY = groupName;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, nUIvmoc.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, nUIvmoc.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "InviteData(smartLink=" + this.eszJ2B0a + ", groupName=" + this.aXYSYCVY + ")";
    }
}
