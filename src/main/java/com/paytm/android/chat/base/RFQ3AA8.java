package com.paytm.android.chat.base;

import androidx.lifecycle.PNhZ1c;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 implements Function0 {
    public final /* synthetic */ ChatBaseActivity njNibPNp;

    public RFQ3AA8(ChatBaseActivity chatBaseActivity) {
        this.njNibPNp = chatBaseActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public final PNhZ1c invoke() {
        return this.njNibPNp.getViewModelStore();
    }
}
