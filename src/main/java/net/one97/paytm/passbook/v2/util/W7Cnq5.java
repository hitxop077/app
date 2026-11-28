package net.one97.paytm.passbook.v2.util;

import Jg.UthFilterValue;
import Jg.UthSearchFilterMetaDataModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;
import p537ri.Instrument;
import p537ri.Meta;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

    public final List aXYSYCVY(List list) {
        Map<String, Object> filterIdentifier;
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Instrument instrumentOsx7Pl0E = ((p658vi.RFQ3AA8) it2.next()).osx7Pl0E();
                    UthFilterValue uthFilterValueZDWsfFRp = (instrumentOsx7Pl0E == null || (filterIdentifier = instrumentOsx7Pl0E.getFilterIdentifier()) == null) ? null : eszJ2B0a.zDWsfFRp(instrumentOsx7Pl0E, filterIdentifier);
                    if (uthFilterValueZDWsfFRp != null) {
                        arrayList.add(uthFilterValueZDWsfFRp);
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return arrayList;
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void eLbhX59K(UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel, List list, String sectionTitle) {
        List listEmptyList;
        Integer num;
        Intrinsics.checkNotNullParameter(sectionTitle, "sectionTitle");
        if (uthSearchFilterMetaDataModel == 0) {
            return;
        }
        List<UthFilter> filters = uthSearchFilterMetaDataModel.getFilters();
        if (filters != null) {
            listEmptyList = new ArrayList();
            for (Object obj : filters) {
                if (!Intrinsics.areEqual(((UthFilter) obj).getRequestParam(), "accountFilter")) {
                    listEmptyList.add(obj);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            uthSearchFilterMetaDataModel.setFilters(listEmptyList);
            return;
        }
        List list3 = listEmptyList;
        Iterator it2 = list3.iterator();
        if (it2.hasNext()) {
            Integer displayOrder = ((UthFilter) it2.next()).getDisplayOrder();
            Integer numValueOf = Integer.valueOf(displayOrder != null ? displayOrder.intValue() : 0);
            while (it2.hasNext()) {
                Integer displayOrder2 = ((UthFilter) it2.next()).getDisplayOrder();
                Integer numValueOf2 = Integer.valueOf(displayOrder2 != null ? displayOrder2.intValue() : 0);
                if (numValueOf.compareTo(numValueOf2) > 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        Integer numValueOf3 = Integer.valueOf((num != null ? num.intValue() : 0) - 1);
        Boolean bool = Boolean.TRUE;
        uthSearchFilterMetaDataModel.setFilters(CollectionsKt.plus((Collection) CollectionsKt.listOf(new UthFilter(null, sectionTitle, numValueOf3, bool, bool, "accountFilter", list, null, 0, null, false, false, null, 7936, null)), (Iterable) list3));
    }

    public final String eszJ2B0a(Instrument instrument) {
        String lastFourDigit;
        String title = instrument.getTitle();
        if (title == null || StringsKt.isBlank(title)) {
            return null;
        }
        Meta meta = instrument.getMeta();
        if (meta != null && (lastFourDigit = meta.getLastFourDigit()) != null) {
            String str = title + " - " + lastFourDigit;
            if (str != null) {
                return str;
            }
        }
        return title;
    }

    public final UthFilterValue zDWsfFRp(Instrument instrument, Map map) {
        String strEszJ2B0a = eszJ2B0a(instrument);
        String logoUrl = instrument.getLogoUrl();
        Meta meta = instrument.getMeta();
        return new UthFilterValue(strEszJ2B0a, null, true, false, "accountFilter", null, "static", null, null, null, logoUrl, null, meta != null && meta.isDefaultUpiAccount(), false, null, map, 27562, null);
    }
}
