package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class QLaNltKD {
    public static SharedPreferences aXYSYCVY(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    public static void dUI84(Context context, boolean z10) {
        SharedPreferences.Editor editorEdit = aXYSYCVY(context).edit();
        editorEdit.putBoolean("proxy_retention", z10);
        editorEdit.apply();
    }

    public static boolean eLbhX59K(Context context) {
        return aXYSYCVY(context).getBoolean("proxy_notification_initialized", false);
    }

    public static void ivfTYNl(Context context, boolean z10) {
        SharedPreferences.Editor editorEdit = aXYSYCVY(context).edit();
        editorEdit.putBoolean("proxy_notification_initialized", z10);
        editorEdit.apply();
    }

    public static void osx7Pl0E(final Context context, AliKj1I aliKj1I, final boolean z10) {
        if (an89d.U080F.q1ORKN() && !zDWsfFRp(aXYSYCVY(context), z10)) {
            aliKj1I.zPJpxWz(z10).rjljd6i(new x5f8mmu.VVpVRy(), new OnSuccessListener() { // from class: com.google.firebase.messaging.O0DWnU
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    QLaNltKD.dUI84(context, z10);
                }
            });
        }
    }

    public static boolean zDWsfFRp(SharedPreferences sharedPreferences, boolean z10) {
        return sharedPreferences.contains("proxy_retention") && sharedPreferences.getBoolean("proxy_retention", false) == z10;
    }
}
