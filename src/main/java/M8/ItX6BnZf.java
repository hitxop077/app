package M8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.Objects;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class ItX6BnZf implements B7.RFQ3AA8 {
    public final /* synthetic */ Context aXYSYCVY;
    public final /* synthetic */ B7.RFQ3AA8 eLbhX59K;
    public final /* synthetic */ Ref.ObjectRef eszJ2B0a;

    public ItX6BnZf(Ref.ObjectRef objectRef, Context context, B7.RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = objectRef;
        this.aXYSYCVY = context;
        this.eLbhX59K = rfq3aa8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B7.RFQ3AA8
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public final void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
        Objects.toString(this.eszJ2B0a.element);
        this.eszJ2B0a.element = drawable;
        this.eLbhX59K.onSuccess(drawable, lNd998w);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, android.graphics.drawable.Drawable] */
    @Override // B7.RFQ3AA8
    public final void onError(Exception exc) {
        if (exc != null) {
            exc.getLocalizedMessage();
        }
        this.eszJ2B0a.element = AfGFIA.eszJ2B0a(this.aXYSYCVY, UvR31Td.PAYTM_COLORED);
        this.eLbhX59K.onSuccess(this.eszJ2B0a.element, null);
    }
}
