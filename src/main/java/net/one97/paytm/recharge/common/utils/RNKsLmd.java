package net.one97.paytm.recharge.common.utils;

import java.util.Comparator;
import kotlin.text.StringsKt;
import net.one97.paytm.recharge.model.ContactItemModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RNKsLmd implements Comparator {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compare(ContactItemModel contactItemModel, ContactItemModel contactItemModel2) {
        String name;
        String name2;
        if (contactItemModel == null || (name = contactItemModel.getName()) == null) {
            return 0;
        }
        if (contactItemModel2 == null || (name2 = contactItemModel2.getName()) == null) {
            name2 = "";
        }
        return StringsKt.compareTo(name, name2, true);
    }
}
