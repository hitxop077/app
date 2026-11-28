package com.paytm.android.chat.data.models.messages;

import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VI3TfJlk {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final Long ivfTYNl;
    public final String zDWsfFRp;

    public VI3TfJlk(String fileUrl, String str, String customType, String messageId, Long l10) {
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        this.eszJ2B0a = fileUrl;
        this.aXYSYCVY = str;
        this.eLbhX59K = customType;
        this.zDWsfFRp = messageId;
        this.ivfTYNl = l10;
    }

    public final Long aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VI3TfJlk)) {
            return false;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, vI3TfJlk.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, vI3TfJlk.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, vI3TfJlk.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, vI3TfJlk.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, vI3TfJlk.ivfTYNl);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31;
        Long l10 = this.ivfTYNl;
        return iHashCode2 + (l10 != null ? l10.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return pdEt.lYUkzFaQTBCu + this.eszJ2B0a + ", localFileUrl=" + this.aXYSYCVY + ", customType=" + this.eLbhX59K + ", messageId=" + this.zDWsfFRp + ", fileDownloadManagerId=" + this.ivfTYNl + ")";
    }
}
