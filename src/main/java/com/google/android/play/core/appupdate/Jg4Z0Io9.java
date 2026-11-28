package com.google.android.play.core.appupdate;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Jg4Z0Io9 extends AXWzg4r {
    public final /* synthetic */ XR9Xco xINpNt2d;
    public final String zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jg4Z0Io9(XR9Xco xR9Xco, a4dh7ol.HicDZW hicDZW, String str) {
        super(xR9Xco, new a9xhjro.O5Z56VT6("OnRequestInstallCallback"), hicDZW);
        this.xINpNt2d = xR9Xco;
        this.zYD7SXW6 = str;
    }

    @Override // com.google.android.play.core.appupdate.AXWzg4r, a9xhjro.SFMiYa
    public final void yxejkub(Bundle bundle) {
        super.yxejkub(bundle);
        if (bundle.getInt("error.code", -2) != 0) {
            this.vo5p9AUA.zDWsfFRp(new ib355ar.MY3jR(bundle.getInt("error.code", -2)));
        } else {
            this.vo5p9AUA.ivfTYNl(XR9Xco.osx7Pl0E(this.xINpNt2d, bundle, this.zYD7SXW6));
        }
    }
}
