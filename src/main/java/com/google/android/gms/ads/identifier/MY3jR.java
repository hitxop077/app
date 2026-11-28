package com.google.android.gms.ads.identifier;

import android.net.Uri;
import java.util.Map;
import y3uvzdrw.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends Thread {
    public final /* synthetic */ Map njNibPNp;

    public MY3jR(AdvertisingIdClient advertisingIdClient, Map map) {
        this.njNibPNp = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Map map = this.njNibPNp;
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        for (String str : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        AAnYcst.eszJ2B0a(builderBuildUpon.build().toString());
    }
}
