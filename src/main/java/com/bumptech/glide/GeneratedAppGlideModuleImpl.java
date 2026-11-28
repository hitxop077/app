package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import com.paytm.utility.imagelib.PaytmLibraryGlideModule;
import java.util.Collections;
import java.util.Set;
import net.one97.paytm.app.MyGlideModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {
    public final MyGlideModule eszJ2B0a = new MyGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        Log.isLoggable("Glide", 3);
    }

    @Override // x74g5hxs.MY3jR
    public boolean aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    public Set eLbhX59K() {
        return Collections.EMPTY_SET;
    }

    @Override // x74g5hxs.MY3jR
    public void eszJ2B0a(Context context, LNd998w lNd998w) {
        this.eszJ2B0a.eszJ2B0a(context, lNd998w);
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public MY3jR zDWsfFRp() {
        return new MY3jR();
    }

    @Override // x74g5hxs.RFQ3AA8
    public void registerComponents(Context context, RFQ3AA8 rfq3aa8, JQAVH jqavh) {
        new com.bumptech.glide.integration.okhttp3.MY3jR().registerComponents(context, rfq3aa8, jqavh);
        new com.bumptech.glide.integration.webp.AAnYcst().registerComponents(context, rfq3aa8, jqavh);
        new PaytmLibraryGlideModule().registerComponents(context, rfq3aa8, jqavh);
        this.eszJ2B0a.registerComponents(context, rfq3aa8, jqavh);
    }
}
