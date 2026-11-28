package net.one97.paytm.recharge.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.model.rechargeutility.CJRBrowsePlanProductList;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ-\u0010\u000f\u001a\u00020\u000e2\u001e\u0010\r\u001a\u001a\u0012\b\u0012\u00060\nR\u00020\u000b0\tj\f\u0012\b\u0012\u00060\nR\u00020\u000b`\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u001e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/recharge/common/widget/CJROverlappingImageView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/recharge/model/rechargeutility/CJRBrowsePlanProductList$AddOnBenefit;", "Lnet/one97/paytm/recharge/model/rechargeutility/CJRBrowsePlanProductList;", "Lkotlin/collections/ArrayList;", "addOnList", "", "setupAddOnIcons", "(Ljava/util/ArrayList;)V", "Lnet/one97/paytm/recharge/common/widget/CJRCircleImageViewV8;", "njNibPNp", "Lnet/one97/paytm/recharge/common/widget/CJRCircleImageViewV8;", "addOnImage1", "vo5p9AUA", "addOnImage2", "gmzPK", "addOnImage3", "", "zYD7SXW6", "Ljava/util/List;", "addOnImageList", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJROverlappingImageView extends LinearLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public CJRCircleImageViewV8 addOnImage3;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public CJRCircleImageViewV8 addOnImage1;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public CJRCircleImageViewV8 addOnImage2;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public List addOnImageList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJROverlappingImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(SFMiYa.layout_overlapping_image_view, (ViewGroup) this, true);
        this.addOnImage1 = (CJRCircleImageViewV8) findViewById(VVpVRy.img_add_on1);
        this.addOnImage2 = (CJRCircleImageViewV8) findViewById(VVpVRy.img_add_on2);
        CJRCircleImageViewV8 cJRCircleImageViewV8 = (CJRCircleImageViewV8) findViewById(VVpVRy.img_add_on3);
        this.addOnImage3 = cJRCircleImageViewV8;
        this.addOnImageList = CollectionsKt.listOf((Object[]) new CJRCircleImageViewV8[]{this.addOnImage1, this.addOnImage2, cJRCircleImageViewV8});
    }

    public final void setupAddOnIcons(ArrayList<CJRBrowsePlanProductList.AddOnBenefit> addOnList) {
        Intrinsics.checkNotNullParameter(addOnList, "addOnList");
        if (addOnList.isEmpty()) {
            return;
        }
        int size = this.addOnImageList.size();
        int i10 = 0;
        for (CJRBrowsePlanProductList.AddOnBenefit addOnBenefit : addOnList) {
            int i11 = i10 + 1;
            if (i10 >= size) {
                return;
            }
            CJRCircleImageViewV8 cJRCircleImageViewV8 = (CJRCircleImageViewV8) this.addOnImageList.get(i10);
            Context context = getContext();
            if (context != null) {
                if (cJRCircleImageViewV8 != null) {
                    cJRCircleImageViewV8.setBorderColor(RFQ3AA8.eLbhX59K(context, JQAVH.white));
                }
                if (cJRCircleImageViewV8 != null) {
                    cJRCircleImageViewV8.setBorderWidth(Lx1jI.bsO5Vo(1));
                }
            }
            if (cJRCircleImageViewV8 != null) {
                String icon = addOnBenefit.getIcon();
                Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
                ExtensionsKt.zDWsfFRp(cJRCircleImageViewV8, icon, Bv3FS.ic_green_tick_plan_highlights);
            }
            if (cJRCircleImageViewV8 != null) {
                ExtensionsKt.qLLw0g(cJRCircleImageViewV8);
            }
            i10 = i11;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CJROverlappingImageView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
