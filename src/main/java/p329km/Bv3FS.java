package p329km;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import com.paytm.utility.CustomTypefaceSpan;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Gyx10a;
import p237hm.PGzD6265;
import p237hm.RkdvoZ;
import p298jm.LNd998w;
import p481pm.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Bv3FS extends RFQ3AA8 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bv3FS(LNd998w textRepository, p298jm.Bv3FS gtmEventListener) {
        super(textRepository, gtmEventListener);
        Intrinsics.checkNotNullParameter(textRepository, "textRepository");
        Intrinsics.checkNotNullParameter(gtmEventListener, "gtmEventListener");
    }

    @Override // p329km.RFQ3AA8, p329km.JQAVH, p298jm.LNd998w
    public SpannableString asrpyB(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        SpannableString spannableString = new SpannableString(context.getString(Gyx10a.v8_os_storefront_subtitle_pm_care));
        spannableString.setSpan(new CustomTypefaceSpan("", Typeface.create("sans-serif", 0)), 0, spannableString.length(), 33);
        spannableString.setSpan(new RelativeSizeSpan(0.6f), 0, spannableString.length(), 33);
        return spannableString;
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.HicDZW
    public String e0iijGfH() {
        String name = RkdvoZ.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.HicDZW
    public String k3b39g5() {
        String name = PGzD6265.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p329km.JQAVH, p298jm.HicDZW
    public boolean pXVfQS() {
        return true;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String zPJpxWz(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        String string = context.getString(Gyx10a.price_container_re_v8, AAnYcst.eszJ2B0a.osx7Pl0E(rechargeItem.getAggregateItemPrice()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.LNd998w
    public String zlPyDfl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_storefront_recharge_title_pm_care, super.zlPyDfl(context));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
