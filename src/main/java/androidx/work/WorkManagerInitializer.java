package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements d3p77zx.AAnYcst {
    public static final String eszJ2B0a = H8UuVVi.rjljd6i("WrkMgrInitializer");

    @Override // d3p77zx.AAnYcst
    public List dependencies() {
        return Collections.EMPTY_LIST;
    }

    @Override // d3p77zx.AAnYcst
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public YcaGN create(Context context) {
        H8UuVVi.ivfTYNl().eszJ2B0a(eszJ2B0a, "Initializing WorkManager with default configuration.");
        YcaGN.rtsRj(context, new RFQ3AA8.MY3jR().eszJ2B0a());
        return YcaGN.uYRSwDm(context);
    }
}
