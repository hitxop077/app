package net.one97.paytm.postpaymentsdk.sprint;

import android.content.Context;
import com.paytm.sprint.sdk.BottomSheetDismissPolicyKt;
import com.paytm.sprint.sdk.SprintModelParcelable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.model.InternationalTxnDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Gyx10a {
    public static final Gyx10a eszJ2B0a = new Gyx10a();

    public final SprintModelParcelable eszJ2B0a(Context context, InternationalTxnDetails details) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(details, "details");
        return new SprintModelParcelable("conversion_details_layout.json", "", "localjson", "inline", "post_payment_conversion_details_layout", "", "", "", "", MapsKt.mapOf(TuplesKt.to(BottomSheetDismissPolicyKt.SHEET_HEIGHT_EXTRA_KEY, "wrap_content")), "bs", "", VI3TfJlk.eszJ2B0a.eszJ2B0a(context, details), null, 8192, null);
    }
}
