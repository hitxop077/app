package com.google.android.exoplayer2;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn extends OTtpwH {
    public static final NUIvmoc.MY3jR CREATOR = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.RkdvoZ
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final NUIvmoc eszJ2B0a(Bundle bundle) {
            return IMpOqqn.eszJ2B0a(bundle);
        }
    };
    private static final int FIELD_IS_RECOVERABLE = 1006;
    private static final int FIELD_RENDERER_FORMAT = 1004;
    private static final int FIELD_RENDERER_FORMAT_SUPPORT = 1005;
    private static final int FIELD_RENDERER_INDEX = 1003;
    private static final int FIELD_RENDERER_NAME = 1002;
    private static final int FIELD_TYPE = 1001;
    public static final int TYPE_REMOTE = 3;
    public static final int TYPE_RENDERER = 1;
    public static final int TYPE_SOURCE = 0;
    public static final int TYPE_UNEXPECTED = 2;
    final boolean isRecoverable;
    public final muq3905x.RkdvoZ mediaPeriodId;
    public final LzHtV rendererFormat;
    public final int rendererFormatSupport;
    public final int rendererIndex;
    public final String rendererName;
    public final int type;

    private IMpOqqn(int i10, Throwable th2, int i11) {
        this(i10, th2, null, i11, null, -1, null, 4, false);
    }

    public static IMpOqqn createForRemote(String str) {
        return new IMpOqqn(3, null, str, 1001, null, -1, null, 4, false);
    }

    public static IMpOqqn createForRenderer(Throwable th2, String str, int i10, LzHtV lzHtV, int i11, boolean z10, int i12) {
        if (lzHtV == null) {
            i11 = 4;
        }
        return new IMpOqqn(1, th2, null, i12, str, i10, lzHtV, i11, z10);
    }

    public static IMpOqqn createForSource(IOException iOException, int i10) {
        return new IMpOqqn(0, iOException, i10);
    }

    @Deprecated
    public static IMpOqqn createForUnexpected(RuntimeException runtimeException) {
        return createForUnexpected(runtimeException, 1000);
    }

    private static String deriveMessage(int i10, String str, String str2, int i11, LzHtV lzHtV, int i12) {
        String string;
        if (i10 == 0) {
            string = "Source error";
        } else if (i10 != 1) {
            string = i10 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            String strValueOf = String.valueOf(lzHtV);
            String strM7KrVcu = t3jmd7k.YcaGN.m7KrVcu(i12);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 53 + strValueOf.length() + String.valueOf(strM7KrVcu).length());
            sb2.append(str2);
            sb2.append(" error, index=");
            sb2.append(i11);
            sb2.append(", format=");
            sb2.append(strValueOf);
            sb2.append(", format_supported=");
            sb2.append(strM7KrVcu);
            string = sb2.toString();
        }
        if (TextUtils.isEmpty(str)) {
            return string;
        }
        String strValueOf2 = String.valueOf(string);
        StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 2 + String.valueOf(str).length());
        sb3.append(strValueOf2);
        sb3.append(": ");
        sb3.append(str);
        return sb3.toString();
    }

    public static /* synthetic */ IMpOqqn eszJ2B0a(Bundle bundle) {
        return new IMpOqqn(bundle);
    }

    public IMpOqqn copyWithMediaPeriodId(muq3905x.RkdvoZ rkdvoZ) {
        return new IMpOqqn((String) t3jmd7k.YcaGN.zPJpxWz(getMessage()), getCause(), this.errorCode, this.type, this.rendererName, this.rendererIndex, this.rendererFormat, this.rendererFormatSupport, rkdvoZ, this.timestampMs, this.isRecoverable);
    }

    @Override // com.google.android.exoplayer2.OTtpwH
    public boolean errorInfoEquals(OTtpwH oTtpwH) {
        if (!super.errorInfoEquals(oTtpwH)) {
            return false;
        }
        IMpOqqn iMpOqqn = (IMpOqqn) t3jmd7k.YcaGN.zPJpxWz(oTtpwH);
        return this.type == iMpOqqn.type && t3jmd7k.YcaGN.eLbhX59K(this.rendererName, iMpOqqn.rendererName) && this.rendererIndex == iMpOqqn.rendererIndex && t3jmd7k.YcaGN.eLbhX59K(this.rendererFormat, iMpOqqn.rendererFormat) && this.rendererFormatSupport == iMpOqqn.rendererFormatSupport && t3jmd7k.YcaGN.eLbhX59K(this.mediaPeriodId, iMpOqqn.mediaPeriodId) && this.isRecoverable == iMpOqqn.isRecoverable;
    }

    public Exception getRendererException() {
        t3jmd7k.MY3jR.osx7Pl0E(this.type == 1);
        return (Exception) t3jmd7k.MY3jR.ivfTYNl(getCause());
    }

    public IOException getSourceException() {
        t3jmd7k.MY3jR.osx7Pl0E(this.type == 0);
        return (IOException) t3jmd7k.MY3jR.ivfTYNl(getCause());
    }

    public RuntimeException getUnexpectedException() {
        t3jmd7k.MY3jR.osx7Pl0E(this.type == 2);
        return (RuntimeException) t3jmd7k.MY3jR.ivfTYNl(getCause());
    }

    @Override // com.google.android.exoplayer2.OTtpwH, com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = super.toBundle();
        bundle.putInt(OTtpwH.keyForField(1001), this.type);
        bundle.putString(OTtpwH.keyForField(1002), this.rendererName);
        bundle.putInt(OTtpwH.keyForField(1003), this.rendererIndex);
        bundle.putBundle(OTtpwH.keyForField(1004), t3jmd7k.RFQ3AA8.rjljd6i(this.rendererFormat));
        bundle.putInt(OTtpwH.keyForField(1005), this.rendererFormatSupport);
        bundle.putBoolean(OTtpwH.keyForField(1006), this.isRecoverable);
        return bundle;
    }

    private IMpOqqn(int i10, Throwable th2, String str, int i11, String str2, int i12, LzHtV lzHtV, int i13, boolean z10) {
        this(deriveMessage(i10, str, str2, i12, lzHtV, i13), th2, i11, i10, str2, i12, lzHtV, i13, null, SystemClock.elapsedRealtime(), z10);
    }

    public static IMpOqqn createForUnexpected(RuntimeException runtimeException, int i10) {
        return new IMpOqqn(2, runtimeException, i10);
    }

    private IMpOqqn(Bundle bundle) {
        super(bundle);
        this.type = bundle.getInt(OTtpwH.keyForField(1001), 2);
        this.rendererName = bundle.getString(OTtpwH.keyForField(1002));
        this.rendererIndex = bundle.getInt(OTtpwH.keyForField(1003), -1);
        this.rendererFormat = (LzHtV) t3jmd7k.RFQ3AA8.ivfTYNl(LzHtV.gWHlGdCk, bundle.getBundle(OTtpwH.keyForField(1004)));
        this.rendererFormatSupport = bundle.getInt(OTtpwH.keyForField(1005), 4);
        this.isRecoverable = bundle.getBoolean(OTtpwH.keyForField(1006), false);
        this.mediaPeriodId = null;
    }

    private IMpOqqn(String str, Throwable th2, int i10, int i11, String str2, int i12, LzHtV lzHtV, int i13, muq3905x.RkdvoZ rkdvoZ, long j10, boolean z10) {
        super(str, th2, i10, j10);
        t3jmd7k.MY3jR.eszJ2B0a(!z10 || i11 == 1);
        t3jmd7k.MY3jR.eszJ2B0a(th2 != null || i11 == 3);
        this.type = i11;
        this.rendererName = str2;
        this.rendererIndex = i12;
        this.rendererFormat = lzHtV;
        this.rendererFormatSupport = i13;
        this.mediaPeriodId = rkdvoZ;
        this.isRecoverable = z10;
    }
}
