package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR extends ApiException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f770d;

    public MY3jR(int i10, boolean z10, Throwable th2) {
        super(new Status(i10, String.format(Locale.ROOT, "Integrity API error (%d): %s.", Integer.valueOf(i10), n7fdc.MY3jR.eszJ2B0a(i10))));
        this.f770d = new Object();
        if (i10 == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f768b = z10;
        this.f767a = th2;
    }

    public final void a(boolean z10) {
        synchronized (this.f770d) {
            this.f769c = true;
        }
    }

    public final boolean b() {
        boolean z10;
        synchronized (this.f770d) {
            try {
                z10 = false;
                if (!this.f769c && this.f768b) {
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
        return this.f767a;
    }

    public int getErrorCode() {
        return super.getStatusCode();
    }

    public boolean isRemediable() {
        return this.f768b;
    }
}
