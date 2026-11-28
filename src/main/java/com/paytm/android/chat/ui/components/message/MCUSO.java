package com.paytm.android.chat.ui.components.message;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MCUSO {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final List osx7Pl0E;
    public final androidx.compose.ui.text.LNd998w zDWsfFRp;

    public MCUSO(String str, String str2, String str3, androidx.compose.ui.text.LNd998w lNd998w, String str4, List list, String str5) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = lNd998w;
        this.ivfTYNl = str4;
        this.osx7Pl0E = list;
        this.dUI84 = str5;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String dUI84() {
        return this.ivfTYNl;
    }

    public final androidx.compose.ui.text.LNd998w eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MCUSO)) {
            return false;
        }
        MCUSO mcuso = (MCUSO) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mcuso.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mcuso.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mcuso.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mcuso.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mcuso.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mcuso.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mcuso.dUI84);
    }

    public final List eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        androidx.compose.ui.text.LNd998w lNd998w = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (lNd998w == null ? 0 : lNd998w.hashCode())) * 31;
        String str4 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List list = this.osx7Pl0E;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.dUI84;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final String osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        String str = this.eszJ2B0a;
        String str2 = this.aXYSYCVY;
        String str3 = this.eLbhX59K;
        androidx.compose.ui.text.LNd998w lNd998w = this.zDWsfFRp;
        return "NewGenericNotificationParams(senderTitle=" + str + ", title=" + str2 + ", desc=" + str3 + ", displayAmount=" + ((Object) lNd998w) + ", updatedAmount=" + this.ivfTYNl + ", ctaList=" + this.osx7Pl0E + ", senderTextColor=" + this.dUI84 + ")";
    }

    public final String zDWsfFRp() {
        return this.dUI84;
    }
}
