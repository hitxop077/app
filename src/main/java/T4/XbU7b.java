package T4;

import android.app.Activity;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b implements AXWzg4r.SFMiYa {
    public final /* synthetic */ Context aXYSYCVY;
    public final /* synthetic */ GU39Hcg eszJ2B0a;

    public XbU7b(GU39Hcg gU39Hcg, Context context) {
        this.eszJ2B0a = gU39Hcg;
        this.aXYSYCVY = context;
    }

    @Override // q7.AXWzg4r.SFMiYa
    public final void onDialogNegativeClick() {
        RFQ3AA8 rfq3aa8 = this.eszJ2B0a.eszJ2B0a;
        Context context = this.aXYSYCVY;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        String simpleName = XbU7b.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        rfq3aa8.dUI84((Activity) context, "tempered_app_warning", "skip", simpleName);
        this.eszJ2B0a.aXYSYCVY();
    }

    @Override // q7.AXWzg4r.SFMiYa
    public final void onDialogPositiveClick() {
        RFQ3AA8 rfq3aa8 = this.eszJ2B0a.eszJ2B0a;
        Context context = this.aXYSYCVY;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        String simpleName = XbU7b.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        rfq3aa8.dUI84((Activity) context, "tempered_app_warning", Item.CTA_URL_TYPE_DOWNLOAD, simpleName);
        p497q7.Lx1jI.sjlceay(this.aXYSYCVY);
        this.eszJ2B0a.aXYSYCVY();
    }
}
