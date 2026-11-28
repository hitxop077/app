package com.google.android.gms.internal.icing;

import java.util.HashMap;
import java.util.Map;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class KeEzd6Yp {
    public static final String[] eszJ2B0a = {Item.KEY_TEXT1, "text2", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "intent_action", "intent_data", "intent_data_id", "intent_extra_data", "suggest_large_icon", "intent_activity", "thing_proto"};
    public static final Map aXYSYCVY = new HashMap(10);

    static {
        int i10 = 0;
        while (true) {
            String[] strArr = eszJ2B0a;
            int length = strArr.length;
            if (i10 >= 10) {
                return;
            }
            aXYSYCVY.put(strArr[i10], Integer.valueOf(i10));
            i10++;
        }
    }

    public static String eszJ2B0a(int i10) {
        if (i10 < 0) {
            return null;
        }
        String[] strArr = eszJ2B0a;
        int length = strArr.length;
        if (i10 >= 10) {
            return null;
        }
        return strArr[i10];
    }
}
