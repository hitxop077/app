package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o0000O {
    public final SharedPreferences OooO00o;

    public o0000O(Context context) {
        this.OooO00o = context.getSharedPreferences("NPCIPreferences", 0);
    }

    public String OooO00o(String str, String str2) {
        return this.OooO00o.getString(str, str2);
    }

    public void OooO0O0(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.OooO00o.edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }
}
