package klo.yui.bnm;

import android.app.ZygotePreload;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.system.Os;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.main.selinux.SelinuxProbeBridge;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\f*\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lklo/yui/bnm/AppZygotePreload;", "Landroid/app/ZygotePreload;", "<init>", "()V", "Landroid/content/pm/ApplicationInfo;", "appInfo", "", "doPreload", "(Landroid/content/pm/ApplicationInfo;)V", "", "eLbhX59K", "(Landroid/content/pm/ApplicationInfo;)Z", "", "reason", "aXYSYCVY", "(Ljava/lang/String;)Ljava/lang/String;", "eszJ2B0a", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppZygotePreload implements ZygotePreload {
    public final String aXYSYCVY(String reason) {
        String strEszJ2B0a = eszJ2B0a(reason);
        String str = "AVAILABLE=0\nPROBE_ATTEMPTED=0\nCONTROLS_PASSED=0\nRESULTS_STABLE=0\nDOMAIN_VALID=unavailable\nFILE_VALID=unavailable\nM_DOMAIN_VALID=unavailable\nM_FILE_VALID=unavailable\nL_FILE_VALID=unavailable\nX_FILE_VALID=unavailable\nX_DATA_VALID=unavailable\nFAILURE_REASON=" + strEszJ2B0a + "\nNOTE=Kotlin fallback: " + strEszJ2B0a + '\n';
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    public void doPreload(ApplicationInfo appInfo) {
        String data;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        if (eLbhX59K(appInfo)) {
            return;
        }
        try {
            int i10 = Os.getuid();
            int i11 = appInfo.uid;
            if (i10 != i11) {
                data = aXYSYCVY("UID mismatch: " + i10 + " != " + i11);
            } else {
                data = SelinuxProbeBridge.ihueSqAL.ihueSqAL();
                if (StringsKt.isBlank(data)) {
                    data = aXYSYCVY("Native snapshot was empty");
                }
            }
        } catch (Throwable th2) {
            String message = th2.getMessage();
            if (message == null) {
                message = "Preload failed with unknown error";
            }
            data = aXYSYCVY(message);
        }
        Intrinsics.checkNotNullParameter(data, "data");
        SelinuxProbeBridge.zhrt = data;
    }

    public final boolean eLbhX59K(ApplicationInfo appInfo) {
        Bundle bundle = appInfo.metaData;
        return (bundle == null || !bundle.containsKey("ai.protectt.app.runtime.module.cfg") || bundle.getBoolean("ai.protectt.app.runtime.module.cfg", false)) ? false : true;
    }

    public final String eszJ2B0a(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\\') {
                sb2.append("\\\\");
            } else if (cCharAt == '\n') {
                sb2.append("\\n");
            } else if (cCharAt == '\r') {
                sb2.append("\\r");
            } else if (cCharAt == '\t') {
                sb2.append("\\t");
            } else {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
