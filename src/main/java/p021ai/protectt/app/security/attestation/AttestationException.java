package p021ai.protectt.app.security.attestation;

import kotlin.Metadata;
import p021ai.protectt.app.security.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\b\u0000\u0018\u0000 \u000e2\u00060\u0001j\u0002`\u0002:\u0001\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u000f"}, d2 = {"Lai/protectt/app/security/attestation/AttestationException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "code", "", "cause", "", "(ILjava/lang/Throwable;)V", "getCode", "()I", "descriptionResId", "getDescriptionResId", "titleResId", "getTitleResId", "Companion", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AttestationException extends RuntimeException {
    public static final int CODE_CANT_PARSE_ATTESTATION_RECORD = 2;
    public static final int CODE_CERT_NOT_TRUSTED = 1;
    public static final int CODE_DEVICEIDS_UNAVAILABLE = 4;
    public static final int CODE_NOT_SUPPORT = 0;
    public static final int CODE_STRONGBOX_UNAVAILABLE = 3;
    public static final int CODE_TRANSIENT = 5;
    private final int code;

    public AttestationException(int i10, Throwable th2) {
        super(th2);
        this.code = i10;
    }

    public final int getCode() {
        return this.code;
    }

    public final int getDescriptionResId() {
        int i10 = this.code;
        if (i10 == 0) {
            return R.string.error_not_support_summary;
        }
        if (i10 == 1) {
            return R.string.error_cert_not_trusted_summary;
        }
        if (i10 != 3) {
            return i10 != 4 ? R.string.error_unknown : R.string.error_unable_attest_deviceids_summary;
        }
        return R.string.error_strongbox_unavailable_summary;
    }

    public final int getTitleResId() {
        int i10 = this.code;
        if (i10 == 0) {
            return R.string.error_not_support;
        }
        if (i10 == 1) {
            return R.string.error_cert_not_trusted;
        }
        if (i10 == 2) {
            return R.string.error_cant_parse_record;
        }
        if (i10 != 3) {
            return i10 != 4 ? R.string.error_unknown : R.string.error_unable_attest_deviceids;
        }
        return R.string.error_strongbox_unavailable;
    }
}
