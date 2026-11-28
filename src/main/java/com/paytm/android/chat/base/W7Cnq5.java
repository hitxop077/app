package com.paytm.android.chat.base;

import androidx.lifecycle.PNhZ1c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 implements Function0 {
    public final /* synthetic */ XbU7b njNibPNp;

    public W7Cnq5(XbU7b xbU7b) {
        this.njNibPNp = xbU7b;
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public final PNhZ1c invoke() {
        PNhZ1c viewModelStore = this.njNibPNp.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "<get-viewModelStore>(...)");
        return viewModelStore;
    }
}
