package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ListOfUnsecuredApps;", "", "()V", "AppIName", "", "getAppIName", "()Ljava/lang/String;", "setAppIName", "(Ljava/lang/String;)V", "AppIcon", "Landroid/graphics/drawable/Drawable;", "getAppIcon", "()Landroid/graphics/drawable/Drawable;", "setAppIcon", "(Landroid/graphics/drawable/Drawable;)V", "AppPackageName", "getAppPackageName", "setAppPackageName", "TypeOfPermission", "getTypeOfPermission", "setTypeOfPermission", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ListOfUnsecuredApps {
    private String AppIName;
    private Drawable AppIcon;
    private String AppPackageName;
    private String TypeOfPermission;

    public final String getAppIName() {
        return this.AppIName;
    }

    public final Drawable getAppIcon() {
        return this.AppIcon;
    }

    public final String getAppPackageName() {
        return this.AppPackageName;
    }

    public final String getTypeOfPermission() {
        return this.TypeOfPermission;
    }

    public final void setAppIName(String str) {
        this.AppIName = str;
    }

    public final void setAppIcon(Drawable drawable) {
        this.AppIcon = drawable;
    }

    public final void setAppPackageName(String str) {
        this.AppPackageName = str;
    }

    public final void setTypeOfPermission(String str) {
        this.TypeOfPermission = str;
    }
}
