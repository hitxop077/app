package net.one97.paytm.nativesdk.common.view;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiItemWiseDetailsModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ItemWiseDiscountBottomSheet$onCreateView$1$1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
    final /* synthetic */ String $effectivePrice;
    final /* synthetic */ ArrayList<EmiItemWiseDetailsModel> $items;
    final /* synthetic */ ItemWiseDiscountBottomSheet this$0;

    public ItemWiseDiscountBottomSheet$onCreateView$1$1(ArrayList<EmiItemWiseDetailsModel> arrayList, String str, ItemWiseDiscountBottomSheet itemWiseDiscountBottomSheet) {
        this.$items = arrayList;
        this.$effectivePrice = str;
        this.this$0 = itemWiseDiscountBottomSheet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ItemWiseDiscountBottomSheet itemWiseDiscountBottomSheet) {
        itemWiseDiscountBottomSheet.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
        invoke(sFMiYa, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
            sFMiYa.qLLw0g();
            return;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-2006070419, i10, -1, "net.one97.paytm.nativesdk.common.view.ItemWiseDiscountBottomSheet.onCreateView.<anonymous>.<anonymous> (ItemWiseDiscountBottomSheet.kt:77)");
        }
        ArrayList<EmiItemWiseDetailsModel> arrayList = this.$items;
        String str = this.$effectivePrice;
        sFMiYa.rJCQt16(-1787248601);
        boolean zMTWLV = sFMiYa.mTWLV(this.this$0);
        final ItemWiseDiscountBottomSheet itemWiseDiscountBottomSheet = this.this$0;
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.QLaNltKD
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ItemWiseDiscountBottomSheet$onCreateView$1$1.invoke$lambda$1$lambda$0(itemWiseDiscountBottomSheet);
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        ItemWiseDiscountBottomSheetKt.ItemWiseDiscountSheetContent(arrayList, str, (Function0) objSgXstV, sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
