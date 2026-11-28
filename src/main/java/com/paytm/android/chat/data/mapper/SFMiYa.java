package com.paytm.android.chat.data.mapper;

import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p402n2.PaymentStatusData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class SFMiYa {
    public final HashMap aXYSYCVY;
    public final String dUI84;
    public final List eLbhX59K;
    public final PaymentStatusData eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final androidx.compose.ui.text.LNd998w zDWsfFRp;

    public SFMiYa(PaymentStatusData paymentStatusData, HashMap map, List inlineAdminContentList, androidx.compose.ui.text.LNd998w lNd998w, String senderReceiverNote, String senderReceiverDesc, String senderPreviewText, String receiverPreviewText) {
        Intrinsics.checkNotNullParameter(paymentStatusData, "paymentStatusData");
        Intrinsics.checkNotNullParameter(inlineAdminContentList, "inlineAdminContentList");
        Intrinsics.checkNotNullParameter(senderReceiverNote, "senderReceiverNote");
        Intrinsics.checkNotNullParameter(senderReceiverDesc, "senderReceiverDesc");
        Intrinsics.checkNotNullParameter(senderPreviewText, "senderPreviewText");
        Intrinsics.checkNotNullParameter(receiverPreviewText, "receiverPreviewText");
        this.eszJ2B0a = paymentStatusData;
        this.aXYSYCVY = map;
        this.eLbhX59K = inlineAdminContentList;
        this.zDWsfFRp = lNd998w;
        this.ivfTYNl = senderReceiverNote;
        this.osx7Pl0E = senderReceiverDesc;
        this.dUI84 = senderPreviewText;
        this.oZ7qYn = receiverPreviewText;
    }

    public final List aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String dUI84() {
        return this.osx7Pl0E;
    }

    public final HashMap eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SFMiYa)) {
            return false;
        }
        SFMiYa sFMiYa = (SFMiYa) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, sFMiYa.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, sFMiYa.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, sFMiYa.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, sFMiYa.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, sFMiYa.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, sFMiYa.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, sFMiYa.dUI84) && Intrinsics.areEqual(this.oZ7qYn, sFMiYa.oZ7qYn);
    }

    public final androidx.compose.ui.text.LNd998w eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        HashMap map = this.aXYSYCVY;
        int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.eLbhX59K.hashCode()) * 31;
        androidx.compose.ui.text.LNd998w lNd998w = this.zDWsfFRp;
        return ((((((((iHashCode2 + (lNd998w != null ? lNd998w.hashCode() : 0)) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode();
    }

    public final String ivfTYNl() {
        return this.oZ7qYn;
    }

    public final String oZ7qYn() {
        return this.ivfTYNl;
    }

    public final String osx7Pl0E() {
        return this.dUI84;
    }

    public String toString() {
        PaymentStatusData paymentStatusData = this.eszJ2B0a;
        HashMap map = this.aXYSYCVY;
        List list = this.eLbhX59K;
        androidx.compose.ui.text.LNd998w lNd998w = this.zDWsfFRp;
        return "TransferMessageCommonParams(paymentStatusData=" + paymentStatusData + ", instrumentData=" + map + ", inlineAdminContentList=" + list + ", annotatedAdminMsg=" + ((Object) lNd998w) + ", senderReceiverNote=" + this.ivfTYNl + ", senderReceiverDesc=" + this.osx7Pl0E + ", senderPreviewText=" + this.dUI84 + ", receiverPreviewText=" + this.oZ7qYn + ")";
    }

    public final PaymentStatusData zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
