package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import android.app.AlertDialog;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/DismissAlert;", "", "vulnerabilityCode", "", "vulnerabilityAlert", "Landroid/app/AlertDialog;", "(Ljava/lang/Integer;Landroid/app/AlertDialog;)V", "getVulnerabilityAlert", "()Landroid/app/AlertDialog;", "setVulnerabilityAlert", "(Landroid/app/AlertDialog;)V", "getVulnerabilityCode", "()Ljava/lang/Integer;", "setVulnerabilityCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DismissAlert {
    private AlertDialog vulnerabilityAlert;
    private Integer vulnerabilityCode;

    public DismissAlert(Integer num, AlertDialog alertDialog) {
        this.vulnerabilityCode = num;
        this.vulnerabilityAlert = alertDialog;
    }

    public final AlertDialog getVulnerabilityAlert() {
        return this.vulnerabilityAlert;
    }

    public final Integer getVulnerabilityCode() {
        return this.vulnerabilityCode;
    }

    public final void setVulnerabilityAlert(AlertDialog alertDialog) {
        this.vulnerabilityAlert = alertDialog;
    }

    public final void setVulnerabilityCode(Integer num) {
        this.vulnerabilityCode = num;
    }
}
