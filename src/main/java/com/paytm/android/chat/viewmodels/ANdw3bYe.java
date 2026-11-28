package com.paytm.android.chat.viewmodels;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ANdw3bYe implements p434o3.MY3jR {
    public final com.paytm.android.chat.activity.groups.TPlO3 aXYSYCVY;
    public final com.paytm.android.chat.data.models.messages.Jg4Z0Io9 dUI84;
    public final com.paytm.android.chat.activity.groups.Q5YIo eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final p672w2.U080F zDWsfFRp;

    public ANdw3bYe(String messageUid, com.paytm.android.chat.activity.groups.TPlO3 mode, com.paytm.android.chat.activity.groups.Q5YIo source, p672w2.U080F u080f, String str, String str2, com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io9) {
        Intrinsics.checkNotNullParameter(messageUid, "messageUid");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(source, "source");
        this.eszJ2B0a = messageUid;
        this.aXYSYCVY = mode;
        this.eLbhX59K = source;
        this.zDWsfFRp = u080f;
        this.ivfTYNl = str;
        this.osx7Pl0E = str2;
        this.dUI84 = jg4Z0Io9;
    }

    public final p672w2.U080F aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final com.paytm.android.chat.activity.groups.Q5YIo dUI84() {
        return this.eLbhX59K;
    }

    public final com.paytm.android.chat.data.models.messages.Jg4Z0Io9 eLbhX59K() {
        return this.dUI84;
    }

    public final String eszJ2B0a() {
        return this.ivfTYNl;
    }

    public final com.paytm.android.chat.activity.groups.TPlO3 ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final String osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ ANdw3bYe(String str, com.paytm.android.chat.activity.groups.TPlO3 tPlO3, com.paytm.android.chat.activity.groups.Q5YIo q5YIo, p672w2.U080F u080f, String str2, String str3, com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, tPlO3, q5YIo, (i10 & 8) != 0 ? null : u080f, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : jg4Z0Io9);
    }
}
