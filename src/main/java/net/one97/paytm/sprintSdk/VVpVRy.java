package net.one97.paytm.sprintSdk;

import android.content.Context;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import com.paytm.sprint.sdk.localization.SprintLocalizationDelegate;
import kotlin.jvm.internal.Intrinsics;
import p497q7.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy implements SprintLocalizationDelegate {
    public final p563se.U080F aXYSYCVY;
    public final Context eszJ2B0a;

    public VVpVRy(Context application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.eszJ2B0a = application;
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = p563se.W7Cnq5.osx7Pl0E(application);
        p563se.HicDZW hicDZW = contextThemeWrapperOsx7Pl0E instanceof p563se.HicDZW ? (p563se.HicDZW) contextThemeWrapperOsx7Pl0E : null;
        Resources resources = hicDZW != null ? hicDZW.getResources() : null;
        this.aXYSYCVY = resources instanceof p563se.U080F ? (p563se.U080F) resources : null;
    }

    @Override // com.paytm.sprint.sdk.localization.SprintLocalizationDelegate
    public String resolveLocalizedString(String key) {
        p563se.N1vNRFSd n1vNRFSdZDWsfFRp;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            p563se.U080F u080f = this.aXYSYCVY;
            String strIvfTYNl = (u080f == null || (n1vNRFSdZDWsfFRp = u080f.zDWsfFRp()) == null) ? null : n1vNRFSdZDWsfFRp.ivfTYNl(BgOcqi.eLbhX59K(this.eszJ2B0a), key, 0);
            if (strIvfTYNl == null || strIvfTYNl.length() <= 0) {
                return null;
            }
            return strIvfTYNl;
        } catch (Exception unused) {
        }
    }
}
