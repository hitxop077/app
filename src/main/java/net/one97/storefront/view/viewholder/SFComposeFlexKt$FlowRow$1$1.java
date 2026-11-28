package net.one97.storefront.view.viewholder;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class SFComposeFlexKt$FlowRow$1$1 implements androidx.compose.ui.layout.UvR31Td {
    final /* synthetic */ androidx.compose.ui.RFQ3AA8.AAnYcst $alignment;
    final /* synthetic */ float $crossAxisSpacing;
    final /* synthetic */ List<Item> $items;
    final /* synthetic */ float $mainAxisSpacing;
    final /* synthetic */ Function3<Item, Integer, String, Unit> $onItemClick;

    /* JADX WARN: Multi-variable type inference failed */
    public SFComposeFlexKt$FlowRow$1$1(float f10, float f11, List<Item> list, Function3<? super Item, ? super Integer, ? super String, Unit> function3, androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst) {
        this.$mainAxisSpacing = f10;
        this.$crossAxisSpacing = f11;
        this.$items = list;
        this.$onItemClick = function3;
        this.$alignment = aAnYcst;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$3(List list, androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst, int i10, int i11, int i12, androidx.compose.ui.layout.CuakH3s9.MY3jR layout) throws Exception {
        int width;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Iterator it2 = list.iterator();
        int height = 0;
        while (it2.hasNext()) {
            MeasuredRow measuredRow = (MeasuredRow) it2.next();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            if (Intrinsics.areEqual(aAnYcst, mY3jR.qLLw0g())) {
                width = 0;
            } else if (Intrinsics.areEqual(aAnYcst, mY3jR.dUI84())) {
                width = (i10 - measuredRow.getWidth()) / 2;
            } else {
                if (!Intrinsics.areEqual(aAnYcst, mY3jR.zPJpxWz())) {
                    throw new Exception("unsupported alignment");
                }
                width = i10 - measuredRow.getWidth();
            }
            int iYeAakhkZ = width;
            for (androidx.compose.ui.layout.CuakH3s9 cuakH3s9 : measuredRow.getItems()) {
                androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR2 = layout;
                androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR2, cuakH3s9, iYeAakhkZ, height, 0.0f, 4, null);
                iYeAakhkZ += cuakH3s9.yeAakhkZ() + i11;
                layout = mY3jR2;
            }
            height += measuredRow.getHeight() + i12;
            layout = layout;
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        return super.maxIntrinsicHeight(nUIvmoc, list, i10);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        return super.maxIntrinsicWidth(nUIvmoc, list, i10);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD Layout, List<? extends androidx.compose.ui.layout.QChIE25g> measurables, long j10) {
        Integer num;
        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        final int iE0iijGfH = Layout.e0iijGfH(this.$mainAxisSpacing);
        final int iE0iijGfH2 = Layout.e0iijGfH(this.$crossAxisSpacing);
        final ArrayList arrayList = new ArrayList();
        long jZDWsfFRp = fxz8mb.AAnYcst.zDWsfFRp(j10, 0, 0, 0, 0, 14, null);
        for (androidx.compose.ui.layout.QChIE25g qChIE25g : measurables) {
            MeasuredRow measuredRow = (MeasuredRow) CollectionsKt.lastOrNull((List) arrayList);
            androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(jZDWsfFRp);
            if (measuredRow != null && measuredRow.getWidth() + iE0iijGfH + cuakH3s9PIeOLUO0.yeAakhkZ() <= fxz8mb.AAnYcst.q1ORKN(j10)) {
                measuredRow.getItems().add(cuakH3s9PIeOLUO0);
                measuredRow.setWidth(measuredRow.getWidth() + cuakH3s9PIeOLUO0.yeAakhkZ() + iE0iijGfH);
                measuredRow.setHeight(Math.max(measuredRow.getHeight(), cuakH3s9PIeOLUO0.sxIF4R1()));
            } else {
                if (arrayList.size() == 2) {
                    SFComposeFlexKt.setMaxRowFilled(true);
                    break;
                }
                arrayList.add(new MeasuredRow(CollectionsKt.mutableListOf(cuakH3s9PIeOLUO0), cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1()));
            }
        }
        SFComposeFlexKt.setItemCreated(0);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            SFComposeFlexKt.setItemCreated(SFComposeFlexKt.getItemCreated() + ((MeasuredRow) arrayList.get(i10)).getItems().size());
            LogUtils.d("SFComposeFlex", "Shortcut widget firing event for row " + i10 + " items = " + SFComposeFlexKt.getItemCreated());
        }
        int itemCreated = SFComposeFlexKt.getItemCreated();
        for (int i11 = 0; i11 < itemCreated; i11++) {
            Item item = (Item) CollectionsKt.getOrNull(this.$items, i11);
            if (item != null) {
                Function3<Item, Integer, String, Unit> function3 = this.$onItemClick;
                item.setItemListSize(SFComposeFlexKt.getItemCreated());
                LogUtils.d("SFComposeFlex", "Shortcut widget firing event for item pos " + i11 + " for " + item.getmName() + " + " + Integer.valueOf(item.getItemListSize()) + " ");
                function3.invoke(item, Integer.valueOf(i11), "Ga");
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Integer numValueOf = Integer.valueOf(((MeasuredRow) it2.next()).getWidth());
            while (it2.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((MeasuredRow) it2.next()).getWidth());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        int iIntValue = num != null ? num.intValue() : 0;
        Iterator it3 = arrayList.iterator();
        int height = 0;
        while (it3.hasNext()) {
            height += ((MeasuredRow) it3.next()).getHeight();
        }
        int iMax = height + Math.max((arrayList.size() - 1) * iE0iijGfH2, 0);
        final int iCoerceIn = RangesKt.coerceIn(iIntValue, fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.q1ORKN(j10));
        int iCoerceAtMost = RangesKt.coerceAtMost(iMax, fxz8mb.AAnYcst.qLLw0g(j10));
        final androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst = this.$alignment;
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(Layout, iCoerceIn, iCoerceAtMost, null, new Function1() { // from class: net.one97.storefront.view.viewholder.ArqY6z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFComposeFlexKt$FlowRow$1$1.measure_3p2s80s$lambda$3(arrayList, aAnYcst, iCoerceIn, iE0iijGfH, iE0iijGfH2, (androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        return super.minIntrinsicHeight(nUIvmoc, list, i10);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        return super.minIntrinsicWidth(nUIvmoc, list, i10);
    }
}
