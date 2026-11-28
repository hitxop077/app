package com.paytmbank.walletnew;

import android.content.Context;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class IMpOqqn implements VI3TfJlk {
    public static IMpOqqn aXYSYCVY;
    public final Context eszJ2B0a;

    public IMpOqqn(Context context) {
        this.eszJ2B0a = context;
    }

    public static synchronized IMpOqqn wtGiK9b(Context context, Fragment fragment) {
        try {
            if (aXYSYCVY == null) {
                aXYSYCVY = new IMpOqqn(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aXYSYCVY;
    }

    @Override // com.paytmbank.walletnew.ITZxuzlB
    public void a(String str) {
        aXYSYCVY = null;
    }

    @Override // com.paytmbank.walletnew.VI3TfJlk
    public void aXYSYCVY(DuP75 duP75, String str) {
    }

    @Override // com.paytmbank.walletnew.VI3TfJlk
    public void oZ7qYn(String str, String str2, DuP75 duP75, String str3) {
    }

    @Override // com.paytmbank.walletnew.VI3TfJlk
    public void eszJ2B0a(DuP75 duP75, String str, String str2, int i10, String str3) {
    }
}
