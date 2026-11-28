package net.one97.paytm.searchv2.model;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Converters {
    public static Item aXYSYCVY(String str) {
        try {
            return (Item) new Gson().fromJson(str, new TypeToken<Item>() { // from class: net.one97.paytm.searchv2.model.Converters.1
            }.getType());
        } catch (Exception unused) {
            HashMap<String, String> map = new HashMap<>();
            map.put(SFConstants.ITEM_JSON, SFConstants.ITEM_JSON);
            map.put("HOME_KIBANA_LOG_TYPE", "HOME_KIBANA_LOG_TYPE");
            SFArtifact.getInstance().getCommunicationListener().logErrorResponse(106, map);
            Item item = new Item();
            item.setmId("KIBANA_ID");
            return item;
        }
    }

    public static String eszJ2B0a(Item item) {
        return new Gson().toJson(item, new TypeToken<Item>() { // from class: net.one97.paytm.searchv2.model.Converters.2
        }.getType());
    }
}
