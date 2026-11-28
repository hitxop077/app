package net.one97.paytm.recharge.model.v4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t¨\u0006\r"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRRechargeAlertItemMapper;", "", "<init>", "()V", "mapFrom", "Lnet/one97/paytm/recharge/model/v4/CJRRechargeAlertItem;", "from", "Lnet/one97/paytm/recharge/model/v4/Help;", "mapFromLPGItem", "", "msg", "", SFMiYa.KEY_CONTACT_IMAGEURL, "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRRechargeAlertItemMapper {
    public final CJRRechargeAlertItem mapFrom(Help from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new CJRRechargeAlertItem(from.getTitle(), null, from.getDescription(), from.getDescription1(), from.getDescription2(), from.getButtonLabel(), from.getButtonUrl(), null, 130, null);
    }

    public final List<CJRRechargeAlertItem> mapFromLPGItem(String msg, String imageUrl) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CJRRechargeAlertItem(null, msg, null, null, null, null, null, imageUrl, 125, null));
        return arrayList;
    }

    public final List<CJRRechargeAlertItem> mapFrom(List<Help> from) {
        ArrayList arrayList = new ArrayList();
        if (from != null) {
            Iterator<T> it2 = from.iterator();
            while (it2.hasNext()) {
                arrayList.add(mapFrom((Help) it2.next()));
            }
        }
        return arrayList;
    }
}
