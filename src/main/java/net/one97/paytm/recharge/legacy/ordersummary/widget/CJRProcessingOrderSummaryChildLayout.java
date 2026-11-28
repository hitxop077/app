package net.one97.paytm.recharge.legacy.ordersummary.widget;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import fc6oya3h.RFQ3AA8;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.Lx1jI;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "Needs to be migrated to P2")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRProcessingOrderSummaryChildLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "", "title", SFMiYa.UTILITY_KEY_DESCRIPTION, SFMiYa.KEY_CONTACT_IMAGEURL, "", "layoutResId", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "zPJpxWz", "()V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJRProcessingOrderSummaryChildLayout extends ConstraintLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRProcessingOrderSummaryChildLayout(Context context, String title, String description, String imageUrl, int i10) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        setBackgroundColor(RFQ3AA8.eLbhX59K(context, R.color.white));
        LayoutInflater.from(context).inflate(i10, (ViewGroup) this, true);
        ((TextView) findViewById(VVpVRy.title)).setText(title);
        ((TextView) findViewById(VVpVRy.description)).setText(description);
        if (TextUtils.isEmpty(imageUrl)) {
            zPJpxWz();
            return;
        }
        try {
            ImageView imageView = (ImageView) findViewById(VVpVRy.logo);
            if (imageView != null) {
                ExtensionsKt.oZ7qYn(imageView, imageUrl, (int) getResources().getDimension(Lx1jI.dimen_34dp), 0, z7.RFQ3AA8.MY3jR.ALL);
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception unused) {
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public void zPJpxWz() {
        ((ImageView) findViewById(VVpVRy.logo)).setImageResource(Bv3FS.ic_order_summary_processing_payment);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CJRProcessingOrderSummaryChildLayout(Context context, String title, String description, String imageUrl) {
        this(context, title, description, imageUrl, net.one97.paytm.recharge.SFMiYa.processing_order_summary_child);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
    }
}
