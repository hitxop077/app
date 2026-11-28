package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst extends ApiException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f766d;

    public AAnYcst(int i10, boolean z10, Throwable th2) {
        super(new Status(i10, String.format(Locale.ROOT, "Standard Integrity API error (%d): %s.", Integer.valueOf(i10), n7fdc.AAnYcst.eszJ2B0a(i10))));
        this.f766d = new Object();
        if (i10 == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f763a = th2;
        this.f764b = z10;
    }

    public final void a(boolean z10) {
        synchronized (this.f766d) {
            this.f765c = true;
        }
    }

    public final boolean b() {
        boolean z10;
        synchronized (this.f766d) {
            try {
                z10 = false;
                if (!this.f765c && this.f764b) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f763a;
    }

    public int getErrorCode() {
        return super.getStatusCode();
    }

    public boolean isRemediable() {
        return this.f764b;
    }
}
